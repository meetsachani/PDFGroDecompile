package android.supportv1.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, android.supportv1.v7.widget.ActionMenuPresenter$SavedState] */
    /* JADX WARNING: type inference failed for: r0v2, types: [android.supportv1.v7.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, android.supportv1.v7.widget.StaggeredGridLayoutManager$SavedState] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ? obj = new Object();
                obj.o0000OO0 = parcel.readInt();
                return obj;
            case 1:
                ? obj2 = new Object();
                obj2.o0000OOo = parcel.readInt();
                obj2.o0000OO0 = parcel.readInt();
                boolean z = true;
                if (parcel.readInt() != 1) {
                    z = false;
                }
                obj2.o0000OOO = z;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    obj2.o0000OO = iArr;
                    parcel.readIntArray(iArr);
                }
                return obj2;
            default:
                ? obj3 = new Object();
                obj3.o0000OO = parcel.readInt();
                obj3.o0000o0o = parcel.readInt();
                int readInt2 = parcel.readInt();
                obj3.o0000o0O = readInt2;
                if (readInt2 > 0) {
                    int[] iArr2 = new int[readInt2];
                    obj3.o0000o0 = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt3 = parcel.readInt();
                obj3.o0000OoO = readInt3;
                if (readInt3 > 0) {
                    int[] iArr3 = new int[readInt3];
                    obj3.o0000Oo = iArr3;
                    parcel.readIntArray(iArr3);
                }
                boolean z2 = false;
                obj3.o0000Oo0 = parcel.readInt() == 1;
                obj3.o0000OO0 = parcel.readInt() == 1;
                if (parcel.readInt() == 1) {
                    z2 = true;
                }
                obj3.o0000OOo = z2;
                obj3.o0000OOO = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
                return obj3;
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new ActionMenuPresenter$SavedState[i];
            case 1:
                return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i];
            default:
                return new StaggeredGridLayoutManager$SavedState[i];
        }
    }
}
