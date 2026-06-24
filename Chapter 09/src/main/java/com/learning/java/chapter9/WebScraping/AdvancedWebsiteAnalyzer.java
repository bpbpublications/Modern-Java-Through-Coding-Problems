package com.learning.java.chapter9.WebScraping;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitUntilState;

/**
 * AdvancedWebsiteAnalyzer (Playwright + HttpClient + jsoup)
 * Phase 1: Fast HttpClient/jsoup fetch (headers, title, robots, heuristics)
 * Phase 2: Playwright render (JS executed) + consent handling + DOM-based detection
 * Merges results into a final classification: Static / Dynamic / Blocked
 */
public class AdvancedWebsiteAnalyzer {

  // ------------- Config -------------
  private static final String USER_AGENT =
      "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128 Safari/537.36";
  private static final int HTTP_TIMEOUT_SEC = 20;
  private static final int PLAYWRIGHT_TIMEOUT_MS = 20000;

  private final HttpClient http;

  public AdvancedWebsiteAnalyzer() {
    this.http = HttpClient.newBuilder()
        .followRedirects(HttpClient.Redirect.NORMAL)
        .connectTimeout(Duration.ofSeconds(HTTP_TIMEOUT_SEC))
        .build();
  }

  // ------------- Phase 1: HttpClient + jsoup -------------
  public BasicInfo analyzeHttp(String url) {
    try {
      HttpRequest req = HttpRequest.newBuilder()
          .uri(URI.create(url))
          .header("User-Agent", USER_AGENT)
          .timeout(Duration.ofSeconds(HTTP_TIMEOUT_SEC))
          .GET()
          .build();

      HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
      int status = resp.statusCode();
      String body = resp.body();
      Map<String, List<String>> headers = resp.headers().map();

      Document doc = Jsoup.parse(body == null ? "" : body, url);

      boolean htmlHintsDynamic = hasHtmlDynamicHints(body == null ? "" : body);

      String server = first(headers, "server");
      String contentType = first(headers, "content-type");
      long contentLength = body == null ? 0 : body.length();

      RobotsInfo robots = fetchRobots(url);

      return new BasicInfo(
          url, status, contentLength, server, contentType,
          htmlHintsDynamic, headers, doc.title(), robots
      );
    } catch (Exception e) {
      // Return a minimal BasicInfo on error
      return new BasicInfo(url, 0, 0, "", "", false, Map.of(), "", new RobotsInfo("", 0, false, 0));
    }
  }

  private RobotsInfo fetchRobots(String url) {
    try {
      URI u = URI.create(url);
      String robotsUrl = u.getScheme() + "://" + u.getHost() + "/robots.txt";
      HttpRequest robotsReq = HttpRequest.newBuilder()
          .uri(URI.create(robotsUrl))
          .header("User-Agent", USER_AGENT)
          .timeout(Duration.ofSeconds(10))
          .GET()
          .build();
      HttpResponse<String> robotsResp = http.send(robotsReq, HttpResponse.BodyHandlers.ofString());
      String content = robotsResp.body() == null ? "" : robotsResp.body();
      boolean disallowAll = content.toLowerCase(Locale.ROOT).contains("user-agent: *")
          && content.toLowerCase(Locale.ROOT).contains("disallow: /");
      return new RobotsInfo(robotsUrl, robotsResp.statusCode(), disallowAll, content.length());
    } catch (Exception e) {
      return new RobotsInfo("", 0, false, 0);
    }
  }

  private boolean hasHtmlDynamicHints(String html) {
    String s = html.toLowerCase(Locale.ROOT);
    return s.contains("react") || s.contains("angular") || s.contains("vue")
        || s.contains("xmlhttprequest") || s.contains("fetch(")
        || s.contains("$.ajax") || s.contains("axios");
  }

  private String first(Map<String, List<String>> headers, String key) {
    return headers.getOrDefault(key, List.of()).stream().findFirst().orElse("");
  }

