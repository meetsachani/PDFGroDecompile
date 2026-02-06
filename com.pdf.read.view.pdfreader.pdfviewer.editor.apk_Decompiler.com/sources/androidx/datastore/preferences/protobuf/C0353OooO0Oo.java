package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o000oOoo.C1672HISPj7KHQ7;
import oOOO0O0O.o000oOoo.C1683OooOO0O;
import oOOO0O0O.o000oOoo.C1726Ooooo0o;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1745o00oO0O;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: androidx.datastore.preferences.protobuf.OooO0Oo  reason: case insensitive filesystem */
public abstract class C0353OooO0Oo extends C1672HISPj7KHQ7 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, C0353OooO0Oo> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected OooOOO unknownFields = OooOOO.Wja3o2vx62();

    public C0353OooO0Oo() {
        this.memoizedHashCode = 0;
    }

    public static C0353OooO0Oo BsUTWEAMAI(Class cls) {
        C0353OooO0Oo oooO0Oo = defaultInstanceMap.get(cls);
        if (oooO0Oo == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                oooO0Oo = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (oooO0Oo == null) {
            C0353OooO0Oo oooO0Oo2 = (C0353OooO0Oo) C1745o00oO0O.eyd3OXAZgV(cls);
            oooO0Oo2.getClass();
            oooO0Oo = (C0353OooO0Oo) oooO0Oo2.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE);
            if (oooO0Oo != null) {
                defaultInstanceMap.put(cls, oooO0Oo);
            } else {
                throw new IllegalStateException();
            }
        }
        return oooO0Oo;
    }

    public static void OooO0OO(Class cls, C0353OooO0Oo oooO0Oo) {
        oooO0Oo.OooO00o();
        defaultInstanceMap.put(cls, oooO0Oo);
    }

    public static final boolean SJowARcXwM(C0353OooO0Oo oooO0Oo, boolean z) {
        byte byteValue = ((Byte) oooO0Oo.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
        HISPj7KHQ7.getClass();
        boolean isInitialized = HISPj7KHQ7.Wja3o2vx62(oooO0Oo.getClass()).isInitialized(oooO0Oo);
        if (z) {
            oooO0Oo.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED);
        }
        return isInitialized;
    }

    public static Object cWbN6pumKk(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    public abstract Object DxDJysLV5r(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke);

    public final int HISPj7KHQ7(C1731Oooooo0 oooooo0) {
        int i;
        int i2;
        if (OyIbF7L6XB()) {
            if (oooooo0 == null) {
                C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
                HISPj7KHQ7.getClass();
                i2 = HISPj7KHQ7.Wja3o2vx62(getClass()).getSerializedSize(this);
            } else {
                i2 = oooooo0.getSerializedSize(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "serialized size must be non-negative, was "));
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (oooooo0 == null) {
            C1726Ooooo0o HISPj7KHQ72 = C1726Ooooo0o.HISPj7KHQ7();
            HISPj7KHQ72.getClass();
            i = HISPj7KHQ72.Wja3o2vx62(getClass()).getSerializedSize(this);
        } else {
            i = oooooo0.getSerializedSize(this);
        }
        OooO0Oo(i);
        return i;
    }

    public final void OooO00o() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final C0353OooO0Oo OooO0O0() {
        return (C0353OooO0Oo) DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public final void OooO0Oo(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
            return;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i, "serialized size must be non-negative, was "));
    }

    public final void OooO0o0(OooO0O0 oooO0O0) {
        C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
        HISPj7KHQ7.getClass();
        C1731Oooooo0 Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(getClass());
        C1683OooOO0O oooOO0O = oooO0O0.HISPj7KHQ7;
        if (oooOO0O == null) {
            oooOO0O = new C1683OooOO0O(oooO0O0);
        }
        Wja3o2vx62.HISPj7KHQ7(this, oooOO0O);
    }

    public final boolean OyIbF7L6XB() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final int R7N8DF4OVS() {
        return HISPj7KHQ7((C1731Oooooo0) null);
    }

    public final void Wja3o2vx62() {
        this.memoizedHashCode = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
        HISPj7KHQ7.getClass();
        return HISPj7KHQ7.Wja3o2vx62(getClass()).equals(this, (C0353OooO0Oo) obj);
    }

    public final void eyd3OXAZgV() {
        OooO0Oo(Integer.MAX_VALUE);
    }

    public final int hashCode() {
        if (OyIbF7L6XB()) {
            C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
            HISPj7KHQ7.getClass();
            return HISPj7KHQ7.Wja3o2vx62(getClass()).hashCode(this);
        }
        if (this.memoizedHashCode == 0) {
            C1726Ooooo0o HISPj7KHQ72 = C1726Ooooo0o.HISPj7KHQ7();
            HISPj7KHQ72.getClass();
            this.memoizedHashCode = HISPj7KHQ72.Wja3o2vx62(getClass()).hashCode(this);
        }
        return this.memoizedHashCode;
    }

    public final String toString() {
        String obj = super.toString();
        int i = C0354OooO0o0.HISPj7KHQ7;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        C0354OooO0o0.eyd3OXAZgV(this, sb, 0);
        return sb.toString();
    }
}
