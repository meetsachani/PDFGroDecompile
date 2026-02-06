package oOOO0O0O.o0o00oo0;

/* renamed from: oOOO0O0O.o0o00oo0.o00ooo  reason: case insensitive filesystem */
public final class C6187o00ooo implements o0OO00O {
    private o0OO00O[] factories;

    public C6187o00ooo(o0OO00O... o0oo00oArr) {
        this.factories = o0oo00oArr;
    }

    public boolean isSupported(Class<?> cls) {
        for (o0OO00O isSupported : this.factories) {
            if (isSupported.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    public o0Oo0oo messageInfoFor(Class<?> cls) {
        for (o0OO00O o0oo00o : this.factories) {
            if (o0oo00o.isSupported(cls)) {
                return o0oo00o.messageInfoFor(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
