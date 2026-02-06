package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.view.View$BaseSavedState, com.google.android.material.slider.BaseSlider$SliderState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.o0000OO0 = parcel.readFloat();
                baseSavedState.o0000OO = parcel.readFloat();
                ArrayList arrayList = new ArrayList();
                baseSavedState.o0000OOO = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                baseSavedState.o0000OOo = parcel.readFloat();
                baseSavedState.o0000Oo0 = parcel.createBooleanArray()[0];
                return baseSavedState;
            default:
                return new RangeSlider$RangeSliderState(parcel);
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new BaseSlider$SliderState[i];
            default:
                return new RangeSlider$RangeSliderState[i];
        }
    }
}
