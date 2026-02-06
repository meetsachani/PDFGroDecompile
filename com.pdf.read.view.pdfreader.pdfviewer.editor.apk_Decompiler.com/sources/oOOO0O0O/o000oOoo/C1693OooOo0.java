package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.OooO0O0;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oOoo.OooOo0  reason: case insensitive filesystem */
public final class C1693OooOo0 {
    private static final C1693OooOo0 DEFAULT_INSTANCE = new C1693OooOo0(0);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private final C1742o00Oo0 fields = new C1742o00Oo0();
    private boolean hasLazyField;
    private boolean isImmutable;

    public C1693OooOo0() {
    }

    public static void Wja3o2vx62(OooO0O0 oooO0O0, WireFormat$FieldType wireFormat$FieldType, int i, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            oooO0O0.Oooo0OO(i, 3);
            ((C0353OooO0Oo) ((C1740o000oOoO) obj)).OooO0o0(oooO0O0);
            oooO0O0.Oooo0OO(i, 4);
            return;
        }
        oooO0O0.Oooo0OO(i, wireFormat$FieldType.getWireType());
        switch (C1694OooOo00.Wja3o2vx62[wireFormat$FieldType.ordinal()]) {
            case 1:
                oooO0O0.OooOooO(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 2:
                oooO0O0.OooOoo0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 3:
                oooO0O0.Oooo0oo(((Long) obj).longValue());
                return;
            case 4:
                oooO0O0.Oooo0oo(((Long) obj).longValue());
                return;
            case 5:
                oooO0O0.Oooo000(((Integer) obj).intValue());
                return;
            case 6:
                oooO0O0.OooOooO(((Long) obj).longValue());
                return;
            case 7:
                oooO0O0.OooOoo0(((Integer) obj).intValue());
                return;
            case 8:
                oooO0O0.OooOo0O(((Boolean) obj).booleanValue() ? (byte) 1 : 0);
                return;
            case 9:
                ((C0353OooO0Oo) ((C1740o000oOoO) obj)).OooO0o0(oooO0O0);
                return;
            case 10:
                oooO0O0.Oooo00o((C1740o000oOoO) obj);
                return;
            case 11:
                if (obj instanceof ByteString) {
                    oooO0O0.OooOoO((ByteString) obj);
                    return;
                } else {
                    oooO0O0.Oooo0O0((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof ByteString) {
                    oooO0O0.OooOoO((ByteString) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                oooO0O0.OooOo(bArr.length, bArr);
                return;
            case 13:
                oooO0O0.Oooo0o(((Integer) obj).intValue());
                return;
            case 14:
                oooO0O0.OooOoo0(((Integer) obj).intValue());
                return;
            case 15:
                oooO0O0.OooOooO(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                oooO0O0.Oooo0o((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                oooO0O0.Oooo0oo((longValue >> 63) ^ (longValue << 1));
                return;
            case 18:
                if (obj instanceof C1699OooOoOO) {
                    oooO0O0.Oooo000(((C1699OooOoOO) obj).getNumber());
                    return;
                } else {
                    oooO0O0.Oooo000(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    public final void HISPj7KHQ7() {
        if (!this.isImmutable) {
            int SJowARcXwM = this.fields.SJowARcXwM();
            for (int i = 0; i < SJowARcXwM; i++) {
                Map.Entry cWbN6pumKk = this.fields.cWbN6pumKk(i);
                if (cWbN6pumKk.getValue() instanceof C0353OooO0Oo) {
                    C0353OooO0Oo oooO0Oo = (C0353OooO0Oo) cWbN6pumKk.getValue();
                    oooO0Oo.getClass();
                    C1726Ooooo0o HISPj7KHQ72 = C1726Ooooo0o.HISPj7KHQ7();
                    HISPj7KHQ72.getClass();
                    HISPj7KHQ72.Wja3o2vx62(oooO0Oo.getClass()).makeImmutable(oooO0Oo);
                    oooO0Oo.OooO00o();
                }
            }
            this.fields.OooO0OO();
            this.isImmutable = true;
        }
    }

    public final Object clone() {
        C1693OooOo0 oooOo0 = new C1693OooOo0();
        if (this.fields.SJowARcXwM() <= 0) {
            Iterator it2 = this.fields.OyIbF7L6XB().iterator();
            if (!it2.hasNext()) {
                oooOo0.hasLazyField = this.hasLazyField;
                return oooOo0;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            C2371HISPj7KHQ7.OooOo00(entry.getKey());
            entry.getValue();
            throw null;
        }
        Map.Entry cWbN6pumKk = this.fields.cWbN6pumKk(0);
        C2371HISPj7KHQ7.OooOo00(cWbN6pumKk.getKey());
        cWbN6pumKk.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1693OooOo0)) {
            return false;
        }
        return this.fields.equals(((C1693OooOo0) obj).fields);
    }

    public final int hashCode() {
        return this.fields.hashCode();
    }

    public C1693OooOo0(int i) {
        int i2 = C1742o00Oo0.o0000OO0;
        HISPj7KHQ7();
        HISPj7KHQ7();
    }
}
