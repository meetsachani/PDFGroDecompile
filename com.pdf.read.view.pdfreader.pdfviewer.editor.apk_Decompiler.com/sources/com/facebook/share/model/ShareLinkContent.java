package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareLinkContent extends ShareContent<ShareLinkContent, Builder> {
    @NotNull
    public static final Parcelable.Creator<ShareLinkContent> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final String quote;

    public static final class Builder extends ShareContent.Builder<ShareLinkContent, Builder> {
        @Nullable
        private String quote;

        @Nullable
        public final String getQuote$facebook_common_release() {
            return this.quote;
        }

        @NotNull
        public final Builder setQuote(@Nullable String str) {
            this.quote = str;
            return this;
        }

        public final void setQuote$facebook_common_release(@Nullable String str) {
            this.quote = str;
        }

        @NotNull
        public ShareLinkContent build() {
            return new ShareLinkContent(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable ShareLinkContent shareLinkContent) {
            return shareLinkContent == null ? this : ((Builder) super.readFrom(shareLinkContent)).setQuote(shareLinkContent.getQuote());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public ShareLinkContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        super((ShareContent.Builder) builder);
        this.quote = builder.getQuote$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getQuote() {
        return this.quote;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.quote);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareLinkContent(@NotNull Parcel parcel) {
        super(parcel);
        C8255OooO0o0.OooOOO0(parcel, "source");
        this.quote = parcel.readString();
    }
}
