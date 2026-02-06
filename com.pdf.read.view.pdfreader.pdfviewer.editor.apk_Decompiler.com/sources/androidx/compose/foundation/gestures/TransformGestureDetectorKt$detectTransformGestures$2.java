package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2", f = "TransformGestureDetector.kt", l = {52}, m = "invokeSuspend")
final class TransformGestureDetectorKt$detectTransformGestures$2 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function4<eyd3OXAZgV, eyd3OXAZgV, Float, Float, Unit> $onGesture;
    final /* synthetic */ boolean $panZoomLock;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2$1", f = "TransformGestureDetector.kt", l = {60, 62}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(z, function4, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0133, code lost:
            if (oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r1, oOOO0O0O.o00000OO.eyd3OXAZgV.Zero) == false) goto L_0x013f;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x00a0  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x00b3  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x0102  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x0104  */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x0196  */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x01a3  */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x00b0 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                r23 = this;
                r0 = r23
                r1 = 1
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r0.label
                r4 = 0
                r5 = 1065353216(0x3f800000, float:1.0)
                r6 = 2
                r7 = 0
                if (r3 == 0) goto L_0x0044
                if (r3 == r1) goto L_0x0030
                if (r3 != r6) goto L_0x0028
                int r3 = r0.I$1
                float r8 = r0.F$2
                int r9 = r0.I$0
                long r10 = r0.J$0
                float r12 = r0.F$1
                float r13 = r0.F$0
                java.lang.Object r14 = r0.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r14 = (oOOO0O0O.o000OO.Wja3o2vx62) r14
                kotlin.Wja3o2vx62.Wja3o2vx62(r24)
                r15 = r24
                goto L_0x0093
            L_0x0028:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0030:
                int r3 = r0.I$1
                float r8 = r0.F$2
                int r9 = r0.I$0
                long r10 = r0.J$0
                float r12 = r0.F$1
                float r13 = r0.F$0
                java.lang.Object r14 = r0.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r14 = (oOOO0O0O.o000OO.Wja3o2vx62) r14
                kotlin.Wja3o2vx62.Wja3o2vx62(r24)
                goto L_0x007c
            L_0x0044:
                kotlin.Wja3o2vx62.Wja3o2vx62(r24)
                java.lang.Object r3 = r0.L$0
                r14 = r3
                oOOO0O0O.o000OO.Wja3o2vx62 r14 = (oOOO0O0O.o000OO.Wja3o2vx62) r14
                long r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                r3 = r14
                androidx.compose.ui.input.pointer.eyd3OXAZgV r3 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r3
                androidx.compose.ui.input.pointer.DxDJysLV5r r3 = r3.o0000OO0
                oOOO0O0O.o0000Oo0.o00O0O r3 = r3.oo000o()
                float r8 = r3.DxDJysLV5r()
                r0.L$0 = r14
                r0.F$0 = r7
                r0.F$1 = r5
                r0.J$0 = r10
                r0.I$0 = r4
                r0.F$2 = r8
                r0.I$1 = r4
                r0.label = r1
                int r3 = androidx.compose.foundation.gestures.C0293OooO0o0.HISPj7KHQ7
                androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                java.lang.Object r3 = androidx.compose.foundation.gestures.C0293OooO0o0.DxDJysLV5r(r14, r3, r4, r0)
                if (r3 != r2) goto L_0x0078
                return r2
            L_0x0078:
                r3 = r4
                r9 = r3
                r12 = r5
                r13 = r7
            L_0x007c:
                r0.L$0 = r14
                r0.F$0 = r13
                r0.F$1 = r12
                r0.J$0 = r10
                r0.I$0 = r9
                r0.F$2 = r8
                r0.I$1 = r3
                r0.label = r6
                java.lang.Object r15 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r14).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r0)
                if (r15 != r2) goto L_0x0093
                return r2
            L_0x0093:
                oOOO0O0O.o000OO.OooO0O0 r15 = (oOOO0O0O.o000OO.OooO0O0) r15
                java.util.List r6 = r15.Wja3o2vx62()
                int r5 = r6.size()
                r7 = r4
            L_0x009e:
                if (r7 >= r5) goto L_0x00b0
                java.lang.Object r18 = r6.get(r7)
                oOOO0O0O.o000OO.OooO0oO r18 = (oOOO0O0O.o000OO.C1415OooO0oO) r18
                boolean r18 = r18.OooO0OO()
                if (r18 == 0) goto L_0x00ae
                r5 = r1
                goto L_0x00b1
            L_0x00ae:
                int r7 = r7 + r1
                goto L_0x009e
            L_0x00b0:
                r5 = r4
            L_0x00b1:
                if (r5 != 0) goto L_0x0196
                float r6 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0o(r15)
                float r7 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0o0(r15)
                r19 = r2
                long r1 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0Oo(r15)
                if (r9 != 0) goto L_0x0107
                float r12 = r12 * r6
                float r13 = r13 + r7
                long r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.OyIbF7L6XB(r10, r1)
                float r20 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0OO(r15, r4)
                r24 = r3
                r4 = 1
                float r3 = (float) r4
                float r3 = r3 - r12
                float r3 = java.lang.Math.abs(r3)
                float r3 = r3 * r20
                r4 = 1078530011(0x40490fdb, float:3.1415927)
                float r4 = r4 * r13
                float r4 = r4 * r20
                r20 = 1127481344(0x43340000, float:180.0)
                float r4 = r4 / r20
                float r4 = java.lang.Math.abs(r4)
                float r20 = oOOO0O0O.o00000OO.eyd3OXAZgV.BsUTWEAMAI(r10)
                int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                if (r3 > 0) goto L_0x00fa
                int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r3 > 0) goto L_0x00fa
                int r3 = (r20 > r8 ? 1 : (r20 == r8 ? 0 : -1))
                if (r3 <= 0) goto L_0x00f7
                goto L_0x00fa
            L_0x00f7:
                r3 = r24
                goto L_0x0109
            L_0x00fa:
                boolean r3 = r3
                if (r3 == 0) goto L_0x0104
                int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r3 >= 0) goto L_0x0104
                r3 = 1
                goto L_0x0105
            L_0x0104:
                r3 = 0
            L_0x0105:
                r9 = 1
                goto L_0x0109
            L_0x0107:
                r24 = r3
            L_0x0109:
                if (r9 == 0) goto L_0x0186
                r21 = r7
                r20 = r8
                r4 = 0
                long r7 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooO0O0(r15, r4)
                if (r3 == 0) goto L_0x011a
                r4 = 0
            L_0x0117:
                r17 = 0
                goto L_0x011d
            L_0x011a:
                r4 = r21
                goto L_0x0117
            L_0x011d:
                int r21 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
                if (r21 != 0) goto L_0x0139
                r16 = 1065353216(0x3f800000, float:1.0)
                int r21 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
                r24 = r9
                if (r21 != 0) goto L_0x0136
                r21 = r10
                long r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                boolean r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r1, r9)
                if (r9 != 0) goto L_0x0158
                goto L_0x013f
            L_0x0136:
                r21 = r10
                goto L_0x013f
            L_0x0139:
                r24 = r9
                r21 = r10
                r16 = 1065353216(0x3f800000, float:1.0)
            L_0x013f:
                kotlin.jvm.functions.Function4<oOOO0O0O.o00000OO.eyd3OXAZgV, oOOO0O0O.o00000OO.eyd3OXAZgV, java.lang.Float, java.lang.Float, kotlin.Unit> r9 = r4
                oOOO0O0O.o00000OO.eyd3OXAZgV r10 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                r10.<init>(r7)
                oOOO0O0O.o00000OO.eyd3OXAZgV r7 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                r7.<init>(r1)
                java.lang.Float r1 = new java.lang.Float
                r1.<init>(r6)
                java.lang.Float r2 = new java.lang.Float
                r2.<init>(r4)
                r9.invoke(r10, r7, r1, r2)
            L_0x0158:
                java.util.List r1 = r15.Wja3o2vx62()
                int r2 = r1.size()
                r4 = 0
            L_0x0161:
                if (r4 >= r2) goto L_0x0184
                java.lang.Object r6 = r1.get(r4)
                oOOO0O0O.o000OO.OooO0oO r6 = (oOOO0O0O.o000OO.C1415OooO0oO) r6
                java.lang.String r7 = "<this>"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r7)
                r7 = 0
                long r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r6, r7)
                long r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                boolean r8 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r8, r10)
                r9 = 1
                r8 = r8 ^ r9
                if (r8 == 0) goto L_0x0182
                r6.HISPj7KHQ7()
            L_0x0182:
                int r4 = r4 + r9
                goto L_0x0161
            L_0x0184:
                r7 = 0
                goto L_0x0191
            L_0x0186:
                r20 = r8
                r24 = r9
                r21 = r10
                r7 = 0
                r16 = 1065353216(0x3f800000, float:1.0)
                r17 = 0
            L_0x0191:
                r9 = r24
                r10 = r21
                goto L_0x01a1
            L_0x0196:
                r19 = r2
                r24 = r3
                r7 = r4
                r20 = r8
                r16 = 1065353216(0x3f800000, float:1.0)
                r17 = 0
            L_0x01a1:
                if (r5 != 0) goto L_0x01ca
                java.util.List r1 = r15.Wja3o2vx62()
                int r2 = r1.size()
                r4 = r7
            L_0x01ac:
                if (r4 >= r2) goto L_0x01ca
                java.lang.Object r5 = r1.get(r4)
                oOOO0O0O.o000OO.OooO0oO r5 = (oOOO0O0O.o000OO.C1415OooO0oO) r5
                boolean r5 = r5.R7N8DF4OVS()
                if (r5 == 0) goto L_0x01c7
                r4 = r7
                r5 = r16
                r7 = r17
                r2 = r19
                r8 = r20
                r1 = 1
                r6 = 2
                goto L_0x007c
            L_0x01c7:
                r5 = 1
                int r4 = r4 + r5
                goto L_0x01ac
            L_0x01ca:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformGestureDetectorKt$detectTransformGestures$2(boolean z, Function4<? super eyd3OXAZgV, ? super eyd3OXAZgV, ? super Float, ? super Float, Unit> function4, C9872eyd3OXAZgV<? super TransformGestureDetectorKt$detectTransformGestures$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$panZoomLock = z;
        this.$onGesture = function4;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TransformGestureDetectorKt$detectTransformGestures$2 transformGestureDetectorKt$detectTransformGestures$2 = new TransformGestureDetectorKt$detectTransformGestures$2(this.$panZoomLock, this.$onGesture, eyd3oxazgv);
        transformGestureDetectorKt$detectTransformGestures$2.L$0 = obj;
        return transformGestureDetectorKt$detectTransformGestures$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final boolean z = this.$panZoomLock;
            final Function4<eyd3OXAZgV, eyd3OXAZgV, Float, Float, Unit> function4 = this.$onGesture;
            AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (((DxDJysLV5r) ((OooOOOO) this.L$0)).o00Oo0(r1, this) == coroutineSingletons) {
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
        return ((TransformGestureDetectorKt$detectTransformGestures$2) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
