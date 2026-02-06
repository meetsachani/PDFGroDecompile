package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.ShareVideo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareVideoContent extends ShareContent<ShareVideoContent, Builder> implements ShareModel {
    @NotNull
    public static final Parcelable.Creator<ShareVideoContent> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final String contentDescription;
    @Nullable
    private final String contentTitle;
    @Nullable
    private final SharePhoto previewPhoto;
    @Nullable
    private final ShareVideo video;

    public static final class Builder extends ShareContent.Builder<ShareVideoContent, Builder> {
        @Nullable
        private String contentDescription;
        @Nullable
        private String contentTitle;
        @Nullable
        private SharePhoto previewPhoto;
        @Nullable
        private ShareVideo video;

        @Nullable
        public final String getContentDescription$facebook_common_release() {
            return this.contentDescription;
        }

        @Nullable
        public final String getContentTitle$facebook_common_release() {
            return this.contentTitle;
        }

        @Nullable
        public final SharePhoto getPreviewPhoto$facebook_common_release() {
            return this.previewPhoto;
        }

        @Nullable
        public final ShareVideo getVideo$facebook_common_release() {
            return this.video;
        }

        @NotNull
        public final Builder setContentDescription(@Nullable String str) {
            this.contentDescription = str;
            return this;
        }

        public final void setContentDescription$facebook_common_release(@Nullable String str) {
            this.contentDescription = str;
        }

        @NotNull
        public final Builder setContentTitle(@Nullable String str) {
            this.contentTitle = str;
            return this;
        }

        public final void setContentTitle$facebook_common_release(@Nullable String str) {
            this.contentTitle = str;
        }

        @NotNull
        public final Builder setPreviewPhoto(@Nullable SharePhoto sharePhoto) {
            this.previewPhoto = sharePhoto != null ? new SharePhoto.Builder().readFrom(sharePhoto).build() : null;
            return this;
        }

        public final void setPreviewPhoto$facebook_common_release(@Nullable SharePhoto sharePhoto) {
            this.previewPhoto = sharePhoto;
        }

        @NotNull
        public final Builder setVideo(@Nullable ShareVideo shareVideo) {
            if (shareVideo == null) {
                return this;
            }
            this.video = new ShareVideo.Builder().readFrom(shareVideo).build();
            return this;
        }

        public final void setVideo$facebook_common_release(@Nullable ShareVideo shareVideo) {
            this.video = shareVideo;
        }

        @NotNull
        public ShareVideoContent build() {
            return new ShareVideoContent(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable ShareVideoContent shareVideoContent) {
            if (shareVideoContent == null) {
                return this;
            }
            return ((Builder) super.readFrom(shareVideoContent)).setContentDescription(shareVideoContent.getContentDescription()).setContentTitle(shareVideoContent.getContentTitle()).setPreviewPhoto(shareVideoContent.getPreviewPhoto()).setVideo(shareVideoContent.getVideo());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public ShareVideoContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        super((ShareContent.Builder) builder);
        this.contentDescription = builder.getContentDescription$facebook_common_release();
        this.contentTitle = builder.getContentTitle$facebook_common_release();
        this.previewPhoto = builder.getPreviewPhoto$facebook_common_release();
        this.video = builder.getVideo$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Nullable
    public final String getContentTitle() {
        return this.contentTitle;
    }

    @Nullable
    public final SharePhoto getPreviewPhoto() {
        return this.previewPhoto;
    }

    @Nullable
    public final ShareVideo getVideo() {
        return this.video;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.contentDescription);
        parcel.writeString(this.contentTitle);
        parcel.writeParcelable(this.previewPhoto, 0);
        parcel.writeParcelable(this.video, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareVideoContent(@NotNull Parcel parcel) {
        super(parcel);
        SharePhoto sharePhoto;
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.contentDescription = parcel.readString();
        this.contentTitle = parcel.readString();
        SharePhoto.Builder readFrom$facebook_common_release = new SharePhoto.Builder().readFrom$facebook_common_release(parcel);
        if (readFrom$facebook_common_release.getImageUrl$facebook_common_release() == null && readFrom$facebook_common_release.getBitmap$facebook_common_release() == null) {
            sharePhoto = null;
        } else {
            sharePhoto = readFrom$facebook_common_release.build();
        }
        this.previewPhoto = sharePhoto;
        this.video = new ShareVideo.Builder().readFrom$facebook_common_release(parcel).build();
    }
}
