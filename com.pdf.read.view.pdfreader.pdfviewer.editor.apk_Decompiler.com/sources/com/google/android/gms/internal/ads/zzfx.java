package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;

final class zzfx implements Comparable {
    public final List zza = new ArrayList();
    public long zzb = C.TIME_UNSET;

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.zzb, ((zzfx) obj).zzb);
    }
}
