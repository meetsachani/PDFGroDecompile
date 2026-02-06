package com.google.android.gms.internal.ads;

import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public final class zzfrr extends zzfrf {
    private zzfwh<Integer> zza;
    private zzfwh<Integer> zzb;
    @Nullable
    private zzfrq zzc;
    @Nullable
    private HttpURLConnection zzd;

    public zzfrr(zzfwh<Integer> zzfwh, zzfwh<Integer> zzfwh2, @Nullable zzfrq zzfrq) {
        this.zza = zzfwh;
        this.zzb = zzfwh2;
        this.zzc = zzfrq;
    }

    public static /* synthetic */ Integer zzf() {
        return -1;
    }

    public static /* synthetic */ Integer zzg() {
        return -1;
    }

    public static void zzs(@Nullable HttpURLConnection httpURLConnection) {
        zzfrg.zza();
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public void close() {
        zzs(this.zzd);
    }

    public HttpURLConnection zzm() throws IOException {
        zzfrg.zzb(((Integer) this.zza.zza()).intValue(), ((Integer) this.zzb.zza()).intValue());
        zzfrq zzfrq = this.zzc;
        zzfrq.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) zzfrq.zza();
        this.zzd = httpURLConnection;
        return httpURLConnection;
    }

    public HttpURLConnection zzn(zzfrq zzfrq, int i, int i2) throws IOException {
        this.zza = new zzfrj(i);
        this.zzb = new zzfrk(i2);
        this.zzc = zzfrq;
        return zzm();
    }

    public HttpURLConnection zzo(@NonNull Network network, @NonNull URL url, int i, int i2) throws IOException {
        this.zza = new zzfrl(i);
        this.zzb = new zzfrm(i2);
        this.zzc = new zzfrn(network, url);
        return zzm();
    }

    public URLConnection zzr(@NonNull URL url, int i) throws IOException {
        this.zza = new zzfro(i);
        this.zzc = new zzfrp(url);
        return zzm();
    }

    public zzfrr() {
        this(new zzfrh(), new zzfri(), (zzfrq) null);
    }
}
