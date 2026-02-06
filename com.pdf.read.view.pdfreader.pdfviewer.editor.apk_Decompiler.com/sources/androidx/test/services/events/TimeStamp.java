package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;

public final class TimeStamp implements Parcelable {
    public static final Parcelable.Creator<TimeStamp> CREATOR = new Parcelable.Creator<TimeStamp>() {
        public final Object createFromParcel(Parcel parcel) {
            return new TimeStamp(parcel);
        }

        public final Object[] newArray(int i) {
            return new TimeStamp[i];
        }
    };
    public final Integer o0000OO;
    public final Long o0000OO0;

    public TimeStamp(Parcel parcel) {
        Checks.Wja3o2vx62(parcel, "source cannot be null");
        this.o0000OO0 = Long.valueOf(parcel.readLong());
        this.o0000OO = Integer.valueOf(parcel.readInt());
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0000OO0.longValue());
        parcel.writeInt(this.o0000OO.intValue());
    }
}
