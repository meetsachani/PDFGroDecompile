package oOOO0O0O.oOOOOoo;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.Oooo000  reason: case insensitive filesystem */
public final class C9352Oooo000 implements C9369OoooOoO {
    private final Gson gson;

    public C9352Oooo000(Gson gson2) {
        this.gson = gson2;
    }

    public final Object HISPj7KHQ7(Class cls, Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (!C7545DxDJysLV5r.HISPj7KHQ7(str)) {
                return null;
            }
            try {
                return this.gson.fromJson(str, cls);
            } catch (JsonSyntaxException unused) {
                C7543eyd3OXAZgV.Wja3o2vx62("GsonSerializer", "Unable to deserialize String into object of type %s", cls.getSimpleName());
                return null;
            }
        } else if (obj instanceof JsonElement) {
            try {
                return this.gson.fromJson((JsonElement) obj, cls);
            } catch (JsonSyntaxException e) {
                C7543eyd3OXAZgV.Wja3o2vx62("GsonSerializer", "Unable to deserialize JsonElement into object of type %s", cls.getSimpleName(), e);
                return null;
            }
        } else {
            C7543eyd3OXAZgV.Wja3o2vx62("GsonSerializer", "Unable to deserialize the provided object into %s", cls.getSimpleName());
            return null;
        }
    }

    public final String serialize(Object obj) {
        return this.gson.toJson(obj);
    }
}
