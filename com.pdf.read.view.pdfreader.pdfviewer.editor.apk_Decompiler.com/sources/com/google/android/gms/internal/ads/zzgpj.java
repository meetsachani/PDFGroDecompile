package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class zzgpj {
    public static final /* synthetic */ int zza = 0;

    static {
        Charset.forName(C.UTF8_NAME);
    }

    public static final zzgxe zza(String str) throws GeneralSecurityException {
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < '!' || charAt > '~') {
                throw new GeneralSecurityException(C0810OooO0o.OooO0OO("Not a printable ASCII character: ", charAt));
            }
            bArr[i] = (byte) charAt;
        }
        return zzgxe.zzb(bArr);
    }

    public static final zzgxe zzb(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < '!' || charAt > '~') {
                throw new zzgpi(C0810OooO0o.OooO0OO("Not a printable ASCII character: ", charAt));
            }
            bArr[i] = (byte) charAt;
        }
        return zzgxe.zzb(bArr);
    }

    public static boolean zzc(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }
}
