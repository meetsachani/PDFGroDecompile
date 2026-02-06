package oOOO0O0O.o0OOOOO0;

import android.content.Context;
import android.net.ConnectivityManager;

public final class Wja3o2vx62 {
    public final Context HISPj7KHQ7;

    static {
        Wja3o2vx62.class.toString();
    }

    public Wja3o2vx62(Context context) {
        this.HISPj7KHQ7 = context;
    }

    public final boolean HISPj7KHQ7() {
        try {
            return ((ConnectivityManager) this.HISPj7KHQ7.getSystemService("connectivity")).isActiveNetworkMetered();
        } catch (Throwable unused) {
            return false;
        }
    }
}
