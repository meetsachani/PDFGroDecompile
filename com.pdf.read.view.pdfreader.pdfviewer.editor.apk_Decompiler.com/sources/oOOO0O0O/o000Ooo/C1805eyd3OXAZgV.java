package oOOO0O0O.o000ooO;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000ooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1805eyd3OXAZgV {
    public final byte[] DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final long eyd3OXAZgV;

    public C1805eyd3OXAZgV(int i, int i2, byte[] bArr) {
        this(-1, bArr, i, i2);
    }

    public static C1805eyd3OXAZgV HISPj7KHQ7(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1804cWbN6pumKk.BsUTWEAMAI[4]]);
        wrap.order(byteOrder);
        wrap.putInt((int) jArr[0]);
        return new C1805eyd3OXAZgV(4, 1, wrap.array());
    }

    public static C1805eyd3OXAZgV Wja3o2vx62(C1796BsUTWEAMAI bsUTWEAMAI, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1804cWbN6pumKk.BsUTWEAMAI[5]]);
        wrap.order(byteOrder);
        C1796BsUTWEAMAI bsUTWEAMAI2 = new C1796BsUTWEAMAI[]{bsUTWEAMAI}[0];
        wrap.putInt((int) bsUTWEAMAI2.HISPj7KHQ7);
        wrap.putInt((int) bsUTWEAMAI2.Wja3o2vx62);
        return new C1805eyd3OXAZgV(5, 1, wrap.array());
    }

    public static C1805eyd3OXAZgV eyd3OXAZgV(int i, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1804cWbN6pumKk.BsUTWEAMAI[3]]);
        wrap.order(byteOrder);
        wrap.putShort((short) new int[]{i}[0]);
        return new C1805eyd3OXAZgV(3, 1, wrap.array());
    }

    public final int BsUTWEAMAI(ByteOrder byteOrder) {
        Serializable cWbN6pumKk = cWbN6pumKk(byteOrder);
        if (cWbN6pumKk == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        } else if (cWbN6pumKk instanceof String) {
            return Integer.parseInt((String) cWbN6pumKk);
        } else {
            if (cWbN6pumKk instanceof long[]) {
                long[] jArr = (long[]) cWbN6pumKk;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (cWbN6pumKk instanceof int[]) {
                int[] iArr = (int[]) cWbN6pumKk;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a integer value");
            }
        }
    }

    public final double DxDJysLV5r(ByteOrder byteOrder) {
        Serializable cWbN6pumKk = cWbN6pumKk(byteOrder);
        if (cWbN6pumKk == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        } else if (cWbN6pumKk instanceof String) {
            return Double.parseDouble((String) cWbN6pumKk);
        } else {
            if (cWbN6pumKk instanceof long[]) {
                long[] jArr = (long[]) cWbN6pumKk;
                if (jArr.length == 1) {
                    return (double) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (cWbN6pumKk instanceof int[]) {
                int[] iArr = (int[]) cWbN6pumKk;
                if (iArr.length == 1) {
                    return (double) iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (cWbN6pumKk instanceof double[]) {
                double[] dArr = (double[]) cWbN6pumKk;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (cWbN6pumKk instanceof C1796BsUTWEAMAI[]) {
                C1796BsUTWEAMAI[] bsUTWEAMAIArr = (C1796BsUTWEAMAI[]) cWbN6pumKk;
                if (bsUTWEAMAIArr.length == 1) {
                    C1796BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAIArr[0];
                    return ((double) bsUTWEAMAI.HISPj7KHQ7) / ((double) bsUTWEAMAI.Wja3o2vx62);
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a double value");
            }
        }
    }

    public final String R7N8DF4OVS(ByteOrder byteOrder) {
        Serializable cWbN6pumKk = cWbN6pumKk(byteOrder);
        if (cWbN6pumKk == null) {
            return null;
        }
        if (cWbN6pumKk instanceof String) {
            return (String) cWbN6pumKk;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (cWbN6pumKk instanceof long[]) {
            long[] jArr = (long[]) cWbN6pumKk;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (cWbN6pumKk instanceof int[]) {
            int[] iArr = (int[]) cWbN6pumKk;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (cWbN6pumKk instanceof double[]) {
            double[] dArr = (double[]) cWbN6pumKk;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (!(cWbN6pumKk instanceof C1796BsUTWEAMAI[])) {
            return null;
        } else {
            C1796BsUTWEAMAI[] bsUTWEAMAIArr = (C1796BsUTWEAMAI[]) cWbN6pumKk;
            while (i < bsUTWEAMAIArr.length) {
                sb.append(bsUTWEAMAIArr[i].HISPj7KHQ7);
                sb.append('/');
                sb.append(bsUTWEAMAIArr[i].Wja3o2vx62);
                i++;
                if (i != bsUTWEAMAIArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
    }

    /* JADX WARNING: type inference failed for: r15v22, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v23, types: [long[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v24, types: [oOOO0O0O.o000ooO.BsUTWEAMAI[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v25, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v26, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v27, types: [oOOO0O0O.o000ooO.BsUTWEAMAI[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v28, types: [double[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v29, types: [double[], java.io.Serializable] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0172 A[SYNTHETIC, Splitter:B:154:0x0172] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.Serializable cWbN6pumKk(java.nio.ByteOrder r15) {
        /*
            r14 = this;
            r0 = 0
            r1 = 1
            byte[] r2 = r14.DxDJysLV5r
            java.lang.String r3 = "IOException occurred while closing InputStream"
            java.lang.String r4 = "ExifInterface"
            r5 = 0
            oOOO0O0O.o000ooO.Wja3o2vx62 r6 = new oOOO0O0O.o000ooO.Wja3o2vx62     // Catch:{ IOException -> 0x015e, all -> 0x015c }
            r6.<init>((byte[]) r2)     // Catch:{ IOException -> 0x015e, all -> 0x015c }
            r6.Wja3o2vx62(r15)     // Catch:{ IOException -> 0x0036 }
            int r15 = r14.HISPj7KHQ7     // Catch:{ IOException -> 0x0036 }
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r9 = r14.Wja3o2vx62
            switch(r15) {
                case 1: goto L_0x012e;
                case 2: goto L_0x00f0;
                case 3: goto L_0x00db;
                case 4: goto L_0x00c4;
                case 5: goto L_0x00a2;
                case 6: goto L_0x012e;
                case 7: goto L_0x00f0;
                case 8: goto L_0x008d;
                case 9: goto L_0x0078;
                case 10: goto L_0x0058;
                case 11: goto L_0x0042;
                case 12: goto L_0x0026;
                default: goto L_0x001d;
            }
        L_0x001d:
            r6.close()     // Catch:{ IOException -> 0x0021 }
            goto L_0x0025
        L_0x0021:
            r15 = move-exception
            android.util.Log.e(r4, r3, r15)
        L_0x0025:
            return r5
        L_0x0026:
            double[] r15 = new double[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x0028:
            if (r0 >= r9) goto L_0x0039
            double r7 = r6.readDouble()     // Catch:{ IOException -> 0x0036 }
            r15[r0] = r7     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x0028
        L_0x0032:
            r15 = move-exception
            r5 = r6
            goto L_0x0170
        L_0x0036:
            r15 = move-exception
            goto L_0x0160
        L_0x0039:
            r6.close()     // Catch:{ IOException -> 0x003d }
            goto L_0x0041
        L_0x003d:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x0041:
            return r15
        L_0x0042:
            double[] r15 = new double[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x0044:
            if (r0 >= r9) goto L_0x004f
            float r2 = r6.readFloat()     // Catch:{ IOException -> 0x0036 }
            double r7 = (double) r2     // Catch:{ IOException -> 0x0036 }
            r15[r0] = r7     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x0044
        L_0x004f:
            r6.close()     // Catch:{ IOException -> 0x0053 }
            goto L_0x0057
        L_0x0053:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x0057:
            return r15
        L_0x0058:
            oOOO0O0O.o000ooO.BsUTWEAMAI[] r15 = new oOOO0O0O.o000ooO.C1796BsUTWEAMAI[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x005a:
            if (r0 >= r9) goto L_0x006f
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0036 }
            long r7 = (long) r2     // Catch:{ IOException -> 0x0036 }
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0036 }
            long r10 = (long) r2     // Catch:{ IOException -> 0x0036 }
            oOOO0O0O.o000ooO.BsUTWEAMAI r2 = new oOOO0O0O.o000ooO.BsUTWEAMAI     // Catch:{ IOException -> 0x0036 }
            r2.<init>(r7, r10)     // Catch:{ IOException -> 0x0036 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x005a
        L_0x006f:
            r6.close()     // Catch:{ IOException -> 0x0073 }
            goto L_0x0077
        L_0x0073:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x0077:
            return r15
        L_0x0078:
            int[] r15 = new int[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x007a:
            if (r0 >= r9) goto L_0x0084
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0036 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x007a
        L_0x0084:
            r6.close()     // Catch:{ IOException -> 0x0088 }
            goto L_0x008c
        L_0x0088:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x008c:
            return r15
        L_0x008d:
            int[] r15 = new int[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x008f:
            if (r0 >= r9) goto L_0x0099
            short r2 = r6.readShort()     // Catch:{ IOException -> 0x0036 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x008f
        L_0x0099:
            r6.close()     // Catch:{ IOException -> 0x009d }
            goto L_0x00a1
        L_0x009d:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x00a1:
            return r15
        L_0x00a2:
            oOOO0O0O.o000ooO.BsUTWEAMAI[] r15 = new oOOO0O0O.o000ooO.C1796BsUTWEAMAI[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x00a4:
            if (r0 >= r9) goto L_0x00bb
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0036 }
            long r10 = (long) r2     // Catch:{ IOException -> 0x0036 }
            long r10 = r10 & r7
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0036 }
            long r12 = (long) r2     // Catch:{ IOException -> 0x0036 }
            long r12 = r12 & r7
            oOOO0O0O.o000ooO.BsUTWEAMAI r2 = new oOOO0O0O.o000ooO.BsUTWEAMAI     // Catch:{ IOException -> 0x0036 }
            r2.<init>(r10, r12)     // Catch:{ IOException -> 0x0036 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x00a4
        L_0x00bb:
            r6.close()     // Catch:{ IOException -> 0x00bf }
            goto L_0x00c3
        L_0x00bf:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x00c3:
            return r15
        L_0x00c4:
            long[] r15 = new long[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x00c6:
            if (r0 >= r9) goto L_0x00d2
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0036 }
            long r10 = (long) r2     // Catch:{ IOException -> 0x0036 }
            long r10 = r10 & r7
            r15[r0] = r10     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x00c6
        L_0x00d2:
            r6.close()     // Catch:{ IOException -> 0x00d6 }
            goto L_0x00da
        L_0x00d6:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x00da:
            return r15
        L_0x00db:
            int[] r15 = new int[r9]     // Catch:{ IOException -> 0x0036 }
        L_0x00dd:
            if (r0 >= r9) goto L_0x00e7
            int r2 = r6.readUnsignedShort()     // Catch:{ IOException -> 0x0036 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0036 }
            int r0 = r0 + r1
            goto L_0x00dd
        L_0x00e7:
            r6.close()     // Catch:{ IOException -> 0x00eb }
            goto L_0x00ef
        L_0x00eb:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x00ef:
            return r15
        L_0x00f0:
            byte[] r15 = oOOO0O0O.o000ooO.C1804cWbN6pumKk.R7N8DF4OVS     // Catch:{ IOException -> 0x0036 }
            int r15 = r15.length     // Catch:{ IOException -> 0x0036 }
            if (r9 < r15) goto L_0x0105
            r15 = r0
        L_0x00f6:
            byte[] r7 = oOOO0O0O.o000ooO.C1804cWbN6pumKk.R7N8DF4OVS     // Catch:{ IOException -> 0x0036 }
            int r8 = r7.length     // Catch:{ IOException -> 0x0036 }
            if (r15 >= r8) goto L_0x0104
            byte r8 = r2[r15]     // Catch:{ IOException -> 0x0036 }
            byte r7 = r7[r15]     // Catch:{ IOException -> 0x0036 }
            if (r8 == r7) goto L_0x0102
            goto L_0x0105
        L_0x0102:
            int r15 = r15 + r1
            goto L_0x00f6
        L_0x0104:
            int r0 = r7.length     // Catch:{ IOException -> 0x0036 }
        L_0x0105:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0036 }
            r15.<init>()     // Catch:{ IOException -> 0x0036 }
        L_0x010a:
            if (r0 >= r9) goto L_0x0121
            byte r7 = r2[r0]     // Catch:{ IOException -> 0x0036 }
            if (r7 != 0) goto L_0x0111
            goto L_0x0121
        L_0x0111:
            r8 = 32
            if (r7 < r8) goto L_0x011a
            char r7 = (char) r7     // Catch:{ IOException -> 0x0036 }
            r15.append(r7)     // Catch:{ IOException -> 0x0036 }
            goto L_0x011f
        L_0x011a:
            r7 = 63
            r15.append(r7)     // Catch:{ IOException -> 0x0036 }
        L_0x011f:
            int r0 = r0 + r1
            goto L_0x010a
        L_0x0121:
            java.lang.String r15 = r15.toString()     // Catch:{ IOException -> 0x0036 }
            r6.close()     // Catch:{ IOException -> 0x0129 }
            goto L_0x012d
        L_0x0129:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x012d:
            return r15
        L_0x012e:
            int r15 = r2.length     // Catch:{ IOException -> 0x0036 }
            if (r15 != r1) goto L_0x014c
            byte r15 = r2[r0]     // Catch:{ IOException -> 0x0036 }
            if (r15 < 0) goto L_0x014c
            if (r15 > r1) goto L_0x014c
            java.lang.String r2 = new java.lang.String     // Catch:{ IOException -> 0x0036 }
            int r15 = r15 + 48
            char r15 = (char) r15     // Catch:{ IOException -> 0x0036 }
            char[] r1 = new char[r1]     // Catch:{ IOException -> 0x0036 }
            r1[r0] = r15     // Catch:{ IOException -> 0x0036 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0036 }
            r6.close()     // Catch:{ IOException -> 0x0147 }
            goto L_0x014b
        L_0x0147:
            r15 = move-exception
            android.util.Log.e(r4, r3, r15)
        L_0x014b:
            return r2
        L_0x014c:
            java.lang.String r15 = new java.lang.String     // Catch:{ IOException -> 0x0036 }
            java.nio.charset.Charset r0 = oOOO0O0O.o000ooO.C1804cWbN6pumKk.SJowARcXwM     // Catch:{ IOException -> 0x0036 }
            r15.<init>(r2, r0)     // Catch:{ IOException -> 0x0036 }
            r6.close()     // Catch:{ IOException -> 0x0157 }
            goto L_0x015b
        L_0x0157:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x015b:
            return r15
        L_0x015c:
            r15 = move-exception
            goto L_0x0170
        L_0x015e:
            r15 = move-exception
            r6 = r5
        L_0x0160:
            java.lang.String r0 = "IOException occurred during reading a value"
            android.util.Log.w(r4, r0, r15)     // Catch:{ all -> 0x0032 }
            if (r6 == 0) goto L_0x016f
            r6.close()     // Catch:{ IOException -> 0x016b }
            goto L_0x016f
        L_0x016b:
            r15 = move-exception
            android.util.Log.e(r4, r3, r15)
        L_0x016f:
            return r5
        L_0x0170:
            if (r5 == 0) goto L_0x017a
            r5.close()     // Catch:{ IOException -> 0x0176 }
            goto L_0x017a
        L_0x0176:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x017a:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO.C1805eyd3OXAZgV.cWbN6pumKk(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C1804cWbN6pumKk.DxDJysLV5r[this.HISPj7KHQ7]);
        sb.append(", data length:");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.DxDJysLV5r.length, ")");
    }

    public C1805eyd3OXAZgV(long j, byte[] bArr, int i, int i2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = j;
        this.DxDJysLV5r = bArr;
    }
}
