package oOOO0O0O.o0OoooOo;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import com.google.common.reflect.HISPj7KHQ7;
import com.google.common.reflect.eyd3OXAZgV;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.Map;

/* renamed from: oOOO0O0O.o0OoooOo.cWbN6pumKk  reason: case insensitive filesystem */
public class C5513cWbN6pumKk {
    private final ImmutableMap<C5511SJowARcXwM, Type> map;

    public C5513cWbN6pumKk() {
        this.map = ImmutableMap.of();
    }

    public Type HISPj7KHQ7(TypeVariable typeVariable, C5510R7N8DF4OVS r7n8df4ovs) {
        Type type = this.map.get(new C5511SJowARcXwM(typeVariable));
        if (type != null) {
            return new HISPj7KHQ7(r7n8df4ovs).Wja3o2vx62(type);
        }
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length == 0) {
            return typeVariable;
        }
        Type[] eyd3OXAZgV = new HISPj7KHQ7(r7n8df4ovs).eyd3OXAZgV(bounds);
        return (!C5506OooOOOO.HISPj7KHQ7 || !Arrays.equals(bounds, eyd3OXAZgV)) ? eyd3OXAZgV.R7N8DF4OVS(typeVariable.getGenericDeclaration(), typeVariable.getName(), eyd3OXAZgV) : typeVariable;
    }

    public final C5513cWbN6pumKk Wja3o2vx62(Map map2) {
        Oooo000 builder = ImmutableMap.builder();
        builder.OyIbF7L6XB(this.map);
        for (Map.Entry entry : map2.entrySet()) {
            C5511SJowARcXwM sJowARcXwM = (C5511SJowARcXwM) entry.getKey();
            Type type = (Type) entry.getValue();
            sJowARcXwM.getClass();
            C5505OooOOO0.Oooo0o0(sJowARcXwM, "Type variable %s bound to itself", !(type instanceof TypeVariable ? sJowARcXwM.HISPj7KHQ7((TypeVariable) type) : false));
            builder.R7N8DF4OVS(sJowARcXwM, type);
        }
        return new C5513cWbN6pumKk(builder.eyd3OXAZgV());
    }

    public C5513cWbN6pumKk(ImmutableMap immutableMap) {
        this.map = immutableMap;
    }
}
