package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8364OooOo;
import oOOO0O0O.oO0oOoO0.C8371OooOoOO;
import oOOO0O0O.oO0oOoO0.C8376Oooo;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8379Oooo00O;
import oOOO0O0O.oO0oOoO0.C8382Oooo0OO;
import oOOO0O0O.oO0oOoO0.C8383Oooo0o;
import oOOO0O0O.oO0oOoO0.C8385Oooo0oO;
import oOOO0O0O.oO0oOoO0.C8386Oooo0oo;
import oOOO0O0O.oO0oOoO0.o0Oo0oo;
import oOOO0O0O.oO0oo00O.C8559OooO0o;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public abstract class R7N8DF4OVS extends C8386Oooo0oo implements C8371OooOoOO {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _delayed$volatile$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _isCompleted$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _queue$volatile$FU;
    public static final /* synthetic */ int o0000OO = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Class<R7N8DF4OVS> cls = R7N8DF4OVS.class;
        Class<Object> cls2 = Object.class;
        _queue$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_queue$volatile");
        _delayed$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_delayed$volatile");
        _isCompleted$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleted$volatile");
    }

    public C8378Oooo000 DxDJysLV5r(long j, Runnable runnable, C9869SJowARcXwM sJowARcXwM) {
        return C8364OooOo.HISPj7KHQ7().DxDJysLV5r(j, runnable, sJowARcXwM);
    }

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        o0000O0(runnable);
    }

    public final void eyd3OXAZgV(long j, C8347OooO0O0 oooO0O0) {
        long eyd3OXAZgV = C8376Oooo.eyd3OXAZgV(j);
        if (eyd3OXAZgV < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            C8382Oooo0OO oooo0OO = new C8382Oooo0OO(this, eyd3OXAZgV + nanoTime, oooO0O0);
            o0000OO(nanoTime, oooo0OO);
            oooO0O0.cWbN6pumKk(new C8379Oooo00O(oooo0OO));
        }
    }

    public final boolean o0000O() {
        if (!o00ooo()) {
            return false;
        }
        C8385Oooo0oO oooo0oO = (C8385Oooo0oO) _delayed$volatile$FU.get(this);
        if (oooo0oO != null && !oooo0oO.eyd3OXAZgV()) {
            return false;
        }
        Object obj = _queue$volatile$FU.get(this);
        if (obj != null) {
            if (obj instanceof C8559OooO0o) {
                return ((C8559OooO0o) obj).DxDJysLV5r();
            }
            if (obj != C8376Oooo.CLOSED_EMPTY) {
                return false;
            }
        }
        return true;
    }

    public void o0000O0(Runnable runnable) {
        if (o0000O0O(runnable)) {
            Thread o000000 = o000000();
            if (Thread.currentThread() != o000000) {
                LockSupport.unpark(o000000);
                return;
            }
            return;
        }
        DxDJysLV5r.o0000OOO.o0000O0(runnable);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003c A[LOOP:2: B:21:0x003c->B:24:0x0047, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o0000O0O(java.lang.Runnable r7) {
        /*
            r6 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _queue$volatile$FU
        L_0x0002:
            java.lang.Object r1 = r0.get(r6)
            boolean r2 = r6.o000OO()
            r3 = 0
            if (r2 == 0) goto L_0x000e
            return r3
        L_0x000e:
            r2 = 1
            if (r1 != 0) goto L_0x0022
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = _queue$volatile$FU
        L_0x0013:
            r1 = 0
            boolean r1 = r4.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L_0x001b
            return r2
        L_0x001b:
            java.lang.Object r1 = r4.get(r6)
            if (r1 == 0) goto L_0x0013
            goto L_0x0002
        L_0x0022:
            boolean r4 = r1 instanceof oOOO0O0O.oO0oo00O.C8559OooO0o
            if (r4 == 0) goto L_0x004b
            r4 = r1
            oOOO0O0O.oO0oo00O.OooO0o r4 = (oOOO0O0O.oO0oo00O.C8559OooO0o) r4
            int r5 = r4.HISPj7KHQ7(r7)
            if (r5 == 0) goto L_0x004a
            if (r5 == r2) goto L_0x0036
            r1 = 2
            if (r5 == r1) goto L_0x0035
            goto L_0x0002
        L_0x0035:
            return r3
        L_0x0036:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = _queue$volatile$FU
            oOOO0O0O.oO0oo00O.OooO0o r4 = r4.BsUTWEAMAI()
        L_0x003c:
            boolean r2 = r3.compareAndSet(r6, r1, r4)
            if (r2 == 0) goto L_0x0043
            goto L_0x0002
        L_0x0043:
            java.lang.Object r2 = r3.get(r6)
            if (r2 == r1) goto L_0x003c
            goto L_0x0002
        L_0x004a:
            return r2
        L_0x004b:
            oOOO0O0O.oO0oo00O.OooOOOo r4 = oOOO0O0O.oO0oOoO0.C8376Oooo.CLOSED_EMPTY
            if (r1 != r4) goto L_0x0052
            return r3
        L_0x0052:
            oOOO0O0O.oO0oo00O.OooO0o r3 = new oOOO0O0O.oO0oo00O.OooO0o
            r4 = 8
            r3.<init>(r4, r2)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r3.HISPj7KHQ7(r4)
            r3.HISPj7KHQ7(r7)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = _queue$volatile$FU
        L_0x0064:
            boolean r5 = r4.compareAndSet(r6, r1, r3)
            if (r5 == 0) goto L_0x006b
            return r2
        L_0x006b:
            java.lang.Object r5 = r4.get(r6)
            if (r5 == r1) goto L_0x0064
            goto L_0x0002
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.R7N8DF4OVS.o0000O0O(java.lang.Runnable):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: oOOO0O0O.oO0oOoO0.Oooo0oO} */
    /* JADX WARNING: type inference failed for: r7v2, types: [oOOO0O0O.oO0oo00O.OooOo0] */
    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Object, oOOO0O0O.oO0oOoO0.Oooo0oO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x001b A[LOOP:0: B:6:0x001b->B:9:0x0026, LOOP_START] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0000OO(long r6, oOOO0O0O.oO0oOoO0.C8383Oooo0o r8) {
        /*
            r5 = this;
            boolean r0 = r5.o000OO()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x000a
            r0 = r2
            goto L_0x0038
        L_0x000a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _delayed$volatile$FU
            java.lang.Object r3 = r0.get(r5)
            oOOO0O0O.oO0oOoO0.Oooo0oO r3 = (oOOO0O0O.oO0oOoO0.C8385Oooo0oO) r3
            if (r3 != 0) goto L_0x0034
            oOOO0O0O.oO0oOoO0.Oooo0oO r4 = new oOOO0O0O.oO0oOoO0.Oooo0oO
            r4.<init>()
            r4.HISPj7KHQ7 = r6
        L_0x001b:
            boolean r3 = r0.compareAndSet(r5, r1, r4)
            if (r3 == 0) goto L_0x0022
            goto L_0x0028
        L_0x0022:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == 0) goto L_0x001b
        L_0x0028:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _delayed$volatile$FU
            java.lang.Object r0 = r0.get(r5)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            r3 = r0
            oOOO0O0O.oO0oOoO0.Oooo0oO r3 = (oOOO0O0O.oO0oOoO0.C8385Oooo0oO) r3
        L_0x0034:
            int r0 = r8.DxDJysLV5r(r6, r3, r5)
        L_0x0038:
            if (r0 == 0) goto L_0x0050
            if (r0 == r2) goto L_0x004c
            r6 = 2
            if (r0 != r6) goto L_0x0040
            goto L_0x0076
        L_0x0040:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "unexpected result"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x004c:
            r5.o0000oO(r6, r8)
            goto L_0x0076
        L_0x0050:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = _delayed$volatile$FU
            java.lang.Object r6 = r6.get(r5)
            oOOO0O0O.oO0oOoO0.Oooo0oO r6 = (oOOO0O0O.oO0oOoO0.C8385Oooo0oO) r6
            if (r6 == 0) goto L_0x0067
            monitor-enter(r6)
            oOOO0O0O.oO0oo00O.OooOo0 r7 = r6.Wja3o2vx62()     // Catch:{ all -> 0x0064 }
            monitor-exit(r6)
            r1 = r7
            oOOO0O0O.oO0oOoO0.Oooo0o r1 = (oOOO0O0O.oO0oOoO0.C8383Oooo0o) r1
            goto L_0x0067
        L_0x0064:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        L_0x0067:
            if (r1 != r8) goto L_0x0076
            java.lang.Thread r6 = r5.o000000()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            if (r7 == r6) goto L_0x0076
            java.util.concurrent.locks.LockSupport.unpark(r6)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.R7N8DF4OVS.o0000OO(long, oOOO0O0O.oO0oOoO0.Oooo0o):void");
    }

    public final void o0000OO0() {
        _queue$volatile$FU.set(this, (Object) null);
        _delayed$volatile$FU.set(this, (Object) null);
    }

    public final boolean o000OO() {
        return _isCompleted$volatile$FU.get(this) != 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x006d A[LOOP:2: B:38:0x006d->B:41:0x0078, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x008d A[EDGE_INSN: B:81:0x008d->B:48:0x008d ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long o0OOO0o() {
        /*
            r9 = this;
            boolean r0 = r9.o0O0O00()
            r1 = 0
            if (r0 == 0) goto L_0x0009
            return r1
        L_0x0009:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _delayed$volatile$FU
            java.lang.Object r0 = r0.get(r9)
            oOOO0O0O.oO0oOoO0.Oooo0oO r0 = (oOOO0O0O.oO0oOoO0.C8385Oooo0oO) r0
            r3 = 0
            if (r0 == 0) goto L_0x004b
            boolean r4 = r0.eyd3OXAZgV()
            if (r4 != 0) goto L_0x004b
            long r4 = java.lang.System.nanoTime()
        L_0x001e:
            monitor-enter(r0)
            oOOO0O0O.oO0oo00O.OooOo0 r6 = r0.Wja3o2vx62()     // Catch:{ all -> 0x0038 }
            if (r6 != 0) goto L_0x0028
            monitor-exit(r0)
            r6 = r3
            goto L_0x0044
        L_0x0028:
            oOOO0O0O.oO0oOoO0.Oooo0o r6 = (oOOO0O0O.oO0oOoO0.C8383Oooo0o) r6     // Catch:{ all -> 0x0038 }
            long r7 = r6.o0000OO0     // Catch:{ all -> 0x0038 }
            long r7 = r4 - r7
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r8 = 0
            if (r7 < 0) goto L_0x003a
            boolean r6 = r9.o0000O0O(r6)     // Catch:{ all -> 0x0038 }
            goto L_0x003b
        L_0x0038:
            r1 = move-exception
            goto L_0x0049
        L_0x003a:
            r6 = r8
        L_0x003b:
            if (r6 == 0) goto L_0x0042
            oOOO0O0O.oO0oo00O.OooOo0 r6 = r0.DxDJysLV5r(r8)     // Catch:{ all -> 0x0038 }
            goto L_0x0043
        L_0x0042:
            r6 = r3
        L_0x0043:
            monitor-exit(r0)
        L_0x0044:
            oOOO0O0O.oO0oOoO0.Oooo0o r6 = (oOOO0O0O.oO0oOoO0.C8383Oooo0o) r6
            if (r6 != 0) goto L_0x001e
            goto L_0x004b
        L_0x0049:
            monitor-exit(r0)
            throw r1
        L_0x004b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _queue$volatile$FU
        L_0x004d:
            java.lang.Object r4 = r0.get(r9)
            if (r4 != 0) goto L_0x0054
            goto L_0x008d
        L_0x0054:
            boolean r5 = r4 instanceof oOOO0O0O.oO0oo00O.C8559OooO0o
            if (r5 == 0) goto L_0x007b
            r5 = r4
            oOOO0O0O.oO0oo00O.OooO0o r5 = (oOOO0O0O.oO0oo00O.C8559OooO0o) r5
            java.lang.Object r6 = r5.R7N8DF4OVS()
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oo00O.C8559OooO0o.HISPj7KHQ7
            if (r6 == r7) goto L_0x0067
            r3 = r6
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            goto L_0x008d
        L_0x0067:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = _queue$volatile$FU
            oOOO0O0O.oO0oo00O.OooO0o r5 = r5.BsUTWEAMAI()
        L_0x006d:
            boolean r7 = r6.compareAndSet(r9, r4, r5)
            if (r7 == 0) goto L_0x0074
            goto L_0x004d
        L_0x0074:
            java.lang.Object r7 = r6.get(r9)
            if (r7 == r4) goto L_0x006d
            goto L_0x004d
        L_0x007b:
            oOOO0O0O.oO0oo00O.OooOOOo r5 = oOOO0O0O.oO0oOoO0.C8376Oooo.CLOSED_EMPTY
            if (r4 != r5) goto L_0x0082
            goto L_0x008d
        L_0x0082:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = _queue$volatile$FU
        L_0x0084:
            boolean r6 = r5.compareAndSet(r9, r4, r3)
            if (r6 == 0) goto L_0x00e3
            r3 = r4
            java.lang.Runnable r3 = (java.lang.Runnable) r3
        L_0x008d:
            if (r3 == 0) goto L_0x0093
            r3.run()
            return r1
        L_0x0093:
            long r3 = super.Oooo0o()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x009c
            goto L_0x00e2
        L_0x009c:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _queue$volatile$FU
            java.lang.Object r0 = r0.get(r9)
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 == 0) goto L_0x00be
            boolean r5 = r0 instanceof oOOO0O0O.oO0oo00O.C8559OooO0o
            if (r5 == 0) goto L_0x00b6
            oOOO0O0O.oO0oo00O.OooO0o r0 = (oOOO0O0O.oO0oo00O.C8559OooO0o) r0
            boolean r0 = r0.DxDJysLV5r()
            if (r0 != 0) goto L_0x00be
            goto L_0x00e2
        L_0x00b6:
            oOOO0O0O.oO0oo00O.OooOOOo r5 = oOOO0O0O.oO0oOoO0.C8376Oooo.CLOSED_EMPTY
            if (r0 != r5) goto L_0x00e2
        L_0x00bc:
            r1 = r3
            goto L_0x00e2
        L_0x00be:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _delayed$volatile$FU
            java.lang.Object r0 = r0.get(r9)
            oOOO0O0O.oO0oOoO0.Oooo0oO r0 = (oOOO0O0O.oO0oOoO0.C8385Oooo0oO) r0
            if (r0 == 0) goto L_0x00bc
            monitor-enter(r0)
            oOOO0O0O.oO0oo00O.OooOo0 r5 = r0.Wja3o2vx62()     // Catch:{ all -> 0x00df }
            monitor-exit(r0)
            oOOO0O0O.oO0oOoO0.Oooo0o r5 = (oOOO0O0O.oO0oOoO0.C8383Oooo0o) r5
            if (r5 != 0) goto L_0x00d3
            goto L_0x00bc
        L_0x00d3:
            long r3 = r5.o0000OO0
            long r5 = java.lang.System.nanoTime()
            long r3 = r3 - r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x00bc
            goto L_0x00e2
        L_0x00df:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x00e2:
            return r1
        L_0x00e3:
            java.lang.Object r6 = r5.get(r9)
            if (r6 == r4) goto L_0x0084
            goto L_0x004d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.R7N8DF4OVS.o0OOO0o():long");
    }

    public void shutdown() {
        C8383Oooo0o oooo0o;
        o0Oo0oo.eyd3OXAZgV();
        _isCompleted$volatile$FU.set(this, 1);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _queue$volatile$FU;
        loop0:
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof C8559OooO0o)) {
                    if (obj != C8376Oooo.CLOSED_EMPTY) {
                        C8559OooO0o oooO0o = new C8559OooO0o(8, true);
                        oooO0o.HISPj7KHQ7((Runnable) obj);
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _queue$volatile$FU;
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, oooO0o)) {
                            if (atomicReferenceFieldUpdater2.get(this) != obj) {
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((C8559OooO0o) obj).Wja3o2vx62();
                break;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = _queue$volatile$FU;
            C8569OooOOOo HISPj7KHQ7 = C8376Oooo.CLOSED_EMPTY;
            while (!atomicReferenceFieldUpdater3.compareAndSet(this, (Object) null, HISPj7KHQ7)) {
                if (atomicReferenceFieldUpdater3.get(this) != null) {
                }
            }
            break loop0;
        }
        do {
        } while (o0OOO0o() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            C8385Oooo0oO oooo0oO = (C8385Oooo0oO) _delayed$volatile$FU.get(this);
            if (oooo0oO != null && (oooo0o = (C8383Oooo0o) oooo0oO.BsUTWEAMAI()) != null) {
                o0000oO(nanoTime, oooo0o);
            } else {
                return;
            }
        }
    }
}
