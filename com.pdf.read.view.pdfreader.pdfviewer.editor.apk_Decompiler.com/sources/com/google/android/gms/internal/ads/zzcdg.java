package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class zzcdg implements Iterable {
    private final List zza = new ArrayList();

    public final Iterator iterator() {
        return this.zza.iterator();
    }

    @Nullable
    public final zzcdf zza(zzccb zzccb) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            zzcdf zzcdf = (zzcdf) it2.next();
            if (zzcdf.zza == zzccb) {
                return zzcdf;
            }
        }
        return null;
    }

    public final void zzb(zzcdf zzcdf) {
        this.zza.add(zzcdf);
    }

    public final void zzc(zzcdf zzcdf) {
        this.zza.remove(zzcdf);
    }

    public final boolean zzd(zzccb zzccb) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            zzcdf zzcdf = (zzcdf) it2.next();
            if (zzcdf.zza == zzccb) {
                arrayList.add(zzcdf);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((zzcdf) it3.next()).zzb.zzf();
        }
        return true;
    }
}
