package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.oO0oOoo.C8437HISPj7KHQ7;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo.C8441eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.SJowARcXwM;
import oOOO0O0O.oO0oOoo0.C8444HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8502Oooooo;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: kotlinx.coroutines.flow.OooOo0o  reason: case insensitive filesystem */
public final class C7031OooOo0o extends C8437HISPj7KHQ7 implements C8491OoooOO0, C8444HISPj7KHQ7, SJowARcXwM {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _state$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(C7031OooOo0o.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    private int sequence;

    public C7031OooOo0o(Object obj) {
        this._state$volatile = obj;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        OooO0Oo(obj);
        return true;
    }

    public final void OooO0Oo(Object obj) {
        if (obj == null) {
            obj = C8440Wja3o2vx62.Wja3o2vx62;
        }
        OooO0o0((Object) null, obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0030, code lost:
        r8 = (oOOO0O0O.oO0oOoo0.C8502Oooooo[]) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0032, code lost:
        if (r8 == null) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0034, code lost:
        r1 = r8.length;
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0036, code lost:
        if (r2 >= r1) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0038, code lost:
        r4 = r8[r2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003a, code lost:
        if (r4 == null) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003c, code lost:
        r4.DxDJysLV5r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x003f, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0041, code lost:
        monitor-enter(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r8 = r6.sequence;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0044, code lost:
        if (r8 != r7) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0046, code lost:
        r6.sequence = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0049, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x004a, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        r7 = OooO0O0();
        r1 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0053, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0054, code lost:
        r5 = r8;
        r8 = r7;
        r7 = r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0o0(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            r0 = 1
            monitor-enter(r6)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = _state$volatile$FU     // Catch:{ all -> 0x0013 }
            java.lang.Object r2 = r1.get(r6)     // Catch:{ all -> 0x0013 }
            r3 = 0
            if (r7 == 0) goto L_0x0015
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r7)     // Catch:{ all -> 0x0013 }
            if (r7 != 0) goto L_0x0015
            monitor-exit(r6)
            return r3
        L_0x0013:
            r7 = move-exception
            goto L_0x0060
        L_0x0015:
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r8)     // Catch:{ all -> 0x0013 }
            if (r7 == 0) goto L_0x001d
            monitor-exit(r6)
            return r0
        L_0x001d:
            r1.set(r6, r8)     // Catch:{ all -> 0x0013 }
            int r7 = r6.sequence     // Catch:{ all -> 0x0013 }
            r8 = r7 & 1
            if (r8 != 0) goto L_0x005a
            int r7 = r7 + r0
            r6.sequence = r7     // Catch:{ all -> 0x0013 }
            oOOO0O0O.oO0oOoo.eyd3OXAZgV[] r8 = r6.OooO0O0()     // Catch:{ all -> 0x0013 }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0013 }
            monitor-exit(r6)
        L_0x0030:
            oOOO0O0O.oO0oOoo0.Oooooo[] r8 = (oOOO0O0O.oO0oOoo0.C8502Oooooo[]) r8
            if (r8 == 0) goto L_0x0041
            int r1 = r8.length
            r2 = r3
        L_0x0036:
            if (r2 >= r1) goto L_0x0041
            r4 = r8[r2]
            if (r4 == 0) goto L_0x003f
            r4.DxDJysLV5r()
        L_0x003f:
            int r2 = r2 + r0
            goto L_0x0036
        L_0x0041:
            monitor-enter(r6)
            int r8 = r6.sequence     // Catch:{ all -> 0x004b }
            if (r8 != r7) goto L_0x004d
            int r7 = r7 + r0
            r6.sequence = r7     // Catch:{ all -> 0x004b }
            monitor-exit(r6)
            return r0
        L_0x004b:
            r7 = move-exception
            goto L_0x0058
        L_0x004d:
            oOOO0O0O.oO0oOoo.eyd3OXAZgV[] r7 = r6.OooO0O0()     // Catch:{ all -> 0x004b }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x004b }
            monitor-exit(r6)
            r5 = r8
            r8 = r7
            r7 = r5
            goto L_0x0030
        L_0x0058:
            monitor-exit(r6)
            throw r7
        L_0x005a:
            int r7 = r7 + 2
            r6.sequence = r7     // Catch:{ all -> 0x0013 }
            monitor-exit(r6)
            return r0
        L_0x0060:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7031OooOo0o.OooO0o0(java.lang.Object, java.lang.Object):boolean");
    }

    public final C8441eyd3OXAZgV[] SJowARcXwM() {
        return new C8502Oooooo[2];
    }

    public final C8507R7N8DF4OVS Wja3o2vx62(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return (((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? C8497Ooooo00.DxDJysLV5r(this, sJowARcXwM, i, bufferOverflow) : this;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO0oOoo.eyd3OXAZgV] */
    public final C8441eyd3OXAZgV cWbN6pumKk() {
        return new Object();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: oOOO0O0O.oO0oOoo0.Oooooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: kotlinx.coroutines.flow.OooOo0o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0096 A[Catch:{ all -> 0x0040 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ae A[Catch:{ all -> 0x0040 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b0 A[Catch:{ all -> 0x0040 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c3 A[Catch:{ all -> 0x0040 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c4 A[Catch:{ all -> 0x0040 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00cb A[Catch:{ all -> 0x0040 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof kotlinx.coroutines.flow.StateFlowImpl$collect$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            kotlinx.coroutines.flow.StateFlowImpl$collect$1 r0 = (kotlinx.coroutines.flow.StateFlowImpl$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.StateFlowImpl$collect$1 r0 = new kotlinx.coroutines.flow.StateFlowImpl$collect$1
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            if (r2 == 0) goto L_0x0074
            r11 = 1
            if (r2 == r11) goto L_0x0062
            if (r2 == r5) goto L_0x004b
            if (r2 != r4) goto L_0x0043
            java.lang.Object r11 = r0.L$4
            java.lang.Object r2 = r0.L$3
            oOOO0O0O.oO0oOoO0.OoooOoO r2 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r2
            java.lang.Object r6 = r0.L$2
            oOOO0O0O.oO0oOoo0.Oooooo r6 = (oOOO0O0O.oO0oOoo0.C8502Oooooo) r6
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r7 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r7
            java.lang.Object r8 = r0.L$0
            kotlinx.coroutines.flow.OooOo0o r8 = (kotlinx.coroutines.flow.C7031OooOo0o) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0040 }
            goto L_0x008e
        L_0x0040:
            r11 = move-exception
            goto L_0x00de
        L_0x0043:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x004b:
            java.lang.Object r11 = r0.L$4
            java.lang.Object r2 = r0.L$3
            oOOO0O0O.oO0oOoO0.OoooOoO r2 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r2
            java.lang.Object r6 = r0.L$2
            oOOO0O0O.oO0oOoo0.Oooooo r6 = (oOOO0O0O.oO0oOoo0.C8502Oooooo) r6
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r7 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r7
            java.lang.Object r8 = r0.L$0
            kotlinx.coroutines.flow.OooOo0o r8 = (kotlinx.coroutines.flow.C7031OooOo0o) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0040 }
            goto L_0x00c5
        L_0x0062:
            java.lang.Object r11 = r0.L$2
            r6 = r11
            oOOO0O0O.oO0oOoo0.Oooooo r6 = (oOOO0O0O.oO0oOoo0.C8502Oooooo) r6
            java.lang.Object r11 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r11 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r11
            java.lang.Object r2 = r0.L$0
            r8 = r2
            kotlinx.coroutines.flow.OooOo0o r8 = (kotlinx.coroutines.flow.C7031OooOo0o) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0040 }
            goto L_0x007f
        L_0x0074:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            oOOO0O0O.oO0oOoo.eyd3OXAZgV r12 = r10.R7N8DF4OVS()
            oOOO0O0O.oO0oOoo0.Oooooo r12 = (oOOO0O0O.oO0oOoo0.C8502Oooooo) r12
            r8 = r10
            r6 = r12
        L_0x007f:
            oOOO0O0O.oOo00OoO.SJowARcXwM r12 = r0.getContext()     // Catch:{ all -> 0x0040 }
            oOOO0O0O.oO0oOoO0.OooOOo0 r2 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO     // Catch:{ all -> 0x0040 }
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r12 = r12.get(r2)     // Catch:{ all -> 0x0040 }
            oOOO0O0O.oO0oOoO0.OoooOoO r12 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r12     // Catch:{ all -> 0x0040 }
            r7 = r11
            r2 = r12
            r11 = r3
        L_0x008e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = _state$volatile$FU     // Catch:{ all -> 0x0040 }
            java.lang.Object r12 = r12.get(r8)     // Catch:{ all -> 0x0040 }
            if (r2 == 0) goto L_0x00a2
            boolean r9 = r2.isActive()     // Catch:{ all -> 0x0040 }
            if (r9 == 0) goto L_0x009d
            goto L_0x00a2
        L_0x009d:
            java.util.concurrent.CancellationException r11 = r2.OooOOoo()     // Catch:{ all -> 0x0040 }
            throw r11     // Catch:{ all -> 0x0040 }
        L_0x00a2:
            if (r11 == 0) goto L_0x00aa
            boolean r9 = r11.equals(r12)     // Catch:{ all -> 0x0040 }
            if (r9 != 0) goto L_0x00c5
        L_0x00aa:
            oOOO0O0O.oO0oo00O.OooOOOo r11 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.Wja3o2vx62     // Catch:{ all -> 0x0040 }
            if (r12 != r11) goto L_0x00b0
            r11 = r3
            goto L_0x00b1
        L_0x00b0:
            r11 = r12
        L_0x00b1:
            r0.L$0 = r8     // Catch:{ all -> 0x0040 }
            r0.L$1 = r7     // Catch:{ all -> 0x0040 }
            r0.L$2 = r6     // Catch:{ all -> 0x0040 }
            r0.L$3 = r2     // Catch:{ all -> 0x0040 }
            r0.L$4 = r12     // Catch:{ all -> 0x0040 }
            r0.label = r5     // Catch:{ all -> 0x0040 }
            java.lang.Object r11 = r7.emit(r11, r0)     // Catch:{ all -> 0x0040 }
            if (r11 != r1) goto L_0x00c4
            return r1
        L_0x00c4:
            r11 = r12
        L_0x00c5:
            boolean r12 = r6.BsUTWEAMAI()     // Catch:{ all -> 0x0040 }
            if (r12 != 0) goto L_0x008e
            r0.L$0 = r8     // Catch:{ all -> 0x0040 }
            r0.L$1 = r7     // Catch:{ all -> 0x0040 }
            r0.L$2 = r6     // Catch:{ all -> 0x0040 }
            r0.L$3 = r2     // Catch:{ all -> 0x0040 }
            r0.L$4 = r11     // Catch:{ all -> 0x0040 }
            r0.label = r4     // Catch:{ all -> 0x0040 }
            java.lang.Object r12 = r6.eyd3OXAZgV(r0)     // Catch:{ all -> 0x0040 }
            if (r12 != r1) goto L_0x008e
            return r1
        L_0x00de:
            r8.OyIbF7L6XB(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7031OooOo0o.collect(oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        OooO0Oo(obj);
        return Unit.INSTANCE;
    }

    public final void eyd3OXAZgV() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    public final Object getValue() {
        C8569OooOOOo oooOOOo = C8440Wja3o2vx62.Wja3o2vx62;
        Object obj = _state$volatile$FU.get(this);
        if (obj == oooOOOo) {
            return null;
        }
        return obj;
    }
}
