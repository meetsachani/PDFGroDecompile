package com.facebook.gamingservices;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.gamingservices.internal.DateFormatter;
import com.facebook.share.model.ShareModel;
import com.facebook.share.model.ShareModelBuilder;
import com.google.gson.annotations.SerializedName;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Tournament implements ShareModel {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR((C8263OyIbF7L6XB) null);
    @SerializedName("tournament_end_time")
    @Nullable
    public String endTime;
    @SerializedName("id")
    @NotNull
    public final String identifier;
    @SerializedName("tournament_payload")
    @Nullable
    public final String payload;
    @SerializedName("tournament_title")
    @Nullable
    public final String title;

    public static final class Builder implements ShareModelBuilder<Tournament, Builder> {
        @Nullable
        private String endTime;
        @Nullable
        private ZonedDateTime expiration;
        @NotNull
        private String identifier;
        @Nullable
        private String payload;
        @Nullable
        private String title;

        public Builder(@NotNull String str, @Nullable ZonedDateTime zonedDateTime, @Nullable String str2, @Nullable String str3) {
            C8255OooO0o0.OooOOO0(str, "identifier");
            this.identifier = str;
            this.expiration = zonedDateTime;
            this.title = str2;
            this.payload = str3;
        }

        public static /* synthetic */ Builder copy$default(Builder builder, String str, ZonedDateTime zonedDateTime, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = builder.identifier;
            }
            if ((i & 2) != 0) {
                zonedDateTime = builder.expiration;
            }
            if ((i & 4) != 0) {
                str2 = builder.title;
            }
            if ((i & 8) != 0) {
                str3 = builder.payload;
            }
            return builder.copy(str, zonedDateTime, str2, str3);
        }

        @NotNull
        public final String component1() {
            return this.identifier;
        }

        @Nullable
        public final ZonedDateTime component2() {
            return this.expiration;
        }

        @Nullable
        public final String component3() {
            return this.title;
        }

        @Nullable
        public final String component4() {
            return this.payload;
        }

        @NotNull
        public final Builder copy(@NotNull String str, @Nullable ZonedDateTime zonedDateTime, @Nullable String str2, @Nullable String str3) {
            C8255OooO0o0.OooOOO0(str, "identifier");
            return new Builder(str, zonedDateTime, str2, str3);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) obj;
            return C8255OooO0o0.OooO0o(this.identifier, builder.identifier) && C8255OooO0o0.OooO0o(this.expiration, builder.expiration) && C8255OooO0o0.OooO0o(this.title, builder.title) && C8255OooO0o0.OooO0o(this.payload, builder.payload);
        }

        @NotNull
        public final Builder expiration(@Nullable ZonedDateTime zonedDateTime) {
            this.expiration = zonedDateTime;
            if (zonedDateTime != null) {
                this.endTime = zonedDateTime.format(DateTimeFormatter.ISO_DATE_TIME);
            }
            return this;
        }

        @Nullable
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final ZonedDateTime getExpiration() {
            return this.expiration;
        }

        @NotNull
        public final String getIdentifier() {
            return this.identifier;
        }

        @Nullable
        public final String getPayload() {
            return this.payload;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int hashCode = this.identifier.hashCode() * 31;
            ZonedDateTime zonedDateTime = this.expiration;
            int i = 0;
            int hashCode2 = (hashCode + (zonedDateTime == null ? 0 : zonedDateTime.hashCode())) * 31;
            String str = this.title;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.payload;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode3 + i;
        }

        @NotNull
        public final Builder identifier(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "identifier");
            this.identifier = str;
            return this;
        }

        @NotNull
        public final Builder payload(@Nullable String str) {
            this.payload = str;
            return this;
        }

        public final void setEndTime(@Nullable String str) {
            this.endTime = str;
        }

        public final void setExpiration(@Nullable ZonedDateTime zonedDateTime) {
            this.expiration = zonedDateTime;
        }

        public final void setIdentifier(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.identifier = str;
        }

        public final void setPayload(@Nullable String str) {
            this.payload = str;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final Builder title(@Nullable String str) {
            this.title = str;
            return this;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Builder(identifier=");
            sb.append(this.identifier);
            sb.append(", expiration=");
            sb.append(this.expiration);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", payload=");
            return OooOOO0.OooO0OO(sb, this.payload, ')');
        }

        @NotNull
        public Tournament build() {
            return new Tournament(this.identifier, this.endTime, this.title, this.payload);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            r3 = identifier(r3.identifier).expiration(r3.getExpiration()).title(r3.title).payload(r3.payload);
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.facebook.gamingservices.Tournament.Builder readFrom(@org.jetbrains.annotations.Nullable com.facebook.gamingservices.Tournament r3) {
            /*
                r2 = this;
                if (r3 == 0) goto L_0x001e
                java.lang.String r0 = r3.identifier
                com.facebook.gamingservices.Tournament$Builder r0 = r2.identifier(r0)
                java.time.ZonedDateTime r1 = r3.getExpiration()
                com.facebook.gamingservices.Tournament$Builder r0 = r0.expiration(r1)
                java.lang.String r1 = r3.title
                com.facebook.gamingservices.Tournament$Builder r0 = r0.title(r1)
                java.lang.String r3 = r3.payload
                com.facebook.gamingservices.Tournament$Builder r3 = r0.payload(r3)
                if (r3 != 0) goto L_0x001f
            L_0x001e:
                r3 = r2
            L_0x001f:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.gamingservices.Tournament.Builder.readFrom(com.facebook.gamingservices.Tournament):com.facebook.gamingservices.Tournament$Builder");
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Builder(String str, ZonedDateTime zonedDateTime, String str2, String str3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(str, (i & 2) != 0 ? null : zonedDateTime, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
        }
    }

    public static final class CREATOR implements Parcelable.Creator<Tournament> {
        public CREATOR(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public Tournament createFromParcel(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return new Tournament(parcel);
        }

        @NotNull
        public Tournament[] newArray(int i) {
            return new Tournament[i];
        }
    }

    public Tournament(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.identifier = str;
        this.endTime = str2;
        this.title = str3;
        this.payload = str4;
        HISPj7KHQ7(str2 != null ? DateFormatter.INSTANCE.format$facebook_gamingservices_release(str2) : null);
    }

    public final void HISPj7KHQ7(ZonedDateTime zonedDateTime) {
        if (zonedDateTime != null) {
            this.endTime = zonedDateTime.format(DateTimeFormatter.ISO_DATE_TIME);
            HISPj7KHQ7(zonedDateTime);
        }
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final ZonedDateTime getExpiration() {
        String str = this.endTime;
        if (str != null) {
            return DateFormatter.INSTANCE.format$facebook_gamingservices_release(str);
        }
        return null;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeString(this.identifier);
        parcel.writeString(this.endTime);
        parcel.writeString(this.title);
        parcel.writeString(this.payload);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Tournament(@NotNull Parcel parcel) {
        this(parcel.toString(), parcel.toString(), parcel.toString(), parcel.toString());
        C8255OooO0o0.OooOOO0(parcel, "parcel");
    }
}
