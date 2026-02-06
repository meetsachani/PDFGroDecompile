package androidx.compose.ui.input.pointer;

import androidx.core.app.NotificationCompat;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.o000OO.OooO0O0;
import oOOO0O0O.o000OO.Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV implements Wja3o2vx62, C1491Wja3o2vx62, C9872eyd3OXAZgV {
    private final /* synthetic */ DxDJysLV5r $$delegate_0;
    private PointerEventPass awaitPass = PointerEventPass.Main;
    private final C9872eyd3OXAZgV<Object> completion;
    private final C9869SJowARcXwM context = EmptyCoroutineContext.INSTANCE;
    public final /* synthetic */ DxDJysLV5r o0000OO0;
    /* access modifiers changed from: private */
    public C8346OooO00o pointerAwaiter;

    public eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, C8347OooO0O0 oooO0O0) {
        this.o0000OO0 = dxDJysLV5r;
        this.completion = oooO0O0;
        this.$$delegate_0 = dxDJysLV5r;
    }

    public final void BsUTWEAMAI(OooO0O0 oooO0O0, PointerEventPass pointerEventPass) {
        C8346OooO00o oooO00o;
        C8255OooO0o0.OooOOO0(oooO0O0, NotificationCompat.CATEGORY_EVENT);
        C8255OooO0o0.OooOOO0(pointerEventPass, "pass");
        if (pointerEventPass == this.awaitPass && (oooO00o = this.pointerAwaiter) != null) {
            this.pointerAwaiter = null;
            oooO00o.resumeWith(Result.m4391constructorimpl(oooO0O0));
        }
    }

    public final long OooO0Oo(long j) {
        return this.$$delegate_0.OooO0Oo(j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0oO(long r5, kotlin.jvm.functions.Function2 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ PointerEventTimeoutCancellationException -> 0x003b }
            goto L_0x003c
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.label = r3     // Catch:{ PointerEventTimeoutCancellationException -> 0x003b }
            java.lang.Object r8 = r4.OyIbF7L6XB(r5, r7, r0)     // Catch:{ PointerEventTimeoutCancellationException -> 0x003b }
            if (r8 != r1) goto L_0x003c
            return r1
        L_0x003b:
            r8 = 0
        L_0x003c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.eyd3OXAZgV.OooO0oO(long, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final int OooOo00(float f) {
        return this.$$delegate_0.OooOo00(f);
    }

    public final float OooOoO0(long j) {
        return this.$$delegate_0.OooOoO0(j);
    }

    public final float Oooo(float f) {
        return this.$$delegate_0.Oooo(f);
    }

    public final float Oooo0o(float f) {
        return this.$$delegate_0.Oooo0o(f);
    }

    public final float Oooo0o0(int i) {
        return this.$$delegate_0.Oooo0o0(i);
    }

    public final float Oooo0oo() {
        return this.$$delegate_0.Oooo0oo();
    }

    public final int OoooO(long j) {
        return this.$$delegate_0.OoooO(j);
    }

    public final long OoooOOo(long j) {
        return this.$$delegate_0.OoooOOo(j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OyIbF7L6XB(long r8, kotlin.jvm.functions.Function2 r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r4) goto L_0x002e
            java.lang.Object r8 = r0.L$0
            oOOO0O0O.oO0oOoO0.OoooOoO r8 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ all -> 0x002c }
            goto L_0x006e
        L_0x002c:
            r9 = move-exception
            goto L_0x0072
        L_0x002e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r5 = 0
            int r11 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r11 > 0) goto L_0x0053
            oOOO0O0O.oO0oOoO0.OooO00o r11 = r7.pointerAwaiter
            if (r11 == 0) goto L_0x0053
            androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r2 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
            r2.<init>(r8)
            kotlin.Result$Failure r2 = kotlin.Wja3o2vx62.HISPj7KHQ7(r2)
            java.lang.Object r2 = kotlin.Result.m4391constructorimpl(r2)
            r11.resumeWith(r2)
        L_0x0053:
            androidx.compose.ui.input.pointer.DxDJysLV5r r11 = r7.o0000OO0
            oOOO0O0O.oO0oOoO0.OooOo0 r11 = r11.o00o0O()
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$job$1 r2 = new androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$job$1
            r2.<init>(r8, r7, r3)
            r8 = 3
            oOOO0O0O.oO0oOoO0.o0ooOOo r8 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r11, r3, r3, r2, r8)
            r0.L$0 = r8     // Catch:{ all -> 0x002c }
            r0.label = r4     // Catch:{ all -> 0x002c }
            java.lang.Object r11 = r10.invoke(r7, r0)     // Catch:{ all -> 0x002c }
            if (r11 != r1) goto L_0x006e
            return r1
        L_0x006e:
            r8.Wja3o2vx62(r3)
            return r11
        L_0x0072:
            r8.Wja3o2vx62(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.eyd3OXAZgV.OyIbF7L6XB(long, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final float R7N8DF4OVS() {
        return this.$$delegate_0.R7N8DF4OVS();
    }

    public final Object Wja3o2vx62(PointerEventPass pointerEventPass, C9872eyd3OXAZgV eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        this.awaitPass = pointerEventPass;
        this.pointerAwaiter = oooO0O0;
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }

    public final void eyd3OXAZgV(Throwable th) {
        C8346OooO00o oooO00o = this.pointerAwaiter;
        if (oooO00o != null) {
            oooO00o.DxDJysLV5r(th);
        }
        this.pointerAwaiter = null;
    }

    public final C9869SJowARcXwM getContext() {
        return this.context;
    }

    public final void resumeWith(Object obj) {
        BsUTWEAMAI o00O0O = this.o0000OO0.pointerHandlers;
        DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        synchronized (o00O0O) {
            dxDJysLV5r.pointerHandlers.OooO(this);
            Unit unit = Unit.INSTANCE;
        }
        this.completion.resumeWith(obj);
    }
}
