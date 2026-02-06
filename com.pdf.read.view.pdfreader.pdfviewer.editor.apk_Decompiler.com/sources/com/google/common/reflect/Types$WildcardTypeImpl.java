package com.google.common.reflect;

import com.google.common.base.R7N8DF4OVS;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.o0Ooo.o0OO00O;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

final class Types$WildcardTypeImpl implements WildcardType, Serializable {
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
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()));
    }

    public Type[] getLowerBounds() {
        ImmutableList<Type> immutableList = this.lowerBounds;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    public Type[] getUpperBounds() {
        ImmutableList<Type> immutableList = this.upperBounds;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    public int hashCode() {
        return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("?");
        oOO00O it2 = this.lowerBounds.iterator();
        while (it2.hasNext()) {
            sb.append(" super ");
            sb.append(Types$JavaVersion.CURRENT.typeName((Type) it2.next()));
        }
        ImmutableList<Type> immutableList = this.upperBounds;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        C5380OooOOo0 SJowARcXwM = R7N8DF4OVS.SJowARcXwM(R7N8DF4OVS.BsUTWEAMAI(Object.class));
        immutableList.getClass();
        Iterator it3 = new o0OO00O(immutableList, SJowARcXwM, 0).iterator();
        while (true) {
            com.google.common.collect.R7N8DF4OVS r7n8df4ovs = (com.google.common.collect.R7N8DF4OVS) it3;
            if (!r7n8df4ovs.hasNext()) {
                return sb.toString();
            }
            sb.append(" extends ");
            sb.append(Types$JavaVersion.CURRENT.typeName((Type) r7n8df4ovs.next()));
        }
    }
}
