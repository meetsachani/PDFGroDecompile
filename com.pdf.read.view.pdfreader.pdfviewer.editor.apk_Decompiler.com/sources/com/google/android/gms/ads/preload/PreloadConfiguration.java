package com.google.android.gms.ads.preload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;

public class PreloadConfiguration {
    private final String zza;
    @Deprecated
    @Nullable
    private final AdFormat zzb;
    private final AdRequest zzc;
    private final int zzd;

    public static class Builder {
        /* access modifiers changed from: private */
        public final String zza;
        /* access modifiers changed from: private */
        public AdFormat zzb;
        /* access modifiers changed from: private */
        public AdRequest zzc = new AdRequest.Builder().build();
        /* access modifiers changed from: private */
        public int zzd;

        public Builder(@NonNull String str) {
            this.zza = str;
        }

        @NonNull
        public PreloadConfiguration build() {
            return new PreloadConfiguration(this, (zzc) null);
        }

        @NonNull
        public Builder setAdRequest(@NonNull AdRequest adRequest) {
            this.zzc = adRequest;
            return this;
        }

        @NonNull
        public Builder setBufferSize(int i) {
            this.zzd = i;
            return this;
        }

        @Deprecated
        public Builder(@NonNull String str, @NonNull AdFormat adFormat) {
            this.zza = str;
            this.zzb = adFormat;
        }
    }

    public /* synthetic */ PreloadConfiguration(Builder builder, zzc zzc2) {
        this.zza = builder.zza;
        this.zzb = builder.zzb;
        this.zzc = builder.zzc;
        this.zzd = builder.zzd;
    }

    @NonNull
    @Deprecated
    public AdFormat getAdFormat() {
        AdFormat adFormat = this.zzb;
        return adFormat == null ? AdFormat.INTERSTITIAL : adFormat;
    }

    @NonNull
    public AdRequest getAdRequest() {
        return this.zzc;
    }

    @NonNull
    public String getAdUnitId() {
        return this.zza;
    }

    public int getBufferSize() {
        return this.zzd;
    }
}
