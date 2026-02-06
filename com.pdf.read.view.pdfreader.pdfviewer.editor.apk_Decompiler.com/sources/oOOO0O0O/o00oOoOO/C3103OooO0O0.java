package oOOO0O0O.o00oOOOO;

import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import java.io.Closeable;
import java.io.File;
import oOOO0O0O.o00oOO.C3078OooO0Oo;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oOOOO.OooO0O0  reason: case insensitive filesystem */
public final class C3103OooO0O0 implements C3102OooO00o {
    private final File data;

    public C3103OooO0O0(File file) {
        this.data = file;
    }

    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        String str = C8787OooOo.o0000OO0;
        return new C3106OooO0o0(new C3078OooO0Oo(C7678HISPj7KHQ7.DxDJysLV5r(this.data), C8768OooO.HISPj7KHQ7, (String) null, (Closeable) null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(OyIbF7L6XB.Oooo0(this.data)), DataSource.DISK);
    }
}
