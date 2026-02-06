package android.supportv1.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.supportv1.v4.app.FragmentManagerState, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v4, types: [android.view.View$BaseSavedState, android.supportv1.v4.app.FragmentTabHost$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new BackStackState(parcel);
            case 1:
                ? obj = new Object();
                obj.o0000Oo0 = -1;
                obj.o0000OO0 = (FragmentState[]) parcel.createTypedArray(FragmentState.CREATOR);
                obj.o0000OO = parcel.createIntArray();
                obj.o0000OOO = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
                obj.o0000Oo0 = parcel.readInt();
                obj.o0000OOo = parcel.readInt();
                return obj;
            case 2:
                return new FragmentState(parcel);
            default:
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.o0000OO0 = parcel.readString();
                return baseSavedState;
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new BackStackState[i];
            case 1:
                return new FragmentManagerState[i];
            case 2:
                return new FragmentState[i];
            default:
                return new FragmentTabHost$SavedState[i];
        }
    }
}
