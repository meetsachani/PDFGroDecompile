package oOOO0O0O.o000oOoo;

/* renamed from: oOOO0O0O.o000oOoo.Oooo0  reason: case insensitive filesystem */
public final class C1705Oooo0 implements C1708Oooo00o {
    public final void HISPj7KHQ7(Object obj, long j) {
        ((C1739eyd3OXAZgV) ((C1702OooOooO) C1745o00oO0O.OooOO0(obj, j))).makeImmutable();
    }

    public final C1702OooOooO Wja3o2vx62(long j, Object obj) {
        C1739eyd3OXAZgV eyd3oxazgv = (C1739eyd3OXAZgV) ((C1702OooOooO) C1745o00oO0O.OooOO0(obj, j));
        if (eyd3oxazgv.isModifiable()) {
            return eyd3oxazgv;
        }
        int size = eyd3oxazgv.size();
        C1702OooOooO mutableCopyWithCapacity = eyd3oxazgv.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        C1745o00oO0O.OooOo0o(obj, j, mutableCopyWithCapacity);
        return mutableCopyWithCapacity;
    }
}
