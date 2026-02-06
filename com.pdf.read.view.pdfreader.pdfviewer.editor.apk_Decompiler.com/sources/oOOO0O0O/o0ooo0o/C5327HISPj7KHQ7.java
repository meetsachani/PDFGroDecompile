package oOOO0O0O.o0Ooo0O;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Ooo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5327HISPj7KHQ7 {
    @NonNull
    private final String zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    @Nullable
    private final Integer zze;
    private final int zzf;
    private final long zzg;
    private final long zzh;
    private final long zzi;
    private final long zzj;
    @Nullable
    private final PendingIntent zzk;
    @Nullable
    private final PendingIntent zzl;
    @Nullable
    private final PendingIntent zzm;
    @Nullable
    private final PendingIntent zzn;
    private final Map zzo;
    private boolean zzp = false;

    public C5327HISPj7KHQ7(String str, int i, int i2, int i3, Integer num, int i4, long j, long j2, long j3, long j4, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, HashMap hashMap) {
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = num;
        this.zzf = i4;
        this.zzg = j;
        this.zzh = j2;
        this.zzi = j3;
        this.zzj = j4;
        this.zzk = pendingIntent;
        this.zzl = pendingIntent2;
        this.zzm = pendingIntent3;
        this.zzn = pendingIntent4;
        this.zzo = hashMap;
    }

    public final void BsUTWEAMAI() {
        this.zzp = true;
    }

    public final PendingIntent DxDJysLV5r(C5340OooOOO oooOOO) {
        if (oooOOO.Wja3o2vx62() == 0) {
            PendingIntent pendingIntent = this.zzl;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (!oooOOO.HISPj7KHQ7() || this.zzi > this.zzj) {
                return null;
            }
            return this.zzn;
        }
        if (oooOOO.Wja3o2vx62() == 1) {
            PendingIntent pendingIntent2 = this.zzk;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (oooOOO.HISPj7KHQ7() && this.zzi <= this.zzj) {
                return this.zzm;
            }
        }
        return null;
    }

    public final int HISPj7KHQ7() {
        return this.zzb;
    }

    public final boolean R7N8DF4OVS() {
        return this.zzp;
    }

    public final int Wja3o2vx62() {
        return this.zzd;
    }

    public final int eyd3OXAZgV() {
        return this.zzc;
    }
}
