package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class wd extends Lambda implements Function0 {
    public final /* synthetic */ yd a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public wd(yd ydVar) {
        super(0);
        this.a = ydVar;
    }

    public final Object invoke() {
        yd ydVar = this.a;
        return new td(ydVar, ydVar.i);
    }
}
