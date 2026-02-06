package oOOO0O0O.oO0oooOo;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.OooO  reason: case insensitive filesystem */
public final class C8812OooO extends C8825OooOOO0 {
    private static final long LONG_LIMIT = 72057594037927808L;
    public static final C8876Wja3o2vx62 o0000OO0 = new C8876Wja3o2vx62(C8812OooO.class, 13);
    private static final ConcurrentMap<C8820OooO0oo, C8812OooO> pool = new ConcurrentHashMap();
    private byte[] contents;
    private final String identifier;

    public C8812OooO(String str) {
        char charAt;
        if (str != null) {
            boolean z = false;
            if (str.length() >= 3 && str.charAt(1) == '.' && (charAt = str.charAt(0)) >= '0' && charAt <= '2') {
                z = C8824OooOOO.OooOOO0(2, str);
            }
            if (z) {
                this.identifier = str;
                return;
            }
            throw new IllegalArgumentException(OooOOO0.OooO00o("string ", str, " not an OID"));
        }
        throw new NullPointerException("'identifier' cannot be null");
    }

    public static C8812OooO OooOO0O(boolean z, byte[] bArr) {
        C8812OooO oooO = pool.get(new C8820OooO0oo(bArr));
        return oooO == null ? new C8812OooO(z, bArr) : oooO;
    }

    public static C8812OooO OooOOOO(Object obj) {
        if (obj == null || (obj instanceof C8812OooO)) {
            return (C8812OooO) obj;
        }
        if (obj instanceof C8877cWbN6pumKk) {
            C8825OooOOO0 BsUTWEAMAI = ((C8877cWbN6pumKk) obj).BsUTWEAMAI();
            if (BsUTWEAMAI instanceof C8812OooO) {
                return (C8812OooO) BsUTWEAMAI;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (C8812OooO) o0000OO0.OooO0Oo((byte[]) obj);
            } catch (IOException e) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("failed to construct object identifier from byte[]: ")));
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == this) {
            return true;
        }
        if (!(oooOOO0 instanceof C8812OooO)) {
            return false;
        }
        return this.identifier.equals(((C8812OooO) oooOOO0).identifier);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(OooOOO0(), 6, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(OooOOO0().length, z);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0056 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x003e  */
    public final void OooOO0o(java.io.ByteArrayOutputStream r8) {
        /*
            r7 = this;
            oOOO0O0O.oO0oooOo.o0OO00O r0 = new oOOO0O0O.oO0oooOo.o0OO00O
            java.lang.String r1 = r7.identifier
            r0.<init>(r1)
            java.lang.String r1 = r0.Wja3o2vx62()
            int r1 = java.lang.Integer.parseInt(r1)
            int r1 = r1 * 40
            java.lang.String r2 = r0.Wja3o2vx62()
            int r3 = r2.length()
            r4 = 18
            if (r3 > r4) goto L_0x0027
            long r5 = (long) r1
            long r1 = java.lang.Long.parseLong(r2)
            long r1 = r1 + r5
        L_0x0023:
            oOOO0O0O.oO0oooOo.C8824OooOOO.OooOOO(r8, r1)
            goto L_0x0038
        L_0x0027:
            java.math.BigInteger r3 = new java.math.BigInteger
            r3.<init>(r2)
            long r1 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            java.math.BigInteger r1 = r3.add(r1)
            oOOO0O0O.oO0oooOo.C8824OooOOO.OooOOOO(r8, r1)
        L_0x0038:
            boolean r1 = r0.HISPj7KHQ7()
            if (r1 == 0) goto L_0x0056
            java.lang.String r1 = r0.Wja3o2vx62()
            int r2 = r1.length()
            if (r2 > r4) goto L_0x004d
            long r1 = java.lang.Long.parseLong(r1)
            goto L_0x0023
        L_0x004d:
            java.math.BigInteger r2 = new java.math.BigInteger
            r2.<init>(r1)
            oOOO0O0O.oO0oooOo.C8824OooOOO.OooOOOO(r8, r2)
            goto L_0x0038
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOo.C8812OooO.OooOO0o(java.io.ByteArrayOutputStream):void");
    }

    public final String OooOOO() {
        return this.identifier;
    }

    public final synchronized byte[] OooOOO0() {
        try {
            if (this.contents == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                OooOO0o(byteArrayOutputStream);
                this.contents = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.contents;
    }

    public final C8812OooO OooOOOo() {
        C8820OooO0oo oooO0oo = new C8820OooO0oo(OooOOO0());
        ConcurrentMap<C8820OooO0oo, C8812OooO> concurrentMap = pool;
        C8812OooO oooO = concurrentMap.get(oooO0oo);
        if (oooO != null) {
            return oooO;
        }
        C8812OooO putIfAbsent = concurrentMap.putIfAbsent(oooO0oo, this);
        return putIfAbsent == null ? this : putIfAbsent;
    }

    public final boolean OooOOo0(C8812OooO oooO) {
        String str = this.identifier;
        String str2 = oooO.identifier;
        return str.length() > str2.length() && str.charAt(str2.length()) == '.' && str.startsWith(str2);
    }

    public final int hashCode() {
        return this.identifier.hashCode();
    }

    public final String toString() {
        return this.identifier;
    }

    public C8812OooO(String str, C8812OooO oooO) {
        if (C8824OooOOO.OooOOO0(0, str)) {
            this.identifier = C0810OooO0o.OooOO0O(new StringBuilder(), oooO.identifier, ".", str);
            return;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("string ", str, " not a valid OID branch"));
    }

    public C8812OooO(boolean z, byte[] bArr) {
        byte[] bArr2 = bArr;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z2 = true;
        long j = 0;
        BigInteger bigInteger = null;
        for (int i = 0; i != bArr2.length; i++) {
            byte b2 = bArr2[i];
            if (j <= LONG_LIMIT) {
                long j2 = j + ((long) (b2 & Byte.MAX_VALUE));
                if ((b2 & 128) == 0) {
                    if (z2) {
                        if (j2 < 40) {
                            stringBuffer.append('0');
                        } else if (j2 < 80) {
                            stringBuffer.append('1');
                            j2 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j2 -= 80;
                        }
                        z2 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j) : bigInteger).or(BigInteger.valueOf((long) (b2 & Byte.MAX_VALUE)));
                if ((b2 & 128) == 0) {
                    if (z2) {
                        stringBuffer.append('2');
                        or = or.subtract(BigInteger.valueOf(80));
                        z2 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(or);
                    j = 0;
                    bigInteger = null;
                } else {
                    bigInteger = or.shiftLeft(7);
                }
            }
        }
        this.identifier = stringBuffer.toString();
        this.contents = z ? C3607eyd3OXAZgV.OooO0o(bArr) : bArr2;
    }
}
