package oOOO0O0O.o0000Oo0;

import androidx.compose.ui.platform.eyd3OXAZgV;
import java.lang.reflect.Method;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

/* renamed from: oOOO0O0O.o0000Oo0.Oooo0o0  reason: case insensitive filesystem */
public final class C1245Oooo0o0 implements C9871cWbN6pumKk {
    public static final /* synthetic */ C1245Oooo0o0 o0000OO0 = new Object();

    public static final boolean HISPj7KHQ7() {
        int i = eyd3OXAZgV.o0000OO0;
        try {
            Boolean bool = null;
            if (eyd3OXAZgV.systemPropertiesClass == null) {
                eyd3OXAZgV.systemPropertiesClass = Class.forName("android.os.SystemProperties");
                Class cWbN6pumKk = eyd3OXAZgV.systemPropertiesClass;
                eyd3OXAZgV.getBooleanMethod = cWbN6pumKk != null ? cWbN6pumKk.getDeclaredMethod("getBoolean", new Class[]{String.class, Boolean.TYPE}) : null;
            }
            Method eyd3OXAZgV = eyd3OXAZgV.getBooleanMethod;
            Object invoke = eyd3OXAZgV != null ? eyd3OXAZgV.invoke((Object) null, new Object[]{"debug.layout", Boolean.FALSE}) : null;
            if (invoke instanceof Boolean) {
                bool = (Boolean) invoke;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
