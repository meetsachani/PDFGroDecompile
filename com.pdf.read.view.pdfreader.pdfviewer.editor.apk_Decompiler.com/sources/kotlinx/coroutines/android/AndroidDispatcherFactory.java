package kotlinx.coroutines.android;

import android.os.Looper;
import java.util.List;
import oOOO0O0O.oO0oOoO.C8341HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8561OooO0oO;

public final class AndroidDispatcherFactory implements C8561OooO0oO {
    public String HISPj7KHQ7() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    public o00O0O Wja3o2vx62(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new HISPj7KHQ7(C8341HISPj7KHQ7.HISPj7KHQ7(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    public int eyd3OXAZgV() {
        return 1073741823;
    }
}
