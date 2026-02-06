package oOOO0O0O.o00oO0o;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o00oO0o.OoooO0  reason: case insensitive filesystem */
public final class C3039OoooO0 implements Parcelable.ClassLoaderCreator {
    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.compose.runtime.ParcelableSnapshotMutableState, oOOO0O0O.o00oO0o.o0OO00O] */
    public static ParcelableSnapshotMutableState HISPj7KHQ7(Parcel parcel, ClassLoader classLoader) {
        C3031Oooo00o oooo00o;
        if (classLoader == null) {
            classLoader = C3039OoooO0.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            oooo00o = C3031Oooo00o.o0000OOO;
        } else if (readInt == 1) {
            oooo00o = C3031Oooo00o.o0000Oo;
        } else if (readInt == 2) {
            oooo00o = C3031Oooo00o.o0000OOo;
        } else {
            throw new IllegalStateException(OooOOO0.SJowARcXwM("Unsupported MutableState policy ", readInt, " was restored"));
        }
        return new o0OO00O(readValue, oooo00o);
    }

    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return HISPj7KHQ7(parcel, classLoader);
    }

    public final Object[] newArray(int i) {
        return new ParcelableSnapshotMutableState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return HISPj7KHQ7(parcel, (ClassLoader) null);
    }
}
