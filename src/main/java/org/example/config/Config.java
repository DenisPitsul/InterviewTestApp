package org.example.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private static final Properties p = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            p.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    private Config() {}


    public static String baseUrl() {
        return p.getProperty("base.url");
    }


    public static String apiRoot() {
        return p.getProperty("api.root");
    }


    public static int connectTimeoutMs() {
        return Integer.parseInt(p.getProperty("connect.timeout.ms", "10000"));
    }


    public static int readTimeoutMs() {
        return Integer.parseInt(p.getProperty("read.timeout.ms", "15000"));
    }
}
