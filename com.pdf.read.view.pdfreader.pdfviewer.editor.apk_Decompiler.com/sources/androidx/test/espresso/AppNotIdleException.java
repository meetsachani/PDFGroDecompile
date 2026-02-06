package androidx.test.espresso;

import android.os.Looper;
import androidx.test.espresso.util.StringJoinerKt;
import androidx.test.internal.platform.util.TestOutputEmitter;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class AppNotIdleException extends RuntimeException {
    private AppNotIdleException(String str) {
        super(str);
        TestOutputEmitter.HISPj7KHQ7();
    }

    @Deprecated
    public static AppNotIdleException create(List<String> list, int i, int i2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Locale locale = Locale.ROOT;
            String HISPj7KHQ7 = StringJoinerKt.HISPj7KHQ7(list, ",");
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i2, i, "App not idle within timeout of ", " seconds evenafter trying for ", " iterations. The following Idle Conditions failed ");
            BsUTWEAMAI.append(HISPj7KHQ7);
            return new AppNotIdleException(BsUTWEAMAI.toString());
        }
        throw new IllegalStateException();
    }

    public static AppNotIdleException create(List<String> list, String str) {
        Locale locale = Locale.ROOT;
        return new AppNotIdleException(C3038OoooO.OooO0o(str, " The following Idle Conditions failed ", StringJoinerKt.HISPj7KHQ7(list, ","), "."));
    }
}
