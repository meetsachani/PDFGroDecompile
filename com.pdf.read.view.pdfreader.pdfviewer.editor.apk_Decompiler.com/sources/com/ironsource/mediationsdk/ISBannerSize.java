package com.ironsource.mediationsdk;

import com.google.logging.type.LogSeverity;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public class ISBannerSize {
    public static final ISBannerSize BANNER = l.a(l.a, (int) Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    public static final ISBannerSize LARGE = l.a(l.f4958b, (int) Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 90);
    public static final ISBannerSize RECTANGLE = l.a(l.c, (int) LogSeverity.NOTICE_VALUE, 250);
    public static final ISBannerSize SMART = l.a(l.e, 0, 0);
    protected static final ISBannerSize e = l.a();
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4914b;
    private final String c;
    public ISContainerParams containerParams;
    private boolean d;

    public ISBannerSize(int i, int i2) {
        this(l.f, i, i2);
    }

    public static int getMaximalAdaptiveHeight(int i) {
        return l.b(i);
    }

    public String getDescription() {
        return this.c;
    }

    public int getHeight() {
        return this.f4914b;
    }

    public int getWidth() {
        return this.a;
    }

    public boolean isAdaptive() {
        return this.d;
    }

    public boolean isSmart() {
        return this.c.equals(l.e);
    }

    public void setAdaptive(boolean z) {
        this.d = z;
    }

    public void setContainerParams(ISContainerParams iSContainerParams) {
        if (l.a(iSContainerParams, this.a, this.f4914b)) {
            this.containerParams = iSContainerParams;
        }
    }

    public ISBannerSize(String str, int i, int i2) {
        this.c = str;
        this.a = i;
        this.f4914b = i2;
        this.containerParams = new ISContainerParams(i, i2);
    }
}
