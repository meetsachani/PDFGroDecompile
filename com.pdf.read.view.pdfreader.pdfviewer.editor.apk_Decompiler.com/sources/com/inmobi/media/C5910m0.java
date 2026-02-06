package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.m0  reason: case insensitive filesystem */
public final class C5910m0 extends Lambda implements Function0 {
    public final /* synthetic */ C5925n0 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5910m0(C5925n0 n0Var) {
        super(0);
        this.a = n0Var;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.a.h == qd.VISIBLE);
    }
}
