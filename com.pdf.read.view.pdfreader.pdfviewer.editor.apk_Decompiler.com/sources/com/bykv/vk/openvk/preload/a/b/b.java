package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.j;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

public final class b {
    private final Map<Type, f<?>> a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b.b f4005b = com.bykv.vk.openvk.preload.a.b.b.b.a();

    public b(Map<Type, f<?>> map) {
        this.a = map;
    }

    public final <T> h<T> a(a<T> aVar) {
        h<T> hVar;
        final Type b2 = aVar.b();
        final Class<? super T> a2 = aVar.a();
        final f fVar = this.a.get(b2);
        if (fVar != null) {
            return new h<T>() {
                public final T a() {
                    return f.this.a();
                }
            };
        }
        final f fVar2 = this.a.get(a2);
        if (fVar2 != null) {
            return new h<T>() {
                public final T a() {
                    return f.this.a();
                }
            };
        }
        h<T> a3 = a(a2);
        if (a3 != null) {
            return a3;
        }
        if (Collection.class.isAssignableFrom(a2)) {
            hVar = SortedSet.class.isAssignableFrom(a2) ? new h() {
                public final Object a() {
                    return new TreeSet();
                }
            } : EnumSet.class.isAssignableFrom(a2) ? new h() {
                public final Object a() {
                    Type type = b2;
                    if (type instanceof ParameterizedType) {
                        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                        if (type2 instanceof Class) {
                            return EnumSet.noneOf((Class) type2);
                        }
                        throw new j("Invalid EnumSet type: " + b2.toString());
                    }
                    throw new j("Invalid EnumSet type: " + b2.toString());
                }
            } : Set.class.isAssignableFrom(a2) ? new h() {
                public final Object a() {
                    return new LinkedHashSet();
                }
            } : Queue.class.isAssignableFrom(a2) ? new h() {
                public final Object a() {
                    return new ArrayDeque();
                }
            } : new h() {
                public final Object a() {
                    return new ArrayList();
                }
            };
        } else if (!Map.class.isAssignableFrom(a2)) {
            hVar = null;
        } else if (ConcurrentNavigableMap.class.isAssignableFrom(a2)) {
            hVar = new h() {
                public final Object a() {
                    return new ConcurrentSkipListMap();
                }
            };
        } else if (ConcurrentMap.class.isAssignableFrom(a2)) {
            hVar = new h() {
                public final Object a() {
                    return new ConcurrentHashMap();
                }
            };
        } else if (SortedMap.class.isAssignableFrom(a2)) {
            hVar = new h() {
                public final Object a() {
                    return new TreeMap();
                }
            };
        } else {
            if (b2 instanceof ParameterizedType) {
                if (!String.class.isAssignableFrom(a.a(((ParameterizedType) b2).getActualTypeArguments()[0]).a())) {
                    hVar = new h() {
                        public final Object a() {
                            return new LinkedHashMap();
                        }
                    };
                }
            }
            hVar = new h() {
                public final Object a() {
                    return new g();
                }
            };
        }
        if (hVar != null) {
            return hVar;
        }
        return new h() {
            private final i a = i.a();

            public final Object a() {
                try {
                    return this.a.a(a2);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + b2 + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
                }
            }
        };
    }

    public final String toString() {
        return this.a.toString();
    }

    private <T> h<T> a(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor((Class[]) null);
            if (!declaredConstructor.isAccessible()) {
                this.f4005b.a(declaredConstructor);
            }
            return new h<T>() {
                public final T a() {
                    try {
                        return declaredConstructor.newInstance((Object[]) null);
                    } catch (InstantiationException e) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e);
                    } catch (InvocationTargetException e2) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e2.getTargetException());
                    } catch (IllegalAccessException e3) {
                        throw new AssertionError(e3);
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
