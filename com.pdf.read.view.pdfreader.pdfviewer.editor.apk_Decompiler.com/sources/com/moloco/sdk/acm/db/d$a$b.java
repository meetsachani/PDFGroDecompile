package com.moloco.sdk.acm.db;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.db.MetricsDAO$DefaultImpls", f = "MetricsDAO.kt", l = {69, 70}, m = "resetDatabase")
public final class d$a$b extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f4142b;
    public int c;

    public d$a$b(C9872eyd3OXAZgV<? super d$a$b> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f4142b = obj;
        int i = (this.c | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.c = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i != 0) {
            if (i == 1) {
                SJowARcXwM sJowARcXwM = (SJowARcXwM) this.a;
                Wja3o2vx62.Wja3o2vx62(obj);
                this.a = null;
                this.c = 2;
                sJowARcXwM.getClass();
                if (C2495eyd3OXAZgV.HISPj7KHQ7.HISPj7KHQ7(sJowARcXwM.HISPj7KHQ7, true, new R7N8DF4OVS(sJowARcXwM, 0), this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 2) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
        Wja3o2vx62.Wja3o2vx62(obj);
        this.a = null;
        this.c = 1;
        throw null;
    }
}
