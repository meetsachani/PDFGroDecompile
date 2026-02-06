package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.p  reason: case insensitive filesystem */
public final class C5954p extends Lambda implements Function0 {
    public final /* synthetic */ Context a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5954p(Context context) {
        super(0);
        this.a = context;
    }

    public final Object invoke() {
        C5924n nVar = C5996s.c;
        if (nVar != null) {
            C6097z2.a(new C5939o(this.a, nVar));
            C5996s.c = null;
        }
        ScheduledFuture scheduledFuture = C5996s.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        C5969q qVar = C5996s.h;
        if (qVar != null) {
            Kb.f().a((Function1) qVar);
        }
        C5996s.h = null;
        C5996s.f = null;
        return Unit.INSTANCE;
    }
}
