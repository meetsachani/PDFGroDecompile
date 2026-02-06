package oOOO0O0O.OooO0oO;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.design.h.a;
import android.supportv1.design.widget.AppBarLayout$BaseBehavior$b;
import android.supportv1.design.widget.BottomSheetBehavior$b;
import android.supportv1.design.widget.CoordinatorLayout$g;
import android.supportv1.v4.app.Fragment$SavedState;
import android.supportv1.v4.view.AbsSavedState;
import android.supportv1.v4.view.ViewPager$SavedState;
import android.supportv1.v4.widget.DrawerLayout$SavedState;
import android.supportv1.v7.widget.RecyclerView$SavedState;
import android.supportv1.v7.widget.Toolbar$SavedState;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.stateful.ExtendableSavedState;

/* renamed from: oOOO0O0O.OooO0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0401HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C0401HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new a(parcel, (ClassLoader) null);
            case 1:
                return new AppBarLayout$BaseBehavior$b(parcel, (ClassLoader) null);
            case 2:
                return new BottomSheetBehavior$b(parcel, (ClassLoader) null);
            case 3:
                return new CoordinatorLayout$g(parcel, (ClassLoader) null);
            case 4:
                return new Fragment$SavedState(parcel, (ClassLoader) null);
            case 5:
                return new DrawerLayout$SavedState(parcel, (ClassLoader) null);
            case 6:
                if (parcel.readParcelable((ClassLoader) null) == null) {
                    return AbsSavedState.o0000OO0;
                }
                throw new IllegalStateException("superState must be null");
            case 7:
                return new ViewPager$SavedState(parcel, (ClassLoader) null);
            case 8:
                return new RecyclerView$SavedState(parcel, (ClassLoader) null);
            case 9:
                return new Toolbar$SavedState(parcel, (ClassLoader) null);
            case 10:
                return new ParcelableSparseArray(parcel, (ClassLoader) null);
            case 11:
                return new ExtendableSavedState(parcel, (ClassLoader) null);
            default:
                if (parcel.readParcelable((ClassLoader) null) == null) {
                    return androidx.customview.view.AbsSavedState.o0000OO0;
                }
                throw new IllegalStateException("superState must be null");
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new a[i];
            case 1:
                return new AppBarLayout$BaseBehavior$b[i];
            case 2:
                return new BottomSheetBehavior$b[i];
            case 3:
                return new CoordinatorLayout$g[i];
            case 4:
                return new Fragment$SavedState[i];
            case 5:
                return new DrawerLayout$SavedState[i];
            case 6:
                return new AbsSavedState[i];
            case 7:
                return new ViewPager$SavedState[i];
            case 8:
                return new RecyclerView$SavedState[i];
            case 9:
                return new Toolbar$SavedState[i];
            case 10:
                return new ParcelableSparseArray[i];
            case 11:
                return new ExtendableSavedState[i];
            default:
                return new androidx.customview.view.AbsSavedState[i];
        }
    }

    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new a(parcel, classLoader);
            case 1:
                return new AppBarLayout$BaseBehavior$b(parcel, classLoader);
            case 2:
                return new BottomSheetBehavior$b(parcel, classLoader);
            case 3:
                return new CoordinatorLayout$g(parcel, classLoader);
            case 4:
                return new Fragment$SavedState(parcel, classLoader);
            case 5:
                return new DrawerLayout$SavedState(parcel, classLoader);
            case 6:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbsSavedState.o0000OO0;
                }
                throw new IllegalStateException("superState must be null");
            case 7:
                return new ViewPager$SavedState(parcel, classLoader);
            case 8:
                return new RecyclerView$SavedState(parcel, classLoader);
            case 9:
                return new Toolbar$SavedState(parcel, classLoader);
            case 10:
                return new ParcelableSparseArray(parcel, classLoader);
            case 11:
                return new ExtendableSavedState(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return androidx.customview.view.AbsSavedState.o0000OO0;
                }
                throw new IllegalStateException("superState must be null");
        }
    }
}
