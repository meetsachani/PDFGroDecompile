package com.airbnb.lottie;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, com.airbnb.lottie.LottieAnimationView$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.o0000OO0 = parcel.readString();
        baseSavedState.o0000OOO = parcel.readFloat();
        boolean z = true;
        if (parcel.readInt() != 1) {
            z = false;
        }
        baseSavedState.o0000OOo = z;
        baseSavedState.o0000Oo0 = parcel.readString();
        baseSavedState.o0000Oo = parcel.readInt();
        baseSavedState.o0000OoO = parcel.readInt();
        return baseSavedState;
    }

    public final Object[] newArray(int i) {
        return new LottieAnimationView.SavedState[i];
    }
}
