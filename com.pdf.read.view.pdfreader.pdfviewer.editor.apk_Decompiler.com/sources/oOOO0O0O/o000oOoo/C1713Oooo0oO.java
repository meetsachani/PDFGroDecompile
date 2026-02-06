package oOOO0O0O.o000oOoo;

/* renamed from: oOOO0O0O.o000oOoo.Oooo0oO  reason: case insensitive filesystem */
public final class C1713Oooo0oO implements C1719OoooOO0 {
    private C1719OoooOO0[] factories;

    public C1713Oooo0oO(C1719OoooOO0... ooooOO0Arr) {
        this.factories = ooooOO0Arr;
    }

    public final boolean isSupported(Class cls) {
        for (C1719OoooOO0 isSupported : this.factories) {
            if (isSupported.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    public final C1728OooooOO messageInfoFor(Class cls) {
        for (C1719OoooOO0 ooooOO0 : this.factories) {
            if (ooooOO0.isSupported(cls)) {
                return ooooOO0.messageInfoFor(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
