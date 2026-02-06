package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CameraEffectArguments implements ShareModel {
    @NotNull
    public static final Parcelable.Creator<CameraEffectArguments> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @Nullable
    public final Bundle params;

    public static final class Builder implements ShareModelBuilder<CameraEffectArguments, Builder> {
        @NotNull
        private final Bundle params = new Bundle();

        @NotNull
        public final Bundle getParams$facebook_common_release() {
            return this.params;
        }

        @NotNull
        public final Builder putArgument(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(str2, "value");
            this.params.putString(str, str2);
            return this;
        }

        @NotNull
        public CameraEffectArguments build() {
            return new CameraEffectArguments(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final Builder putArgument(@NotNull String str, @NotNull String[] strArr) {
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(strArr, "arrayValue");
            this.params.putStringArray(str, strArr);
            return this;
        }

        @NotNull
        public Builder readFrom(@Nullable CameraEffectArguments cameraEffectArguments) {
            if (cameraEffectArguments != null) {
                this.params.putAll(cameraEffectArguments.params);
            }
            return this;
        }

        @NotNull
        public final Builder readFrom(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((CameraEffectArguments) parcel.readParcelable(CameraEffectArguments.class.getClassLoader()));
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public CameraEffectArguments(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.params = builder.getParams$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Object get(@Nullable String str) {
        Bundle bundle = this.params;
        if (bundle != null) {
            return bundle.get(str);
        }
        return null;
    }

    @Nullable
    public final String getString(@Nullable String str) {
        Bundle bundle = this.params;
        if (bundle != null) {
            return bundle.getString(str);
        }
        return null;
    }

    @Nullable
    public final String[] getStringArray(@Nullable String str) {
        Bundle bundle = this.params;
        if (bundle != null) {
            return bundle.getStringArray(str);
        }
        return null;
    }

    @NotNull
    public final Set<String> keySet() {
        Bundle bundle = this.params;
        Set<String> keySet = bundle != null ? bundle.keySet() : null;
        return keySet == null ? EmptySet.INSTANCE : keySet;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeBundle(this.params);
    }

    public CameraEffectArguments(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.params = parcel.readBundle(CameraEffectArguments.class.getClassLoader());
    }
}
