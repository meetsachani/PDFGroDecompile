package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppGroupCreationContent implements ShareModel {
    @NotNull
    public static final Parcelable.Creator<AppGroupCreationContent> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final AppGroupPrivacy appGroupPrivacy;
    @Nullable
    private final String description;
    @Nullable
    private final String name;

    public enum AppGroupPrivacy {
        Open,
        Closed
    }

    public static final class Builder implements ShareModelBuilder<AppGroupCreationContent, Builder> {
        @Nullable
        private AppGroupPrivacy appGroupPrivacy;
        @Nullable
        private String description;
        @Nullable
        private String name;

        @Nullable
        public final AppGroupPrivacy getAppGroupPrivacy$facebook_common_release() {
            return this.appGroupPrivacy;
        }

        @Nullable
        public final String getDescription$facebook_common_release() {
            return this.description;
        }

        @Nullable
        public final String getName$facebook_common_release() {
            return this.name;
        }

        @NotNull
        public final Builder setAppGroupPrivacy(@Nullable AppGroupPrivacy appGroupPrivacy2) {
            this.appGroupPrivacy = appGroupPrivacy2;
            return this;
        }

        public final void setAppGroupPrivacy$facebook_common_release(@Nullable AppGroupPrivacy appGroupPrivacy2) {
            this.appGroupPrivacy = appGroupPrivacy2;
        }

        @NotNull
        public final Builder setDescription(@Nullable String str) {
            this.description = str;
            return this;
        }

        public final void setDescription$facebook_common_release(@Nullable String str) {
            this.description = str;
        }

        @NotNull
        public final Builder setName(@Nullable String str) {
            this.name = str;
            return this;
        }

        public final void setName$facebook_common_release(@Nullable String str) {
            this.name = str;
        }

        @NotNull
        public AppGroupCreationContent build() {
            return new AppGroupCreationContent(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable AppGroupCreationContent appGroupCreationContent) {
            if (appGroupCreationContent == null) {
                return this;
            }
            return setName(appGroupCreationContent.getName()).setDescription(appGroupCreationContent.getDescription()).setAppGroupPrivacy(appGroupCreationContent.getAppGroupPrivacy());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public AppGroupCreationContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.name = builder.getName$facebook_common_release();
        this.description = builder.getDescription$facebook_common_release();
        this.appGroupPrivacy = builder.getAppGroupPrivacy$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final AppGroupPrivacy getAppGroupPrivacy() {
        return this.appGroupPrivacy;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeString(this.name);
        parcel.writeString(this.description);
        parcel.writeSerializable(this.appGroupPrivacy);
    }

    public AppGroupCreationContent(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.name = parcel.readString();
        this.description = parcel.readString();
        this.appGroupPrivacy = (AppGroupPrivacy) parcel.readSerializable();
    }
}
