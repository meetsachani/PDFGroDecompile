package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Wja3o2vx62(1);
    public final List o0000OO;
    public final List o0000OO0;

    public BackStackState(ArrayList arrayList, ArrayList arrayList2) {
        this.o0000OO0 = arrayList;
        this.o0000OO = arrayList2;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.o0000OO0);
        parcel.writeTypedList(this.o0000OO);
    }

    public BackStackState(Parcel parcel) {
        this.o0000OO0 = parcel.createStringArrayList();
        this.o0000OO = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }
}
