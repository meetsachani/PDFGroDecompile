package androidx.compose.material;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1", f = "Slider.kt", l = {955}, m = "invokeSuspend")
final class SliderKt$rangeSliderPressDragModifier$1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0933OooO0OO $endInteractionSource;
    final /* synthetic */ o00000O $gestureEndAction;
    final /* synthetic */ boolean $isRtl;
    final /* synthetic */ float $maxPx;
    final /* synthetic */ o00000O $onDrag;
    final /* synthetic */ o00000O $rawOffsetEnd;
    final /* synthetic */ o00000O $rawOffsetStart;
    final /* synthetic */ C0933OooO0OO $startInteractionSource;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1", f = "Slider.kt", l = {956}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(oooOOOO, z, f, oooOooo2, o00000o, o00000o2, o00000o3, o00000o4, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                final C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
                OooOOOO oooOOOO = oooOOOO;
                final boolean z = z;
                final float f = f;
                final C0321OooOooo oooOooo = oooOooo2;
                final o00000O o00000o = o00000o;
                final o00000O o00000o2 = o00000o2;
                final o00000O o00000o3 = o00000o3;
                final o00000O o00000o4 = o00000o4;
                AnonymousClass1 r3 = new Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object>((C9872eyd3OXAZgV<? super AnonymousClass1>) null) {
                    private /* synthetic */ Object L$0;
                    int label;

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        AnonymousClass1 r0 = 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        public SliderKt$rangeSliderPressDragModifier$1(C0933OooO0OO oooO0OO, C0933OooO0OO oooO0OO2, o00000O o00000o, o00000O o00000o2, o00000O o00000o3, boolean z, float f, o00000O o00000o4, C9872eyd3OXAZgV<? super SliderKt$rangeSliderPressDragModifier$1> eyd3oxazgv) {
                            super(2, eyd3oxazgv);
                            this.$startInteractionSource = oooO0OO;
                            this.$endInteractionSource = oooO0OO2;
                            this.$rawOffsetStart = o00000o;
                            this.$rawOffsetEnd = o00000o2;
                            this.$onDrag = o00000o3;
                            this.$isRtl = z;
                            this.$maxPx = f;
                            this.$gestureEndAction = o00000o4;
                        }

                        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                            SliderKt$rangeSliderPressDragModifier$1 sliderKt$rangeSliderPressDragModifier$1 = new SliderKt$rangeSliderPressDragModifier$1(this.$startInteractionSource, this.$endInteractionSource, this.$rawOffsetStart, this.$rawOffsetEnd, this.$onDrag, this.$isRtl, this.$maxPx, this.$gestureEndAction, eyd3oxazgv);
                            sliderKt$rangeSliderPressDragModifier$1.L$0 = obj;
                            return sliderKt$rangeSliderPressDragModifier$1;
                        }

                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                Wja3o2vx62.Wja3o2vx62(obj);
                                final OooOOOO oooOOOO = (OooOOOO) this.L$0;
                                C0321OooOooo oooOooo = new C0321OooOooo(this.$startInteractionSource, this.$endInteractionSource, this.$rawOffsetStart, this.$rawOffsetEnd, this.$onDrag);
                                final boolean z = this.$isRtl;
                                final float f = this.$maxPx;
                                final o00000O o00000o = this.$rawOffsetStart;
                                final o00000O o00000o2 = this.$gestureEndAction;
                                final o00000O o00000o3 = this.$rawOffsetEnd;
                                final o00000O o00000o4 = this.$onDrag;
                                final C0321OooOooo oooOooo2 = oooOooo;
                                AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                                this.label = 1;
                                if (C6887OooO0oo.OooOo0O(r3, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else if (i == 1) {
                                Wja3o2vx62.Wja3o2vx62(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            return Unit.INSTANCE;
                        }

                        public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                            return ((SliderKt$rangeSliderPressDragModifier$1) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                        }
                    }
