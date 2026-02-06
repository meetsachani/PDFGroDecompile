package oOOO0O0O.oO0ooO0O;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.HISPj7KHQ7;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.Wja3o2vx62;
import kotlinx.serialization.json.internal.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo0oo.C8604DxDJysLV5r;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0.C8640cWbN6pumKk;
import oOOO0O0O.oO0ooO00.C8690OoooOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOOO0  reason: case insensitive filesystem */
public class C8730OooOOO0 extends C8748eyd3OXAZgV {
    private boolean forceNull;
    @Nullable
    private final SerialDescriptor polyDescriptor;
    @Nullable
    private final String polyDiscriminator;
    private int position;
    @NotNull
    private final DxDJysLV5r value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8730OooOOO0(C8639Wja3o2vx62 wja3o2vx62, DxDJysLV5r dxDJysLV5r, String str, SerialDescriptor serialDescriptor) {
        super(wja3o2vx62, dxDJysLV5r);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "value");
        this.value = dxDJysLV5r;
        this.polyDiscriminator = str;
        this.polyDescriptor = serialDescriptor;
    }

    public int OooO0Oo(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        while (this.position < serialDescriptor.DxDJysLV5r()) {
            int i = this.position;
            this.position = i + 1;
            String Oooo0oO = Oooo0oO(serialDescriptor, i);
            int i2 = this.position - 1;
            boolean z = false;
            this.forceNull = false;
            if (!Oooo0oo().containsKey(Oooo0oO)) {
                if (!DxDJysLV5r().eyd3OXAZgV().OyIbF7L6XB() && !serialDescriptor.OyIbF7L6XB(i2) && serialDescriptor.cWbN6pumKk(i2).Wja3o2vx62()) {
                    z = true;
                }
                this.forceNull = z;
                if (!z) {
                    continue;
                }
            }
            if (this.HISPj7KHQ7.R7N8DF4OVS()) {
                C8639Wja3o2vx62 DxDJysLV5r = DxDJysLV5r();
                if (serialDescriptor.OyIbF7L6XB(i2)) {
                    SerialDescriptor cWbN6pumKk = serialDescriptor.cWbN6pumKk(i2);
                    if (cWbN6pumKk.Wja3o2vx62() || !(Oooo0O0(Oooo0oO) instanceof JsonNull)) {
                        if (C8255OooO0o0.OooO0o(cWbN6pumKk.getKind(), C8606OooO00o.HISPj7KHQ7) && (!cWbN6pumKk.Wja3o2vx62() || !(Oooo0O0(Oooo0oO) instanceof JsonNull))) {
                            Wja3o2vx62 Oooo0O0 = Oooo0O0(Oooo0oO);
                            String str = null;
                            BsUTWEAMAI bsUTWEAMAI = Oooo0O0 instanceof BsUTWEAMAI ? (BsUTWEAMAI) Oooo0O0 : null;
                            if (bsUTWEAMAI != null) {
                                int i3 = C8636OyIbF7L6XB.HISPj7KHQ7;
                                if (!(bsUTWEAMAI instanceof JsonNull)) {
                                    str = bsUTWEAMAI.HISPj7KHQ7();
                                }
                            }
                            if (str != null && eyd3OXAZgV.DxDJysLV5r(cWbN6pumKk, DxDJysLV5r, str) == -3) {
                            }
                        }
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final boolean OooOo00() {
        return !this.forceNull && super.OooOo00();
    }

    public Wja3o2vx62 Oooo0O0(String str) {
        C8255OooO0o0.OooOOO0(str, "tag");
        return (Wja3o2vx62) HISPj7KHQ7.R7N8DF4OVS(str, Oooo0oo());
    }

    public String Oooo0o0(SerialDescriptor serialDescriptor, int i) {
        Object obj;
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        eyd3OXAZgV.R7N8DF4OVS(serialDescriptor, DxDJysLV5r());
        String BsUTWEAMAI = serialDescriptor.BsUTWEAMAI(i);
        if (!this.HISPj7KHQ7.OooO0Oo() || Oooo0oo().keySet().contains(BsUTWEAMAI)) {
            return BsUTWEAMAI;
        }
        Map Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62(serialDescriptor, DxDJysLV5r());
        Iterator it2 = Oooo0oo().keySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            Integer num = (Integer) Wja3o2vx62.get((String) obj);
            if (num != null && num.intValue() == i) {
                break;
            }
        }
        String str = (String) obj;
        return str != null ? str : BsUTWEAMAI;
    }

    /* renamed from: OoooO00 */
    public DxDJysLV5r Oooo0oo() {
        return this.value;
    }

    public final C8534HISPj7KHQ7 Wja3o2vx62(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        if (serialDescriptor != this.polyDescriptor) {
            return super.Wja3o2vx62(serialDescriptor);
        }
        C8639Wja3o2vx62 DxDJysLV5r = DxDJysLV5r();
        Wja3o2vx62 Oooo0OO = Oooo0OO();
        SerialDescriptor serialDescriptor2 = this.polyDescriptor;
        if (Oooo0OO instanceof DxDJysLV5r) {
            return new C8730OooOOO0(DxDJysLV5r, (DxDJysLV5r) Oooo0OO, this.polyDiscriminator, serialDescriptor2);
        }
        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, "Expected " + C8256OooO0oO.Wja3o2vx62(DxDJysLV5r.class) + " as the serialized body of " + serialDescriptor2.SJowARcXwM() + ", but had " + C8256OooO0oO.Wja3o2vx62(Oooo0OO.getClass()));
    }

    public void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        Set set;
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8640cWbN6pumKk cwbn6pumkk = this.HISPj7KHQ7;
        if (!cwbn6pumkk.OooO00o() && !(serialDescriptor.getKind() instanceof C8604DxDJysLV5r)) {
            eyd3OXAZgV.R7N8DF4OVS(serialDescriptor, DxDJysLV5r());
            if (!cwbn6pumkk.OooO0Oo()) {
                set = C8690OoooOo0.HISPj7KHQ7(serialDescriptor);
            } else {
                Set HISPj7KHQ7 = C8690OoooOo0.HISPj7KHQ7(serialDescriptor);
                C8639Wja3o2vx62 DxDJysLV5r = DxDJysLV5r();
                C8255OooO0o0.OooOOO0(DxDJysLV5r, "<this>");
                Map map = (Map) DxDJysLV5r.BsUTWEAMAI().HISPj7KHQ7(serialDescriptor, eyd3OXAZgV.eyd3OXAZgV());
                Iterable keySet = map != null ? map.keySet() : null;
                if (keySet == null) {
                    keySet = EmptySet.INSTANCE;
                }
                set = C8194OooOooO.OooooOo(HISPj7KHQ7, keySet);
            }
            for (String str : Oooo0oo().keySet()) {
                if (!set.contains(str) && !C8255OooO0o0.OooO0o(str, this.polyDiscriminator)) {
                    String dxDJysLV5r = Oooo0oo().toString();
                    C8255OooO0o0.OooOOO0(str, "key");
                    C8255OooO0o0.OooOOO0(dxDJysLV5r, "input");
                    StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Encountered an unknown key '", str, "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
                    OooOOO0.append(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0o0(dxDJysLV5r, -1));
                    throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(-1, OooOOO0.toString());
                }
            }
        }
    }
}
