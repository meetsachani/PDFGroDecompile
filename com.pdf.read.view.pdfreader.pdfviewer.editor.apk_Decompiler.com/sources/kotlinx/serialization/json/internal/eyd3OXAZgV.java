package kotlinx.serialization.json.internal;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0O.C8723OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    @NotNull
    private static final C8723OooO0o0 JsonDeserializationNamesKey = new Object();
    @NotNull
    private static final C8723OooO0o0 JsonSerializationNamesKey = new Object();

    public static final int BsUTWEAMAI(SerialDescriptor serialDescriptor, C8639Wja3o2vx62 wja3o2vx62, String str, String str2) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "suffix");
        int DxDJysLV5r = DxDJysLV5r(serialDescriptor, wja3o2vx62, str);
        if (DxDJysLV5r != -3) {
            return DxDJysLV5r;
        }
        throw new SerializationException(serialDescriptor.SJowARcXwM() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static final int DxDJysLV5r(SerialDescriptor serialDescriptor, C8639Wja3o2vx62 wja3o2vx62, String str) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(str, "name");
        if (!wja3o2vx62.eyd3OXAZgV().cWbN6pumKk() || !C8255OooO0o0.OooO0o(serialDescriptor.getKind(), C8606OooO00o.HISPj7KHQ7)) {
            R7N8DF4OVS(serialDescriptor, wja3o2vx62);
            int eyd3OXAZgV = serialDescriptor.eyd3OXAZgV(str);
            if (eyd3OXAZgV != -3 || !wja3o2vx62.eyd3OXAZgV().OooO0Oo()) {
                return eyd3OXAZgV;
            }
            Integer num = (Integer) Wja3o2vx62(serialDescriptor, wja3o2vx62).get(str);
            if (num != null) {
                return num.intValue();
            }
            return -3;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        Integer num2 = (Integer) Wja3o2vx62(serialDescriptor, wja3o2vx62).get(lowerCase);
        if (num2 != null) {
            return num2.intValue();
        }
        return -3;
    }

    public static final void HISPj7KHQ7(LinkedHashMap linkedHashMap, SerialDescriptor serialDescriptor, String str, int i) {
        String str2 = C8255OooO0o0.OooO0o(serialDescriptor.getKind(), C8606OooO00o.HISPj7KHQ7) ? "enum value" : "property";
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(i));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + serialDescriptor.BsUTWEAMAI(i) + " is already one of the names for " + str2 + ' ' + serialDescriptor.BsUTWEAMAI(((Number) C8190OooOoO0.HISPj7KHQ7(str, linkedHashMap)).intValue()) + " in " + serialDescriptor);
    }

    public static final void R7N8DF4OVS(SerialDescriptor serialDescriptor, C8639Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        if (C8255OooO0o0.OooO0o(serialDescriptor.getKind(), OooO0OO.HISPj7KHQ7)) {
            wja3o2vx62.eyd3OXAZgV().getClass();
        }
    }

    public static final Map Wja3o2vx62(SerialDescriptor serialDescriptor, C8639Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return (Map) wja3o2vx62.BsUTWEAMAI().Wja3o2vx62(serialDescriptor, JsonDeserializationNamesKey, new JsonNamesMapKt$deserializationNamesMap$1(serialDescriptor, wja3o2vx62));
    }

    public static final C8723OooO0o0 eyd3OXAZgV() {
        return JsonDeserializationNamesKey;
    }
}
