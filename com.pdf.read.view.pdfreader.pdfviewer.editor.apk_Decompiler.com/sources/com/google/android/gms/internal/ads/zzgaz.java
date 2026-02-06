package com.google.android.gms.internal.ads;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzgaz extends zzgbc {
    final char[] zza;

    private zzgaz(zzgay zzgay) {
        super(zzgay, (Character) null);
        this.zza = new char[512];
        zzfvp.zze(zzgay.zzf.length == 16);
        for (int i = 0; i < 256; i++) {
            this.zza[i] = zzgay.zza(i >>> 4);
            this.zza[i | 256] = zzgay.zza(i & 15);
        }
    }

    public final int zza(byte[] bArr, CharSequence charSequence) throws zzgbb {
        if (charSequence.length() % 2 != 1) {
            int i = 0;
            int i2 = 0;
            while (i < charSequence.length()) {
                zzgay zzgay = this.zzb;
                bArr[i2] = (byte) (zzgay.zzb(charSequence.charAt(i + 1)) | (zzgay.zzb(charSequence.charAt(i)) << 4));
                i += 2;
                i2++;
            }
            return i2;
        }
        throw new zzgbb(C2371HISPj7KHQ7.cWbN6pumKk(charSequence.length(), "Invalid input length "));
    }

    public final zzgbd zzb(zzgay zzgay, Character ch) {
        return new zzgaz(zzgay);
    }

    public final void zzc(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzfvp.zzk(0, i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            byte b2 = bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            char[] cArr = this.zza;
            appendable.append(cArr[b2]);
            appendable.append(cArr[b2 | PublisherCallbacks.NORMAL_FLOW]);
        }
    }

    public zzgaz(String str, String str2) {
        this(new zzgay("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
