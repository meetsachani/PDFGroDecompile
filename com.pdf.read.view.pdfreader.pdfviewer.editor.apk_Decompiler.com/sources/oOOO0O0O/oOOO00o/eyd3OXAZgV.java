package oOOO0O0O.OooO00o;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;

public abstract class eyd3OXAZgV {
    private static final String DATA_CALLING_PACKAGE = "data_calling_pkg";
    private static final String DATA_CALLING_PID = "data_calling_pid";
    private static final String DATA_CALLING_UID = "data_calling_uid";
    private static final String DATA_EXTRAS = "data_extras";
    private static final int MAX_BITMAP_SIZE_IN_DP = 320;

    public static Bundle HISPj7KHQ7(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(eyd3OXAZgV.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }
}
