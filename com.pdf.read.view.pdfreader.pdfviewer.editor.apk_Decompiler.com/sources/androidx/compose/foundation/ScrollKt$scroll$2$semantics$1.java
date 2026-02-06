package androidx.compose.foundation;

import androidx.compose.foundation.gestures.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o0000o0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class ScrollKt$scroll$2$semantics$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ C8365OooOo0 $coroutineScope;
    final /* synthetic */ boolean $isScrollable;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ boolean $reverseScrolling;
    final /* synthetic */ C0290OooO0Oo $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollKt$scroll$2$semantics$1(boolean z, boolean z2, boolean z3, C0290OooO0Oo oooO0Oo, C8365OooOo0 oooOo0) {
        super(1);
        this.$reverseScrolling = z;
        this.$isVertical = z2;
        this.$isScrollable = z3;
        this.$state = oooO0Oo;
        this.$coroutineScope = oooOo0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(new ScrollKt$scroll$2$semantics$1$accessibilityScrollState$1(this.$state), new ScrollKt$scroll$2$semantics$1$accessibilityScrollState$2(this.$state), this.$reverseScrolling);
        if (this.$isVertical) {
            OooO0OO.OooOOO(oooO0Oo, r7n8df4ovs);
        } else {
            OooO0OO.OooO0Oo(oooO0Oo, r7n8df4ovs);
        }
        if (this.$isScrollable) {
            final C8365OooOo0 oooOo0 = this.$coroutineScope;
            final boolean z = this.$isVertical;
            final C0290OooO0Oo oooO0Oo2 = this.$state;
            OooO0OO.cWbN6pumKk(oooO0Oo, new Function2<Float, Float, Boolean>() {

                @C8241eyd3OXAZgV(c = "androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1", f = "Scroll.kt", l = {276, 278}, m = "invokeSuspend")
                /* renamed from: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1  reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
                    int label;

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        return new AnonymousClass1(z, oooO0Oo, f3, f4, eyd3oxazgv);
                    }

                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            Wja3o2vx62.Wja3o2vx62(obj);
                            if (z) {
                                C0290OooO0Oo oooO0Oo = oooO0Oo;
                                float f = f3;
                                this.label = 1;
                                if (cWbN6pumKk.R7N8DF4OVS(oooO0Oo, f, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                C0290OooO0Oo oooO0Oo2 = oooO0Oo;
                                float f2 = f4;
                                this.label = 2;
                                if (cWbN6pumKk.R7N8DF4OVS(oooO0Oo2, f2, this) == coroutineSingletons) {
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

                    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                        return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                }

                public final Boolean invoke(float f, float f2) {
                    C8365OooOo0 oooOo0 = oooOo0;
                    final boolean z = z;
                    final C0290OooO0Oo oooO0Oo = oooO0Oo2;
                    final float f3 = f2;
                    final float f4 = f;
                    HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
                    return Boolean.TRUE;
                }
            });
        }
    }
}
