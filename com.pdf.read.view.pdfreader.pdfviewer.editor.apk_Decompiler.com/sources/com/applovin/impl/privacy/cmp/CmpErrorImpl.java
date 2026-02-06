package com.applovin.impl.privacy.cmp;

import com.applovin.sdk.AppLovinCmpError;

public class CmpErrorImpl implements AppLovinCmpError {
    private final AppLovinCmpError.Code a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3431b;
    private final int c;
    private final String d;

    public CmpErrorImpl(AppLovinCmpError.Code code, String str) {
        this(code, str, -1, "");
    }

    public int getCmpCode() {
        return this.c;
    }

    public String getCmpMessage() {
        return this.d;
    }

    public AppLovinCmpError.Code getCode() {
        return this.a;
    }

    public String getMessage() {
        return this.f3431b;
    }

    public String toString() {
        return "CmpErrorImpl(code=" + getCode() + ", message=" + getMessage() + ", cmpCode=" + getCmpCode() + ", cmpMessage=" + getCmpMessage() + ")";
    }

    public CmpErrorImpl(AppLovinCmpError.Code code, String str, int i, String str2) {
        this.a = code;
        this.f3431b = str;
        this.c = i;
        this.d = str2;
    }
}
