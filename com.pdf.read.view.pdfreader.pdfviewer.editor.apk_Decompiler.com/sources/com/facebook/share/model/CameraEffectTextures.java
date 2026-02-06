package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CameraEffectTextures implements ShareModel {
    @NotNull
    public static final Parcelable.Creator<CameraEffectTextures> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @Nullable
    public final Bundle textures;

    public static final class Builder implements ShareModelBuilder<CameraEffectTextures, Builder> {
        @NotNull
        private final Bundle textures = new Bundle();

        @NotNull
        public final Bundle getTextures$facebook_common_release() {
            return this.textures;
        }

        @NotNull
        public final Builder putTexture(@NotNull String str, @Nullable Bitmap bitmap) {
            C8255OooO0o0.OooOOO0(str, "key");
            if (str.length() > 0 && bitmap != null) {
                this.textures.putParcelable(str, bitmap);
            }
            return this;
        }

        @NotNull
        public CameraEffectTextures build() {
            return new CameraEffectTextures(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable CameraEffectTextures cameraEffectTextures) {
            if (cameraEffectTextures != null) {
                this.textures.putAll(cameraEffectTextures.textures);
            }
            return this;
        }

        @NotNull
        public final Builder putTexture(@NotNull String str, @Nullable Uri uri) {
            C8255OooO0o0.OooOOO0(str, "key");
            if (str.length() > 0 && uri != null) {
                this.textures.putParcelable(str, uri);
            }
            return this;
        }

        @NotNull
        public final Builder readFrom(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((CameraEffectTextures) parcel.readParcelable(CameraEffectTextures.class.getClassLoader()));
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public CameraEffectTextures(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.textures = builder.getTextures$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Object get(@Nullable String str) {
        Bundle bundle = this.textures;
        if (bundle != null) {
            return bundle.get(str);
        }
        return null;
    }

    @Nullable
    public final Bitmap getTextureBitmap(@Nullable String str) {
        Bundle bundle = this.textures;
        Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof Bitmap) {
            return (Bitmap) obj;
        }
        return null;
    }

    @Nullable
    public final Uri getTextureUri(@Nullable String str) {
        Bundle bundle = this.textures;
        Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof Uri) {
            return (Uri) obj;
        }
        return null;
    }

    @NotNull
    public final Set<String> keySet() {
        Bundle bundle = this.textures;
        Set<String> keySet = bundle != null ? bundle.keySet() : null;
        return keySet == null ? EmptySet.INSTANCE : keySet;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeBundle(this.textures);
    }

    public CameraEffectTextures(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.textures = parcel.readBundle(CameraEffectTextures.class.getClassLoader());
    }
}
