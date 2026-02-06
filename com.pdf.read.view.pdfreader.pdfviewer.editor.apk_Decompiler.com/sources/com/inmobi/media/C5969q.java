package com.inmobi.media;

import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.q  reason: case insensitive filesystem */
public final class C5969q extends Lambda implements Function1 {
    public final /* synthetic */ long a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5969q(long j) {
        super(1);
        this.a = j;
    }

    public final Object invoke(Object obj) {
        C5747b2 b2Var = (C5747b2) obj;
        C8255OooO0o0.OooOOO0(b2Var, "it");
        int i = b2Var.a;
        if (i != 101) {
            if (i == 102) {
                ScheduledFuture scheduledFuture = C5996s.f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                C5996s.f = null;
            }
        } else if (C5996s.f == null && C5996s.d.get()) {
            C5996s.a(this.a);
        }
        return Unit.INSTANCE;
    }
}
