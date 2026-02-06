package com.inmobi.media;

import android.util.Base64;
import android.util.Log;
import com.ironsource.dc;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;

/* renamed from: com.inmobi.media.a4  reason: case insensitive filesystem */
public abstract class C5734a4 {
    public static final /* synthetic */ int a = 0;

    public static byte[] a(String str) {
        int i;
        if (str != null) {
            int length = str.length() % 4;
            i = length + ((((length ^ 4) & ((-length) | length)) >> 31) & 4);
        } else {
            i = 0;
        }
        String valueOf = String.valueOf(str != null ? new StringBuilder(str).reverse().toString() : null);
        for (int i2 = 0; i2 < i; i2++) {
            valueOf = valueOf + dc.T;
        }
        byte[] bytes = valueOf.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        return Base64.decode(bytes, 2);
    }

    public static String a(String str, byte[] bArr) {
        byte[] bArr2;
        C8255OooO0o0.OooOOO0(str, "data");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        try {
            Cipher instance = Cipher.getInstance("AES/ECB/PKCS7Padding");
            C8255OooO0o0.OooOO0o(instance, "getInstance(...)");
            instance.init(1, secretKeySpec);
            byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
            bArr2 = instance.doFinal(bytes);
        } catch (Throwable th) {
            Log.d("a4", "SDK encountered unexpected error in getting encrypted AES bytes; " + th.getMessage());
            bArr2 = null;
        }
        byte[] encode = Base64.encode(bArr2, 2);
        C8255OooO0o0.OooOO0o(encode, "encode(...)");
        return new String(encode, eyd3OXAZgV.HISPj7KHQ7);
    }
}
