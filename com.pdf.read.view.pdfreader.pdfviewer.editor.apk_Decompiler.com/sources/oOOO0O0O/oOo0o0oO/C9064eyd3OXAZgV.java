package oOOO0O0O.oOO0o0OO;

import com.ironsource.nk;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO.HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO0OO0O.eyd3OXAZgV;
import oOOO0O0O.oOO0o0O.C9054BsUTWEAMAI;
import org.bouncycastle.operator.OperatorCreationException;

/* renamed from: oOOO0O0O.oOO0o0OO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9064eyd3OXAZgV {
    private static final Map asymmetricWrapperAlgNames;
    private static final Map oids;
    private static C9054BsUTWEAMAI sigFinder = new Object();
    private static final Map symmetricKeyAlgNames;
    private static final Map symmetricWrapperAlgNames;
    private static final Map symmetricWrapperKeySizes;
    private eyd3OXAZgV helper;

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.oOO0o0O.BsUTWEAMAI] */
    static {
        HashMap hashMap = new HashMap();
        oids = hashMap;
        HashMap hashMap2 = new HashMap();
        asymmetricWrapperAlgNames = hashMap2;
        HashMap hashMap3 = new HashMap();
        symmetricWrapperAlgNames = hashMap3;
        HashMap hashMap4 = new HashMap();
        symmetricKeyAlgNames = hashMap4;
        HashMap hashMap5 = new HashMap();
        symmetricWrapperKeySizes = hashMap5;
        hashMap.put(C8897Wja3o2vx62.R7N8DF4OVS, "SHA1");
        hashMap.put(Wja3o2vx62.DxDJysLV5r, "SHA224");
        hashMap.put(Wja3o2vx62.HISPj7KHQ7, "SHA256");
        hashMap.put(Wja3o2vx62.Wja3o2vx62, "SHA384");
        hashMap.put(Wja3o2vx62.eyd3OXAZgV, "SHA512");
        hashMap.put(oOOO0O0O.oOO00O0.Wja3o2vx62.Wja3o2vx62, "RIPEMD128");
        hashMap.put(oOOO0O0O.oOO00O0.Wja3o2vx62.HISPj7KHQ7, "RIPEMD160");
        hashMap.put(oOOO0O0O.oOO00O0.Wja3o2vx62.eyd3OXAZgV, "RIPEMD256");
        hashMap2.put(DxDJysLV5r.OooOo, nk.f5025b);
        hashMap2.put(HISPj7KHQ7.OooO00o, "ECGOST3410");
        C8812OooO oooO = DxDJysLV5r.OoooOo0;
        hashMap3.put(oooO, "DESEDEWrap");
        hashMap3.put(DxDJysLV5r.OoooOoO, "RC2Wrap");
        C8812OooO oooO2 = Wja3o2vx62.OooO;
        hashMap3.put(oooO2, "AESWrap");
        C8812OooO oooO3 = Wja3o2vx62.OooOOo0;
        hashMap3.put(oooO3, "AESWrap");
        C8812OooO oooO4 = Wja3o2vx62.OooOoO0;
        hashMap3.put(oooO4, "AESWrap");
        C8812OooO oooO5 = oOOO0O0O.oOO000o.HISPj7KHQ7.DxDJysLV5r;
        hashMap3.put(oooO5, "CamelliaWrap");
        C8812OooO oooO6 = oOOO0O0O.oOO000o.HISPj7KHQ7.BsUTWEAMAI;
        hashMap3.put(oooO6, "CamelliaWrap");
        C8812OooO oooO7 = oOOO0O0O.oOO000o.HISPj7KHQ7.R7N8DF4OVS;
        hashMap3.put(oooO7, "CamelliaWrap");
        C8812OooO oooO8 = oOOO0O0O.oOO000OO.HISPj7KHQ7.eyd3OXAZgV;
        hashMap3.put(oooO8, "SEEDWrap");
        C8812OooO oooO9 = DxDJysLV5r.Oooo00o;
        hashMap3.put(oooO9, "DESede");
        hashMap5.put(oooO, Integer.valueOf(PsExtractor.AUDIO_STREAM));
        hashMap5.put(oooO2, 128);
        hashMap5.put(oooO3, Integer.valueOf(PsExtractor.AUDIO_STREAM));
        hashMap5.put(oooO4, 256);
        hashMap5.put(oooO5, 128);
        hashMap5.put(oooO6, Integer.valueOf(PsExtractor.AUDIO_STREAM));
        hashMap5.put(oooO7, 256);
        hashMap5.put(oooO8, 128);
        hashMap5.put(oooO9, Integer.valueOf(PsExtractor.AUDIO_STREAM));
        hashMap4.put(Wja3o2vx62.OooO0Oo, "AES");
        hashMap4.put(Wja3o2vx62.OooO0o, "AES");
        hashMap4.put(Wja3o2vx62.OooOOO, "AES");
        hashMap4.put(Wja3o2vx62.OooOo0O, "AES");
        hashMap4.put(oooO9, "DESede");
        hashMap4.put(DxDJysLV5r.Oooo0, "RC2");
    }

    public C9064eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv) {
        this.helper = eyd3oxazgv;
    }

    public static String eyd3OXAZgV(C8812OooO oooO) {
        String str = (String) symmetricKeyAlgNames.get(oooO);
        return str != null ? str : oooO.OooOOO();
    }

    public final AlgorithmParameters HISPj7KHQ7(oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7.OooO00o().OooO0oO(DxDJysLV5r.OooOo)) {
            return null;
        }
        try {
            AlgorithmParameters OooO0O0 = this.helper.OooO0O0(hISPj7KHQ7.OooO00o().OooOOO());
            try {
                OooO0O0.init(hISPj7KHQ7.OooO0OO().BsUTWEAMAI().getEncoded());
                return OooO0O0;
            } catch (IOException e) {
                throw new OperatorCreationException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("cannot initialise algorithm parameters: ")), e);
            }
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (NoSuchProviderException e2) {
            throw new OperatorCreationException("cannot create algorithm parameters: " + e2.getMessage(), e2);
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0034 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final javax.crypto.Cipher Wja3o2vx62(oOOO0O0O.oO0oooOo.C8812OooO r3, java.util.Map r4) {
        /*
            r2 = this;
            boolean r0 = r4.isEmpty()     // Catch:{ GeneralSecurityException -> 0x000d }
            if (r0 != 0) goto L_0x000f
            java.lang.Object r4 = r4.get(r3)     // Catch:{ GeneralSecurityException -> 0x000d }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ GeneralSecurityException -> 0x000d }
            goto L_0x0010
        L_0x000d:
            r3 = move-exception
            goto L_0x003f
        L_0x000f:
            r4 = 0
        L_0x0010:
            if (r4 != 0) goto L_0x001a
            java.util.Map r4 = asymmetricWrapperAlgNames     // Catch:{ GeneralSecurityException -> 0x000d }
            java.lang.Object r4 = r4.get(r3)     // Catch:{ GeneralSecurityException -> 0x000d }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ GeneralSecurityException -> 0x000d }
        L_0x001a:
            if (r4 == 0) goto L_0x0034
            oOOO0O0O.oOO0OO0O.eyd3OXAZgV r0 = r2.helper     // Catch:{ NoSuchAlgorithmException -> 0x0023 }
            javax.crypto.Cipher r3 = r0.Wja3o2vx62(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0023 }
            return r3
        L_0x0023:
            java.lang.String r0 = "RSA/ECB/PKCS1Padding"
            boolean r4 = r4.equals(r0)     // Catch:{ GeneralSecurityException -> 0x000d }
            if (r4 == 0) goto L_0x0034
            oOOO0O0O.oOO0OO0O.eyd3OXAZgV r4 = r2.helper     // Catch:{ NoSuchAlgorithmException -> 0x0034 }
            java.lang.String r0 = "RSA/NONE/PKCS1Padding"
            javax.crypto.Cipher r3 = r4.Wja3o2vx62(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0034 }
            return r3
        L_0x0034:
            oOOO0O0O.oOO0OO0O.eyd3OXAZgV r4 = r2.helper     // Catch:{ GeneralSecurityException -> 0x000d }
            java.lang.String r3 = r3.OooOOO()     // Catch:{ GeneralSecurityException -> 0x000d }
            javax.crypto.Cipher r3 = r4.Wja3o2vx62(r3)     // Catch:{ GeneralSecurityException -> 0x000d }
            return r3
        L_0x003f:
            org.bouncycastle.operator.OperatorCreationException r4 = new org.bouncycastle.operator.OperatorCreationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "cannot create cipher: "
            r0.<init>(r1)
            java.lang.String r1 = r3.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0o0OO.C9064eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.oO0oooOo.OooO, java.util.Map):javax.crypto.Cipher");
    }
}
