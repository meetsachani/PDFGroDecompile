package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.nb  reason: case insensitive filesystem */
public final class C5936nb extends Lambda implements Function2 {
    public static final C5936nb a = new C5936nb();

    public C5936nb() {
        super(2);
    }

    public final Object invoke(Object obj, Object obj2) {
        C5921mb mbVar = (C5921mb) obj;
        long longValue = ((Number) obj2).longValue();
        C8255OooO0o0.OooOOO0(mbVar, "_request");
        C5951ob.a(mbVar, longValue);
        return Unit.INSTANCE;
    }
}