  // ------------- Phase 2: Playwright (rendered DOM) -------------
  public RenderInfo analyzeWithPlaywright(String url) {
    try (Playwright pw = Playwright.create()) {
      Browser browser = pw.chromium().launch(
          new BrowserType.LaunchOptions()
              .setHeadless(true) // set false for debugging
              .setArgs(List.of("--disable-blink-features=AutomationControlled", "--window-size=1366,768"))
      );

      BrowserContext ctx = browser.newContext(
          new Browser.NewContextOptions().setUserAgent(USER_AGENT)
      );

      Page page = ctx.newPage();
      page.setDefaultTimeout(PLAYWRIGHT_TIMEOUT_MS);

      page.navigate(url, new Page.NavigateOptions()
    	        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED));


      acceptConsentIfPresent(page);

      // Ensure body is present
      page.waitForSelector("body");

      String title = page.title();
      String html = page.content();
      int renderedLength = html == null ? 0 : html.length();

      boolean blocked = isBlocked(title, html, renderedLength);

      boolean domDynamic = hasDomDynamicHints(page);

      int scriptCount = page.locator("script").count();
      boolean routingHints = page.locator("[data-reactroot], #root, [ng-app], [ng-version], #app").count() > 0;

      return new RenderInfo(title, renderedLength, domDynamic, blocked, scriptCount, routingHints);
    } catch (Exception e) {
      // Treat as blocked/error
      return new RenderInfo("Playwright error: " + e.getClass().getSimpleName(), 0, false, true, 0, false);
    }
  }

  private void acceptConsentIfPresent(Page page) {
    String[] selectors = new String[]{
        "#onetrust-accept-btn-handler",
        "button:has-text('Accept all')",
        "button:has-text('Accept')",
        "[aria-label*='Accept']",
        "button[mode='primary']:has-text('Accept')",
        "button:has-text('I agree')"
    };
    for (String sel : selectors) {
      try {
        Locator btn = page.locator(sel);
        if (btn.count() > 0 && btn.first().isVisible()) {
          btn.first().click();
          page.waitForTimeout(600);
          break;
        }
      } catch (Exception ignore) {
      }
    }
  }

  private boolean hasDomDynamicHints(Page page) {
    try {
      if (page.locator("[data-reactroot], #root, [class*='react']").count() > 0) return true;
      if (page.locator("[ng-app], [ng-version], [class*='ng-']").count() > 0) return true;
      if (page.locator("#app, [class*='vue']").count() > 0) return true;
      if (page.locator("script[src*='react'], script[src*='vue'], script[src*='angular']").count() > 0) return true;
    } catch (Exception ignore) {
    }
    return false;
  }

  private boolean isBlocked(String title, String html, int length) {
    String t = Optional.ofNullable(title).orElse("").toLowerCase(Locale.ROOT);
    String h = Optional.ofNullable(html).orElse("").toLowerCase(Locale.ROOT);
    if (t.contains("access denied") || t.contains("forbidden")
        || t.contains("just a moment") || t.contains("attention required")) return true;
    return length > 0 && length < 1500 && (h.contains("access denied") || h.contains("forbidden"));
  }

  // ------------- Merge & classify -------------

  public Report analyze(String url) {
    BasicInfo httpInfo = analyzeHttp(url);
    RenderInfo renderInfo = analyzeWithPlaywright(url);

    boolean dynamic = (!renderInfo.blocked && (renderInfo.domDynamic || renderInfo.routingHints))
        || httpInfo.htmlHintsDynamic;

    String classification = renderInfo.blocked ? "Blocked/Protected" : (dynamic ? "Dynamic" : "Static");

    return new Report(
        url,
        httpInfo.statusCode,
        httpInfo.server,
        httpInfo.contentType,
        httpInfo.contentLength,
        httpInfo.title,
        httpInfo.headers,
        httpInfo.robots,
        renderInfo.title,
        renderInfo.renderedLength,
        renderInfo.scriptCount,
        renderInfo.routingHints,
        renderInfo.domDynamic,
        renderInfo.blocked,
        classification
    );
  }

  // ------------- Data classes -------------

  public static final class RobotsInfo {
    private final String url;
    private final int status;
    private final boolean disallowAll;
    private final int length;

    public RobotsInfo(String url, int status, boolean disallowAll, int length) {
      this.url = url;
      this.status = status;
      this.disallowAll = disallowAll;
      this.length = length;
    }

    public String url() { return url; }
    public int status() { return status; }
    public boolean disallowAll() { return disallowAll; }
    public int length() { return length; }
  }

  public static final class BasicInfo {
    public final String url;
    public final int statusCode;
    public final long contentLength;
    public final String server;
    public final String contentType;
    public final boolean htmlHintsDynamic;
    public final Map<String, List<String>> headers;
    public final String title;
    public final RobotsInfo robots;

    public BasicInfo(String url, int statusCode, long contentLength, String server, String contentType,
                     boolean htmlHintsDynamic, Map<String, List<String>> headers, String title, RobotsInfo robots) {
      this.url = url;
      this.statusCode = statusCode;
      this.contentLength = contentLength;
      this.server = server;
      this.contentType = contentType;
      this.htmlHintsDynamic = htmlHintsDynamic;
      this.headers = headers;
      this.title = title;
      this.robots = robots;
    }
  }

  public static final class RenderInfo {
    public final String title;
    public final int renderedLength;
    public final boolean domDynamic;
    public final boolean blocked;
    public final int scriptCount;
    public final boolean routingHints;

    public RenderInfo(String title, int renderedLength, boolean domDynamic, boolean blocked,
                      int scriptCount, boolean routingHints) {
      this.title = title;
      this.renderedLength = renderedLength;
      this.domDynamic = domDynamic;
      this.blocked = blocked;
      this.scriptCount = scriptCount;
      this.routingHints = routingHints;
    }
  }

  public static final class Report {
    public final String url;
    public final int httpStatus;
    public final String server;
    public final String contentType;
    public final long rawLength;
    public final String rawTitle;
    public final Map<String, List<String>> headers;
    public final RobotsInfo robots;
    public final String renderedTitle;
    public final int renderedLength;
    public final int scriptCount;
    public final boolean routingHints;
    public final boolean domDynamic;
    public final boolean blocked;
    public final String classification;

    public Report(String url, int httpStatus, String server, String contentType, long rawLength, String rawTitle,
                  Map<String, List<String>> headers, RobotsInfo robots, String renderedTitle, int renderedLength,
                  int scriptCount, boolean routingHints, boolean domDynamic, boolean blocked, String classification) {
      this.url = url;
      this.httpStatus = httpStatus;
      this.server = server;
      this.contentType = contentType;
      this.rawLength = rawLength;
      this.rawTitle = rawTitle;
      this.headers = headers;
      this.robots = robots;
      this.renderedTitle = renderedTitle;
      this.renderedLength = renderedLength;
      this.scriptCount = scriptCount;
      this.routingHints = routingHints;
      this.domDynamic = domDynamic;
      this.blocked = blocked;
      this.classification = classification;
    }

    public void printWebsiteAnalysis() {
      System.out.println("=========== WEBSITE ANALYSIS REPORT ===========");	
      System.out.println("URL: " + url);
      System.out.println("Classification: " + classification);
      System.out.println("HTTP Status: " + httpStatus);
      System.out.println("Server: " + server);
      System.out.println("Content-Type: " + contentType);
      System.out.println("Raw Title: " + rawTitle);
      System.out.println("Raw Length: " + rawLength);
      System.out.println("Rendered Title: " + renderedTitle);
      System.out.println("Rendered Length: " + renderedLength);
      System.out.println("Scripts on page: " + scriptCount);
      System.out.println("Routing hints: " + routingHints);
      System.out.println("DOM dynamic: " + domDynamic);
      System.out.println("Blocked/Protected: " + blocked);
      System.out.println(
          "robots.txt: " + robots.url()
              + " (status " + robots.status()
              + ", disallowAll=" + robots.disallowAll()
              + ", len=" + robots.length() + ")"
      );
      
    }
  }

  // ------------- Demo main -------------
  public static void main(String[] args) {
    AdvancedWebsiteAnalyzer analyzer = new AdvancedWebsiteAnalyzer();
    String[] urls = new String[]{
        "https://www.bankofengland.co.uk/markets/eligible-collateral",
        "https://github.com",
        "https://stackoverflow.com",
        "https://wikipedia.org",
        "https://www.youtube.com/@FunTime4Kids/videos",
        "https://finance.yahoo.com/"
    };

    for (String url : urls) {
      Report r = analyzer.analyze(url);
      r.printWebsiteAnalysis();
      System.out.println("----------------------------------------------------");
    }
  }
}
