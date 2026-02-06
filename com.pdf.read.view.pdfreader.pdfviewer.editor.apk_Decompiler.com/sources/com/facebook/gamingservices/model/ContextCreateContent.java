package com.facebook.gamingservices.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import com.facebook.share.model.ShareModelBuilder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ContextCreateContent implements ShareModel {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR((C8263OyIbF7L6XB) null);
    @Nullable
    private final String suggestedPlayerID;

    public static final class Builder implements ShareModelBuilder<ContextCreateContent, Builder> {
        @Nullable
        private String suggestedPlayerID;

        @Nullable
        public final String getSuggestedPlayerID$facebook_gamingservices_release() {
            return this.suggestedPlayerID;
        }

        @NotNull
        public final Builder setSuggestedPlayerID(@Nullable String str) {
            this.suggestedPlayerID = str;
            return this;
        }

        public final void setSuggestedPlayerID$facebook_gamingservices_release(@Nullable String str) {
            this.suggestedPlayerID = str;
        }

        @NotNull
        public ContextCreateContent build() {
            return new ContextCreateContent(this, (C8263OyIbF7L6XB) null);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            r1 = setSuggestedPlayerID(r1.getSuggestedPlayerID());
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.facebook.gamingservices.model.ContextCreateContent.Builder readFrom(@org.jetbrains.annotations.Nullable com.facebook.gamingservices.model.ContextCreateContent r1) {
            /*
                r0 = this;
                if (r1 == 0) goto L_0x000c
                java.lang.String r1 = r1.getSuggestedPlayerID()
                com.facebook.gamingservices.model.ContextCreateContent$Builder r1 = r0.setSuggestedPlayerID(r1)
                if (r1 != 0) goto L_0x000d
            L_0x000c:
                r1 = r0
            L_0x000d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.gamingservices.model.ContextCreateContent.Builder.readFrom(com.facebook.gamingservices.model.ContextCreateContent):com.facebook.gamingservices.model.ContextCreateContent$Builder");
        }

        @NotNull
        public final Builder readFrom(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((ContextCreateContent) parcel.readParcelable(ContextCreateContent.class.getClassLoader()));
        }
    }

    public static final class CREATOR implements Parcelable.Creator<ContextCreateContent> {
        public CREATOR(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public ContextCreateContent createFromParcel(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return new ContextCreateContent(parcel);
        }

        @NotNull
        public ContextCreateContent[] newArray(int i) {
            return new ContextCreateContent[i];
        }
    }

    public ContextCreateContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.suggestedPlayerID = builder.getSuggestedPlayerID$facebook_gamingservices_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getSuggestedPlayerID() {
        return this.suggestedPlayerID;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeString(this.suggestedPlayerID);
    }

    public ContextCreateContent(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.suggestedPlayerID = parcel.readString();
    }
}
