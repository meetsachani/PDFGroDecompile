package oOOO0O0O.o0O00o0o;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00o0o.OooOo0o  reason: case insensitive filesystem */
public final class C3737OooOo0o implements C4729OyIbF7L6XB {
    private static final int MAXIMUM_FILE_BYTE_SIZE_FOR_FILE_DESCRIPTOR_DECODER = 536870912;
    private final OooOO0 downsampler;

    public C3737OooOo0o(OooOO0 oooOO0) {
        this.downsampler = oooOO0;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        return this.downsampler.HISPj7KHQ7((ParcelFileDescriptor) obj, i, i2, sJowARcXwM);
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
        String str = Build.MANUFACTURER;
        if ((!"HUAWEI".equalsIgnoreCase(str) && !"HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) {
            this.downsampler.getClass();
            if (!"robolectric".equals(Build.FINGERPRINT)) {
                return true;
            }
        }
        return false;
    }
}
