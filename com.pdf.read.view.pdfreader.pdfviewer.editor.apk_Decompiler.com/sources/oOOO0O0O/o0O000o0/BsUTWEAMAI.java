package oOOO0O0O.o0O000o0;

import com.box.androidsdk.content.BoxException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;

public final class BsUTWEAMAI {
    public final HttpURLConnection HISPj7KHQ7;
    public int Wja3o2vx62;
    private String d;
    private String e;
    public String eyd3OXAZgV;
    private InputStream f;
    private InputStream g = null;

    public BsUTWEAMAI(HttpURLConnection httpURLConnection) {
        this.HISPj7KHQ7 = httpURLConnection;
    }

    public final String DxDJysLV5r() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        try {
            int i = this.Wja3o2vx62;
            HttpURLConnection httpURLConnection = this.HISPj7KHQ7;
            String HISPj7KHQ72 = HISPj7KHQ7(i >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream());
            this.d = HISPj7KHQ72;
            return HISPj7KHQ72;
        } catch (IOException e2) {
            throw new BoxException("Unable to get string body", (Throwable) e2);
        }
    }

    public final String HISPj7KHQ7(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        String str = this.e;
        if (str != null && str.equalsIgnoreCase("gzip")) {
            inputStream = new GZIPInputStream(inputStream);
        }
        StringBuilder sb = new StringBuilder();
        char[] cArr = new char[8192];
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, C.UTF8_NAME);
            for (int read = inputStreamReader.read(cArr, 0, 8192); read != -1; read = inputStreamReader.read(cArr, 0, 8192)) {
                sb.append(cArr, 0, read);
            }
            inputStreamReader.close();
            return sb.toString();
        } catch (IOException e2) {
            throw new BoxException("Unable to read stream", (Throwable) e2);
        }
    }

    public final void Wja3o2vx62() {
        HttpURLConnection httpURLConnection = this.HISPj7KHQ7;
        httpURLConnection.connect();
        this.eyd3OXAZgV = httpURLConnection.getContentType();
        this.Wja3o2vx62 = httpURLConnection.getResponseCode();
        this.e = httpURLConnection.getContentEncoding();
    }

    public final InputStream eyd3OXAZgV() {
        InputStream inputStream = this.g;
        if (inputStream != null) {
            return inputStream;
        }
        HttpURLConnection httpURLConnection = this.HISPj7KHQ7;
        String contentEncoding = httpURLConnection.getContentEncoding();
        try {
            if (this.f == null) {
                this.f = httpURLConnection.getInputStream();
            }
            this.g = this.f;
            if (contentEncoding != null && contentEncoding.equalsIgnoreCase("gzip")) {
                this.g = new GZIPInputStream(this.g);
            }
            return this.g;
        } catch (IOException e2) {
            throw new BoxException("Couldn't connect to the Box API due to a network error.", (Throwable) e2);
        }
    }
}
