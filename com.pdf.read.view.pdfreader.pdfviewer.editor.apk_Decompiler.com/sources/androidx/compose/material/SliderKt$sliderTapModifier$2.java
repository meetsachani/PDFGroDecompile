package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.R7N8DF4OVS;
import androidx.compose.ui.input.pointer.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.OooooO0.C0910OooO0O0;
import oOOO0O0O.OooooO0.C0915OooO0oO;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class SliderKt$sliderTapModifier$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C0910OooO0O0 $draggableState;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ o00000O $gestureEndAction;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ boolean $isRtl;
    final /* synthetic */ float $maxPx;
    final /* synthetic */ C3036Oooo0oO $pressOffset;
    final /* synthetic */ o00000O $rawOffset;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1", f = "Slider.kt", l = {882}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(z, f, oooo0oO, o00000o, eyd3OXAZgV, oooO0O02, o00000o2, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                final boolean z = z;
                final float f = f;
                final C3036Oooo0oO oooo0oO = oooo0oO;
                final o00000O o00000o = o00000o;
                AnonymousClass1 r3 = new Function3<C0915OooO0oO, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object>((C9872eyd3OXAZgV<? super AnonymousClass1>) null) {
                    /* synthetic */ long J$0;
                    private /* synthetic */ Object L$0;
                    int label;

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m174invoked4ec7I((C0915OooO0oO) obj, ((eyd3OXAZgV) obj2).OooO0OO(), (C9872eyd3OXAZgV) obj3);
                    }

                    /* renamed from: invoke-d-4ec7I  reason: not valid java name */
                    public final Object m174invoked4ec7I(C0915OooO0oO oooO0oO, long j, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                        AnonymousClass1 r0 = 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        public SliderKt$sliderTapModifier$2(boolean z, C0910OooO0O0 oooO0O0, C0933OooO0OO oooO0OO, float f, boolean z2, C3036Oooo0oO oooo0oO, o00000O o00000o, o00000O o00000o2) {
                            super(3);
                            this.$enabled = z;
                            this.$draggableState = oooO0O0;
                            this.$interactionSource = oooO0OO;
                            this.$maxPx = f;
                            this.$isRtl = z2;
                            this.$pressOffset = oooo0oO;
                            this.$rawOffset = o00000o;
                            this.$gestureEndAction = o00000o2;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
                        }

                        public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
                            C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
                            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                            dxDJysLV5r.o0ooOO0(1945228890);
                            if (this.$enabled) {
                                Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, 773894976, -492369756);
                                if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                                    cWbN6pumKk = C2371HISPj7KHQ7.DxDJysLV5r(C3017OooOo.SJowARcXwM(EmptyCoroutineContext.INSTANCE, dxDJysLV5r), dxDJysLV5r);
                                }
                                dxDJysLV5r.OooOo(false);
                                final C8365OooOo0 eyd3OXAZgV = ((R7N8DF4OVS) cWbN6pumKk).eyd3OXAZgV();
                                dxDJysLV5r.OooOo(false);
                                Object[] objArr = {this.$draggableState, this.$interactionSource, Float.valueOf(this.$maxPx), Boolean.valueOf(this.$isRtl)};
                                final boolean z = this.$isRtl;
                                final float f = this.$maxPx;
                                final C3036Oooo0oO oooo0oO = this.$pressOffset;
                                final o00000O o00000o = this.$rawOffset;
                                final C0910OooO0O0 oooO0O02 = this.$draggableState;
                                final o00000O o00000o2 = this.$gestureEndAction;
                                oooO0O0 = BsUTWEAMAI.DxDJysLV5r(oooO0O0, objArr, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null));
                            }
                            dxDJysLV5r.OooOo(false);
                            return oooO0O0;
                        }
                    }
