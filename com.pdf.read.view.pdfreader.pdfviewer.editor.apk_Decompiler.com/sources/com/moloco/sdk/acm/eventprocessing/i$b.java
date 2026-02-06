package com.moloco.sdk.acm.eventprocessing;

import com.moloco.sdk.acm.BsUTWEAMAI;
import com.moloco.sdk.acm.DxDJysLV5r;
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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processCountEvent$2", f = "EventProcessor.kt", l = {49}, m = "invokeSuspend")
public final class i$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BsUTWEAMAI f4144b;
    public final /* synthetic */ DxDJysLV5r c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i$b(BsUTWEAMAI bsUTWEAMAI, DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super i$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f4144b = bsUTWEAMAI;
        this.c = dxDJysLV5r;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((i$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new i$b(this.f4144b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            BsUTWEAMAI bsUTWEAMAI = this.f4144b;
            String eyd3OXAZgV = this.c.eyd3OXAZgV();
            c cVar = c.COUNT;
            long HISPj7KHQ7 = (long) this.c.HISPj7KHQ7();
            List<BsUTWEAMAI> Wja3o2vx62 = this.c.Wja3o2vx62();
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(Wja3o2vx62, 10));
            for (BsUTWEAMAI BsUTWEAMAI : Wja3o2vx62) {
                arrayList.add(C6887OooO0oo.BsUTWEAMAI(BsUTWEAMAI));
            }
            this.a = 1;
            if (BsUTWEAMAI.HISPj7KHQ7(bsUTWEAMAI, eyd3OXAZgV, cVar, HISPj7KHQ7, arrayList, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
