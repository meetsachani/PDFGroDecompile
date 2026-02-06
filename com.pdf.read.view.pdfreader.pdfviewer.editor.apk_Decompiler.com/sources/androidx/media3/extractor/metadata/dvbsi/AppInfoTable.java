package androidx.media3.extractor.metadata.dvbsi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class AppInfoTable implements Metadata.Entry {
    public static final Parcelable.Creator<AppInfoTable> CREATOR = new BsUTWEAMAI(8);
    public final String o0000OO;
    public final int o0000OO0;

    public AppInfoTable(int i, String str) {
        this.o0000OO0 = i;
        this.o0000OO = str;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ait(controlCode=");
        sb.append(this.o0000OO0);
        sb.append(",url=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.o0000OO, ")");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO);
        parcel.writeInt(this.o0000OO0);
    }
}
