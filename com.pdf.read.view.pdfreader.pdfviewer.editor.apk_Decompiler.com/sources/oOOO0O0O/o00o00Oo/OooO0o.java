package oOOO0O0O.o00O00OO;

import android.net.Uri;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.common.collect.ImmutableMap;
import com.ironsource.ko;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.o0Oooo.C5440R7N8DF4OVS;

public final class OooO0o extends Wja3o2vx62 {
    private static final int HTTP_STATUS_PERMANENT_REDIRECT = 308;
    private static final int HTTP_STATUS_TEMPORARY_REDIRECT = 307;
    private static final long MAX_BYTES_TO_DRAIN = 2048;
    private static final int MAX_REDIRECTS = 20;
    private static final String TAG = "DefaultHttpDataSource";
    private final boolean allowCrossProtocolRedirects;
    private long bytesRead;
    private long bytesToRead;
    private final int connectTimeoutMillis;
    private HttpURLConnection connection;
    private final C5380OooOOo0 contentTypePredicate;
    private final boolean crossProtocolRedirectsForceOriginal;
    private OyIbF7L6XB dataSpec;
    private final OooO defaultRequestProperties;
    private InputStream inputStream;
    private final boolean keepPostFor302Redirects;
    private boolean opened;
    private final int readTimeoutMillis;
    private final OooO requestProperties;
    private int responseCode;
    private final String userAgent;

    public OooO0o(String str, int i, int i2, boolean z, boolean z2, OooO oooO, C5380OooOOo0 oooOOo0, boolean z3) {
        super(true);
        this.userAgent = str;
        this.connectTimeoutMillis = i;
        this.readTimeoutMillis = i2;
        this.allowCrossProtocolRedirects = z;
        this.crossProtocolRedirectsForceOriginal = z2;
        if (!z || !z2) {
            this.defaultRequestProperties = oooO;
            this.contentTypePredicate = oooOOo0;
            this.requestProperties = new OooO();
            this.keepPostFor302Redirects = z3;
            return;
        }
        throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
    }

