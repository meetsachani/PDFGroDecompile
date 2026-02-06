package oOOO0O0O.o0OO00o;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser$Feature;
import com.fasterxml.jackson.core.JsonToken;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import java.math.BigDecimal;
import java.math.BigInteger;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OO0O0.Wja3o2vx62;
import oOOO0O0O.o0OO0O0O.eyd3OXAZgV;
import oOOO0O0O.o0OOooO0.C4493DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;

/* renamed from: oOOO0O0O.o0OO00o.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C3960Wja3o2vx62 extends C3961eyd3OXAZgV {
    public static final BigInteger o000O0;
    public static final BigDecimal o000O00;
    public static final BigInteger o000O00O;
    public static final BigDecimal o000Oo0;
    public long o000;
    public boolean o0000OOO;
    public long o0000OOo;
    public int o0000Oo;
    public int o0000Oo0 = 1;
    public int o0000OoO;
    public JsonToken o0000o;
    public int o0000o0;
    public int o0000o0O;
    public final Wja3o2vx62 o0000o0o;
    public int o0000oO0 = 0;
    public BigDecimal o0000oOO;
    public BigInteger o0000oOo;
    public double o0000oo0;
    public int o0000ooO;
    public boolean o000O000;
    public int o000O0O = 1;
    public final C4493DxDJysLV5r o000O0o;
    public eyd3OXAZgV o000OoO;
    public int o000Ooo;

    static {
        BigInteger valueOf = BigInteger.valueOf(-2147483648L);
        BigInteger valueOf2 = BigInteger.valueOf(2147483647L);
        BigInteger valueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        o000O0 = valueOf3;
        BigInteger valueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        o000O00O = valueOf4;
        o000O00 = new BigDecimal(valueOf3);
        o000Oo0 = new BigDecimal(valueOf4);
        new BigDecimal(valueOf);
        new BigDecimal(valueOf2);
    }

    public C3960Wja3o2vx62(Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = i;
        this.o0000o0o = wja3o2vx62;
        this.o000O0o = new C4493DxDJysLV5r(wja3o2vx62.HISPj7KHQ7);
        this.o000OoO = new eyd3OXAZgV((eyd3OXAZgV) null, JsonParser$Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i) ? new BsUTWEAMAI(this) : null, 0, 1, 0);
    }

    public final void OooOOO() {
        if (!this.o000OoO.DxDJysLV5r()) {
            StringBuilder sb = new StringBuilder(": expected close marker for ");
            sb.append(this.o000OoO.HISPj7KHQ7());
            sb.append(" (from ");
            eyd3OXAZgV eyd3oxazgv = this.o000OoO;
            Object obj = this.o0000o0o.R7N8DF4OVS;
            eyd3oxazgv.getClass();
            sb.append(new JsonLocation(obj, -1, eyd3oxazgv.cWbN6pumKk, eyd3oxazgv.DxDJysLV5r));
            sb.append(")");
            OooOo0o(sb.toString());
            throw null;
        }
    }

    public final void Oooo0o(int i) {
        JsonToken jsonToken = this.o0000OO;
        JsonToken jsonToken2 = JsonToken.VALUE_NUMBER_INT;
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        if (jsonToken == jsonToken2) {
            char[] OooO0OO = dxDJysLV5r.OooO0OO();
            int OooO0Oo = dxDJysLV5r.OooO0Oo();
            int i2 = this.o0000o0O;
            if (this.o000O000) {
                OooO0Oo++;
            }
            if (i2 <= 9) {
                int Wja3o2vx62 = oOOO0O0O.o0OO0O0.BsUTWEAMAI.Wja3o2vx62(OooO0Oo, OooO0OO, i2);
                if (this.o000O000) {
                    Wja3o2vx62 = -Wja3o2vx62;
                }
                this.o0000ooO = Wja3o2vx62;
                this.o0000oO0 = 1;
            } else if (i2 <= 18) {
                int i3 = i2 - 9;
                long Wja3o2vx622 = (((long) oOOO0O0O.o0OO0O0.BsUTWEAMAI.Wja3o2vx62(OooO0Oo, OooO0OO, i3)) * C.NANOS_PER_SECOND) + ((long) oOOO0O0O.o0OO0O0.BsUTWEAMAI.Wja3o2vx62(OooO0Oo + i3, OooO0OO, 9));
                boolean z = this.o000O000;
                if (z) {
                    Wja3o2vx622 = -Wja3o2vx622;
                }
                if (i2 == 10) {
                    if (z) {
                        if (Wja3o2vx622 >= -2147483648L) {
                            this.o0000ooO = (int) Wja3o2vx622;
                            this.o0000oO0 = 1;
                            return;
                        }
                    } else if (Wja3o2vx622 <= 2147483647L) {
                        this.o0000ooO = (int) Wja3o2vx622;
                        this.o0000oO0 = 1;
                        return;
                    }
                }
                this.o000 = Wja3o2vx622;
                this.o0000oO0 = 2;
            } else {
                String BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI();
                try {
                    String str = this.o000O000 ? oOOO0O0O.o0OO0O0.BsUTWEAMAI.Wja3o2vx62 : oOOO0O0O.o0OO0O0.BsUTWEAMAI.HISPj7KHQ7;
                    int length = str.length();
                    if (i2 >= length) {
                        if (i2 <= length) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length) {
                                    break;
                                }
                                int charAt = OooO0OO[OooO0Oo + i4] - str.charAt(i4);
                                if (charAt == 0) {
                                    i4++;
                                } else if (charAt < 0) {
                                }
                            }
                        }
                        this.o0000oOo = new BigInteger(BsUTWEAMAI);
                        this.o0000oO0 = 4;
                        return;
                    }
                    this.o000 = Long.parseLong(BsUTWEAMAI);
                    this.o0000oO0 = 2;
                } catch (NumberFormatException e) {
                    throw new JsonParseException((C4736DxDJysLV5r) this, OooOOO0.OooO00o("Malformed numeric value '", BsUTWEAMAI, "'"), (Throwable) e);
                }
            }
        } else if (jsonToken != JsonToken.VALUE_NUMBER_FLOAT) {
            OooOOoo("Current token (" + this.o0000OO + ") not numeric, can not use numeric value accessors");
            throw null;
        } else if (i == 16) {
            try {
                this.o0000oOO = dxDJysLV5r.DxDJysLV5r();
                this.o0000oO0 = 16;
            } catch (NumberFormatException e2) {
                throw new JsonParseException((C4736DxDJysLV5r) this, "Malformed numeric value '" + dxDJysLV5r.BsUTWEAMAI() + "'", (Throwable) e2);
            }
        } else {
            String BsUTWEAMAI2 = dxDJysLV5r.BsUTWEAMAI();
            String str2 = oOOO0O0O.o0OO0O0.BsUTWEAMAI.HISPj7KHQ7;
            this.o0000oo0 = "2.2250738585072012e-308".equals(BsUTWEAMAI2) ? Double.MIN_VALUE : Double.parseDouble(BsUTWEAMAI2);
            this.o0000oO0 = 8;
        }
    }

    public abstract void Oooo0o0();

    public void OoooO00() {
        this.o000O0o.OooO0o0();
    }

    public abstract boolean OoooOoO();

    public final void close() {
        if (!this.o0000OOO) {
            this.o0000OOO = true;
            try {
                Oooo0o0();
            } finally {
                OoooO00();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r2.o000OoO.SJowARcXwM;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String eyd3OXAZgV() {
        /*
            r2 = this;
            com.fasterxml.jackson.core.JsonToken r0 = r2.o0000OO
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.START_OBJECT
            if (r0 == r1) goto L_0x000a
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.START_ARRAY
            if (r0 != r1) goto L_0x0013
        L_0x000a:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r2.o000OoO
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.SJowARcXwM
            if (r0 == 0) goto L_0x0013
            java.lang.String r0 = r0.BsUTWEAMAI
            return r0
        L_0x0013:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r2.o000OoO
            java.lang.String r0 = r0.BsUTWEAMAI
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO00o.C3960Wja3o2vx62.eyd3OXAZgV():java.lang.String");
    }

    public final JsonToken o000000(int i, boolean z) {
        this.o000O000 = z;
        this.o0000o0O = i;
        this.o0000oO0 = 0;
        return JsonToken.VALUE_NUMBER_INT;
    }

    public final void o000oOoO(char c, int i) {
        StringBuilder sb = new StringBuilder("");
        eyd3OXAZgV eyd3oxazgv = this.o000OoO;
        Object obj = this.o0000o0o.R7N8DF4OVS;
        eyd3oxazgv.getClass();
        sb.append(new JsonLocation(obj, -1, eyd3oxazgv.cWbN6pumKk, eyd3oxazgv.DxDJysLV5r));
        String sb2 = sb.toString();
        OooOOoo("Unexpected close marker '" + ((char) i) + "': expected '" + c + "' (for " + this.o000OoO.HISPj7KHQ7() + " starting at " + sb2 + ")");
        throw null;
    }

    public final void o00ooo() {
        if (!OoooOoO()) {
            OooOo0o(" in " + this.o0000OO);
            throw null;
        }
    }

    public final JsonToken o0O0O00(String str, double d) {
        this.o000O0o.OooO0oo(str);
        this.o0000oo0 = d;
        this.o0000oO0 = 8;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    public final void o0OOO0o() {
        OooOOoo("Numeric value (" + DxDJysLV5r() + ") out of range of long (-9223372036854775808 - 9223372036854775807)");
        throw null;
    }

    public final void o0Oo0oo(int i, String str) {
        OooOOoo(("Unexpected character (" + C3961eyd3OXAZgV.OooO0oo(i) + ") in numeric value") + ": " + str);
        throw null;
    }
}
