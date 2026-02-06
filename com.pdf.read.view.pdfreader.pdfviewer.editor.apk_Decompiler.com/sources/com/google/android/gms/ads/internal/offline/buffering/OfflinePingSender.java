package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzbpm;
import com.google.android.gms.internal.ads.zzbtj;
import oOOO0O0O.o00o0Oo0.C2824OooO0O0;
import oOOO0O0O.o00o0Oo0.C2828OooO0o0;

@KeepForSdk
public class OfflinePingSender extends Worker {
    private final zzbtj zza;

    public OfflinePingSender(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.zza = zzbb.zza().zzo(context, new zzbpm());
    }

    @NonNull
    public final C2828OooO0o0 doWork() {
        try {
            this.zza.zzh();
            return C2828OooO0o0.HISPj7KHQ7();
        } catch (RemoteException unused) {
            return new C2824OooO0O0();
        }
    }
}
