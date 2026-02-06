package com.facebook.gamingservices;

import android.media.Image;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.internal.DateFormatter;
import com.facebook.gamingservices.internal.TournamentScoreType;
import com.facebook.gamingservices.internal.TournamentSortOrder;
import com.facebook.share.model.ShareModel;
import com.facebook.share.model.ShareModelBuilder;
import java.time.Instant;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TournamentConfig implements ShareModel {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR((C8263OyIbF7L6XB) null);
    @Nullable
    private final Instant endTime;
    @Nullable
    private final Image image;
    @Nullable
    private final String payload;
    @Nullable
    private final TournamentScoreType scoreType;
    @Nullable
    private final TournamentSortOrder sortOrder;
    @Nullable
    private final String title;

    public static final class Builder implements ShareModelBuilder<TournamentConfig, Builder> {
        @Nullable
        private Instant endTime;
        @Nullable
        private Image image;
        @Nullable
        private String payload;
        @Nullable
        private TournamentScoreType scoreType;
        @Nullable
        private TournamentSortOrder sortOrder;
        @Nullable
        private String title;

        @Nullable
        public final Instant getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final Image getImage() {
            return this.image;
        }

        @Nullable
        public final String getPayload() {
            return this.payload;
        }

        @Nullable
        public final TournamentScoreType getScoreType() {
            return this.scoreType;
        }

        @Nullable
        public final TournamentSortOrder getSortOrder() {
            return this.sortOrder;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final Builder readFrom$facebook_gamingservices_release(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((TournamentConfig) parcel.readParcelable(TournamentConfig.class.getClassLoader()));
        }

        public final void setEndTime(@Nullable Instant instant) {
            this.endTime = instant;
        }

        public final void setImage(@Nullable Image image2) {
            this.image = image2;
        }

        public final void setPayload(@Nullable String str) {
            this.payload = str;
        }

        public final void setScoreType(@Nullable TournamentScoreType tournamentScoreType) {
            this.scoreType = tournamentScoreType;
        }

        public final void setSortOrder(@Nullable TournamentSortOrder tournamentSortOrder) {
            this.sortOrder = tournamentSortOrder;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final Builder setTournamentEndTime(@NotNull Instant instant) {
            C8255OooO0o0.OooOOO0(instant, SDKConstants.PARAM_END_TIME);
            this.endTime = instant;
            return this;
        }

        @NotNull
        public final Builder setTournamentImage(@Nullable Image image2) {
            this.image = image2;
            return this;
        }

        @NotNull
        public final Builder setTournamentPayload(@Nullable String str) {
            this.payload = str;
            return this;
        }

        @NotNull
        public final Builder setTournamentScoreType(@NotNull TournamentScoreType tournamentScoreType) {
            C8255OooO0o0.OooOOO0(tournamentScoreType, "scoreType");
            this.scoreType = tournamentScoreType;
            return this;
        }

        @NotNull
        public final Builder setTournamentSortOrder(@NotNull TournamentSortOrder tournamentSortOrder) {
            C8255OooO0o0.OooOOO0(tournamentSortOrder, SDKConstants.PARAM_SORT_ORDER);
            this.sortOrder = tournamentSortOrder;
            return this;
        }

        @NotNull
        public final Builder setTournamentTitle(@Nullable String str) {
            this.title = str;
            return this;
        }

        @NotNull
        public TournamentConfig build() {
            return new TournamentConfig(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable TournamentConfig tournamentConfig) {
            if (tournamentConfig == null) {
                return this;
            }
            TournamentSortOrder sortOrder2 = tournamentConfig.getSortOrder();
            if (sortOrder2 != null) {
                setTournamentSortOrder(sortOrder2);
            }
            TournamentScoreType scoreType2 = tournamentConfig.getScoreType();
            if (scoreType2 != null) {
                setTournamentScoreType(scoreType2);
            }
            Instant endTime2 = tournamentConfig.getEndTime();
            if (endTime2 != null) {
                setTournamentEndTime(endTime2);
            }
            String title2 = tournamentConfig.getTitle();
            if (title2 != null) {
                setTournamentTitle(title2);
            }
            setTournamentPayload(tournamentConfig.getPayload());
            return this;
        }
    }

    public static final class CREATOR implements Parcelable.Creator<TournamentConfig> {
        public CREATOR(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public TournamentConfig createFromParcel(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return new TournamentConfig(parcel);
        }

        @NotNull
        public TournamentConfig[] newArray(int i) {
            return new TournamentConfig[i];
        }
    }

    public TournamentConfig(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.title = builder.getTitle();
        this.sortOrder = builder.getSortOrder();
        this.scoreType = builder.getScoreType();
        this.endTime = builder.getEndTime();
        this.image = builder.getImage();
        this.payload = builder.getPayload();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Instant getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final Image getImage() {
        return this.image;
    }

    @Nullable
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    public final TournamentScoreType getScoreType() {
        return this.scoreType;
    }

    @Nullable
    public final TournamentSortOrder getSortOrder() {
        return this.sortOrder;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeString(String.valueOf(this.sortOrder));
        parcel.writeString(String.valueOf(this.scoreType));
        parcel.writeString(String.valueOf(this.endTime));
        parcel.writeString(this.title);
        parcel.writeString(this.payload);
    }

    public TournamentConfig(@NotNull Parcel parcel) {
        TournamentSortOrder tournamentSortOrder;
        TournamentScoreType tournamentScoreType;
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.title = parcel.readString();
        TournamentSortOrder[] values = TournamentSortOrder.values();
        int length = values.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                tournamentSortOrder = null;
                break;
            }
            tournamentSortOrder = values[i2];
            if (C8255OooO0o0.OooO0o(tournamentSortOrder.name(), parcel.readString())) {
                break;
            }
            i2++;
        }
        this.sortOrder = tournamentSortOrder;
        TournamentScoreType[] values2 = TournamentScoreType.values();
        int length2 = values2.length;
        while (true) {
            if (i >= length2) {
                tournamentScoreType = null;
                break;
            }
            tournamentScoreType = values2[i];
            if (C8255OooO0o0.OooO0o(tournamentScoreType.name(), parcel.readString())) {
                break;
            }
            i++;
        }
        this.scoreType = tournamentScoreType;
        String readString = parcel.readString();
        this.endTime = readString != null ? Instant.from(DateFormatter.INSTANCE.format$facebook_gamingservices_release(readString)) : null;
        this.payload = parcel.readString();
        this.image = null;
    }
}
