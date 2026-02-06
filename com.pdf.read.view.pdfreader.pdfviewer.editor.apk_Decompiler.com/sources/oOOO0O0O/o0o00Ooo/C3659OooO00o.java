package oOOO0O0O.o0O00Ooo;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;
import oOOO0O0O.o0O0OO0O.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0O00Ooo.OooO00o  reason: case insensitive filesystem */
public final class C3659OooO00o implements BsUTWEAMAI {
    private final File file;

    public C3659OooO00o(File file2) {
        this.file = file2;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public final Class HISPj7KHQ7() {
        return ByteBuffer.class;
    }

    public final void Wja3o2vx62() {
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            dxDJysLV5r.OyIbF7L6XB(Wja3o2vx62.HISPj7KHQ7(this.file));
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
            }
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
