package oOOO0O0O.o0O000o0;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.requests.BoxRequest;
import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0O000o.OooO0o;
import oOOO0O0O.o0O000o.OooOO0;
import oOOO0O0O.o0OoOoOo.C4749Wja3o2vx62;

public final class R7N8DF4OVS extends DxDJysLV5r {
    private static final Logger c = Logger.getLogger(R7N8DF4OVS.class.getName());
    private final StringBuilder d = new StringBuilder();
    private OutputStream e;
    private InputStream f;
    private String g;
    private long h;
    private Map<String, String> i = new HashMap();
    private boolean j = true;

    public R7N8DF4OVS(URL url, BoxRequest.Methods methods) {
        super(url, methods);
        this.HISPj7KHQ7.addRequestProperty(dc.K, "multipart/form-data; boundary=da39a3ee5e6b4b0d3255bfef95601890afd80709");
    }

    public final void BsUTWEAMAI(HttpURLConnection httpURLConnection, C4749Wja3o2vx62 wja3o2vx62) {
        try {
            httpURLConnection.setChunkedStreamingMode(0);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            this.e = httpURLConnection.getOutputStream();
            for (Map.Entry next : this.i.entrySet()) {
                R7N8DF4OVS(new String[][]{new String[]{"name", (String) next.getKey()}}, (String) null);
                eyd3OXAZgV((String) next.getValue());
            }
            R7N8DF4OVS(new String[][]{new String[]{"name", "filename"}, new String[]{"filename", this.g}}, "application/octet-stream");
            OutputStream outputStream = this.e;
            if (wja3o2vx62 != null) {
                outputStream = new OooOO0(this.e, wja3o2vx62, this.h);
            }
            byte[] bArr = new byte[8192];
            while (true) {
                int read = this.f.read(bArr);
                if (read == -1) {
                    break;
                }
                outputStream.write(bArr, 0, read);
            }
            if (c.isLoggable(Level.FINE)) {
                this.d.append("<File Contents Omitted>");
            }
            if (!this.j) {
                eyd3OXAZgV("\r\n");
            }
            this.j = false;
            eyd3OXAZgV("--");
            eyd3OXAZgV("da39a3ee5e6b4b0d3255bfef95601890afd80709");
            OutputStream outputStream2 = this.e;
            if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (Exception unused) {
                }
            }
        } catch (IOException e2) {
            throw new BoxException("Couldn't connect to the Box API due to a network error.", (Throwable) e2);
        } catch (Throwable th) {
            OutputStream outputStream3 = this.e;
            if (outputStream3 != null) {
                try {
                    outputStream3.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public final void DxDJysLV5r(String str, Date date) {
        this.i.put(str, OooO0o.HISPj7KHQ7(date));
    }

    public final void HISPj7KHQ7(ByteArrayInputStream byteArrayInputStream) {
        throw new UnsupportedOperationException();
    }

    public final void R7N8DF4OVS(String[][] strArr, String str) {
        if (!this.j) {
            eyd3OXAZgV("\r\n");
        }
        this.j = false;
        eyd3OXAZgV("--");
        eyd3OXAZgV("da39a3ee5e6b4b0d3255bfef95601890afd80709");
        eyd3OXAZgV("\r\n");
        eyd3OXAZgV("Content-Disposition: form-data");
        for (int i2 = 0; i2 < strArr.length; i2++) {
            eyd3OXAZgV("; ");
            eyd3OXAZgV(strArr[i2][0]);
            eyd3OXAZgV("=\"");
            eyd3OXAZgV(strArr[i2][1]);
            eyd3OXAZgV("\"");
        }
        if (str != null) {
            eyd3OXAZgV("\r\nContent-Type: ");
            eyd3OXAZgV(str);
        }
        eyd3OXAZgV("\r\n\r\n");
    }

    public final void Wja3o2vx62(InputStream inputStream, String str, long j2) {
        this.f = inputStream;
        this.g = str;
        this.h = j2;
    }

    public final void cWbN6pumKk(String str) {
        this.i.put("parent_id", str);
    }

    public final void eyd3OXAZgV(String str) {
        this.e.write(str.getBytes(Charset.forName(C.UTF8_NAME)));
        if (c.isLoggable(Level.FINE)) {
            this.d.append(str);
        }
    }
}
