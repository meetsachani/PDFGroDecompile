package oOOO0O0O.oOo00Oo0;

import java.util.Collection;
import java.util.Set;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOooO  reason: case insensitive filesystem */
public final class C9784OooOooO extends C9795OoooO {
    private final C9780OooOoO0 constraint;
    private final Set<Object> delegate;

    public C9784OooOooO(Set set, C9780OooOoO0 oooOoO0) {
        set.getClass();
        this.delegate = set;
        this.constraint = oooOoO0;
    }

    public final boolean add(Object obj) {
        this.constraint.BsUTWEAMAI(obj);
        return this.delegate.add(obj);
    }

    public final boolean addAll(Collection collection) {
        return this.delegate.addAll(C9850o000Ooo.HISPj7KHQ7(collection, this.constraint));
    }

    public final Object delegate() {
        return this.delegate;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4436delegate() {
        return this.delegate;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Set m4437delegate() {
        return this.delegate;
    }
}
