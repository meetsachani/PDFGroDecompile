package kotlinx.coroutines.flow;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8379Oooo00O;
import oOOO0O0O.oO0oOoo.C8437HISPj7KHQ7;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo.C8441eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.SJowARcXwM;
import oOOO0O0O.oO0oOoo0.C8444HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oO0oOoo0.C8495OoooOoO;
import oOOO0O0O.oO0oOoo0.C8496OoooOoo;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8498Ooooo0o;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlinx.coroutines.flow.OooOOoo  reason: case insensitive filesystem */
public class C7028OooOOoo extends C8437HISPj7KHQ7 implements C8487OoooO, C8444HISPj7KHQ7, SJowARcXwM {
    @Nullable
    private Object[] buffer;
    private final int bufferCapacity;
    private int bufferSize;
    private long minCollectorIndex;
    @NotNull
    private final BufferOverflow onBufferOverflow;
    private int queueSize;
    private final int replay;
    private long replayIndex;

    public C7028OooOOoo(int i, int i2, BufferOverflow bufferOverflow) {
        this.replay = i;
        this.bufferCapacity = i2;
        this.onBufferOverflow = bufferOverflow;
    }

    public static final void OooO0Oo(C7028OooOOoo oooOOoo, C8495OoooOoO ooooOoO) {
        synchronized (oooOOoo) {
            if (ooooOoO.o0000OO >= oooOOoo.OooOO0O()) {
                Object[] objArr = oooOOoo.buffer;
                C8255OooO0o0.OooOO0(objArr);
                long j = ooooOoO.o0000OO;
                if (objArr[((int) j) & (objArr.length - 1)] == ooooOoO) {
                    C8497Ooooo00.eyd3OXAZgV(objArr, j, C8497Ooooo00.HISPj7KHQ7);
                    oooOOoo.OooO0o();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: oOOO0O0O.oO0oOoo0.Ooooo0o} */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00a8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00a9 A[EDGE_INSN: B:52:0x00a9->B:38:0x00a9 ?: BREAK  , SYNTHETIC] */
    public static kotlin.coroutines.intrinsics.CoroutineSingletons OooO0oO(kotlinx.coroutines.flow.C7028OooOOoo r8, oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.SharedFlowImpl$collect$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            kotlinx.coroutines.flow.SharedFlowImpl$collect$1 r0 = (kotlinx.coroutines.flow.SharedFlowImpl$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.SharedFlowImpl$collect$1 r0 = new kotlinx.coroutines.flow.SharedFlowImpl$collect$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L_0x0075
            r8 = 1
            if (r2 == r8) goto L_0x005f
            if (r2 == r4) goto L_0x004b
            if (r2 != r3) goto L_0x0043
            java.lang.Object r8 = r0.L$3
            oOOO0O0O.oO0oOoO0.OoooOoO r8 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r8
            java.lang.Object r9 = r0.L$2
            oOOO0O0O.oO0oOoo0.Ooooo0o r9 = (oOOO0O0O.oO0oOoo0.C8498Ooooo0o) r9
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.flow.OooOOoo r5 = (kotlinx.coroutines.flow.C7028OooOOoo) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0040 }
        L_0x003c:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L_0x008d
        L_0x0040:
            r8 = move-exception
            goto L_0x00cb
        L_0x0043:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x004b:
            java.lang.Object r8 = r0.L$3
            oOOO0O0O.oO0oOoO0.OoooOoO r8 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r8
            java.lang.Object r9 = r0.L$2
            oOOO0O0O.oO0oOoo0.Ooooo0o r9 = (oOOO0O0O.oO0oOoo0.C8498Ooooo0o) r9
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.flow.OooOOoo r5 = (kotlinx.coroutines.flow.C7028OooOOoo) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0040 }
            goto L_0x0090
        L_0x005f:
            java.lang.Object r8 = r0.L$2
            r9 = r8
            oOOO0O0O.oO0oOoo0.Ooooo0o r9 = (oOOO0O0O.oO0oOoo0.C8498Ooooo0o) r9
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r8 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r8
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.OooOOoo r2 = (kotlinx.coroutines.flow.C7028OooOOoo) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0072 }
            r10 = r8
            r8 = r2
            goto L_0x0081
        L_0x0072:
            r8 = move-exception
            r5 = r2
            goto L_0x00cb
        L_0x0075:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.oO0oOoo.eyd3OXAZgV r10 = r8.R7N8DF4OVS()
            oOOO0O0O.oO0oOoo0.Ooooo0o r10 = (oOOO0O0O.oO0oOoo0.C8498Ooooo0o) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x0081:
            oOOO0O0O.oOo00OoO.SJowARcXwM r2 = r0.getContext()     // Catch:{ all -> 0x00c8 }
            oOOO0O0O.oO0oOoO0.OooOOo0 r5 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO     // Catch:{ all -> 0x00c8 }
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r2 = r2.get(r5)     // Catch:{ all -> 0x00c8 }
            oOOO0O0O.oO0oOoO0.OoooOoO r2 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r2     // Catch:{ all -> 0x00c8 }
        L_0x008d:
            r5 = r8
            r8 = r2
            r2 = r10
        L_0x0090:
            java.lang.Object r10 = r5.OooOOOo(r9)     // Catch:{ all -> 0x0040 }
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOoo0.C8497Ooooo00.HISPj7KHQ7     // Catch:{ all -> 0x0040 }
            if (r10 != r6) goto L_0x00a9
            r0.L$0 = r5     // Catch:{ all -> 0x0040 }
            r0.L$1 = r2     // Catch:{ all -> 0x0040 }
            r0.L$2 = r9     // Catch:{ all -> 0x0040 }
            r0.L$3 = r8     // Catch:{ all -> 0x0040 }
            r0.label = r4     // Catch:{ all -> 0x0040 }
            java.lang.Object r10 = r5.OooO0o0(r9, r0)     // Catch:{ all -> 0x0040 }
            if (r10 != r1) goto L_0x0090
            return r1
        L_0x00a9:
            if (r8 == 0) goto L_0x00b7
            boolean r6 = r8.isActive()     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x00b2
            goto L_0x00b7
        L_0x00b2:
            java.util.concurrent.CancellationException r8 = r8.OooOOoo()     // Catch:{ all -> 0x0040 }
            throw r8     // Catch:{ all -> 0x0040 }
        L_0x00b7:
            r0.L$0 = r5     // Catch:{ all -> 0x0040 }
            r0.L$1 = r2     // Catch:{ all -> 0x0040 }
            r0.L$2 = r9     // Catch:{ all -> 0x0040 }
            r0.L$3 = r8     // Catch:{ all -> 0x0040 }
            r0.label = r3     // Catch:{ all -> 0x0040 }
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch:{ all -> 0x0040 }
            if (r10 != r1) goto L_0x003c
            return r1
        L_0x00c8:
            r10 = move-exception
            r5 = r8
            r8 = r10
        L_0x00cb:
            r5.OyIbF7L6XB(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7028OooOOoo.OooO0oO(kotlinx.coroutines.flow.OooOOoo, oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    public final boolean HISPj7KHQ7(Object obj) {
        int i;
        boolean z;
        C9872eyd3OXAZgV[] eyd3oxazgvArr = C8440Wja3o2vx62.HISPj7KHQ7;
        synchronized (this) {
            if (OooOOO(obj)) {
                eyd3oxazgvArr = OooOO0(eyd3oxazgvArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (C9872eyd3OXAZgV eyd3oxazgv : eyd3oxazgvArr) {
            if (eyd3oxazgv != null) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
            }
        }
        return z;
    }

    public final void OooO(Object obj) {
        int i = this.bufferSize + this.queueSize;
        Object[] objArr = this.buffer;
        if (objArr == null) {
            objArr = OooOOO0((Object[]) null, 0, 2);
        } else if (i >= objArr.length) {
            objArr = OooOOO0(objArr, i, objArr.length * 2);
        }
        C8497Ooooo00.eyd3OXAZgV(objArr, OooOO0O() + ((long) i), obj);
    }

    public final void OooO0o() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            C8255OooO0o0.OooOO0(objArr);
            while (this.queueSize > 0) {
                long OooOO0O = OooOO0O();
                int i = this.bufferSize;
                int i2 = this.queueSize;
                if (objArr[((int) ((OooOO0O + ((long) (i + i2))) - 1)) & (objArr.length - 1)] == C8497Ooooo00.HISPj7KHQ7) {
                    this.queueSize = i2 - 1;
                    C8497Ooooo00.eyd3OXAZgV(objArr, OooOO0O() + ((long) (this.bufferSize + this.queueSize)), (Object) null);
                } else {
                    return;
                }
            }
        }
    }

    public final Object OooO0o0(C8498Ooooo0o ooooo0o, C9872eyd3OXAZgV eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        synchronized (this) {
            if (OooOOOO(ooooo0o) < 0) {
                ooooo0o.Wja3o2vx62 = oooO0O0;
            } else {
                oooO0O0.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
            }
            Unit unit = Unit.INSTANCE;
        }
        Object OooO = oooO0O0.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }

    public final void OooO0oo() {
        C8441eyd3OXAZgV[] BsUTWEAMAI;
        Object[] objArr = this.buffer;
        C8255OooO0o0.OooOO0(objArr);
        C8497Ooooo00.eyd3OXAZgV(objArr, OooOO0O(), (Object) null);
        this.bufferSize--;
        long OooOO0O = OooOO0O() + 1;
        if (this.replayIndex < OooOO0O) {
            this.replayIndex = OooOO0O;
        }
        if (this.minCollectorIndex < OooOO0O) {
            if (!(this.nCollectors == 0 || (BsUTWEAMAI = this.slots) == null)) {
                for (C8441eyd3OXAZgV eyd3oxazgv : BsUTWEAMAI) {
                    if (eyd3oxazgv != null) {
                        C8498Ooooo0o ooooo0o = (C8498Ooooo0o) eyd3oxazgv;
                        long j = ooooo0o.HISPj7KHQ7;
                        if (j >= 0 && j < OooOO0O) {
                            ooooo0o.HISPj7KHQ7 = OooOO0O;
                        }
                    }
                }
            }
            this.minCollectorIndex = OooOO0O;
        }
    }

    /* JADX WARNING: type inference failed for: r11v6, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0044, code lost:
        r11 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0044, code lost:
        r11 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        r4 = (oOOO0O0O.oO0oOoo0.C8498Ooooo0o) r4;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV[] OooOO0(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV[] r11) {
        /*
            r10 = this;
            int r0 = r11.length
            int r1 = r10.nCollectors
            if (r1 == 0) goto L_0x0047
            oOOO0O0O.oO0oOoo.eyd3OXAZgV[] r1 = r10.slots
            if (r1 == 0) goto L_0x0047
            int r2 = r1.length
            r3 = 0
        L_0x000f:
            if (r3 >= r2) goto L_0x0047
            r4 = r1[r3]
            if (r4 == 0) goto L_0x0044
            oOOO0O0O.oO0oOoo0.Ooooo0o r4 = (oOOO0O0O.oO0oOoo0.C8498Ooooo0o) r4
            oOOO0O0O.oO0oOoO0.OooO0O0 r5 = r4.Wja3o2vx62
            if (r5 != 0) goto L_0x001c
            goto L_0x0044
        L_0x001c:
            long r6 = r10.OooOOOO(r4)
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 < 0) goto L_0x0044
            int r6 = r11.length
            if (r0 < r6) goto L_0x0039
            int r6 = r11.length
            r7 = 2
            int r6 = r6 * r7
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r6)
            java.lang.String r6 = "copyOf(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r6)
        L_0x0039:
            r6 = r11
            oOOO0O0O.oOo00OoO.eyd3OXAZgV[] r6 = (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.Wja3o2vx62 = r0
            r0 = r7
        L_0x0044:
            int r3 = r3 + 1
            goto L_0x000f
        L_0x0047:
            oOOO0O0O.oOo00OoO.eyd3OXAZgV[] r11 = (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV[]) r11
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7028OooOOoo.OooOO0(oOOO0O0O.oOo00OoO.eyd3OXAZgV[]):oOOO0O0O.oOo00OoO.eyd3OXAZgV[]");
    }

    public final long OooOO0O() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    public final Object OooOO0o() {
        Object[] objArr = this.buffer;
        C8255OooO0o0.OooOO0(objArr);
        return objArr[((int) ((this.replayIndex + ((long) ((int) ((OooOO0O() + ((long) this.bufferSize)) - this.replayIndex)))) - 1)) & (objArr.length - 1)];
    }

    public final boolean OooOOO(Object obj) {
        if (OooO00o() == 0) {
            if (this.replay != 0) {
                OooO(obj);
                int i = this.bufferSize + 1;
                this.bufferSize = i;
                if (i > this.replay) {
                    OooO0oo();
                }
                this.minCollectorIndex = OooOO0O() + ((long) this.bufferSize);
            }
            return true;
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i2 = C8496OoooOoo.HISPj7KHQ7[this.onBufferOverflow.ordinal()];
            if (i2 == 1) {
                return false;
            }
            if (i2 == 2) {
                return true;
            }
        }
        OooO(obj);
        int i3 = this.bufferSize + 1;
        this.bufferSize = i3;
        if (i3 > this.bufferCapacity) {
            OooO0oo();
        }
        long OooOO0O = OooOO0O() + ((long) this.bufferSize);
        long j = this.replayIndex;
        if (((int) (OooOO0O - j)) > this.replay) {
            OooOOo0(j + 1, this.minCollectorIndex, OooOO0O() + ((long) this.bufferSize), OooOO0O() + ((long) this.bufferSize) + ((long) this.queueSize));
        }
        return true;
    }

    public final Object[] OooOOO0(Object[] objArr, int i, int i2) {
        if (i2 > 0) {
            Object[] objArr2 = new Object[i2];
            this.buffer = objArr2;
            if (objArr == null) {
                return objArr2;
            }
            long OooOO0O = OooOO0O();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + OooOO0O;
                C8497Ooooo00.eyd3OXAZgV(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
            return objArr2;
        }
        throw new IllegalStateException("Buffer size overflow".toString());
    }

    public final long OooOOOO(C8498Ooooo0o ooooo0o) {
        long j = ooooo0o.HISPj7KHQ7;
        if (j < OooOO0O() + ((long) this.bufferSize)) {
            return j;
        }
        if (this.bufferCapacity <= 0 && j <= OooOO0O() && this.queueSize != 0) {
            return j;
        }
        return -1;
    }

    public final Object OooOOOo(C8498Ooooo0o ooooo0o) {
        Object obj;
        C9872eyd3OXAZgV[] eyd3oxazgvArr = C8440Wja3o2vx62.HISPj7KHQ7;
        synchronized (this) {
            try {
                long OooOOOO = OooOOOO(ooooo0o);
                if (OooOOOO < 0) {
                    obj = C8497Ooooo00.HISPj7KHQ7;
                } else {
                    long j = ooooo0o.HISPj7KHQ7;
                    Object[] objArr = this.buffer;
                    C8255OooO0o0.OooOO0(objArr);
                    Object obj2 = objArr[((int) OooOOOO) & (objArr.length - 1)];
                    if (obj2 instanceof C8495OoooOoO) {
                        obj2 = ((C8495OoooOoO) obj2).o0000OOO;
                    }
                    ooooo0o.HISPj7KHQ7 = OooOOOO + 1;
                    Object obj3 = obj2;
                    eyd3oxazgvArr = OooOOo(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (C9872eyd3OXAZgV eyd3oxazgv : eyd3oxazgvArr) {
            if (eyd3oxazgv != null) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
            }
        }
        return obj;
    }

    public final C9872eyd3OXAZgV[] OooOOo(long j) {
        long j2;
        C9872eyd3OXAZgV[] eyd3oxazgvArr;
        long j3;
        C8441eyd3OXAZgV[] BsUTWEAMAI;
        int i = (j > this.minCollectorIndex ? 1 : (j == this.minCollectorIndex ? 0 : -1));
        C9872eyd3OXAZgV[] eyd3oxazgvArr2 = C8440Wja3o2vx62.HISPj7KHQ7;
        if (i > 0) {
            return eyd3oxazgvArr2;
        }
        long OooOO0O = OooOO0O();
        long j4 = ((long) this.bufferSize) + OooOO0O;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j4++;
        }
        if (!(this.nCollectors == 0 || (BsUTWEAMAI = this.slots) == null)) {
            for (C8441eyd3OXAZgV eyd3oxazgv : BsUTWEAMAI) {
                if (eyd3oxazgv != null) {
                    long j5 = ((C8498Ooooo0o) eyd3oxazgv).HISPj7KHQ7;
                    if (j5 >= 0 && j5 < j4) {
                        j4 = j5;
                    }
                }
            }
        }
        if (j4 <= this.minCollectorIndex) {
            return eyd3oxazgvArr2;
        }
        long OooOO0O2 = OooOO0O() + ((long) this.bufferSize);
        int min = OooO00o() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (OooOO0O2 - j4))) : this.queueSize;
        long j6 = ((long) this.queueSize) + OooOO0O2;
        C8569OooOOOo oooOOOo = C8497Ooooo00.HISPj7KHQ7;
        int i2 = 1;
        if (min > 0) {
            C9872eyd3OXAZgV[] eyd3oxazgvArr3 = new C9872eyd3OXAZgV[min];
            Object[] objArr = this.buffer;
            C8255OooO0o0.OooOO0(objArr);
            long j7 = OooOO0O2;
            int i3 = 0;
            while (true) {
                if (OooOO0O2 >= j6) {
                    j2 = j4;
                    break;
                }
                j2 = j4;
                Object obj = objArr[((int) OooOO0O2) & (objArr.length - i2)];
                if (obj != oooOOOo) {
                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    C8495OoooOoO ooooOoO = (C8495OoooOoO) obj;
                    int i4 = i3 + 1;
                    eyd3oxazgvArr3[i3] = ooooOoO.o0000OOo;
                    C8497Ooooo00.eyd3OXAZgV(objArr, OooOO0O2, oooOOOo);
                    C8497Ooooo00.eyd3OXAZgV(objArr, j7, ooooOoO.o0000OOO);
                    j3 = 1;
                    j7++;
                    if (i4 >= min) {
                        break;
                    }
                    i3 = i4;
                } else {
                    j3 = 1;
                }
                OooOO0O2 += j3;
                j4 = j2;
                i2 = 1;
            }
            eyd3oxazgvArr = eyd3oxazgvArr3;
            OooOO0O2 = j7;
        } else {
            j2 = j4;
            eyd3oxazgvArr = eyd3oxazgvArr2;
        }
        int i5 = (int) (OooOO0O2 - OooOO0O);
        long j8 = OooO00o() == 0 ? OooOO0O2 : j2;
        long max = Math.max(this.replayIndex, OooOO0O2 - ((long) Math.min(this.replay, i5)));
        if (this.bufferCapacity == 0 && max < j6) {
            Object[] objArr2 = this.buffer;
            C8255OooO0o0.OooOO0(objArr2);
            if (C8255OooO0o0.OooO0o(objArr2[((int) max) & (objArr2.length - 1)], oooOOOo)) {
                OooOO0O2++;
                max++;
            }
        }
        OooOOo0(max, j8, OooOO0O2, j6);
        OooO0o();
        return (eyd3oxazgvArr.length == 0) ^ true ? OooOO0(eyd3oxazgvArr) : eyd3oxazgvArr;
    }

    public final void OooOOo0(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long OooOO0O = OooOO0O(); OooOO0O < min; OooOO0O++) {
            Object[] objArr = this.buffer;
            C8255OooO0o0.OooOO0(objArr);
            C8497Ooooo00.eyd3OXAZgV(objArr, OooOO0O, (Object) null);
        }
        this.replayIndex = j;
        this.minCollectorIndex = j2;
        this.bufferSize = (int) (j3 - min);
        this.queueSize = (int) (j4 - j3);
    }

    public final long OooOOoo() {
        long j = this.replayIndex;
        if (j < this.minCollectorIndex) {
            this.minCollectorIndex = j;
        }
        return j;
    }

    public final C8441eyd3OXAZgV[] SJowARcXwM() {
        return new C8498Ooooo0o[2];
    }

    public final C8507R7N8DF4OVS Wja3o2vx62(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return C8497Ooooo00.DxDJysLV5r(this, sJowARcXwM, i, bufferOverflow);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO0oOoo0.Ooooo0o, oOOO0O0O.oO0oOoo.eyd3OXAZgV] */
    public final C8441eyd3OXAZgV cWbN6pumKk() {
        ? obj = new Object();
        obj.HISPj7KHQ7 = -1;
        return obj;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        return OooO0oO(this, cwbn6pumkk, eyd3oxazgv);
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        C8495OoooOoO ooooOoO;
        C9872eyd3OXAZgV[] eyd3oxazgvArr;
        if (HISPj7KHQ7(obj)) {
            return Unit.INSTANCE;
        }
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        C9872eyd3OXAZgV[] eyd3oxazgvArr2 = C8440Wja3o2vx62.HISPj7KHQ7;
        synchronized (this) {
            try {
                if (OooOOO(obj)) {
                    oooO0O0.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
                    eyd3oxazgvArr = OooOO0(eyd3oxazgvArr2);
                    ooooOoO = null;
                } else {
                    C8495OoooOoO ooooOoO2 = new C8495OoooOoO(this, ((long) (this.bufferSize + this.queueSize)) + OooOO0O(), obj, oooO0O0);
                    OooO(ooooOoO2);
                    this.queueSize++;
                    if (this.bufferCapacity == 0) {
                        eyd3oxazgvArr2 = OooOO0(eyd3oxazgvArr2);
                    }
                    eyd3oxazgvArr = eyd3oxazgvArr2;
                    ooooOoO = ooooOoO2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ooooOoO != null) {
            oooO0O0.cWbN6pumKk(new C8379Oooo00O(ooooOoO));
        }
        for (C9872eyd3OXAZgV eyd3oxazgv2 : eyd3oxazgvArr) {
            if (eyd3oxazgv2 != null) {
                eyd3oxazgv2.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
            }
        }
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (OooO != coroutineSingletons) {
            OooO = Unit.INSTANCE;
        }
        return OooO == coroutineSingletons ? OooO : Unit.INSTANCE;
    }

    public final void eyd3OXAZgV() {
        synchronized (this) {
            OooOOo0(OooOO0O() + ((long) this.bufferSize), this.minCollectorIndex, OooOO0O() + ((long) this.bufferSize), OooOO0O() + ((long) this.bufferSize) + ((long) this.queueSize));
            Unit unit = Unit.INSTANCE;
        }
    }
}
