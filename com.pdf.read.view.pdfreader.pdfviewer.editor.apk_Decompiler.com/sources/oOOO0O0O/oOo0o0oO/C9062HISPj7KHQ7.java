package oOOO0O0O.oOO0o0OO;

import java.security.PrivateKey;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOO0o0O.C9056HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0o0OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9062HISPj7KHQ7 extends C9056HISPj7KHQ7 {
    private Map extraMappings = new HashMap();
    private C9064eyd3OXAZgV helper = new C9064eyd3OXAZgV(new Wja3o2vx62(0));
    private PrivateKey privKey;
    private boolean unwrappedKeyMustBeEncodable;

    public C9062HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, PrivateKey privateKey) {
        super(hISPj7KHQ7);
        this.privKey = privateKey;
    }

    public final void DxDJysLV5r() {
        this.unwrappedKeyMustBeEncodable = false;
    }

    /* JADX WARNING: type inference failed for: r7v5, types: [oOOO0O0O.oOO0o0O.cWbN6pumKk, oOOO0O0O.oOO0o0OO.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r0v10, types: [byte[]] */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0046, code lost:
        if (r4.length == 0) goto L_0x004a;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007b A[Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOO0o0OO.C9063Wja3o2vx62 Wja3o2vx62(oOOO0O0O.oOO00OOO.HISPj7KHQ7 r6, byte[] r7) {
        /*
            r5 = this;
            oOOO0O0O.oOO0o0OO.eyd3OXAZgV r0 = r5.helper     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r1 = r5.HISPj7KHQ7()     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            oOOO0O0O.oO0oooOo.OooO r1 = r1.OooO00o()     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            java.util.Map r2 = r5.extraMappings     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            javax.crypto.Cipher r0 = r0.Wja3o2vx62(r1, r2)     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            oOOO0O0O.oOO0o0OO.eyd3OXAZgV r1 = r5.helper     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r2 = r5.HISPj7KHQ7()     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            java.security.AlgorithmParameters r1 = r1.HISPj7KHQ7(r2)     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            r2 = 4
            r3 = 0
            if (r1 == 0) goto L_0x0024
            java.security.PrivateKey r4 = r5.privKey     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            r0.init(r2, r4, r1)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            goto L_0x0029
        L_0x0024:
            java.security.PrivateKey r4 = r5.privKey     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            r0.init(r2, r4)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
        L_0x0029:
            oOOO0O0O.oOO0o0OO.eyd3OXAZgV r2 = r5.helper     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            oOOO0O0O.oO0oooOo.OooO r4 = r6.OooO00o()     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            r2.getClass()     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            java.lang.String r2 = oOOO0O0O.oOO0o0OO.C9064eyd3OXAZgV.eyd3OXAZgV(r4)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            r4 = 3
            java.security.Key r2 = r0.unwrap(r7, r2, r4)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x004a }
            boolean r4 = r5.unwrappedKeyMustBeEncodable     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0049 }
            if (r4 == 0) goto L_0x0049
            byte[] r4 = r2.getEncoded()     // Catch:{  }
            if (r4 == 0) goto L_0x004a
            int r4 = r4.length     // Catch:{  }
            if (r4 != 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r3 = r2
        L_0x004a:
            if (r3 != 0) goto L_0x0073
            r2 = 2
            if (r1 == 0) goto L_0x005d
            java.security.PrivateKey r3 = r5.privKey     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            r0.init(r2, r3, r1)     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            goto L_0x0062
        L_0x0055:
            r6 = move-exception
            goto L_0x0080
        L_0x0057:
            r6 = move-exception
            goto L_0x0098
        L_0x0059:
            r6 = move-exception
            goto L_0x00b0
        L_0x005b:
            r6 = move-exception
            goto L_0x00c8
        L_0x005d:
            java.security.PrivateKey r1 = r5.privKey     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            r0.init(r2, r1)     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
        L_0x0062:
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            byte[] r7 = r0.doFinal(r7)     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            oOOO0O0O.oO0oooOo.OooO r0 = r6.OooO00o()     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            java.lang.String r0 = r0.OooOOO()     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            r3.<init>(r7, r0)     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
        L_0x0073:
            oOOO0O0O.oOO0o0OO.Wja3o2vx62 r7 = new oOOO0O0O.oOO0o0OO.Wja3o2vx62     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            byte[] r0 = r3.getEncoded()     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            if (r0 == 0) goto L_0x007c
            r3 = r0
        L_0x007c:
            r7.<init>(r6, r3)     // Catch:{ InvalidKeyException -> 0x005b, IllegalBlockSizeException -> 0x0059, BadPaddingException -> 0x0057, InvalidAlgorithmParameterException -> 0x0055 }
            return r7
        L_0x0080:
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid algorithm parameters: "
            r0.<init>(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L_0x0098:
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "bad padding: "
            r0.<init>(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L_0x00b0:
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "illegal blocksize: "
            r0.<init>(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L_0x00c8:
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "key invalid: "
            r0.<init>(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0o0OO.C9062HISPj7KHQ7.Wja3o2vx62(oOOO0O0O.oOO00OOO.HISPj7KHQ7, byte[]):oOOO0O0O.oOO0o0OO.Wja3o2vx62");
    }

    public final void eyd3OXAZgV(String str, C8812OooO oooO) {
        this.extraMappings.put(oooO, str);
    }
}
