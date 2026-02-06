package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r2  reason: case insensitive filesystem */
public final class C5985r2 extends Lambda implements Function1 {
    public static final C5985r2 a = new C5985r2();

    public C5985r2() {
        super(1);
    }

    public final Object invoke(Object obj) {
        C5747b2 b2Var = (C5747b2) obj;
        C8255OooO0o0.OooOOO0(b2Var, NotificationCompat.CATEGORY_EVENT);
        int i = b2Var.a;
        if (i == 1 || i == 2) {
            C8255OooO0o0.OooOO0o(C6027u2.f(), "access$getTAG$p(...)");
            C6027u2.h.set(false);
        } else if (i != 10) {
            if (i != 11) {
                C8255OooO0o0.OooOO0o(C6027u2.f(), "access$getTAG$p(...)");
            } else if (!Boolean.parseBoolean(b2Var.f4463b)) {
                C6027u2.a.h();
            }
        } else if ("available".equals(b2Var.f4463b)) {
            C6027u2.a.h();
        }
        return Unit.INSTANCE;
    }
}
