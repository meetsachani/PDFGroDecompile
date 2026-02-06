package oOOO0O0O.oOo0000O;

import com.ironsource.dc;
import java.nio.charset.Charset;
import java.util.Locale;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7592OoooO;
import oOOO0O0O.oO00ooOo.C7596OoooOO0;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000oOoO;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooOo.o0OOO0o;
import oOOO0O0O.oO00ooOo.o0ooOOo;
import oOOO0O0O.oO00ooo0.OooO;
import oOOO0O0O.oO00ooo0.OooO0O0;
import okhttp3.internal.http2.Header;

/* renamed from: oOOO0O0O.oOo0000O.o0ooOO0  reason: case insensitive filesystem */
public abstract class C9730o0ooOO0 extends C9649Wja3o2vx62 {
    private static final o0ooOOo HTTP2_STATUS;
    private static final C7592OoooO HTTP_STATUS_MARSHALLER;
    private Charset errorCharset = C5391OyIbF7L6XB.eyd3OXAZgV;
    private boolean headersReceived;
    private C7622o0000oO transportError;
    private o0OO00O transportErrorMetadata;

    static {
        C9674o000O0oo o000o0oo = new C9674o000O0oo(10);
        HTTP_STATUS_MARSHALLER = o000o0oo;
        HTTP2_STATUS = C7596OoooOO0.HISPj7KHQ7(Header.RESPONSE_STATUS_UTF8, o000o0oo);
    }

    public C9730o0ooOO0(int i, o00O0OOO o00o0ooo, C9724o00O0o00 o00o0o00) {
        super(i, o00o0ooo, o00o0o00);
    }

