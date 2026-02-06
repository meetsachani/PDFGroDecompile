package oOOO0O0O.o0O00O0o;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O00Ooo.C3670OooOOo;
import oOOO0O0O.o0O0OO0O.DxDJysLV5r;
import oOOO0O0O.o0O0OO0O.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0O00O0o.OooO0o0  reason: case insensitive filesystem */
public final class C3609OooO0o0 implements BsUTWEAMAI {
    private static final int MAXIMUM_REDIRECTS = 5;
    private static final String TAG = "HttpUrlFetcher";
    public static final C2264OooO0o0 o0000OO0 = new C2264OooO0o0(22);
    private final C3608OooO0Oo connectionFactory;
    private final C3670OooOOo glideUrl;
    private volatile boolean isCancelled;
    private InputStream stream;
    private final int timeout;
    private HttpURLConnection urlConnection;

    public C3609OooO0o0(C3670OooOOo oooOOo, int i) {
        C2264OooO0o0 oooO0o0 = o0000OO0;
        this.glideUrl = oooOOo;
        this.timeout = i;
        this.connectionFactory = oooO0o0;
    }

    public static int DxDJysLV5r(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable(TAG, 3)) {
                return -1;
            }
            Log.d(TAG, "Failed to get a response code", e);
            return -1;
        }
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.REMOTE;
    }

    public final Class HISPj7KHQ7() {
        return InputStream.class;
    }

    public final InputStream R7N8DF4OVS(URL url, int i, URL url2, Map map) {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            try {
                ((C2264OooO0o0) this.connectionFactory).getClass();
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpURLConnection.setConnectTimeout(this.timeout);
                httpURLConnection.setReadTimeout(this.timeout);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setInstanceFollowRedirects(false);
                this.urlConnection = httpURLConnection;
                try {
                    httpURLConnection.connect();
                    this.stream = this.urlConnection.getInputStream();
                    if (this.isCancelled) {
                        return null;
                    }
                    int DxDJysLV5r = DxDJysLV5r(this.urlConnection);
                    int i2 = DxDJysLV5r / 100;
                    if (i2 == 2) {
                        HttpURLConnection httpURLConnection2 = this.urlConnection;
                        try {
                            if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                                this.stream = new DxDJysLV5r(httpURLConnection2.getInputStream(), (long) httpURLConnection2.getContentLength());
                            } else {
                                if (Log.isLoggable(TAG, 3)) {
                                    Log.d(TAG, "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                                }
                                this.stream = httpURLConnection2.getInputStream();
                            }
                            return this.stream;
                        } catch (IOException e) {
                            throw new HttpException("Failed to obtain InputStream", DxDJysLV5r(httpURLConnection2), e);
                        }
                    } else if (i2 == 3) {
                        String headerField = this.urlConnection.getHeaderField("Location");
                        if (!TextUtils.isEmpty(headerField)) {
                            try {
                                URL url3 = new URL(url, headerField);
                                Wja3o2vx62();
                                return R7N8DF4OVS(url3, i + 1, url, map);
                            } catch (MalformedURLException e2) {
                                throw new HttpException(C0810OooO0o.OooO0o("Bad redirect url: ", headerField), DxDJysLV5r, e2);
                            }
                        } else {
                            throw new HttpException("Received empty or null redirect url", DxDJysLV5r);
                        }
                    } else if (DxDJysLV5r == -1) {
                        throw new HttpException(DxDJysLV5r);
                    } else {
                        try {
                            throw new HttpException(this.urlConnection.getResponseMessage(), DxDJysLV5r);
                        } catch (IOException e3) {
                            throw new HttpException("Failed to get a response message", DxDJysLV5r, e3);
                        }
                    }
                } catch (IOException e4) {
                    throw new HttpException("Failed to connect or obtain data", DxDJysLV5r(this.urlConnection), e4);
                }
            } catch (IOException e5) {
                throw new HttpException("URL.openConnection threw", 0, e5);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
    }

    public final void Wja3o2vx62() {
        InputStream inputStream = this.stream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.urlConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.urlConnection = null;
    }

    public final void cancel() {
        this.isCancelled = true;
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        StringBuilder sb;
        int i = OyIbF7L6XB.HISPj7KHQ7;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            dxDJysLV5r.OyIbF7L6XB(R7N8DF4OVS(this.glideUrl.BsUTWEAMAI(), 0, (URL) null, this.glideUrl.DxDJysLV5r()));
            if (Log.isLoggable(TAG, 2)) {
                sb = new StringBuilder("Finished http url fetcher fetch in ");
                sb.append(OyIbF7L6XB.HISPj7KHQ7(elapsedRealtimeNanos));
                Log.v(TAG, sb.toString());
            }
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to load data for url", e);
            }
            dxDJysLV5r.DxDJysLV5r(e);
            if (Log.isLoggable(TAG, 2)) {
                sb = new StringBuilder("Finished http url fetcher fetch in ");
            }
        } catch (Throwable th) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Finished http url fetcher fetch in " + OyIbF7L6XB.HISPj7KHQ7(elapsedRealtimeNanos));
            }
            throw th;
        }
    }
}
