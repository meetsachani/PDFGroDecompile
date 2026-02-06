package com.google.android.gms.ads.admanager;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AbstractAdRequestBuilder;
import com.google.android.gms.ads.AdRequest;

public final class AdManagerAdRequest extends AdRequest {

    public static final class Builder extends AbstractAdRequestBuilder<Builder> {
        @NonNull
        public Builder addCategoryExclusion(@NonNull String str) {
            this.zza.zzo(str);
            return this;
        }

        @NonNull
        public AdManagerAdRequest build() {
            return new AdManagerAdRequest(this, (zza) null);
        }

        @NonNull
        public Builder setPublisherProvidedId(@NonNull String str) {
            this.zza.zzC(str);
            return this;
        }

        @NonNull
        public Builder self() {
            return this;
        }
    }

    public /* synthetic */ AdManagerAdRequest(Builder builder, zza zza) {
        super(builder);
    }

    @NonNull
    public Bundle getCustomTargeting() {
        return this.zza.zzf();
    }

    @NonNull
    public String getPublisherProvidedId() {
        return this.zza.zzk();
    }
}
