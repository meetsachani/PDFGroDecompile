package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class Mp4TimestampData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4TimestampData> CREATOR = new C5063DxDJysLV5r(13);
    private static final int UNIX_EPOCH_TO_MP4_TIME_DELTA_SECONDS = 2082844800;
    public final long o0000OO;
    public final long o0000OO0;
    public final long o0000OOO;

    public Mp4TimestampData(long j, long j2, long j3) {
        this.o0000OO0 = j;
        this.o0000OO = j2;
        this.o0000OOO = j3;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mp4TimestampData)) {
            return false;
        }
        Mp4TimestampData mp4TimestampData = (Mp4TimestampData) obj;
        return this.o0000OO0 == mp4TimestampData.o0000OO0 && this.o0000OO == mp4TimestampData.o0000OO && this.o0000OOO == mp4TimestampData.o0000OOO;
    }

    public final int hashCode() {
        int Oooo0 = C8275HISPj7KHQ7.Oooo0(this.o0000OO);
        return C8275HISPj7KHQ7.Oooo0(this.o0000OOO) + ((Oooo0 + ((C8275HISPj7KHQ7.Oooo0(this.o0000OO0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.o0000OO0 + ", modification time=" + this.o0000OO + ", timescale=" + this.o0000OOO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0000OO0);
        parcel.writeLong(this.o0000OO);
        parcel.writeLong(this.o0000OOO);
    }

    public Mp4TimestampData(Parcel parcel) {
        this.o0000OO0 = parcel.readLong();
        this.o0000OO = parcel.readLong();
        this.o0000OOO = parcel.readLong();
    }
}
