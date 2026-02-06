package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.p1  reason: case insensitive filesystem */
public final class C5956p1 extends Lambda implements Function1 {
    public static final C5956p1 a = new C5956p1();

    public C5956p1() {
        super(1);
    }

    public final Object invoke(Object obj) {
        C5747b2 b2Var = (C5747b2) obj;
        C8255OooO0o0.OooOOO0(b2Var, NotificationCompat.CATEGORY_EVENT);
        int i = b2Var.a;
        if (i == 1 || i == 2) {
            C5984r1.m.set(false);
        } else if (i != 10) {
            C5984r1 r1Var = C5984r1.a;
        } else if ("available".equals(b2Var.f4463b)) {
            C5984r1 r1Var2 = C5984r1.a;
            if (!C5984r1.j.get()) {
                r1Var2.c();
            }
        } else {
            C5984r1.d();
        }
        return Unit.INSTANCE;
    }
}
