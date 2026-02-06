package androidx.work.impl.model;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.bouncycastle.crypto.CryptoServicesPermission;

public final class WorkSpec {
    private static final String TAG;
    public C2847cWbN6pumKk BsUTWEAMAI;
    public String DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final OutOfQuotaPolicy OooO;
    public C2819BsUTWEAMAI OooO00o;
    public final int OooO0O0;
    public BackoffPolicy OooO0OO;
    public long OooO0Oo;
    public final long OooO0o;
    public long OooO0o0;
    public final long OooO0oO;
    public boolean OooO0oo;
    public final long OyIbF7L6XB;
    public final C2847cWbN6pumKk R7N8DF4OVS;
    public final long SJowARcXwM;
    public WorkInfo$State Wja3o2vx62;
    public final long cWbN6pumKk;
    public final String eyd3OXAZgV;
    private final int generation;
    private int periodCount;

    static {
        String OyIbF7L6XB2 = C2830OooO0oo.OyIbF7L6XB("WorkSpec");
        C8255OooO0o0.OooOO0o(OyIbF7L6XB2, "tagWithPrefix(\"WorkSpec\")");
        TAG = OyIbF7L6XB2;
    }

    public WorkSpec(String str, WorkInfo$State workInfo$State, String str2, String str3, C2847cWbN6pumKk cwbn6pumkk, C2847cWbN6pumKk cwbn6pumkk2, long j, long j2, long j3, C2819BsUTWEAMAI bsUTWEAMAI, int i, BackoffPolicy backoffPolicy, long j4, long j5, long j6, long j7, boolean z, OutOfQuotaPolicy outOfQuotaPolicy, int i2, int i3) {
        C2847cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk2;
        C2819BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        BackoffPolicy backoffPolicy2 = backoffPolicy;
        OutOfQuotaPolicy outOfQuotaPolicy2 = outOfQuotaPolicy;
        C8255OooO0o0.OooOOO0(str, "id");
        C8255OooO0o0.OooOOO0(workInfo$State, "state");
        C8255OooO0o0.OooOOO0(str2, "workerClassName");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "input");
        C8255OooO0o0.OooOOO0(cwbn6pumkk3, "output");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI2, CryptoServicesPermission.CONSTRAINTS);
        C8255OooO0o0.OooOOO0(backoffPolicy2, "backoffPolicy");
        C8255OooO0o0.OooOOO0(outOfQuotaPolicy2, "outOfQuotaPolicy");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = workInfo$State;
        this.eyd3OXAZgV = str2;
        this.DxDJysLV5r = str3;
        this.BsUTWEAMAI = cwbn6pumkk;
        this.R7N8DF4OVS = cwbn6pumkk3;
        this.cWbN6pumKk = j;
        this.SJowARcXwM = j2;
        this.OyIbF7L6XB = j3;
        this.OooO00o = bsUTWEAMAI2;
        this.OooO0O0 = i;
        this.OooO0OO = backoffPolicy2;
        this.OooO0Oo = j4;
        this.OooO0o0 = j5;
        this.OooO0o = j6;
        this.OooO0oO = j7;
        this.OooO0oo = z;
        this.OooO = outOfQuotaPolicy2;
        this.periodCount = i2;
        this.generation = i3;
    }

    public final boolean BsUTWEAMAI() {
        return this.SJowARcXwM != 0;
    }

    public final boolean DxDJysLV5r() {
        return !C8255OooO0o0.OooO0o(C2819BsUTWEAMAI.HISPj7KHQ7, this.OooO00o);
    }

    public final long HISPj7KHQ7() {
        int i;
        if (this.Wja3o2vx62 != WorkInfo$State.ENQUEUED || (i = this.OooO0O0) <= 0) {
            boolean BsUTWEAMAI2 = BsUTWEAMAI();
            long j = this.cWbN6pumKk;
            long j2 = 0;
            if (BsUTWEAMAI2) {
                int i2 = this.periodCount;
                long j3 = this.OooO0o0;
                if (i2 == 0) {
                    j3 += j;
                }
                long j4 = this.OyIbF7L6XB;
                long j5 = this.SJowARcXwM;
                if (j4 != j5) {
                    if (i2 == 0) {
                        j2 = ((long) -1) * j4;
                    }
                    j3 += j5;
                } else if (i2 != 0) {
                    j2 = j5;
                }
                return j3 + j2;
            }
            long j6 = this.OooO0o0;
            if (j6 == 0) {
                j6 = System.currentTimeMillis();
            }
            return j6 + j;
        }
        return C6676OooO0o.Oooo0oO(this.OooO0OO == BackoffPolicy.LINEAR ? this.OooO0Oo * ((long) i) : (long) Math.scalb((float) this.OooO0Oo, i - 1), 18000000) + this.OooO0o0;
    }

    public final void R7N8DF4OVS(long j) {
        if (j > 18000000) {
            C2830OooO0oo.BsUTWEAMAI().OooO0O0(TAG, "Backoff delay duration exceeds maximum value");
        }
        if (j < 10000) {
            C2830OooO0oo.BsUTWEAMAI().OooO0O0(TAG, "Backoff delay duration less than minimum value");
        }
        this.OooO0Oo = C6676OooO0o.OoooO0O(j, 10000, 18000000);
    }

    public final int Wja3o2vx62() {
        return this.generation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkSpec)) {
            return false;
        }
        WorkSpec workSpec = (WorkSpec) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, workSpec.HISPj7KHQ7) && this.Wja3o2vx62 == workSpec.Wja3o2vx62 && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, workSpec.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, workSpec.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, workSpec.BsUTWEAMAI) && C8255OooO0o0.OooO0o(this.R7N8DF4OVS, workSpec.R7N8DF4OVS) && this.cWbN6pumKk == workSpec.cWbN6pumKk && this.SJowARcXwM == workSpec.SJowARcXwM && this.OyIbF7L6XB == workSpec.OyIbF7L6XB && C8255OooO0o0.OooO0o(this.OooO00o, workSpec.OooO00o) && this.OooO0O0 == workSpec.OooO0O0 && this.OooO0OO == workSpec.OooO0OO && this.OooO0Oo == workSpec.OooO0Oo && this.OooO0o0 == workSpec.OooO0o0 && this.OooO0o == workSpec.OooO0o && this.OooO0oO == workSpec.OooO0oO && this.OooO0oo == workSpec.OooO0oo && this.OooO == workSpec.OooO && this.periodCount == workSpec.periodCount && this.generation == workSpec.generation;
    }

    public final int eyd3OXAZgV() {
        return this.periodCount;
    }

    public final int hashCode() {
        int HISPj7KHQ72 = OooOOO0.HISPj7KHQ7((this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31)) * 31, 31, this.eyd3OXAZgV);
        String str = this.DxDJysLV5r;
        int hashCode = str == null ? 0 : str.hashCode();
        int DxDJysLV5r2 = C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r((this.OooO0OO.hashCode() + C0810OooO0o.Wja3o2vx62(this.OooO0O0, (this.OooO00o.hashCode() + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r((this.R7N8DF4OVS.hashCode() + ((this.BsUTWEAMAI.hashCode() + ((HISPj7KHQ72 + hashCode) * 31)) * 31)) * 31, 31, this.cWbN6pumKk), 31, this.SJowARcXwM), 31, this.OyIbF7L6XB)) * 31, 31)) * 31, 31, this.OooO0Oo), 31, this.OooO0o0), 31, this.OooO0o), 31, this.OooO0oO);
        boolean z = this.OooO0oo;
        if (z) {
            z = true;
        }
        return Integer.hashCode(this.generation) + C0810OooO0o.Wja3o2vx62(this.periodCount, (this.OooO.hashCode() + ((DxDJysLV5r2 + (z ? 1 : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("{WorkSpec: "), this.HISPj7KHQ7, '}');
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ WorkSpec(java.lang.String r31, androidx.work.WorkInfo$State r32, java.lang.String r33, java.lang.String r34, oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk r35, oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk r36, long r37, long r39, long r41, oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI r43, int r44, androidx.work.BackoffPolicy r45, long r46, long r48, long r50, long r52, boolean r54, androidx.work.OutOfQuotaPolicy r55, int r56, int r57, int r58) {
        /*
            r30 = this;
            r0 = r57
            r1 = r0 & 2
            if (r1 == 0) goto L_0x000a
            androidx.work.WorkInfo$State r1 = androidx.work.WorkInfo$State.ENQUEUED
            r4 = r1
            goto L_0x000c
        L_0x000a:
            r4 = r32
        L_0x000c:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0013
            r1 = 0
            r6 = r1
            goto L_0x0015
        L_0x0013:
            r6 = r34
        L_0x0015:
            r1 = r0 & 16
            java.lang.String r2 = "EMPTY"
            if (r1 == 0) goto L_0x0022
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r1 = oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            r7 = r1
            goto L_0x0024
        L_0x0022:
            r7 = r35
        L_0x0024:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x002f
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r1 = oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            r8 = r1
            goto L_0x0031
        L_0x002f:
            r8 = r36
        L_0x0031:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L_0x0039
            r9 = r2
            goto L_0x003b
        L_0x0039:
            r9 = r37
        L_0x003b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0041
            r11 = r2
            goto L_0x0043
        L_0x0041:
            r11 = r39
        L_0x0043:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0049
            r13 = r2
            goto L_0x004b
        L_0x0049:
            r13 = r41
        L_0x004b:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0053
            oOOO0O0O.o00o0Oo0.BsUTWEAMAI r1 = oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI.HISPj7KHQ7
            r15 = r1
            goto L_0x0055
        L_0x0053:
            r15 = r43
        L_0x0055:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r5 = 0
            if (r1 == 0) goto L_0x005d
            r16 = r5
            goto L_0x005f
        L_0x005d:
            r16 = r44
        L_0x005f:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0068
            androidx.work.BackoffPolicy r1 = androidx.work.BackoffPolicy.EXPONENTIAL
            r17 = r1
            goto L_0x006a
        L_0x0068:
            r17 = r45
        L_0x006a:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0071
            r18 = 30000(0x7530, double:1.4822E-319)
            goto L_0x0073
        L_0x0071:
            r18 = r46
        L_0x0073:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x007a
            r20 = r2
            goto L_0x007c
        L_0x007a:
            r20 = r48
        L_0x007c:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0083
            r22 = r2
            goto L_0x0085
        L_0x0083:
            r22 = r50
        L_0x0085:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0090
            r1 = -1
            r24 = r1
            goto L_0x0092
        L_0x0090:
            r24 = r52
        L_0x0092:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x009a
            r26 = r5
            goto L_0x009c
        L_0x009a:
            r26 = r54
        L_0x009c:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00a6
            androidx.work.OutOfQuotaPolicy r1 = androidx.work.OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST
            r27 = r1
            goto L_0x00a8
        L_0x00a6:
            r27 = r55
        L_0x00a8:
            r1 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00b0
            r28 = r5
            goto L_0x00b2
        L_0x00b0:
            r28 = r56
        L_0x00b2:
            r29 = 0
            r2 = r30
            r3 = r31
            r5 = r33
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r16, r17, r18, r20, r22, r24, r26, r27, r28, r29)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.WorkSpec.<init>(java.lang.String, androidx.work.WorkInfo$State, java.lang.String, java.lang.String, oOOO0O0O.o00o0Oo0.cWbN6pumKk, oOOO0O0O.o00o0Oo0.cWbN6pumKk, long, long, long, oOOO0O0O.o00o0Oo0.BsUTWEAMAI, int, androidx.work.BackoffPolicy, long, long, long, long, boolean, androidx.work.OutOfQuotaPolicy, int, int, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public WorkSpec(java.lang.String r32, androidx.work.impl.model.WorkSpec r33) {
        /*
            r31 = this;
            r0 = r33
            r1 = r31
            r2 = r32
            java.lang.String r3 = "other"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r3)
            java.lang.String r4 = r0.eyd3OXAZgV
            androidx.work.WorkInfo$State r3 = r0.Wja3o2vx62
            java.lang.String r5 = r0.DxDJysLV5r
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r7 = new oOOO0O0O.o00o0Oo0.cWbN6pumKk
            r6 = r7
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r8 = r0.BsUTWEAMAI
            r7.<init>((oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk) r8)
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r8 = new oOOO0O0O.o00o0Oo0.cWbN6pumKk
            r7 = r8
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r9 = r0.R7N8DF4OVS
            r8.<init>((oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk) r9)
            long r8 = r0.cWbN6pumKk
            long r10 = r0.SJowARcXwM
            long r12 = r0.OyIbF7L6XB
            oOOO0O0O.o00o0Oo0.BsUTWEAMAI r15 = new oOOO0O0O.o00o0Oo0.BsUTWEAMAI
            r14 = r15
            r30 = r1
            oOOO0O0O.o00o0Oo0.BsUTWEAMAI r1 = r0.OooO00o
            r15.<init>(r1)
            int r15 = r0.OooO0O0
            androidx.work.BackoffPolicy r1 = r0.OooO0OO
            r16 = r1
            long r1 = r0.OooO0Oo
            r17 = r1
            long r1 = r0.OooO0o0
            r19 = r1
            long r1 = r0.OooO0o
            r21 = r1
            long r1 = r0.OooO0oO
            r23 = r1
            boolean r1 = r0.OooO0oo
            r25 = r1
            androidx.work.OutOfQuotaPolicy r1 = r0.OooO
            r26 = r1
            int r0 = r0.periodCount
            r27 = r0
            r28 = 524288(0x80000, float:7.34684E-40)
            r29 = 0
            r2 = r32
            r1 = r30
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r10, r12, r14, r15, r16, r17, r19, r21, r23, r25, r26, r27, r28, r29)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.WorkSpec.<init>(java.lang.String, androidx.work.impl.model.WorkSpec):void");
    }
}
