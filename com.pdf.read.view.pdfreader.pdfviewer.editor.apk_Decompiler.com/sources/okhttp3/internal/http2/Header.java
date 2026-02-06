package okhttp3.internal.http2;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Header {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final ByteString PSEUDO_PREFIX = C8771OooO0OO.eyd3OXAZgV(":");
    @NotNull
    public static final ByteString RESPONSE_STATUS = C8771OooO0OO.eyd3OXAZgV(RESPONSE_STATUS_UTF8);
    @NotNull
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    @NotNull
    public static final ByteString TARGET_AUTHORITY = C8771OooO0OO.eyd3OXAZgV(TARGET_AUTHORITY_UTF8);
    @NotNull
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    @NotNull
    public static final ByteString TARGET_METHOD = C8771OooO0OO.eyd3OXAZgV(TARGET_METHOD_UTF8);
    @NotNull
    public static final String TARGET_METHOD_UTF8 = ":method";
    @NotNull
    public static final ByteString TARGET_PATH = C8771OooO0OO.eyd3OXAZgV(TARGET_PATH_UTF8);
    @NotNull
    public static final String TARGET_PATH_UTF8 = ":path";
    @NotNull
    public static final ByteString TARGET_SCHEME = C8771OooO0OO.eyd3OXAZgV(TARGET_SCHEME_UTF8);
    @NotNull
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public final int hpackSize;
    @NotNull
    public final ByteString name;
    @NotNull
    public final ByteString value;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        ByteString.Companion.getClass();
    }

    public Header(@NotNull ByteString byteString, @NotNull ByteString byteString2) {
        C8255OooO0o0.OooOOO0(byteString, "name");
        C8255OooO0o0.OooOOO0(byteString2, "value");
        this.name = byteString;
        this.value = byteString2;
        this.hpackSize = byteString2.size() + byteString.size() + 32;
    }

    public static /* synthetic */ Header copy$default(Header header, ByteString byteString, ByteString byteString2, int i, Object obj) {
        if ((i & 1) != 0) {
            byteString = header.name;
        }
        if ((i & 2) != 0) {
            byteString2 = header.value;
        }
        return header.copy(byteString, byteString2);
    }

    @NotNull
    public final ByteString component1() {
        return this.name;
    }

    @NotNull
    public final ByteString component2() {
        return this.value;
    }

    @NotNull
    public final Header copy(@NotNull ByteString byteString, @NotNull ByteString byteString2) {
        C8255OooO0o0.OooOOO0(byteString, "name");
        C8255OooO0o0.OooOOO0(byteString2, "value");
        return new Header(byteString, byteString2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return C8255OooO0o0.OooO0o(this.name, header.name) && C8255OooO0o0.OooO0o(this.value, header.value);
    }

    public int hashCode() {
        return this.value.hashCode() + (this.name.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return this.name.utf8() + ": " + this.value.utf8();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Header(@NotNull String str, @NotNull String str2) {
        this(C8771OooO0OO.eyd3OXAZgV(str), C8771OooO0OO.eyd3OXAZgV(str2));
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "value");
        ByteString.Companion.getClass();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Header(@NotNull ByteString byteString, @NotNull String str) {
        this(byteString, C8771OooO0OO.eyd3OXAZgV(str));
        C8255OooO0o0.OooOOO0(byteString, "name");
        C8255OooO0o0.OooOOO0(str, "value");
        ByteString.Companion.getClass();
    }
}
