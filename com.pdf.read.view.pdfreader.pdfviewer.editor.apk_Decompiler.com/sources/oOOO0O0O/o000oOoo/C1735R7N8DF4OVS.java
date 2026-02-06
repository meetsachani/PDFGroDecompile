package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.C0359OooOOo0;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.OooO0o;
import androidx.datastore.preferences.protobuf.OooOOO;
import com.inmobi.commons.core.configs.AdConfig;

/* renamed from: oOOO0O0O.o000oOoo.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C1735R7N8DF4OVS {
    private static volatile int recursionLimit = 100;

    public static int BsUTWEAMAI(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1686OooOOO0 oooOOO0 = (C1686OooOOO0) oooOooO;
        oooOOO0.addDouble(DxDJysLV5r(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int OooOo = OooOo(bArr, i4, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            oooOOO0.addDouble(Double.longBitsToDouble(OyIbF7L6XB(bArr, OooOo)));
            i4 = OooOo + 8;
        }
        return i4;
    }

    public static double DxDJysLV5r(byte[] bArr, int i) {
        return Double.longBitsToDouble(OyIbF7L6XB(bArr, i));
    }

    public static int HISPj7KHQ7(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1738cWbN6pumKk cwbn6pumkk = (C1738cWbN6pumKk) oooOooO;
        int OooOoO = OooOoO(bArr, i2, bsUTWEAMAI);
        cwbn6pumkk.addBoolean(bsUTWEAMAI.Wja3o2vx62 != 0);
        while (OooOoO < i3) {
            int OooOo = OooOo(bArr, OooOoO, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            OooOoO = OooOoO(bArr, OooOo, bsUTWEAMAI);
            cwbn6pumkk.addBoolean(bsUTWEAMAI.Wja3o2vx62 != 0);
        }
        return OooOoO;
    }

    public static int OooO(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            oooOoO.addInt(cWbN6pumKk(bArr, OooOo));
            OooOo += 4;
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooO00o(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
        oooo0OO.addLong(OyIbF7L6XB(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int OooOo = OooOo(bArr, i4, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            oooo0OO.addLong(OyIbF7L6XB(bArr, OooOo));
            i4 = OooOo + 8;
        }
        return i4;
    }

    public static float OooO0O0(byte[] bArr, int i) {
        return Float.intBitsToFloat(cWbN6pumKk(bArr, i));
    }

    public static int OooO0OO(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1695OooOo0O oooOo0O = (C1695OooOo0O) oooOooO;
        oooOo0O.addFloat(OooO0O0(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int OooOo = OooOo(bArr, i4, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            oooOo0O.addFloat(Float.intBitsToFloat(cWbN6pumKk(bArr, OooOo)));
            i4 = OooOo + 4;
        }
        return i4;
    }

    public static int OooO0Oo(C1731Oooooo0 oooooo0, byte[] bArr, int i, int i2, int i3, C1670BsUTWEAMAI bsUTWEAMAI) {
        C0353OooO0Oo newInstance = oooooo0.newInstance();
        int OooOoo0 = OooOoo0(newInstance, oooooo0, bArr, i, i2, i3, bsUTWEAMAI);
        oooooo0.makeImmutable(newInstance);
        bsUTWEAMAI.eyd3OXAZgV = newInstance;
        return OooOoo0;
    }

    public static int OooO0o(C1731Oooooo0 oooooo0, int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C0353OooO0Oo newInstance = oooooo0.newInstance();
        int OooOoo = OooOoo(newInstance, oooooo0, bArr, i2, i3, bsUTWEAMAI);
        oooooo0.makeImmutable(newInstance);
        bsUTWEAMAI.eyd3OXAZgV = newInstance;
        oooOooO.add(newInstance);
        while (OooOoo < i3) {
            int OooOo = OooOo(bArr, OooOoo, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            C0353OooO0Oo newInstance2 = oooooo0.newInstance();
            int OooOoo2 = OooOoo(newInstance2, oooooo0, bArr, OooOo, i3, bsUTWEAMAI);
            oooooo0.makeImmutable(newInstance2);
            bsUTWEAMAI.eyd3OXAZgV = newInstance2;
            oooOooO.add(newInstance2);
            OooOoo = OooOoo2;
        }
        return OooOoo;
    }

    public static int OooO0o0(C1731Oooooo0 oooooo0, int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        int i4 = (i & -8) | 4;
        int OooO0Oo = OooO0Oo(oooooo0, bArr, i2, i3, i4, bsUTWEAMAI);
        oooOooO.add(bsUTWEAMAI.eyd3OXAZgV);
        while (OooO0Oo < i3) {
            int OooOo = OooOo(bArr, OooO0Oo, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            OooO0Oo = OooO0Oo(oooooo0, bArr, OooOo, i3, i4, bsUTWEAMAI);
            oooOooO.add(bsUTWEAMAI.eyd3OXAZgV);
        }
        return OooO0Oo;
    }

    public static int OooO0oO(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1738cWbN6pumKk cwbn6pumkk = (C1738cWbN6pumKk) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            OooOo = OooOoO(bArr, OooOo, bsUTWEAMAI);
            cwbn6pumkk.addBoolean(bsUTWEAMAI.Wja3o2vx62 != 0);
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooO0oo(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1686OooOOO0 oooOOO0 = (C1686OooOOO0) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            oooOOO0.addDouble(Double.longBitsToDouble(OyIbF7L6XB(bArr, OooOo)));
            OooOo += 8;
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooOO0(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            oooo0OO.addLong(OyIbF7L6XB(bArr, OooOo));
            OooOo += 8;
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooOO0O(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1695OooOo0O oooOo0O = (C1695OooOo0O) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            oooOo0O.addFloat(Float.intBitsToFloat(cWbN6pumKk(bArr, OooOo)));
            OooOo += 4;
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooOO0o(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            OooOo = OooOo(bArr, OooOo, bsUTWEAMAI);
            oooOoO.addInt(C1681OooO0oo.Wja3o2vx62(bsUTWEAMAI.HISPj7KHQ7));
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooOOO(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            OooOo = OooOo(bArr, OooOo, bsUTWEAMAI);
            oooOoO.addInt(bsUTWEAMAI.HISPj7KHQ7);
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooOOO0(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            OooOo = OooOoO(bArr, OooOo, bsUTWEAMAI);
            oooo0OO.addLong(C1681OooO0oo.eyd3OXAZgV(bsUTWEAMAI.Wja3o2vx62));
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooOOOO(byte[] bArr, int i, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7 + OooOo;
        while (OooOo < i2) {
            OooOo = OooOoO(bArr, OooOo, bsUTWEAMAI);
            oooo0OO.addLong(bsUTWEAMAI.Wja3o2vx62);
        }
        if (OooOo == i2) {
            return OooOo;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int OooOOOo(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
        int OooOo = OooOo(bArr, i2, bsUTWEAMAI);
        oooOoO.addInt(C1681OooO0oo.Wja3o2vx62(bsUTWEAMAI.HISPj7KHQ7));
        while (OooOo < i3) {
            int OooOo2 = OooOo(bArr, OooOo, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            OooOo = OooOo(bArr, OooOo2, bsUTWEAMAI);
            oooOoO.addInt(C1681OooO0oo.Wja3o2vx62(bsUTWEAMAI.HISPj7KHQ7));
        }
        return OooOo;
    }

    public static int OooOOo(byte[] bArr, int i, C1670BsUTWEAMAI bsUTWEAMAI) {
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i2 == 0) {
            bsUTWEAMAI.eyd3OXAZgV = "";
            return OooOo;
        } else {
            bsUTWEAMAI.eyd3OXAZgV = new String(bArr, OooOo, i2, C1703OooOooo.HISPj7KHQ7);
            return OooOo + i2;
        }
    }

    public static int OooOOo0(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
        int OooOoO = OooOoO(bArr, i2, bsUTWEAMAI);
        oooo0OO.addLong(C1681OooO0oo.eyd3OXAZgV(bsUTWEAMAI.Wja3o2vx62));
        while (OooOoO < i3) {
            int OooOo = OooOo(bArr, OooOoO, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            OooOoO = OooOoO(bArr, OooOo, bsUTWEAMAI);
            oooo0OO.addLong(C1681OooO0oo.eyd3OXAZgV(bsUTWEAMAI.Wja3o2vx62));
        }
        return OooOoO;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044 A[EDGE_INSN: B:21:0x0044->B:17:0x0044 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001d  */
    public static int OooOOoo(int r4, byte[] r5, int r6, int r7, oOOO0O0O.o000oOoo.C1702OooOooO r8, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r9) {
        /*
            int r6 = OooOo(r5, r6, r9)
            int r0 = r9.HISPj7KHQ7
            if (r0 < 0) goto L_0x0045
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
            r8.add(r1)
            goto L_0x001b
        L_0x0010:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
        L_0x001a:
            int r6 = r6 + r0
        L_0x001b:
            if (r6 >= r7) goto L_0x0044
            int r0 = OooOo(r5, r6, r9)
            int r2 = r9.HISPj7KHQ7
            if (r4 == r2) goto L_0x0026
            goto L_0x0044
        L_0x0026:
            int r6 = OooOo(r5, r0, r9)
            int r0 = r9.HISPj7KHQ7
            if (r0 < 0) goto L_0x003f
            if (r0 != 0) goto L_0x0034
            r8.add(r1)
            goto L_0x001b
        L_0x0034:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
            goto L_0x001a
        L_0x003f:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        L_0x0044:
            return r6
        L_0x0045:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOoo(int, byte[], int, int, oOOO0O0O.o000oOoo.OooOooO, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }

    public static int OooOo(byte[] bArr, int i, C1670BsUTWEAMAI bsUTWEAMAI) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return OooOo0o(b2, bArr, i2, bsUTWEAMAI);
        }
        bsUTWEAMAI.HISPj7KHQ7 = b2;
        return i2;
    }

    public static int OooOo0(byte[] bArr, int i, C1670BsUTWEAMAI bsUTWEAMAI) {
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i2 == 0) {
            bsUTWEAMAI.eyd3OXAZgV = "";
            return OooOo;
        } else {
            bsUTWEAMAI.eyd3OXAZgV = C0359OooOOo0.DxDJysLV5r(bArr, OooOo, i2);
            return OooOo + i2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003c, code lost:
        r2 = r7 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0042, code lost:
        if (androidx.datastore.preferences.protobuf.C0359OooOOo0.OooO00o(r6, r7, r2) == false) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0044, code lost:
        r9.add(new java.lang.String(r6, r7, r0, oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0053, code lost:
        throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8();
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0059 A[EDGE_INSN: B:28:0x0059->B:23:0x0059 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int OooOo00(int r5, byte[] r6, int r7, int r8, oOOO0O0O.o000oOoo.C1702OooOooO r9, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r10) {
        /*
            int r7 = OooOo(r6, r7, r10)
            int r0 = r10.HISPj7KHQ7
            if (r0 < 0) goto L_0x005f
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
            r9.add(r1)
            goto L_0x0023
        L_0x0010:
            int r2 = r7 + r0
            boolean r3 = androidx.datastore.preferences.protobuf.C0359OooOOo0.OooO00o(r6, r7, r2)
            if (r3 == 0) goto L_0x005a
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
        L_0x0022:
            r7 = r2
        L_0x0023:
            if (r7 >= r8) goto L_0x0059
            int r0 = OooOo(r6, r7, r10)
            int r2 = r10.HISPj7KHQ7
            if (r5 == r2) goto L_0x002e
            goto L_0x0059
        L_0x002e:
            int r7 = OooOo(r6, r0, r10)
            int r0 = r10.HISPj7KHQ7
            if (r0 < 0) goto L_0x0054
            if (r0 != 0) goto L_0x003c
            r9.add(r1)
            goto L_0x0023
        L_0x003c:
            int r2 = r7 + r0
            boolean r3 = androidx.datastore.preferences.protobuf.C0359OooOOo0.OooO00o(r6, r7, r2)
            if (r3 == 0) goto L_0x004f
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
            goto L_0x0022
        L_0x004f:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L_0x0054:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        L_0x0059:
            return r7
        L_0x005a:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L_0x005f:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo00(int, byte[], int, int, oOOO0O0O.o000oOoo.OooOooO, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }

    public static int OooOo0O(int i, byte[] bArr, int i2, int i3, OooOOO oooOOO, C1670BsUTWEAMAI bsUTWEAMAI) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int OooOoO = OooOoO(bArr, i2, bsUTWEAMAI);
                oooOOO.OooO00o(i, Long.valueOf(bsUTWEAMAI.Wja3o2vx62));
                return OooOoO;
            } else if (i4 == 1) {
                oooOOO.OooO00o(i, Long.valueOf(OyIbF7L6XB(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int OooOo = OooOo(bArr, i2, bsUTWEAMAI);
                int i5 = bsUTWEAMAI.HISPj7KHQ7;
                if (i5 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                } else if (i5 <= bArr.length - OooOo) {
                    if (i5 == 0) {
                        oooOOO.OooO00o(i, ByteString.EMPTY);
                    } else {
                        oooOOO.OooO00o(i, ByteString.copyFrom(bArr, OooOo, i5));
                    }
                    return OooOo + i5;
                } else {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } else if (i4 == 3) {
                OooOOO SJowARcXwM = OooOOO.SJowARcXwM();
                int i6 = (i & -8) | 4;
                int i7 = bsUTWEAMAI.BsUTWEAMAI + 1;
                bsUTWEAMAI.BsUTWEAMAI = i7;
                if (i7 < recursionLimit) {
                    int i8 = 0;
                    while (true) {
                        if (i2 >= i3) {
                            break;
                        }
                        int OooOo2 = OooOo(bArr, i2, bsUTWEAMAI);
                        int i9 = bsUTWEAMAI.HISPj7KHQ7;
                        if (i9 == i6) {
                            i8 = i9;
                            i2 = OooOo2;
                            break;
                        }
                        i8 = i9;
                        i2 = OooOo0O(i9, bArr, OooOo2, i3, SJowARcXwM, bsUTWEAMAI);
                    }
                    bsUTWEAMAI.BsUTWEAMAI--;
                    if (i2 > i3 || i8 != i6) {
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    oooOOO.OooO00o(i, SJowARcXwM);
                    return i2;
                }
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            } else if (i4 == 5) {
                oooOOO.OooO00o(i, Integer.valueOf(cWbN6pumKk(bArr, i2)));
                return i2 + 4;
            } else {
                throw InvalidProtocolBufferException.invalidTag();
            }
        } else {
            throw InvalidProtocolBufferException.invalidTag();
        }
    }

    public static int OooOo0o(int i, byte[] bArr, int i2, C1670BsUTWEAMAI bsUTWEAMAI) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            bsUTWEAMAI.HISPj7KHQ7 = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            bsUTWEAMAI.HISPj7KHQ7 = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            bsUTWEAMAI.HISPj7KHQ7 = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            bsUTWEAMAI.HISPj7KHQ7 = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                bsUTWEAMAI.HISPj7KHQ7 = i11;
                return i12;
            }
        }
    }

    public static int OooOoO(byte[] bArr, int i, C1670BsUTWEAMAI bsUTWEAMAI) {
        int i2 = i + 1;
        long j = (long) bArr[i];
        if (j >= 0) {
            bsUTWEAMAI.Wja3o2vx62 = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & Byte.MAX_VALUE)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & Byte.MAX_VALUE)) << i4;
            int i6 = i5;
            b2 = b3;
            i3 = i6;
        }
        bsUTWEAMAI.Wja3o2vx62 = j2;
        return i3;
    }

    public static int OooOoO0(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
        int OooOo = OooOo(bArr, i2, bsUTWEAMAI);
        oooOoO.addInt(bsUTWEAMAI.HISPj7KHQ7);
        while (OooOo < i3) {
            int OooOo2 = OooOo(bArr, OooOo, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            OooOo = OooOo(bArr, OooOo2, bsUTWEAMAI);
            oooOoO.addInt(bsUTWEAMAI.HISPj7KHQ7);
        }
        return OooOo;
    }

    public static int OooOoOO(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) oooOooO;
        int OooOoO = OooOoO(bArr, i2, bsUTWEAMAI);
        oooo0OO.addLong(bsUTWEAMAI.Wja3o2vx62);
        while (OooOoO < i3) {
            int OooOo = OooOo(bArr, OooOoO, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            OooOoO = OooOoO(bArr, OooOo, bsUTWEAMAI);
            oooo0OO.addLong(bsUTWEAMAI.Wja3o2vx62);
        }
        return OooOoO;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int OooOoo(java.lang.Object r6, oOOO0O0O.o000oOoo.C1731Oooooo0 r7, byte[] r8, int r9, int r10, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r11) {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = OooOo0o(r9, r8, r0, r11)
            int r9 = r11.HISPj7KHQ7
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x0033
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x0033
            int r10 = r11.BsUTWEAMAI
            int r10 = r10 + 1
            r11.BsUTWEAMAI = r10
            int r0 = recursionLimit
            if (r10 >= r0) goto L_0x002e
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.eyd3OXAZgV(r1, r2, r3, r4, r5)
            int r7 = r11.BsUTWEAMAI
            int r7 = r7 + -1
            r11.BsUTWEAMAI = r7
            r11.eyd3OXAZgV = r6
            return r9
        L_0x002e:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r6 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.recursionLimitExceeded()
            throw r6
        L_0x0033:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r6 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoo(java.lang.Object, oOOO0O0O.o000oOoo.Oooooo0, byte[], int, int, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }

    public static int OooOoo0(Object obj, C1731Oooooo0 oooooo0, byte[] bArr, int i, int i2, int i3, C1670BsUTWEAMAI bsUTWEAMAI) {
        OooO0o oooO0o = (OooO0o) oooooo0;
        int i4 = bsUTWEAMAI.BsUTWEAMAI + 1;
        bsUTWEAMAI.BsUTWEAMAI = i4;
        if (i4 < recursionLimit) {
            int OooOOo = oooO0o.OooOOo(obj, bArr, i, i2, i3, bsUTWEAMAI);
            bsUTWEAMAI.BsUTWEAMAI--;
            bsUTWEAMAI.eyd3OXAZgV = obj;
            return OooOOo;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    public static int OooOooO(int i, byte[] bArr, int i2, int i3, C1670BsUTWEAMAI bsUTWEAMAI) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                return OooOoO(bArr, i2, bsUTWEAMAI);
            }
            if (i4 == 1) {
                return i2 + 8;
            }
            if (i4 == 2) {
                return OooOo(bArr, i2, bsUTWEAMAI) + bsUTWEAMAI.HISPj7KHQ7;
            }
            if (i4 == 3) {
                int i5 = (i & -8) | 4;
                int i6 = 0;
                while (i2 < i3) {
                    i2 = OooOo(bArr, i2, bsUTWEAMAI);
                    i6 = bsUTWEAMAI.HISPj7KHQ7;
                    if (i6 == i5) {
                        break;
                    }
                    i2 = OooOooO(i6, bArr, i2, i3, bsUTWEAMAI);
                }
                if (i2 <= i3 && i6 == i5) {
                    return i2;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } else if (i4 == 5) {
                return i2 + 4;
            } else {
                throw InvalidProtocolBufferException.invalidTag();
            }
        } else {
            throw InvalidProtocolBufferException.invalidTag();
        }
    }

    public static long OyIbF7L6XB(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int R7N8DF4OVS(int i, byte[] bArr, int i2, int i3, Object obj, C1740o000oOoO o000oooo, C1670BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.DxDJysLV5r.HISPj7KHQ7(o000oooo, i >>> 3);
        return OooOo0O(i, bArr, i2, i3, OooO0o.OooO0O0(obj), bsUTWEAMAI);
    }

    public static int SJowARcXwM(int i, byte[] bArr, int i2, int i3, C1702OooOooO oooOooO, C1670BsUTWEAMAI bsUTWEAMAI) {
        C1697OooOoO oooOoO = (C1697OooOoO) oooOooO;
        oooOoO.addInt(cWbN6pumKk(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int OooOo = OooOo(bArr, i4, bsUTWEAMAI);
            if (i != bsUTWEAMAI.HISPj7KHQ7) {
                break;
            }
            oooOoO.addInt(cWbN6pumKk(bArr, OooOo));
            i4 = OooOo + 4;
        }
        return i4;
    }

    public static int Wja3o2vx62(byte[] bArr, int i, C1670BsUTWEAMAI bsUTWEAMAI) {
        int OooOo = OooOo(bArr, i, bsUTWEAMAI);
        int i2 = bsUTWEAMAI.HISPj7KHQ7;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i2 > bArr.length - OooOo) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (i2 == 0) {
            bsUTWEAMAI.eyd3OXAZgV = ByteString.EMPTY;
            return OooOo;
        } else {
            bsUTWEAMAI.eyd3OXAZgV = ByteString.copyFrom(bArr, OooOo, i2);
            return OooOo + i2;
        }
    }

    public static int cWbN6pumKk(byte[] bArr, int i) {
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x004d A[EDGE_INSN: B:30:0x004d->B:22:0x004d ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int eyd3OXAZgV(int r2, byte[] r3, int r4, int r5, oOOO0O0O.o000oOoo.C1702OooOooO r6, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r7) {
        /*
            int r4 = OooOo(r3, r4, r7)
            int r0 = r7.HISPj7KHQ7
            if (r0 < 0) goto L_0x0053
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x004e
            if (r0 != 0) goto L_0x0014
            androidx.datastore.preferences.protobuf.ByteString r0 = androidx.datastore.preferences.protobuf.ByteString.EMPTY
            r6.add(r0)
            goto L_0x001c
        L_0x0014:
            androidx.datastore.preferences.protobuf.ByteString r1 = androidx.datastore.preferences.protobuf.ByteString.copyFrom(r3, r4, r0)
            r6.add(r1)
        L_0x001b:
            int r4 = r4 + r0
        L_0x001c:
            if (r4 >= r5) goto L_0x004d
            int r0 = OooOo(r3, r4, r7)
            int r1 = r7.HISPj7KHQ7
            if (r2 == r1) goto L_0x0027
            goto L_0x004d
        L_0x0027:
            int r4 = OooOo(r3, r0, r7)
            int r0 = r7.HISPj7KHQ7
            if (r0 < 0) goto L_0x0048
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x0043
            if (r0 != 0) goto L_0x003b
            androidx.datastore.preferences.protobuf.ByteString r0 = androidx.datastore.preferences.protobuf.ByteString.EMPTY
            r6.add(r0)
            goto L_0x001c
        L_0x003b:
            androidx.datastore.preferences.protobuf.ByteString r1 = androidx.datastore.preferences.protobuf.ByteString.copyFrom(r3, r4, r0)
            r6.add(r1)
            goto L_0x001b
        L_0x0043:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L_0x0048:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        L_0x004d:
            return r4
        L_0x004e:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L_0x0053:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.eyd3OXAZgV(int, byte[], int, int, oOOO0O0O.o000oOoo.OooOooO, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }
}
