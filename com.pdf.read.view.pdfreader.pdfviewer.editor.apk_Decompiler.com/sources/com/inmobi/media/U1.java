package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class U1 extends Lambda implements Function0 {
    public final /* synthetic */ V1 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public U1(V1 v1) {
        super(0);
        this.a = v1;
    }

    public final Object invoke() {
        return this.a.f();
    }
}
