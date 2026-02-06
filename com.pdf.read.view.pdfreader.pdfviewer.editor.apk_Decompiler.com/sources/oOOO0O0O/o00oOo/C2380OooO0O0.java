package oOOO0O0O.o00OoO;

import com.bytedance.sdk.component.vDE.Is.Eq;
import com.bytedance.sdk.component.vDE.Is.vDE;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import oOOO0O0O.oo0OOoo.HISPj7KHQ7;
import oOOO0O0O.oo0OOoo.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00OoO.OooO0O0  reason: case insensitive filesystem */
public final class C2380OooO0O0 implements Eq {
    public long o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Object o0000OOO;

    public /* synthetic */ C2380OooO0O0(Object obj, long j, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = j;
    }

    public void BsUTWEAMAI(int i, boolean z) {
        if (i >= 64) {
            eyd3OXAZgV();
            ((C2380OooO0O0) this.o0000OOO).BsUTWEAMAI(i - 64, z);
            return;
        }
        long j = this.o0000OO;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.o0000OO = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            SJowARcXwM(i);
        } else {
            HISPj7KHQ7(i);
        }
        if (z2 || ((C2380OooO0O0) this.o0000OOO) != null) {
            eyd3OXAZgV();
            ((C2380OooO0O0) this.o0000OOO).BsUTWEAMAI(0, z2);
        }
    }

    public boolean DxDJysLV5r(int i) {
        if (i < 64) {
            return (this.o0000OO & (1 << i)) != 0;
        }
        eyd3OXAZgV();
        return ((C2380OooO0O0) this.o0000OOO).DxDJysLV5r(i - 64);
    }

    public void HISPj7KHQ7(int i) {
        if (i >= 64) {
            C2380OooO0O0 oooO0O0 = (C2380OooO0O0) this.o0000OOO;
            if (oooO0O0 != null) {
                oooO0O0.HISPj7KHQ7(i - 64);
                return;
            }
            return;
        }
        this.o0000OO &= ~(1 << i);
    }

    public void Is(vDE vde, IOException iOException) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OOO;
        Wja3o2vx62.OyIbF7L6XB(wja3o2vx62, wja3o2vx62.vDE, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException.getMessage());
        HISPj7KHQ7.HISPj7KHQ7(wja3o2vx62.vDE);
    }

    public boolean R7N8DF4OVS(int i) {
        if (i >= 64) {
            eyd3OXAZgV();
            return ((C2380OooO0O0) this.o0000OOO).R7N8DF4OVS(i - 64);
        }
        long j = 1 << i;
        long j2 = this.o0000OO;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.o0000OO = j3;
        long j4 = j - 1;
        this.o0000OO = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        C2380OooO0O0 oooO0O0 = (C2380OooO0O0) this.o0000OOO;
        if (oooO0O0 != null) {
            if (oooO0O0.DxDJysLV5r(0)) {
                SJowARcXwM(63);
            }
            ((C2380OooO0O0) this.o0000OOO).R7N8DF4OVS(0);
        }
        return z;
    }

    public void SJowARcXwM(int i) {
        if (i >= 64) {
            eyd3OXAZgV();
            ((C2380OooO0O0) this.o0000OOO).SJowARcXwM(i - 64);
            return;
        }
        this.o0000OO |= 1 << i;
    }

    public int Wja3o2vx62(int i) {
        C2380OooO0O0 oooO0O0 = (C2380OooO0O0) this.o0000OOO;
        if (oooO0O0 == null) {
            return i >= 64 ? Long.bitCount(this.o0000OO) : Long.bitCount(this.o0000OO & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.o0000OO & ((1 << i) - 1));
        }
        return Long.bitCount(this.o0000OO) + oooO0O0.Wja3o2vx62(i - 64);
    }

    public void cWbN6pumKk() {
        this.o0000OO = 0;
        C2380OooO0O0 oooO0O0 = (C2380OooO0O0) this.o0000OOO;
        if (oooO0O0 != null) {
            oooO0O0.cWbN6pumKk();
        }
    }

    public void eyd3OXAZgV() {
        if (((C2380OooO0O0) this.o0000OOO) == null) {
            this.o0000OOO = new C2380OooO0O0();
        }
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 0:
                if (((C2380OooO0O0) this.o0000OOO) == null) {
                    return Long.toBinaryString(this.o0000OO);
                }
                return ((C2380OooO0O0) this.o0000OOO).toString() + "xx" + Long.toBinaryString(this.o0000OO);
            default:
                return super.toString();
        }
    }

    public C2380OooO0O0() {
        this.o0000OO0 = 0;
        this.o0000OO = 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: com.bytedance.sdk.component.vDE.Is.sWS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.bytedance.sdk.component.vDE.Is.sWS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: com.bytedance.sdk.component.vDE.Is.sWS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: com.bytedance.sdk.component.vDE.Is.sWS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: com.bytedance.sdk.component.vDE.Is.sWS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: com.bytedance.sdk.component.vDE.Is.sWS} */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00ef, code lost:
        if (oOOO0O0O.oo0OOoo.Wja3o2vx62.DxDJysLV5r(r4).vZ() == false) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00fb, code lost:
        if (r12 != oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO0OO(r4).length()) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00fd, code lost:
        oOOO0O0O.oo0OOoo.Wja3o2vx62.HISPj7KHQ7(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0100, code lost:
        r4.R7N8DF4OVS(oOOO0O0O.oo0OOoo.Wja3o2vx62.DxDJysLV5r(r4), r24.Eq());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x010b, code lost:
        r5 = r14;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0130 A[Catch:{ all -> 0x0135 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(com.bytedance.sdk.component.vDE.Is.vDE r23, com.bytedance.sdk.component.vDE.Is.Bm r24) {
        /*
            r22 = this;
            r1 = r22
            r2 = r24
            java.lang.Object r0 = r1.o0000OOO
            r4 = r0
            oOOO0O0O.oo0OOoo.Wja3o2vx62 r4 = (oOOO0O0O.oo0OOoo.Wja3o2vx62) r4
            r5 = 0
            if (r2 == 0) goto L_0x010d
            boolean r0 = r24.EM()     // Catch:{ all -> 0x003a }
            if (r0 != 0) goto L_0x0041
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE     // Catch:{ all -> 0x003a }
            int r6 = r24.Eq()     // Catch:{ all -> 0x003a }
            java.lang.String r7 = r24.eV()     // Catch:{ all -> 0x003a }
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OyIbF7L6XB(r4, r0, r6, r7)     // Catch:{ all -> 0x003a }
        L_0x0021:
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r2)
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE
            r0.YWK()
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE
            r0.rJU()
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE
            oOOO0O0O.oo0OOoo.HISPj7KHQ7.HISPj7KHQ7(r0)
            return
        L_0x003a:
            r0 = move-exception
            r11 = r5
            r14 = r11
        L_0x003d:
            r6 = 601(0x259, float:8.42E-43)
            goto L_0x0127
        L_0x0041:
            com.bytedance.sdk.component.vDE.Is.sWS r6 = r24.rJU()     // Catch:{ all -> 0x003a }
            com.bytedance.sdk.component.vDE.Is.sWS r6 = r24.rJU()     // Catch:{ all -> 0x005b }
            long r9 = r1.o0000OO
            if (r0 == 0) goto L_0x0060
            if (r6 == 0) goto L_0x0060
            long r11 = r6.Is()     // Catch:{ all -> 0x005b }
            long r11 = r11 + r9
            java.io.InputStream r0 = r6.Eq()     // Catch:{ all -> 0x005b }
            r12 = r11
            r11 = r0
            goto L_0x0063
        L_0x005b:
            r0 = move-exception
            r11 = r5
            r14 = r11
        L_0x005e:
            r5 = r6
            goto L_0x003d
        L_0x0060:
            r11 = r5
            r12 = 0
        L_0x0063:
            if (r11 != 0) goto L_0x007e
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE     // Catch:{ all -> 0x007b }
            int r7 = r24.Eq()     // Catch:{ all -> 0x007b }
            java.lang.String r8 = r24.eV()     // Catch:{ all -> 0x007b }
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OyIbF7L6XB(r4, r0, r7, r8)     // Catch:{ all -> 0x007b }
        L_0x0074:
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r11)
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r6)
            goto L_0x0021
        L_0x007b:
            r0 = move-exception
            r14 = r5
            goto L_0x005e
        L_0x007e:
            java.io.RandomAccessFile r14 = new java.io.RandomAccessFile     // Catch:{ all -> 0x007b }
            java.io.File r0 = r4.EM     // Catch:{ all -> 0x007b }
            java.lang.String r15 = "rw"
            r14.<init>(r0, r15)     // Catch:{ all -> 0x007b }
            r0 = 8192(0x2000, float:1.14794E-41)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x00b0 }
            r18 = r9
            r15 = 0
            r16 = 0
        L_0x0092:
            int r3 = 8192 - r15
            int r3 = r11.read(r0, r15, r3)     // Catch:{ all -> 0x00b0 }
            r5 = -1
            if (r3 == r5) goto L_0x00e7
            boolean r5 = r4.Eq     // Catch:{ all -> 0x00b0 }
            if (r5 == 0) goto L_0x00b2
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE     // Catch:{ all -> 0x00b0 }
            int r3 = r24.Eq()     // Catch:{ all -> 0x00b0 }
            oOOO0O0O.oo0OOoo.Wja3o2vx62.SJowARcXwM(r4, r0, r3)     // Catch:{ all -> 0x00b0 }
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r14)
            goto L_0x0074
        L_0x00b0:
            r0 = move-exception
            goto L_0x005e
        L_0x00b2:
            int r15 = r15 + r3
            long r7 = (long) r3
            long r16 = r16 + r7
            r7 = 8192(0x2000, double:4.0474E-320)
            long r7 = r16 % r7
            r20 = 0
            int r3 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r3 == 0) goto L_0x00c9
            long r7 = r12 - r9
            int r3 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x00c7
            goto L_0x00c9
        L_0x00c7:
            r3 = 0
            goto L_0x0092
        L_0x00c9:
            java.lang.Long r3 = java.lang.Long.valueOf(r18)     // Catch:{ all -> 0x00b0 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x00b0 }
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r5 = r4.vDE     // Catch:{ all -> 0x00b0 }
            r5.uQ()     // Catch:{ all -> 0x00b0 }
            long r7 = (long) r3
            r14.seek(r7)     // Catch:{ all -> 0x00e1 }
            r3 = 0
            r14.write(r0, r3, r15)     // Catch:{ all -> 0x00e2 }
            goto L_0x00e2
        L_0x00e1:
            r3 = 0
        L_0x00e2:
            long r7 = (long) r15
            long r18 = r18 + r7
            r15 = r3
            goto L_0x0092
        L_0x00e7:
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE     // Catch:{ all -> 0x00b0 }
            boolean r0 = r0.vZ()     // Catch:{ all -> 0x00b0 }
            if (r0 == 0) goto L_0x0100
            java.io.File r0 = r4.EM     // Catch:{ all -> 0x00b0 }
            long r7 = r0.length()     // Catch:{ all -> 0x00b0 }
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 != 0) goto L_0x0100
            oOOO0O0O.oo0OOoo.Wja3o2vx62.HISPj7KHQ7(r4)     // Catch:{ all -> 0x00b0 }
        L_0x0100:
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE     // Catch:{ all -> 0x00b0 }
            int r3 = r24.Eq()     // Catch:{ all -> 0x00b0 }
            r4.R7N8DF4OVS(r0, r3)     // Catch:{ all -> 0x00b0 }
            r5 = r14
            goto L_0x011a
        L_0x010d:
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r0 = r4.vDE     // Catch:{ all -> 0x0123 }
            java.lang.String r3 = "Network link failed."
            r6 = 601(0x259, float:8.42E-43)
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OyIbF7L6XB(r4, r0, r6, r3)     // Catch:{ all -> 0x011f }
            r6 = r5
            r11 = r6
        L_0x011a:
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r5)
            goto L_0x0074
        L_0x011f:
            r0 = move-exception
        L_0x0120:
            r11 = r5
            r14 = r11
            goto L_0x0127
        L_0x0123:
            r0 = move-exception
            r6 = 601(0x259, float:8.42E-43)
            goto L_0x0120
        L_0x0127:
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO0O0(r4)     // Catch:{ all -> 0x0135 }
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r3 = r4.vDE     // Catch:{ all -> 0x0135 }
            if (r2 == 0) goto L_0x0137
            int r6 = r24.Eq()     // Catch:{ all -> 0x0135 }
            goto L_0x0137
        L_0x0135:
            r0 = move-exception
            goto L_0x0149
        L_0x0137:
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0135 }
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OyIbF7L6XB(r4, r3, r6, r0)     // Catch:{ all -> 0x0135 }
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r14)
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r11)
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r5)
            goto L_0x0021
        L_0x0149:
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r14)
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r11)
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r5)
            oOOO0O0O.oo0OOoo.Wja3o2vx62.OooO00o(r4, r2)
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r2 = r4.vDE
            r2.YWK()
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r2 = r4.vDE
            r2.rJU()
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r2 = r4.vDE
            oOOO0O0O.oo0OOoo.HISPj7KHQ7.HISPj7KHQ7(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2380OooO0O0.Is(com.bytedance.sdk.component.vDE.Is.vDE, com.bytedance.sdk.component.vDE.Is.Bm):void");
    }
}
