package oOOO0O0O.o0OOO0OO;

import com.five_corp.ad.internal.n;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.util.zip.GZIPInputStream;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.o0OOOOOo.eyd3OXAZgV;

public final class HISPj7KHQ7 {
    public HttpURLConnection HISPj7KHQ7;
    public InputStream Wja3o2vx62;

    public static InputStream HISPj7KHQ7(HttpURLConnection httpURLConnection) {
        String contentEncoding = httpURLConnection.getContentEncoding();
        return (contentEncoding == null || !contentEncoding.contains("gzip")) ? httpURLConnection.getInputStream() : new GZIPInputStream(httpURLConnection.getInputStream());
    }

    public final C4023Wja3o2vx62 BsUTWEAMAI() {
        try {
            return new C4023Wja3o2vx62(true, (cWbN6pumKk) null, Integer.valueOf(this.HISPj7KHQ7.getResponseCode()));
        } catch (Throwable th) {
            return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_GET_RESPONSE_CODE, (String) null, th), (Object) null);
        }
    }

    public final void DxDJysLV5r() {
        InputStream inputStream = this.Wja3o2vx62;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable unused) {
            }
            this.Wja3o2vx62 = null;
        }
        try {
            InputStream errorStream = this.HISPj7KHQ7.getErrorStream();
            if (errorStream != null) {
                errorStream.close();
            }
        } catch (Throwable unused2) {
        }
        this.HISPj7KHQ7 = null;
    }

    public final C4023Wja3o2vx62 Wja3o2vx62(byte[] bArr) {
        if (this.Wja3o2vx62 == null) {
            try {
                this.Wja3o2vx62 = HISPj7KHQ7(this.HISPj7KHQ7);
            } catch (SocketTimeoutException e) {
                return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_GET_INPUT_STREAM_TIMEOUT, (String) null, e), (Object) null);
            } catch (IOException e2) {
                return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_GET_INPUT_STREAM_IO_EXCEPTION, (String) null, e2), (Object) null);
            } catch (Throwable th) {
                return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_GET_INPUT_STREAM_OTHER_EXCEPTION, (String) null, th), (Object) null);
            }
        }
        try {
            return new C4023Wja3o2vx62(true, (cWbN6pumKk) null, Integer.valueOf(this.Wja3o2vx62.read(bArr)));
        } catch (IOException e3) {
            return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_READ_INPUT_STREAM_IO_EXCEPTION, (String) null, e3), (Object) null);
        } catch (Throwable th2) {
            return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_READ_INPUT_STREAM_OTHER_EXCEPTION, (String) null, th2), (Object) null);
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r2v5, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    public final eyd3OXAZgV eyd3OXAZgV() {
        try {
            this.HISPj7KHQ7.connect();
            return new C4023Wja3o2vx62(true, (cWbN6pumKk) null, (Object) null);
        } catch (SocketTimeoutException e) {
            return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_CONNECT_TIMEOUT, (String) null, e), (Object) null);
        } catch (IOException e2) {
            return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_CONNECT_FAIL, (String) null, e2), (Object) null);
        } catch (Throwable th) {
            return new C4023Wja3o2vx62(false, new cWbN6pumKk(n.HTTP_URL_CONNECTION_CONNECT_FAIL_OTHER_EXCEPTION, (String) null, th), (Object) null);
        }
    }
}
