package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO0oo00.C9158OooO00o;
import oOOO0O0O.oOO0oo00.C9166OooOO0;

public class BDSStateMap implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;
    private final Map<Integer, BDS> bdsState = new TreeMap();
    private transient long maxIndex;

    public BDSStateMap(long j) {
        this.maxIndex = j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.maxIndex);
    }

    public BDS get(int i) {
        return this.bdsState.get(Integer.valueOf(i));
    }

    public long getMaxIndex() {
        return this.maxIndex;
    }

    public boolean isEmpty() {
        return this.bdsState.isEmpty();
    }

    public void put(int i, BDS bds) {
        this.bdsState.put(Integer.valueOf(i), bds);
    }

    public BDS update(int i, byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o) {
        return this.bdsState.put(Integer.valueOf(i), this.bdsState.get(Integer.valueOf(i)).getNextState(bArr, bArr2, oooO00o));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0095, code lost:
        if ((r25 % ((long) java.lang.Math.pow((double) r14, (double) (r12 + 1)))) == 0) goto L_0x009d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void updateState(oOOO0O0O.oOO0oo00.C9166OooOO0 r24, long r25, byte[] r27, byte[] r28) {
        /*
            r23 = this;
            r0 = r23
            r1 = r27
            r2 = r28
            oOOO0O0O.oOO0oo00.OooOOOo r3 = r24.R7N8DF4OVS()
            int r4 = r3.HISPj7KHQ7()
            long r5 = r25 >> r4
            r7 = 1
            long r9 = r7 << r4
            long r9 = r9 - r7
            long r11 = r25 & r9
            int r11 = (int) r11
            oOOO0O0O.oOO0oo00.OyIbF7L6XB r12 = new oOOO0O0O.oOO0oo00.OyIbF7L6XB
            r12.<init>()
            oOOO0O0O.oOO0oo00.OooO0o r12 = r12.SJowARcXwM(r5)
            oOOO0O0O.oOO0oo00.OyIbF7L6XB r12 = (oOOO0O0O.oOO0oo00.C9178OyIbF7L6XB) r12
            r12.OooO0o0(r11)
            oOOO0O0O.oOO0oo00.OooO00o r13 = new oOOO0O0O.oOO0oo00.OooO00o
            r13.<init>(r12)
            r12 = 1
            int r14 = r12 << r4
            int r15 = r14 + -1
            if (r11 >= r15) goto L_0x0046
            r12 = 0
            org.bouncycastle.pqc.crypto.xmss.BDS r16 = r0.get(r12)
            if (r16 == 0) goto L_0x003b
            if (r11 != 0) goto L_0x0043
        L_0x003b:
            org.bouncycastle.pqc.crypto.xmss.BDS r11 = new org.bouncycastle.pqc.crypto.xmss.BDS
            r11.<init>((oOOO0O0O.oOO0oo00.C9172OooOOOo) r3, (byte[]) r1, (byte[]) r2, (oOOO0O0O.oOO0oo00.C9158OooO00o) r13)
            r0.put(r12, r11)
        L_0x0043:
            r0.update(r12, r1, r2, r13)
        L_0x0046:
            r12 = 1
        L_0x0047:
            int r11 = r24.Wja3o2vx62()
            if (r12 >= r11) goto L_0x00d0
            long r7 = r5 & r9
            int r7 = (int) r7
            long r5 = r5 >> r4
            oOOO0O0O.oOO0oo00.OyIbF7L6XB r8 = new oOOO0O0O.oOO0oo00.OyIbF7L6XB
            r8.<init>()
            oOOO0O0O.oOO0oo00.OooO0o r8 = r8.cWbN6pumKk(r12)
            oOOO0O0O.oOO0oo00.OyIbF7L6XB r8 = (oOOO0O0O.oOO0oo00.C9178OyIbF7L6XB) r8
            oOOO0O0O.oOO0oo00.OooO0o r8 = r8.SJowARcXwM(r5)
            oOOO0O0O.oOO0oo00.OyIbF7L6XB r8 = (oOOO0O0O.oOO0oo00.C9178OyIbF7L6XB) r8
            r8.OooO0o0(r7)
            oOOO0O0O.oOO0oo00.OooO00o r11 = new oOOO0O0O.oOO0oo00.OooO00o
            r11.<init>(r8)
            java.util.Map<java.lang.Integer, org.bouncycastle.pqc.crypto.xmss.BDS> r8 = r0.bdsState
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            java.lang.Object r8 = r8.get(r13)
            r17 = 0
            if (r8 == 0) goto L_0x0098
            int r8 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r8 != 0) goto L_0x0082
            r19 = r5
            r21 = r9
            r10 = r4
            goto L_0x00ab
        L_0x0082:
            r8 = r4
            r19 = r5
            double r4 = (double) r14
            int r6 = r12 + 1
            r21 = r9
            r10 = r8
            double r8 = (double) r6
            double r4 = java.lang.Math.pow(r4, r8)
            long r4 = (long) r4
            long r4 = r25 % r4
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 != 0) goto L_0x00ab
            goto L_0x009d
        L_0x0098:
            r19 = r5
            r21 = r9
            r10 = r4
        L_0x009d:
            java.util.Map<java.lang.Integer, org.bouncycastle.pqc.crypto.xmss.BDS> r4 = r0.bdsState
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)
            org.bouncycastle.pqc.crypto.xmss.BDS r6 = new org.bouncycastle.pqc.crypto.xmss.BDS
            r6.<init>((oOOO0O0O.oOO0oo00.C9172OooOOOo) r3, (byte[]) r1, (byte[]) r2, (oOOO0O0O.oOO0oo00.C9158OooO00o) r11)
            r4.put(r5, r6)
        L_0x00ab:
            if (r7 >= r15) goto L_0x00c5
            int r4 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r4 != 0) goto L_0x00b2
            goto L_0x00c5
        L_0x00b2:
            r4 = 1
            long r6 = r25 + r4
            double r8 = (double) r14
            double r4 = (double) r12
            double r4 = java.lang.Math.pow(r8, r4)
            long r4 = (long) r4
            long r6 = r6 % r4
            int r4 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r4 != 0) goto L_0x00c5
            r0.update(r12, r1, r2, r11)
        L_0x00c5:
            int r12 = r12 + 1
            r4 = r10
            r5 = r19
            r9 = r21
            r7 = 1
            goto L_0x0047
        L_0x00d0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.xmss.BDSStateMap.updateState(oOOO0O0O.oOO0oo00.OooOO0, long, byte[], byte[]):void");
    }

    public BDSStateMap withWOTSDigest(C8812OooO oooO) {
        BDSStateMap bDSStateMap = new BDSStateMap(this.maxIndex);
        for (Integer next : this.bdsState.keySet()) {
            bDSStateMap.bdsState.put(next, this.bdsState.get(next).withWOTSDigest(oooO));
        }
        return bDSStateMap;
    }

    public BDSStateMap(C9166OooOO0 oooOO0, long j, byte[] bArr, byte[] bArr2) {
        this.maxIndex = (1 << oooOO0.HISPj7KHQ7()) - 1;
        for (long j2 = 0; j2 < j; j2++) {
            updateState(oooOO0, j2, bArr, bArr2);
        }
    }

    public BDSStateMap(BDSStateMap bDSStateMap, long j) {
        for (Integer next : bDSStateMap.bdsState.keySet()) {
            this.bdsState.put(next, new BDS(bDSStateMap.bdsState.get(next)));
        }
        this.maxIndex = j;
    }
}
