package oOOO0O0O.o0oO0O0o;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.IOException;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O0OO0O.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4727OooO00o;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0oO0O0o.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4812cWbN6pumKk implements C4727OooO00o {
    private static final String TAG = "GifEncoder";

    public final EncodeStrategy HISPj7KHQ7(C4731SJowARcXwM sJowARcXwM) {
        return EncodeStrategy.SOURCE;
    }

    public final boolean Wja3o2vx62(Object obj, File file, C4731SJowARcXwM sJowARcXwM) {
        try {
            Wja3o2vx62.DxDJysLV5r(((C4809R7N8DF4OVS) ((C3627OooOoo) obj).get()).HISPj7KHQ7(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 5)) {
                Log.w(TAG, "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
