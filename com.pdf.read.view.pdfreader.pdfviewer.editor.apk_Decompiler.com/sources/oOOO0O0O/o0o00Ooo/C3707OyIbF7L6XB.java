package oOOO0O0O.o0O00Ooo;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0O0OO0O.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4726HISPj7KHQ7;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3707OyIbF7L6XB implements C4726HISPj7KHQ7 {
    private static final String TAG = "ByteBufferEncoder";

    public final boolean Wja3o2vx62(Object obj, File file, C4731SJowARcXwM sJowARcXwM) {
        try {
            Wja3o2vx62.DxDJysLV5r((ByteBuffer) obj, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to write data", e);
            }
            return false;
        }
    }
}
