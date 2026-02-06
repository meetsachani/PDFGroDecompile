package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;

public final class XmpData implements Metadata.Entry {
    public static final Parcelable.Creator<XmpData> CREATOR = new C5063DxDJysLV5r(14);
    public final byte[] o0000OO0;

    public XmpData(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OO0 = createByteArray;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || XmpData.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((XmpData) obj).o0000OO0);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.o0000OO0);
    }

    public final String toString() {
        return "XMP: " + C1919OooOo0o.OooOooo(this.o0000OO0);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.o0000OO0);
    }
}
