package oOOO0O0O.o0O00Ooo;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00Ooo.OooOOo  reason: case insensitive filesystem */
public final class C3670OooOOo implements C4724BsUTWEAMAI {
    private static final String ALLOWED_URI_CHARS = "@#&=*+-_.,:!?()/~'%;$";
    @Nullable
    private volatile byte[] cacheKeyBytes;
    private int hashCode;
    private final C3672OooOOoo headers;
    @Nullable
    private String safeStringUrl;
    @Nullable
    private URL safeUrl;
    @Nullable
    private final String stringUrl;
    @Nullable
    private final URL url;

    public C3670OooOOo(URL url2) {
        C3674OooOo0O oooOo0O = C3672OooOOoo.HISPj7KHQ7;
        C8368OooOo0o.OooOOo0(url2, "Argument must not be null");
        this.url = url2;
        this.stringUrl = null;
        C8368OooOo0o.OooOOo0(oooOo0O, "Argument must not be null");
        this.headers = oooOo0O;
    }

    public final URL BsUTWEAMAI() {
        if (this.safeUrl == null) {
            if (TextUtils.isEmpty(this.safeStringUrl)) {
                String str = this.stringUrl;
                if (TextUtils.isEmpty(str)) {
                    URL url2 = this.url;
                    C8368OooOo0o.OooOOo0(url2, "Argument must not be null");
                    str = url2.toString();
                }
                this.safeStringUrl = Uri.encode(str, ALLOWED_URI_CHARS);
            }
            this.safeUrl = new URL(this.safeStringUrl);
        }
        return this.safeUrl;
    }

    public final Map DxDJysLV5r() {
        return this.headers.HISPj7KHQ7();
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        if (this.cacheKeyBytes == null) {
            this.cacheKeyBytes = eyd3OXAZgV().getBytes(C4724BsUTWEAMAI.HISPj7KHQ7);
        }
        messageDigest.update(this.cacheKeyBytes);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3670OooOOo)) {
            return false;
        }
        C3670OooOOo oooOOo = (C3670OooOOo) obj;
        return eyd3OXAZgV().equals(oooOOo.eyd3OXAZgV()) && this.headers.equals(oooOOo.headers);
    }

    public final String eyd3OXAZgV() {
        String str = this.stringUrl;
        if (str != null) {
            return str;
        }
        URL url2 = this.url;
        C8368OooOo0o.OooOOo0(url2, "Argument must not be null");
        return url2.toString();
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            int hashCode2 = eyd3OXAZgV().hashCode();
            this.hashCode = hashCode2;
            this.hashCode = this.headers.hashCode() + (hashCode2 * 31);
        }
        return this.hashCode;
    }

    public final String toString() {
        return eyd3OXAZgV();
    }

    public C3670OooOOo(String str, C3674OooOo0O oooOo0O) {
        this.url = null;
        if (!TextUtils.isEmpty(str)) {
            this.stringUrl = str;
            C8368OooOo0o.OooOOo0(oooOo0O, "Argument must not be null");
            this.headers = oooOo0O;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
