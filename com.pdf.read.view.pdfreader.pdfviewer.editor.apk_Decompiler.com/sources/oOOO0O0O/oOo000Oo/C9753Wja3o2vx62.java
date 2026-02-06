package oOOO0O0O.oOo000oo;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import okhttp3.internal.http2.Header;
import okio.ByteString;

/* renamed from: oOOO0O0O.oOo000oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9753Wja3o2vx62 {
    public static final ByteString BsUTWEAMAI = ByteString.encodeUtf8(Header.TARGET_METHOD_UTF8);
    public static final ByteString DxDJysLV5r = ByteString.encodeUtf8(Header.RESPONSE_STATUS_UTF8);
    public static final ByteString R7N8DF4OVS = ByteString.encodeUtf8(Header.TARGET_PATH_UTF8);
    public static final ByteString SJowARcXwM = ByteString.encodeUtf8(Header.TARGET_AUTHORITY_UTF8);
    public static final ByteString cWbN6pumKk = ByteString.encodeUtf8(Header.TARGET_SCHEME_UTF8);
    public final ByteString HISPj7KHQ7;
    public final ByteString Wja3o2vx62;
    public final int eyd3OXAZgV;

    static {
        ByteString.encodeUtf8(":host");
        ByteString.encodeUtf8(":version");
    }

    public C9753Wja3o2vx62(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9753Wja3o2vx62)) {
            return false;
        }
        C9753Wja3o2vx62 wja3o2vx62 = (C9753Wja3o2vx62) obj;
        return this.HISPj7KHQ7.equals(wja3o2vx62.HISPj7KHQ7) && this.Wja3o2vx62.equals(wja3o2vx62.Wja3o2vx62);
    }

    public final int hashCode() {
        return this.Wja3o2vx62.hashCode() + ((this.HISPj7KHQ7.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public final String toString() {
        return C0810OooO0o.OooO0oo(this.HISPj7KHQ7.utf8(), ": ", this.Wja3o2vx62.utf8());
    }

    public C9753Wja3o2vx62(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public C9753Wja3o2vx62(ByteString byteString, ByteString byteString2) {
        this.HISPj7KHQ7 = byteString;
        this.Wja3o2vx62 = byteString2;
        this.eyd3OXAZgV = byteString2.size() + byteString.size() + 32;
    }
}
