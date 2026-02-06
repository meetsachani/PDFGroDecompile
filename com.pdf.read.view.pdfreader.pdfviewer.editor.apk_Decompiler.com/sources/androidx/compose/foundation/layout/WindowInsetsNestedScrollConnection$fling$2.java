package androidx.compose.foundation.layout;

import android.view.WindowInsetsAnimationController;
import androidx.compose.animation.core.BsUTWEAMAI;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.OooooOo.C0984Oooo0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2", f = "WindowInsetsConnection.android.kt", l = {348}, m = "invokeSuspend")
final class WindowInsetsNestedScrollConnection$fling$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ WindowInsetsAnimationController $animationController;
    final /* synthetic */ int $current;
    final /* synthetic */ Ref$FloatRef $endVelocity;
    final /* synthetic */ float $flingAmount;
    final /* synthetic */ int $hidden;
    final /* synthetic */ int $shown;
    final /* synthetic */ C0984Oooo0OO $spec;
    final /* synthetic */ boolean $targetShown;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OooOOO0 this$0;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1", f = "WindowInsetsConnection.android.kt", l = {332}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(i2, f, oooo0OO, i3, i4, oooOOO02, ref$FloatRef, windowInsetsAnimationController, z, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                float f = f;
                C0984Oooo0OO oooo0OO = oooo0OO;
                final int i2 = i3;
                final int i3 = i4;
                final OooOOO0 oooOOO0 = oooOOO02;
                final Ref$FloatRef ref$FloatRef = ref$FloatRef;
                final WindowInsetsAnimationController windowInsetsAnimationController = windowInsetsAnimationController;
                final boolean z = z;
                AnonymousClass1 r4 = new Function2<Float, Float, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(float f, float f2) {
                        float f3 = (float) i2;
                        if (f > ((float) i3) || f3 > f) {
                            ref$FloatRef.element = f2;
                            windowInsetsAnimationController.finish(z);
                            oooOOO0.animationController = null;
                            C8395OoooOoO Wja3o2vx62 = oooOOO0.animationJob;
                            if (Wja3o2vx62 != null) {
                                Wja3o2vx62.Wja3o2vx62((CancellationException) null);
                                return;
                            }
                            return;
                        }
                        OooOOO0.HISPj7KHQ7(oooOOO0, f);
                    }
                };
                this.label = 1;
                if (BsUTWEAMAI.eyd3OXAZgV((float) i2, f, oooo0OO, r4, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowInsetsNestedScrollConnection$fling$2(OooOOO0 oooOOO0, int i, float f, C0984Oooo0OO oooo0OO, int i2, int i3, Ref$FloatRef ref$FloatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, C9872eyd3OXAZgV<? super WindowInsetsNestedScrollConnection$fling$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooOOO0;
        this.$current = i;
        this.$flingAmount = f;
        this.$spec = oooo0OO;
        this.$hidden = i2;
        this.$shown = i3;
        this.$endVelocity = ref$FloatRef;
        this.$animationController = windowInsetsAnimationController;
        this.$targetShown = z;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        WindowInsetsNestedScrollConnection$fling$2 windowInsetsNestedScrollConnection$fling$2 = new WindowInsetsNestedScrollConnection$fling$2(this.this$0, this.$current, this.$flingAmount, this.$spec, this.$hidden, this.$shown, this.$endVelocity, this.$animationController, this.$targetShown, eyd3oxazgv);
        windowInsetsNestedScrollConnection$fling$2.L$0 = obj;
        return windowInsetsNestedScrollConnection$fling$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOO0 oooOOO0 = this.this$0;
            final int i2 = this.$current;
            final float f = this.$flingAmount;
            final C0984Oooo0OO oooo0OO = this.$spec;
            final int i3 = this.$hidden;
            final int i4 = this.$shown;
            final Ref$FloatRef ref$FloatRef = this.$endVelocity;
            final WindowInsetsAnimationController windowInsetsAnimationController = this.$animationController;
            final OooOOO0 oooOOO02 = oooOOO0;
            AnonymousClass1 r4 = r5;
            final boolean z = this.$targetShown;
            AnonymousClass1 r5 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            oooOOO0.animationJob = HISPj7KHQ7.SJowARcXwM((C8365OooOo0) this.L$0, (C9869SJowARcXwM) null, (CoroutineStart) null, r4, 3);
            C8395OoooOoO Wja3o2vx62 = this.this$0.animationJob;
            if (Wja3o2vx62 != null) {
                this.label = 1;
                if (Wja3o2vx62.OoooOoO(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.animationJob = null;
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowInsetsNestedScrollConnection$fling$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