    public static Charset OooOo0(o0OO00O o0oo00o) {
        String str = (String) o0oo00o.DxDJysLV5r(oo000o.cWbN6pumKk);
        if (str != null) {
            String[] split = str.split("charset=", 2);
            try {
                return Charset.forName(split[split.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return C5391OyIbF7L6XB.eyd3OXAZgV;
    }

    public static C7622o0000oO OooOoO0(o0OO00O o0oo00o) {
        char charAt;
        Integer num = (Integer) o0oo00o.DxDJysLV5r(HTTP2_STATUS);
        if (num == null) {
            return C7622o0000oO.OyIbF7L6XB.OooO0OO("Missing HTTP status code");
        }
        String str = (String) o0oo00o.DxDJysLV5r(oo000o.cWbN6pumKk);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (charAt = lowerCase.charAt(16)) == '+' || charAt == ';')) {
                return null;
            }
        }
        C7622o0000oO SJowARcXwM = oo000o.SJowARcXwM(num.intValue());
        return SJowARcXwM.eyd3OXAZgV("invalid content-type: " + str);
    }

    public final void OooOo(o0OO00O o0oo00o) {
        C7622o0000oO o0000oo;
        if (this.transportError == null && !this.headersReceived) {
            C7622o0000oO OooOoO0 = OooOoO0(o0oo00o);
            this.transportError = OooOoO0;
            if (OooOoO0 != null) {
                this.transportErrorMetadata = o0oo00o;
            }
        }
        C7622o0000oO o0000oo2 = this.transportError;
        if (o0000oo2 != null) {
            C7622o0000oO eyd3OXAZgV = o0000oo2.eyd3OXAZgV("trailers: " + o0oo00o);
            this.transportError = eyd3OXAZgV;
            ((OooO0O0) this).OooOoo(eyd3OXAZgV, this.transportErrorMetadata, false);
            return;
        }
        o0OOO0o o0ooo0o = o000oOoO.Wja3o2vx62;
        C7622o0000oO o0000oo3 = (C7622o0000oO) o0oo00o.DxDJysLV5r(o0ooo0o);
        if (o0000oo3 != null) {
            o0000oo = o0000oo3.OooO0OO((String) o0oo00o.DxDJysLV5r(o000oOoO.HISPj7KHQ7));
        } else if (this.headersReceived) {
            o0000oo = C7622o0000oO.eyd3OXAZgV.OooO0OO("missing GRPC status in response");
        } else {
            Integer num = (Integer) o0oo00o.DxDJysLV5r(HTTP2_STATUS);
            o0000oo = (num != null ? oo000o.SJowARcXwM(num.intValue()) : C7622o0000oO.OyIbF7L6XB.OooO0OO("missing HTTP status code")).eyd3OXAZgV("missing GRPC status, inferred error from HTTP status code");
        }
        o0oo00o.Wja3o2vx62(HTTP2_STATUS);
        o0oo00o.Wja3o2vx62(o0ooo0o);
        o0oo00o.Wja3o2vx62(o000oOoO.HISPj7KHQ7);
        OooOOOo(o0000oo, o0oo00o);
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    /* JADX WARNING: type inference failed for: r7v5, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void OooOo0O(OooO oooO, boolean z) {
        C7622o0000oO o0000oo = this.transportError;
        if (o0000oo != null) {
            Charset charset = this.errorCharset;
            int i = C9693o000o0O0.HISPj7KHQ7;
            C5505OooOOO0.OoooO0O(charset, dc.M);
            int OooO0OO = oooO.OooO0OO();
            byte[] bArr = new byte[OooO0OO];
            oooO.o00oO0O(bArr, 0, OooO0OO);
            this.transportError = o0000oo.eyd3OXAZgV("DATA-----------------------------\n".concat(new String(bArr, charset)));
            oooO.close();
            if (this.transportError.OyIbF7L6XB().length() > 1000 || z) {
                ((OooO0O0) this).OooOoo(this.transportError, this.transportErrorMetadata, false);
            }
        } else if (!this.headersReceived) {
            ((OooO0O0) this).OooOoo(C7622o0000oO.OyIbF7L6XB.OooO0OO("headers not received before payload"), new Object(), false);
        } else {
            int OooO0OO2 = oooO.OooO0OO();
            OooOOO(oooO);
            if (z) {
                if (OooO0OO2 > 0) {
                    this.transportError = C7622o0000oO.OyIbF7L6XB.OooO0OO("Received unexpected EOS on non-empty DATA frame from server");
                } else {
                    this.transportError = C7622o0000oO.OyIbF7L6XB.OooO0OO("Received unexpected EOS on empty DATA frame from server");
                }
                ? obj = new Object();
                this.transportErrorMetadata = obj;
                OooOo00(this.transportError, obj, false);
            }
        }
    }

    public final void OooOo0o(o0OO00O o0oo00o) {
        C7622o0000oO o0000oo = this.transportError;
        if (o0000oo != null) {
            this.transportError = o0000oo.eyd3OXAZgV("headers: " + o0oo00o);
            return;
        }
        try {
            if (this.headersReceived) {
                C7622o0000oO OooO0OO = C7622o0000oO.OyIbF7L6XB.OooO0OO("Received headers twice");
                this.transportError = OooO0OO;
                this.transportError = OooO0OO.eyd3OXAZgV("headers: " + o0oo00o);
                this.transportErrorMetadata = o0oo00o;
                this.errorCharset = OooOo0(o0oo00o);
                return;
            }
            o0ooOOo o0ooooo = HTTP2_STATUS;
            Integer num = (Integer) o0oo00o.DxDJysLV5r(o0ooooo);
            if (num == null || num.intValue() < 100 || num.intValue() >= 200) {
                this.headersReceived = true;
                C7622o0000oO OooOoO0 = OooOoO0(o0oo00o);
                this.transportError = OooOoO0;
                if (OooOoO0 != null) {
                    this.transportError = OooOoO0.eyd3OXAZgV("headers: " + o0oo00o);
                    this.transportErrorMetadata = o0oo00o;
                    this.errorCharset = OooOo0(o0oo00o);
                    return;
                }
                o0oo00o.Wja3o2vx62(o0ooooo);
                o0oo00o.Wja3o2vx62(o000oOoO.Wja3o2vx62);
                o0oo00o.Wja3o2vx62(o000oOoO.HISPj7KHQ7);
                OooOOOO(o0oo00o);
                C7622o0000oO o0000oo2 = this.transportError;
                if (o0000oo2 != null) {
                    this.transportError = o0000oo2.eyd3OXAZgV("headers: " + o0oo00o);
                    this.transportErrorMetadata = o0oo00o;
                    this.errorCharset = OooOo0(o0oo00o);
                }
            }
        } finally {
            C7622o0000oO o0000oo3 = this.transportError;
            if (o0000oo3 != null) {
                this.transportError = o0000oo3.eyd3OXAZgV("headers: " + o0oo00o);
                this.transportErrorMetadata = o0oo00o;
                this.errorCharset = OooOo0(o0oo00o);
            }
        }
    }
}
