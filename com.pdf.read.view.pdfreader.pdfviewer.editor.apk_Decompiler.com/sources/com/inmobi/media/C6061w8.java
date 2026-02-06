package com.inmobi.media;

import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;

/* renamed from: com.inmobi.media.w8  reason: case insensitive filesystem */
public final class C6061w8 extends C5834h {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4587b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6061w8(C5834h hVar, JSONArray jSONArray, String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        super(hVar, jSONArray);
        C8255OooO0o0.OooOOO0(hVar, "ad");
        C8255OooO0o0.OooOOO0(str, "videoUrl");
        C8255OooO0o0.OooOOO0(str2, "videoDuration");
        C8255OooO0o0.OooOOO0(arrayList, "trackers");
        C8255OooO0o0.OooOOO0(arrayList2, "companionAds");
        this.a = str;
        this.f4587b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = arrayList2;
    }
}
