package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareHashtag implements ShareModel {
    @NotNull
    public static final Parcelable.Creator<ShareHashtag> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final String hashtag;

    public static final class Builder implements ShareModelBuilder<ShareHashtag, Builder> {
        @Nullable
        private String hashtag;

        @Nullable
        public final String getHashtag() {
            return this.hashtag;
        }

        @NotNull
        public final Builder readFrom$facebook_common_release(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((ShareHashtag) parcel.readParcelable(ShareHashtag.class.getClassLoader()));
        }

        @NotNull
        public final Builder setHashtag(@Nullable String str) {
            this.hashtag = str;
            return this;
        }

        @NotNull
        public ShareHashtag build() {
            return new ShareHashtag(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable ShareHashtag shareHashtag) {
            return shareHashtag == null ? this : setHashtag(shareHashtag.getHashtag());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public ShareHashtag(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.hashtag = builder.getHashtag();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getHashtag() {
        return this.hashtag;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeString(this.hashtag);
    }

    public ShareHashtag(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.hashtag = parcel.readString();
    }
}
