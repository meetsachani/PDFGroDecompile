package androidx.media3.exoplayer.scheduler;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00O.BsUTWEAMAI;

public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new BsUTWEAMAI(7);
    private final int requirements;

    public Requirements(int i) {
        this.requirements = (i & 2) != 0 ? i | 1 : i;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Requirements.class != obj.getClass()) {
            return false;
        }
        return this.requirements == ((Requirements) obj).requirements;
    }

    public final int hashCode() {
        return this.requirements;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.requirements);
    }
}
