package com.mbridge.msdk.tracker;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

public class e implements Serializable {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private int f6005b = 0;
    private int c = 0;
    private JSONObject d;
    private String e;
    private long f;
    private long g = 0;
    private long h = 604800000;
    private h i;
    private boolean j = false;
    private boolean k = false;

    public e(String str) {
        this.a = str;
        this.f = System.currentTimeMillis();
        this.e = UUID.randomUUID().toString();
    }

    public void a(int i2) {
        this.c = i2;
    }

    public String b() {
        return this.a;
    }

    public int c() {
        return this.c;
    }

    public JSONObject d() {
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.d = jSONObject2;
        return jSONObject2;
    }

    public h e() {
        return this.i;
    }

    public long f() {
        return this.h;
    }

    public long g() {
        return this.f;
    }

    public int h() {
        return this.f6005b;
    }

    public String i() {
        return this.e;
    }

    public boolean j() {
        return this.k;
    }

    public boolean k() {
        return this.j;
    }

    public void a(JSONObject jSONObject) {
        this.d = jSONObject;
    }

    public void b(int i2) {
        this.f6005b = i2;
    }

    public void c(long j2) {
        this.f = j2;
    }

    public void a(String str) {
        this.e = str;
    }

    public void b(long j2) {
        this.h = j2;
    }

    public long a() {
        return this.g;
    }

    public void a(long j2) {
        this.g = j2;
    }

    public void a(h hVar) {
        this.i = hVar;
    }

    public void a(boolean z) {
        this.k = z;
    }
}
