package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7026OooOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class c0$a extends Lambda implements Function0<C8501OooooOo> {
    public final /* synthetic */ BsUTWEAMAI a;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.XenossBannerView$isAdDisplaying$2$1", f = "XenossBannerView.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function3<Boolean, Boolean, C9872eyd3OXAZgV<? super Boolean>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ boolean f6419b;
        public /* synthetic */ boolean c;

        public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(3, eyd3oxazgv);
        }

        @Nullable
        public final Object a(boolean z, boolean z2, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
            a aVar = new a(eyd3oxazgv);
            aVar.f6419b = z;
            aVar.c = z2;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (C9872eyd3OXAZgV) obj3);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                return Boolean.valueOf(this.f6419b && this.c);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0$a(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.a = bsUTWEAMAI;
    }

    @NotNull
    /* renamed from: a */
    public final C8501OooooOo invoke() {
        return BsUTWEAMAI.OooO0oo(new C7026OooOOo(this.a.isLoaded(), this.a.o0000Oo0, new a((C9872eyd3OXAZgV<? super a>) null)), this.a.o0000OO0, C8499OooooO0.Wja3o2vx62(), Boolean.FALSE);
    }
}
