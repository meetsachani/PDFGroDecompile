package android.supportv1.v7.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

class AppCompatDelegateImpl$PanelFeatureState$SavedState implements Parcelable {
    public static final Parcelable.Creator<AppCompatDelegateImpl$PanelFeatureState$SavedState> CREATOR = new Object();
    public boolean o0000OO;
    public int o0000OO0;
    public Bundle o0000OOO;

    /* JADX WARNING: type inference failed for: r0v0, types: [android.supportv1.v7.app.AppCompatDelegateImpl$PanelFeatureState$SavedState, java.lang.Object] */
    public static AppCompatDelegateImpl$PanelFeatureState$SavedState HISPj7KHQ7(Parcel parcel, ClassLoader classLoader) {
        ? obj = new Object();
        obj.o0000OO0 = parcel.readInt();
        boolean z = true;
        if (parcel.readInt() != 1) {
            z = false;
        }
        obj.o0000OO = z;
        if (z) {
            obj.o0000OOO = parcel.readBundle(classLoader);
        }
        return obj;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO0);
        parcel.writeInt(this.o0000OO ? 1 : 0);
        if (this.o0000OO) {
            parcel.writeBundle(this.o0000OOO);
        }
    }
}
