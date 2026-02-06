package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9803OoooOoO;

public final class ImmutableClassToInstanceMap<B> extends C6971OooOOoo implements Map, Serializable {
    private final ImmutableMap<Class<? extends B>, B> delegate;

    private ImmutableClassToInstanceMap(ImmutableMap<Class<? extends B>, B> immutableMap) {
        this.delegate = immutableMap;
    }

    public static <B> C9803OoooOoO builder() {
        return new C9803OoooOoO();
    }

    public static <B, S extends B> ImmutableClassToInstanceMap<B> copyOf(Map<? extends Class<? extends S>, ? extends S> map) {
        if (map instanceof ImmutableClassToInstanceMap) {
            return (ImmutableClassToInstanceMap) map;
        }
        C9803OoooOoO ooooOoO = new C9803OoooOoO();
        ooooOoO.Wja3o2vx62(map);
        return ooooOoO.HISPj7KHQ7();
    }

    public <T extends B> T getInstance(Class<T> cls) {
        ImmutableMap immutableMap = this.delegate;
        cls.getClass();
        return immutableMap.get(cls);
    }

    @Deprecated
    public <T extends B> T putInstance(Class<T> cls, T t) {
        throw new UnsupportedOperationException();
    }

    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }
}
