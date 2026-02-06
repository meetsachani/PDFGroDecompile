package com.moloco.sdk.acm.eventprocessing;

import com.moloco.sdk.acm.BsUTWEAMAI;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.acm.db.c;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processTimerEvent$2", f = "EventProcessor.kt", l = {58, 60}, m = "invokeSuspend")
public final class i$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SJowARcXwM f4146b;
    public final /* synthetic */ BsUTWEAMAI c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i$d(SJowARcXwM sJowARcXwM, BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super i$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f4146b = sJowARcXwM;
        this.c = bsUTWEAMAI;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((i$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new i$d(this.f4146b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (this.f4146b.eyd3OXAZgV() > 0) {
                BsUTWEAMAI bsUTWEAMAI = this.c;
                String Wja3o2vx62 = this.f4146b.Wja3o2vx62();
                c cVar = c.TIMER;
                long eyd3OXAZgV = this.f4146b.eyd3OXAZgV();
                List<BsUTWEAMAI> HISPj7KHQ7 = this.f4146b.HISPj7KHQ7();
                ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(HISPj7KHQ7, 10));
                for (BsUTWEAMAI BsUTWEAMAI : HISPj7KHQ7) {
                    arrayList.add(C6887OooO0oo.BsUTWEAMAI(BsUTWEAMAI));
                }
                this.a = 1;
                if (BsUTWEAMAI.HISPj7KHQ7(bsUTWEAMAI, Wja3o2vx62, cVar, eyd3OXAZgV, arrayList, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                BsUTWEAMAI bsUTWEAMAI2 = this.c;
                String str = "negative_time_" + this.f4146b.Wja3o2vx62();
                c cVar2 = c.TIMER;
                long eyd3OXAZgV2 = this.f4146b.eyd3OXAZgV();
                List<BsUTWEAMAI> HISPj7KHQ72 = this.f4146b.HISPj7KHQ7();
                ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(HISPj7KHQ72, 10));
                for (BsUTWEAMAI BsUTWEAMAI2 : HISPj7KHQ72) {
                    arrayList2.add(C6887OooO0oo.BsUTWEAMAI(BsUTWEAMAI2));
                }
                this.a = 2;
                if (BsUTWEAMAI.HISPj7KHQ7(bsUTWEAMAI2, str, cVar2, eyd3OXAZgV2, arrayList2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1 || i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
