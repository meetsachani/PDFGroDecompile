package oOOO0O0O.o0O0o0OO;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import oOOO0O0O.o0oOo0O0.C4826BsUTWEAMAI;
import oOOO0O0O.o0oOo0O0.C4827DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O0o0OO.OooO00o  reason: case insensitive filesystem */
public final class C3836OooO00o extends C3843eyd3OXAZgV {
    public final /* synthetic */ C3837OooO0O0 HISPj7KHQ7;
    private final C4826BsUTWEAMAI c;
    private HttpURLConnection d;

    public C3836OooO00o(C3837OooO0O0 oooO0O0, HttpURLConnection httpURLConnection) {
        this.HISPj7KHQ7 = oooO0O0;
        this.d = httpURLConnection;
        httpURLConnection.setDoOutput(true);
        this.c = new C4826BsUTWEAMAI(httpURLConnection.getOutputStream());
        httpURLConnection.connect();
    }

    public final C3841Wja3o2vx62 BsUTWEAMAI() {
        InputStream inputStream;
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            try {
                this.HISPj7KHQ7.getClass();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 400) {
                    if (responseCode != -1) {
                        inputStream = httpURLConnection.getInputStream();
                        return new C3841Wja3o2vx62(responseCode, inputStream, httpURLConnection.getHeaderFields());
                    }
                }
                inputStream = httpURLConnection.getErrorStream();
                return new C3841Wja3o2vx62(responseCode, inputStream, httpURLConnection.getHeaderFields());
            } finally {
                this.d = null;
            }
        } else {
            throw new IllegalStateException("Can't finish().  Uploader already closed.");
        }
    }

    public final void DxDJysLV5r() {
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            if (httpURLConnection.getDoOutput()) {
                try {
                    OutputStream outputStream = this.d.getOutputStream();
                    int i = C4827DxDJysLV5r.HISPj7KHQ7;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } catch (IOException unused) {
                }
            }
            this.d = null;
        }
    }

    public final C4826BsUTWEAMAI HISPj7KHQ7() {
        return this.c;
    }

    public final void Wja3o2vx62() {
        this.c.getClass();
    }
}
