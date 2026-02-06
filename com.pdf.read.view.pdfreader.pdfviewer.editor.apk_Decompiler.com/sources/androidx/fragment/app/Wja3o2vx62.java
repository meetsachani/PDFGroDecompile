package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

public final class Wja3o2vx62 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ Wja3o2vx62(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [androidx.fragment.app.FragmentManager$LaunchedFragmentInfo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.fragment.app.FragmentManagerState, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v6, types: [android.view.View$BaseSavedState, androidx.fragment.app.FragmentTabHost$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new BackStackRecordState(parcel);
            case 1:
                return new BackStackState(parcel);
            case 2:
                ? obj = new Object();
                obj.o0000OO0 = parcel.readString();
                obj.o0000OO = parcel.readInt();
                return obj;
            case 3:
                ? obj2 = new Object();
                obj2.o0000Oo0 = null;
                obj2.o0000Oo = new ArrayList();
                obj2.o0000OoO = new ArrayList();
                obj2.o0000OO0 = parcel.createStringArrayList();
                obj2.o0000OO = parcel.createStringArrayList();
                obj2.o0000OOO = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
                obj2.o0000OOo = parcel.readInt();
                obj2.o0000Oo0 = parcel.readString();
                obj2.o0000Oo = parcel.createStringArrayList();
                obj2.o0000OoO = parcel.createTypedArrayList(BackStackState.CREATOR);
                obj2.o0000o0 = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                return obj2;
            case 4:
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
                return new BackStackRecordState[i];
            case 1:
                return new BackStackState[i];
            case 2:
                return new FragmentManager$LaunchedFragmentInfo[i];
            case 3:
                return new FragmentManagerState[i];
            case 4:
                return new FragmentState[i];
            default:
                return new FragmentTabHost$SavedState[i];
        }
    }
}
