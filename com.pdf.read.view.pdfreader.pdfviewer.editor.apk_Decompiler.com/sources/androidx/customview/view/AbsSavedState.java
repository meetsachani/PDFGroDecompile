package androidx.customview.view;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;

public abstract class AbsSavedState implements Parcelable {
    public static final Parcelable.Creator<AbsSavedState> CREATOR = new C0401HISPj7KHQ7(12);
    public static final AbsSavedState o0000OO0 = new AbsSavedState();
    private final Parcelable mSuperState;

    /* renamed from: androidx.customview.view.AbsSavedState$1  reason: invalid class name */
    public class AnonymousClass1 extends AbsSavedState {
    }

    public AbsSavedState() {
        this.mSuperState = null;
    }

    public final Parcelable HISPj7KHQ7() {
        return this.mSuperState;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mSuperState, i);
    }

    public AbsSavedState(Parcelable parcelable) {
        if (parcelable != null) {
            this.mSuperState = parcelable == o0000OO0 ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbsSavedState(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.mSuperState = readParcelable == null ? o0000OO0 : readParcelable;
    }
}
