package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Mp4LocationData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4LocationData> CREATOR = new C5063DxDJysLV5r(11);
    public final float o0000OO;
    public final float o0000OO0;

    public Mp4LocationData(float f, float f2) {
        C8253OooO0Oo.OooO(f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f, "Invalid latitude or longitude");
        this.o0000OO0 = f;
        this.o0000OO = f2;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Mp4LocationData.class != obj.getClass()) {
            return false;
        }
        Mp4LocationData mp4LocationData = (Mp4LocationData) obj;
        return this.o0000OO0 == mp4LocationData.o0000OO0 && this.o0000OO == mp4LocationData.o0000OO;
    }

    public final int hashCode() {
        return Float.valueOf(this.o0000OO).hashCode() + ((Float.valueOf(this.o0000OO0).hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.o0000OO0 + ", longitude=" + this.o0000OO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.o0000OO0);
        parcel.writeFloat(this.o0000OO);
    }

    public Mp4LocationData(Parcel parcel) {
        this.o0000OO0 = parcel.readFloat();
        this.o0000OO = parcel.readFloat();
    }
}
