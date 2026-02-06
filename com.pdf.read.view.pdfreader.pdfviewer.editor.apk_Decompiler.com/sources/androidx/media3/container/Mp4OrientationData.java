package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;

public final class Mp4OrientationData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4OrientationData> CREATOR = new C5063DxDJysLV5r(12);
    public final int o0000OO0;

    public Mp4OrientationData(Parcel parcel) {
        this.o0000OO0 = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mp4OrientationData)) {
            return false;
        }
        return this.o0000OO0 == ((Mp4OrientationData) obj).o0000OO0;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o0000OO0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
    }

    public final String toString() {
        return "Orientation= " + this.o0000OO0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO0);
    }
}
