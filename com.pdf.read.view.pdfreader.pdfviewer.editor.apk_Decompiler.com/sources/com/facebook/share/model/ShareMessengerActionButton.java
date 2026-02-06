package com.facebook.share.model;

import android.os.Parcel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ShareMessengerActionButton implements ShareModel {
    @Nullable
    private final String title;

    public static abstract class Builder<M extends ShareMessengerActionButton, B extends Builder<M, B>> implements ShareModelBuilder<M, B> {
        @Nullable
        private String title;

        @Nullable
        public final String getTitle$facebook_common_release() {
            return this.title;
        }

        @NotNull
        public final B setTitle(@Nullable String str) {
            this.title = str;
            return this;
        }

        public final void setTitle$facebook_common_release(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public B readFrom(@Nullable M m) {
            return m == null ? this : setTitle(m.getTitle());
        }
    }

    public ShareMessengerActionButton(Builder builder) {
        C8255OooO0o0.OooOOO0(builder, "builder");
        this.title = builder.getTitle$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeString(this.title);
    }

    public ShareMessengerActionButton(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.title = parcel.readString();
    }
}
