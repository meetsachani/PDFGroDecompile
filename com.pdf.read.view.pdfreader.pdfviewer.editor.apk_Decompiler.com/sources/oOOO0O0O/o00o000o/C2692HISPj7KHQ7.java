package oOOO0O0O.o00o000O;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3038OoooO;

/* renamed from: oOOO0O0O.o00o000O.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C2692HISPj7KHQ7 {
    private static final int EX_BAD_PARCELABLE = -2;
    private static final int EX_ILLEGAL_ARGUMENT = -3;
    private static final int EX_ILLEGAL_STATE = -5;
    private static final int EX_NETWORK_MAIN_THREAD = -6;
    private static final int EX_NULL_POINTER = -4;
    private static final int EX_PARCELABLE = -9;
    private static final int EX_SECURITY = -1;
    private static final int EX_UNSUPPORTED_OPERATION = -7;
    private static final String TAG = "VersionedParcel";
    private static final int TYPE_BINDER = 5;
    private static final int TYPE_FLOAT = 8;
    private static final int TYPE_INTEGER = 7;
    private static final int TYPE_PARCELABLE = 2;
    private static final int TYPE_SERIALIZABLE = 3;
    private static final int TYPE_STRING = 4;
    private static final int TYPE_VERSIONED_PARCELABLE = 1;
    public final C0798eyd3OXAZgV HISPj7KHQ7;
    public final C0798eyd3OXAZgV Wja3o2vx62;
    public final C0798eyd3OXAZgV eyd3OXAZgV;

    public C2692HISPj7KHQ7(C0798eyd3OXAZgV eyd3oxazgv, C0798eyd3OXAZgV eyd3oxazgv2, C0798eyd3OXAZgV eyd3oxazgv3) {
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = eyd3oxazgv2;
        this.eyd3OXAZgV = eyd3oxazgv3;
    }

    public abstract boolean BsUTWEAMAI();

    public final Method DxDJysLV5r(Class cls) {
        String name = cls.getName();
        C0798eyd3OXAZgV eyd3oxazgv = this.Wja3o2vx62;
        Method method = (Method) eyd3oxazgv.get(name);
        if (method != null) {
            return method;
        }
        Class Wja3o2vx622 = Wja3o2vx62(cls);
        System.currentTimeMillis();
        Method declaredMethod = Wja3o2vx622.getDeclaredMethod("write", new Class[]{cls, C2692HISPj7KHQ7.class});
        eyd3oxazgv.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract C2693Wja3o2vx62 HISPj7KHQ7();

    public abstract void OooO(int i);

    public final int OooO00o(int i, int i2) {
        return !SJowARcXwM(i2) ? i : OyIbF7L6XB();
    }

    public abstract Parcelable OooO0O0();

    public abstract String OooO0OO();

    public final C2694eyd3OXAZgV OooO0Oo() {
        String OooO0OO = OooO0OO();
        if (OooO0OO == null) {
            return null;
        }
        try {
            return (C2694eyd3OXAZgV) eyd3OXAZgV(OooO0OO).invoke((Object) null, new Object[]{HISPj7KHQ7()});
        } catch (IllegalAccessException e) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e2.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (ClassNotFoundException e4) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e4);
        }
    }

    public abstract void OooO0o(boolean z);

    public abstract void OooO0o0(int i);

    public abstract void OooO0oO(byte[] bArr);

    public abstract void OooO0oo(CharSequence charSequence);

    public final void OooOO0(int i, int i2) {
        OooO0o0(i2);
        OooO(i);
    }

    public abstract void OooOO0O(Parcelable parcelable);

    public abstract void OooOO0o(String str);

    public final void OooOOO0(C2694eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            OooOO0o((String) null);
            return;
        }
        try {
            OooOO0o(Wja3o2vx62(eyd3oxazgv.getClass()).getName());
            C2693Wja3o2vx62 HISPj7KHQ72 = HISPj7KHQ7();
            try {
                DxDJysLV5r(eyd3oxazgv.getClass()).invoke((Object) null, new Object[]{eyd3oxazgv, HISPj7KHQ72});
                HISPj7KHQ72.OooOOO();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
            } catch (InvocationTargetException e2) {
                if (e2.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e2.getCause());
                }
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e4);
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(eyd3oxazgv.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }

    public abstract int OyIbF7L6XB();

    public abstract byte[] R7N8DF4OVS();

    public abstract boolean SJowARcXwM(int i);

    public final Class Wja3o2vx62(Class cls) {
        String name = cls.getName();
        C0798eyd3OXAZgV eyd3oxazgv = this.eyd3OXAZgV;
        Class cls2 = (Class) eyd3oxazgv.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(C3038OoooO.OooO0o(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        eyd3oxazgv.put(cls.getName(), cls3);
        return cls3;
    }

    public abstract CharSequence cWbN6pumKk();

    public final Method eyd3OXAZgV(String str) {
        C0798eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
        Method method = (Method) eyd3oxazgv.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Class<C2692HISPj7KHQ7> cls = C2692HISPj7KHQ7.class;
        Method declaredMethod = Class.forName(str, true, cls.getClassLoader()).getDeclaredMethod("read", new Class[]{cls});
        eyd3oxazgv.put(str, declaredMethod);
        return declaredMethod;
    }
}
