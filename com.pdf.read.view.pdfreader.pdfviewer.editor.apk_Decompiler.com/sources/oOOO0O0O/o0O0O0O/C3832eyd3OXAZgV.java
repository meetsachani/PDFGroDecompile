package oOOO0O0O.o0O0o0O;

import com.artifex.sonui.AppFile;
import com.dropbox.core.d.a$c;
import com.dropbox.core.d.a$e;
import com.dropbox.core.q;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o0oOo0O0.C4827DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O0o0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3832eyd3OXAZgV implements Closeable {
    private final Object a;

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f4109b;
    private final String c;
    private boolean d = false;

    public C3832eyd3OXAZgV(Object obj, InputStream inputStream, String str) {
        this.a = obj;
        this.f4109b = inputStream;
        this.c = str;
    }

    public final InputStream DxDJysLV5r() {
        if (!this.d) {
            return this.f4109b;
        }
        throw new IllegalStateException("This downloader is already closed.");
    }

    public final Object Wja3o2vx62() {
        return this.a;
    }

    public final void close() {
        if (!this.d) {
            InputStream inputStream = this.f4109b;
            int i = C4827DxDJysLV5r.HISPj7KHQ7;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            this.d = true;
        }
    }

    public final void eyd3OXAZgV(AppFile.d dVar) {
        try {
            InputStream DxDJysLV5r = DxDJysLV5r();
            int i = C4827DxDJysLV5r.HISPj7KHQ7;
            byte[] bArr = new byte[16384];
            while (true) {
                int read = DxDJysLV5r.read(bArr);
                if (read == -1) {
                    close();
                    return;
                }
                dVar.write(bArr, 0, read);
            }
        } catch (IOException e) {
            throw new a$c(e);
        } catch (IOException e2) {
            throw new a$e(e2);
        } catch (a$e e3) {
            throw e3.getCause();
        } catch (IOException e4) {
            try {
                throw new q(e4);
            } catch (Throwable th) {
                close();
                throw th;
            }
        }
    }
}
