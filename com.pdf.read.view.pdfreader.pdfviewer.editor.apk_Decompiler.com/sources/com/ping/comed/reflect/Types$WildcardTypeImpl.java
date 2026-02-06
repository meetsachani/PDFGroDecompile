package com.ping.comed.reflect;

import com.ping.comed.base.BsUTWEAMAI;
import com.ping.comed.collect.ImmutableList;
import com.ping.comed.collect.R7N8DF4OVS;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOo00Oo0.o00Ooo;

final class Types$WildcardTypeImpl implements Serializable, WildcardType {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> lowerBounds;
    private final ImmutableList<Type> upperBounds;

    public Types$WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
        eyd3OXAZgV.Wja3o2vx62(typeArr, "lower bound for wildcard");
        eyd3OXAZgV.Wja3o2vx62(typeArr2, "upper bound for wildcard");
        Types$JavaVersion types$JavaVersion = Types$JavaVersion.CURRENT;
        this.lowerBounds = types$JavaVersion.usedInGenericType(typeArr);
        this.upperBounds = types$JavaVersion.usedInGenericType(typeArr2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            return this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()));
        }
    }

    public Type[] getLowerBounds() {
        ImmutableList<Type> immutableList = this.lowerBounds;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return (Type[]) immutableList.toArray(new Type[immutableList.size()]);
    }

    public Type[] getUpperBounds() {
        ImmutableList<Type> immutableList = this.upperBounds;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return (Type[]) immutableList.toArray(new Type[immutableList.size()]);
    }

    public int hashCode() {
        return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("?");
        Iterator it2 = this.lowerBounds.iterator();
        while (it2.hasNext()) {
            sb.append(" super ");
            sb.append(eyd3OXAZgV.OyIbF7L6XB((Type) it2.next()));
        }
        ImmutableList<Type> immutableList = this.upperBounds;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        OooOO0O R7N8DF4OVS = BsUTWEAMAI.R7N8DF4OVS(BsUTWEAMAI.DxDJysLV5r(Object.class));
        immutableList.getClass();
        Iterator it3 = new o00Ooo(immutableList, R7N8DF4OVS, 0).iterator();
        while (true) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it3;
            if (!r7n8df4ovs.hasNext()) {
                return sb.toString();
            }
            sb.append(" extends ");
            sb.append(eyd3OXAZgV.OyIbF7L6XB((Type) r7n8df4ovs.next()));
        }
    }
}
