package android.supportv1.design.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;
import android.text.TextUtils;

class TextInputLayout$b extends AbsSavedState {
    public static final Parcelable.Creator<TextInputLayout$b> CREATOR = new Object();
    public final CharSequence o0000OO;
    public final boolean o0000OOO;

    public TextInputLayout$b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.o0000OO = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.o0000OOO = parcel.readInt() != 1 ? false : true;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + this.o0000OO + "}";
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        TextUtils.writeToParcel(this.o0000OO, parcel, i);
        parcel.writeInt(this.o0000OOO ? 1 : 0);
    }
}
