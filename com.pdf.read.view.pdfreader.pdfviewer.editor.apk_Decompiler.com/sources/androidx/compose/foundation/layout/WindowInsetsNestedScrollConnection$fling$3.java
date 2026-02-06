package androidx.compose.foundation.layout;

import android.view.WindowInsetsAnimationController;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3", f = "WindowInsetsConnection.android.kt", l = {}, m = "invokeSuspend")
final class WindowInsetsNestedScrollConnection$fling$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ WindowInsetsAnimationController $animationController;
    final /* synthetic */ int $current;
    final /* synthetic */ float $flingAmount;
    final /* synthetic */ int $target;
    final /* synthetic */ boolean $targetShown;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OooOOO0 this$0;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1", f = "WindowInsetsConnection.android.kt", l = {358}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(i, i2, f, windowInsetsAnimationController, z, oooOOO02, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                androidx.compose.animation.core.HISPj7KHQ7 Wja3o2vx62 = SJowARcXwM.Wja3o2vx62((float) i);
                Float f = new Float((float) i2);
                Float f2 = new Float(f);
                final OooOOO0 oooOOO0 = oooOOO02;
                AnonymousClass1 r7 = new Function1<androidx.compose.animation.core.HISPj7KHQ7, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.HISPj7KHQ7) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.core.HISPj7KHQ7 hISPj7KHQ7) {
                        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$animateTo");
                        OooOOO0.HISPj7KHQ7(oooOOO0, ((Number) hISPj7KHQ7.OooO00o()).floatValue());
                    }
                };
                this.label = 1;
                if (androidx.compose.animation.core.HISPj7KHQ7.BsUTWEAMAI(Wja3o2vx62, f, (C0832DxDJysLV5r) null, f2, r7, this, 2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            windowInsetsAnimationController.finish(z);
            oooOOO02.animationController = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowInsetsNestedScrollConnection$fling$3(OooOOO0 oooOOO0, int i, int i2, float f, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, C9872eyd3OXAZgV<? super WindowInsetsNestedScrollConnection$fling$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooOOO0;
        this.$current = i;
        this.$target = i2;
        this.$flingAmount = f;
        this.$animationController = windowInsetsAnimationController;
        this.$targetShown = z;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        WindowInsetsNestedScrollConnection$fling$3 windowInsetsNestedScrollConnection$fling$3 = new WindowInsetsNestedScrollConnection$fling$3(this.this$0, this.$current, this.$target, this.$flingAmount, this.$animationController, this.$targetShown, eyd3oxazgv);
        windowInsetsNestedScrollConnection$fling$3.L$0 = obj;
        return windowInsetsNestedScrollConnection$fling$3;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOO0 oooOOO0 = this.this$0;
            final int i = this.$current;
            final int i2 = this.$target;
            final float f = this.$flingAmount;
            final WindowInsetsAnimationController windowInsetsAnimationController = this.$animationController;
            final boolean z = this.$targetShown;
            final OooOOO0 oooOOO02 = oooOOO0;
            oooOOO0.animationJob = HISPj7KHQ7.SJowARcXwM((C8365OooOo0) this.L$0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowInsetsNestedScrollConnection$fling$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
