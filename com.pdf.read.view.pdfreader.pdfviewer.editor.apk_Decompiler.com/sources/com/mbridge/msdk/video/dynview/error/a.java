package com.mbridge.msdk.video.dynview.error;

public enum a {
    NOT_FOUND_VIEWOPTION(-1, "ViewOption is null"),
    NOT_FOUND_CONTEXT(-2, "Context is null"),
    NOT_FOUND_LAYOUTNAME(-3, "layout xml name is null"),
    CAMPAIGNEX_IS_NULL(-4, "Campaign size only one"),
    VIEW_CREATE_ERROR(-5, "view create error"),
    NOT_FOUND_ROOTVIEW(-6, "rootview is null");
    
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private String f6065b;

    private a(int i2, String str) {
        this.a = i2;
        this.f6065b = str;
    }

    public int b() {
        return this.a;
    }

    public String c() {
        return this.f6065b;
    }
}
