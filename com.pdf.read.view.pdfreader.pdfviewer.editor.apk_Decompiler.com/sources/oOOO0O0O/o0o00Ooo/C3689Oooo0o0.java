package oOOO0O0O.o0O00Ooo;

/* renamed from: oOOO0O0O.o0O00Ooo.Oooo0o0  reason: case insensitive filesystem */
public final class C3689Oooo0o0 {
    public final Class HISPj7KHQ7;
    public final C3682OooOooo Wja3o2vx62;
    private final Class<Object> modelClass;

    public C3689Oooo0o0(Class cls, Class cls2, C3682OooOooo oooOooo) {
        this.modelClass = cls;
        this.HISPj7KHQ7 = cls2;
        this.Wja3o2vx62 = oooOooo;
    }

    public final boolean HISPj7KHQ7(Class cls) {
        return this.modelClass.isAssignableFrom(cls);
    }

    public final boolean Wja3o2vx62(Class cls, Class cls2) {
        return this.modelClass.isAssignableFrom(cls) && this.HISPj7KHQ7.isAssignableFrom(cls2);
    }
}
