package oOOO0O0O.oOO0oO0O;

import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;
import org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7;
import org.bouncycastle.pqc.crypto.lms.Wja3o2vx62;

public final class OooO0O0 extends OyIbF7L6XB {
    private static OooO00o T1;
    private static OooO00o[] internedKeys;
    private final byte[] I;
    private final byte[] masterSecret;
    private final int maxCacheR;
    private final int maxQ;
    private final HISPj7KHQ7 otsParameters;
    private final Wja3o2vx62 parameters;
    private OooO0OO publicKey;
    private int q;
    private final Map<OooO00o, byte[]> tCache;
    private final C8939OooO00o tDigest;

    static {
        OooO00o oooO00o = new OooO00o(1);
        T1 = oooO00o;
        OooO00o[] oooO00oArr = new OooO00o[129];
        internedKeys = oooO00oArr;
        oooO00oArr[1] = oooO00o;
        int i = 2;
        while (true) {
            OooO00o[] oooO00oArr2 = internedKeys;
            if (i < oooO00oArr2.length) {
                oooO00oArr2[i] = new OooO00o(i);
                i++;
            } else {
                return;
            }
        }
    }

    public OooO0O0(OooO0O0 oooO0O0, int i, int i2) {
        super(true);
        Wja3o2vx62 wja3o2vx62 = oooO0O0.parameters;
        this.parameters = wja3o2vx62;
        this.otsParameters = oooO0O0.otsParameters;
        this.q = i;
        this.I = oooO0O0.I;
        this.maxQ = i2;
        this.masterSecret = oooO0O0.masterSecret;
        this.maxCacheR = 1 << wja3o2vx62.eyd3OXAZgV();
        this.tCache = oooO0O0.tCache;
        this.tDigest = C9104Wja3o2vx62.HISPj7KHQ7(wja3o2vx62.Wja3o2vx62());
        this.publicKey = oooO0O0.publicKey;
    }

