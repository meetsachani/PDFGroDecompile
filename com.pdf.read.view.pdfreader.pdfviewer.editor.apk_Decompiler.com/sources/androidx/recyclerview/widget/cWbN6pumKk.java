package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.LinearLayoutManager;

public final class cWbN6pumKk implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.recyclerview.widget.LinearLayoutManager$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? obj = new Object();
        obj.o0000OO0 = parcel.readInt();
        obj.o0000OO = parcel.readInt();
        boolean z = true;
        if (parcel.readInt() != 1) {
            z = false;
        }
        obj.o0000OOO = z;
        return obj;
    }

    public final Object[] newArray(int i) {
        return new LinearLayoutManager.SavedState[i];
    }
}
