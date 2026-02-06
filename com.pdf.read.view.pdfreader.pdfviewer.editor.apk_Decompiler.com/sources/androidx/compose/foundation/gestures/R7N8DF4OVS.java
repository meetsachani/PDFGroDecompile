package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class R7N8DF4OVS {
    private final C3036Oooo0oO dragStartInteraction;
    private final C0933OooO0OO interactionSource;
    private final Function3<C8365OooOo0, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> onDragStarted;
    private final Function3<C8365OooOo0, Float, C9872eyd3OXAZgV<? super Unit>, Object> onDragStopped;

    public R7N8DF4OVS(Function3 function3, Function3 function32, C3036Oooo0oO oooo0oO, C0933OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(function3, "onDragStarted");
        C8255OooO0o0.OooOOO0(function32, "onDragStopped");
        C8255OooO0o0.OooOOO0(oooo0oO, "dragStartInteraction");
        this.onDragStarted = function3;
        this.onDragStopped = function32;
        this.dragStartInteraction = oooo0oO;
        this.interactionSource = oooO0OO;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0080 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.oO0oOoO0.C8365OooOo0 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.DragLogic$processDragCancel$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            androidx.compose.foundation.gestures.DragLogic$processDragCancel$1 r0 = (androidx.compose.foundation.gestures.DragLogic$processDragCancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.DragLogic$processDragCancel$1 r0 = new androidx.compose.foundation.gestures.DragLogic$processDragCancel$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003f
            if (r2 == r4) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0081
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0033:
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oO0oOoO0.OooOo0 r8 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r8
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.gestures.R7N8DF4OVS r2 = (androidx.compose.foundation.gestures.R7N8DF4OVS) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0065
        L_0x003f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.o00oO0o.Oooo0oO r9 = r7.dragStartInteraction
            java.lang.Object r9 = r9.getValue()
            oOOO0O0O.OooooOO.Wja3o2vx62 r9 = (oOOO0O0O.OooooOO.C0941Wja3o2vx62) r9
            if (r9 == 0) goto L_0x006b
            oOOO0O0O.OooooOO.OooO0OO r2 = r7.interactionSource
            if (r2 == 0) goto L_0x0064
            oOOO0O0O.OooooOO.HISPj7KHQ7 r6 = new oOOO0O0O.OooooOO.HISPj7KHQ7
            r6.<init>(r9)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            oOOO0O0O.OooooOO.OooO0Oo r2 = (oOOO0O0O.OooooOO.C0934OooO0Oo) r2
            java.lang.Object r9 = r2.HISPj7KHQ7(r6, r0)
            if (r9 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r2 = r7
        L_0x0065:
            oOOO0O0O.o00oO0o.Oooo0oO r9 = r2.dragStartInteraction
            r9.setValue(r5)
            goto L_0x006c
        L_0x006b:
            r2 = r7
        L_0x006c:
            kotlin.jvm.functions.Function3<oOOO0O0O.oO0oOoO0.OooOo0, java.lang.Float, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r9 = r2.onDragStopped
            java.lang.Float r2 = new java.lang.Float
            r4 = 0
            r2.<init>(r4)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = r9.invoke(r8, r2, r0)
            if (r8 != r1) goto L_0x0081
            return r1
        L_0x0081:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.R7N8DF4OVS.HISPj7KHQ7(oOOO0O0O.oO0oOoO0.OooOo0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: oOOO0O0O.OooooO0.SJowARcXwM} */
    /* JADX WARNING: type inference failed for: r10v5, types: [oOOO0O0O.OooooOO.OooO00o, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(oOOO0O0O.oO0oOoO0.C8365OooOo0 r8, oOOO0O0O.OooooO0.C0924SJowARcXwM r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.DragLogic$processDragStart$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            androidx.compose.foundation.gestures.DragLogic$processDragStart$1 r0 = (androidx.compose.foundation.gestures.DragLogic$processDragStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.DragLogic$processDragStart$1 r0 = new androidx.compose.foundation.gestures.DragLogic$processDragStart$1
            r0.<init>(r7, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x005b
            if (r2 == r5) goto L_0x004a
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00c7
        L_0x002e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0036:
            java.lang.Object r8 = r0.L$3
            oOOO0O0O.OooooOO.Wja3o2vx62 r8 = (oOOO0O0O.OooooOO.C0941Wja3o2vx62) r8
            java.lang.Object r9 = r0.L$2
            oOOO0O0O.OooooO0.SJowARcXwM r9 = (oOOO0O0O.OooooO0.C0924SJowARcXwM) r9
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oOoO0.OooOo0 r2 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r2
            java.lang.Object r4 = r0.L$0
            androidx.compose.foundation.gestures.R7N8DF4OVS r4 = (androidx.compose.foundation.gestures.R7N8DF4OVS) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00a2
        L_0x004a:
            java.lang.Object r8 = r0.L$2
            r9 = r8
            oOOO0O0O.OooooO0.SJowARcXwM r9 = (oOOO0O0O.OooooO0.C0924SJowARcXwM) r9
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oO0oOoO0.OooOo0 r8 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r8
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.gestures.R7N8DF4OVS r2 = (androidx.compose.foundation.gestures.R7N8DF4OVS) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0083
        L_0x005b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.o00oO0o.Oooo0oO r10 = r7.dragStartInteraction
            java.lang.Object r10 = r10.getValue()
            oOOO0O0O.OooooOO.Wja3o2vx62 r10 = (oOOO0O0O.OooooOO.C0941Wja3o2vx62) r10
            if (r10 == 0) goto L_0x0082
            oOOO0O0O.OooooOO.OooO0OO r2 = r7.interactionSource
            if (r2 == 0) goto L_0x0082
            oOOO0O0O.OooooOO.HISPj7KHQ7 r6 = new oOOO0O0O.OooooOO.HISPj7KHQ7
            r6.<init>(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r5
            oOOO0O0O.OooooOO.OooO0Oo r2 = (oOOO0O0O.OooooOO.C0934OooO0Oo) r2
            java.lang.Object r10 = r2.HISPj7KHQ7(r6, r0)
            if (r10 != r1) goto L_0x0082
            return r1
        L_0x0082:
            r2 = r7
        L_0x0083:
            oOOO0O0O.OooooOO.Wja3o2vx62 r10 = new oOOO0O0O.OooooOO.Wja3o2vx62
            r10.<init>()
            oOOO0O0O.OooooOO.OooO0OO r5 = r2.interactionSource
            if (r5 == 0) goto L_0x00a5
            r0.L$0 = r2
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r10
            r0.label = r4
            oOOO0O0O.OooooOO.OooO0Oo r5 = (oOOO0O0O.OooooOO.C0934OooO0Oo) r5
            java.lang.Object r4 = r5.HISPj7KHQ7(r10, r0)
            if (r4 != r1) goto L_0x009f
            return r1
        L_0x009f:
            r4 = r2
            r2 = r8
            r8 = r10
        L_0x00a2:
            r10 = r8
            r8 = r2
            r2 = r4
        L_0x00a5:
            oOOO0O0O.o00oO0o.Oooo0oO r4 = r2.dragStartInteraction
            r4.setValue(r10)
            kotlin.jvm.functions.Function3<oOOO0O0O.oO0oOoO0.OooOo0, oOOO0O0O.o00000OO.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r10 = r2.onDragStarted
            long r4 = r9.Oooo()
            oOOO0O0O.o00000OO.eyd3OXAZgV r9 = new oOOO0O0O.o00000OO.eyd3OXAZgV
            r9.<init>(r4)
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r0.label = r3
            java.lang.Object r8 = r10.invoke(r8, r9, r0)
            if (r8 != r1) goto L_0x00c7
            return r1
        L_0x00c7:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.R7N8DF4OVS.Wja3o2vx62(oOOO0O0O.oO0oOoO0.OooOo0, oOOO0O0O.OooooO0.SJowARcXwM, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: oOOO0O0O.OooooO0.OyIbF7L6XB} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(oOOO0O0O.oO0oOoO0.C8365OooOo0 r8, oOOO0O0O.OooooO0.C0922OyIbF7L6XB r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.DragLogic$processDragStop$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            androidx.compose.foundation.gestures.DragLogic$processDragStop$1 r0 = (androidx.compose.foundation.gestures.DragLogic$processDragStop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.DragLogic$processDragStop$1 r0 = new androidx.compose.foundation.gestures.DragLogic$processDragStop$1
            r0.<init>(r7, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0044
            if (r2 == r4) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x008d
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0033:
            java.lang.Object r8 = r0.L$2
            r9 = r8
            oOOO0O0O.OooooO0.OyIbF7L6XB r9 = (oOOO0O0O.OooooO0.C0922OyIbF7L6XB) r9
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oO0oOoO0.OooOo0 r8 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r8
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.gestures.R7N8DF4OVS r2 = (androidx.compose.foundation.gestures.R7N8DF4OVS) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x006c
        L_0x0044:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.o00oO0o.Oooo0oO r10 = r7.dragStartInteraction
            java.lang.Object r10 = r10.getValue()
            oOOO0O0O.OooooOO.Wja3o2vx62 r10 = (oOOO0O0O.OooooOO.C0941Wja3o2vx62) r10
            if (r10 == 0) goto L_0x0072
            oOOO0O0O.OooooOO.OooO0OO r2 = r7.interactionSource
            if (r2 == 0) goto L_0x006b
            oOOO0O0O.OooooOO.eyd3OXAZgV r6 = new oOOO0O0O.OooooOO.eyd3OXAZgV
            r6.<init>(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            oOOO0O0O.OooooOO.OooO0Oo r2 = (oOOO0O0O.OooooOO.C0934OooO0Oo) r2
            java.lang.Object r10 = r2.HISPj7KHQ7(r6, r0)
            if (r10 != r1) goto L_0x006b
            return r1
        L_0x006b:
            r2 = r7
        L_0x006c:
            oOOO0O0O.o00oO0o.Oooo0oO r10 = r2.dragStartInteraction
            r10.setValue(r5)
            goto L_0x0073
        L_0x0072:
            r2 = r7
        L_0x0073:
            kotlin.jvm.functions.Function3<oOOO0O0O.oO0oOoO0.OooOo0, java.lang.Float, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r10 = r2.onDragStopped
            float r9 = r9.Oooo()
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r9)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r8 = r10.invoke(r8, r2, r0)
            if (r8 != r1) goto L_0x008d
            return r1
        L_0x008d:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.R7N8DF4OVS.eyd3OXAZgV(oOOO0O0O.oO0oOoO0.OooOo0, oOOO0O0O.OooooO0.OyIbF7L6XB, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
