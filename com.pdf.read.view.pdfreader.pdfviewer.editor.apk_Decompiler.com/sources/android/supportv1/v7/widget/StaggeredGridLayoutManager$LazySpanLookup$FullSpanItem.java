package android.supportv1.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new HISPj7KHQ7(1);
    public int[] o0000OO;
    public int o0000OO0;
    public boolean o0000OOO;
    public int o0000OOo;

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.o0000OOo + ", mGapDir=" + this.o0000OO0 + ", mHasUnwantedGapAfter=" + this.o0000OOO + ", mGapPerSpan=" + Arrays.toString(this.o0000OO) + '}';
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OOo);
        parcel.writeInt(this.o0000OO0);
        parcel.writeInt(this.o0000OOO ? 1 : 0);
        int[] iArr = this.o0000OO;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(iArr);
    }
}
