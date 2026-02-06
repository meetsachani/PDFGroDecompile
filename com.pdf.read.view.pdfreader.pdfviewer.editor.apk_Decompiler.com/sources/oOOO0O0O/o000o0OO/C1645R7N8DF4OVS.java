package oOOO0O0O.o000o0oo;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.PreferencesProto$Value$ValueCase;
import androidx.datastore.preferences.core.HISPj7KHQ7;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.OooO00o;
import androidx.datastore.preferences.protobuf.OooO0O0;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import oOOO0O0O.o000o0o0.C1631Wja3o2vx62;
import oOOO0O0O.o000o0oO.C1633BsUTWEAMAI;
import oOOO0O0O.o000o0oO.C1634DxDJysLV5r;
import oOOO0O0O.o000o0oO.C1637R7N8DF4OVS;
import oOOO0O0O.o000o0oO.C1638SJowARcXwM;
import oOOO0O0O.o000o0oO.C1639Wja3o2vx62;
import oOOO0O0O.o000o0oO.C1640cWbN6pumKk;
import oOOO0O0O.o000oOoo.C1702OooOooO;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o00oo000.C3243Wja3o2vx62;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;

/* renamed from: oOOO0O0O.o000o0oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1645R7N8DF4OVS implements C1631Wja3o2vx62 {
    public static final C1645R7N8DF4OVS HISPj7KHQ7 = new Object();

    public final HISPj7KHQ7 HISPj7KHQ7(C8794OooOoOO oooOoOO) {
        try {
            C1634DxDJysLV5r OooO = C1634DxDJysLV5r.OooO(new C3244eyd3OXAZgV(oooOoOO, 3));
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(false);
            C1647eyd3OXAZgV[] eyd3oxazgvArr = (C1647eyd3OXAZgV[]) Arrays.copyOf(new C1647eyd3OXAZgV[0], 0);
            C8255OooO0o0.OooOOO0(eyd3oxazgvArr, "pairs");
            hISPj7KHQ7.eyd3OXAZgV();
            if (eyd3oxazgvArr.length <= 0) {
                Map OooO0oO = OooO.OooO0oO();
                C8255OooO0o0.OooOO0o(OooO0oO, "preferencesProto.preferencesMap");
                for (Map.Entry entry : OooO0oO.entrySet()) {
                    String str = (String) entry.getKey();
                    C1638SJowARcXwM sJowARcXwM = (C1638SJowARcXwM) entry.getValue();
                    C8255OooO0o0.OooOO0o(str, "name");
                    C8255OooO0o0.OooOO0o(sJowARcXwM, "value");
                    PreferencesProto$Value$ValueCase OooOo0o = sJowARcXwM.OooOo0o();
                    switch (OooOo0o == null ? -1 : C1642BsUTWEAMAI.HISPj7KHQ7[OooOo0o.ordinal()]) {
                        case -1:
                            throw new CorruptionException("Value case is null.", (Throwable) null, 2, (C8263OyIbF7L6XB) null);
                        case 1:
                            hISPj7KHQ7.cWbN6pumKk(new C1646Wja3o2vx62(str), Boolean.valueOf(sJowARcXwM.OooOOO()));
                            break;
                        case 2:
                            hISPj7KHQ7.cWbN6pumKk(new C1646Wja3o2vx62(str), Float.valueOf(sJowARcXwM.OooOOo()));
                            break;
                        case 3:
                            hISPj7KHQ7.cWbN6pumKk(new C1646Wja3o2vx62(str), Double.valueOf(sJowARcXwM.OooOOo0()));
                            break;
                        case 4:
                            hISPj7KHQ7.cWbN6pumKk(new C1646Wja3o2vx62(str), Integer.valueOf(sJowARcXwM.OooOOoo()));
                            break;
                        case 5:
                            hISPj7KHQ7.cWbN6pumKk(new C1646Wja3o2vx62(str), Long.valueOf(sJowARcXwM.OooOo00()));
                            break;
                        case 6:
                            C1646Wja3o2vx62 wja3o2vx62 = new C1646Wja3o2vx62(str);
                            String OooOo0 = sJowARcXwM.OooOo0();
                            C8255OooO0o0.OooOO0o(OooOo0, "value.string");
                            hISPj7KHQ7.cWbN6pumKk(wja3o2vx62, OooOo0);
                            break;
                        case 7:
                            C1646Wja3o2vx62 wja3o2vx622 = new C1646Wja3o2vx62(str);
                            C1702OooOooO OooO0oo = sJowARcXwM.OooOo0O().OooO0oo();
                            C8255OooO0o0.OooOO0o(OooO0oo, "value.stringSet.stringsList");
                            hISPj7KHQ7.cWbN6pumKk(wja3o2vx622, OooOO0.o000OoO(OooO0oo));
                            break;
                        case 8:
                            C1646Wja3o2vx62 wja3o2vx623 = new C1646Wja3o2vx62(str);
                            byte[] byteArray = sJowARcXwM.OooOOOO().toByteArray();
                            C8255OooO0o0.OooOO0o(byteArray, "value.bytes.toByteArray()");
                            hISPj7KHQ7.cWbN6pumKk(wja3o2vx623, byteArray);
                            break;
                        case 9:
                            throw new CorruptionException("Value not set.", (Throwable) null, 2, (C8263OyIbF7L6XB) null);
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                return new HISPj7KHQ7(kotlin.collections.HISPj7KHQ7.OooO0o(hISPj7KHQ7.HISPj7KHQ7()), true);
            }
            C1647eyd3OXAZgV eyd3oxazgv = eyd3oxazgvArr[0];
            throw null;
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Unable to parse preferences proto.", e);
        }
    }

    public final Unit Wja3o2vx62(Object obj, C8792OooOoO oooOoO) {
        C0353OooO0Oo oooO0Oo;
        Map HISPj7KHQ72 = ((C1643DxDJysLV5r) obj).HISPj7KHQ7();
        C1639Wja3o2vx62 OooO0oo = C1634DxDJysLV5r.OooO0oo();
        for (Map.Entry entry : HISPj7KHQ72.entrySet()) {
            Object value = entry.getValue();
            String HISPj7KHQ73 = ((C1646Wja3o2vx62) entry.getKey()).HISPj7KHQ7();
            if (value instanceof Boolean) {
                C1640cWbN6pumKk OooOo = C1638SJowARcXwM.OooOo();
                boolean booleanValue = ((Boolean) value).booleanValue();
                OooOo.eyd3OXAZgV();
                C1638SJowARcXwM.OooOO0O((C1638SJowARcXwM) OooOo.o0000OO0, booleanValue);
                oooO0Oo = OooOo.HISPj7KHQ7();
            } else if (value instanceof Float) {
                C1640cWbN6pumKk OooOo2 = C1638SJowARcXwM.OooOo();
                float floatValue = ((Number) value).floatValue();
                OooOo2.eyd3OXAZgV();
                C1638SJowARcXwM.OooOO0o((C1638SJowARcXwM) OooOo2.o0000OO0, floatValue);
                oooO0Oo = OooOo2.HISPj7KHQ7();
            } else if (value instanceof Double) {
                C1640cWbN6pumKk OooOo3 = C1638SJowARcXwM.OooOo();
                double doubleValue = ((Number) value).doubleValue();
                OooOo3.eyd3OXAZgV();
                C1638SJowARcXwM.OooO((C1638SJowARcXwM) OooOo3.o0000OO0, doubleValue);
                oooO0Oo = OooOo3.HISPj7KHQ7();
            } else if (value instanceof Integer) {
                C1640cWbN6pumKk OooOo4 = C1638SJowARcXwM.OooOo();
                int intValue = ((Number) value).intValue();
                OooOo4.eyd3OXAZgV();
                C1638SJowARcXwM.OooOOO0((C1638SJowARcXwM) OooOo4.o0000OO0, intValue);
                oooO0Oo = OooOo4.HISPj7KHQ7();
            } else if (value instanceof Long) {
                C1640cWbN6pumKk OooOo5 = C1638SJowARcXwM.OooOo();
                long longValue = ((Number) value).longValue();
                OooOo5.eyd3OXAZgV();
                C1638SJowARcXwM.OooO0o((C1638SJowARcXwM) OooOo5.o0000OO0, longValue);
                oooO0Oo = OooOo5.HISPj7KHQ7();
            } else if (value instanceof String) {
                C1640cWbN6pumKk OooOo6 = C1638SJowARcXwM.OooOo();
                OooOo6.eyd3OXAZgV();
                C1638SJowARcXwM.OooO0oO((C1638SJowARcXwM) OooOo6.o0000OO0, (String) value);
                oooO0Oo = OooOo6.HISPj7KHQ7();
            } else if (value instanceof Set) {
                C1640cWbN6pumKk OooOo7 = C1638SJowARcXwM.OooOo();
                C1633BsUTWEAMAI OooO = C1637R7N8DF4OVS.OooO();
                C8255OooO0o0.OooOO0O(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                OooO.eyd3OXAZgV();
                C1637R7N8DF4OVS.OooO0o((C1637R7N8DF4OVS) OooO.o0000OO0, (Set) value);
                OooOo7.eyd3OXAZgV();
                C1638SJowARcXwM.OooO0oo((C1638SJowARcXwM) OooOo7.o0000OO0, (C1637R7N8DF4OVS) OooO.HISPj7KHQ7());
                oooO0Oo = OooOo7.HISPj7KHQ7();
            } else if (value instanceof byte[]) {
                C1640cWbN6pumKk OooOo8 = C1638SJowARcXwM.OooOo();
                ByteString copyFrom = ByteString.copyFrom((byte[]) value);
                OooOo8.eyd3OXAZgV();
                C1638SJowARcXwM.OooOO0((C1638SJowARcXwM) OooOo8.o0000OO0, copyFrom);
                oooO0Oo = OooOo8.HISPj7KHQ7();
            } else {
                throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
            }
            OooO0oo.getClass();
            HISPj7KHQ73.getClass();
            OooO0oo.eyd3OXAZgV();
            C1634DxDJysLV5r.OooO0o((C1634DxDJysLV5r) OooO0oo.o0000OO0).put(HISPj7KHQ73, (C1638SJowARcXwM) oooO0Oo);
        }
        C1634DxDJysLV5r dxDJysLV5r = (C1634DxDJysLV5r) OooO0oo.HISPj7KHQ7();
        C3243Wja3o2vx62 wja3o2vx62 = new C3243Wja3o2vx62(oooOoO, 3);
        int HISPj7KHQ74 = dxDJysLV5r.HISPj7KHQ7((C1731Oooooo0) null);
        int i = OooO0O0.Wja3o2vx62;
        if (HISPj7KHQ74 > 4096) {
            HISPj7KHQ74 = 4096;
        }
        OooO00o oooO00o = new OooO00o(wja3o2vx62, HISPj7KHQ74);
        dxDJysLV5r.OooO0o0(oooO00o);
        if (oooO00o.BsUTWEAMAI > 0) {
            oooO00o.OoooOO0();
        }
        return Unit.INSTANCE;
    }
}
