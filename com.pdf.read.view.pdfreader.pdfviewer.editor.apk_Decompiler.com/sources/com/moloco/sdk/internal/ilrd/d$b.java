package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdScheduler$schedule$2", f = "IlrdScheduler.kt", l = {54}, m = "invokeSuspend")
public final class d$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0OO f6289b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Function1<C9872eyd3OXAZgV<? super Unit>, Object> d;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdScheduler$schedule$2$1", f = "IlrdScheduler.kt", l = {59}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ OooO0OO f6290b;
        public final /* synthetic */ Function1<C9872eyd3OXAZgV<? super Unit>, Object> c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(OooO0OO oooO0OO, Function1<? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function1, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6290b = oooO0OO;
            this.c = function1;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6290b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Task "), this.f6290b.eyd3OXAZgV, " invoked"), (Throwable) null, false, 12, (Object) null);
                Function1<C9872eyd3OXAZgV<? super Unit>, Object> function1 = this.c;
                this.a = 1;
                if (function1.invoke(this) == coroutineSingletons) {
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

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$b(OooO0OO oooO0OO, long j, Function1<? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function1, C9872eyd3OXAZgV<? super d$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6289b = oooO0OO;
        this.c = j;
        this.d = function1;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new d$b(this.f6289b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO0OO oooO0OO = this.f6289b;
            SimpleDateFormat simpleDateFormat = oooO0OO.BsUTWEAMAI;
            oooO0OO.Wja3o2vx62.getClass();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", C0810OooO0o.OooOO0O(new StringBuilder("Task "), this.f6289b.eyd3OXAZgV, " scheduled at ", simpleDateFormat.format(new Long(C8326HISPj7KHQ7.R7N8DF4OVS(this.c) + System.currentTimeMillis()))), (Throwable) null, false, 12, (Object) null);
            long j = this.c;
            this.a = 1;
            Object DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ7.OooO0OO(j), this);
            if (DxDJysLV5r != coroutineSingletons) {
                DxDJysLV5r = Unit.INSTANCE;
            }
            if (DxDJysLV5r == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooO0OO oooO0OO2 = this.f6289b;
        HISPj7KHQ7.SJowARcXwM(oooO0OO2.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new a(oooO0OO2, this.d, (C9872eyd3OXAZgV<? super a>) null), 3);
        return Unit.INSTANCE;
    }
}
