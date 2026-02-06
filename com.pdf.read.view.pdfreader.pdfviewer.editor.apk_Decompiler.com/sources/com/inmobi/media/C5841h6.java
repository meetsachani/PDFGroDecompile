package com.inmobi.media;

import kotlin.enums.HISPj7KHQ7;

/* renamed from: com.inmobi.media.h6  reason: case insensitive filesystem */
public enum C5841h6 {
    LPClickStart("clickStartCalled", "sdk_click_detected", 0),
    LPStartFailed("landingsStartFailed", "valid_click_failed", 1),
    LPStartSuccess("landingsStartSuccess", "browser_open_success", 2),
    LPBrowserOpenFailed("browserOpenFailed", "browser_open_failed", 2),
    LPPageStart("landingsPageStarted", "on_page_started", 3),
    LPCompleteSuccess("landingsCompleteSuccess", "landing_success", 4),
    LPCompleteFailed("landingsCompleteFailed", "landing_failed", 4);
    
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4506b;
    public final int c;

    static {
        C5841h6[] h6VarArr;
        HISPj7KHQ7.HISPj7KHQ7(h6VarArr);
    }

    /* access modifiers changed from: public */
    C5841h6(String str, String str2, int i) {
        this.a = str;
        this.f4506b = str2;
        this.c = i;
    }
}
