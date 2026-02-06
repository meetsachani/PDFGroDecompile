package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.MapFieldLite;
import java.util.Map;

/* renamed from: oOOO0O0O.o000oOoo.OoooO0O  reason: case insensitive filesystem */
public final class C1718OoooO0O implements C1716OoooO0 {
    public final MapFieldLite BsUTWEAMAI(Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapFieldLite mapFieldLite2 = (MapFieldLite) obj2;
        if (!mapFieldLite2.isEmpty()) {
            if (!mapFieldLite.isMutable()) {
                mapFieldLite = mapFieldLite.mutableCopy();
            }
            mapFieldLite.mergeFrom(mapFieldLite2);
        }
        return mapFieldLite;
    }

    public final boolean DxDJysLV5r(Object obj) {
        return !((MapFieldLite) obj).isMutable();
    }

    public final C1704Oooo HISPj7KHQ7(Object obj) {
        return ((C1717OoooO00) obj).eyd3OXAZgV();
    }

    public final MapFieldLite R7N8DF4OVS() {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    public final MapFieldLite Wja3o2vx62(Object obj) {
        return (MapFieldLite) obj;
    }

    public final Object cWbN6pumKk(Object obj) {
        ((MapFieldLite) obj).makeImmutable();
        return obj;
    }

    public final int eyd3OXAZgV(int i, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        C1717OoooO00 ooooO00 = (C1717OoooO00) obj2;
        int i2 = 0;
        if (!mapFieldLite.isEmpty()) {
            for (Map.Entry entry : mapFieldLite.entrySet()) {
                i2 += ooooO00.HISPj7KHQ7(i, entry.getKey(), entry.getValue());
            }
        }
        return i2;
    }
}