    public static OooO0O0 OyIbF7L6XB(byte[] bArr, byte[] bArr2) {
        OooO0O0 SJowARcXwM = SJowARcXwM(bArr);
        SJowARcXwM.publicKey = OooO0OO.HISPj7KHQ7(bArr2);
        return SJowARcXwM;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOO0oO0O.OooO0O0 SJowARcXwM(java.lang.Object r8) {
        /*
            boolean r0 = r8 instanceof oOOO0O0O.oOO0oO0O.OooO0O0
            if (r0 == 0) goto L_0x0007
            oOOO0O0O.oOO0oO0O.OooO0O0 r8 = (oOOO0O0O.oOO0oO0O.OooO0O0) r8
            return r8
        L_0x0007:
            boolean r0 = r8 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0072
            java.io.DataInputStream r8 = (java.io.DataInputStream) r8
            int r0 = r8.readInt()
            if (r0 != 0) goto L_0x006a
            int r0 = r8.readInt()
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r2 = org.bouncycastle.pqc.crypto.lms.Wja3o2vx62.BsUTWEAMAI(r0)
            int r0 = r8.readInt()
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r3 = org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7.R7N8DF4OVS(r0)
            r0 = 16
            byte[] r5 = new byte[r0]
            r8.readFully(r5)
            int r4 = r8.readInt()
            int r6 = r8.readInt()
            int r0 = r8.readInt()
            if (r0 < 0) goto L_0x0062
            int r1 = r8.available()
            if (r0 > r1) goto L_0x004a
            byte[] r7 = new byte[r0]
            r8.readFully(r7)
            oOOO0O0O.oOO0oO0O.OooO0O0 r8 = new oOOO0O0O.oOO0oO0O.OooO0O0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r8
        L_0x004a:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "secret length exceeded "
            r1.<init>(r2)
            int r8 = r8.available()
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        L_0x0062:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "secret length less than zero"
            r8.<init>(r0)
            throw r8
        L_0x006a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "expected version 0 lms private key"
            r8.<init>(r0)
            throw r8
        L_0x0072:
            boolean r0 = r8 instanceof byte[]
            if (r0 == 0) goto L_0x0095
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x008e }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x008e }
            byte[] r8 = (byte[]) r8     // Catch:{ all -> 0x008e }
            r2.<init>(r8)     // Catch:{ all -> 0x008e }
            r1.<init>(r2)     // Catch:{ all -> 0x008e }
            oOOO0O0O.oOO0oO0O.OooO0O0 r8 = SJowARcXwM(r1)     // Catch:{ all -> 0x008b }
            r1.close()
            return r8
        L_0x008b:
            r8 = move-exception
            r0 = r1
            goto L_0x008f
        L_0x008e:
            r8 = move-exception
        L_0x008f:
            if (r0 == 0) goto L_0x0094
            r0.close()
        L_0x0094:
            throw r8
        L_0x0095:
            boolean r0 = r8 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x00a4
            java.io.InputStream r8 = (java.io.InputStream) r8
            byte[] r8 = oOOO0O0O.oOOO0.C9185HISPj7KHQ7.HISPj7KHQ7(r8)
            oOOO0O0O.oOO0oO0O.OooO0O0 r8 = SJowARcXwM(r8)
            return r8
        L_0x00a4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "cannot parse "
            java.lang.String r8 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r8, r1)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.OooO0O0.SJowARcXwM(java.lang.Object):oOOO0O0O.oOO0oO0O.OooO0O0");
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
    public final oOOO0O0O.oOO0oO0O.SJowARcXwM BsUTWEAMAI() {
        /*
            r7 = this;
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r0 = r7.parameters
            int r0 = r0.eyd3OXAZgV()
            int r1 = r7.cWbN6pumKk()
            monitor-enter(r7)
            int r2 = r7.q     // Catch:{ all -> 0x0042 }
            int r3 = r7.maxQ     // Catch:{ all -> 0x0042 }
            if (r2 >= r3) goto L_0x0047
            oOOO0O0O.oOO0oO0O.BsUTWEAMAI r3 = new oOOO0O0O.oOO0oO0O.BsUTWEAMAI     // Catch:{ all -> 0x0042 }
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r4 = r7.otsParameters     // Catch:{ all -> 0x0042 }
            byte[] r5 = r7.I     // Catch:{ all -> 0x0042 }
            byte[] r6 = r7.masterSecret     // Catch:{ all -> 0x0042 }
            r3.<init>(r4, r5, r2, r6)     // Catch:{ all -> 0x0042 }
            monitor-enter(r7)     // Catch:{ all -> 0x0042 }
            int r2 = r7.q     // Catch:{ all -> 0x0044 }
            r4 = 1
            int r2 = r2 + r4
            r7.q = r2     // Catch:{ all -> 0x0044 }
            monitor-exit(r7)     // Catch:{ all -> 0x0042 }
            monitor-exit(r7)     // Catch:{ all -> 0x0042 }
            int r2 = r4 << r0
            int r2 = r2 + r1
            byte[][] r1 = new byte[r0][]
            r5 = 0
        L_0x002b:
            if (r5 >= r0) goto L_0x003b
            int r6 = r4 << r5
            int r6 = r2 / r6
            r6 = r6 ^ r4
            byte[] r6 = r7.eyd3OXAZgV(r6)
            r1[r5] = r6
            int r5 = r5 + 1
            goto L_0x002b
        L_0x003b:
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r0 = r7.parameters
            oOOO0O0O.oOO0oO0O.SJowARcXwM r0 = r3.BsUTWEAMAI(r0, r1)
            return r0
        L_0x0042:
            r0 = move-exception
            goto L_0x004f
        L_0x0044:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0042 }
            throw r0     // Catch:{ all -> 0x0042 }
        L_0x0047:
            org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException r0 = new org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = "ots private key exhausted"
            r0.<init>(r1)     // Catch:{ all -> 0x0042 }
            throw r0     // Catch:{ all -> 0x0042 }
        L_0x004f:
            monitor-exit(r7)     // Catch:{ all -> 0x0042 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.OooO0O0.BsUTWEAMAI():oOOO0O0O.oOO0oO0O.SJowARcXwM");
    }

    public final byte[] DxDJysLV5r(OooO00o oooO00o) {
        synchronized (this.tCache) {
            try {
                byte[] bArr = this.tCache.get(oooO00o);
                if (bArr != null) {
                    return bArr;
                }
                byte[] HISPj7KHQ7 = HISPj7KHQ7(oooO00o.index);
                this.tCache.put(oooO00o, HISPj7KHQ7);
                return HISPj7KHQ7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final byte[] HISPj7KHQ7(int i) {
        int eyd3OXAZgV = 1 << this.parameters.eyd3OXAZgV();
        if (i >= eyd3OXAZgV) {
            byte[] OooO0o = C3607eyd3OXAZgV.OooO0o(this.I);
            this.tDigest.cWbN6pumKk(0, OooO0o.length, OooO0o);
            C8253OooO0Oo.Oooo0oO(i, this.tDigest);
            C8939OooO00o oooO00o = this.tDigest;
            oooO00o.Wja3o2vx62((byte) 16777090);
            oooO00o.Wja3o2vx62((byte) -32126);
            HISPj7KHQ7 hISPj7KHQ7 = this.otsParameters;
            byte[] OooO0o2 = C3607eyd3OXAZgV.OooO0o(this.I);
            int i2 = i - eyd3OXAZgV;
            byte[] OooO0o3 = C3607eyd3OXAZgV.OooO0o(this.masterSecret);
            C8940OooO0O0 HISPj7KHQ7 = C9104Wja3o2vx62.HISPj7KHQ7(hISPj7KHQ7.Wja3o2vx62());
            C9101HISPj7KHQ7 hISPj7KHQ72 = new C9101HISPj7KHQ7();
            hISPj7KHQ72.DxDJysLV5r(OooO0o2);
            hISPj7KHQ72.SJowARcXwM(i2);
            hISPj7KHQ72.cWbN6pumKk();
            hISPj7KHQ72.R7N8DF4OVS(22);
            byte[] Wja3o2vx62 = hISPj7KHQ72.Wja3o2vx62();
            HISPj7KHQ7.cWbN6pumKk(0, Wja3o2vx62.length, Wja3o2vx62);
            C8940OooO0O0 HISPj7KHQ72 = C9104Wja3o2vx62.HISPj7KHQ7(hISPj7KHQ7.Wja3o2vx62());
            C9101HISPj7KHQ7 hISPj7KHQ73 = new C9101HISPj7KHQ7();
            hISPj7KHQ73.DxDJysLV5r(OooO0o2);
            hISPj7KHQ73.SJowARcXwM(i2);
            hISPj7KHQ73.R7N8DF4OVS(HISPj7KHQ72.DxDJysLV5r() + 23);
            byte[] Wja3o2vx622 = hISPj7KHQ73.Wja3o2vx62();
            OooO0o oooO0o = new OooO0o(OooO0o2, OooO0o3, C9104Wja3o2vx62.HISPj7KHQ7(hISPj7KHQ7.Wja3o2vx62()));
            oooO0o.eyd3OXAZgV(i2);
            oooO0o.Wja3o2vx62(0);
            int BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI();
            int DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
            int SJowARcXwM = (1 << hISPj7KHQ7.SJowARcXwM()) - 1;
            int i3 = 0;
            while (i3 < BsUTWEAMAI) {
                oooO0o.HISPj7KHQ7(Wja3o2vx622, 23, i3 < BsUTWEAMAI + -1);
                short s = (short) i3;
                Wja3o2vx622[20] = (byte) (s >>> 8);
                Wja3o2vx622[21] = (byte) s;
                for (int i4 = 0; i4 < SJowARcXwM; i4++) {
                    Wja3o2vx622[22] = (byte) i4;
                    HISPj7KHQ72.cWbN6pumKk(0, Wja3o2vx622.length, Wja3o2vx622);
                    HISPj7KHQ72.R7N8DF4OVS(23, Wja3o2vx622);
                }
                HISPj7KHQ7.cWbN6pumKk(23, DxDJysLV5r, Wja3o2vx622);
                i3++;
            }
            int DxDJysLV5r2 = HISPj7KHQ7.DxDJysLV5r();
            byte[] bArr = new byte[DxDJysLV5r2];
            HISPj7KHQ7.R7N8DF4OVS(0, bArr);
            this.tDigest.cWbN6pumKk(0, DxDJysLV5r2, bArr);
            byte[] bArr2 = new byte[this.tDigest.DxDJysLV5r()];
            this.tDigest.R7N8DF4OVS(0, bArr2);
            return bArr2;
        }
        int i5 = i * 2;
        byte[] eyd3OXAZgV2 = eyd3OXAZgV(i5);
        byte[] eyd3OXAZgV3 = eyd3OXAZgV(i5 + 1);
        byte[] OooO0o4 = C3607eyd3OXAZgV.OooO0o(this.I);
        this.tDigest.cWbN6pumKk(0, OooO0o4.length, OooO0o4);
        C8253OooO0Oo.Oooo0oO(i, this.tDigest);
        C8939OooO00o oooO00o2 = this.tDigest;
        oooO00o2.Wja3o2vx62((byte) 16777091);
        oooO00o2.Wja3o2vx62((byte) -31869);
        this.tDigest.cWbN6pumKk(0, eyd3OXAZgV2.length, eyd3OXAZgV2);
        this.tDigest.cWbN6pumKk(0, eyd3OXAZgV3.length, eyd3OXAZgV3);
        byte[] bArr3 = new byte[this.tDigest.DxDJysLV5r()];
        this.tDigest.R7N8DF4OVS(0, bArr3);
        return bArr3;
    }

    public final byte[] OooO00o() {
        return C3607eyd3OXAZgV.OooO0o(this.masterSecret);
    }

    public final HISPj7KHQ7 OooO0O0() {
        return this.otsParameters;
    }

    public final OooO0OO OooO0OO() {
        OooO0OO oooO0OO;
        synchronized (this) {
            try {
                if (this.publicKey == null) {
                    this.publicKey = new OooO0OO(this.parameters, this.otsParameters, DxDJysLV5r(T1), this.I);
                }
                oooO0OO = this.publicKey;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0OO;
    }

    public final Wja3o2vx62 OooO0Oo() {
        return this.parameters;
    }

    public final long OooO0o0() {
        return (long) (this.maxQ - this.q);
    }

    public final byte[] R7N8DF4OVS() {
        return C3607eyd3OXAZgV.OooO0o(this.I);
    }

    public final OooO0O0 Wja3o2vx62(int i) {
        OooO0O0 oooO0O0;
        synchronized (this) {
            try {
                int i2 = this.q;
                int i3 = i2 + i;
                if (i3 < this.maxQ) {
                    oooO0O0 = new OooO0O0(this, i2, i3);
                    this.q += i;
                } else {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0O0;
    }

    public final synchronized int cWbN6pumKk() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        OooO0OO oooO0OO;
        if (this == obj) {
            return true;
        }
        if (obj == null || OooO0O0.class != obj.getClass()) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        if (this.q != oooO0O0.q || this.maxQ != oooO0O0.maxQ || !Arrays.equals(this.I, oooO0O0.I)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = this.parameters;
        if (wja3o2vx62 == null ? oooO0O0.parameters != null : !wja3o2vx62.equals(oooO0O0.parameters)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = this.otsParameters;
        if (hISPj7KHQ7 == null ? oooO0O0.otsParameters != null : !hISPj7KHQ7.equals(oooO0O0.otsParameters)) {
            return false;
        }
        if (!Arrays.equals(this.masterSecret, oooO0O0.masterSecret)) {
            return false;
        }
        OooO0OO oooO0OO2 = this.publicKey;
        if (oooO0OO2 == null || (oooO0OO = oooO0O0.publicKey) == null) {
            return true;
        }
        return oooO0OO2.equals(oooO0OO);
    }

    public final byte[] eyd3OXAZgV(int i) {
        if (i >= this.maxCacheR) {
            return HISPj7KHQ7(i);
        }
        OooO00o[] oooO00oArr = internedKeys;
        return DxDJysLV5r(i < oooO00oArr.length ? oooO00oArr[i] : new OooO00o(i));
    }

    public final byte[] getEncoded() {
        C9101HISPj7KHQ7 hISPj7KHQ7 = new C9101HISPj7KHQ7();
        hISPj7KHQ7.SJowARcXwM(0);
        hISPj7KHQ7.SJowARcXwM(this.parameters.R7N8DF4OVS());
        hISPj7KHQ7.SJowARcXwM(this.otsParameters.cWbN6pumKk());
        hISPj7KHQ7.DxDJysLV5r(this.I);
        hISPj7KHQ7.SJowARcXwM(this.q);
        hISPj7KHQ7.SJowARcXwM(this.maxQ);
        hISPj7KHQ7.SJowARcXwM(this.masterSecret.length);
        hISPj7KHQ7.DxDJysLV5r(this.masterSecret);
        return hISPj7KHQ7.Wja3o2vx62();
    }

    public final int hashCode() {
        int OooOoO = (C3607eyd3OXAZgV.OooOoO(this.I) + (this.q * 31)) * 31;
        Wja3o2vx62 wja3o2vx62 = this.parameters;
        int i = 0;
        int hashCode = (OooOoO + (wja3o2vx62 != null ? wja3o2vx62.hashCode() : 0)) * 31;
        HISPj7KHQ7 hISPj7KHQ7 = this.otsParameters;
        int OooOoO2 = (C3607eyd3OXAZgV.OooOoO(this.masterSecret) + ((((hashCode + (hISPj7KHQ7 != null ? hISPj7KHQ7.hashCode() : 0)) * 31) + this.maxQ) * 31)) * 31;
        OooO0OO oooO0OO = this.publicKey;
        if (oooO0OO != null) {
            i = oooO0OO.hashCode();
        }
        return OooOoO2 + i;
    }

    public OooO0O0(Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7, int i, byte[] bArr, int i2, byte[] bArr2) {
        super(true);
        this.parameters = wja3o2vx62;
        this.otsParameters = hISPj7KHQ7;
        this.q = i;
        this.I = C3607eyd3OXAZgV.OooO0o(bArr);
        this.maxQ = i2;
        this.masterSecret = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.maxCacheR = 1 << (wja3o2vx62.eyd3OXAZgV() + 1);
        this.tCache = new WeakHashMap();
        this.tDigest = C9104Wja3o2vx62.HISPj7KHQ7(wja3o2vx62.Wja3o2vx62());
    }
}
