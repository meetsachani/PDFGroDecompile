package androidx.compose.foundation.relocation;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.Ooooooo.C1064R7N8DF4OVS;
import oOOO0O0O.Ooooooo.C1066eyd3OXAZgV;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.relocation.BringIntoViewResponderModifier$dispatchRequest$2", f = "BringIntoViewResponder.kt", l = {272}, m = "invokeSuspend")
final class BringIntoViewResponderModifier$dispatchRequest$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C1174OooO0Oo $layoutCoordinates;
    final /* synthetic */ DxDJysLV5r $localRect;
    final /* synthetic */ DxDJysLV5r $parentRect;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DxDJysLV5r this$0;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.relocation.BringIntoViewResponderModifier$dispatchRequest$2$1", f = "BringIntoViewResponder.kt", l = {267}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderModifier$dispatchRequest$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(dxDJysLV5r, dxDJysLV5r2, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C1064R7N8DF4OVS r7n8df4ovs = dxDJysLV5r.o0000OO0;
                if (r7n8df4ovs != null) {
                    DxDJysLV5r dxDJysLV5r = dxDJysLV5r2;
                    this.label = 1;
                    androidx.compose.foundation.gestures.HISPj7KHQ7 hISPj7KHQ7 = (androidx.compose.foundation.gestures.HISPj7KHQ7) r7n8df4ovs;
                    Object OooO0o0 = hISPj7KHQ7.OooO0o0(dxDJysLV5r, hISPj7KHQ7.SJowARcXwM(dxDJysLV5r), this);
                    if (OooO0o0 != coroutineSingletons) {
                        OooO0o0 = Unit.INSTANCE;
                    }
                    if (OooO0o0 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    C8255OooO0o0.Ooooo00("responder");
                    throw null;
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
    public BringIntoViewResponderModifier$dispatchRequest$2(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, C1174OooO0Oo oooO0Oo, DxDJysLV5r dxDJysLV5r3, C9872eyd3OXAZgV<? super BringIntoViewResponderModifier$dispatchRequest$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
        this.$parentRect = dxDJysLV5r2;
        this.$layoutCoordinates = oooO0Oo;
        this.$localRect = dxDJysLV5r3;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        BringIntoViewResponderModifier$dispatchRequest$2 bringIntoViewResponderModifier$dispatchRequest$2 = new BringIntoViewResponderModifier$dispatchRequest$2(this.this$0, this.$parentRect, this.$layoutCoordinates, this.$localRect, eyd3oxazgv);
        bringIntoViewResponderModifier$dispatchRequest$2.L$0 = obj;
        return bringIntoViewResponderModifier$dispatchRequest$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final DxDJysLV5r dxDJysLV5r = this.this$0;
            final DxDJysLV5r dxDJysLV5r2 = this.$localRect;
            HISPj7KHQ7.SJowARcXwM((C8365OooOo0) this.L$0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
            C1066eyd3OXAZgV OooO0O0 = this.this$0.OooO0O0();
            DxDJysLV5r dxDJysLV5r3 = this.$parentRect;
            C1174OooO0Oo oooO0Oo = this.$layoutCoordinates;
            this.label = 1;
            if (OooO0O0.R7N8DF4OVS(dxDJysLV5r3, oooO0Oo, this) == coroutineSingletons) {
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
        return ((BringIntoViewResponderModifier$dispatchRequest$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
