package android.supportv1.v4.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, android.supportv1.v4.widget.NestedScrollView$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.o0000OO0 = parcel.readInt();
        return baseSavedState;
    }

    public final Object[] newArray(int i) {
        return new NestedScrollView$SavedState[i];
    }
}
