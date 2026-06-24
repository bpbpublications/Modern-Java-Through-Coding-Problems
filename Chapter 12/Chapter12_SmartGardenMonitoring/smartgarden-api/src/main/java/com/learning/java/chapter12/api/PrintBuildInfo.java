package com.learning.java.chapter12.api;

import java.io.InputStream;
import java.util.Properties;

public class PrintBuildInfo {
    public static void main(String[] args) {
        try (InputStream in = PrintBuildInfo.class.getResourceAsStream("/build-info.properties")) {
            if (in == null) {
                System.out.println("Build metadata not found!");
                return;
            }

            Properties props = new Properties();
            props.load(in);

            System.out.println("**** Build Metadata ****");
            System.out.println("Version     : " + props.getProperty("version"));
            System.out.println("Build Time  : " + props.getProperty("build.time"));
            System.out.println("Git Commit  : " + props.getProperty("git.commit"));
            System.out.println("Java Version: " + props.getProperty("java.version"));
            System.out.println("OS Name     : " + props.getProperty("os.name"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

