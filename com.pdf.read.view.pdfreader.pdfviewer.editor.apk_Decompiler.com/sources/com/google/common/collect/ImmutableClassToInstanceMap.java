package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5205OoooOOO;
import oOOO0O0O.o0Ooo.C5217OoooooO;

public final class ImmutableClassToInstanceMap<B> extends C5205OoooOOO implements Map, Serializable {
    private static final ImmutableClassToInstanceMap<Object> EMPTY = new ImmutableClassToInstanceMap<>(ImmutableMap.of());
    private final ImmutableMap<Class<? extends B>, B> delegate;

    public static <B> C5217OoooooO builder() {
        return new C5217OoooooO();
    }

    public static <B, S extends B> ImmutableClassToInstanceMap<B> copyOf(Map<? extends Class<? extends S>, ? extends S> map) {
        if (map instanceof ImmutableClassToInstanceMap) {
            return (ImmutableClassToInstanceMap) map;
        }
        C5217OoooooO ooooooO = new C5217OoooooO();
        ooooooO.Wja3o2vx62(map);
        return ooooooO.HISPj7KHQ7();
    }

    public static <B> ImmutableClassToInstanceMap<B> of() {
        return EMPTY;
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

    public Object readResolve() {
        return isEmpty() ? of() : this;
    }

    private ImmutableClassToInstanceMap(ImmutableMap<Class<? extends B>, B> immutableMap) {
        this.delegate = immutableMap;
    }

    public static <B, T extends B> ImmutableClassToInstanceMap<B> of(Class<T> cls, T t) {
        return new ImmutableClassToInstanceMap<>(ImmutableMap.of(cls, t));
    }

    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }
}
