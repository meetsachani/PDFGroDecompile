package androidx.compose.animation.core;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0833HISPj7KHQ7;
import oOOO0O0O.Ooooo00.C0867Oooo0O0;
import oOOO0O0O.Ooooo00.C0880OyIbF7L6XB;
import oOOO0O0O.Ooooo00.C0883Wja3o2vx62;
import oOOO0O0O.Ooooo00.C0885eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", l = {291}, m = "invokeSuspend")
final class Animatable$runAnimation$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super C0883Wja3o2vx62>, Object> {
    final /* synthetic */ C0833HISPj7KHQ7 $animation;
    final /* synthetic */ Function1<HISPj7KHQ7, Unit> $block;
    final /* synthetic */ Object $initialVelocity;
    final /* synthetic */ long $startTime;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Animatable$runAnimation$2(HISPj7KHQ7 hISPj7KHQ7, Object obj, C0833HISPj7KHQ7 hISPj7KHQ72, long j, Function1<? super HISPj7KHQ7, Unit> function1, C9872eyd3OXAZgV<? super Animatable$runAnimation$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
        this.$initialVelocity = obj;
        this.$animation = hISPj7KHQ72;
        this.$startTime = j;
        this.$block = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Animatable$runAnimation$2(this.this$0, this.$initialVelocity, this.$animation, this.$startTime, this.$block, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        C0831BsUTWEAMAI bsUTWEAMAI;
        Ref$BooleanRef ref$BooleanRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.this$0.cWbN6pumKk().OooO0Oo((C0880OyIbF7L6XB) ((C0867Oooo0O0) this.this$0.OyIbF7L6XB()).Wja3o2vx62().invoke(this.$initialVelocity));
            HISPj7KHQ7.eyd3OXAZgV(this.this$0, this.$animation.cWbN6pumKk());
            this.this$0.OooO0OO(true);
            C0831BsUTWEAMAI cWbN6pumKk = this.this$0.cWbN6pumKk();
            final C0831BsUTWEAMAI bsUTWEAMAI2 = new C0831BsUTWEAMAI(cWbN6pumKk.DxDJysLV5r(), cWbN6pumKk.getValue(), C3595DxDJysLV5r.OooOOOO(cWbN6pumKk.R7N8DF4OVS()), cWbN6pumKk.eyd3OXAZgV(), Long.MIN_VALUE, cWbN6pumKk.cWbN6pumKk());
            final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            C0833HISPj7KHQ7 hISPj7KHQ7 = this.$animation;
            long j = this.$startTime;
            final HISPj7KHQ7 hISPj7KHQ72 = this.this$0;
            final Function1<HISPj7KHQ7, Unit> function1 = this.$block;
            AnonymousClass1 r9 = new Function1<C0885eyd3OXAZgV, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((C0885eyd3OXAZgV) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(C0885eyd3OXAZgV eyd3oxazgv) {
                    C8255OooO0o0.OooOOO0(eyd3oxazgv, "$this$animate");
                    BsUTWEAMAI.OooO0Oo(eyd3oxazgv, hISPj7KHQ72.cWbN6pumKk());
                    Object HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ72, eyd3oxazgv.BsUTWEAMAI());
                    if (!C8255OooO0o0.OooO0o(HISPj7KHQ7, eyd3oxazgv.BsUTWEAMAI())) {
                        hISPj7KHQ72.cWbN6pumKk().OooO0OO(HISPj7KHQ7);
                        bsUTWEAMAI2.OooO0OO(HISPj7KHQ7);
                        Function1<HISPj7KHQ7, Unit> function1 = function1;
                        if (function1 != null) {
                            function1.invoke(hISPj7KHQ72);
                        }
                        eyd3oxazgv.HISPj7KHQ7();
                        ref$BooleanRef2.element = true;
                        return;
                    }
                    Function1<HISPj7KHQ7, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(hISPj7KHQ72);
                    }
                }
            };
            this.L$0 = bsUTWEAMAI2;
            this.L$1 = ref$BooleanRef2;
            this.label = 1;
            AnonymousClass1 r5 = r9;
            C0831BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI2;
            if (BsUTWEAMAI.HISPj7KHQ7(bsUTWEAMAI2, hISPj7KHQ7, j, r5, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$BooleanRef = ref$BooleanRef2;
            bsUTWEAMAI = bsUTWEAMAI3;
        } else if (i == 1) {
            ref$BooleanRef = (Ref$BooleanRef) this.L$1;
            bsUTWEAMAI = (C0831BsUTWEAMAI) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (CancellationException e) {
                HISPj7KHQ7.Wja3o2vx62(this.this$0);
                throw e;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AnimationEndReason animationEndReason = ref$BooleanRef.element ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
        HISPj7KHQ7.Wja3o2vx62(this.this$0);
        return new C0883Wja3o2vx62(bsUTWEAMAI, animationEndReason);
    }

    public final Object invoke(C9872eyd3OXAZgV<? super C0883Wja3o2vx62> eyd3oxazgv) {
        return ((Animatable$runAnimation$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
