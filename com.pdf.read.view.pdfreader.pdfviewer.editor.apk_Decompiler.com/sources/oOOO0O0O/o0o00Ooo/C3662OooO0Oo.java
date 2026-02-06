package oOOO0O0O.o0O00Ooo;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O00Ooo.OooO0Oo  reason: case insensitive filesystem */
public final class C3662OooO0Oo implements BsUTWEAMAI {
    private Object data;
    private final String dataUri;
    private final C3661OooO0OO reader;

    public C3662OooO0Oo(String str, C3661OooO0OO oooO0OO) {
        this.dataUri = str;
        this.reader = oooO0OO;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public final Class HISPj7KHQ7() {
        this.reader.getClass();
        return InputStream.class;
    }

    public final void Wja3o2vx62() {
        try {
            C3661OooO0OO oooO0OO = this.reader;
            Object obj = this.data;
            ((C3711cWbN6pumKk) oooO0OO).getClass();
            ((InputStream) obj).close();
        } catch (IOException unused) {
        }
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            ByteArrayInputStream OooOOO0 = ((C3711cWbN6pumKk) this.reader).OooOOO0(this.dataUri);
            this.data = OooOOO0;
            dxDJysLV5r.OyIbF7L6XB(OooOOO0);
        } catch (IllegalArgumentException e) {
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
