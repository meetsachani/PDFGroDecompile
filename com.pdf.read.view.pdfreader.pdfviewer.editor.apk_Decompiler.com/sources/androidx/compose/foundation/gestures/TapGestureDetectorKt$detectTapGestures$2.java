package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.OooooO0.C0915OooO0oO;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", l = {92}, m = "invokeSuspend")
final class TapGestureDetectorKt$detectTapGestures$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<eyd3OXAZgV, Unit> $onDoubleTap;
    final /* synthetic */ Function1<eyd3OXAZgV, Unit> $onLongPress;
    final /* synthetic */ Function3<C0915OooO0oO, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> $onPress;
    final /* synthetic */ Function1<eyd3OXAZgV, Unit> $onTap;
    final /* synthetic */ OooOOOO $this_detectTapGestures;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", l = {93}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(oyIbF7L6XB, function3, oooOo0, function1, function12, function13, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                final OyIbF7L6XB oyIbF7L6XB = oyIbF7L6XB;
                final Function3<C0915OooO0oO, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> function3 = function3;
                final C8365OooOo0 oooOo0 = oooOo0;
                final Function1<eyd3OXAZgV, Unit> function1 = function1;
                final Function1<eyd3OXAZgV, Unit> function12 = function12;
                final Function1<eyd3OXAZgV, Unit> function13 = function13;
                AnonymousClass1 r3 = new Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object>((C9872eyd3OXAZgV<? super AnonymousClass1>) null) {
                    long J$0;
                    private /* synthetic */ Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        AnonymousClass1 r0 = 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        public TapGestureDetectorKt$detectTapGestures$2(OooOOOO oooOOOO, Function3<? super C0915OooO0oO, ? super eyd3OXAZgV, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function3, Function1<? super eyd3OXAZgV, Unit> function1, Function1<? super eyd3OXAZgV, Unit> function12, Function1<? super eyd3OXAZgV, Unit> function13, C9872eyd3OXAZgV<? super TapGestureDetectorKt$detectTapGestures$2> eyd3oxazgv) {
                            super(2, eyd3oxazgv);
                            this.$this_detectTapGestures = oooOOOO;
                            this.$onPress = function3;
                            this.$onLongPress = function1;
                            this.$onDoubleTap = function12;
                            this.$onTap = function13;
                        }

                        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                            TapGestureDetectorKt$detectTapGestures$2 tapGestureDetectorKt$detectTapGestures$2 = new TapGestureDetectorKt$detectTapGestures$2(this.$this_detectTapGestures, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, eyd3oxazgv);
                            tapGestureDetectorKt$detectTapGestures$2.L$0 = obj;
                            return tapGestureDetectorKt$detectTapGestures$2;
                        }

                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                Wja3o2vx62.Wja3o2vx62(obj);
                                final C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
                                final OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(this.$this_detectTapGestures);
                                OooOOOO oooOOOO = this.$this_detectTapGestures;
                                final Function3<C0915OooO0oO, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> function3 = this.$onPress;
                                final Function1<eyd3OXAZgV, Unit> function1 = this.$onLongPress;
                                final Function1<eyd3OXAZgV, Unit> function12 = this.$onDoubleTap;
                                final Function1<eyd3OXAZgV, Unit> function13 = this.$onTap;
                                AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                                this.label = 1;
                                if (cWbN6pumKk.OooO00o(oooOOOO, r3, this) == coroutineSingletons) {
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
                            return ((TapGestureDetectorKt$detectTapGestures$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                        }
                    }
