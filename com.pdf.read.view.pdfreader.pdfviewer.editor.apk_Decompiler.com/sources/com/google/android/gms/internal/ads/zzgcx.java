package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

abstract class zzgcx extends zzgcn {
    private List zza;

    public zzgcx(zzfyl zzfyl, boolean z) {
        super(zzfyl, z, true);
        List emptyList = zzfyl.isEmpty() ? Collections.emptyList() : zzfzg.zzb(zzfyl.size());
        for (int i = 0; i < zzfyl.size(); i++) {
            emptyList.add((Object) null);
        }
        this.zza = emptyList;
    }

    public final void zzA(int i) {
        super.zzA(i);
        this.zza = null;
    }

    public abstract Object zzD(List list);

    public final void zzx(int i, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i, new zzgcw(obj));
        }
    }

    public final void zzy() {
        List list = this.zza;
        if (list != null) {
            zzc(zzD(list));
        }
    }
}
