package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", l = {276, 280, 284}, m = "invokeSuspend")
final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<C1415OooO0oO, eyd3OXAZgV, Unit> $onDrag;
    final /* synthetic */ Function0<Unit> $onDragCancel;
    final /* synthetic */ Function0<Unit> $onDragEnd;
    final /* synthetic */ Function1<eyd3OXAZgV, Unit> $onDragStart;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(Function1<? super eyd3OXAZgV, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function2<? super C1415OooO0oO, ? super eyd3OXAZgV, Unit> function2, C9872eyd3OXAZgV<? super DragGestureDetectorKt$detectDragGesturesAfterLongPress$5> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$onDragStart = function1;
        this.$onDragCancel = function0;
        this.$onDragEnd = function02;
        this.$onDrag = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5 = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(this.$onDragStart, this.$onDragCancel, this.$onDragEnd, this.$onDrag, eyd3oxazgv);
        dragGestureDetectorKt$detectDragGesturesAfterLongPress$5.L$0 = obj;
        return dragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x005e A[Catch:{ CancellationException -> 0x0015 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0030
            if (r1 == r5) goto L_0x0028
            if (r1 == r4) goto L_0x0020
            if (r1 != r3) goto L_0x0018
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ CancellationException -> 0x0015 }
            goto L_0x0086
        L_0x0015:
            r12 = move-exception
            goto L_0x0089
        L_0x0018:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0020:
            java.lang.Object r1 = r11.L$0
            oOOO0O0O.o000OO.OooOOOO r1 = (oOOO0O0O.o000OO.OooOOOO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ CancellationException -> 0x0015 }
            goto L_0x0059
        L_0x0028:
            java.lang.Object r1 = r11.L$0
            oOOO0O0O.o000OO.OooOOOO r1 = (oOOO0O0O.o000OO.OooOOOO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x004c
        L_0x0030:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.o000OO.OooOOOO r12 = (oOOO0O0O.o000OO.OooOOOO) r12
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5$down$1 r1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5$down$1
            r1.<init>(r2)
            r11.L$0 = r12
            r11.label = r5
            androidx.compose.ui.input.pointer.DxDJysLV5r r12 = (androidx.compose.ui.input.pointer.DxDJysLV5r) r12
            java.lang.Object r1 = r12.o00Oo0(r1, r11)
            if (r1 != r0) goto L_0x0049
            return r0
        L_0x0049:
            r10 = r1
            r1 = r12
            r12 = r10
        L_0x004c:
            oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
            r11.L$0 = r1     // Catch:{ CancellationException -> 0x0015 }
            r11.label = r4     // Catch:{ CancellationException -> 0x0015 }
            java.lang.Object r12 = androidx.compose.foundation.gestures.BsUTWEAMAI.HISPj7KHQ7(r1, r12, r11)     // Catch:{ CancellationException -> 0x0015 }
            if (r12 != r0) goto L_0x0059
            return r0
        L_0x0059:
            r5 = r12
            oOOO0O0O.o000OO.OooO0oO r5 = (oOOO0O0O.o000OO.C1415OooO0oO) r5     // Catch:{ CancellationException -> 0x0015 }
            if (r5 == 0) goto L_0x0086
            kotlin.jvm.functions.Function1<oOOO0O0O.o00000OO.eyd3OXAZgV, kotlin.Unit> r12 = r11.$onDragStart     // Catch:{ CancellationException -> 0x0015 }
            long r6 = r5.BsUTWEAMAI()     // Catch:{ CancellationException -> 0x0015 }
            oOOO0O0O.o00000OO.eyd3OXAZgV r4 = new oOOO0O0O.o00000OO.eyd3OXAZgV     // Catch:{ CancellationException -> 0x0015 }
            r4.<init>(r6)     // Catch:{ CancellationException -> 0x0015 }
            r12.invoke(r4)     // Catch:{ CancellationException -> 0x0015 }
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5$1 r12 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5$1     // Catch:{ CancellationException -> 0x0015 }
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r11.$onDragEnd     // Catch:{ CancellationException -> 0x0015 }
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r11.$onDragCancel     // Catch:{ CancellationException -> 0x0015 }
            kotlin.jvm.functions.Function2<oOOO0O0O.o000OO.OooO0oO, oOOO0O0O.o00000OO.eyd3OXAZgV, kotlin.Unit> r8 = r11.$onDrag     // Catch:{ CancellationException -> 0x0015 }
            r9 = 0
            r4 = r12
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ CancellationException -> 0x0015 }
            r11.L$0 = r2     // Catch:{ CancellationException -> 0x0015 }
            r11.label = r3     // Catch:{ CancellationException -> 0x0015 }
            androidx.compose.ui.input.pointer.DxDJysLV5r r1 = (androidx.compose.ui.input.pointer.DxDJysLV5r) r1     // Catch:{ CancellationException -> 0x0015 }
            java.lang.Object r12 = r1.o00Oo0(r12, r11)     // Catch:{ CancellationException -> 0x0015 }
            if (r12 != r0) goto L_0x0086
            return r0
        L_0x0086:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x0089:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r11.$onDragCancel
            r0.invoke()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
