package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new HISPj7KHQ7(0);
    public float o0000OO;
    public float o0000OO0;
    public ArrayList o0000OOO;
    public float o0000OOo;
    public boolean o0000Oo0;

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.o0000OO0);
        parcel.writeFloat(this.o0000OO);
        parcel.writeList(this.o0000OOO);
        parcel.writeFloat(this.o0000OOo);
        parcel.writeBooleanArray(new boolean[]{this.o0000Oo0});
    }
}
