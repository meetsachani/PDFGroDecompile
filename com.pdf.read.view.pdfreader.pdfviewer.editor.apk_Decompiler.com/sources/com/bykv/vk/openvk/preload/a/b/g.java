package com.bykv.vk.openvk.preload.a.b;

import com.ironsource.d9;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class g<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> d = new Comparator<Comparable>() {
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    };
    private static /* synthetic */ boolean i = true;
    int a;

    /* renamed from: b  reason: collision with root package name */
    int f4010b;
    final d<K, V> c;
    private Comparator<? super K> e;
    private d<K, V> f;
    private g<K, V>.a g;
    private g<K, V>.b h;

    public class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        public final void clear() {
            g.this.clear();
        }

        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && g.this.a((Map.Entry<?, ?>) (Map.Entry) obj) != null;
        }

        public final Iterator<Map.Entry<K, V>> iterator() {
            return new c(this) {
                {
                    g gVar = g.this;
                }

                public final /* synthetic */ Object next() {
                    return a();
                }
            };
        }

        public final boolean remove(Object obj) {
            d a2;
            if (!(obj instanceof Map.Entry) || (a2 = g.this.a((Map.Entry<?, ?>) (Map.Entry) obj)) == null) {
                return false;
            }
            g.this.a(a2, true);
            return true;
        }

        public final int size() {
            return g.this.a;
        }
    }

    public final class b extends AbstractSet<K> {
        public b() {
        }

        public final void clear() {
            g.this.clear();
        }

        public final boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        public final Iterator<K> iterator() {
            return new c(this) {
                {
                    g gVar = g.this;
                }

                public final K next() {
                    return a().f;
                }
            };
        }

        public final boolean remove(Object obj) {
            return g.this.a(obj) != null;
        }

        public final int size() {
            return g.this.a;
        }
    }

    public abstract class c<T> implements Iterator<T> {
        private d<K, V> a;

        /* renamed from: b  reason: collision with root package name */
        private d<K, V> f4011b = null;
        private int c;

        public c() {
            this.a = g.this.c.d;
            this.c = g.this.f4010b;
        }

        public final d<K, V> a() {
            d<K, V> dVar = this.a;
            g gVar = g.this;
            if (dVar == gVar.c) {
                throw new NoSuchElementException();
            } else if (gVar.f4010b == this.c) {
                this.a = dVar.d;
                this.f4011b = dVar;
                return dVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            return this.a != g.this.c;
        }

        public final void remove() {
            d<K, V> dVar = this.f4011b;
            if (dVar != null) {
                g.this.a(dVar, true);
                this.f4011b = null;
                this.c = g.this.f4010b;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public g() {
        this(d);
    }

    private d<K, V> a(K k, boolean z) {
        int i2;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.e;
        d<K, V> dVar2 = this.f;
        if (dVar2 != null) {
            Comparable comparable = comparator == d ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i2 = comparable.compareTo(dVar2.f);
                } else {
                    i2 = comparator.compare(k, dVar2.f);
                }
                if (i2 != 0) {
                    d<K, V> dVar3 = i2 < 0 ? dVar2.f4012b : dVar2.c;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar2 = dVar3;
                } else {
                    return dVar2;
                }
            }
        } else {
            i2 = 0;
        }
        if (!z) {
            return null;
        }
        d<K, V> dVar4 = this.c;
        if (dVar2 != null) {
            dVar = new d<>(dVar2, k, dVar4, dVar4.e);
            if (i2 < 0) {
                dVar2.f4012b = dVar;
            } else {
                dVar2.c = dVar;
            }
            b(dVar2, true);
        } else if (comparator != d || (k instanceof Comparable)) {
            dVar = new d<>(dVar2, k, dVar4, dVar4.e);
            this.f = dVar;
        } else {
            throw new ClassCastException(k.getClass().getName().concat(" is not Comparable"));
        }
        this.a++;
        this.f4010b++;
        return dVar;
    }

    private d<K, V> b(Object obj) {
        if (obj != null) {
            try {
                return a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final void clear() {
        this.f = null;
        this.a = 0;
        this.f4010b++;
        d<K, V> dVar = this.c;
        dVar.e = dVar;
        dVar.d = dVar;
    }

    public final boolean containsKey(Object obj) {
        return b(obj) != null;
    }

    public final Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.a aVar = this.g;
        if (aVar != null) {
            return aVar;
        }
        g<K, V>.a aVar2 = new a();
        this.g = aVar2;
        return aVar2;
    }

    public final V get(Object obj) {
        d b2 = b(obj);
        if (b2 != null) {
            return b2.g;
        }
        return null;
    }

    public final Set<K> keySet() {
        g<K, V>.b bVar = this.h;
        if (bVar != null) {
            return bVar;
        }
        g<K, V>.b bVar2 = new b();
        this.h = bVar2;
        return bVar2;
    }

    public final V put(K k, V v) {
        if (k != null) {
            d a2 = a(k, true);
            V v2 = a2.g;
            a2.g = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    public final V remove(Object obj) {
        d a2 = a(obj);
        if (a2 != null) {
            return a2.g;
        }
        return null;
    }

    public final int size() {
        return this.a;
    }

    private g(Comparator<? super K> comparator) {
        this.a = 0;
        this.f4010b = 0;
        this.c = new d<>();
        this.e = comparator == null ? d : comparator;
    }

    private void b(d<K, V> dVar, boolean z) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f4012b;
            d<K, V> dVar3 = dVar.c;
            int i2 = 0;
            int i3 = dVar2 != null ? dVar2.h : 0;
            int i4 = dVar3 != null ? dVar3.h : 0;
            int i5 = i3 - i4;
            if (i5 == -2) {
                d<K, V> dVar4 = dVar3.f4012b;
                d<K, V> dVar5 = dVar3.c;
                int i6 = dVar5 != null ? dVar5.h : 0;
                if (dVar4 != null) {
                    i2 = dVar4.h;
                }
                int i7 = i2 - i6;
                if (i7 == -1 || (i7 == 0 && !z)) {
                    a(dVar);
                } else if (i || i7 == 1) {
                    b(dVar3);
                    a(dVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i5 == 2) {
                d<K, V> dVar6 = dVar2.f4012b;
                d<K, V> dVar7 = dVar2.c;
                int i8 = dVar7 != null ? dVar7.h : 0;
                if (dVar6 != null) {
                    i2 = dVar6.h;
                }
                int i9 = i2 - i8;
                if (i9 == 1 || (i9 == 0 && !z)) {
                    b(dVar);
                } else if (i || i9 == -1) {
                    a(dVar2);
                    b(dVar);
                } else {
                    throw new AssertionError();
                }
                if (z) {
                    return;
                }
            } else if (i5 == 0) {
                dVar.h = i3 + 1;
                if (z) {
                    return;
                }
            } else if (i || i5 == -1 || i5 == 1) {
                dVar.h = Math.max(i3, i4) + 1;
                if (!z) {
                    return;
                }
            } else {
                throw new AssertionError();
            }
            dVar = dVar.a;
        }
    }

    public static final class d<K, V> implements Map.Entry<K, V> {
        d<K, V> a;

        /* renamed from: b  reason: collision with root package name */
        d<K, V> f4012b;
        d<K, V> c;
        d<K, V> d;
        d<K, V> e;
        final K f;
        V g;
        int h;

        public d() {
            this.f = null;
            this.e = this;
            this.d = this;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k = this.f;
                if (k != null ? k.equals(entry.getKey()) : entry.getKey() == null) {
                    V v = this.g;
                    if (v == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final K getKey() {
            return this.f;
        }

        public final V getValue() {
            return this.g;
        }

        public final int hashCode() {
            K k = this.f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        public final V setValue(V v) {
            V v2 = this.g;
            this.g = v;
            return v2;
        }

        public final String toString() {
            return this.f + d9.i.f4696b + this.g;
        }

        public d(d<K, V> dVar, K k, d<K, V> dVar2, d<K, V> dVar3) {
            this.a = dVar;
            this.f = k;
            this.h = 1;
            this.d = dVar2;
            this.e = dVar3;
            dVar3.d = this;
            dVar2.e = this;
        }
    }

    public final d<K, V> a(Map.Entry<?, ?> entry) {
        d<K, V> b2 = b((Object) entry.getKey());
        if (b2 == null) {
            return null;
        }
        V v = b2.g;
        V value = entry.getValue();
        if (v == value || (v != null && v.equals(value))) {
            return b2;
        }
        return null;
    }

    public final void a(d<K, V> dVar, boolean z) {
        int i2;
        if (z) {
            d<K, V> dVar2 = dVar.e;
            dVar2.d = dVar.d;
            dVar.d.e = dVar2;
        }
        d<K, V> dVar3 = dVar.f4012b;
        d<K, V> dVar4 = dVar.c;
        d<K, V> dVar5 = dVar.a;
        int i3 = 0;
        if (dVar3 == null || dVar4 == null) {
            if (dVar3 != null) {
                a(dVar, dVar3);
                dVar.f4012b = null;
            } else if (dVar4 != null) {
                a(dVar, dVar4);
                dVar.c = null;
            } else {
                a(dVar, (d<K, V>) null);
            }
            b(dVar5, false);
            this.a--;
            this.f4010b++;
            return;
        }
        if (dVar3.h > dVar4.h) {
            d<K, V> dVar6 = dVar3.c;
            while (true) {
                d<K, V> dVar7 = dVar6;
                dVar4 = dVar3;
                dVar3 = dVar7;
                if (dVar3 == null) {
                    break;
                }
                dVar6 = dVar3.c;
            }
        } else {
            while (true) {
                d<K, V> dVar8 = dVar4.f4012b;
                if (dVar8 == null) {
                    break;
                }
                dVar4 = dVar8;
            }
        }
        a(dVar4, false);
        d<K, V> dVar9 = dVar.f4012b;
        if (dVar9 != null) {
            i2 = dVar9.h;
            dVar4.f4012b = dVar9;
            dVar9.a = dVar4;
            dVar.f4012b = null;
        } else {
            i2 = 0;
        }
        d<K, V> dVar10 = dVar.c;
        if (dVar10 != null) {
            i3 = dVar10.h;
            dVar4.c = dVar10;
            dVar10.a = dVar4;
            dVar.c = null;
        }
        dVar4.h = Math.max(i2, i3) + 1;
        a(dVar, dVar4);
    }

    private void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f4012b;
        d<K, V> dVar3 = dVar.c;
        d<K, V> dVar4 = dVar2.f4012b;
        d<K, V> dVar5 = dVar2.c;
        dVar.f4012b = dVar5;
        if (dVar5 != null) {
            dVar5.a = dVar;
        }
        a(dVar, dVar2);
        dVar2.c = dVar;
        dVar.a = dVar2;
        int i2 = 0;
        int max = Math.max(dVar3 != null ? dVar3.h : 0, dVar5 != null ? dVar5.h : 0) + 1;
        dVar.h = max;
        if (dVar4 != null) {
            i2 = dVar4.h;
        }
        dVar2.h = Math.max(max, i2) + 1;
    }

    public final d<K, V> a(Object obj) {
        d<K, V> b2 = b(obj);
        if (b2 != null) {
            a(b2, true);
        }
        return b2;
    }

    private void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.a;
        dVar.a = null;
        if (dVar2 != null) {
            dVar2.a = dVar3;
        }
        if (dVar3 == null) {
            this.f = dVar2;
        } else if (dVar3.f4012b == dVar) {
            dVar3.f4012b = dVar2;
        } else if (i || dVar3.c == dVar) {
            dVar3.c = dVar2;
        } else {
            throw new AssertionError();
        }
    }

    private void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f4012b;
        d<K, V> dVar3 = dVar.c;
        d<K, V> dVar4 = dVar3.f4012b;
        d<K, V> dVar5 = dVar3.c;
        dVar.c = dVar4;
        if (dVar4 != null) {
            dVar4.a = dVar;
        }
        a(dVar, dVar3);
        dVar3.f4012b = dVar;
        dVar.a = dVar3;
        int i2 = 0;
        int max = Math.max(dVar2 != null ? dVar2.h : 0, dVar4 != null ? dVar4.h : 0) + 1;
        dVar.h = max;
        if (dVar5 != null) {
            i2 = dVar5.h;
        }
        dVar3.h = Math.max(max, i2) + 1;
    }
}
