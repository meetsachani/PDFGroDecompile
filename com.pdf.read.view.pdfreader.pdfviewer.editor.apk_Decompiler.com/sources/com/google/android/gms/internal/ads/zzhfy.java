package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

public abstract class zzhfy implements zzarq {
    private static final zzhgj zzg = zzhgj.zzb(zzhfy.class);
    protected final String zza;
    boolean zzb;
    boolean zzc;
    long zzd;
    long zze = -1;
    zzhgd zzf;
    private ByteBuffer zzh;

    public zzhfy(String str) {
        this.zza = str;
        this.zzc = true;
        this.zzb = true;
    }

    private final synchronized void zzc() {
        try {
            if (!this.zzc) {
                zzhgj zzhgj = zzg;
                String str = this.zza;
                zzhgj.zza(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
                this.zzh = this.zzf.zzd(this.zzd, this.zze);
                this.zzc = true;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String zza() {
        return this.zza;
    }

    public final void zzb(zzhgd zzhgd, ByteBuffer byteBuffer, long j, zzarn zzarn) throws IOException {
        this.zzd = zzhgd.zzb();
        byteBuffer.remaining();
        this.zze = j;
        this.zzf = zzhgd;
        zzhgd.zze(zzhgd.zzb() + j);
        this.zzc = false;
        this.zzb = false;
        zzf();
    }

    public abstract void zze(ByteBuffer byteBuffer);

    public final synchronized void zzf() {
        try {
            zzc();
            zzhgj zzhgj = zzg;
            String str = this.zza;
            zzhgj.zza(str.length() != 0 ? "parsing details of ".concat(str) : new String("parsing details of "));
            ByteBuffer byteBuffer = this.zzh;
            if (byteBuffer != null) {
                this.zzb = true;
                byteBuffer.rewind();
                zze(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.zzh = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
