package oOOO0O0O.oO00O;

import com.ping.abis.client.util.GenericData$Flags;
import java.util.AbstractMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OO.C7282BsUTWEAMAI;

/* renamed from: oOOO0O0O.oO00O.OooO0Oo  reason: case insensitive filesystem */
public abstract class C7263OooO0Oo extends AbstractMap implements Cloneable {
    public Map o0000OO = C7275eyd3OXAZgV.DxDJysLV5r();
    public final C7257DxDJysLV5r o0000OO0;

    public C7263OooO0Oo() {
        EnumSet<E> noneOf = EnumSet.noneOf(GenericData$Flags.class);
        this.o0000OO0 = C7257DxDJysLV5r.DxDJysLV5r(getClass(), noneOf.contains(GenericData$Flags.IGNORE_CASE));
    }

    public C7263OooO0Oo HISPj7KHQ7() {
        try {
            C7263OooO0Oo oooO0Oo = (C7263OooO0Oo) super.clone();
            C7256BsUTWEAMAI.Wja3o2vx62(this, oooO0Oo);
            oooO0Oo.o0000OO = (Map) C7256BsUTWEAMAI.HISPj7KHQ7(this.o0000OO);
            return oooO0Oo;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
    }

    public final Set entrySet() {
        return new C7262OooO0OO(this);
    }

    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        C7257DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        C7260OooO00o HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7(str);
        if (HISPj7KHQ7 != null) {
            return HISPj7KHQ7.eyd3OXAZgV(this);
        }
        if (dxDJysLV5r.Wja3o2vx62()) {
            str = str.toLowerCase();
        }
        return this.o0000OO.get(str);
    }

    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        C7257DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        C7260OooO00o HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7(str);
        if (HISPj7KHQ7 != null) {
            Object eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(this);
            HISPj7KHQ7.cWbN6pumKk(this, obj2);
            return eyd3OXAZgV;
        }
        if (dxDJysLV5r.Wja3o2vx62()) {
            str = str.toLowerCase();
        }
        return this.o0000OO.put(str, obj2);
    }

    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            C7282BsUTWEAMAI bsUTWEAMAI = (C7282BsUTWEAMAI) this;
            C7257DxDJysLV5r dxDJysLV5r = bsUTWEAMAI.o0000OO0;
            C7260OooO00o HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7(str);
            if (HISPj7KHQ7 != null) {
                HISPj7KHQ7.cWbN6pumKk(bsUTWEAMAI, value);
            } else {
                if (dxDJysLV5r.Wja3o2vx62()) {
                    str = str.toLowerCase();
                }
                bsUTWEAMAI.o0000OO.put(str, value);
            }
        }
    }

    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        C7257DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        if (dxDJysLV5r.HISPj7KHQ7(str) == null) {
            if (dxDJysLV5r.Wja3o2vx62()) {
                str = str.toLowerCase();
            }
            return this.o0000OO.remove(str);
        }
        throw new UnsupportedOperationException();
    }
}
