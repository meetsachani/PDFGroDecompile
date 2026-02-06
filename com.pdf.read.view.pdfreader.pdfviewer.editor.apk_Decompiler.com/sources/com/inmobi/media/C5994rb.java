package com.inmobi.media;

import com.ironsource.ko;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.rb  reason: case insensitive filesystem */
public abstract class C5994rb extends C5904l9 {
    public final AtomicBoolean A = new AtomicBoolean(false);
    public final int y;
    public final int z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5994rb(String str, Kc kc, String str2, int i, int i2) {
        super(ko.f4878b, str, kc, C6015t4.a(C6015t4.a, false, 1, (Object) null), (C5810f5) null, "application/x-www-form-urlencoded", 64);
        C8255OooO0o0.OooOOO0(str, "url");
        this.y = i;
        this.z = i2;
        this.m = str2;
    }
}
