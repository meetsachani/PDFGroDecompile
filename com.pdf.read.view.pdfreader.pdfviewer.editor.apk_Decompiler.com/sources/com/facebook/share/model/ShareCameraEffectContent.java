package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.CameraEffectArguments;
import com.facebook.share.model.CameraEffectTextures;
import com.facebook.share.model.ShareContent;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareCameraEffectContent extends ShareContent<ShareCameraEffectContent, Builder> {
    @NotNull
    public static final Parcelable.Creator<ShareCameraEffectContent> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private CameraEffectArguments arguments;
    @Nullable
    private String effectId;
    @Nullable
    private CameraEffectTextures textures;

    public static final class Builder extends ShareContent.Builder<ShareCameraEffectContent, Builder> {
        @Nullable
        private CameraEffectArguments arguments;
        @Nullable
        private String effectId;
        @Nullable
        private CameraEffectTextures textures;

        @Nullable
        public final CameraEffectArguments getArguments$facebook_common_release() {
            return this.arguments;
        }

        @Nullable
        public final String getEffectId$facebook_common_release() {
            return this.effectId;
        }

        @Nullable
        public final CameraEffectTextures getTextures$facebook_common_release() {
            return this.textures;
        }

        @NotNull
        public final Builder setArguments(@Nullable CameraEffectArguments cameraEffectArguments) {
            this.arguments = cameraEffectArguments;
            return this;
        }

        public final void setArguments$facebook_common_release(@Nullable CameraEffectArguments cameraEffectArguments) {
            this.arguments = cameraEffectArguments;
        }

        @NotNull
        public final Builder setEffectId(@Nullable String str) {
            this.effectId = str;
            return this;
        }

        public final void setEffectId$facebook_common_release(@Nullable String str) {
            this.effectId = str;
        }

        @NotNull
        public final Builder setTextures(@Nullable CameraEffectTextures cameraEffectTextures) {
            this.textures = cameraEffectTextures;
            return this;
        }

        public final void setTextures$facebook_common_release(@Nullable CameraEffectTextures cameraEffectTextures) {
            this.textures = cameraEffectTextures;
        }

        @NotNull
        public ShareCameraEffectContent build() {
            return new ShareCameraEffectContent(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable ShareCameraEffectContent shareCameraEffectContent) {
            if (shareCameraEffectContent == null) {
                return this;
            }
            return ((Builder) super.readFrom(shareCameraEffectContent)).setEffectId(shareCameraEffectContent.getEffectId()).setArguments(shareCameraEffectContent.getArguments()).setTextures(shareCameraEffectContent.getTextures());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public ShareCameraEffectContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        super((ShareContent.Builder) builder);
        this.effectId = builder.getEffectId$facebook_common_release();
        this.arguments = builder.getArguments$facebook_common_release();
        this.textures = builder.getTextures$facebook_common_release();
    }

    @Nullable
    public final CameraEffectArguments getArguments() {
        return this.arguments;
    }

    @Nullable
    public final String getEffectId() {
        return this.effectId;
    }

    @Nullable
    public final CameraEffectTextures getTextures() {
        return this.textures;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.effectId);
        parcel.writeParcelable(this.arguments, 0);
        parcel.writeParcelable(this.textures, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareCameraEffectContent(@NotNull Parcel parcel) {
        super(parcel);
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.effectId = parcel.readString();
        this.arguments = new CameraEffectArguments.Builder().readFrom(parcel).build();
        this.textures = new CameraEffectTextures.Builder().readFrom(parcel).build();
    }
}
