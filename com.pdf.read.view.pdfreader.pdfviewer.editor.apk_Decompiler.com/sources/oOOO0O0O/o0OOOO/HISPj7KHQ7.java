package oOOO0O0O.o0oOOo;

import android.content.Context;
import coil.Wja3o2vx62;

public final class HISPj7KHQ7 {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new Object();
    private static cWbN6pumKk imageLoader;
    private static SJowARcXwM imageLoaderFactory;

    public static final cWbN6pumKk HISPj7KHQ7(Context context) {
        cWbN6pumKk cwbn6pumkk = imageLoader;
        if (cwbn6pumkk != null) {
            return cwbn6pumkk;
        }
        synchronized (HISPj7KHQ7) {
            cWbN6pumKk cwbn6pumkk2 = imageLoader;
            if (cwbn6pumkk2 != null) {
                return cwbn6pumkk2;
            }
            context.getApplicationContext();
            Wja3o2vx62 Wja3o2vx62 = new coil.HISPj7KHQ7(context).Wja3o2vx62();
            imageLoader = Wja3o2vx62;
            return Wja3o2vx62;
        }
    }
}
