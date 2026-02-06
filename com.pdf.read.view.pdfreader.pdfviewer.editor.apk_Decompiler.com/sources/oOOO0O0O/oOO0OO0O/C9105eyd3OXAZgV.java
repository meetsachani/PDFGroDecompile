package oOOO0O0O.oOO0oO0O;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: oOOO0O0O.oOO0oO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9105eyd3OXAZgV extends OyIbF7L6XB {
    private long index = 0;
    private final long indexLimit;
    private final boolean isShard;
    private List<OooO0O0> keys;
    private final int l;
    private C9100DxDJysLV5r publicKey;
    private List<C9102OooO0Oo> sig;

    public C9105eyd3OXAZgV(int i, ArrayList arrayList, ArrayList arrayList2, long j, long j2, boolean z) {
        super(true);
        this.l = i;
        this.keys = Collections.unmodifiableList(arrayList);
        this.sig = Collections.unmodifiableList(arrayList2);
        this.index = j;
        this.indexLimit = j2;
        this.isShard = z;
    }

    public static C9105eyd3OXAZgV DxDJysLV5r(byte[] bArr, byte[] bArr2) {
        C9105eyd3OXAZgV eyd3OXAZgV = eyd3OXAZgV(bArr);
        eyd3OXAZgV.publicKey = C9100DxDJysLV5r.HISPj7KHQ7(bArr2);
        return eyd3OXAZgV;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV eyd3OXAZgV(java.lang.Object r11) {
        /*
            boolean r0 = r11 instanceof oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV
            if (r0 == 0) goto L_0x0007
            oOOO0O0O.oOO0oO0O.eyd3OXAZgV r11 = (oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV) r11
            return r11
        L_0x0007:
            boolean r0 = r11 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0059
            r0 = r11
            java.io.DataInputStream r0 = (java.io.DataInputStream) r0
            int r1 = r0.readInt()
            if (r1 != 0) goto L_0x0051
            int r3 = r0.readInt()
            long r6 = r0.readLong()
            long r8 = r0.readLong()
            boolean r10 = r0.readBoolean()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r0 = 0
            r1 = r0
        L_0x0030:
            if (r1 >= r3) goto L_0x003c
            oOOO0O0O.oOO0oO0O.OooO0O0 r2 = oOOO0O0O.oOO0oO0O.OooO0O0.SJowARcXwM(r11)
            r4.add(r2)
            int r1 = r1 + 1
            goto L_0x0030
        L_0x003c:
            int r1 = r3 + -1
            if (r0 >= r1) goto L_0x004a
            oOOO0O0O.oOO0oO0O.OooO0Oo r1 = oOOO0O0O.oOO0oO0O.C9102OooO0Oo.HISPj7KHQ7(r11)
            r5.add(r1)
            int r0 = r0 + 1
            goto L_0x003c
        L_0x004a:
            oOOO0O0O.oOO0oO0O.eyd3OXAZgV r11 = new oOOO0O0O.oOO0oO0O.eyd3OXAZgV
            r2 = r11
            r2.<init>(r3, r4, r5, r6, r8, r10)
            return r11
        L_0x0051:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "unknown version for hss private key"
            r11.<init>(r0)
            throw r11
        L_0x0059:
            boolean r0 = r11 instanceof byte[]
            if (r0 == 0) goto L_0x007c
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x0075 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0075 }
            byte[] r11 = (byte[]) r11     // Catch:{ all -> 0x0075 }
            r2.<init>(r11)     // Catch:{ all -> 0x0075 }
            r1.<init>(r2)     // Catch:{ all -> 0x0075 }
            oOOO0O0O.oOO0oO0O.eyd3OXAZgV r11 = eyd3OXAZgV(r1)     // Catch:{ all -> 0x0072 }
            r1.close()
            return r11
        L_0x0072:
            r11 = move-exception
            r0 = r1
            goto L_0x0076
        L_0x0075:
            r11 = move-exception
        L_0x0076:
            if (r0 == 0) goto L_0x007b
            r0.close()
        L_0x007b:
            throw r11
        L_0x007c:
            boolean r0 = r11 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x008b
            java.io.InputStream r11 = (java.io.InputStream) r11
            byte[] r11 = oOOO0O0O.oOOO0.C9185HISPj7KHQ7.HISPj7KHQ7(r11)
            oOOO0O0O.oOO0oO0O.eyd3OXAZgV r11 = eyd3OXAZgV(r11)
            return r11
        L_0x008b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "cannot parse "
            java.lang.String r11 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r11, r1)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV.eyd3OXAZgV(java.lang.Object):oOOO0O0O.oOO0oO0O.eyd3OXAZgV");
    }

    public final int BsUTWEAMAI() {
        return this.l;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV HISPj7KHQ7(int r14) {
        /*
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.cWbN6pumKk()     // Catch:{ all -> 0x0038 }
            long r2 = (long) r14     // Catch:{ all -> 0x0038 }
            int r14 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r14 < 0) goto L_0x004b
            long r8 = r13.index     // Catch:{ all -> 0x0038 }
            long r10 = r8 + r2
            r13.index = r10     // Catch:{ all -> 0x0038 }
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x0038 }
            monitor-enter(r13)     // Catch:{ all -> 0x0038 }
            java.util.List<oOOO0O0O.oOO0oO0O.OooO0O0> r14 = r13.keys     // Catch:{ all -> 0x0048 }
            monitor-exit(r13)     // Catch:{ all -> 0x0038 }
            r6.<init>(r14)     // Catch:{ all -> 0x0038 }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x0038 }
            monitor-enter(r13)     // Catch:{ all -> 0x0038 }
            java.util.List<oOOO0O0O.oOO0oO0O.OooO0Oo> r14 = r13.sig     // Catch:{ all -> 0x0045 }
            monitor-exit(r13)     // Catch:{ all -> 0x0038 }
            r7.<init>(r14)     // Catch:{ all -> 0x0038 }
            oOOO0O0O.oOO0oO0O.eyd3OXAZgV r14 = new oOOO0O0O.oOO0oO0O.eyd3OXAZgV     // Catch:{ all -> 0x0038 }
            int r5 = r13.l     // Catch:{ all -> 0x0038 }
            r12 = 1
            r4 = r14
            r4.<init>(r5, r6, r7, r8, r10, r12)     // Catch:{ all -> 0x0038 }
            byte[] r14 = r14.getEncoded()     // Catch:{ Exception -> 0x003a }
            oOOO0O0O.oOO0oO0O.eyd3OXAZgV r14 = eyd3OXAZgV(r14)     // Catch:{ Exception -> 0x003a }
            r13.SJowARcXwM()     // Catch:{ all -> 0x0038 }
            monitor-exit(r13)     // Catch:{ all -> 0x0038 }
            return r14
        L_0x0038:
            r14 = move-exception
            goto L_0x0053
        L_0x003a:
            r14 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x0038 }
            java.lang.String r1 = r14.getMessage()     // Catch:{ all -> 0x0038 }
            r0.<init>(r1, r14)     // Catch:{ all -> 0x0038 }
            throw r0     // Catch:{ all -> 0x0038 }
        L_0x0045:
            r14 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x0038 }
            throw r14     // Catch:{ all -> 0x0038 }
        L_0x0048:
            r14 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x0038 }
            throw r14     // Catch:{ all -> 0x0038 }
        L_0x004b:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0038 }
            java.lang.String r0 = "usageCount exceeds usages remaining in current leaf"
            r14.<init>(r0)     // Catch:{ all -> 0x0038 }
            throw r14     // Catch:{ all -> 0x0038 }
        L_0x0053:
            monitor-exit(r13)     // Catch:{ all -> 0x0038 }
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV.HISPj7KHQ7(int):oOOO0O0O.oOO0oO0O.eyd3OXAZgV");
    }

    public final synchronized C9100DxDJysLV5r R7N8DF4OVS() {
        return new C9100DxDJysLV5r(this.l, this.keys.get(0).OooO0OO());
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00d8, code lost:
        if (r3[r11] == ((long) (r4[r11].cWbN6pumKk() - 1))) goto L_0x00da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00dc, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00ea, code lost:
        if (r3[r11] == ((long) r4[r11].cWbN6pumKk())) goto L_0x00da;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM() {
        /*
            r28 = this;
            r1 = r28
            monitor-enter(r28)
            java.util.List<oOOO0O0O.oOO0oO0O.OooO0O0> r0 = r1.keys     // Catch:{ all -> 0x02d7 }
            monitor-exit(r28)
            int r2 = r0.size()
            long[] r3 = new long[r2]
            long r4 = r28.Wja3o2vx62()
            int r6 = r0.size()
            r7 = 1
            int r6 = r6 - r7
        L_0x0016:
            if (r6 < 0) goto L_0x0035
            java.lang.Object r8 = r0.get(r6)
            oOOO0O0O.oOO0oO0O.OooO0O0 r8 = (oOOO0O0O.oOO0oO0O.OooO0O0) r8
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r8 = r8.OooO0Oo()
            int r9 = r8.eyd3OXAZgV()
            int r9 = r7 << r9
            int r9 = r9 - r7
            long r9 = (long) r9
            long r9 = r9 & r4
            r3[r6] = r9
            int r8 = r8.eyd3OXAZgV()
            long r4 = r4 >>> r8
            int r6 = r6 + -1
            goto L_0x0016
        L_0x0035:
            int r4 = r0.size()
            oOOO0O0O.oOO0oO0O.OooO0O0[] r4 = new oOOO0O0O.oOO0oO0O.OooO0O0[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            oOOO0O0O.oOO0oO0O.OooO0O0[] r4 = (oOOO0O0O.oOO0oO0O.OooO0O0[]) r4
            java.util.List<oOOO0O0O.oOO0oO0O.OooO0Oo> r5 = r1.sig
            int r6 = r5.size()
            oOOO0O0O.oOO0oO0O.OooO0Oo[] r6 = new oOOO0O0O.oOO0oO0O.C9102OooO0Oo[r6]
            java.lang.Object[] r5 = r5.toArray(r6)
            oOOO0O0O.oOO0oO0O.OooO0Oo[] r5 = (oOOO0O0O.oOO0oO0O.C9102OooO0Oo[]) r5
            java.util.List<oOOO0O0O.oOO0oO0O.OooO0O0> r6 = r1.keys
            r8 = 0
            java.lang.Object r6 = r6.get(r8)
            oOOO0O0O.oOO0oO0O.OooO0O0 r6 = (oOOO0O0O.oOO0oO0O.OooO0O0) r6
            r9 = r4[r8]
            int r9 = r9.cWbN6pumKk()
            int r9 = r9 - r7
            long r9 = (long) r9
            r11 = r3[r8]
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L_0x0081
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r9 = r6.OooO0Oo()
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r10 = r6.OooO0O0()
            r11 = r3[r8]
            int r11 = (int) r11
            byte[] r12 = r6.R7N8DF4OVS()
            byte[] r6 = r6.OooO00o()
            oOOO0O0O.oOO0oO0O.OooO0O0 r6 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOO0O(r9, r10, r11, r12, r6)
            r4[r8] = r6
            r6 = r7
            goto L_0x0082
        L_0x0081:
            r6 = r8
        L_0x0082:
            r9 = r7
        L_0x0083:
            if (r9 >= r2) goto L_0x02b5
            int r10 = r9 + -1
            r11 = r4[r10]
            r12 = 16
            byte[] r13 = new byte[r12]
            r14 = 32
            byte[] r15 = new byte[r14]
            oOOO0O0O.oOO0oO0O.OooO0o r12 = new oOOO0O0O.oOO0oO0O.OooO0o
            byte[] r14 = r11.R7N8DF4OVS()
            byte[] r7 = r11.OooO00o()
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r11 = r11.OooO0O0()
            oOOO0O0O.oO0oooOo.OooO r11 = r11.Wja3o2vx62()
            oOOO0O0O.oOO00Ooo.OooO0O0 r11 = oOOO0O0O.oOO0oO0O.C9104Wja3o2vx62.HISPj7KHQ7(r11)
            r12.<init>(r14, r7, r11)
            r11 = r9
            r8 = r3[r10]
            int r8 = (int) r8
            r12.eyd3OXAZgV(r8)
            r8 = -2
            r12.Wja3o2vx62(r8)
            r7 = 1
            r8 = 0
            r12.HISPj7KHQ7(r15, r8, r7)
            r7 = 32
            byte[] r7 = new byte[r7]
            r12.HISPj7KHQ7(r7, r8, r8)
            r9 = 16
            java.lang.System.arraycopy(r7, r8, r13, r8, r9)
            int r8 = r2 + -1
            if (r11 >= r8) goto L_0x00de
            r8 = r3[r11]
            r12 = r4[r11]
            int r12 = r12.cWbN6pumKk()
            r14 = 1
            int r12 = r12 - r14
            r14 = r6
            long r6 = (long) r12
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L_0x00dc
        L_0x00da:
            r6 = 1
            goto L_0x00ed
        L_0x00dc:
            r6 = 0
            goto L_0x00ed
        L_0x00de:
            r14 = r6
            r6 = r3[r11]
            r8 = r4[r11]
            int r8 = r8.cWbN6pumKk()
            long r8 = (long) r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x00dc
            goto L_0x00da
        L_0x00ed:
            r7 = r4[r11]
            byte[] r7 = r7.R7N8DF4OVS()
            boolean r7 = java.util.Arrays.equals(r13, r7)
            if (r7 == 0) goto L_0x0143
            r7 = r4[r11]
            byte[] r7 = r7.OooO00o()
            boolean r7 = java.util.Arrays.equals(r15, r7)
            if (r7 == 0) goto L_0x0143
            if (r6 != 0) goto L_0x0135
            java.lang.Object r6 = r0.get(r11)
            oOOO0O0O.oOO0oO0O.OooO0O0 r6 = (oOOO0O0O.oOO0oO0O.OooO0O0) r6
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r6 = r6.OooO0Oo()
            java.lang.Object r7 = r0.get(r11)
            oOOO0O0O.oOO0oO0O.OooO0O0 r7 = (oOOO0O0O.oOO0oO0O.OooO0O0) r7
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r7 = r7.OooO0O0()
            r8 = r3[r11]
            int r8 = (int) r8
            oOOO0O0O.oOO0oO0O.OooO0O0 r6 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOO0O(r6, r7, r8, r13, r15)
            r4[r11] = r6
            r19 = r0
            r18 = r2
            r21 = r3
            r26 = r4
            r22 = r5
            r20 = r11
            r6 = 1
        L_0x0131:
            r17 = 1
            goto L_0x02a4
        L_0x0135:
            r19 = r0
            r18 = r2
            r21 = r3
            r26 = r4
            r22 = r5
            r20 = r11
            r6 = r14
            goto L_0x0131
        L_0x0143:
            java.lang.Object r6 = r0.get(r11)
            oOOO0O0O.oOO0oO0O.OooO0O0 r6 = (oOOO0O0O.oOO0oO0O.OooO0O0) r6
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r6 = r6.OooO0Oo()
            java.lang.Object r7 = r0.get(r11)
            oOOO0O0O.oOO0oO0O.OooO0O0 r7 = (oOOO0O0O.oOO0oO0O.OooO0O0) r7
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r7 = r7.OooO0O0()
            r8 = r3[r11]
            int r8 = (int) r8
            oOOO0O0O.oOO0oO0O.OooO0O0 r6 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOO0O(r6, r7, r8, r13, r15)
            r4[r11] = r6
            r7 = r4[r10]
            oOOO0O0O.oOO0oO0O.OooO0OO r6 = r6.OooO0OO()
            byte[] r6 = r6.Wja3o2vx62()
            oOOO0O0O.oOO0oO0O.SJowARcXwM r8 = r7.BsUTWEAMAI()
            int r7 = r6.length
            r9 = 0
            r8.cWbN6pumKk(r9, r7, r6)
            oOOO0O0O.oOO0oO0O.BsUTWEAMAI r6 = r8.SJowARcXwM()
            byte[] r9 = r8.OyIbF7L6XB()
            byte[] r12 = r8.HISPj7KHQ7()
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r13 = r6.eyd3OXAZgV()
            int r14 = r13.DxDJysLV5r()
            int r15 = r13.BsUTWEAMAI()
            int r16 = r13.SJowARcXwM()
            int r7 = r15 * r14
            byte[] r7 = new byte[r7]
            oOOO0O0O.oO0oooOo.OooO r18 = r13.Wja3o2vx62()
            r19 = r0
            oOOO0O0O.oOO00Ooo.OooO0O0 r0 = oOOO0O0O.oOO0oO0O.C9104Wja3o2vx62.HISPj7KHQ7(r18)
            r18 = r2
            oOOO0O0O.oOO0oO0O.OooO0o r2 = r6.HISPj7KHQ7()
            int r20 = r13.SJowARcXwM()
            r17 = 1
            int r20 = r17 << r20
            int r20 = r20 + -1
            r21 = r3
            r3 = 0
            r22 = 0
        L_0x01b2:
            int r23 = r14 * 8
            int r24 = r13.SJowARcXwM()
            r25 = r7
            int r7 = r23 / r24
            r23 = 8
            if (r3 >= r7) goto L_0x01e8
            int r22 = r22 + r20
            int r7 = r13.SJowARcXwM()
            int r24 = r3 * r7
            int r24 = r24 / 8
            int r23 = r23 / r7
            r26 = r4
            int r4 = ~r3
            r17 = 1
            int r23 = r23 + -1
            r4 = r4 & r23
            int r4 = r4 * r7
            int r7 = r17 << r7
            int r7 = r7 + -1
            byte r23 = r9[r24]
            int r4 = r23 >>> r4
            r4 = r4 & r7
            int r22 = r22 - r4
            int r3 = r3 + 1
            r7 = r25
            r4 = r26
            goto L_0x01b2
        L_0x01e8:
            r26 = r4
            int r3 = r13.eyd3OXAZgV()
            int r3 = r22 << r3
            int r4 = r3 >>> 8
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            r9[r14] = r4
            int r4 = r14 + 1
            byte r3 = (byte) r3
            r9[r4] = r3
            oOOO0O0O.oOO0oO0O.HISPj7KHQ7 r3 = new oOOO0O0O.oOO0oO0O.HISPj7KHQ7
            r3.<init>()
            byte[] r4 = r6.Wja3o2vx62()
            r3.DxDJysLV5r(r4)
            int r4 = r6.DxDJysLV5r()
            r3.SJowARcXwM(r4)
            int r4 = r14 + 23
            r3.R7N8DF4OVS(r4)
            byte[] r3 = r3.Wja3o2vx62()
            r6 = 0
            r2.Wja3o2vx62(r6)
            r6 = r25
            r7 = 0
        L_0x021f:
            if (r7 >= r15) goto L_0x0280
            r20 = r11
            short r11 = (short) r7
            r22 = r5
            int r5 = r11 >>> 8
            byte r5 = (byte) r5
            r24 = 20
            r3[r24] = r5
            r5 = 21
            byte r11 = (byte) r11
            r3[r5] = r11
            int r5 = r15 + -1
            if (r7 >= r5) goto L_0x0238
            r5 = 1
            goto L_0x0239
        L_0x0238:
            r5 = 0
        L_0x0239:
            r11 = 23
            r2.HISPj7KHQ7(r3, r11, r5)
            int r5 = r7 * r16
            int r5 = r5 / 8
            int r24 = r23 / r16
            int r11 = ~r7
            r17 = 1
            int r24 = r24 + -1
            r11 = r11 & r24
            int r11 = r11 * r16
            int r24 = r17 << r16
            int r24 = r24 + -1
            byte r5 = r9[r5]
            int r5 = r5 >>> r11
            r5 = r5 & r24
            r11 = 0
        L_0x0257:
            if (r11 >= r5) goto L_0x026e
            r24 = 22
            r27 = r2
            byte r2 = (byte) r11
            r3[r24] = r2
            r2 = 0
            r0.cWbN6pumKk(r2, r4, r3)
            r2 = 23
            r0.R7N8DF4OVS(r2, r3)
            int r11 = r11 + 1
            r2 = r27
            goto L_0x0257
        L_0x026e:
            r27 = r2
            r2 = 23
            int r5 = r14 * r7
            java.lang.System.arraycopy(r3, r2, r6, r5, r14)
            int r7 = r7 + 1
            r11 = r20
            r5 = r22
            r2 = r27
            goto L_0x021f
        L_0x0280:
            r22 = r5
            r20 = r11
            r17 = 1
            oOOO0O0O.oOO0oO0O.cWbN6pumKk r0 = new oOOO0O0O.oOO0oO0O.cWbN6pumKk
            r0.<init>(r13, r12, r6)
            oOOO0O0O.oOO0oO0O.OooO0Oo r2 = new oOOO0O0O.oOO0oO0O.OooO0Oo
            oOOO0O0O.oOO0oO0O.BsUTWEAMAI r3 = r8.SJowARcXwM()
            int r3 = r3.DxDJysLV5r()
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r4 = r8.OooO00o()
            byte[][] r5 = r8.BsUTWEAMAI()
            r2.<init>(r3, r0, r4, r5)
            r22[r10] = r2
            r6 = r17
        L_0x02a4:
            int r9 = r20 + 1
            r7 = r17
            r2 = r18
            r0 = r19
            r3 = r21
            r5 = r22
            r4 = r26
            r8 = 0
            goto L_0x0083
        L_0x02b5:
            r26 = r4
            r22 = r5
            r14 = r6
            if (r14 == 0) goto L_0x02d6
            monitor-enter(r28)
            java.util.List r0 = java.util.Arrays.asList(r26)     // Catch:{ all -> 0x02d3 }
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)     // Catch:{ all -> 0x02d3 }
            r1.keys = r0     // Catch:{ all -> 0x02d3 }
            java.util.List r0 = java.util.Arrays.asList(r22)     // Catch:{ all -> 0x02d3 }
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)     // Catch:{ all -> 0x02d3 }
            r1.sig = r0     // Catch:{ all -> 0x02d3 }
            monitor-exit(r28)     // Catch:{ all -> 0x02d3 }
            goto L_0x02d6
        L_0x02d3:
            r0 = move-exception
            monitor-exit(r28)     // Catch:{ all -> 0x02d3 }
            throw r0
        L_0x02d6:
            return
        L_0x02d7:
            r0 = move-exception
            r2 = r0
            monitor-exit(r28)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV.SJowARcXwM():void");
    }

    public final synchronized long Wja3o2vx62() {
        return this.index;
    }

    public final long cWbN6pumKk() {
        return this.indexLimit - this.index;
    }

    public final Object clone() {
        try {
            return eyd3OXAZgV(getEncoded());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9105eyd3OXAZgV.class != obj.getClass()) {
            return false;
        }
        C9105eyd3OXAZgV eyd3oxazgv = (C9105eyd3OXAZgV) obj;
        if (this.l == eyd3oxazgv.l && this.isShard == eyd3oxazgv.isShard && this.indexLimit == eyd3oxazgv.indexLimit && this.index == eyd3oxazgv.index && this.keys.equals(eyd3oxazgv.keys)) {
            return this.sig.equals(eyd3oxazgv.sig);
        }
        return false;
    }

    public final synchronized byte[] getEncoded() {
        C9101HISPj7KHQ7 hISPj7KHQ7;
        try {
            hISPj7KHQ7 = new C9101HISPj7KHQ7();
            hISPj7KHQ7.SJowARcXwM(0);
            hISPj7KHQ7.SJowARcXwM(this.l);
            long j = this.index;
            hISPj7KHQ7.SJowARcXwM((int) (j >>> 32));
            hISPj7KHQ7.SJowARcXwM((int) j);
            long j2 = this.indexLimit;
            hISPj7KHQ7.SJowARcXwM((int) (j2 >>> 32));
            hISPj7KHQ7.SJowARcXwM((int) j2);
            hISPj7KHQ7.HISPj7KHQ7(this.isShard);
            for (OooO0O0 eyd3OXAZgV : this.keys) {
                hISPj7KHQ7.eyd3OXAZgV(eyd3OXAZgV);
            }
            for (C9102OooO0Oo eyd3OXAZgV2 : this.sig) {
                hISPj7KHQ7.eyd3OXAZgV(eyd3OXAZgV2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return hISPj7KHQ7.Wja3o2vx62();
    }

    public final int hashCode() {
        int hashCode = this.keys.hashCode();
        int hashCode2 = this.sig.hashCode();
        long j = this.indexLimit;
        long j2 = this.index;
        return ((((hashCode2 + ((hashCode + (((this.l * 31) + (this.isShard ? 1 : 0)) * 31)) * 31)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }
}