    public static void OooO0OO(HttpURLConnection httpURLConnection, long j) {
        if (httpURLConnection != null && C1919OooOo0o.HISPj7KHQ7 <= 20) {
            try {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream2.read() == -1) {
                        return;
                    }
                } else if (j <= MAX_BYTES_TO_DRAIN) {
                    return;
                }
                String name = inputStream2.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Class<? super Object> superclass = inputStream2.getClass().getSuperclass();
                    superclass.getClass();
                    Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", (Class[]) null);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream2, (Object[]) null);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final HttpURLConnection OooO00o(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        String str;
        String str2;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.connectTimeoutMillis);
        httpURLConnection.setReadTimeout(this.readTimeoutMillis);
        HashMap hashMap = new HashMap();
        OooO oooO = this.defaultRequestProperties;
        if (oooO != null) {
            hashMap.putAll(oooO.HISPj7KHQ7());
        }
        hashMap.putAll(this.requestProperties.HISPj7KHQ7());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        int i2 = OooOO0.HISPj7KHQ7;
        if (j == 0 && j2 == -1) {
            str = null;
        } else {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("bytes=", "-", j);
            if (j2 != -1) {
                OooOO0o.append((j + j2) - 1);
            }
            str = OooOO0o.toString();
        }
        if (str != null) {
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_RANGE, str);
        }
        String str3 = this.userAgent;
        if (str3 != null) {
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, str3);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i3 = OyIbF7L6XB.OooO0O0;
        if (i == 1) {
            str2 = ko.a;
        } else if (i == 2) {
            str2 = ko.f4878b;
        } else if (i == 3) {
            str2 = "HEAD";
        } else {
            throw new IllegalStateException();
        }
        httpURLConnection.setRequestMethod(str2);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final HttpURLConnection OooO0O0(OyIbF7L6XB oyIbF7L6XB) {
        HttpURLConnection OooO00o;
        OyIbF7L6XB oyIbF7L6XB2;
        OyIbF7L6XB oyIbF7L6XB3 = oyIbF7L6XB;
        URL url = new URL(oyIbF7L6XB3.HISPj7KHQ7.toString());
        int i = 0;
        boolean z = (oyIbF7L6XB3.OyIbF7L6XB & 1) == 1;
        boolean z2 = this.allowCrossProtocolRedirects;
        int i2 = oyIbF7L6XB3.eyd3OXAZgV;
        byte[] bArr = oyIbF7L6XB3.DxDJysLV5r;
        long j = oyIbF7L6XB3.R7N8DF4OVS;
        long j2 = oyIbF7L6XB3.cWbN6pumKk;
        if (!z2 && !this.crossProtocolRedirectsForceOriginal && !this.keepPostFor302Redirects) {
            return OooO00o(url, i2, bArr, j, j2, z, true, oyIbF7L6XB3.BsUTWEAMAI);
        }
        URL url2 = url;
        int i3 = i2;
        byte[] bArr2 = bArr;
        while (true) {
            int i4 = i + 1;
            if (i <= 20) {
                int i5 = i4;
                long j3 = j2;
                int i6 = i3;
                long j4 = j;
                OooO00o = OooO00o(url2, i3, bArr2, j, j2, z, false, oyIbF7L6XB3.BsUTWEAMAI);
                int responseCode2 = OooO00o.getResponseCode();
                String headerField = OooO00o.getHeaderField("Location");
                if ((i6 == 1 || i6 == 3) && (responseCode2 == 300 || responseCode2 == 301 || responseCode2 == 302 || responseCode2 == 303 || responseCode2 == 307 || responseCode2 == 308)) {
                    oyIbF7L6XB2 = oyIbF7L6XB;
                    int i7 = i6;
                    OooO00o.disconnect();
                    url2 = OyIbF7L6XB(url2, headerField, oyIbF7L6XB2);
                    i3 = i7;
                } else if (i6 != 2 || (responseCode2 != 300 && responseCode2 != 301 && responseCode2 != 302 && responseCode2 != 303)) {
                    return OooO00o;
                } else {
                    OooO00o.disconnect();
                    if (!this.keepPostFor302Redirects || responseCode2 != 302) {
                        bArr2 = null;
                        oyIbF7L6XB2 = oyIbF7L6XB;
                        i3 = 1;
                    } else {
                        oyIbF7L6XB2 = oyIbF7L6XB;
                        i3 = i6;
                    }
                    url2 = OyIbF7L6XB(url2, headerField, oyIbF7L6XB2);
                }
                oyIbF7L6XB3 = oyIbF7L6XB2;
                i = i5;
                j2 = j3;
                j = j4;
            } else {
                int i8 = i4;
                throw new HttpDataSource$HttpDataSourceException((IOException) new NoRouteToHostException(C2371HISPj7KHQ7.cWbN6pumKk(i4, "Too many redirects: ")), oyIbF7L6XB3, 2001, 1);
            }
        }
        return OooO00o;
    }

    public final void OooO0Oo(long j, OyIbF7L6XB oyIbF7L6XB) {
        if (j != 0) {
            byte[] bArr = new byte[4096];
            while (j > 0) {
                InputStream inputStream2 = this.inputStream;
                int i = C1919OooOo0o.HISPj7KHQ7;
                int read = inputStream2.read(bArr, 0, (int) Math.min(j, (long) 4096));
                if (Thread.currentThread().isInterrupted()) {
                    throw new HttpDataSource$HttpDataSourceException((IOException) new InterruptedIOException(), oyIbF7L6XB, 2000, 1);
                } else if (read != -1) {
                    j -= (long) read;
                    DxDJysLV5r(read);
                } else {
                    throw new HttpDataSource$HttpDataSourceException(oyIbF7L6XB, 2008, 1);
                }
            }
        }
    }

    public final URL OyIbF7L6XB(URL url, String str, OyIbF7L6XB oyIbF7L6XB) {
        if (str != null) {
            try {
                URL url2 = new URL(url, str);
                String protocol = url2.getProtocol();
                if (!TournamentShareDialogURIBuilder.scheme.equals(protocol) && !"http".equals(protocol)) {
                    throw new HttpDataSource$HttpDataSourceException(C0810OooO0o.OooO0o("Unsupported protocol redirect: ", protocol), oyIbF7L6XB, 2001, 1);
                } else if (this.allowCrossProtocolRedirects || protocol.equals(url.getProtocol())) {
                    return url2;
                } else {
                    if (this.crossProtocolRedirectsForceOriginal) {
                        try {
                            return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                        } catch (MalformedURLException e) {
                            throw new HttpDataSource$HttpDataSourceException((IOException) e, oyIbF7L6XB, 2001, 1);
                        }
                    } else {
                        throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", oyIbF7L6XB, 2001, 1);
                    }
                }
            } catch (MalformedURLException e2) {
                throw new HttpDataSource$HttpDataSourceException((IOException) e2, oyIbF7L6XB, 2001, 1);
            }
        } else {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", oyIbF7L6XB, 2001, 1);
        }
    }

    public final void SJowARcXwM() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                OooO.DxDJysLV5r(TAG, "Unexpected error while disconnecting", e);
            }
            this.connection = null;
        }
    }

    public final void close() {
        try {
            InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                long j = this.bytesToRead;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.bytesRead;
                }
                OooO0OO(this.connection, j2);
                inputStream2.close();
            }
            this.inputStream = null;
            SJowARcXwM();
            if (this.opened) {
                this.opened = false;
                BsUTWEAMAI();
            }
        } catch (IOException e) {
            OyIbF7L6XB oyIbF7L6XB = this.dataSpec;
            int i = C1919OooOo0o.HISPj7KHQ7;
            throw new HttpDataSource$HttpDataSourceException(e, oyIbF7L6XB, 2000, 3);
        } catch (Throwable th) {
            this.inputStream = null;
            SJowARcXwM();
            if (this.opened) {
                this.opened = false;
                BsUTWEAMAI();
            }
            throw th;
        }
    }

    public final long eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        byte[] bArr;
        OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        this.dataSpec = oyIbF7L6XB2;
        long j = 0;
        this.bytesRead = 0;
        this.bytesToRead = 0;
        R7N8DF4OVS();
        try {
            HttpURLConnection OooO0O0 = OooO0O0(oyIbF7L6XB);
            this.connection = OooO0O0;
            this.responseCode = OooO0O0.getResponseCode();
            String responseMessage = OooO0O0.getResponseMessage();
            int i = this.responseCode;
            long j2 = -1;
            long j3 = oyIbF7L6XB2.R7N8DF4OVS;
            long j4 = oyIbF7L6XB2.cWbN6pumKk;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = OooO0O0.getHeaderFields();
                if (this.responseCode == 416 && j3 == OooOO0.Wja3o2vx62(OooO0O0.getHeaderField("Content-Range"))) {
                    this.opened = true;
                    cWbN6pumKk(oyIbF7L6XB);
                    if (j4 != -1) {
                        return j4;
                    }
                    return 0;
                }
                InputStream errorStream = OooO0O0.getErrorStream();
                if (errorStream != null) {
                    try {
                        bArr = C5440R7N8DF4OVS.Wja3o2vx62(errorStream);
                    } catch (IOException unused) {
                        bArr = C1919OooOo0o.R7N8DF4OVS;
                    }
                } else {
                    bArr = C1919OooOo0o.R7N8DF4OVS;
                }
                byte[] bArr2 = bArr;
                SJowARcXwM();
                throw new HttpDataSource$InvalidResponseCodeException(this.responseCode, responseMessage, this.responseCode == 416 ? new DataSourceException(2008) : null, headerFields, oyIbF7L6XB, bArr2);
            }
            String contentType = OooO0O0.getContentType();
            C5380OooOOo0 oooOOo0 = this.contentTypePredicate;
            if (oooOOo0 == null || oooOOo0.apply(contentType)) {
                if (this.responseCode == 200 && j3 != 0) {
                    j = j3;
                }
                boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(OooO0O0.getHeaderField("Content-Encoding"));
                if (equalsIgnoreCase) {
                    this.bytesToRead = j4;
                } else if (j4 != -1) {
                    this.bytesToRead = j4;
                } else {
                    long HISPj7KHQ7 = OooOO0.HISPj7KHQ7(OooO0O0.getHeaderField("Content-Length"), OooO0O0.getHeaderField("Content-Range"));
                    if (HISPj7KHQ7 != -1) {
                        j2 = HISPj7KHQ7 - j;
                    }
                    this.bytesToRead = j2;
                }
                try {
                    this.inputStream = OooO0O0.getInputStream();
                    if (equalsIgnoreCase) {
                        this.inputStream = new GZIPInputStream(this.inputStream);
                    }
                    this.opened = true;
                    cWbN6pumKk(oyIbF7L6XB);
                    try {
                        OooO0Oo(j, oyIbF7L6XB2);
                        return this.bytesToRead;
                    } catch (IOException e) {
                        IOException iOException = e;
                        SJowARcXwM();
                        if (iOException instanceof HttpDataSource$HttpDataSourceException) {
                            throw ((HttpDataSource$HttpDataSourceException) iOException);
                        }
                        throw new HttpDataSource$HttpDataSourceException(iOException, oyIbF7L6XB2, 2000, 1);
                    }
                } catch (IOException e2) {
                    SJowARcXwM();
                    throw new HttpDataSource$HttpDataSourceException(e2, oyIbF7L6XB2, 2000, 1);
                }
            } else {
                SJowARcXwM();
                throw new HttpDataSource$InvalidContentTypeException(contentType, oyIbF7L6XB2);
            }
        } catch (IOException e3) {
            SJowARcXwM();
            throw HttpDataSource$HttpDataSourceException.createForIOException(e3, oyIbF7L6XB2, 1);
        }
    }

    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.connection;
        return httpURLConnection == null ? ImmutableMap.of() : new C1921OooO0o0(httpURLConnection.getHeaderFields());
    }

    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.bytesToRead;
            if (j != -1) {
                long j2 = j - this.bytesRead;
                if (j2 != 0) {
                    i2 = (int) Math.min((long) i2, j2);
                }
                return -1;
            }
            InputStream inputStream2 = this.inputStream;
            int i3 = C1919OooOo0o.HISPj7KHQ7;
            int read = inputStream2.read(bArr, i, i2);
            if (read == -1) {
                return -1;
            }
            this.bytesRead += (long) read;
            DxDJysLV5r(read);
            return read;
        } catch (IOException e) {
            OyIbF7L6XB oyIbF7L6XB = this.dataSpec;
            int i4 = C1919OooOo0o.HISPj7KHQ7;
            throw HttpDataSource$HttpDataSourceException.createForIOException(e, oyIbF7L6XB, 2);
        }
    }
}
