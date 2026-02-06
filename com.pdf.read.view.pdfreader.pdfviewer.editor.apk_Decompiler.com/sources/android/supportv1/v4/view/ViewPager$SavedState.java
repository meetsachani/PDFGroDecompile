package android.supportv1.v4.view;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class ViewPager$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<ViewPager$SavedState> CREATOR = new C0401HISPj7KHQ7(7);
    public final Parcelable o0000OO;
    public final int o0000OOO;

    public ViewPager$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
        this.o0000OOO = parcel.readInt();
        this.o0000OO = parcel.readParcelable(classLoader);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" position=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.o0000OOO, "}");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000OOO);
        parcel.writeParcelable(this.o0000OO, i);
    }
}
