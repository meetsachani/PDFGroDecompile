package com.mbridge.msdk.mbbid.common;

public abstract class c {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5698b;
    private String c;

    public c(String str, String str2) {
        this.a = str;
        this.f5698b = str2;
    }

    public String getmFloorPrice() {
        return this.c;
    }

    public String getmPlacementId() {
        return this.a;
    }

    public String getmUnitId() {
        return this.f5698b;
    }

    public void setmFloorPrice(String str) {
        this.c = str;
    }

    public void setmPlacementId(String str) {
        this.a = str;
    }

    public void setmUnitId(String str) {
        this.f5698b = str;
    }

    public c(String str, String str2, String str3) {
        this.a = str;
        this.f5698b = str2;
        this.c = str3;
    }
}
