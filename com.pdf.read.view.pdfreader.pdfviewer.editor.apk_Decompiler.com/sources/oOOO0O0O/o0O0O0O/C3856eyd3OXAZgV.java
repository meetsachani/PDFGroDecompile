package oOOO0O0O.o0O0o0o;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OO00o.C3959HISPj7KHQ7;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C3856eyd3OXAZgV {
    private static final Charset a = Charset.forName(C.UTF8_NAME);

    public static void OooO00o(C4736DxDJysLV5r dxDJysLV5r) {
        if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.END_OBJECT) {
            dxDJysLV5r.OyIbF7L6XB();
            return;
        }
        throw new JsonParseException(dxDJysLV5r, "expected end of object value.");
    }

    public static void OooO0O0(C4736DxDJysLV5r dxDJysLV5r) {
        C3961eyd3OXAZgV eyd3oxazgv = (C3961eyd3OXAZgV) dxDJysLV5r;
        if (eyd3oxazgv.o0000OO.isStructStart()) {
            dxDJysLV5r.OooO0O0();
        } else if (!eyd3oxazgv.o0000OO.isScalarValue()) {
            throw new JsonParseException(dxDJysLV5r, "Can't skip JSON value token: " + eyd3oxazgv.o0000OO);
        }
        dxDJysLV5r.OyIbF7L6XB();
    }

    public static void OooO0OO(C4736DxDJysLV5r dxDJysLV5r) {
        while (true) {
            C3961eyd3OXAZgV eyd3oxazgv = (C3961eyd3OXAZgV) dxDJysLV5r;
            JsonToken jsonToken = eyd3oxazgv.o0000OO;
            if (jsonToken != null && !jsonToken.isStructEnd()) {
                if (eyd3oxazgv.o0000OO.isStructStart()) {
                    dxDJysLV5r.OooO0O0();
                } else {
                    JsonToken jsonToken2 = eyd3oxazgv.o0000OO;
                    if (jsonToken2 != JsonToken.FIELD_NAME && !jsonToken2.isScalarValue()) {
                        throw new JsonParseException(dxDJysLV5r, "Can't skip token: " + eyd3oxazgv.o0000OO);
                    }
                    dxDJysLV5r.OyIbF7L6XB();
                }
            } else {
                return;
            }
        }
    }

    public static void OyIbF7L6XB(C4736DxDJysLV5r dxDJysLV5r) {
        if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.START_OBJECT) {
            dxDJysLV5r.OyIbF7L6XB();
            return;
        }
        throw new JsonParseException(dxDJysLV5r, "expected object value.");
    }

    public static void R7N8DF4OVS(C4736DxDJysLV5r dxDJysLV5r, String str) {
        C3961eyd3OXAZgV eyd3oxazgv = (C3961eyd3OXAZgV) dxDJysLV5r;
        if (eyd3oxazgv.o0000OO != JsonToken.FIELD_NAME) {
            throw new JsonParseException(dxDJysLV5r, "expected field name, but was: " + eyd3oxazgv.o0000OO);
        } else if (str.equals(dxDJysLV5r.eyd3OXAZgV())) {
            dxDJysLV5r.OyIbF7L6XB();
        } else {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("expected field '", str, "', but was: '");
            OooOOO0.append(dxDJysLV5r.eyd3OXAZgV());
            OooOOO0.append("'");
            throw new JsonParseException(dxDJysLV5r, OooOOO0.toString());
        }
    }

    public static String SJowARcXwM(C4736DxDJysLV5r dxDJysLV5r) {
        if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.VALUE_STRING) {
            return dxDJysLV5r.DxDJysLV5r();
        }
        throw new JsonParseException(dxDJysLV5r, "expected string value, but was " + ((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO);
    }

    public abstract void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv);

    public final void DxDJysLV5r(Object obj, ByteArrayOutputStream byteArrayOutputStream, boolean z) {
        C4741eyd3OXAZgV createGenerator = C3850OooO00o.HISPj7KHQ7.createGenerator((OutputStream) byteArrayOutputStream);
        if (z) {
            C3959HISPj7KHQ7 hISPj7KHQ7 = (C3959HISPj7KHQ7) createGenerator;
            if (hISPj7KHQ7.o0000OO0 == null) {
                hISPj7KHQ7.o0000OO0 = new DefaultPrettyPrinter();
            }
        }
        try {
            BsUTWEAMAI(obj, createGenerator);
            createGenerator.flush();
        } catch (JsonGenerationException e) {
            throw new IllegalStateException("Impossible JSON generation exception", e);
        }
    }

    public final Object HISPj7KHQ7(InputStream inputStream) {
        C4736DxDJysLV5r createParser = C3850OooO00o.HISPj7KHQ7.createParser(inputStream);
        createParser.OyIbF7L6XB();
        return cWbN6pumKk(createParser);
    }

    public final Object Wja3o2vx62(String str) {
        try {
            C4736DxDJysLV5r createParser = C3850OooO00o.HISPj7KHQ7.createParser(str);
            createParser.OyIbF7L6XB();
            return cWbN6pumKk(createParser);
        } catch (JsonParseException e) {
            throw e;
        } catch (IOException e2) {
            throw new IllegalStateException("Impossible I/O exception", e2);
        }
    }

    public abstract Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r);

    public final String eyd3OXAZgV(Object obj, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DxDJysLV5r(obj, byteArrayOutputStream, z);
            return new String(byteArrayOutputStream.toByteArray(), a);
        } catch (JsonGenerationException e) {
            throw new IllegalStateException("Impossible JSON exception", e);
        } catch (IOException e2) {
            throw new IllegalStateException("Impossible I/O exception", e2);
        }
    }
}
