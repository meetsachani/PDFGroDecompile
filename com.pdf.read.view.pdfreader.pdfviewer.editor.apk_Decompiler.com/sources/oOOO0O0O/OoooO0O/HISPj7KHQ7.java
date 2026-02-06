package oOOO0O0O.OooOO0O;

import android.content.Context;
import android.os.Process;
import android.util.TypedValue;

public abstract class HISPj7KHQ7 {
    private static final String TAG = "ContextCompat";
    private static final Object sLock = new Object();
    private static TypedValue sTempValue;

    public static int HISPj7KHQ7(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }
}
