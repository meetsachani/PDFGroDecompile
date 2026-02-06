package androidx.slidingpanelayout.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;

class SlidingPaneLayout$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<SlidingPaneLayout$SavedState> CREATOR = new Object();
    public final boolean o0000OO;
    public final int o0000OOO;

    public SlidingPaneLayout$SavedState(Parcel parcel) {
        super(parcel, (ClassLoader) null);
        this.o0000OO = parcel.readInt() != 0;
        this.o0000OOO = parcel.readInt();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000OO ? 1 : 0);
        parcel.writeInt(this.o0000OOO);
    }
}
