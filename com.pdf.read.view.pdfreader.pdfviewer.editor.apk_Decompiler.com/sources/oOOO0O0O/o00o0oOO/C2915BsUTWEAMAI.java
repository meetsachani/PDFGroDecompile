package oOOO0O0O.o00o0oOO;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashSet;
import oOOO0O0O.o00o0Oo.C2808OooO0Oo;
import oOOO0O0O.o00o0Oo.C2810OooO0oO;
import oOOO0O0O.o00o0Oo.C2814R7N8DF4OVS;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2832OooOO0O;
import oOOO0O0O.o00o0Oo0.C2834OooOOO;

/* renamed from: oOOO0O0O.o00o0oOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2915BsUTWEAMAI implements Runnable {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("EnqueueRunnable");
    private final C2814R7N8DF4OVS mOperation;
    private final C2810OooO0oO mWorkContinuation;

    public C2915BsUTWEAMAI(C2810OooO0oO oooO0oO, C2814R7N8DF4OVS r7n8df4ovs) {
        this.mWorkContinuation = oooO0oO;
        this.mOperation = r7n8df4ovs;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0190, code lost:
        if (r16 != false) goto L_0x0192;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0192, code lost:
        r2 = (oOOO0O0O.o00o0oO.C2901OooO0oo) r9.OooOoo0();
        r6 = r2.OooO0OO(r5).iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01a4, code lost:
        if (r6.hasNext() == false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01a6, code lost:
        r2.HISPj7KHQ7(((oOOO0O0O.o00o0oO.C2899OooO0o0) r6.next()).HISPj7KHQ7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01b2, code lost:
        r15 = false;
        r16 = false;
        r11 = java.util.Collections.emptyList();
     */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean Wja3o2vx62(oOOO0O0O.o00o0Oo.C2810OooO0oO r20) {
        /*
            java.util.List r0 = r20.OoooO()
            r1 = 0
            if (r0 == 0) goto L_0x004b
            java.util.Iterator r0 = r0.iterator()
            r2 = r1
        L_0x000c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x004c
            java.lang.Object r3 = r0.next()
            oOOO0O0O.o00o0Oo.OooO0oO r3 = (oOOO0O0O.o00o0Oo.C2810OooO0oO) r3
            boolean r4 = r3.OoooOOo()
            if (r4 != 0) goto L_0x0024
            boolean r3 = Wja3o2vx62(r3)
            r2 = r2 | r3
            goto L_0x000c
        L_0x0024:
            oOOO0O0O.o00o0Oo0.OooO0oo r4 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()
            java.lang.String r5 = TAG
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Already enqueued work ids ("
            r6.<init>(r7)
            java.lang.String r7 = ", "
            java.util.List r3 = r3.OoooO0()
            java.lang.String r3 = android.text.TextUtils.join(r7, r3)
            r6.append(r3)
            java.lang.String r3 = ")"
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            r4.OooO0O0(r5, r3)
            goto L_0x000c
        L_0x004b:
            r2 = r1
        L_0x004c:
            java.util.HashSet r0 = oOOO0O0O.o00o0Oo.C2810OooO0oO.OoooOoO(r20)
            oOOO0O0O.o00o0Oo.OooOOO0 r3 = r20.o000oOoO()
            java.util.List r4 = r20.OoooOO0()
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r5)
            java.lang.String[] r0 = (java.lang.String[]) r0
            java.lang.String r5 = r20.OoooO0O()
            androidx.work.ExistingWorkPolicy r6 = r20.OoooO00()
            long r7 = java.lang.System.currentTimeMillis()
            androidx.work.impl.WorkDatabase r9 = r3.o00Ooo()
            if (r0 == 0) goto L_0x0077
            int r11 = r0.length
            if (r11 <= 0) goto L_0x0077
            r11 = 1
            goto L_0x0078
        L_0x0077:
            r11 = r1
        L_0x0078:
            if (r11 == 0) goto L_0x00cd
            int r12 = r0.length
            r13 = r1
            r15 = r13
            r16 = r15
            r14 = 1
        L_0x0080:
            if (r13 >= r12) goto L_0x00d1
            r1 = r0[r13]
            oOOO0O0O.o00o0oO.OooO0o r17 = r9.OooOoo0()
            r10 = r17
            oOOO0O0O.o00o0oO.OooO0oo r10 = (oOOO0O0O.o00o0oO.C2901OooO0oo) r10
            androidx.work.impl.model.WorkSpec r10 = r10.OooO0O0(r1)
            if (r10 != 0) goto L_0x00b3
            oOOO0O0O.o00o0Oo0.OooO0oo r0 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()
            java.lang.String r3 = TAG
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Prerequisite "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = " doesn't exist; not enqueuing"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r0.eyd3OXAZgV(r3, r1)
        L_0x00ae:
            r18 = r2
            r1 = 0
            goto L_0x0281
        L_0x00b3:
            androidx.work.WorkInfo$State r1 = r10.Wja3o2vx62
            androidx.work.WorkInfo$State r10 = androidx.work.WorkInfo$State.SUCCEEDED
            if (r1 != r10) goto L_0x00bb
            r10 = 1
            goto L_0x00bc
        L_0x00bb:
            r10 = 0
        L_0x00bc:
            r14 = r14 & r10
            androidx.work.WorkInfo$State r10 = androidx.work.WorkInfo$State.FAILED
            if (r1 != r10) goto L_0x00c4
            r16 = 1
            goto L_0x00c9
        L_0x00c4:
            androidx.work.WorkInfo$State r10 = androidx.work.WorkInfo$State.CANCELLED
            if (r1 != r10) goto L_0x00c9
            r15 = 1
        L_0x00c9:
            int r13 = r13 + 1
            r1 = 0
            goto L_0x0080
        L_0x00cd:
            r14 = 1
            r15 = 0
            r16 = 0
        L_0x00d1:
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            r10 = 1
            r1 = r1 ^ r10
            if (r1 == 0) goto L_0x01c7
            if (r11 != 0) goto L_0x01c7
            oOOO0O0O.o00o0oO.OooO0o r12 = r9.OooOoo0()
            oOOO0O0O.o00o0oO.OooO0oo r12 = (oOOO0O0O.o00o0oO.C2901OooO0oo) r12
            java.util.ArrayList r12 = r12.OooO0OO(r5)
            boolean r13 = r12.isEmpty()
            if (r13 != 0) goto L_0x01c7
            androidx.work.ExistingWorkPolicy r13 = androidx.work.ExistingWorkPolicy.APPEND
            if (r6 == r13) goto L_0x013f
            androidx.work.ExistingWorkPolicy r13 = androidx.work.ExistingWorkPolicy.APPEND_OR_REPLACE
            if (r6 != r13) goto L_0x00f4
            goto L_0x013f
        L_0x00f4:
            androidx.work.ExistingWorkPolicy r13 = androidx.work.ExistingWorkPolicy.KEEP
            if (r6 != r13) goto L_0x0115
            java.util.Iterator r6 = r12.iterator()
        L_0x00fc:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto L_0x0115
            java.lang.Object r13 = r6.next()
            oOOO0O0O.o00o0oO.OooO0o0 r13 = (oOOO0O0O.o00o0oO.C2899OooO0o0) r13
            androidx.work.WorkInfo$State r13 = r13.Wja3o2vx62
            androidx.work.WorkInfo$State r10 = androidx.work.WorkInfo$State.ENQUEUED
            if (r13 == r10) goto L_0x00ae
            androidx.work.WorkInfo$State r10 = androidx.work.WorkInfo$State.RUNNING
            if (r13 != r10) goto L_0x0113
            goto L_0x00ae
        L_0x0113:
            r10 = 1
            goto L_0x00fc
        L_0x0115:
            oOOO0O0O.o00o0oOO.eyd3OXAZgV r6 = new oOOO0O0O.o00o0oOO.eyd3OXAZgV
            r6.<init>(r3, r5)
            r6.run()
            oOOO0O0O.o00o0oO.OooO0o r6 = r9.OooOoo0()
            java.util.Iterator r10 = r12.iterator()
        L_0x0125:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x013a
            java.lang.Object r12 = r10.next()
            oOOO0O0O.o00o0oO.OooO0o0 r12 = (oOOO0O0O.o00o0oO.C2899OooO0o0) r12
            java.lang.String r12 = r12.HISPj7KHQ7
            r13 = r6
            oOOO0O0O.o00o0oO.OooO0oo r13 = (oOOO0O0O.o00o0oO.C2901OooO0oo) r13
            r13.HISPj7KHQ7(r12)
            goto L_0x0125
        L_0x013a:
            r18 = r2
            r2 = 1
            goto L_0x01ca
        L_0x013f:
            oOOO0O0O.o00o0oO.HISPj7KHQ7 r10 = r9.OooOo0o()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r12 = r12.iterator()
        L_0x014c:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x0188
            java.lang.Object r13 = r12.next()
            oOOO0O0O.o00o0oO.OooO0o0 r13 = (oOOO0O0O.o00o0oO.C2899OooO0o0) r13
            r17 = r12
            java.lang.String r12 = r13.HISPj7KHQ7
            r18 = r2
            r2 = r10
            oOOO0O0O.o00o0oO.eyd3OXAZgV r2 = (oOOO0O0O.o00o0oO.C2909eyd3OXAZgV) r2
            boolean r2 = r2.eyd3OXAZgV(r12)
            if (r2 != 0) goto L_0x0183
            androidx.work.WorkInfo$State r2 = androidx.work.WorkInfo$State.SUCCEEDED
            androidx.work.WorkInfo$State r12 = r13.Wja3o2vx62
            if (r12 != r2) goto L_0x016f
            r2 = 1
            goto L_0x0170
        L_0x016f:
            r2 = 0
        L_0x0170:
            r2 = r2 & r14
            androidx.work.WorkInfo$State r14 = androidx.work.WorkInfo$State.FAILED
            if (r12 != r14) goto L_0x0178
            r16 = 1
            goto L_0x017d
        L_0x0178:
            androidx.work.WorkInfo$State r14 = androidx.work.WorkInfo$State.CANCELLED
            if (r12 != r14) goto L_0x017d
            r15 = 1
        L_0x017d:
            java.lang.String r12 = r13.HISPj7KHQ7
            r11.add(r12)
            r14 = r2
        L_0x0183:
            r12 = r17
            r2 = r18
            goto L_0x014c
        L_0x0188:
            r18 = r2
            androidx.work.ExistingWorkPolicy r2 = androidx.work.ExistingWorkPolicy.APPEND_OR_REPLACE
            if (r6 != r2) goto L_0x01b9
            if (r15 != 0) goto L_0x0192
            if (r16 == 0) goto L_0x01b9
        L_0x0192:
            oOOO0O0O.o00o0oO.OooO0o r2 = r9.OooOoo0()
            oOOO0O0O.o00o0oO.OooO0oo r2 = (oOOO0O0O.o00o0oO.C2901OooO0oo) r2
            java.util.ArrayList r6 = r2.OooO0OO(r5)
            java.util.Iterator r6 = r6.iterator()
        L_0x01a0:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto L_0x01b2
            java.lang.Object r10 = r6.next()
            oOOO0O0O.o00o0oO.OooO0o0 r10 = (oOOO0O0O.o00o0oO.C2899OooO0o0) r10
            java.lang.String r10 = r10.HISPj7KHQ7
            r2.HISPj7KHQ7(r10)
            goto L_0x01a0
        L_0x01b2:
            java.util.List r11 = java.util.Collections.emptyList()
            r15 = 0
            r16 = 0
        L_0x01b9:
            java.lang.Object[] r0 = r11.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r2 = r0.length
            if (r2 <= 0) goto L_0x01c4
            r11 = 1
            goto L_0x01c5
        L_0x01c4:
            r11 = 0
        L_0x01c5:
            r2 = 0
            goto L_0x01ca
        L_0x01c7:
            r18 = r2
            goto L_0x01c5
        L_0x01ca:
            java.util.Iterator r4 = r4.iterator()
        L_0x01ce:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0280
            java.lang.Object r6 = r4.next()
            oOOO0O0O.o00o0Oo0.OooOOo r6 = (oOOO0O0O.o00o0Oo0.C2838OooOOo) r6
            androidx.work.impl.model.WorkSpec r10 = r6.eyd3OXAZgV()
            if (r11 == 0) goto L_0x01f5
            if (r14 != 0) goto L_0x01f5
            if (r16 == 0) goto L_0x01e9
            androidx.work.WorkInfo$State r12 = androidx.work.WorkInfo$State.FAILED
            r10.Wja3o2vx62 = r12
            goto L_0x01f7
        L_0x01e9:
            if (r15 == 0) goto L_0x01f0
            androidx.work.WorkInfo$State r12 = androidx.work.WorkInfo$State.CANCELLED
            r10.Wja3o2vx62 = r12
            goto L_0x01f7
        L_0x01f0:
            androidx.work.WorkInfo$State r12 = androidx.work.WorkInfo$State.BLOCKED
            r10.Wja3o2vx62 = r12
            goto L_0x01f7
        L_0x01f5:
            r10.OooO0o0 = r7
        L_0x01f7:
            androidx.work.WorkInfo$State r12 = r10.Wja3o2vx62
            androidx.work.WorkInfo$State r13 = androidx.work.WorkInfo$State.ENQUEUED
            if (r12 != r13) goto L_0x01fe
            r2 = 1
        L_0x01fe:
            oOOO0O0O.o00o0oO.OooO0o r12 = r9.OooOoo0()
            java.util.List r13 = r3.o00O0O()
            r17 = r2
            java.lang.String r2 = "schedulers"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r2)
            oOOO0O0O.o00o0oO.OooO0oo r12 = (oOOO0O0O.o00o0oO.C2901OooO0oo) r12
            r12.OooO0oO(r10)
            if (r11 == 0) goto L_0x0233
            int r2 = r0.length
            r10 = 0
        L_0x0216:
            if (r10 >= r2) goto L_0x0233
            r12 = r0[r10]
            androidx.work.impl.model.Dependency r13 = new androidx.work.impl.model.Dependency
            r19 = r0
            java.lang.String r0 = r6.HISPj7KHQ7()
            r13.<init>(r0, r12)
            oOOO0O0O.o00o0oO.HISPj7KHQ7 r0 = r9.OooOo0o()
            oOOO0O0O.o00o0oO.eyd3OXAZgV r0 = (oOOO0O0O.o00o0oO.C2909eyd3OXAZgV) r0
            r0.DxDJysLV5r(r13)
            int r10 = r10 + 1
            r0 = r19
            goto L_0x0216
        L_0x0233:
            r19 = r0
            oOOO0O0O.o00o0oO.OooO r0 = r9.OooOoo()
            java.lang.String r2 = r6.HISPj7KHQ7()
            java.util.Set r10 = r6.Wja3o2vx62()
            oOOO0O0O.o00o0oO.OooOO0 r0 = (oOOO0O0O.o00o0oO.C2902OooOO0) r0
            r0.getClass()
            java.lang.String r12 = "tags"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r12)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L_0x0251:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x0266
            java.lang.Object r12 = r10.next()
            java.lang.String r12 = (java.lang.String) r12
            androidx.work.impl.model.WorkTag r13 = new androidx.work.impl.model.WorkTag
            r13.<init>(r12, r2)
            r0.Wja3o2vx62(r13)
            goto L_0x0251
        L_0x0266:
            if (r1 == 0) goto L_0x027a
            oOOO0O0O.o00o0oO.OooO00o r0 = r9.OooOoO()
            androidx.work.impl.model.WorkName r2 = new androidx.work.impl.model.WorkName
            java.lang.String r6 = r6.HISPj7KHQ7()
            r2.<init>(r5, r6)
            oOOO0O0O.o00o0oO.OooO0O0 r0 = (oOOO0O0O.o00o0oO.C2895OooO0O0) r0
            r0.Wja3o2vx62(r2)
        L_0x027a:
            r2 = r17
            r0 = r19
            goto L_0x01ce
        L_0x0280:
            r1 = r2
        L_0x0281:
            r20.OoooOo0()
            r0 = r18 | r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oOO.C2915BsUTWEAMAI.Wja3o2vx62(oOOO0O0O.o00o0Oo.OooO0oO):boolean");
    }

    public final C2814R7N8DF4OVS HISPj7KHQ7() {
        return this.mOperation;
    }

    public final void run() {
        WorkDatabase o00Ooo;
        try {
            C2810OooO0oO oooO0oO = this.mWorkContinuation;
            oooO0oO.getClass();
            if (!C2810OooO0oO.OoooOOO(oooO0oO, new HashSet())) {
                o00Ooo = this.mWorkContinuation.o000oOoO().o00Ooo();
                o00Ooo.R7N8DF4OVS();
                boolean Wja3o2vx62 = Wja3o2vx62(this.mWorkContinuation);
                o00Ooo.OooOo0();
                o00Ooo.OooO00o();
                if (Wja3o2vx62) {
                    C2922OooO0Oo.HISPj7KHQ7(this.mWorkContinuation.o000oOoO().Oooooo(), RescheduleReceiver.class, true);
                    OooOOO0 o000oOoO = this.mWorkContinuation.o000oOoO();
                    C2808OooO0Oo.Wja3o2vx62(o000oOoO.OoooooO(), o000oOoO.o00Ooo(), o000oOoO.o00O0O());
                }
                this.mOperation.HISPj7KHQ7(C2834OooOOO.HISPj7KHQ7);
                return;
            }
            throw new IllegalStateException("WorkContinuation has cycles (" + this.mWorkContinuation + ")");
        } catch (Throwable th) {
            this.mOperation.HISPj7KHQ7(new C2832OooOO0O(th));
        }
    }
}
