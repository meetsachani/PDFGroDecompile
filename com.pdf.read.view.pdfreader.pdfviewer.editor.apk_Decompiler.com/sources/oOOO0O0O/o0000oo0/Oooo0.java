package oOOO0O0O.o0000Oo0;

import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;

public abstract class Oooo0 {
    private static final Class<? extends Object>[] AcceptableClasses = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean HISPj7KHQ7(Object obj) {
        if (obj instanceof C1068OooO0o0) {
            C1068OooO0o0 oooO0o0 = (C1068OooO0o0) obj;
            if (oooO0o0.SJowARcXwM() != C3031Oooo00o.o0000OOO && oooO0o0.SJowARcXwM() != C3031Oooo00o.o0000Oo && oooO0o0.SJowARcXwM() != C3031Oooo00o.o0000OOo) {
                return false;
            }
            Object value = oooO0o0.getValue();
            if (value == null) {
                return true;
            }
            return HISPj7KHQ7(value);
        } else if ((obj instanceof C8217R7N8DF4OVS) && (obj instanceof Serializable)) {
            return false;
        } else {
            for (Class<? extends Object> isInstance : AcceptableClasses) {
                if (isInstance.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }
}
