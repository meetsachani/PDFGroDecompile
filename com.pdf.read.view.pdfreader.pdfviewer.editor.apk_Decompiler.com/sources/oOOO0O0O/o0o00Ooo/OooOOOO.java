package oOOO0O0O.o0O00Ooo;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;

public final class OooOOOO implements BsUTWEAMAI {
    private Object data;
    private final File file;
    private final C3669OooOOOo opener;

    public OooOOOO(File file2, C3669OooOOOo oooOOOo) {
        this.file = file2;
        this.opener = oooOOOo;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public final Class HISPj7KHQ7() {
        return this.opener.HISPj7KHQ7();
    }

    public final void Wja3o2vx62() {
        Object obj = this.data;
        if (obj != null) {
            try {
                this.opener.eyd3OXAZgV(obj);
            } catch (IOException unused) {
            }
        }
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            Object OooO0o0 = this.opener.OooO0o0(this.file);
            this.data = OooO0o0;
            dxDJysLV5r.OyIbF7L6XB(OooO0o0);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("FileLoader", 3)) {
                Log.d("FileLoader", "Failed to open file", e);
            }
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
