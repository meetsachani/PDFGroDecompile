package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class zzfof implements Continuation {
    public final /* synthetic */ zzarz zza;
    public final /* synthetic */ int zzb;

    public /* synthetic */ zzfof(zzarz zzarz, int i) {
        this.zza = zzarz;
        this.zzb = i;
    }

    public final Object then(Task task) {
        if (!task.isSuccessful()) {
            return Boolean.FALSE;
        }
        int i = this.zzb;
        zzfqg zza2 = ((zzfqi) task.getResult()).zza(((zzasd) this.zza.zzbr()).zzaV());
        zza2.zza(i);
        zza2.zzc();
        return Boolean.TRUE;
    }
}
