package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.f9  reason: case insensitive filesystem */
public final class C5814f9 extends D7 {
    public final boolean x;
    public String y;
    public boolean z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5814f9(String str, String str2, E7 e7, String str3, boolean z2) {
        super(str, str2, "WEBVIEW", e7, 16);
        C8255OooO0o0.OooOOO0(str, "assetId");
        C8255OooO0o0.OooOOO0(str2, "assetName");
        C8255OooO0o0.OooOOO0(e7, "assetStyle");
        C8255OooO0o0.OooOOO0(str3, "textValue");
        this.x = z2;
        this.e = str3;
    }

    public final void b() {
        this.z = true;
    }

    public final void e(String str) {
        this.y = str;
    }
}
