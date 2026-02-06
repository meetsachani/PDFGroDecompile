package oOOO0O0O.o0O0o0o;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import java.text.ParseException;
import java.util.Date;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OO00o.C3960Wja3o2vx62;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OOooO0.C4492BsUTWEAMAI;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0o0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3848DxDJysLV5r extends C3856eyd3OXAZgV {
    public static final C3848DxDJysLV5r BsUTWEAMAI = new C3848DxDJysLV5r(3);
    public static final C3848DxDJysLV5r DxDJysLV5r = new C3848DxDJysLV5r(2);
    public static final C3848DxDJysLV5r R7N8DF4OVS = new C3848DxDJysLV5r(4);
    public static final C3848DxDJysLV5r Wja3o2vx62 = new C3848DxDJysLV5r(0);
    public static final C3848DxDJysLV5r cWbN6pumKk = new C3848DxDJysLV5r(5);
    public static final C3848DxDJysLV5r eyd3OXAZgV = new C3848DxDJysLV5r(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3848DxDJysLV5r(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        switch (this.HISPj7KHQ7) {
            case 0:
                eyd3oxazgv.eyd3OXAZgV(((Boolean) obj).booleanValue());
                return;
            case 1:
                eyd3oxazgv.Oooo0o(C3850OooO00o.HISPj7KHQ7((Date) obj));
                return;
            case 2:
                eyd3oxazgv.OooOOO(((Double) obj).doubleValue());
                return;
            case 3:
                eyd3oxazgv.OooOOOo(((Long) obj).longValue());
                return;
            case 4:
                eyd3oxazgv.Oooo0o((String) obj);
                return;
            default:
                Void voidR = (Void) obj;
                eyd3oxazgv.OooO0oo();
                return;
        }
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        boolean z;
        double d;
        long j;
        switch (this.HISPj7KHQ7) {
            case 0:
                dxDJysLV5r.getClass();
                JsonToken jsonToken = ((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO;
                if (jsonToken == JsonToken.VALUE_TRUE) {
                    z = true;
                } else if (jsonToken == JsonToken.VALUE_FALSE) {
                    z = false;
                } else {
                    throw new JsonParseException(dxDJysLV5r, "Current token (" + jsonToken + ") not of boolean type");
                }
                dxDJysLV5r.OyIbF7L6XB();
                return Boolean.valueOf(z);
            case 1:
                String SJowARcXwM = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                dxDJysLV5r.OyIbF7L6XB();
                try {
                    return C3850OooO00o.Wja3o2vx62(SJowARcXwM);
                } catch (ParseException e) {
                    throw new JsonParseException(dxDJysLV5r, C2371HISPj7KHQ7.OooOOO0("Malformed timestamp: '", SJowARcXwM, "'").toString(), (Throwable) e);
                }
            case 2:
                C3960Wja3o2vx62 wja3o2vx62 = (C3960Wja3o2vx62) dxDJysLV5r;
                int i = wja3o2vx62.o0000oO0;
                if ((i & 8) == 0) {
                    if (i == 0) {
                        wja3o2vx62.Oooo0o(8);
                    }
                    int i2 = wja3o2vx62.o0000oO0;
                    if ((i2 & 8) == 0) {
                        if ((i2 & 16) != 0) {
                            d = wja3o2vx62.o0000oOO.doubleValue();
                        } else if ((i2 & 4) != 0) {
                            d = wja3o2vx62.o0000oOo.doubleValue();
                        } else if ((i2 & 2) != 0) {
                            d = (double) wja3o2vx62.o000;
                        } else if ((i2 & 1) != 0) {
                            d = (double) wja3o2vx62.o0000ooO;
                        } else {
                            C4492BsUTWEAMAI.eyd3OXAZgV();
                            throw null;
                        }
                        wja3o2vx62.o0000oo0 = d;
                        wja3o2vx62.o0000oO0 |= 8;
                    }
                }
                double d2 = wja3o2vx62.o0000oo0;
                dxDJysLV5r.OyIbF7L6XB();
                return Double.valueOf(d2);
            case 3:
                C3960Wja3o2vx62 wja3o2vx622 = (C3960Wja3o2vx62) dxDJysLV5r;
                int i3 = wja3o2vx622.o0000oO0;
                if ((i3 & 2) == 0) {
                    if (i3 == 0) {
                        wja3o2vx622.Oooo0o(2);
                    }
                    int i4 = wja3o2vx622.o0000oO0;
                    if ((i4 & 2) == 0) {
                        if ((i4 & 1) != 0) {
                            j = (long) wja3o2vx622.o0000ooO;
                        } else if ((i4 & 4) != 0) {
                            if (C3960Wja3o2vx62.o000O0.compareTo(wja3o2vx622.o0000oOo) <= 0) {
                                if (C3960Wja3o2vx62.o000O00O.compareTo(wja3o2vx622.o0000oOo) >= 0) {
                                    j = wja3o2vx622.o0000oOo.longValue();
                                }
                            }
                            wja3o2vx622.o0OOO0o();
                            throw null;
                        } else if ((i4 & 8) != 0) {
                            double d3 = wja3o2vx622.o0000oo0;
                            if (d3 < -9.223372036854776E18d || d3 > 9.223372036854776E18d) {
                                wja3o2vx622.o0OOO0o();
                                throw null;
                            }
                            j = (long) d3;
                        } else if ((i4 & 16) == 0) {
                            C4492BsUTWEAMAI.eyd3OXAZgV();
                            throw null;
                        } else if (C3960Wja3o2vx62.o000O00.compareTo(wja3o2vx622.o0000oOO) > 0 || C3960Wja3o2vx62.o000Oo0.compareTo(wja3o2vx622.o0000oOO) < 0) {
                            wja3o2vx622.o0OOO0o();
                            throw null;
                        } else {
                            j = wja3o2vx622.o0000oOO.longValue();
                        }
                        wja3o2vx622.o000 = j;
                        wja3o2vx622.o0000oO0 |= 2;
                    }
                }
                long j2 = wja3o2vx622.o000;
                dxDJysLV5r.OyIbF7L6XB();
                return Long.valueOf(j2);
            case 4:
                String SJowARcXwM2 = C3856eyd3OXAZgV.SJowARcXwM(dxDJysLV5r);
                dxDJysLV5r.OyIbF7L6XB();
                return SJowARcXwM2;
            default:
                C3856eyd3OXAZgV.OooO0O0(dxDJysLV5r);
                return null;
        }
    }
}
