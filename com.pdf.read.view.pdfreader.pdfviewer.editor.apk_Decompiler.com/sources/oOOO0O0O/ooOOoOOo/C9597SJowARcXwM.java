package oOOO0O0O.oOOoOoOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.C6979OooOoo0;
import com.ping.comed.collect.ImmutableMap;
import com.ping.comed.reflect.HISPj7KHQ7;
import com.ping.comed.reflect.eyd3OXAZgV;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.Map;

/* renamed from: oOOO0O0O.oOOoOoOO.SJowARcXwM  reason: case insensitive filesystem */
public class C9597SJowARcXwM {
    private final ImmutableMap<C9595OyIbF7L6XB, Type> map;

    public C9597SJowARcXwM() {
        this.map = ImmutableMap.of();
    }

    public Type HISPj7KHQ7(TypeVariable typeVariable, C9599cWbN6pumKk cwbn6pumkk) {
        Type type = this.map.get(new C9595OyIbF7L6XB(typeVariable));
        if (type != null) {
            return new HISPj7KHQ7(cwbn6pumkk).eyd3OXAZgV(type);
        }
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length == 0) {
            return typeVariable;
        }
        Type[] DxDJysLV5r = new HISPj7KHQ7(cwbn6pumkk).DxDJysLV5r(bounds);
        return (!C9592OooOOO.HISPj7KHQ7 || !Arrays.equals(bounds, DxDJysLV5r)) ? eyd3OXAZgV.cWbN6pumKk(typeVariable.getGenericDeclaration(), typeVariable.getName(), DxDJysLV5r) : typeVariable;
    }

    public final C9597SJowARcXwM Wja3o2vx62(Map map2) {
        C6979OooOoo0 builder = ImmutableMap.builder();
        builder.DxDJysLV5r(this.map);
        for (Map.Entry entry : map2.entrySet()) {
            C9595OyIbF7L6XB oyIbF7L6XB = (C9595OyIbF7L6XB) entry.getKey();
            Type type = (Type) entry.getValue();
            oyIbF7L6XB.getClass();
            C6887OooO0oo.OooOO0O(!(type instanceof TypeVariable ? oyIbF7L6XB.HISPj7KHQ7((TypeVariable) type) : false), "Type variable %s bound to itself", oyIbF7L6XB);
            builder.Wja3o2vx62(oyIbF7L6XB, type);
        }
        return new C9597SJowARcXwM(builder.HISPj7KHQ7());
    }

    public C9597SJowARcXwM(ImmutableMap immutableMap) {
        this.map = immutableMap;
    }
}
