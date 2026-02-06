package oOOO0O0O.o0O0OOO0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.vDE.Is.PLq;
import java.io.File;
import java.util.concurrent.TimeUnit;

public abstract class HISPj7KHQ7 {
    private static boolean EM = false;
    private static String Eq = null;
    private static PLq eV = null;
    private static int rJU = 1;
    private static Context vDE;

    public static void BsUTWEAMAI(Context context) {
        vDE = context;
        Eq = null;
    }

    public static void DxDJysLV5r() {
        rJU = 2;
    }

    public static PLq HISPj7KHQ7() {
        if (eV == null) {
            PLq.Is is = new PLq.Is("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            eV = is.Is(10000, timeUnit).vDE(10000, timeUnit).Eq(10000, timeUnit).Is();
        }
        return eV;
    }

    public static String OyIbF7L6XB() {
        if (TextUtils.isEmpty(Eq)) {
            try {
                File file = new File(vDE.getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                Eq = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return Eq;
    }

    public static void R7N8DF4OVS(PLq pLq) {
        eV = pLq;
    }

    public static int SJowARcXwM() {
        return rJU;
    }

    public static boolean Wja3o2vx62() {
        return EM;
    }

    public static void cWbN6pumKk(boolean z) {
        EM = z;
    }

    public static Context eyd3OXAZgV() {
        return vDE;
    }
}
