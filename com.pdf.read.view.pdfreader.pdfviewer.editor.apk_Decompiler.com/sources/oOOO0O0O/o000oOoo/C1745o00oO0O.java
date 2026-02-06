package oOOO0O0O.o000oOoo;

import com.facebook.appevents.integrity.IntegrityManager;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o000oOoo.o00oO0O  reason: case insensitive filesystem */
public abstract class C1745o00oO0O {
    private static final long BOOLEAN_ARRAY_BASE_OFFSET;
    private static final long BOOLEAN_ARRAY_INDEX_SCALE;
    private static final long BUFFER_ADDRESS_OFFSET;
    private static final int BYTE_ARRAY_ALIGNMENT;
    private static final long DOUBLE_ARRAY_BASE_OFFSET;
    private static final long DOUBLE_ARRAY_INDEX_SCALE;
    private static final long FLOAT_ARRAY_BASE_OFFSET;
    private static final long FLOAT_ARRAY_INDEX_SCALE;
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS;
    private static final boolean HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
    public static final long HISPj7KHQ7;
    private static final long INT_ARRAY_BASE_OFFSET;
    private static final long INT_ARRAY_INDEX_SCALE;
    private static final boolean IS_ANDROID_32;
    private static final boolean IS_ANDROID_64;
    private static final long LONG_ARRAY_BASE_OFFSET;
    private static final long LONG_ARRAY_INDEX_SCALE;
    private static final C1746o00oO0o MEMORY_ACCESSOR;
    private static final Class<?> MEMORY_CLASS = C1671DxDJysLV5r.HISPj7KHQ7();
    private static final long OBJECT_ARRAY_BASE_OFFSET;
    private static final long OBJECT_ARRAY_INDEX_SCALE;
    private static final int STRIDE = 8;
    private static final int STRIDE_ALIGNMENT_MASK = 7;
    private static final Unsafe UNSAFE;
    public static final boolean Wja3o2vx62;

