package com.moloco.sdk.acm.eventprocessing;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.eventprocessing.RequestSchedulerTimer", f = "RequestSchedulerTimer.kt", l = {68}, m = "resetScheduleAndTriggerNewScheduledUpload")
public final class m$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4148b;
    public /* synthetic */ Object c;
    public final /* synthetic */ SJowARcXwM d;
    public int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m$a(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super m$a> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.d = sJowARcXwM;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.HISPj7KHQ7(this);
    }
}
