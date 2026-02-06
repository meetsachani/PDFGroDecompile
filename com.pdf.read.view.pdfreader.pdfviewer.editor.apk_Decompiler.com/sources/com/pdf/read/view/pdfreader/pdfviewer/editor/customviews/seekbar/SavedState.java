package com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class SavedState extends View.BaseSavedState {
    @NotNull
    private static final Parcelable.Creator<SavedState> CREATOR = new C5063DxDJysLV5r(9);
    private float currSelectedMax;
    private float currSelectedMin;
    private float maxValue;
    private float minValue;
    private float rangeInterval;
    private int tickNumber;

    public SavedState(Parcel parcel) {
        super(parcel);
        this.minValue = parcel.readFloat();
        this.maxValue = parcel.readFloat();
        this.rangeInterval = parcel.readFloat();
        this.tickNumber = parcel.readInt();
        this.currSelectedMin = parcel.readFloat();
        this.currSelectedMax = parcel.readFloat();
    }

    public final float BsUTWEAMAI() {
        return this.maxValue;
    }

    public final float HISPj7KHQ7() {
        return this.currSelectedMax;
    }

    public final void OooO00o(float f) {
        this.maxValue = f;
    }

    public final void OooO0OO(float f) {
        this.minValue = f;
    }

    public final void OooO0Oo(float f) {
        this.rangeInterval = f;
    }

    public final void OyIbF7L6XB(float f) {
        this.currSelectedMin = f;
    }

    public final float R7N8DF4OVS() {
        return this.minValue;
    }

    public final void SJowARcXwM(float f) {
        this.currSelectedMax = f;
    }

    public final float cWbN6pumKk() {
        return this.rangeInterval;
    }

    public final float eyd3OXAZgV() {
        return this.currSelectedMin;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.minValue);
        parcel.writeFloat(this.maxValue);
        parcel.writeFloat(this.rangeInterval);
        parcel.writeInt(this.tickNumber);
        parcel.writeFloat(this.currSelectedMin);
        parcel.writeFloat(this.currSelectedMax);
    }
}
