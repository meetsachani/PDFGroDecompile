package com.inmobi.media;

import com.google.android.gms.appset.AppSetIdInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.d1  reason: case insensitive filesystem */
public final class C5776d1 extends Lambda implements Function1 {
    public static final C5776d1 a = new C5776d1();

    public C5776d1() {
        super(1);
    }

    public final Object invoke(Object obj) {
        C5791e1.a = (AppSetIdInfo) obj;
        return Unit.INSTANCE;
    }
}
