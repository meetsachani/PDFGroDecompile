package com.facebook.gamingservices.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import com.facebook.share.model.ShareModelBuilder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ContextSwitchContent implements ShareModel {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR((C8263OyIbF7L6XB) null);
    @Nullable
    private final String contextID;

    public static final class Builder implements ShareModelBuilder<ContextSwitchContent, Builder> {
        @Nullable
        private String contextID;

        @Nullable
        public final String getContextID$facebook_gamingservices_release() {
            return this.contextID;
        }

        @NotNull
        public final Builder setContextID(@Nullable String str) {
            this.contextID = str;
            return this;
        }

        public final void setContextID$facebook_gamingservices_release(@Nullable String str) {
            this.contextID = str;
        }

        @NotNull
        public ContextSwitchContent build() {
            return new ContextSwitchContent(this, (C8263OyIbF7L6XB) null);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            r1 = setContextID(r1.getContextID());
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.facebook.gamingservices.model.ContextSwitchContent.Builder readFrom(@org.jetbrains.annotations.Nullable com.facebook.gamingservices.model.ContextSwitchContent r1) {
            /*
                r0 = this;
                if (r1 == 0) goto L_0x000c
                java.lang.String r1 = r1.getContextID()
                com.facebook.gamingservices.model.ContextSwitchContent$Builder r1 = r0.setContextID(r1)
                if (r1 != 0) goto L_0x000d
            L_0x000c:
                r1 = r0
            L_0x000d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.gamingservices.model.ContextSwitchContent.Builder.readFrom(com.facebook.gamingservices.model.ContextSwitchContent):com.facebook.gamingservices.model.ContextSwitchContent$Builder");
        }

        @NotNull
        public final Builder readFrom(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((ContextSwitchContent) parcel.readParcelable(ContextSwitchContent.class.getClassLoader()));
        }
    }

    public static final class CREATOR implements Parcelable.Creator<ContextSwitchContent> {
        public CREATOR(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public ContextSwitchContent createFromParcel(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return new ContextSwitchContent(parcel);
        }

        @NotNull
        public ContextSwitchContent[] newArray(int i) {
            return new ContextSwitchContent[i];
        }
    }

    public ContextSwitchContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.contextID = builder.getContextID$facebook_gamingservices_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getContextID() {
        return this.contextID;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeString(this.contextID);
    }

    public ContextSwitchContent(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.contextID = parcel.readString();
    }
}
