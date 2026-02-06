package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new Object();
    public int o0000OO;
    public int o0000OO0;
    public int[] o0000OOO;
    public boolean o0000OOo;

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.o0000OO0 + ", mGapDir=" + this.o0000OO + ", mHasUnwantedGapAfter=" + this.o0000OOo + ", mGapPerSpan=" + Arrays.toString(this.o0000OOO) + '}';
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO0);
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OOo ? 1 : 0);
        int[] iArr = this.o0000OOO;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(this.o0000OOO);
    }
}
