package oOOO0O0O.oOOOOoo;

import android.util.Base64;
import java.nio.charset.Charset;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOOOOoo.o000000o  reason: case insensitive filesystem */
public final class C9386o000000o implements C9369OoooOoO {
    private C9369OoooOoO jsonSerializer;

    public C9386o000000o(C9369OoooOoO ooooOoO) {
        this.jsonSerializer = ooooOoO;
    }

    public final Object HISPj7KHQ7(Class cls, Object obj) {
        if (obj instanceof String) {
            return this.jsonSerializer.HISPj7KHQ7(cls, new String(Base64.decode((String) obj, 2)));
        }
        C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskBase64Serializer", "Data was not of type string. Cannot deserialize. Returning null.", new Object[0]);
        return null;
    }

    public final String serialize(Object obj) {
        String serialize = this.jsonSerializer.serialize(obj);
        if (serialize != null) {
            return Base64.encodeToString(serialize.getBytes(Charset.defaultCharset()), 2);
        }
        return null;
    }
}
