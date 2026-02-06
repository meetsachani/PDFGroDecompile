package com.inmobi.media;

import android.content.Context;
import android.widget.FrameLayout;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.k8  reason: case insensitive filesystem */
public abstract class C5888k8 extends FrameLayout {
    public final byte a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5888k8(Context context, byte b2) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        this.a = b2;
    }

    public abstract void a(H7 h7, C5903l8 l8Var, int i, int i2, C5783d8 d8Var);

    public final byte getType() {
        return this.a;
    }
}
