package com.bytedance.adsdk.vDE.EM;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

public class Is implements EM {
    private final HttpURLConnection Is;

    public Is(HttpURLConnection httpURLConnection) {
        this.Is = httpURLConnection;
    }

    public String EM() {
        try {
            if (Is()) {
                return null;
            }
            return "Unable to fetch " + this.Is.getURL() + ". Failed with " + this.Is.getResponseCode() + "\n" + Is(this.Is);
        } catch (IOException e) {
            return e.getMessage();
        }
    }

    public String Eq() {
        return this.Is.getContentType();
    }

    public boolean Is() {
        try {
            return this.Is.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    public void close() {
        this.Is.disconnect();
    }

    public InputStream vDE() throws IOException {
        return this.Is.getInputStream();
    }

    private String Is(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append(10);
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }
}