    static {
        Unsafe OooOO0O = OooOO0O();
        UNSAFE = OooOO0O;
        boolean SJowARcXwM = SJowARcXwM(Long.TYPE);
        IS_ANDROID_64 = SJowARcXwM;
        boolean SJowARcXwM2 = SJowARcXwM(Integer.TYPE);
        IS_ANDROID_32 = SJowARcXwM2;
        C1746o00oO0o o00oo0o = null;
        if (OooOO0O != null) {
            if (!C1671DxDJysLV5r.Wja3o2vx62()) {
                o00oo0o = new C1746o00oO0o(OooOO0O);
            } else if (SJowARcXwM) {
                o00oo0o = new C1746o00oO0o(OooOO0O);
            } else if (SJowARcXwM2) {
                o00oo0o = new C1746o00oO0o(OooOO0O);
            }
        }
        MEMORY_ACCESSOR = o00oo0o;
        boolean z = false;
        HAS_UNSAFE_BYTEBUFFER_OPERATIONS = o00oo0o == null ? false : o00oo0o.OooOOO0();
        HAS_UNSAFE_ARRAY_OPERATIONS = o00oo0o == null ? false : o00oo0o.OooOO0o();
        long DxDJysLV5r = (long) DxDJysLV5r(byte[].class);
        HISPj7KHQ7 = DxDJysLV5r;
        Class<boolean[]> cls = boolean[].class;
        BOOLEAN_ARRAY_BASE_OFFSET = (long) DxDJysLV5r(cls);
        BOOLEAN_ARRAY_INDEX_SCALE = (long) BsUTWEAMAI(cls);
        Class<int[]> cls2 = int[].class;
        INT_ARRAY_BASE_OFFSET = (long) DxDJysLV5r(cls2);
        INT_ARRAY_INDEX_SCALE = (long) BsUTWEAMAI(cls2);
        Class<long[]> cls3 = long[].class;
        LONG_ARRAY_BASE_OFFSET = (long) DxDJysLV5r(cls3);
        LONG_ARRAY_INDEX_SCALE = (long) BsUTWEAMAI(cls3);
        Class<float[]> cls4 = float[].class;
        FLOAT_ARRAY_BASE_OFFSET = (long) DxDJysLV5r(cls4);
        FLOAT_ARRAY_INDEX_SCALE = (long) BsUTWEAMAI(cls4);
        Class<double[]> cls5 = double[].class;
        DOUBLE_ARRAY_BASE_OFFSET = (long) DxDJysLV5r(cls5);
        DOUBLE_ARRAY_INDEX_SCALE = (long) BsUTWEAMAI(cls5);
        Class<Object[]> cls6 = Object[].class;
        OBJECT_ARRAY_BASE_OFFSET = (long) DxDJysLV5r(cls6);
        OBJECT_ARRAY_INDEX_SCALE = (long) BsUTWEAMAI(cls6);
        Field R7N8DF4OVS = R7N8DF4OVS();
        BUFFER_ADDRESS_OFFSET = (R7N8DF4OVS == null || o00oo0o == null) ? -1 : o00oo0o.OooO0Oo(R7N8DF4OVS);
        BYTE_ARRAY_ALIGNMENT = (int) (DxDJysLV5r & 7);
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z = true;
        }
        Wja3o2vx62 = z;
    }

    public static int BsUTWEAMAI(Class cls) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            return MEMORY_ACCESSOR.Wja3o2vx62(cls);
        }
        return -1;
    }

    public static int DxDJysLV5r(Class cls) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            return MEMORY_ACCESSOR.HISPj7KHQ7(cls);
        }
        return -1;
    }

    public static void HISPj7KHQ7(Throwable th) {
        Logger logger = Logger.getLogger(C1745o00oO0O.class.getName());
        Level level = Level.WARNING;
        logger.log(level, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static long OooO(Object obj, long j) {
        return MEMORY_ACCESSOR.OooO0O0(obj, j);
    }

    public static byte OooO00o(long j) {
        return MEMORY_ACCESSOR.BsUTWEAMAI(j);
    }

    public static byte OooO0O0(byte[] bArr, long j) {
        return MEMORY_ACCESSOR.R7N8DF4OVS(bArr, HISPj7KHQ7 + j);
    }

    public static byte OooO0OO(Object obj, long j) {
        return (byte) ((MEMORY_ACCESSOR.OyIbF7L6XB(obj, -4 & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte OooO0Oo(Object obj, long j) {
        return (byte) ((MEMORY_ACCESSOR.OyIbF7L6XB(obj, -4 & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static float OooO0o(Object obj, long j) {
        return MEMORY_ACCESSOR.SJowARcXwM(obj, j);
    }

    public static double OooO0o0(Object obj, long j) {
        return MEMORY_ACCESSOR.cWbN6pumKk(obj, j);
    }

    public static int OooO0oO(Object obj, long j) {
        return MEMORY_ACCESSOR.OyIbF7L6XB(obj, j);
    }

    public static long OooO0oo(long j) {
        return MEMORY_ACCESSOR.OooO00o(j);
    }

    public static Object OooOO0(Object obj, long j) {
        return MEMORY_ACCESSOR.OooO0OO(obj, j);
    }

    public static Unsafe OooOO0O() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1743o00Ooo());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean OooOO0o() {
        return HAS_UNSAFE_ARRAY_OPERATIONS;
    }

    public static long OooOOO(Field field) {
        return MEMORY_ACCESSOR.OooO0Oo(field);
    }

    public static boolean OooOOO0() {
        return HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
    }

    public static void OooOOOO(Object obj, long j, boolean z) {
        MEMORY_ACCESSOR.OooO0o0(obj, j, z);
    }

    public static void OooOOOo(byte[] bArr, long j, byte b2) {
        MEMORY_ACCESSOR.OooO0o(bArr, HISPj7KHQ7 + j, b2);
    }

    public static void OooOOo(Object obj, long j, byte b2) {
        long j2 = -4 & j;
        int i = (((int) j) & 3) << 3;
        OooOo0(obj, j2, ((255 & b2) << i) | (MEMORY_ACCESSOR.OyIbF7L6XB(obj, j2) & (~(255 << i))));
    }

    public static void OooOOo0(Object obj, long j, byte b2) {
        long j2 = -4 & j;
        int OyIbF7L6XB = MEMORY_ACCESSOR.OyIbF7L6XB(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        OooOo0(obj, j2, ((255 & b2) << i) | (OyIbF7L6XB & (~(255 << i))));
    }

    public static void OooOOoo(Object obj, long j, double d) {
        MEMORY_ACCESSOR.OooO0oO(obj, j, d);
    }

    public static void OooOo0(Object obj, long j, int i) {
        MEMORY_ACCESSOR.OooO(obj, j, i);
    }

    public static void OooOo00(Object obj, long j, float f) {
        MEMORY_ACCESSOR.OooO0oo(obj, j, f);
    }

    public static void OooOo0O(Object obj, long j, long j2) {
        MEMORY_ACCESSOR.OooOO0(obj, j, j2);
    }

    public static void OooOo0o(Object obj, long j, Object obj2) {
        MEMORY_ACCESSOR.OooOO0O(obj, j, obj2);
    }

    public static boolean OyIbF7L6XB(Object obj, long j) {
        return MEMORY_ACCESSOR.DxDJysLV5r(obj, j);
    }

    public static Field R7N8DF4OVS() {
        Field field;
        Field field2;
        Class<Buffer> cls = Buffer.class;
        if (C1671DxDJysLV5r.Wja3o2vx62()) {
            try {
                field2 = cls.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = cls.getDeclaredField(IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean SJowARcXwM(Class cls) {
        Class<byte[]> cls2 = byte[].class;
        if (!C1671DxDJysLV5r.Wja3o2vx62()) {
            return false;
        }
        try {
            Class<?> cls3 = MEMORY_CLASS;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", new Class[]{cls, cls4});
            cls3.getMethod("pokeLong", new Class[]{cls, Long.TYPE, cls4});
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", new Class[]{cls, cls5, cls4});
            cls3.getMethod("peekInt", new Class[]{cls, cls4});
            cls3.getMethod("pokeByte", new Class[]{cls, Byte.TYPE});
            cls3.getMethod("peekByte", new Class[]{cls});
            cls3.getMethod("pokeByteArray", new Class[]{cls, cls2, cls5, cls5});
            cls3.getMethod("peekByteArray", new Class[]{cls, cls2, cls5, cls5});
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static long Wja3o2vx62(ByteBuffer byteBuffer) {
        return MEMORY_ACCESSOR.OooO0O0(byteBuffer, BUFFER_ADDRESS_OFFSET);
    }

    public static void cWbN6pumKk(long j, byte[] bArr, long j2, long j3) {
        MEMORY_ACCESSOR.eyd3OXAZgV(j, bArr, j2, j3);
    }

    public static Object eyd3OXAZgV(Class cls) {
        try {
            return UNSAFE.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }
}
