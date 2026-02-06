package oOOO0O0O.o0O0o0o;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonToken;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OO00o.C3961eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0o0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3847BsUTWEAMAI extends C3856eyd3OXAZgV {
    private final C3856eyd3OXAZgV a;

    public C3847BsUTWEAMAI(C3856eyd3OXAZgV eyd3oxazgv) {
        this.a = eyd3oxazgv;
    }

    public final void BsUTWEAMAI(Object obj, C4741eyd3OXAZgV eyd3oxazgv) {
        List<Object> list = (List) obj;
        list.size();
        eyd3oxazgv.Oooo00O();
        for (Object BsUTWEAMAI : list) {
            this.a.BsUTWEAMAI(BsUTWEAMAI, eyd3oxazgv);
        }
        eyd3oxazgv.DxDJysLV5r();
    }

    public final Object cWbN6pumKk(C4736DxDJysLV5r dxDJysLV5r) {
        JsonToken jsonToken;
        JsonToken jsonToken2;
        if (((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO == JsonToken.START_ARRAY) {
            dxDJysLV5r.OyIbF7L6XB();
            ArrayList arrayList = new ArrayList();
            while (true) {
                jsonToken = ((C3961eyd3OXAZgV) dxDJysLV5r).o0000OO;
                jsonToken2 = JsonToken.END_ARRAY;
                if (jsonToken == jsonToken2) {
                    break;
                }
                arrayList.add(this.a.cWbN6pumKk(dxDJysLV5r));
            }
            if (jsonToken == jsonToken2) {
                dxDJysLV5r.OyIbF7L6XB();
                return arrayList;
            }
            throw new JsonParseException(dxDJysLV5r, "expected end of array value.");
        }
        throw new JsonParseException(dxDJysLV5r, "expected array value.");
    }
}
