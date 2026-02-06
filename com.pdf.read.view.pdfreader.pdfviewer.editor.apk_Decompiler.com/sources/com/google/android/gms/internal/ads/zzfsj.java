package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfsj {
    public static C5537OooOoOO zza(Task task, CancellationTokenSource cancellationTokenSource) {
        zzfsi zzfsi = new zzfsi(task, (Runnable) null);
        task.addOnCompleteListener(zzgef.zzc(), new zzfsh(zzfsi));
        return zzfsi;
    }
}
