package com.artifex.solib;

import com.google.logging.type.LogSeverity;

public class q {
    public String a;

    /* renamed from: b  reason: collision with root package name */
    public String f3682b = "";
    public String c = "";
    public String d = "";
    public int e = 0;

    public q(String str) {
        this.a = str;
        if (str != null) {
            String[] split = str.split(";");
            for (String trim : split) {
                String[] split2 = trim.trim().split(":");
                if (split2[0].trim().equals("type")) {
                    this.f3682b = split2[1].trim();
                }
                if (split2[0].trim().equals("direction")) {
                    this.c = split2[1].trim();
                }
                if (split2[0].trim().equals("speed")) {
                    String trim2 = split2[1].trim();
                    this.d = trim2;
                    this.e = 500;
                    if (trim2.equals("veryslow")) {
                        this.e = 5000;
                    }
                    if (this.d.equals("slow")) {
                        this.e = 1000;
                    }
                    if (this.d.equals("medium")) {
                        this.e = 750;
                    }
                    if (this.d.equals("veryfast")) {
                        this.e = LogSeverity.NOTICE_VALUE;
                    }
                    if (this.d.equals("fastest")) {
                        this.e = 75;
                    }
                }
            }
        }
    }
}
