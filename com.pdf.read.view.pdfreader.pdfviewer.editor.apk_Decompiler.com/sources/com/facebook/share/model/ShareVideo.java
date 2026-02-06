package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareMedia;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareVideo extends ShareMedia<ShareVideo, Builder> {
    @NotNull
    public static final Parcelable.Creator<ShareVideo> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final Uri localUrl;
    @NotNull
    private final ShareMedia.Type mediaType = ShareMedia.Type.VIDEO;

    public static final class Builder extends ShareMedia.Builder<ShareVideo, Builder> {
        @Nullable
        private Uri localUrl;

        @Nullable
        public final Uri getLocalUrl$facebook_common_release() {
            return this.localUrl;
        }

        @NotNull
        public final Builder readFrom$facebook_common_release(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((ShareVideo) parcel.readParcelable(ShareVideo.class.getClassLoader()));
        }

        @NotNull
        public final Builder setLocalUrl(@Nullable Uri uri) {
            this.localUrl = uri;
            return this;
        }

        public final void setLocalUrl$facebook_common_release(@Nullable Uri uri) {
            this.localUrl = uri;
        }

        @NotNull
        public ShareVideo build() {
            return new ShareVideo(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable ShareVideo shareVideo) {
            return shareVideo == null ? this : setLocalUrl(shareVideo.getLocalUrl());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public ShareVideo(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        super((ShareMedia.Builder) builder);
        this.localUrl = builder.getLocalUrl$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Uri getLocalUrl() {
        return this.localUrl;
    }

    @NotNull
    public ShareMedia.Type getMediaType() {
        return this.mediaType;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.localUrl, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareVideo(@NotNull Parcel parcel) {
        super(parcel);
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.localUrl = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
