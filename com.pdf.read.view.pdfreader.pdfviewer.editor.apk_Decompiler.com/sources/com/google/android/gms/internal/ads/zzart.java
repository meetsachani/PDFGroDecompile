package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import java.nio.ByteBuffer;
import java.util.Date;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzart extends zzhga {
    private Date zzg;
    private Date zzh;
    private long zzi;
    private long zzj;
    private double zzk = 1.0d;
    private float zzl = 1.0f;
    private zzhgk zzm = zzhgk.zza;
    private long zzn;

    public zzart() {
        super("mvhd");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        sb.append(this.zzg);
        sb.append(";modificationTime=");
        sb.append(this.zzh);
        sb.append(";timescale=");
        sb.append(this.zzi);
        sb.append(";duration=");
        sb.append(this.zzj);
        sb.append(";rate=");
        sb.append(this.zzk);
        sb.append(";volume=");
        sb.append(this.zzl);
        sb.append(";matrix=");
        sb.append(this.zzm);
        sb.append(";nextTrackId=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.zzn, d9.i.e);
    }

    public final long zzc() {
        return this.zzj;
    }

    public final long zzd() {
        return this.zzi;
    }

    public final void zze(ByteBuffer byteBuffer) {
        zzh(byteBuffer);
        if (zzg() == 1) {
            this.zzg = zzhgf.zza(zzarp.zzf(byteBuffer));
            this.zzh = zzhgf.zza(zzarp.zzf(byteBuffer));
            this.zzi = zzarp.zze(byteBuffer);
            this.zzj = zzarp.zzf(byteBuffer);
        } else {
            this.zzg = zzhgf.zza(zzarp.zze(byteBuffer));
            this.zzh = zzhgf.zza(zzarp.zze(byteBuffer));
            this.zzi = zzarp.zze(byteBuffer);
            this.zzj = zzarp.zze(byteBuffer);
        }
        this.zzk = zzarp.zzb(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.zzl = ((float) ((short) ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((short) (65280 & (bArr[0] << 8)))))) / 256.0f;
        zzarp.zzd(byteBuffer);
        zzarp.zze(byteBuffer);
        zzarp.zze(byteBuffer);
        double zzb = zzarp.zzb(byteBuffer);
        double zzb2 = zzarp.zzb(byteBuffer);
        double zza = zzarp.zza(byteBuffer);
        this.zzm = new zzhgk(zzb, zzb2, zzarp.zzb(byteBuffer), zzarp.zzb(byteBuffer), zza, zzarp.zza(byteBuffer), zzarp.zza(byteBuffer), zzarp.zzb(byteBuffer), zzarp.zzb(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.zzn = zzarp.zze(byteBuffer);
    }
}
