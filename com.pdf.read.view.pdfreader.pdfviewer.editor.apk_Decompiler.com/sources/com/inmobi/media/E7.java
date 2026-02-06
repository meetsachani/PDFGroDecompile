package com.inmobi.media;

import android.graphics.Point;
import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class E7 {
    public final Point a;

    /* renamed from: b  reason: collision with root package name */
    public final Point f4346b;
    public final Point c;
    public final Point d;
    public final String e;
    public final String f;
    public final String g;
    public final float h;
    public final String i;
    public final String j;
    public final C5963p8 k;

    public E7() {
        this.a = new Point(0, 0);
        this.c = new Point(0, 0);
        this.f4346b = new Point(0, 0);
        this.d = new Point(0, 0);
        this.e = "none";
        this.f = "straight";
        this.h = 10.0f;
        this.i = "#ff000000";
        this.j = "#00000000";
        this.g = "fill";
        this.k = null;
    }

    public String a() {
        String str = this.j;
        Locale locale = Locale.US;
        return OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
    }

    public E7(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, String str4, String str5, C5963p8 p8Var) {
        C8255OooO0o0.OooOOO0(str, "contentMode");
        C8255OooO0o0.OooOOO0(str2, "borderStrokeStyle");
        C8255OooO0o0.OooOOO0(str3, "borderCornerStyle");
        C8255OooO0o0.OooOOO0(str4, "borderColor");
        C8255OooO0o0.OooOOO0(str5, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        this.a = new Point(i4, i5);
        this.f4346b = new Point(i8, i9);
        this.c = new Point(i2, i3);
        this.d = new Point(i6, i7);
        this.e = str2;
        this.f = str3;
        this.h = 10.0f;
        this.g = str;
        this.i = str4.length() == 0 ? "#ff000000" : str4;
        this.j = str5.length() == 0 ? "#00000000" : str5;
        this.k = p8Var;
    }
}
