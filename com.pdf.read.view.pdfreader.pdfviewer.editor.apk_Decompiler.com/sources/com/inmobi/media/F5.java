package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class F5 extends Lambda implements Function0 {
    public final /* synthetic */ H5 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F5(H5 h5) {
        super(0);
        this.a = h5;
    }

    public final Object invoke() {
        N6.a(this.a.a.c.a);
        Db.d().a(this.a.a.c);
        return Unit.INSTANCE;
    }
}
