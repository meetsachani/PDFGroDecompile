package oOOO0O0O.ooooOoOo;

import com.ironsource.nk;
import java.security.AlgorithmParameters;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.SecretKeySpec;
import oOOO0O0O.oO.HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO0o0O.C9055DxDJysLV5r;
import oOOO0O0O.oOO0o0OO.C9062HISPj7KHQ7;
import oOOO0O0O.oOO0o0OO.C9063Wja3o2vx62;
import oOOO0O0O.ooooO000.C10020Wja3o2vx62;
import oOOO0O0O.ooooO000.OooO;

/* renamed from: oOOO0O0O.ooooOoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C10071eyd3OXAZgV {
    public static final HashMap HISPj7KHQ7;
    private static final Map PBKDF2_ALG_NAMES;
    public static final HashMap Wja3o2vx62;
    private static final Set authEnvelopedAlgorithms;
    private static final short[] rc2Ekb = {93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, 130, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, 129, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253};
    private static final short[] rc2Table = {189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 190, 126, 45, 123, 130, 249, 64, 181, 29, 115, 248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 170, 152, 157, 165, 100, 109, 122, 212, 16, 129, 68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 185, 233, 76, 255, 67, 171};
    private C10066DxDJysLV5r helper;

    static {
        C9055DxDJysLV5r dxDJysLV5r = C9055DxDJysLV5r.HISPj7KHQ7;
        HashSet hashSet = new HashSet();
        authEnvelopedAlgorithms = hashSet;
        HashMap hashMap = new HashMap();
        HISPj7KHQ7 = hashMap;
        HashMap hashMap2 = new HashMap();
        Wja3o2vx62 = hashMap2;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        PBKDF2_ALG_NAMES = hashMap4;
        C8812OooO oooO = C10020Wja3o2vx62.HISPj7KHQ7;
        hashMap.put(oooO, "DES");
        C8812OooO oooO2 = C10020Wja3o2vx62.Wja3o2vx62;
        hashMap.put(oooO2, "DESEDE");
        C8812OooO oooO3 = C10020Wja3o2vx62.BsUTWEAMAI;
        hashMap.put(oooO3, "AES");
        C8812OooO oooO4 = C10020Wja3o2vx62.R7N8DF4OVS;
        hashMap.put(oooO4, "AES");
        C8812OooO oooO5 = C10020Wja3o2vx62.cWbN6pumKk;
        hashMap.put(oooO5, "AES");
        C8812OooO oooO6 = C10020Wja3o2vx62.eyd3OXAZgV;
        hashMap.put(oooO6, "RC2");
        C8812OooO oooO7 = C10020Wja3o2vx62.DxDJysLV5r;
        hashMap.put(oooO7, "CAST5");
        C8812OooO oooO8 = C10020Wja3o2vx62.SJowARcXwM;
        hashMap.put(oooO8, "Camellia");
        C8812OooO oooO9 = C10020Wja3o2vx62.OyIbF7L6XB;
        hashMap.put(oooO9, "Camellia");
        C8812OooO oooO10 = C10020Wja3o2vx62.OooO00o;
        hashMap.put(oooO10, "Camellia");
        C8812OooO oooO11 = C10020Wja3o2vx62.OooO0O0;
        HashSet hashSet2 = hashSet;
        hashMap.put(oooO11, "SEED");
        C8812OooO oooO12 = DxDJysLV5r.Oooo0O0;
        hashMap.put(oooO12, "RC4");
        hashMap.put(HISPj7KHQ7.DxDJysLV5r, "GOST28147");
        hashMap2.put(oooO, "DES/CBC/PKCS5Padding");
        hashMap2.put(oooO6, "RC2/CBC/PKCS5Padding");
        hashMap2.put(oooO2, "DESEDE/CBC/PKCS5Padding");
        hashMap2.put(oooO3, "AES/CBC/PKCS5Padding");
        hashMap2.put(oooO4, "AES/CBC/PKCS5Padding");
        hashMap2.put(oooO5, "AES/CBC/PKCS5Padding");
        hashMap2.put(DxDJysLV5r.OooOo, nk.f5025b);
        hashMap2.put(oooO7, "CAST5/CBC/PKCS5Padding");
        hashMap2.put(oooO8, "Camellia/CBC/PKCS5Padding");
        hashMap2.put(oooO9, "Camellia/CBC/PKCS5Padding");
        hashMap2.put(oooO10, "Camellia/CBC/PKCS5Padding");
        hashMap2.put(oooO11, "SEED/CBC/PKCS5Padding");
        hashMap2.put(oooO12, "RC4");
        HashMap hashMap5 = hashMap3;
        hashMap5.put(oooO2, "DESEDEMac");
        hashMap5.put(oooO3, "AESMac");
        hashMap5.put(oooO4, "AESMac");
        hashMap5.put(oooO5, "AESMac");
        hashMap5.put(oooO6, "RC2Mac");
        HashMap hashMap6 = hashMap4;
        hashMap6.put(OooO.Wja3o2vx62.HISPj7KHQ7, "PBKDF2WITHHMACSHA1");
        hashMap6.put(OooO.eyd3OXAZgV.HISPj7KHQ7, "PBKDF2WITHHMACSHA224");
        hashMap6.put(OooO.DxDJysLV5r.HISPj7KHQ7, "PBKDF2WITHHMACSHA256");
        hashMap6.put(OooO.BsUTWEAMAI.HISPj7KHQ7, "PBKDF2WITHHMACSHA384");
        hashMap6.put(OooO.R7N8DF4OVS.HISPj7KHQ7, "PBKDF2WITHHMACSHA512");
        HashSet hashSet3 = hashSet2;
        hashSet3.add(Wja3o2vx62.OooOO0);
        hashSet3.add(Wja3o2vx62.OooOOo);
        hashSet3.add(Wja3o2vx62.OooOoO);
        hashSet3.add(Wja3o2vx62.OooOO0O);
        hashSet3.add(Wja3o2vx62.OooOOoo);
        hashSet3.add(Wja3o2vx62.OooOoOO);
    }

    public C10071eyd3OXAZgV(C10066DxDJysLV5r dxDJysLV5r) {
        this.helper = dxDJysLV5r;
    }

    public static Key R7N8DF4OVS(C8812OooO oooO, C9063Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.HISPj7KHQ7() instanceof Key) {
            return (Key) wja3o2vx62.HISPj7KHQ7();
        }
        if (wja3o2vx62.HISPj7KHQ7() instanceof byte[]) {
            byte[] bArr = (byte[]) wja3o2vx62.HISPj7KHQ7();
            String str = (String) HISPj7KHQ7.get(oooO);
            if (str == null) {
                str = oooO.OooOOO();
            }
            return new SecretKeySpec(bArr, str);
        }
        throw new IllegalArgumentException("unknown generic key type");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0013 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.security.KeyFactory BsUTWEAMAI(oOOO0O0O.oO0oooOo.C8812OooO r4) {
        /*
            r3 = this;
            java.util.HashMap r0 = HISPj7KHQ7     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x0011 }
            if (r0 == 0) goto L_0x0013
            oOOO0O0O.ooooOoOo.DxDJysLV5r r1 = r3.helper     // Catch:{ NoSuchAlgorithmException -> 0x0013 }
            java.security.KeyFactory r4 = r1.R7N8DF4OVS(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0013 }
            return r4
        L_0x0011:
            r4 = move-exception
            goto L_0x001e
        L_0x0013:
            oOOO0O0O.ooooOoOo.DxDJysLV5r r0 = r3.helper     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.String r4 = r4.OooOOO()     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.security.KeyFactory r4 = r0.R7N8DF4OVS(r4)     // Catch:{ GeneralSecurityException -> 0x0011 }
            return r4
        L_0x001e:
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "cannot create key factory: "
            r1.<init>(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooooOoOo.C10071eyd3OXAZgV.BsUTWEAMAI(oOOO0O0O.oO0oooOo.OooO):java.security.KeyFactory");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0013 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final javax.crypto.KeyAgreement DxDJysLV5r(oOOO0O0O.oO0oooOo.C8812OooO r4) {
        /*
            r3 = this;
            java.util.HashMap r0 = HISPj7KHQ7     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x0011 }
            if (r0 == 0) goto L_0x0013
            oOOO0O0O.ooooOoOo.DxDJysLV5r r1 = r3.helper     // Catch:{ NoSuchAlgorithmException -> 0x0013 }
            javax.crypto.KeyAgreement r4 = r1.eyd3OXAZgV(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0013 }
            return r4
        L_0x0011:
            r4 = move-exception
            goto L_0x001e
        L_0x0013:
            oOOO0O0O.ooooOoOo.DxDJysLV5r r0 = r3.helper     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.String r4 = r4.OooOOO()     // Catch:{ GeneralSecurityException -> 0x0011 }
            javax.crypto.KeyAgreement r4 = r0.eyd3OXAZgV(r4)     // Catch:{ GeneralSecurityException -> 0x0011 }
            return r4
        L_0x001e:
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "cannot create key agreement: "
            r1.<init>(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooooOoOo.C10071eyd3OXAZgV.DxDJysLV5r(oOOO0O0O.oO0oooOo.OooO):javax.crypto.KeyAgreement");
    }

    public final AlgorithmParameters HISPj7KHQ7(C8812OooO oooO) {
        String str = (String) HISPj7KHQ7.get(oooO);
        if (str != null) {
            try {
                return this.helper.OooO0O0(str);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return this.helper.OooO0O0(oooO.OooOOO());
    }

    public final C9062HISPj7KHQ7 Wja3o2vx62(oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7, PrivateKey privateKey) {
        return this.helper.OyIbF7L6XB(hISPj7KHQ7, C10067HISPj7KHQ7.HISPj7KHQ7(privateKey));
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0013 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final javax.crypto.Cipher eyd3OXAZgV(oOOO0O0O.oO0oooOo.C8812OooO r4) {
        /*
            r3 = this;
            java.util.HashMap r0 = Wja3o2vx62     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x0011 }
            if (r0 == 0) goto L_0x0013
            oOOO0O0O.ooooOoOo.DxDJysLV5r r1 = r3.helper     // Catch:{ NoSuchAlgorithmException -> 0x0013 }
            javax.crypto.Cipher r4 = r1.Wja3o2vx62(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0013 }
            return r4
        L_0x0011:
            r4 = move-exception
            goto L_0x001e
        L_0x0013:
            oOOO0O0O.ooooOoOo.DxDJysLV5r r0 = r3.helper     // Catch:{ GeneralSecurityException -> 0x0011 }
            java.lang.String r4 = r4.OooOOO()     // Catch:{ GeneralSecurityException -> 0x0011 }
            javax.crypto.Cipher r4 = r0.Wja3o2vx62(r4)     // Catch:{ GeneralSecurityException -> 0x0011 }
            return r4
        L_0x001e:
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "cannot create cipher: "
            r1.<init>(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooooOoOo.C10071eyd3OXAZgV.eyd3OXAZgV(oOOO0O0O.oO0oooOo.OooO):javax.crypto.Cipher");
    }
}
