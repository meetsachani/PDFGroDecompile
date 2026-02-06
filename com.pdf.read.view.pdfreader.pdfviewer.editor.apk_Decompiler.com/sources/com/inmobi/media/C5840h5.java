package com.inmobi.media;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.h5  reason: case insensitive filesystem */
public final class C5840h5 extends Lambda implements Function1 {
    public final /* synthetic */ ArrayList a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5840h5(ArrayList arrayList) {
        super(1);
        this.a = arrayList;
    }

    public final Object invoke(Object obj) {
        D5 d5 = (D5) obj;
        C8255OooO0o0.OooOOO0(d5, "it");
        this.a.add(new H5(d5));
        return Unit.INSTANCE;
    }
}
