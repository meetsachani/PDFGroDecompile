package oOOO0O0O.o0O0o0OO;

import com.ironsource.ko;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: oOOO0O0O.o0O0o0OO.OooO0O0  reason: case insensitive filesystem */
public final class C3837OooO0O0 extends C3834DxDJysLV5r {
    private static final Logger d = Logger.getLogger(C3837OooO0O0.class.getCanonicalName());
    private static volatile boolean e = false;
    public static final C3837OooO0O0 eyd3OXAZgV = new C3837OooO0O0(C3838OyIbF7L6XB.HISPj7KHQ7);
    private final C3838OyIbF7L6XB f;

    public C3837OooO0O0(C3838OyIbF7L6XB oyIbF7L6XB) {
        this.f = oyIbF7L6XB;
    }

    public final C3836OooO00o HISPj7KHQ7(String str, List list) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection(this.f.HISPj7KHQ7());
        httpURLConnection.setConnectTimeout((int) this.f.Wja3o2vx62());
        httpURLConnection.setReadTimeout((int) this.f.eyd3OXAZgV());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setChunkedStreamingMode(16384);
        if (httpURLConnection instanceof HttpsURLConnection) {
            C3842cWbN6pumKk.eyd3OXAZgV((HttpsURLConnection) httpURLConnection);
        } else if (!e) {
            e = true;
            d.warning("Certificate pinning disabled for HTTPS connections. This is likely because your JRE does not return javax.net.ssl.HttpsURLConnection objects for https network connections. Be aware your app may be prone to man-in-the-middle attacks without proper SSL certificate validation. If you are using Google App Engine, please configure DbxRequestConfig to use GoogleAppEngineRequestor.");
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C3835HISPj7KHQ7 hISPj7KHQ7 = (C3835HISPj7KHQ7) it2.next();
            httpURLConnection.addRequestProperty(hISPj7KHQ7.HISPj7KHQ7(), hISPj7KHQ7.Wja3o2vx62());
        }
        httpURLConnection.setRequestMethod(ko.f4878b);
        return new C3836OooO00o(this, httpURLConnection);
    }
}
