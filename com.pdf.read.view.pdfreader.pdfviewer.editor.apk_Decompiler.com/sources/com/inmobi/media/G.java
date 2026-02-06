package com.inmobi.media;

import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class G extends Lambda implements Function0 {
    public final /* synthetic */ I a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G(I i) {
        super(0);
        this.a = i;
    }

    public final Object invoke() {
        ScheduledFuture scheduledFuture = this.a.j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        Pd pd = this.a.k;
        if (pd != null) {
            pd.a();
        }
        I i = this.a;
        i.k = null;
        i.j = null;
        i.a(new C5929n4(0.0f, (C5944o4) null, (ArrayList) null));
        return Unit.INSTANCE;
    }
}
