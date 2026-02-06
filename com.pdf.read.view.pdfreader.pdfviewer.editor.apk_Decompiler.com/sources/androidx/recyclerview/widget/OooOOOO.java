package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

public final class OooOOOO implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? obj = new Object();
        obj.o0000OO0 = parcel.readInt();
        obj.o0000OO = parcel.readInt();
        boolean z = true;
        if (parcel.readInt() != 1) {
            z = false;
        }
        obj.o0000OOo = z;
        int readInt = parcel.readInt();
        if (readInt > 0) {
            int[] iArr = new int[readInt];
            obj.o0000OOO = iArr;
            parcel.readIntArray(iArr);
        }
        return obj;
    }

    public final Object[] newArray(int i) {
        return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i];
    }
}
