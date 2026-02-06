package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.OooooO0.C0921OooOOO0;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformableKt$detectZoom$3", f = "Transformable.kt", l = {101}, m = "invokeSuspend")
final class TransformableKt$detectZoom$3 extends SuspendLambda implements Function2<C0921OooOOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Ref$BooleanRef $lockedToPanZoom;
    final /* synthetic */ Ref$LongRef $pan;
    final /* synthetic */ o00000O $panZoomLock;
    final /* synthetic */ Ref$BooleanRef $pastTouchSlop;
    final /* synthetic */ Ref$FloatRef $rotation;
    final /* synthetic */ OooOOOO $this_detectZoom;
    final /* synthetic */ float $touchSlop;
    final /* synthetic */ Ref$FloatRef $zoom;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformableKt$detectZoom$3$1", f = "Transformable.kt", l = {103}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.TransformableKt$detectZoom$3$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        final /* synthetic */ C0921OooOOO0 $$this$transform;
        final /* synthetic */ Ref$BooleanRef $lockedToPanZoom;
        final /* synthetic */ Ref$LongRef $pan;
        final /* synthetic */ o00000O $panZoomLock;
        final /* synthetic */ Ref$BooleanRef $pastTouchSlop;
        final /* synthetic */ Ref$FloatRef $rotation;
        final /* synthetic */ float $touchSlop;
        final /* synthetic */ Ref$FloatRef $zoom;
        private /* synthetic */ Object L$0;
        int label;

        {
            this.$pastTouchSlop = r1;
            this.$zoom = r2;
            this.$rotation = r3;
            this.$pan = r4;
            this.$touchSlop = r5;
            this.$lockedToPanZoom = r6;
            this.$panZoomLock = r7;
        }

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(this.$pastTouchSlop, this.$zoom, this.$rotation, this.$pan, this.$touchSlop, this.$lockedToPanZoom, this.$panZoomLock, (C0921OooOOO0) null, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x011d  */
        /* JADX WARNING: Removed duplicated region for block: B:61:0x004b A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r13.label
                r2 = 1
                if (r1 == 0) goto L_0x0019
                if (r1 != r2) goto L_0x0011
                java.lang.Object r1 = r13.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r14)
                goto L_0x002c
            L_0x0011:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L_0x0019:
                kotlin.Wja3o2vx62.Wja3o2vx62(r14)
                java.lang.Object r14 = r13.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r14 = (oOOO0O0O.o000OO.Wja3o2vx62) r14
                r1 = r14
            L_0x0021:
                r13.L$0 = r1
                r13.label = r2
                java.lang.Object r14 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r1).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r13)
                if (r14 != r0) goto L_0x002c
                return r0
            L_0x002c:
                oOOO0O0O.o000OO.OooO0O0 r14 = (oOOO0O0O.o000OO.OooO0O0) r14
                java.util.List r3 = r14.Wja3o2vx62()
                int r4 = r3.size()
                r5 = 0
                r6 = r5
            L_0x0038:
                if (r6 >= r4) goto L_0x004b
                java.lang.Object r7 = r3.get(r6)
                oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
                boolean r7 = r7.OooO0OO()
                if (r7 == 0) goto L_0x0048
                r3 = r2
                goto L_0x004c
            L_0x0048:
                int r6 = r6 + 1
                goto L_0x0038
            L_0x004b:
                r3 = r5
            L_0x004c:
                if (r3 != 0) goto L_0x011b
                float r4 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0o(r14)
                float r6 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0o0(r14)
                long r7 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0Oo(r14)
                kotlin.jvm.internal.Ref$BooleanRef r9 = r13.$pastTouchSlop
                boolean r9 = r9.element
                if (r9 != 0) goto L_0x00cc
                kotlin.jvm.internal.Ref$FloatRef r9 = r13.$zoom
                float r10 = r9.element
                float r10 = r10 * r4
                r9.element = r10
                kotlin.jvm.internal.Ref$FloatRef r9 = r13.$rotation
                float r10 = r9.element
                float r10 = r10 + r6
                r9.element = r10
                kotlin.jvm.internal.Ref$LongRef r9 = r13.$pan
                long r10 = r9.element
                long r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.OyIbF7L6XB(r10, r7)
                r9.element = r10
                float r9 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0OO(r14, r5)
                float r10 = (float) r2
                kotlin.jvm.internal.Ref$FloatRef r11 = r13.$zoom
                float r11 = r11.element
                float r10 = r10 - r11
                float r10 = java.lang.Math.abs(r10)
                float r10 = r10 * r9
                kotlin.jvm.internal.Ref$FloatRef r11 = r13.$rotation
                float r11 = r11.element
                r12 = 1078530011(0x40490fdb, float:3.1415927)
                float r11 = r11 * r12
                float r11 = r11 * r9
                r9 = 1127481344(0x43340000, float:180.0)
                float r11 = r11 / r9
                float r9 = java.lang.Math.abs(r11)
                kotlin.jvm.internal.Ref$LongRef r11 = r13.$pan
                long r11 = r11.element
                float r11 = oOOO0O0O.o00000OO.eyd3OXAZgV.BsUTWEAMAI(r11)
                float r12 = r13.$touchSlop
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 > 0) goto L_0x00ad
                int r10 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
                if (r10 > 0) goto L_0x00ad
                int r10 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
                if (r10 <= 0) goto L_0x00cc
            L_0x00ad:
                kotlin.jvm.internal.Ref$BooleanRef r10 = r13.$pastTouchSlop
                r10.element = r2
                kotlin.jvm.internal.Ref$BooleanRef r10 = r13.$lockedToPanZoom
                oOOO0O0O.o00oO0o.o00000O r11 = r13.$panZoomLock
                java.lang.Object r11 = r11.getValue()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto L_0x00c9
                float r11 = r13.$touchSlop
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 >= 0) goto L_0x00c9
                r9 = r2
                goto L_0x00ca
            L_0x00c9:
                r9 = r5
            L_0x00ca:
                r10.element = r9
            L_0x00cc:
                kotlin.jvm.internal.Ref$BooleanRef r9 = r13.$pastTouchSlop
                boolean r9 = r9.element
                if (r9 == 0) goto L_0x011b
                kotlin.jvm.internal.Ref$BooleanRef r9 = r13.$lockedToPanZoom
                boolean r9 = r9.element
                r10 = 0
                if (r9 == 0) goto L_0x00da
                r6 = r10
            L_0x00da:
                int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                if (r6 != 0) goto L_0x0119
                r6 = 1065353216(0x3f800000, float:1.0)
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 != 0) goto L_0x0119
                long r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                boolean r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r7, r9)
                if (r4 == 0) goto L_0x0119
                java.util.List r4 = r14.Wja3o2vx62()
                int r6 = r4.size()
                r7 = r5
            L_0x00f7:
                if (r7 >= r6) goto L_0x011b
                java.lang.Object r8 = r4.get(r7)
                oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
                java.lang.String r9 = "<this>"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r9)
                long r9 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r8, r5)
                long r11 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                boolean r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r9, r11)
                r9 = r9 ^ r2
                if (r9 == 0) goto L_0x0116
                r8.HISPj7KHQ7()
            L_0x0116:
                int r7 = r7 + 1
                goto L_0x00f7
            L_0x0119:
                r14 = 0
                throw r14
            L_0x011b:
                if (r3 != 0) goto L_0x0138
                java.util.List r14 = r14.Wja3o2vx62()
                int r3 = r14.size()
            L_0x0125:
                if (r5 >= r3) goto L_0x0138
                java.lang.Object r4 = r14.get(r5)
                oOOO0O0O.o000OO.OooO0oO r4 = (oOOO0O0O.o000OO.C1415OooO0oO) r4
                boolean r4 = r4.R7N8DF4OVS()
                if (r4 == 0) goto L_0x0135
                goto L_0x0021
            L_0x0135:
                int r5 = r5 + 1
                goto L_0x0125
            L_0x0138:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableKt$detectZoom$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformableKt$detectZoom$3(OooOOOO oooOOOO, Ref$BooleanRef ref$BooleanRef, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, Ref$LongRef ref$LongRef, float f, Ref$BooleanRef ref$BooleanRef2, o00000O o00000o, C9872eyd3OXAZgV<? super TransformableKt$detectZoom$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_detectZoom = oooOOOO;
        this.$pastTouchSlop = ref$BooleanRef;
        this.$zoom = ref$FloatRef;
        this.$rotation = ref$FloatRef2;
        this.$pan = ref$LongRef;
        this.$touchSlop = f;
        this.$lockedToPanZoom = ref$BooleanRef2;
        this.$panZoomLock = o00000o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TransformableKt$detectZoom$3 transformableKt$detectZoom$3 = new TransformableKt$detectZoom$3(this.$this_detectZoom, this.$pastTouchSlop, this.$zoom, this.$rotation, this.$pan, this.$touchSlop, this.$lockedToPanZoom, this.$panZoomLock, eyd3oxazgv);
        transformableKt$detectZoom$3.L$0 = obj;
        return transformableKt$detectZoom$3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C2371HISPj7KHQ7.OooOo00(obj);
        return invoke((C0921OooOOO0) null, (C9872eyd3OXAZgV<? super Unit>) (C9872eyd3OXAZgV) obj2);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C2371HISPj7KHQ7.OooOo00(this.L$0);
            OooOOOO oooOOOO = this.$this_detectZoom;
            AnonymousClass1 r3 = new AnonymousClass1(this.$pastTouchSlop, this.$zoom, this.$rotation, this.$pan, this.$touchSlop, this.$lockedToPanZoom, this.$panZoomLock, (C0921OooOOO0) null, (C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (((DxDJysLV5r) oooOOOO).o00Oo0(r3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C0921OooOOO0 oooOOO0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TransformableKt$detectZoom$3) create(oooOOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
