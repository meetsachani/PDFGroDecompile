package android.supportv1.design.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;
import android.util.SparseArray;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;

public class CoordinatorLayout$g extends AbsSavedState {
    public static final Parcelable.Creator<CoordinatorLayout$g> CREATOR = new C0401HISPj7KHQ7(3);
    public final SparseArray o0000OO;

    public CoordinatorLayout$g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        this.o0000OO = new SparseArray(readInt);
        for (int i = 0; i < readInt; i++) {
            this.o0000OO.append(iArr[i], readParcelableArray[i]);
        }
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        SparseArray sparseArray = this.o0000OO;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = sparseArray.keyAt(i2);
            parcelableArr[i2] = (Parcelable) sparseArray.valueAt(i2);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }
}
