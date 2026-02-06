package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, androidx.appcompat.widget.ActionMenuPresenter$SavedState] */
    /* JADX WARNING: type inference failed for: r0v2, types: [android.view.View$BaseSavedState, androidx.appcompat.widget.AppCompatSpinner$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ? obj = new Object();
                obj.o0000OO0 = parcel.readInt();
                return obj;
            default:
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.o0000OO0 = parcel.readByte() != 0;
                return baseSavedState;
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new ActionMenuPresenter$SavedState[i];
            default:
                return new AppCompatSpinner$SavedState[i];
        }
    }
}
