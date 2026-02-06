package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.d9;
import com.ironsource.dc;
import java.io.UnsupportedEncodingException;
import java.util.Map;

public class zzari extends zzaqd {
    private final Object zza = new Object();
    @Nullable
    private final zzaqi zzb;

    public zzari(int i, String str, zzaqi zzaqi, @Nullable zzaqh zzaqh) {
        super(i, str, zzaqh);
        this.zzb = zzaqi;
    }

    public final zzaqj zzh(zzapz zzapz) {
        String str;
        try {
            byte[] bArr = zzapz.zzb;
            Map map = zzapz.zzc;
            String str2 = "ISO-8859-1";
            if (map != null) {
                String str3 = (String) map.get(dc.K);
                if (str3 != null) {
                    String[] split = str3.split(";", 0);
                    int i = 1;
                    while (true) {
                        if (i >= split.length) {
                            break;
                        }
                        String[] split2 = split[i].trim().split(d9.i.f4696b, 0);
                        if (split2.length == 2 && split2[0].equals(dc.M)) {
                            str2 = split2[1];
                            break;
                        }
                        i++;
                    }
                }
            }
            str = new String(bArr, str2);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzapz.zzb);
        }
        return zzaqj.zzb(str, zzara.zzb(zzapz));
    }

    /* renamed from: zzz */
    public void zzo(String str) {
        zzaqi zzaqi;
        synchronized (this.zza) {
            zzaqi = this.zzb;
        }
        zzaqi.zza(str);
    }
}
