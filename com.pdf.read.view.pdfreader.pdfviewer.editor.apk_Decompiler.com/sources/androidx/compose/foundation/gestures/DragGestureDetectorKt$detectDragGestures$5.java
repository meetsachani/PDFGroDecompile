package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5", f = "DragGestureDetector.kt", l = {224}, m = "invokeSuspend")
final class DragGestureDetectorKt$detectDragGestures$5 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<C1415OooO0oO, eyd3OXAZgV, Unit> $onDrag;
    final /* synthetic */ Function0<Unit> $onDragCancel;
    final /* synthetic */ Function0<Unit> $onDragEnd;
    final /* synthetic */ Function1<eyd3OXAZgV, Unit> $onDragStart;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$1", f = "DragGestureDetector.kt", l = {225, 229, 241}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(function1, function2, function0, function02, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v17, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x007d  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x008b  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x008d  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00cc  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00d2  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r12.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0034
                if (r1 == r4) goto L_0x002c
                if (r1 == r3) goto L_0x001c
                if (r1 != r2) goto L_0x0014
                kotlin.Wja3o2vx62.Wja3o2vx62(r13)
                goto L_0x00c4
            L_0x0014:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L_0x001c:
                java.lang.Object r1 = r12.L$2
                kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref$LongRef) r1
                java.lang.Object r4 = r12.L$1
                oOOO0O0O.o000OO.OooO0oO r4 = (oOOO0O0O.o000OO.C1415OooO0oO) r4
                java.lang.Object r5 = r12.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r5 = (oOOO0O0O.o000OO.Wja3o2vx62) r5
                kotlin.Wja3o2vx62.Wja3o2vx62(r13)
                goto L_0x0080
            L_0x002c:
                java.lang.Object r1 = r12.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r13)
                goto L_0x004c
            L_0x0034:
                kotlin.Wja3o2vx62.Wja3o2vx62(r13)
                java.lang.Object r13 = r12.L$0
                r1 = r13
                oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                r12.L$0 = r1
                r12.label = r4
                int r13 = androidx.compose.foundation.gestures.C0293OooO0o0.HISPj7KHQ7
                androidx.compose.ui.input.pointer.PointerEventPass r13 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                r4 = 0
                java.lang.Object r13 = androidx.compose.foundation.gestures.C0293OooO0o0.DxDJysLV5r(r1, r13, r4, r12)
                if (r13 != r0) goto L_0x004c
                return r0
            L_0x004c:
                oOOO0O0O.o000OO.OooO0oO r13 = (oOOO0O0O.o000OO.C1415OooO0oO) r13
                kotlin.jvm.internal.Ref$LongRef r4 = new kotlin.jvm.internal.Ref$LongRef
                r4.<init>()
                int r5 = oOOO0O0O.o00000OO.eyd3OXAZgV.HISPj7KHQ7
                long r5 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                r4.element = r5
                r11 = r4
                r4 = r13
                r13 = r1
                r1 = r11
            L_0x005f:
                long r6 = r4.DxDJysLV5r()
                int r8 = r4.OooO00o()
                androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$1$1 r9 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$1$1
                r9.<init>(r1)
                r12.L$0 = r13
                r12.L$1 = r4
                r12.L$2 = r1
                r12.label = r3
                r5 = r13
                r10 = r12
                java.lang.Object r5 = androidx.compose.foundation.gestures.BsUTWEAMAI.DxDJysLV5r(r5, r6, r8, r9, r10)
                if (r5 != r0) goto L_0x007d
                return r0
            L_0x007d:
                r11 = r5
                r5 = r13
                r13 = r11
            L_0x0080:
                oOOO0O0O.o000OO.OooO0oO r13 = (oOOO0O0O.o000OO.C1415OooO0oO) r13
                if (r13 == 0) goto L_0x008d
                boolean r6 = r13.OooO0OO()
                if (r6 == 0) goto L_0x008b
                goto L_0x008d
            L_0x008b:
                r13 = r5
                goto L_0x005f
            L_0x008d:
                if (r13 == 0) goto L_0x00d7
                kotlin.jvm.functions.Function1<oOOO0O0O.o00000OO.eyd3OXAZgV, kotlin.Unit> r3 = r4
                long r6 = r13.BsUTWEAMAI()
                oOOO0O0O.o00000OO.eyd3OXAZgV r4 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                r4.<init>(r6)
                r3.invoke(r4)
                kotlin.jvm.functions.Function2<oOOO0O0O.o000OO.OooO0oO, oOOO0O0O.o00000OO.eyd3OXAZgV, kotlin.Unit> r3 = r5
                long r6 = r1.element
                oOOO0O0O.o00000OO.eyd3OXAZgV r1 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                r1.<init>(r6)
                r3.invoke(r13, r1)
                long r3 = r13.DxDJysLV5r()
                androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$1$2 r13 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$1$2
                kotlin.jvm.functions.Function2<oOOO0O0O.o000OO.OooO0oO, oOOO0O0O.o00000OO.eyd3OXAZgV, kotlin.Unit> r1 = r5
                r13.<init>(r1)
                r1 = 0
                r12.L$0 = r1
                r12.L$1 = r1
                r12.L$2 = r1
                r12.label = r2
                java.lang.Object r13 = androidx.compose.foundation.gestures.BsUTWEAMAI.SJowARcXwM(r5, r3, r13, r12)
                if (r13 != r0) goto L_0x00c4
                return r0
            L_0x00c4:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 != 0) goto L_0x00d2
                kotlin.jvm.functions.Function0<kotlin.Unit> r13 = r6
                r13.invoke()
                goto L_0x00d7
            L_0x00d2:
                kotlin.jvm.functions.Function0<kotlin.Unit> r13 = r7
                r13.invoke()
            L_0x00d7:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectDragGestures$5(Function1<? super eyd3OXAZgV, Unit> function1, Function2<? super C1415OooO0oO, ? super eyd3OXAZgV, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, C9872eyd3OXAZgV<? super DragGestureDetectorKt$detectDragGestures$5> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$onDragStart = function1;
        this.$onDrag = function2;
        this.$onDragCancel = function0;
        this.$onDragEnd = function02;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DragGestureDetectorKt$detectDragGestures$5 dragGestureDetectorKt$detectDragGestures$5 = new DragGestureDetectorKt$detectDragGestures$5(this.$onDragStart, this.$onDrag, this.$onDragCancel, this.$onDragEnd, eyd3oxazgv);
        dragGestureDetectorKt$detectDragGestures$5.L$0 = obj;
        return dragGestureDetectorKt$detectDragGestures$5;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final Function1<eyd3OXAZgV, Unit> function1 = this.$onDragStart;
            final Function2<C1415OooO0oO, eyd3OXAZgV, Unit> function2 = this.$onDrag;
            final Function0<Unit> function0 = this.$onDragCancel;
            final Function0<Unit> function02 = this.$onDragEnd;
            AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (((DxDJysLV5r) ((OooOOOO) this.L$0)).o00Oo0(r3, this) == coroutineSingletons) {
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
        return ((DragGestureDetectorKt$detectDragGestures$5) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
