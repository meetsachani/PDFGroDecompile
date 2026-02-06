package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.i0;
import java.util.concurrent.CopyOnWriteArrayList;

public class b {
    private CopyOnWriteArrayList<CampaignEx> a;

    /* renamed from: b  reason: collision with root package name */
    private double f5523b;
    private String c;
    private String d;
    private int e;
    private long f;
    private int g;
    private long h;
    private String i;
    private long j;

    public void a(long j2) {
        this.j = j2;
    }

    public double b() {
        return this.f5523b;
    }

    public long c() {
        return this.j;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public int f() {
        return this.e;
    }

    public int g() {
        return this.g;
    }

    public long h() {
        return this.h;
    }

    public CopyOnWriteArrayList<CampaignEx> a() {
        return this.a;
    }

    public void b(String str) {
        this.c = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.i = str;
    }

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.a = copyOnWriteArrayList;
    }

    public void b(int i2) {
        this.g = i2;
    }

    public void c(long j2) {
        this.h = j2;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String a2 = i0.a(str);
            if (!TextUtils.isEmpty(a2)) {
                try {
                    double parseDouble = Double.parseDouble(a2);
                    if (parseDouble > 0.0d) {
                        this.f5523b = parseDouble;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void b(long j2) {
        this.f = j2;
    }

    public void a(int i2) {
        this.e = i2;
    }
}
