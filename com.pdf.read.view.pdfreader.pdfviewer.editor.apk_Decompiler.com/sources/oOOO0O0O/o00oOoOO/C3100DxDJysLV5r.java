package oOOO0O0O.o00oOOOO;

import android.content.Context;
import coil.decode.DataSource;
import java.io.File;
import java.nio.ByteBuffer;
import oOOO0O0O.o00oOO.C3080OooO0o0;
import oOOO0O0O.o00oOO.C3082OooO0oo;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oOOOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3100DxDJysLV5r implements C3102OooO00o {
    private final ByteBuffer data;
    private final OooO0OO options;

    public C3100DxDJysLV5r(ByteBuffer byteBuffer, OooO0OO oooO0OO) {
        this.data = byteBuffer;
        this.options = oooO0OO;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object] */
    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        try {
            ? obj = new Object();
            obj.write(this.data);
            this.data.position(0);
            Context R7N8DF4OVS = this.options.R7N8DF4OVS();
            int i = C3167R7N8DF4OVS.HISPj7KHQ7;
            File cacheDir = R7N8DF4OVS.getCacheDir();
            cacheDir.mkdirs();
            return new C3106OooO0o0(new C3082OooO0oo(obj, cacheDir, (C3080OooO0o0) null), (String) null, DataSource.MEMORY);
        } catch (Throwable th) {
            this.data.position(0);
            throw th;
        }
    }
}
