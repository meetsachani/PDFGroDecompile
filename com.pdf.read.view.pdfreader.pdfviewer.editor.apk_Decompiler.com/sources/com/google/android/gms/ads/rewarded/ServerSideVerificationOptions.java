package com.google.android.gms.ads.rewarded;

import androidx.annotation.NonNull;

public class ServerSideVerificationOptions {
    private final String zza;
    private final String zzb;

    public static final class Builder {
        /* access modifiers changed from: private */
        public String zza = "";
        /* access modifiers changed from: private */
        public String zzb = "";

        @NonNull
        public ServerSideVerificationOptions build() {
            return new ServerSideVerificationOptions(this, (zzd) null);
        }

        @NonNull
        public Builder setCustomData(@NonNull String str) {
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setUserId(@NonNull String str) {
            this.zza = str;
            return this;
        }
    }

    public /* synthetic */ ServerSideVerificationOptions(Builder builder, zzd zzd) {
        this.zza = builder.zza;
        this.zzb = builder.zzb;
    }

    @NonNull
    public String getCustomData() {
        return this.zzb;
    }

    @NonNull
    public String getUserId() {
        return this.zza;
    }
}
