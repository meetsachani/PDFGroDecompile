package com.google.android.gms.ads.internal.util;

import com.google.android.gms.ads.internal.util.client.zzl;
import com.google.android.gms.internal.ads.zzapl;
import com.google.android.gms.internal.ads.zzaqh;
import com.google.android.gms.internal.ads.zzaqi;
import com.google.android.gms.internal.ads.zzari;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

final class zzbj extends zzari {
    final /* synthetic */ byte[] zza;
    final /* synthetic */ Map zzb;
    final /* synthetic */ zzl zzc;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzbj(zzbo zzbo, int i, String str, zzaqi zzaqi, zzaqh zzaqh, byte[] bArr, Map map, zzl zzl) {
        super(i, str, zzaqi, zzaqh);
        this.zza = bArr;
        this.zzb = map;
        this.zzc = zzl;
        Objects.requireNonNull(zzbo);
    }

    public final Map zzl() throws zzapl {
        Map map = this.zzb;
        return map == null ? Collections.emptyMap() : map;
    }

    public final byte[] zzx() throws zzapl {
        byte[] bArr = this.zza;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    /* renamed from: zzz */
    public final void zzo(String str) {
        this.zzc.zzg(str);
        super.zzo(str);
    }
}
