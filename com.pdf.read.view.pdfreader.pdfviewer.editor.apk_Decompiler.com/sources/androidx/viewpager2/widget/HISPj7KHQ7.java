package androidx.viewpager2.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

public final class HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, androidx.viewpager2.widget.ViewPager2$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? baseSavedState = new View.BaseSavedState(parcel, (ClassLoader) null);
        baseSavedState.o0000OO0 = parcel.readInt();
        baseSavedState.o0000OO = parcel.readInt();
        baseSavedState.o0000OOO = parcel.readParcelable((ClassLoader) null);
        return baseSavedState;
    }

    public final Object[] newArray(int i) {
        return new ViewPager2.SavedState[i];
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, androidx.viewpager2.widget.ViewPager2$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        ? baseSavedState = new View.BaseSavedState(parcel, classLoader);
        baseSavedState.o0000OO0 = parcel.readInt();
        baseSavedState.o0000OO = parcel.readInt();
        baseSavedState.o0000OOO = parcel.readParcelable(classLoader);
        return baseSavedState;
    }
}
