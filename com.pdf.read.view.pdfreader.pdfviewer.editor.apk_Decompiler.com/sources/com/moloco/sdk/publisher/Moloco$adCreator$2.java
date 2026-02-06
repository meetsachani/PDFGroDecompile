package com.moloco.sdk.publisher;

import com.moloco.sdk.internal.publisher.BsUTWEAMAI;
import com.moloco.sdk.internal.publisher.OooOo00;
import com.moloco.sdk.internal.publisher.eyd3OXAZgV;
import com.moloco.sdk.service_locator.SJowARcXwM;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Moloco$adCreator$2 extends Lambda implements Function0<eyd3OXAZgV> {
    public static final Moloco$adCreator$2 INSTANCE = new Moloco$adCreator$2();

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.publisher.Moloco$adCreator$2$1", f = "Moloco.kt", l = {425}, m = "invokeSuspend")
    /* renamed from: com.moloco.sdk.publisher.Moloco$adCreator$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super com.moloco.sdk.internal.BsUTWEAMAI>, Object> {
        int label;

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                OooOo00 access$getInitializationHandler = Moloco.INSTANCE.getInitializationHandler();
                this.label = 1;
                obj = access$getInitializationHandler.eyd3OXAZgV(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        @Nullable
        public final Object invoke(@Nullable C9872eyd3OXAZgV<? super com.moloco.sdk.internal.BsUTWEAMAI> eyd3oxazgv) {
            return ((AnonymousClass1) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Moloco$adCreator$2() {
        super(0);
    }

    @NotNull
    public final eyd3OXAZgV invoke() {
        return new eyd3OXAZgV(Moloco.INSTANCE.getInitializationHandler().eyd3OXAZgV, SJowARcXwM.Wja3o2vx62(), new BsUTWEAMAI(), new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null));
    }
}
