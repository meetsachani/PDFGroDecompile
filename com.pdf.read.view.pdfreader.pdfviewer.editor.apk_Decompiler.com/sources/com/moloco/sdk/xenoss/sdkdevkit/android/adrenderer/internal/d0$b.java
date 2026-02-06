package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.MolocoLogger;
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

public final class d0$b extends Lambda implements Function0<C8501OooooOo> {
    public final /* synthetic */ C6915OooO0Oo a;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$isAdDisplaying$2$1", f = "TemplateFullscreenAd.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function3<Boolean, Boolean, C9872eyd3OXAZgV<? super Boolean>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ boolean f6449b;
        public /* synthetic */ boolean c;

        public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(3, eyd3oxazgv);
        }

        @Nullable
        public final Object a(boolean z, boolean z2, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
            a aVar = new a(eyd3oxazgv);
            aVar.f6449b = z;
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
                boolean z = this.f6449b;
                boolean z2 = this.c;
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                StringBuilder sb = new StringBuilder("isAdDisplaying final: ");
                boolean z3 = false;
                sb.append(z && z2);
                sb.append(", _isAdDisplaying: ");
                sb.append(z);
                sb.append(", webViewIsDisplaying: ");
                sb.append(z2);
                MolocoLogger.info$default(molocoLogger, "TemplateFullscreenAd", sb.toString(), (Throwable) null, false, 12, (Object) null);
                if (z && z2) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d0$b(C6915OooO0Oo oooO0Oo) {
        super(0);
        this.a = oooO0Oo;
    }

    @NotNull
    /* renamed from: a */
    public final C8501OooooOo invoke() {
        C6915OooO0Oo oooO0Oo = this.a;
        return BsUTWEAMAI.OooO0oo(new C7026OooOOo(oooO0Oo.o0000OoO, oooO0Oo.o0000Oo.m(), new a((C9872eyd3OXAZgV<? super a>) null)), this.a.o0000OOO, C8499OooooO0.Wja3o2vx62(), Boolean.FALSE);
    }
}
