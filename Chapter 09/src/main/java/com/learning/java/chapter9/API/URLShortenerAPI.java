/**
 * Chapter 9: Web Scrapping & API Integration - API
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * URL Shortener API Interface
 */
package com.learning.java.chapter9.API;

//API (contract)
interface URLShortenerAPI 
{
	 String shortenUrl(String originalUrl);
	 String expandUrl(String shortUrl);
}
