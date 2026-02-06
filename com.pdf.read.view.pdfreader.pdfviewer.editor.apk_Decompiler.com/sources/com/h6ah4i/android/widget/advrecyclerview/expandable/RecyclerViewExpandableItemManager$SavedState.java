package com.h6ah4i.android.widget.advrecyclerview.expandable;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;

public class RecyclerViewExpandableItemManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<RecyclerViewExpandableItemManager$SavedState> CREATOR = new C5063DxDJysLV5r(8);
    public final long[] o0000OO0;

    public RecyclerViewExpandableItemManager$SavedState(Parcel parcel) {
        this.o0000OO0 = parcel.createLongArray();
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLongArray(this.o0000OO0);
    }
}
