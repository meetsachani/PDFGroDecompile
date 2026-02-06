package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: androidx.recyclerview.widget.OooOOo0  reason: case insensitive filesystem */
public final class C0374OooOOo0 implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? obj = new Object();
        obj.o0000OO0 = parcel.readInt();
        obj.o0000OO = parcel.readInt();
        int readInt = parcel.readInt();
        obj.o0000OOO = readInt;
        if (readInt > 0) {
            int[] iArr = new int[readInt];
            obj.o0000OOo = iArr;
            parcel.readIntArray(iArr);
        }
        int readInt2 = parcel.readInt();
        obj.o0000Oo0 = readInt2;
        if (readInt2 > 0) {
            int[] iArr2 = new int[readInt2];
            obj.o0000Oo = iArr2;
            parcel.readIntArray(iArr2);
        }
        boolean z = false;
        obj.o0000o0 = parcel.readInt() == 1;
        obj.o0000o0O = parcel.readInt() == 1;
        if (parcel.readInt() == 1) {
            z = true;
        }
        obj.o0000o0o = z;
        obj.o0000OoO = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return obj;
    }

    public final Object[] newArray(int i) {
        return new StaggeredGridLayoutManager.SavedState[i];
    }
}
