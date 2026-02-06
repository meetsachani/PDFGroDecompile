package oOOO0O0O.oOo00Oo0;

import java.util.Collection;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOoO  reason: case insensitive filesystem */
public final class C9779OooOoO extends C9792Oooo0o0 {
    private final C9780OooOoO0 constraint;
    private final Collection<Object> delegate;

    public C9779OooOoO(Collection collection, C9780OooOoO0 oooOoO0) {
        collection.getClass();
        this.delegate = collection;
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
    public final Collection m4434delegate() {
        return this.delegate;
    }
}
