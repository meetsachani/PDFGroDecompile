package oOOO0O0O.oO0OoOo0;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo000.OooO0O0;

/* renamed from: oOOO0O0O.oO0OoOo0.OooO0Oo  reason: case insensitive filesystem */
public final class C7972OooO0Oo extends C7973OyIbF7L6XB {
    private static final byte[] ENCRYPT_PADDING = {40, -65, 78, 94, 78, 117, -118, 65, 100, 0, 78, 86, -1, -6, 1, 8, 46, 46, 0, -74, -48, 104, 62, Byte.MIN_VALUE, 47, 12, -87, -2, 100, 83, 105, 122};
    private static final String[] HASHES_2B = {"SHA-256", "SHA-384", "SHA-512"};

    public C7972OooO0Oo() {
    }

    public static byte[] OooO(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            instance.update(bArr);
            instance.update(bArr2);
            return bArr3 == null ? instance.digest() : instance.digest(bArr3);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static byte[] OooO0oO(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i, byte[] bArr6, int i2, int i3, boolean z, boolean z2) {
        byte[] bArr7;
        byte[] bArr8;
        byte[] bArr9 = bArr;
        byte[] bArr10 = bArr2;
        byte[] bArr11 = bArr3;
        int i4 = i;
        int i5 = i2;
        int i6 = i3;
        if (i5 == 6 || i5 == 5) {
            if (z2) {
                if (bArr4 != null) {
                    byte[] bArr12 = new byte[8];
                    System.arraycopy(bArr2, 40, bArr12, 0, 8);
                    bArr7 = i5 == 5 ? OooO(bArr, bArr12, bArr3) : OooO0oo(bArr, bArr12, bArr3);
                    bArr8 = bArr4;
                } else {
                    throw new IOException("/Encrypt/OE entry is missing");
                }
            } else if (bArr5 != null) {
                byte[] bArr13 = new byte[8];
                System.arraycopy(bArr3, 40, bArr13, 0, 8);
                bArr7 = i5 == 5 ? OooO(bArr, bArr13, (byte[]) null) : OooO0oo(bArr, bArr13, (byte[]) null);
                bArr8 = bArr5;
            } else {
                throw new IOException("/Encrypt/UE entry is missing");
            }
            try {
                Cipher instance = Cipher.getInstance("AES/CBC/NoPadding");
                instance.init(2, new SecretKeySpec(bArr7, "AES"), new IvParameterSpec(new byte[16]));
                return instance.doFinal(bArr8);
            } catch (GeneralSecurityException e) {
                OooOOO0();
                throw new IOException(e);
            }
        } else {
            byte[] OooOOOO = OooOOOO(bArr);
            MessageDigest OooOOO = OooO0O0.OooOOO();
            OooOOO.update(OooOOOO);
            OooOOO.update(bArr2);
            OooOOO.update((byte) i4);
            OooOOO.update((byte) (i4 >>> 8));
            OooOOO.update((byte) (i4 >>> 16));
            OooOOO.update((byte) (i4 >>> 24));
            OooOOO.update(bArr6);
            if (i5 == 4 && !z) {
                OooOOO.update(new byte[]{-1, -1, -1, -1});
            }
            byte[] digest = OooOOO.digest();
            if (i5 == 3 || i5 == 4) {
                for (int i7 = 0; i7 < 50; i7++) {
                    OooOOO.update(digest, 0, i6);
                    digest = OooOOO.digest();
                }
            }
            byte[] bArr14 = new byte[i6];
            System.arraycopy(digest, 0, bArr14, 0, i6);
            return bArr14;
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] OooO0oo(byte[] r10, byte[] r11, byte[] r12) {
        /*
            r0 = 0
            if (r12 != 0) goto L_0x0006
            byte[] r12 = new byte[r0]
            goto L_0x0014
        L_0x0006:
            int r1 = r12.length
            r2 = 48
            if (r1 < r2) goto L_0x00f0
            int r1 = r12.length
            if (r1 <= r2) goto L_0x0014
            byte[] r1 = new byte[r2]
            java.lang.System.arraycopy(r12, r0, r1, r0, r2)
            r12 = r1
        L_0x0014:
            byte[] r10 = OooOOO(r10)
            int r0 = r10.length
            int r1 = r11.length
            int r0 = r0 + r1
            int r1 = r12.length
            int r0 = r0 + r1
            byte[] r0 = new byte[r0]
            int r1 = r10.length
            r2 = 0
            java.lang.System.arraycopy(r10, r2, r0, r2, r1)
            int r1 = r10.length
            int r3 = r11.length
            java.lang.System.arraycopy(r11, r2, r0, r1, r3)
            int r1 = r10.length
            int r11 = r11.length
            int r1 = r1 + r11
            int r11 = r12.length
            java.lang.System.arraycopy(r12, r2, r0, r1, r11)
            java.lang.String r11 = "SHA-256"
            java.security.MessageDigest r11 = java.security.MessageDigest.getInstance(r11)     // Catch:{ NoSuchAlgorithmException -> 0x00e0 }
            byte[] r11 = r11.digest(r0)     // Catch:{ GeneralSecurityException -> 0x0059 }
            r0 = 0
            r1 = 0
            r2 = r0
        L_0x003d:
            r3 = 1
            r4 = 64
            if (r2 < r4) goto L_0x005d
            int r5 = r1.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r5 = r5 - r3
            byte r1 = r1[r5]     // Catch:{ GeneralSecurityException -> 0x0059 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r5 = r2 + -32
            if (r1 <= r5) goto L_0x004d
            goto L_0x005d
        L_0x004d:
            int r10 = r11.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            r12 = 32
            if (r10 <= r12) goto L_0x005c
            byte[] r10 = new byte[r12]     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.System.arraycopy(r11, r0, r10, r0, r12)     // Catch:{ GeneralSecurityException -> 0x0059 }
            r11 = r10
            goto L_0x005c
        L_0x0059:
            r10 = move-exception
            goto L_0x00e7
        L_0x005c:
            return r11
        L_0x005d:
            r1 = 48
            if (r12 == 0) goto L_0x006c
            int r5 = r12.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            if (r5 < r1) goto L_0x006c
            int r5 = r10.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r6 = r11.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r5 = r5 + r6
            int r5 = r5 + r1
            int r5 = r5 * r4
            byte[] r5 = new byte[r5]     // Catch:{ GeneralSecurityException -> 0x0059 }
            goto L_0x0072
        L_0x006c:
            int r5 = r10.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r6 = r11.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r5 = r5 + r6
            int r5 = r5 * r4
            byte[] r5 = new byte[r5]     // Catch:{ GeneralSecurityException -> 0x0059 }
        L_0x0072:
            r6 = r0
            r7 = r6
        L_0x0074:
            if (r6 >= r4) goto L_0x008f
            int r8 = r10.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.System.arraycopy(r10, r0, r5, r7, r8)     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r8 = r10.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r7 = r7 + r8
            int r8 = r11.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.System.arraycopy(r11, r0, r5, r7, r8)     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r8 = r11.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r7 = r7 + r8
            if (r12 == 0) goto L_0x008c
            int r8 = r12.length     // Catch:{ GeneralSecurityException -> 0x0059 }
            if (r8 < r1) goto L_0x008c
            java.lang.System.arraycopy(r12, r0, r5, r7, r1)     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r7 = r7 + 48
        L_0x008c:
            int r6 = r6 + 1
            goto L_0x0074
        L_0x008f:
            r1 = 16
            byte[] r4 = new byte[r1]     // Catch:{ GeneralSecurityException -> 0x0059 }
            byte[] r6 = new byte[r1]     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.System.arraycopy(r11, r0, r4, r0, r1)     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.System.arraycopy(r11, r1, r6, r0, r1)     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.String r11 = "AES/CBC/NoPadding"
            javax.crypto.Cipher r11 = javax.crypto.Cipher.getInstance(r11)     // Catch:{ GeneralSecurityException -> 0x0059 }
            javax.crypto.spec.SecretKeySpec r7 = new javax.crypto.spec.SecretKeySpec     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.String r8 = "AES"
            r7.<init>(r4, r8)     // Catch:{ GeneralSecurityException -> 0x0059 }
            javax.crypto.spec.IvParameterSpec r4 = new javax.crypto.spec.IvParameterSpec     // Catch:{ GeneralSecurityException -> 0x0059 }
            r4.<init>(r6)     // Catch:{ GeneralSecurityException -> 0x0059 }
            r11.init(r3, r7, r4)     // Catch:{ GeneralSecurityException -> 0x0059 }
            byte[] r11 = r11.doFinal(r5)     // Catch:{ GeneralSecurityException -> 0x0059 }
            byte[] r4 = new byte[r1]     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.System.arraycopy(r11, r0, r4, r0, r1)     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.math.BigInteger r1 = new java.math.BigInteger     // Catch:{ GeneralSecurityException -> 0x0059 }
            r1.<init>(r3, r4)     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.math.BigInteger r3 = new java.math.BigInteger     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.String r4 = "3"
            r3.<init>(r4)     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.math.BigInteger r1 = r1.mod(r3)     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.lang.String[] r3 = HASHES_2B     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r1 = r1.intValue()     // Catch:{ GeneralSecurityException -> 0x0059 }
            r1 = r3[r1]     // Catch:{ GeneralSecurityException -> 0x0059 }
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch:{ GeneralSecurityException -> 0x0059 }
            byte[] r1 = r1.digest(r11)     // Catch:{ GeneralSecurityException -> 0x0059 }
            int r2 = r2 + 1
            r9 = r1
            r1 = r11
            r11 = r9
            goto L_0x003d
        L_0x00e0:
            r10 = move-exception
            java.lang.RuntimeException r11 = new java.lang.RuntimeException     // Catch:{ GeneralSecurityException -> 0x0059 }
            r11.<init>(r10)     // Catch:{ GeneralSecurityException -> 0x0059 }
            throw r11     // Catch:{ GeneralSecurityException -> 0x0059 }
        L_0x00e7:
            OooOOO0()
            java.io.IOException r11 = new java.io.IOException
            r11.<init>(r10)
            throw r11
        L_0x00f0:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r11 = "Bad U length"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OoOo0.C7972OooO0Oo.OooO0oo(byte[], byte[], byte[]):byte[]");
    }

    public static byte[] OooOOO(byte[] bArr) {
        if (bArr.length <= 127) {
            return bArr;
        }
        byte[] bArr2 = new byte[127];
        System.arraycopy(bArr, 0, bArr2, 0, 127);
        return bArr2;
    }

    public static void OooOOO0() {
        try {
            if (Cipher.getMaxAllowedKeyLength("AES") != Integer.MAX_VALUE) {
                Log.w("PdfBox-Android", "JCE unlimited strength jurisdiction policy files are not installed");
            }
        } catch (NoSuchAlgorithmException unused) {
        }
    }

    public static byte[] OooOOOO(byte[] bArr) {
        byte[] bArr2 = ENCRYPT_PADDING;
        int length = bArr2.length;
        byte[] bArr3 = new byte[length];
        int min = Math.min(bArr.length, length);
        System.arraycopy(bArr, 0, bArr3, 0, min);
        System.arraycopy(bArr2, 0, bArr3, min, bArr2.length - min);
        return bArr3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:304:0x03af  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x03bc  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x03ca  */
    /* JADX WARNING: Removed duplicated region for block: B:319:0x041f  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x0465  */
    /* JADX WARNING: Removed duplicated region for block: B:333:0x04b8  */
    /* JADX WARNING: Removed duplicated region for block: B:348:0x0518 A[Catch:{ GeneralSecurityException -> 0x04f3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:451:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0128  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(oOOO0O0O.oO0OoOo0.C7978eyd3OXAZgV r33, oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7 r34, oOOO0O0O.o00O0O.SJowARcXwM r35) {
        /*
            r32 = this;
            r10 = r32
            r0 = r34
            r1 = r35
            boolean r2 = r1 instanceof oOOO0O0O.oO0OoOo0.C7970OooO0O0
            if (r2 == 0) goto L_0x057b
            int r2 = r33.OooO0o()
            r3 = 4
            if (r2 < r3) goto L_0x001f
            oOOO0O0O.oOOoOOO0.OooO00o r2 = r33.OooO0O0()
            r10.OooO0o0(r2)
            oOOO0O0O.oOOoOOO0.OooO00o r2 = r33.OooO0OO()
            r10.OooO0o(r2)
        L_0x001f:
            boolean r2 = r33.OooO0oO()
            r10.OooO0Oo(r2)
            oOOO0O0O.oO0OoOo0.OooO0O0 r1 = (oOOO0O0O.oO0OoOo0.C7970OooO0O0) r1
            java.lang.String r1 = r1.Oooo0oo()
            if (r1 != 0) goto L_0x0030
            java.lang.String r1 = ""
        L_0x0030:
            int r15 = r33.cWbN6pumKk()
            int r14 = r33.OyIbF7L6XB()
            int r2 = r33.OooO0o()
            r13 = 8
            r12 = 5
            r11 = 1
            if (r2 != r11) goto L_0x0044
            r2 = r12
            goto L_0x0049
        L_0x0044:
            int r2 = r33.eyd3OXAZgV()
            int r2 = r2 / r13
        L_0x0049:
            int r4 = r33.OooO0o()
            r5 = 32
            r9 = 16
            java.lang.String r8 = "PdfBox-Android"
            if (r4 == r3) goto L_0x0060
            int r3 = r33.OooO0o()
            if (r3 != r12) goto L_0x005c
            goto L_0x0060
        L_0x005c:
            r7 = r33
            goto L_0x00e1
        L_0x0060:
            oOOO0O0O.oOOoOOO0.OooO00o r3 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O0oOo
            r7 = r33
            oOOO0O0O.oO0OoOo0.Wja3o2vx62 r3 = r7.Wja3o2vx62(r3)
            if (r3 == 0) goto L_0x00e1
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r3 = r3.o0000OO0
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000Oo0
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r3 = r3.o000oOoO(r4)
            oOOO0O0O.oOOoOOO0.OooO00o r3 = (oOOO0O0O.oOOoOOO0.C9559OooO00o) r3
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o0000OOO
            boolean r4 = r4.equals(r3)
            java.lang.String r6 = "Using "
            if (r4 == 0) goto L_0x00ad
            r10.OooO0O0(r11)
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r2 = r33.HISPj7KHQ7()
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            java.util.Map r2 = r2.o0000OO0
            boolean r2 = r2.containsKey(r4)
            if (r2 == 0) goto L_0x00ab
            int r2 = r33.eyd3OXAZgV()
            int r2 = r2 / r13
            if (r2 >= r9) goto L_0x00ab
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r9 = " bytes key length instead of 16 in AESV2 encryption?!"
            r4.append(r9)
            java.lang.String r4 = r4.toString()
            android.util.Log.w(r8, r4)
            goto L_0x00ad
        L_0x00ab:
            r2 = 16
        L_0x00ad:
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o0000OOo
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x00e1
            r10.OooO0O0(r11)
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r2 = r33.HISPj7KHQ7()
            oOOO0O0O.oOOoOOO0.OooO00o r3 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            java.util.Map r2 = r2.o0000OO0
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L_0x00e3
            int r2 = r33.eyd3OXAZgV()
            int r2 = r2 / r13
            if (r2 >= r5) goto L_0x00e3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r2)
            java.lang.String r4 = " bytes key length instead of 32 in AESV3 encryption?!"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.w(r8, r3)
        L_0x00e1:
            r9 = r2
            goto L_0x00e4
        L_0x00e3:
            r9 = r5
        L_0x00e4:
            r6 = 0
            if (r0 == 0) goto L_0x00fa
            int r2 = r34.size()
            if (r2 < r11) goto L_0x00fa
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r0 = r0.OoooOoO(r6)
            oOOO0O0O.oOOoOOO0.OooO r0 = (oOOO0O0O.oOOoOOO0.C9558OooO) r0
            byte[] r0 = r0.OooOOOo()
        L_0x00f7:
            r17 = r0
            goto L_0x00fd
        L_0x00fa:
            byte[] r0 = new byte[r6]
            goto L_0x00f7
        L_0x00fd:
            boolean r0 = r33.OooO0oO()
            byte[] r4 = r33.OooO0o0()
            byte[] r3 = r33.R7N8DF4OVS()
            java.nio.charset.Charset r2 = oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7.DxDJysLV5r
            r13 = 6
            if (r14 == r13) goto L_0x0116
            if (r14 != r12) goto L_0x0111
            goto L_0x0116
        L_0x0111:
            r18 = 0
            r19 = r18
            goto L_0x0126
        L_0x0116:
            java.nio.charset.Charset r2 = oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7.R7N8DF4OVS
            byte[] r18 = r33.OooO0Oo()
            byte[] r19 = r33.BsUTWEAMAI()
            r31 = r19
            r19 = r18
            r18 = r31
        L_0x0126:
            if (r14 != r13) goto L_0x03af
            char[] r6 = r1.toCharArray()
            r5 = 0
        L_0x012d:
            int r12 = r1.length()
            if (r5 >= r12) goto L_0x0144
            char r12 = r1.charAt(r5)
            boolean r12 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0(r12)
            if (r12 == 0) goto L_0x0141
            r12 = 32
            r6[r5] = r12
        L_0x0141:
            int r5 = r5 + 1
            goto L_0x012d
        L_0x0144:
            r5 = 0
            r12 = 0
        L_0x0146:
            int r13 = r1.length()
            if (r5 >= r13) goto L_0x018e
            char r13 = r6[r5]
            r11 = 173(0xad, float:2.42E-43)
            if (r13 == r11) goto L_0x018b
            r11 = 847(0x34f, float:1.187E-42)
            if (r13 == r11) goto L_0x018b
            r11 = 6150(0x1806, float:8.618E-42)
            if (r13 == r11) goto L_0x018b
            r11 = 6155(0x180b, float:8.625E-42)
            if (r13 == r11) goto L_0x018b
            r11 = 6156(0x180c, float:8.626E-42)
            if (r13 == r11) goto L_0x018b
            r11 = 6157(0x180d, float:8.628E-42)
            if (r13 == r11) goto L_0x018b
            r11 = 8203(0x200b, float:1.1495E-41)
            if (r13 == r11) goto L_0x018b
            r11 = 8204(0x200c, float:1.1496E-41)
            if (r13 == r11) goto L_0x018b
            r11 = 8205(0x200d, float:1.1498E-41)
            if (r13 == r11) goto L_0x018b
            r11 = 8288(0x2060, float:1.1614E-41)
            if (r13 == r11) goto L_0x018b
            r11 = 65024(0xfe00, float:9.1118E-41)
            if (r11 > r13) goto L_0x0180
            r11 = 65039(0xfe0f, float:9.1139E-41)
            if (r13 <= r11) goto L_0x018b
        L_0x0180:
            r11 = 65279(0xfeff, float:9.1475E-41)
            if (r13 != r11) goto L_0x0186
            goto L_0x018b
        L_0x0186:
            int r11 = r12 + 1
            r6[r12] = r13
            r12 = r11
        L_0x018b:
            int r5 = r5 + 1
            goto L_0x0146
        L_0x018e:
            r5 = 0
            java.nio.CharBuffer r1 = java.nio.CharBuffer.wrap(r6, r5, r12)
            java.text.Normalizer$Form r6 = java.text.Normalizer.Form.NFKC
            java.lang.String r1 = java.text.Normalizer.normalize(r1, r6)
            r6 = r5
            r11 = r6
            r12 = r11
            r13 = r12
        L_0x019d:
            int r5 = r1.length()
            if (r6 >= r5) goto L_0x039e
            int r5 = r1.codePointAt(r6)
            char r7 = (char) r5
            boolean r26 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0(r7)
            if (r26 != 0) goto L_0x0390
            r26 = r8
            if (r7 < 0) goto L_0x01b6
            r8 = 31
            if (r7 <= r8) goto L_0x0390
        L_0x01b6:
            r8 = 127(0x7f, float:1.78E-43)
            if (r7 == r8) goto L_0x0390
            r7 = 128(0x80, float:1.794E-43)
            if (r7 > r5) goto L_0x01c2
            r7 = 159(0x9f, float:2.23E-43)
            if (r5 <= r7) goto L_0x0390
        L_0x01c2:
            r7 = 1757(0x6dd, float:2.462E-42)
            if (r5 == r7) goto L_0x0390
            r7 = 1807(0x70f, float:2.532E-42)
            if (r5 == r7) goto L_0x0390
            r7 = 6158(0x180e, float:8.629E-42)
            if (r5 == r7) goto L_0x0390
            r7 = 8204(0x200c, float:1.1496E-41)
            if (r5 == r7) goto L_0x0390
            r8 = 8205(0x200d, float:1.1498E-41)
            if (r5 == r8) goto L_0x0390
            r7 = 8232(0x2028, float:1.1535E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8233(0x2029, float:1.1537E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8288(0x2060, float:1.1614E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8289(0x2061, float:1.1615E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8290(0x2062, float:1.1617E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8291(0x2063, float:1.1618E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8303(0x206f, float:1.1635E-41)
            r8 = 8298(0x206a, float:1.1628E-41)
            if (r8 > r5) goto L_0x01f6
            if (r5 <= r7) goto L_0x0390
        L_0x01f6:
            r7 = 65279(0xfeff, float:9.1475E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 65532(0xfffc, float:9.183E-41)
            r8 = 65529(0xfff9, float:9.1826E-41)
            if (r8 > r5) goto L_0x0205
            if (r5 <= r7) goto L_0x0390
        L_0x0205:
            r7 = 119155(0x1d173, float:1.66972E-40)
            if (r7 > r5) goto L_0x020f
            r7 = 119162(0x1d17a, float:1.66982E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x020f:
            r7 = 57344(0xe000, float:8.0356E-41)
            if (r7 > r5) goto L_0x0219
            r7 = 63743(0xf8ff, float:8.9323E-41)
            if (r5 <= r7) goto L_0x0390
        L_0x0219:
            r7 = 983040(0xf0000, float:1.377532E-39)
            if (r7 > r5) goto L_0x0222
            r7 = 1048573(0xffffd, float:1.469364E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x0222:
            r7 = 1048576(0x100000, float:1.469368E-39)
            if (r7 > r5) goto L_0x022b
            r7 = 1114109(0x10fffd, float:1.561199E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x022b:
            r7 = 64976(0xfdd0, float:9.1051E-41)
            if (r7 > r5) goto L_0x0235
            r7 = 65007(0xfdef, float:9.1094E-41)
            if (r5 <= r7) goto L_0x0390
        L_0x0235:
            r7 = 65534(0xfffe, float:9.1833E-41)
            if (r7 > r5) goto L_0x023f
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r5 <= r7) goto L_0x0390
        L_0x023f:
            r7 = 131070(0x1fffe, float:1.83668E-40)
            if (r7 > r5) goto L_0x0249
            r7 = 131071(0x1ffff, float:1.8367E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x0249:
            r7 = 196606(0x2fffe, float:2.75504E-40)
            if (r7 > r5) goto L_0x0253
            r7 = 196607(0x2ffff, float:2.75505E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x0253:
            r7 = 262142(0x3fffe, float:3.67339E-40)
            if (r7 > r5) goto L_0x025d
            r7 = 262143(0x3ffff, float:3.6734E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x025d:
            r7 = 327678(0x4fffe, float:4.59175E-40)
            if (r7 > r5) goto L_0x0267
            r7 = 327679(0x4ffff, float:4.59176E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x0267:
            r7 = 393214(0x5fffe, float:5.5101E-40)
            if (r7 > r5) goto L_0x0271
            r7 = 393215(0x5ffff, float:5.51012E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x0271:
            r7 = 458750(0x6fffe, float:6.42846E-40)
            if (r7 > r5) goto L_0x027b
            r7 = 458751(0x6ffff, float:6.42847E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x027b:
            r7 = 524286(0x7fffe, float:7.34681E-40)
            if (r7 > r5) goto L_0x0285
            r7 = 524287(0x7ffff, float:7.34683E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x0285:
            r7 = 589822(0x8fffe, float:8.26517E-40)
            if (r7 > r5) goto L_0x028f
            r7 = 589823(0x8ffff, float:8.26518E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x028f:
            r7 = 655358(0x9fffe, float:9.18352E-40)
            if (r7 > r5) goto L_0x0299
            r7 = 655359(0x9ffff, float:9.18354E-40)
            if (r5 <= r7) goto L_0x0390
        L_0x0299:
            r7 = 720894(0xafffe, float:1.010188E-39)
            if (r7 > r5) goto L_0x02a3
            r7 = 720895(0xaffff, float:1.010189E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x02a3:
            r7 = 786430(0xbfffe, float:1.102023E-39)
            if (r7 > r5) goto L_0x02ad
            r7 = 786431(0xbffff, float:1.102025E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x02ad:
            r7 = 851966(0xcfffe, float:1.193859E-39)
            if (r7 > r5) goto L_0x02b7
            r7 = 851967(0xcffff, float:1.19386E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x02b7:
            r7 = 917502(0xdfffe, float:1.285694E-39)
            if (r7 > r5) goto L_0x02c1
            r7 = 917503(0xdffff, float:1.285696E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x02c1:
            r7 = 983038(0xefffe, float:1.37753E-39)
            if (r7 > r5) goto L_0x02cb
            r7 = 983039(0xeffff, float:1.377531E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x02cb:
            r7 = 1048574(0xffffe, float:1.469365E-39)
            if (r7 > r5) goto L_0x02d5
            r7 = 1048575(0xfffff, float:1.469367E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x02d5:
            r7 = 1114110(0x10fffe, float:1.5612E-39)
            if (r7 > r5) goto L_0x02df
            r7 = 1114111(0x10ffff, float:1.561202E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x02df:
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r7 > r5) goto L_0x02e9
            r7 = 57343(0xdfff, float:8.0355E-41)
            if (r5 <= r7) goto L_0x0390
        L_0x02e9:
            if (r5 == r8) goto L_0x0390
            r7 = 65530(0xfffa, float:9.1827E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 65531(0xfffb, float:9.1828E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 65532(0xfffc, float:9.183E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 65533(0xfffd, float:9.1831E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 12272(0x2ff0, float:1.7197E-41)
            if (r7 > r5) goto L_0x0307
            r7 = 12283(0x2ffb, float:1.7212E-41)
            if (r5 <= r7) goto L_0x0390
        L_0x0307:
            r7 = 832(0x340, float:1.166E-42)
            if (r5 == r7) goto L_0x0390
            r7 = 833(0x341, float:1.167E-42)
            if (r5 == r7) goto L_0x0390
            r7 = 8206(0x200e, float:1.1499E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8207(0x200f, float:1.15E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8234(0x202a, float:1.1538E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8235(0x202b, float:1.154E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8236(0x202c, float:1.1541E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8237(0x202d, float:1.1542E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8238(0x202e, float:1.1544E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8298(0x206a, float:1.1628E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8299(0x206b, float:1.163E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8300(0x206c, float:1.1631E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8301(0x206d, float:1.1632E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8302(0x206e, float:1.1634E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 8303(0x206f, float:1.1635E-41)
            if (r5 == r7) goto L_0x0390
            r7 = 917505(0xe0001, float:1.285698E-39)
            if (r5 == r7) goto L_0x0390
            r7 = 917536(0xe0020, float:1.285742E-39)
            if (r7 > r5) goto L_0x0352
            r7 = 917631(0xe007f, float:1.285875E-39)
            if (r5 <= r7) goto L_0x0390
        L_0x0352:
            byte r7 = java.lang.Character.getDirectionality(r5)
            r8 = 1
            if (r7 == r8) goto L_0x035f
            r8 = 2
            if (r7 != r8) goto L_0x035d
            goto L_0x035f
        L_0x035d:
            r8 = 0
            goto L_0x0360
        L_0x035f:
            r8 = 1
        L_0x0360:
            r11 = r11 | r8
            if (r7 != 0) goto L_0x0365
            r7 = 1
            goto L_0x0366
        L_0x0365:
            r7 = 0
        L_0x0366:
            r12 = r12 | r7
            if (r6 != 0) goto L_0x036e
            if (r8 == 0) goto L_0x036e
            r27 = 1
            goto L_0x0370
        L_0x036e:
            r27 = 0
        L_0x0370:
            r13 = r13 | r27
            int r5 = java.lang.Character.charCount(r5)
            int r6 = r6 + r5
            if (r13 == 0) goto L_0x038a
            int r5 = r1.length()
            if (r6 < r5) goto L_0x038a
            if (r8 == 0) goto L_0x0382
            goto L_0x038a
        L_0x0382:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "First character is RandALCat, but last character is not"
            r0.<init>(r1)
            throw r0
        L_0x038a:
            r7 = r33
            r8 = r26
            goto L_0x019d
        L_0x0390:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Prohibited character "
            java.lang.String r2 = " at position "
            java.lang.String r1 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.eyd3OXAZgV(r5, r6, r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x039e:
            r26 = r8
            if (r11 == 0) goto L_0x03ad
            if (r12 != 0) goto L_0x03a5
            goto L_0x03ad
        L_0x03a5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Contains both RandALCat characters and LCat characters"
            r0.<init>(r1)
            throw r0
        L_0x03ad:
            r11 = r1
            goto L_0x03b2
        L_0x03af:
            r26 = r8
            goto L_0x03ad
        L_0x03b2:
            byte[] r1 = r11.getBytes(r2)
            r5 = 6
            if (r14 == r5) goto L_0x03bc
            r5 = 5
            if (r14 != r5) goto L_0x03ca
        L_0x03bc:
            r12 = r2
            r13 = r3
            r29 = r4
            r30 = r9
            r20 = r15
            r28 = r26
            r15 = 0
            r24 = 16
            goto L_0x03f2
        L_0x03ca:
            byte[] r5 = r10.OooOO0O(r1, r14, r9, r3)
            r1 = r32
            r12 = r2
            r2 = r5
            r13 = r3
            r3 = r4
            r8 = r4
            r4 = r13
            r5 = r15
            r7 = 0
            r6 = r17
            r20 = r15
            r15 = r7
            r7 = r14
            r29 = r8
            r28 = r26
            r8 = r9
            r30 = r9
            r24 = 16
            r9 = r0
            boolean r1 = r1.OooOO0o(r2, r3, r4, r5, r6, r7, r8, r9)
            r9 = r29
            r2 = 5
            r4 = 8
            goto L_0x041d
        L_0x03f2:
            byte[] r1 = OooOOO(r1)
            r2 = 32
            byte[] r3 = new byte[r2]
            r4 = 8
            byte[] r5 = new byte[r4]
            int r6 = r13.length
            r7 = 40
            if (r6 < r7) goto L_0x0573
            java.lang.System.arraycopy(r13, r15, r3, r15, r2)
            java.lang.System.arraycopy(r13, r2, r5, r15, r4)
            r2 = 5
            if (r14 != r2) goto L_0x0413
            r9 = r29
            byte[] r1 = OooO(r1, r5, r9)
            goto L_0x0419
        L_0x0413:
            r9 = r29
            byte[] r1 = OooO0oo(r1, r5, r9)
        L_0x0419:
            boolean r1 = java.util.Arrays.equals(r1, r3)
        L_0x041d:
            if (r1 == 0) goto L_0x0465
            oOOO0O0O.oO0OoOo0.HISPj7KHQ7 r1 = oOOO0O0O.oO0OoOo0.C7968HISPj7KHQ7.HISPj7KHQ7()
            r10.OooO0OO(r1)
            r1 = 6
            if (r14 == r1) goto L_0x042b
            if (r14 != r2) goto L_0x042e
        L_0x042b:
            r8 = r30
            goto L_0x043a
        L_0x042e:
            byte[] r3 = r11.getBytes(r12)
            r8 = r30
            byte[] r3 = r10.OooOO0O(r3, r14, r8, r13)
        L_0x0438:
            r11 = r3
            goto L_0x043f
        L_0x043a:
            byte[] r3 = r11.getBytes(r12)
            goto L_0x0438
        L_0x043f:
            r3 = 1
            r22 = 1
            r7 = r2
            r12 = r13
            r6 = r1
            r23 = r4
            r13 = r9
            r5 = r14
            r14 = r18
            r25 = r15
            r4 = r20
            r15 = r19
            r16 = r4
            r18 = r5
            r19 = r8
            r20 = r0
            r21 = r3
            byte[] r1 = OooO0oO(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r10.Wja3o2vx62 = r1
            r2 = r4
            r1 = r5
            r3 = r6
            goto L_0x04b3
        L_0x0465:
            r7 = r2
            r23 = r4
            r5 = r14
            r25 = r15
            r4 = r20
            r8 = r30
            r6 = 6
            r22 = 1
            byte[] r2 = r11.getBytes(r12)
            r1 = r32
            r3 = r9
            r15 = r4
            r4 = r13
            r5 = r15
            r6 = r17
            r7 = r14
            r20 = r8
            r16 = r9
            r9 = r0
            boolean r1 = r1.OooOO0o(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r1 == 0) goto L_0x056b
            oOOO0O0O.oO0OoOo0.HISPj7KHQ7 r1 = new oOOO0O0O.oO0OoOo0.HISPj7KHQ7
            r1.<init>((int) r15)
            r1.eyd3OXAZgV()
            r10.OooO0OO(r1)
            byte[] r11 = r11.getBytes(r12)
            r21 = 0
            r12 = r13
            r13 = r16
            r1 = r14
            r14 = r18
            r2 = r15
            r15 = r19
            r16 = r2
            r18 = r1
            r19 = r20
            r20 = r0
            byte[] r3 = OooO0oO(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r10.Wja3o2vx62 = r3
            r3 = 6
        L_0x04b3:
            if (r1 == r3) goto L_0x04b8
            r3 = 5
            if (r1 != r3) goto L_0x0561
        L_0x04b8:
            java.lang.String r1 = "%08X"
            java.lang.String r3 = "Verification of permissions failed ("
            java.lang.String r4 = "AES/ECB/NoPadding"
            javax.crypto.Cipher r4 = javax.crypto.Cipher.getInstance(r4)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            javax.crypto.spec.SecretKeySpec r5 = new javax.crypto.spec.SecretKeySpec     // Catch:{ GeneralSecurityException -> 0x04f3 }
            byte[] r6 = r10.Wja3o2vx62     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.String r7 = "AES"
            r5.<init>(r6, r7)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r6 = 2
            r4.init(r6, r5)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            byte[] r5 = r33.SJowARcXwM()     // Catch:{ GeneralSecurityException -> 0x04f3 }
            byte[] r4 = r4.doFinal(r5)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r5 = 9
            byte r5 = r4[r5]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r7 = 97
            if (r5 != r7) goto L_0x04f5
            r5 = 10
            byte r5 = r4[r5]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r7 = 100
            if (r5 != r7) goto L_0x04f5
            r5 = 11
            byte r5 = r4[r5]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r7 = 98
            if (r5 == r7) goto L_0x04f0
            goto L_0x04f5
        L_0x04f0:
            r7 = r28
            goto L_0x04fc
        L_0x04f3:
            r0 = move-exception
            goto L_0x0562
        L_0x04f5:
            java.lang.String r5 = "Verification of permissions failed (constant)"
            r7 = r28
            android.util.Log.w(r7, r5)     // Catch:{ GeneralSecurityException -> 0x04f3 }
        L_0x04fc:
            byte r5 = r4[r25]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r8 = r4[r22]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 8
            r5 = r5 | r8
            byte r6 = r4[r6]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 16
            r5 = r5 | r6
            r6 = 3
            byte r6 = r4[r6]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 24
            r5 = r5 | r6
            if (r5 == r2) goto L_0x054c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r6.<init>(r3)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.String r3 = java.lang.String.format(r1, r3)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r6.append(r3)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.String r3 = " != "
            r6.append(r3)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.String r1 = java.lang.String.format(r1, r2)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r6.append(r1)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.String r1 = ")"
            r6.append(r1)     // Catch:{ GeneralSecurityException -> 0x04f3 }
            java.lang.String r1 = r6.toString()     // Catch:{ GeneralSecurityException -> 0x04f3 }
            android.util.Log.w(r7, r1)     // Catch:{ GeneralSecurityException -> 0x04f3 }
        L_0x054c:
            if (r0 == 0) goto L_0x0554
            byte r1 = r4[r23]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r2 = 84
            if (r1 != r2) goto L_0x055c
        L_0x0554:
            if (r0 != 0) goto L_0x0561
            byte r0 = r4[r23]     // Catch:{ GeneralSecurityException -> 0x04f3 }
            r1 = 70
            if (r0 == r1) goto L_0x0561
        L_0x055c:
            java.lang.String r0 = "Verification of permissions failed (EncryptMetadata)"
            android.util.Log.w(r7, r0)     // Catch:{ GeneralSecurityException -> 0x04f3 }
        L_0x0561:
            return
        L_0x0562:
            OooOOO0()
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r0)
            throw r1
        L_0x056b:
            com.tom_roush.pdfbox.pdmodel.encryption.InvalidPasswordException r0 = new com.tom_roush.pdfbox.pdmodel.encryption.InvalidPasswordException
            java.lang.String r1 = "Cannot decrypt PDF, the password is incorrect"
            r0.<init>(r1)
            throw r0
        L_0x0573:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Owner password is too short"
            r0.<init>(r1)
            throw r0
        L_0x057b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Decryption material is not compatible with the document"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OoOo0.C7972OooO0Oo.OooO00o(oOOO0O0O.oO0OoOo0.eyd3OXAZgV, oOOO0O0O.oOOoOOO0.HISPj7KHQ7, oOOO0O0O.o00O0O.SJowARcXwM):void");
    }

    public final byte[] OooOO0(byte[] bArr, byte[] bArr2, int i, byte[] bArr3, int i2, int i3, boolean z) {
        int i4 = i2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] OooO0oO = OooO0oO(bArr, bArr2, (byte[]) null, (byte[]) null, (byte[]) null, i, bArr3, i2, i3, z, true);
        if (i4 == 2) {
            R7N8DF4OVS(OooO0oO, ENCRYPT_PADDING, byteArrayOutputStream);
        } else if (i4 == 3 || i4 == 4) {
            MessageDigest OooOOO = OooO0O0.OooOOO();
            OooOOO.update(ENCRYPT_PADDING);
            OooOOO.update(bArr3);
            byteArrayOutputStream.write(OooOOO.digest());
            int length = OooO0oO.length;
            byte[] bArr4 = new byte[length];
            for (int i5 = 0; i5 < 20; i5++) {
                System.arraycopy(OooO0oO, 0, bArr4, 0, length);
                for (int i6 = 0; i6 < length; i6++) {
                    bArr4[i6] = (byte) (bArr4[i6] ^ i5);
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.reset();
                BsUTWEAMAI(bArr4, byteArrayInputStream, byteArrayOutputStream);
            }
            byte[] bArr5 = new byte[32];
            System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr5, 0, 16);
            System.arraycopy(ENCRYPT_PADDING, 0, bArr5, 16, 16);
            byteArrayOutputStream.reset();
            byteArrayOutputStream.write(bArr5);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final byte[] OooOO0O(byte[] bArr, int i, int i2, byte[] bArr2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        MessageDigest OooOOO = OooO0O0.OooOOO();
        byte[] digest = OooOOO.digest(OooOOOO(bArr));
        if (i == 3 || i == 4) {
            for (int i3 = 0; i3 < 50; i3++) {
                OooOOO.update(digest, 0, i2);
                digest = OooOOO.digest();
            }
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(digest, 0, bArr3, 0, i2);
        if (i == 2) {
            R7N8DF4OVS(bArr3, bArr2, byteArrayOutputStream);
        } else if (i == 3 || i == 4) {
            int length = bArr3.length;
            byte[] bArr4 = new byte[length];
            byte[] bArr5 = new byte[bArr2.length];
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
            for (int i4 = 19; i4 >= 0; i4--) {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                for (int i5 = 0; i5 < length; i5++) {
                    bArr4[i5] = (byte) (bArr4[i5] ^ ((byte) i4));
                }
                byteArrayOutputStream.reset();
                R7N8DF4OVS(bArr4, bArr5, byteArrayOutputStream);
                bArr5 = byteArrayOutputStream.toByteArray();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final boolean OooOO0o(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, int i2, int i3, boolean z) {
        byte[] bArr5 = bArr2;
        int i4 = i2;
        if (i4 == 2 || i4 == 3 || i4 == 4) {
            byte[] OooOO0 = OooOO0(bArr, bArr3, i, bArr4, i2, i3, z);
            return i4 == 2 ? Arrays.equals(bArr2, OooOO0) : Arrays.equals(Arrays.copyOf(bArr2, 16), Arrays.copyOf(OooOO0, 16));
        } else if (i4 == 5 || i4 == 6) {
            byte[] OooOOO = OooOOO(bArr);
            byte[] bArr6 = new byte[32];
            byte[] bArr7 = new byte[8];
            System.arraycopy(bArr2, 0, bArr6, 0, 32);
            System.arraycopy(bArr2, 32, bArr7, 0, 8);
            return Arrays.equals(i4 == 5 ? OooO(OooOOO, bArr7, (byte[]) null) : OooO0oo(OooOOO, bArr7, (byte[]) null), bArr6);
        } else {
            throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(i4, "Unknown Encryption Revision "));
        }
    }

    public C7972OooO0Oo(C7971OooO0OO oooO0OO) {
        throw null;
    }
}
