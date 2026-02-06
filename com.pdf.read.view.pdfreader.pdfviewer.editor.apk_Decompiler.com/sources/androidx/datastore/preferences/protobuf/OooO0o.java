package androidx.datastore.preferences.protobuf;

import com.artifex.sonui.editor.R;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000oOoo.C1670BsUTWEAMAI;
import oOOO0O0O.o000oOoo.C1681OooO0oo;
import oOOO0O0O.o000oOoo.C1683OooOO0O;
import oOOO0O0O.o000oOoo.C1688OooOOOo;
import oOOO0O0O.o000oOoo.C1689OooOOo;
import oOOO0O0O.o000oOoo.C1690OooOOo0;
import oOOO0O0O.o000oOoo.C1700OooOoo;
import oOOO0O0O.o000oOoo.C1702OooOooO;
import oOOO0O0O.o000oOoo.C1703OooOooo;
import oOOO0O0O.o000oOoo.C1704Oooo;
import oOOO0O0O.o000oOoo.C1705Oooo0;
import oOOO0O0O.o000oOoo.C1708Oooo00o;
import oOOO0O0O.o000oOoo.C1716OoooO0;
import oOOO0O0O.o000oOoo.C1717OoooO00;
import oOOO0O0O.o000oOoo.C1718OoooO0O;
import oOOO0O0O.o000oOoo.C1721OoooOOo;
import oOOO0O0O.o000oOoo.C1722OoooOo0;
import oOOO0O0O.o000oOoo.C1726Ooooo0o;
import oOOO0O0O.o000oOoo.C1729OooooOo;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1735R7N8DF4OVS;
import oOOO0O0O.o000oOoo.C1739eyd3OXAZgV;
import oOOO0O0O.o000oOoo.C1740o000oOoO;
import oOOO0O0O.o000oOoo.C1745o00oO0O;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import sun.misc.Unsafe;

public final class OooO0o implements C1731Oooooo0 {
    private static final int CHECK_INITIALIZED_BIT = 1024;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int HAS_HAS_BIT = 4096;
    private static final int INTS_PER_FIELD = 3;
    private static final int LEGACY_ENUM_IS_CLOSED_BIT = 2048;
    private static final int LEGACY_ENUM_IS_CLOSED_MASK = Integer.MIN_VALUE;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    private static final int REQUIRED_BIT = 256;
    private static final int REQUIRED_MASK = 268435456;
    private static final Unsafe UNSAFE = C1745o00oO0O.OooOO0O();
    private static final int UTF8_CHECK_BIT = 512;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final C1740o000oOoO defaultInstance;
    private final C1690OooOOo0 extensionSchema;
    private final boolean hasExtensions = false;
    private final int[] intArray;
    private final C1708Oooo00o listFieldSchema;
    private final boolean lite;
    private final C1716OoooO0 mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final C1721OoooOOo newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final ProtoSyntax syntax;
    private final OooOOO0 unknownFieldSchema;
    private final boolean useCachedSizeField = false;

    public OooO0o(int[] iArr, Object[] objArr, int i, int i2, C1740o000oOoO o000oooo, ProtoSyntax protoSyntax, int[] iArr2, int i3, int i4, C1721OoooOOo ooooOOo, C1708Oooo00o oooo00o, OooOOO0 oooOOO0, C1690OooOOo0 oooOOo0, C1716OoooO0 ooooO0) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i;
        this.maxFieldNumber = i2;
        this.lite = o000oooo instanceof C0353OooO0Oo;
        this.syntax = protoSyntax;
        this.intArray = iArr2;
        this.checkInitializedCount = i3;
        this.repeatedFieldOffsetStart = i4;
        this.newInstanceSchema = ooooOOo;
        this.listFieldSchema = oooo00o;
        this.unknownFieldSchema = oooOOO0;
        this.extensionSchema = oooOOo0;
        this.defaultInstance = o000oooo;
        this.mapFieldSchema = ooooO0;
    }

    public static void BsUTWEAMAI(Object obj) {
        if (!OooO0o0(obj)) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0O0(obj, "Mutating immutable message: "));
        }
    }

    public static OooOOO OooO0O0(Object obj) {
        C0353OooO0Oo oooO0Oo = (C0353OooO0Oo) obj;
        OooOOO oooOOO = oooO0Oo.unknownFields;
        if (oooOOO != OooOOO.Wja3o2vx62()) {
            return oooOOO;
        }
        OooOOO SJowARcXwM = OooOOO.SJowARcXwM();
        oooO0Oo.unknownFields = SJowARcXwM;
        return SJowARcXwM;
    }

    public static boolean OooO0o0(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C0353OooO0Oo) {
            return ((C0353OooO0Oo) obj).OyIbF7L6XB();
        }
        return true;
    }

    public static long OooOOO(int i) {
        return (long) (i & 1048575);
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x0254  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0258  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0270  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0274  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.datastore.preferences.protobuf.OooO0o OooOOO0(oOOO0O0O.o000oOoo.C1728OooooOO r32, oOOO0O0O.o000oOoo.C1721OoooOOo r33, oOOO0O0O.o000oOoo.C1708Oooo00o r34, androidx.datastore.preferences.protobuf.OooOOO0 r35, oOOO0O0O.o000oOoo.C1690OooOOo0 r36, oOOO0O0O.o000oOoo.C1716OoooO0 r37) {
        /*
            java.lang.String r0 = r32.eyd3OXAZgV()
            int r1 = r0.length()
            r2 = 0
            char r3 = r0.charAt(r2)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r3 < r5) goto L_0x001d
            r3 = 1
        L_0x0013:
            int r6 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x001e
            r3 = r6
            goto L_0x0013
        L_0x001d:
            r6 = 1
        L_0x001e:
            int r3 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x003d
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r8 = 13
        L_0x002a:
            int r9 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x003a
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            int r3 = r3 << r8
            r6 = r6 | r3
            int r8 = r8 + 13
            r3 = r9
            goto L_0x002a
        L_0x003a:
            int r3 = r3 << r8
            r6 = r6 | r3
            r3 = r9
        L_0x003d:
            if (r6 != 0) goto L_0x004d
            int[] r6 = EMPTY_INT_ARRAY
            r8 = r2
            r10 = r8
            r11 = r10
            r12 = r11
            r13 = r12
            r16 = r13
            r15 = r6
            r6 = r16
            goto L_0x015a
        L_0x004d:
            int r6 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x006c
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r8 = 13
        L_0x0059:
            int r9 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x0069
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r8
            r3 = r3 | r6
            int r8 = r8 + 13
            r6 = r9
            goto L_0x0059
        L_0x0069:
            int r6 = r6 << r8
            r3 = r3 | r6
            r6 = r9
        L_0x006c:
            int r8 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x008b
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0078:
            int r10 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r5) goto L_0x0088
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r9
            r6 = r6 | r8
            int r9 = r9 + 13
            r8 = r10
            goto L_0x0078
        L_0x0088:
            int r8 = r8 << r9
            r6 = r6 | r8
            r8 = r10
        L_0x008b:
            int r9 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r5) goto L_0x00aa
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0097:
            int r11 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r5) goto L_0x00a7
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r8 = r8 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x0097
        L_0x00a7:
            int r9 = r9 << r10
            r8 = r8 | r9
            r9 = r11
        L_0x00aa:
            int r10 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r5) goto L_0x00c9
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x00b6:
            int r12 = r10 + 1
            char r10 = r0.charAt(r10)
            if (r10 < r5) goto L_0x00c6
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x00b6
        L_0x00c6:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00c9:
            int r11 = r10 + 1
            char r10 = r0.charAt(r10)
            if (r10 < r5) goto L_0x00e8
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00d5:
            int r13 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r5) goto L_0x00e5
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00d5
        L_0x00e5:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00e8:
            int r12 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r5) goto L_0x0107
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00f4:
            int r14 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r5) goto L_0x0104
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00f4
        L_0x0104:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x0107:
            int r13 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r5) goto L_0x0126
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x0113:
            int r15 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r5) goto L_0x0123
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x0113
        L_0x0123:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x0126:
            int r14 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r5) goto L_0x0147
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0132:
            int r16 = r14 + 1
            char r14 = r0.charAt(r14)
            if (r14 < r5) goto L_0x0143
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0132
        L_0x0143:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x0147:
            int r15 = r13 + r11
            int r15 = r15 + r12
            int[] r12 = new int[r15]
            int r15 = r3 * 2
            int r15 = r15 + r6
            r6 = r3
            r16 = r13
            r3 = r14
            r13 = r9
            r31 = r12
            r12 = r8
            r8 = r15
            r15 = r31
        L_0x015a:
            sun.misc.Unsafe r9 = UNSAFE
            java.lang.Object[] r14 = r32.Wja3o2vx62()
            oOOO0O0O.o000oOoo.o000oOoO r17 = r32.HISPj7KHQ7()
            java.lang.Class r2 = r17.getClass()
            int r7 = r10 * 3
            int[] r7 = new int[r7]
            int r10 = r10 * 2
            java.lang.Object[] r10 = new java.lang.Object[r10]
            int r19 = r16 + r11
            r21 = r16
            r22 = r19
            r11 = 0
            r20 = 0
        L_0x0179:
            if (r3 >= r1) goto L_0x03d5
            int r23 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x01a1
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r4 = r23
            r23 = 13
        L_0x0189:
            int r24 = r4 + 1
            char r4 = r0.charAt(r4)
            if (r4 < r5) goto L_0x019b
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r23
            r3 = r3 | r4
            int r23 = r23 + 13
            r4 = r24
            goto L_0x0189
        L_0x019b:
            int r4 = r4 << r23
            r3 = r3 | r4
            r4 = r24
            goto L_0x01a3
        L_0x01a1:
            r4 = r23
        L_0x01a3:
            int r23 = r4 + 1
            char r4 = r0.charAt(r4)
            if (r4 < r5) goto L_0x01d0
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r5 = r23
            r23 = 13
        L_0x01b1:
            int r25 = r5 + 1
            char r5 = r0.charAt(r5)
            r26 = r1
            r1 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r1) goto L_0x01ca
            r1 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r1 = r1 << r23
            r4 = r4 | r1
            int r23 = r23 + 13
            r5 = r25
            r1 = r26
            goto L_0x01b1
        L_0x01ca:
            int r1 = r5 << r23
            r4 = r4 | r1
            r1 = r25
            goto L_0x01d4
        L_0x01d0:
            r26 = r1
            r1 = r23
        L_0x01d4:
            r5 = r4 & 255(0xff, float:3.57E-43)
            r23 = r13
            r13 = r4 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x01e1
            int r13 = r11 + 1
            r15[r11] = r20
            r11 = r13
        L_0x01e1:
            r13 = 51
            if (r5 < r13) goto L_0x028f
            int r13 = r1 + 1
            char r1 = r0.charAt(r1)
            r25 = r11
            r11 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r11) goto L_0x0210
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            r29 = 13
        L_0x01f6:
            int r30 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r11) goto L_0x020b
            r11 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r29
            r1 = r1 | r11
            int r29 = r29 + 13
            r13 = r30
            r11 = 55296(0xd800, float:7.7486E-41)
            goto L_0x01f6
        L_0x020b:
            int r11 = r13 << r29
            r1 = r1 | r11
            r13 = r30
        L_0x0210:
            int r11 = r5 + -51
            r29 = r13
            r13 = 9
            if (r11 == r13) goto L_0x023f
            r13 = 17
            if (r11 != r13) goto L_0x021d
            goto L_0x023f
        L_0x021d:
            r13 = 12
            if (r11 != r13) goto L_0x024c
            androidx.datastore.preferences.protobuf.ProtoSyntax r11 = r32.DxDJysLV5r()
            androidx.datastore.preferences.protobuf.ProtoSyntax r13 = androidx.datastore.preferences.protobuf.ProtoSyntax.PROTO2
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x0231
            r11 = r4 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L_0x024c
        L_0x0231:
            int r11 = r20 / 3
            int r11 = r11 * 2
            r13 = 1
            int r11 = r11 + r13
            int r13 = r8 + 1
            r8 = r14[r8]
            r10[r11] = r8
        L_0x023d:
            r8 = r13
            goto L_0x024c
        L_0x023f:
            int r11 = r20 / 3
            int r11 = r11 * 2
            r13 = 1
            int r11 = r11 + r13
            int r13 = r8 + 1
            r8 = r14[r8]
            r10[r11] = r8
            goto L_0x023d
        L_0x024c:
            int r1 = r1 * 2
            r11 = r14[r1]
            boolean r13 = r11 instanceof java.lang.reflect.Field
            if (r13 == 0) goto L_0x0258
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
        L_0x0256:
            r13 = r12
            goto L_0x0261
        L_0x0258:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.reflect.Field r11 = OooOoO0(r2, r11)
            r14[r1] = r11
            goto L_0x0256
        L_0x0261:
            long r11 = r9.objectFieldOffset(r11)
            int r11 = (int) r11
            int r1 = r1 + 1
            r12 = r14[r1]
            r27 = r8
            boolean r8 = r12 instanceof java.lang.reflect.Field
            if (r8 == 0) goto L_0x0274
            java.lang.reflect.Field r12 = (java.lang.reflect.Field) r12
        L_0x0272:
            r1 = r11
            goto L_0x027d
        L_0x0274:
            java.lang.String r12 = (java.lang.String) r12
            java.lang.reflect.Field r12 = OooOoO0(r2, r12)
            r14[r1] = r12
            goto L_0x0272
        L_0x027d:
            long r11 = r9.objectFieldOffset(r12)
            int r8 = (int) r11
            r11 = r27
            r12 = r29
            r27 = r3
            r29 = r13
            r3 = r14
            r13 = r1
            r1 = 0
            goto L_0x0390
        L_0x028f:
            r25 = r11
            r13 = r12
            int r11 = r8 + 1
            r12 = r14[r8]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.reflect.Field r12 = OooOoO0(r2, r12)
            r29 = r13
            r13 = 9
            if (r5 == r13) goto L_0x02a6
            r13 = 17
            if (r5 != r13) goto L_0x02ab
        L_0x02a6:
            r27 = r3
            r13 = 1
            goto L_0x031b
        L_0x02ab:
            r13 = 27
            if (r5 == r13) goto L_0x02b3
            r13 = 49
            if (r5 != r13) goto L_0x02b7
        L_0x02b3:
            r27 = r3
            r13 = 1
            goto L_0x030f
        L_0x02b7:
            r13 = 12
            if (r5 == r13) goto L_0x02f3
            r13 = 30
            if (r5 == r13) goto L_0x02f3
            r13 = 44
            if (r5 != r13) goto L_0x02c4
            goto L_0x02f3
        L_0x02c4:
            r13 = 50
            if (r5 != r13) goto L_0x02ef
            int r13 = r21 + 1
            r15[r21] = r20
            int r21 = r20 / 3
            int r21 = r21 * 2
            int r27 = r8 + 2
            r11 = r14[r11]
            r10[r21] = r11
            r11 = r4 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L_0x02e8
            int r21 = r21 + 1
            int r11 = r8 + 3
            r8 = r14[r27]
            r10[r21] = r8
            r27 = r3
            r21 = r13
        L_0x02e6:
            r3 = r14
            goto L_0x0327
        L_0x02e8:
            r21 = r13
            r11 = r27
            r27 = r3
            goto L_0x02e6
        L_0x02ef:
            r27 = r3
        L_0x02f1:
            r13 = 1
            goto L_0x02e6
        L_0x02f3:
            androidx.datastore.preferences.protobuf.ProtoSyntax r13 = r32.DxDJysLV5r()
            r27 = r3
            androidx.datastore.preferences.protobuf.ProtoSyntax r3 = androidx.datastore.preferences.protobuf.ProtoSyntax.PROTO2
            if (r13 == r3) goto L_0x0301
            r3 = r4 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L_0x02f1
        L_0x0301:
            int r3 = r20 / 3
            int r3 = r3 * 2
            r13 = 1
            int r3 = r3 + r13
            int r8 = r8 + 2
            r11 = r14[r11]
            r10[r3] = r11
        L_0x030d:
            r11 = r8
            goto L_0x02e6
        L_0x030f:
            int r3 = r20 / 3
            int r3 = r3 * 2
            int r3 = r3 + r13
            int r8 = r8 + 2
            r11 = r14[r11]
            r10[r3] = r11
            goto L_0x030d
        L_0x031b:
            int r3 = r20 / 3
            int r3 = r3 * 2
            int r3 = r3 + r13
            java.lang.Class r8 = r12.getType()
            r10[r3] = r8
            goto L_0x02e6
        L_0x0327:
            long r13 = r9.objectFieldOffset(r12)
            int r8 = (int) r13
            r12 = r4 & 4096(0x1000, float:5.74E-42)
            if (r12 == 0) goto L_0x0377
            r12 = 17
            if (r5 > r12) goto L_0x0377
            int r12 = r1 + 1
            char r1 = r0.charAt(r1)
            r13 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r13) goto L_0x0358
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x0343:
            int r24 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r13) goto L_0x0354
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r14
            r1 = r1 | r12
            int r14 = r14 + 13
            r12 = r24
            goto L_0x0343
        L_0x0354:
            int r12 = r12 << r14
            r1 = r1 | r12
            r12 = r24
        L_0x0358:
            int r14 = r6 * 2
            int r24 = r1 / 32
            int r24 = r24 + r14
            r14 = r3[r24]
            boolean r13 = r14 instanceof java.lang.reflect.Field
            if (r13 == 0) goto L_0x0367
            java.lang.reflect.Field r14 = (java.lang.reflect.Field) r14
            goto L_0x036f
        L_0x0367:
            java.lang.String r14 = (java.lang.String) r14
            java.lang.reflect.Field r14 = OooOoO0(r2, r14)
            r3[r24] = r14
        L_0x036f:
            long r13 = r9.objectFieldOffset(r14)
            int r13 = (int) r13
            int r1 = r1 % 32
            goto L_0x037d
        L_0x0377:
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r13 = r12
            r12 = r1
            r1 = 0
        L_0x037d:
            r14 = 18
            if (r5 < r14) goto L_0x038b
            r14 = 49
            if (r5 > r14) goto L_0x038b
            int r14 = r22 + 1
            r15[r22] = r8
            r22 = r14
        L_0x038b:
            r31 = r13
            r13 = r8
            r8 = r31
        L_0x0390:
            int r14 = r20 + 1
            r7[r20] = r27
            int r24 = r20 + 2
            r27 = r0
            r0 = r4 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x039f
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x03a0
        L_0x039f:
            r0 = 0
        L_0x03a0:
            r28 = r2
            r2 = r4 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L_0x03a9
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x03aa
        L_0x03a9:
            r2 = 0
        L_0x03aa:
            r0 = r0 | r2
            r2 = r4 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x03b2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x03b3
        L_0x03b2:
            r2 = 0
        L_0x03b3:
            r0 = r0 | r2
            int r2 = r5 << 20
            r0 = r0 | r2
            r0 = r0 | r13
            r7[r14] = r0
            int r20 = r20 + 3
            int r0 = r1 << 20
            r0 = r0 | r8
            r7[r24] = r0
            r14 = r3
            r8 = r11
            r3 = r12
            r13 = r23
            r11 = r25
            r1 = r26
            r0 = r27
            r2 = r28
            r12 = r29
            r5 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0179
        L_0x03d5:
            r29 = r12
            r23 = r13
            androidx.datastore.preferences.protobuf.OooO0o r0 = new androidx.datastore.preferences.protobuf.OooO0o
            oOOO0O0O.o000oOoo.o000oOoO r13 = r32.HISPj7KHQ7()
            androidx.datastore.preferences.protobuf.ProtoSyntax r14 = r32.DxDJysLV5r()
            r8 = r0
            r9 = r7
            r11 = r29
            r12 = r23
            r17 = r19
            r18 = r33
            r19 = r34
            r20 = r35
            r21 = r36
            r22 = r37
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.OooOOO0(oOOO0O0O.o000oOoo.OooooOO, oOOO0O0O.o000oOoo.OoooOOo, oOOO0O0O.o000oOoo.Oooo00o, androidx.datastore.preferences.protobuf.OooOOO0, oOOO0O0O.o000oOoo.OooOOo0, oOOO0O0O.o000oOoo.OoooO0):androidx.datastore.preferences.protobuf.OooO0o");
    }

    public static int OooOOOO(Object obj, long j) {
        return ((Integer) C1745o00oO0O.OooOO0(obj, j)).intValue();
    }

    public static long OooOOOo(Object obj, long j) {
        return ((Long) C1745o00oO0O.OooOO0(obj, j)).longValue();
    }

    public static Field OooOoO0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Field ", str, " for ");
            C0810OooO0o.OooOOo0(cls, OooOOO0, " not found. Known fields are ");
            OooOOO0.append(Arrays.toString(declaredFields));
            throw new RuntimeException(OooOOO0.toString());
        }
    }

    public static int OooOooo(int i) {
        return (i & FIELD_TYPE_MASK) >>> 20;
    }

    public static void Oooo0(int i, Object obj, C1683OooOO0O oooOO0O) {
        if (obj instanceof String) {
            oooOO0O.OooOo0o(i, (String) obj);
        } else {
            oooOO0O.eyd3OXAZgV(i, (ByteString) obj);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return r7 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return r7 + 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int R7N8DF4OVS(byte[] r6, int r7, int r8, androidx.datastore.preferences.protobuf.WireFormat$FieldType r9, java.lang.Class r10, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r11) {
        /*
            int[] r0 = oOOO0O0O.o000oOoo.C1720OoooOOO.HISPj7KHQ7
            int r9 = r9.ordinal()
            r9 = r0[r9]
            switch(r9) {
                case 1: goto L_0x00a8;
                case 2: goto L_0x00a3;
                case 3: goto L_0x0098;
                case 4: goto L_0x008d;
                case 5: goto L_0x008d;
                case 6: goto L_0x0080;
                case 7: goto L_0x0080;
                case 8: goto L_0x0073;
                case 9: goto L_0x0066;
                case 10: goto L_0x0066;
                case 11: goto L_0x0066;
                case 12: goto L_0x0059;
                case 13: goto L_0x0059;
                case 14: goto L_0x003d;
                case 15: goto L_0x002b;
                case 16: goto L_0x0019;
                case 17: goto L_0x0013;
                default: goto L_0x000b;
            }
        L_0x000b:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "unsupported field type."
            r6.<init>(r7)
            throw r6
        L_0x0013:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo0(r6, r7, r11)
            goto L_0x00bd
        L_0x0019:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO(r6, r7, r11)
            long r7 = r11.Wja3o2vx62
            long r7 = oOOO0O0O.o000oOoo.C1681OooO0oo.eyd3OXAZgV(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r11.eyd3OXAZgV = r7
            goto L_0x00bd
        L_0x002b:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo(r6, r7, r11)
            int r7 = r11.HISPj7KHQ7
            int r7 = oOOO0O0O.o000oOoo.C1681OooO0oo.Wja3o2vx62(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r11.eyd3OXAZgV = r7
            goto L_0x00bd
        L_0x003d:
            oOOO0O0O.o000oOoo.Ooooo0o r9 = oOOO0O0O.o000oOoo.C1726Ooooo0o.HISPj7KHQ7()
            oOOO0O0O.o000oOoo.Oooooo0 r9 = r9.Wja3o2vx62(r10)
            androidx.datastore.preferences.protobuf.OooO0Oo r10 = r9.newInstance()
            r0 = r10
            r1 = r9
            r2 = r6
            r3 = r7
            r4 = r8
            r5 = r11
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoo(r0, r1, r2, r3, r4, r5)
            r9.makeImmutable(r10)
            r11.eyd3OXAZgV = r10
            goto L_0x00bd
        L_0x0059:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO(r6, r7, r11)
            long r7 = r11.Wja3o2vx62
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r11.eyd3OXAZgV = r7
            goto L_0x00bd
        L_0x0066:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo(r6, r7, r11)
            int r7 = r11.HISPj7KHQ7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r11.eyd3OXAZgV = r7
            goto L_0x00bd
        L_0x0073:
            float r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0O0(r6, r7)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r11.eyd3OXAZgV = r6
        L_0x007d:
            int r6 = r7 + 4
            goto L_0x00bd
        L_0x0080:
            long r8 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OyIbF7L6XB(r6, r7)
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r11.eyd3OXAZgV = r6
        L_0x008a:
            int r6 = r7 + 8
            goto L_0x00bd
        L_0x008d:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.cWbN6pumKk(r6, r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r11.eyd3OXAZgV = r6
            goto L_0x007d
        L_0x0098:
            double r8 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.DxDJysLV5r(r6, r7)
            java.lang.Double r6 = java.lang.Double.valueOf(r8)
            r11.eyd3OXAZgV = r6
            goto L_0x008a
        L_0x00a3:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.Wja3o2vx62(r6, r7, r11)
            goto L_0x00bd
        L_0x00a8:
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO(r6, r7, r11)
            long r7 = r11.Wja3o2vx62
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x00b6
            r7 = 1
            goto L_0x00b7
        L_0x00b6:
            r7 = 0
        L_0x00b7:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r11.eyd3OXAZgV = r7
        L_0x00bd:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.R7N8DF4OVS(byte[], int, int, androidx.datastore.preferences.protobuf.WireFormat$FieldType, java.lang.Class, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }

    public final boolean DxDJysLV5r(Object obj, Object obj2, int i) {
        return OooO0OO(obj, i) == OooO0OO(obj2, i);
    }

    public final void HISPj7KHQ7(Object obj, C1683OooOO0O oooOO0O) {
        oooOO0O.getClass();
        if (Writer$FieldOrder.ASCENDING == Writer$FieldOrder.DESCENDING) {
            ((OooOOOO) this.unknownFieldSchema).getClass();
            ((C0353OooO0Oo) obj).unknownFields.OooO0O0(oooOO0O);
            if (!this.hasExtensions) {
                for (int length = this.buffer.length - 3; length >= 0; length -= 3) {
                    int Oooo000 = Oooo000(length);
                    int i = this.buffer[length];
                    switch (OooOooo(Oooo000)) {
                        case 0:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.BsUTWEAMAI(i, C1745o00oO0O.OooO0o0(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 1:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0o0(i, C1745o00oO0O.OooO0o(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 2:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOO0(i, C1745o00oO0O.OooO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 3:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOoOO(i, C1745o00oO0O.OooO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 4:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0oo(i, C1745o00oO0O.OooO0oO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 5:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0OO(i, C1745o00oO0O.OooO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 6:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooO00o(i, C1745o00oO0O.OooO0oO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 7:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.HISPj7KHQ7(i, C1745o00oO0O.OyIbF7L6XB(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 8:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                Oooo0(i, C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O);
                                break;
                            }
                        case 9:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOO0(i, C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), OooO00o(length));
                                break;
                            }
                        case 10:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.eyd3OXAZgV(i, (ByteString) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 11:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOoO0(i, C1745o00oO0O.OooO0oO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 12:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.SJowARcXwM(i, C1745o00oO0O.OooO0oO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 13:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOO(i, C1745o00oO0O.OooO0oO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 14:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOOo(i, C1745o00oO0O.OooO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 15:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOo(i, C1745o00oO0O.OooO0oO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 16:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooOo00(i, C1745o00oO0O.OooO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 17:
                            if (!OooO0OO(obj, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0oO(i, C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), OooO00o(length));
                                break;
                            }
                        case 18:
                            C0357OooOO0o.OooOoO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 19:
                            C0357OooOO0o.OooOooO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 20:
                            C0357OooOO0o.Oooo00O(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 21:
                            C0357OooOO0o.Oooo0oo(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 22:
                            C0357OooOO0o.Oooo000(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 23:
                            C0357OooOO0o.OooOoo(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 24:
                            C0357OooOO0o.OooOoo0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 25:
                            C0357OooOO0o.OooOo(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 26:
                            C0357OooOO0o.Oooo0o(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O);
                            break;
                        case 27:
                            C0357OooOO0o.Oooo00o(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, OooO00o(length));
                            break;
                        case 28:
                            C0357OooOO0o.OooOoO0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O);
                            break;
                        case 29:
                            C0357OooOO0o.Oooo0oO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 30:
                            C0357OooOO0o.OooOoOO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 31:
                            C0357OooOO0o.Oooo0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 32:
                            C0357OooOO0o.Oooo0O0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 33:
                            C0357OooOO0o.Oooo0OO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 34:
                            C0357OooOO0o.Oooo0o0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, false);
                            break;
                        case 35:
                            C0357OooOO0o.OooOoO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 36:
                            C0357OooOO0o.OooOooO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 37:
                            C0357OooOO0o.Oooo00O(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 38:
                            C0357OooOO0o.Oooo0oo(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 39:
                            C0357OooOO0o.Oooo000(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 40:
                            C0357OooOO0o.OooOoo(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 41:
                            C0357OooOO0o.OooOoo0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 42:
                            C0357OooOO0o.OooOo(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 43:
                            C0357OooOO0o.Oooo0oO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 44:
                            C0357OooOO0o.OooOoOO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 45:
                            C0357OooOO0o.Oooo0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 46:
                            C0357OooOO0o.Oooo0O0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 47:
                            C0357OooOO0o.Oooo0OO(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 48:
                            C0357OooOO0o.Oooo0o0(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, true);
                            break;
                        case 49:
                            C0357OooOO0o.OooOooo(this.buffer[length], (List) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O, OooO00o(length));
                            break;
                        case 50:
                            Oooo00o(oooOO0O, i, C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), length);
                            break;
                        case 51:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.BsUTWEAMAI(i, ((Double) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575))).doubleValue());
                                break;
                            }
                        case 52:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0o0(i, ((Float) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575))).floatValue());
                                break;
                            }
                        case 53:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOO0(i, OooOOOo(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 54:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOoOO(i, OooOOOo(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 55:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0oo(i, OooOOOO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 56:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0OO(i, OooOOOo(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 57:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooO00o(i, OooOOOO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 58:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.HISPj7KHQ7(i, ((Boolean) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575))).booleanValue());
                                break;
                            }
                        case R.styleable.AppCompatTheme_dialogCornerRadius /*59*/:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                Oooo0(i, C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), oooOO0O);
                                break;
                            }
                        case 60:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOO0(i, C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), OooO00o(length));
                                break;
                            }
                        case R.styleable.AppCompatTheme_dialogTheme /*61*/:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.eyd3OXAZgV(i, (ByteString) C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 62:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOoO0(i, OooOOOO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case R.styleable.AppCompatTheme_dividerVertical /*63*/:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.SJowARcXwM(i, OooOOOO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case 64:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOO(i, OooOOOO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /*65*/:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOOo(i, OooOOOo(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case R.styleable.AppCompatTheme_editTextBackground /*66*/:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOOo(i, OooOOOO(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case R.styleable.AppCompatTheme_editTextColor /*67*/:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooOo00(i, OooOOOo(obj, (long) (Oooo000 & 1048575)));
                                break;
                            }
                        case R.styleable.AppCompatTheme_editTextStyle /*68*/:
                            if (!OooO0o(obj, i, length)) {
                                break;
                            } else {
                                oooOO0O.OooO0oO(i, C1745o00oO0O.OooOO0(obj, (long) (Oooo000 & 1048575)), OooO00o(length));
                                break;
                            }
                    }
                }
                return;
            }
            ((C1689OooOOo) this.extensionSchema).getClass();
            C2371HISPj7KHQ7.OooOo00(obj);
            throw null;
        }
        Oooo00O(obj, oooOO0O);
    }

    public final void OooO(Object obj, Object obj2, int i) {
        if (OooO0OO(obj2, i)) {
            long Oooo000 = (long) (Oooo000(i) & 1048575);
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, Oooo000);
            if (object != null) {
                C1731Oooooo0 OooO00o = OooO00o(i);
                if (!OooO0OO(obj, i)) {
                    if (!OooO0o0(object)) {
                        unsafe.putObject(obj, Oooo000, object);
                    } else {
                        C0353OooO0Oo newInstance = OooO00o.newInstance();
                        OooO00o.mergeFrom(newInstance, object);
                        unsafe.putObject(obj, Oooo000, newInstance);
                    }
                    OooOoO(obj, i);
                    return;
                }
                Object object2 = unsafe.getObject(obj, Oooo000);
                if (!OooO0o0(object2)) {
                    C0353OooO0Oo newInstance2 = OooO00o.newInstance();
                    OooO00o.mergeFrom(newInstance2, object2);
                    unsafe.putObject(obj, Oooo000, newInstance2);
                    object2 = newInstance2;
                }
                OooO00o.mergeFrom(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.buffer[i] + " is present but null: " + obj2);
        }
    }

    public final C1731Oooooo0 OooO00o(int i) {
        int i2 = (i / 3) * 2;
        C1731Oooooo0 oooooo0 = (C1731Oooooo0) this.objects[i2];
        if (oooooo0 != null) {
            return oooooo0;
        }
        C1731Oooooo0 Wja3o2vx62 = C1726Ooooo0o.HISPj7KHQ7().Wja3o2vx62((Class) this.objects[i2 + 1]);
        this.objects[i2] = Wja3o2vx62;
        return Wja3o2vx62;
    }

    public final boolean OooO0OO(Object obj, int i) {
        int i2 = this.buffer[i + 2];
        long j = (long) (i2 & 1048575);
        if (j == 1048575) {
            int Oooo000 = Oooo000(i);
            long j2 = (long) (Oooo000 & 1048575);
            switch (OooOooo(Oooo000)) {
                case 0:
                    return Double.doubleToRawLongBits(C1745o00oO0O.OooO0o0(obj, j2)) != 0;
                case 1:
                    return Float.floatToRawIntBits(C1745o00oO0O.OooO0o(obj, j2)) != 0;
                case 2:
                    return C1745o00oO0O.OooO(obj, j2) != 0;
                case 3:
                    return C1745o00oO0O.OooO(obj, j2) != 0;
                case 4:
                    return C1745o00oO0O.OooO0oO(obj, j2) != 0;
                case 5:
                    return C1745o00oO0O.OooO(obj, j2) != 0;
                case 6:
                    return C1745o00oO0O.OooO0oO(obj, j2) != 0;
                case 7:
                    return C1745o00oO0O.OyIbF7L6XB(obj, j2);
                case 8:
                    Object OooOO0 = C1745o00oO0O.OooOO0(obj, j2);
                    if (OooOO0 instanceof String) {
                        return !((String) OooOO0).isEmpty();
                    }
                    if (OooOO0 instanceof ByteString) {
                        return !ByteString.EMPTY.equals(OooOO0);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return C1745o00oO0O.OooOO0(obj, j2) != null;
                case 10:
                    return !ByteString.EMPTY.equals(C1745o00oO0O.OooOO0(obj, j2));
                case 11:
                    return C1745o00oO0O.OooO0oO(obj, j2) != 0;
                case 12:
                    return C1745o00oO0O.OooO0oO(obj, j2) != 0;
                case 13:
                    return C1745o00oO0O.OooO0oO(obj, j2) != 0;
                case 14:
                    return C1745o00oO0O.OooO(obj, j2) != 0;
                case 15:
                    return C1745o00oO0O.OooO0oO(obj, j2) != 0;
                case 16:
                    return C1745o00oO0O.OooO(obj, j2) != 0;
                case 17:
                    return C1745o00oO0O.OooOO0(obj, j2) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            return (C1745o00oO0O.OooO0oO(obj, j) & (1 << (i2 >>> 20))) != 0;
        }
    }

    public final boolean OooO0Oo(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? OooO0OO(obj, i) : (i3 & i4) != 0;
    }

    public final boolean OooO0o(Object obj, int i, int i2) {
        return C1745o00oO0O.OooO0oO(obj, (long) (this.buffer[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(10:37|38|39|40|41|134|135|(1:137)|138|(5:157|140|(2:143|141)|235|(2:145|243)(1:244))(1:231)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:134:0x058c */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0591 A[Catch:{ all -> 0x0056 }] */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x059b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x0001 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oO(androidx.datastore.preferences.protobuf.OooOOO0 r11, oOOO0O0O.o000oOoo.C1690OooOOo0 r12, java.lang.Object r13, oOOO0O0O.o000oOoo.C1729OooooOo r14, oOOO0O0O.o000oOoo.C1688OooOOOo r15) {
        /*
            r10 = this;
            r0 = 0
        L_0x0001:
            r8 = r14
            androidx.datastore.preferences.protobuf.SJowARcXwM r8 = (androidx.datastore.preferences.protobuf.SJowARcXwM) r8     // Catch:{ all -> 0x0056 }
            int r2 = r8.HISPj7KHQ7()     // Catch:{ all -> 0x0056 }
            int r1 = r10.minFieldNumber     // Catch:{ all -> 0x0056 }
            r9 = 0
            if (r2 < r1) goto L_0x0017
            int r1 = r10.maxFieldNumber     // Catch:{ all -> 0x0056 }
            if (r2 > r1) goto L_0x0017
            int r1 = r10.OooOoo0(r2, r9)     // Catch:{ all -> 0x0056 }
        L_0x0015:
            r3 = r1
            goto L_0x0019
        L_0x0017:
            r1 = -1
            goto L_0x0015
        L_0x0019:
            if (r3 >= 0) goto L_0x007c
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L_0x003c
            int r12 = r10.checkInitializedCount
            r3 = r0
        L_0x0023:
            int r14 = r10.repeatedFieldOffsetStart
            if (r12 >= r14) goto L_0x0036
            int[] r14 = r10.intArray
            r2 = r14[r12]
            r0 = r10
            r1 = r13
            r4 = r11
            r5 = r13
            java.lang.Object r3 = r0.cWbN6pumKk(r1, r2, r3, r4, r5)
            int r12 = r12 + 1
            goto L_0x0023
        L_0x0036:
            if (r3 == 0) goto L_0x003b
            r11.DxDJysLV5r(r13, r3)
        L_0x003b:
            return
        L_0x003c:
            boolean r1 = r10.hasExtensions     // Catch:{ all -> 0x0056 }
            if (r1 != 0) goto L_0x0041
            goto L_0x004c
        L_0x0041:
            oOOO0O0O.o000oOoo.o000oOoO r1 = r10.defaultInstance     // Catch:{ all -> 0x0056 }
            r3 = r12
            oOOO0O0O.o000oOoo.OooOOo r3 = (oOOO0O0O.o000oOoo.C1689OooOOo) r3     // Catch:{ all -> 0x0056 }
            r3.getClass()     // Catch:{ all -> 0x0056 }
            r15.HISPj7KHQ7(r1, r2)     // Catch:{ all -> 0x0056 }
        L_0x004c:
            r11.getClass()     // Catch:{ all -> 0x0056 }
            if (r0 != 0) goto L_0x0059
            androidx.datastore.preferences.protobuf.OooOOO r0 = r11.HISPj7KHQ7(r13)     // Catch:{ all -> 0x0056 }
            goto L_0x0059
        L_0x0056:
            r12 = move-exception
            goto L_0x05b7
        L_0x0059:
            boolean r1 = r11.eyd3OXAZgV(r9, r0, r8)     // Catch:{ all -> 0x0056 }
            if (r1 == 0) goto L_0x0060
            goto L_0x0001
        L_0x0060:
            int r12 = r10.checkInitializedCount
            r3 = r0
        L_0x0063:
            int r14 = r10.repeatedFieldOffsetStart
            if (r12 >= r14) goto L_0x0076
            int[] r14 = r10.intArray
            r2 = r14[r12]
            r0 = r10
            r1 = r13
            r4 = r11
            r5 = r13
            java.lang.Object r3 = r0.cWbN6pumKk(r1, r2, r3, r4, r5)
            int r12 = r12 + 1
            goto L_0x0063
        L_0x0076:
            if (r3 == 0) goto L_0x007b
            r11.DxDJysLV5r(r13, r3)
        L_0x007b:
            return
        L_0x007c:
            int r4 = r10.Oooo000(r3)     // Catch:{ all -> 0x0056 }
            int r1 = OooOooo(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r5 = 2
            r6 = 3
            switch(r1) {
                case 0: goto L_0x057c;
                case 1: goto L_0x056c;
                case 2: goto L_0x055c;
                case 3: goto L_0x054c;
                case 4: goto L_0x053c;
                case 5: goto L_0x052c;
                case 6: goto L_0x051c;
                case 7: goto L_0x050c;
                case 8: goto L_0x0504;
                case 9: goto L_0x04ef;
                case 10: goto L_0x04df;
                case 11: goto L_0x04cf;
                case 12: goto L_0x04ac;
                case 13: goto L_0x049c;
                case 14: goto L_0x048c;
                case 15: goto L_0x047c;
                case 16: goto L_0x046c;
                case 17: goto L_0x0457;
                case 18: goto L_0x0446;
                case 19: goto L_0x0435;
                case 20: goto L_0x0424;
                case 21: goto L_0x0413;
                case 22: goto L_0x0402;
                case 23: goto L_0x03f1;
                case 24: goto L_0x03e0;
                case 25: goto L_0x03cf;
                case 26: goto L_0x03ca;
                case 27: goto L_0x03bc;
                case 28: goto L_0x03ab;
                case 29: goto L_0x039a;
                case 30: goto L_0x037c;
                case 31: goto L_0x036b;
                case 32: goto L_0x035a;
                case 33: goto L_0x0349;
                case 34: goto L_0x0338;
                case 35: goto L_0x0327;
                case 36: goto L_0x0316;
                case 37: goto L_0x0305;
                case 38: goto L_0x02f4;
                case 39: goto L_0x02e3;
                case 40: goto L_0x02d2;
                case 41: goto L_0x02c1;
                case 42: goto L_0x02b0;
                case 43: goto L_0x029f;
                case 44: goto L_0x0281;
                case 45: goto L_0x0270;
                case 46: goto L_0x025f;
                case 47: goto L_0x024e;
                case 48: goto L_0x023d;
                case 49: goto L_0x022b;
                case 50: goto L_0x021e;
                case 51: goto L_0x020a;
                case 52: goto L_0x01f6;
                case 53: goto L_0x01e2;
                case 54: goto L_0x01ce;
                case 55: goto L_0x01ba;
                case 56: goto L_0x01a6;
                case 57: goto L_0x0192;
                case 58: goto L_0x017e;
                case 59: goto L_0x0176;
                case 60: goto L_0x0161;
                case 61: goto L_0x0151;
                case 62: goto L_0x013d;
                case 63: goto L_0x0116;
                case 64: goto L_0x0102;
                case 65: goto L_0x00ee;
                case 66: goto L_0x00da;
                case 67: goto L_0x00c6;
                case 68: goto L_0x00b1;
                default: goto L_0x0089;
            }     // Catch:{ InvalidWireTypeException -> 0x058c }
        L_0x0089:
            if (r0 != 0) goto L_0x008f
            androidx.datastore.preferences.protobuf.OooOOO r0 = r11.HISPj7KHQ7(r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
        L_0x008f:
            boolean r1 = r11.eyd3OXAZgV(r9, r0, r8)     // Catch:{ InvalidWireTypeException -> 0x058c }
            if (r1 != 0) goto L_0x0001
            int r12 = r10.checkInitializedCount
            r3 = r0
        L_0x0098:
            int r14 = r10.repeatedFieldOffsetStart
            if (r12 >= r14) goto L_0x00ab
            int[] r14 = r10.intArray
            r2 = r14[r12]
            r0 = r10
            r1 = r13
            r4 = r11
            r5 = r13
            java.lang.Object r3 = r0.cWbN6pumKk(r1, r2, r3, r4, r5)
            int r12 = r12 + 1
            goto L_0x0098
        L_0x00ab:
            if (r3 == 0) goto L_0x00b0
            r11.DxDJysLV5r(r13, r3)
        L_0x00b0:
            return
        L_0x00b1:
            java.lang.Object r1 = r10.OooOO0o(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.o000oOoO r1 = (oOOO0O0O.o000oOoo.C1740o000oOoO) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooooo0 r4 = r10.OooO00o(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.Oooo00o(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.eyd3OXAZgV(r1, r4, r15)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOooO(r13, r2, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x00c6:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r6 = r8.OooOo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x00da:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r1 = r8.OooOo0O()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x00ee:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r6 = r8.OooOo00()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0102:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r1 = r8.OooOOo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0116:
            int r1 = r8.OooO0O0()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOoo r5 = r10.SJowARcXwM(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            if (r5 == 0) goto L_0x012d
            boolean r5 = r5.isInRange(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            if (r5 == 0) goto L_0x0127
            goto L_0x012d
        L_0x0127:
            java.lang.Object r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo0(r13, r2, r1, r0, r11)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x012d:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x013d:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r1 = r8.OooOoo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0151:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            androidx.datastore.preferences.protobuf.ByteString r1 = r8.cWbN6pumKk()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0161:
            java.lang.Object r1 = r10.OooOO0o(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.o000oOoO r1 = (oOOO0O0O.o000oOoo.C1740o000oOoO) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooooo0 r4 = r10.OooO00o(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.Oooo00o(r5)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.DxDJysLV5r(r1, r4, r15)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOooO(r13, r2, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0176:
            r10.OooOo0o(r4, r13, r8)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x017e:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            boolean r1 = r8.BsUTWEAMAI()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0192:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r1 = r8.OooO0o0()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x01a6:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r6 = r8.OooO0oO()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x01ba:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r1 = r8.OooOO0o()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x01ce:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r6 = r8.OooOooo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x01e2:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r6 = r8.OooOOO()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x01f6:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            float r1 = r8.OooO()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Float r1 = java.lang.Float.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x020a:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            double r6 = r8.OyIbF7L6XB()     // Catch:{ InvalidWireTypeException -> 0x058c }
            java.lang.Double r1 = java.lang.Double.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoOO(r13, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x021e:
            java.lang.Object r4 = r10.OyIbF7L6XB(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r1 = r10
            r2 = r13
            r5 = r15
            r6 = r8
            r1.OooO0oo(r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x022b:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooooo0 r6 = r10.OooO00o(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r1 = r10
            r2 = r13
            r3 = r4
            r5 = r8
            r7 = r15
            r1.OooOo0(r2, r3, r5, r6, r7)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x023d:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOoO0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x024e:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOo0o(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x025f:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOo0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0270:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOOoo(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0281:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r4 = r1.Wja3o2vx62(r4, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO0OO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOoo r5 = r10.SJowARcXwM(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r1 = r13
            r3 = r4
            r4 = r5
            r5 = r0
            r6 = r11
            java.lang.Object r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOOo0(r1, r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x029f:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOooO(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x02b0:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.R7N8DF4OVS(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x02c1:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO0o(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x02d2:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO0oo(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x02e3:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOOO0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x02f4:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.Oooo000(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0305:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOOOO(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0316:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOO0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0327:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO00o(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0338:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOoO0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0349:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOo0o(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x035a:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOo0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x036b:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOOoo(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x037c:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r4 = r1.Wja3o2vx62(r4, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO0OO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOoo r5 = r10.SJowARcXwM(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r1 = r13
            r3 = r4
            r4 = r5
            r5 = r0
            r6 = r11
            java.lang.Object r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOOo0(r1, r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x039a:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOooO(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x03ab:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.SJowARcXwM(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x03bc:
            oOOO0O0O.o000oOoo.Oooooo0 r5 = r10.OooO00o(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r1 = r10
            r2 = r13
            r3 = r4
            r4 = r8
            r6 = r15
            r1.OooOo0O(r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x03ca:
            r10.OooOo(r4, r13, r8)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x03cf:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.R7N8DF4OVS(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x03e0:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO0o(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x03f1:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO0oo(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0402:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOOO0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0413:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.Oooo000(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0424:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOOOO(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0435:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooOO0(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0446:
            oOOO0O0O.o000oOoo.Oooo00o r1 = r10.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r2 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooo0 r1 = (oOOO0O0O.o000oOoo.C1705Oooo0) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOooO r1 = r1.Wja3o2vx62(r2, r13)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.OooO00o(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0457:
            java.lang.Object r1 = r10.OooOO0O(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.o000oOoO r1 = (oOOO0O0O.o000oOoo.C1740o000oOoO) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooooo0 r2 = r10.OooO00o(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.Oooo00o(r6)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.eyd3OXAZgV(r1, r2, r15)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoo(r13, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x046c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r4 = r8.OooOo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0O(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x047c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r4 = r8.OooOo0O()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x048c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r4 = r8.OooOo00()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0O(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x049c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r4 = r8.OooOOo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x04ac:
            int r1 = r8.OooO0O0()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.OooOoo r5 = r10.SJowARcXwM(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            if (r5 == 0) goto L_0x04c3
            boolean r5 = r5.isInRange(r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            if (r5 == 0) goto L_0x04bd
            goto L_0x04c3
        L_0x04bd:
            java.lang.Object r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo0(r13, r2, r1, r0, r11)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x04c3:
            long r4 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0(r13, r4, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x04cf:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r4 = r8.OooOoo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x04df:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            androidx.datastore.preferences.protobuf.ByteString r4 = r8.cWbN6pumKk()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0o(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x04ef:
            java.lang.Object r1 = r10.OooOO0O(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.o000oOoO r1 = (oOOO0O0O.o000oOoo.C1740o000oOoO) r1     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.Oooooo0 r2 = r10.OooO00o(r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.Oooo00o(r5)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r8.DxDJysLV5r(r1, r2, r15)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoo(r13, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x0504:
            r10.OooOo0o(r4, r13, r8)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x050c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            boolean r4 = r8.BsUTWEAMAI()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOO(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x051c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r4 = r8.OooO0o0()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x052c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r4 = r8.OooO0oO()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0O(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x053c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            int r4 = r8.OooOO0o()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x054c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r4 = r8.OooOooo()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0O(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x055c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            long r4 = r8.OooOOO()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo0O(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x056c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            float r4 = r8.OooO()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo00(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x057c:
            long r1 = OooOOO(r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            double r4 = r8.OyIbF7L6XB()     // Catch:{ InvalidWireTypeException -> 0x058c }
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOoo(r13, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x058c }
            r10.OooOoO(r13, r3)     // Catch:{ InvalidWireTypeException -> 0x058c }
            goto L_0x0001
        L_0x058c:
            r11.getClass()     // Catch:{ all -> 0x0056 }
            if (r0 != 0) goto L_0x0595
            androidx.datastore.preferences.protobuf.OooOOO r0 = r11.HISPj7KHQ7(r13)     // Catch:{ all -> 0x0056 }
        L_0x0595:
            boolean r1 = r11.eyd3OXAZgV(r9, r0, r8)     // Catch:{ all -> 0x0056 }
            if (r1 != 0) goto L_0x0001
            int r12 = r10.checkInitializedCount
            r3 = r0
        L_0x059e:
            int r14 = r10.repeatedFieldOffsetStart
            if (r12 >= r14) goto L_0x05b1
            int[] r14 = r10.intArray
            r2 = r14[r12]
            r0 = r10
            r1 = r13
            r4 = r11
            r5 = r13
            java.lang.Object r3 = r0.cWbN6pumKk(r1, r2, r3, r4, r5)
            int r12 = r12 + 1
            goto L_0x059e
        L_0x05b1:
            if (r3 == 0) goto L_0x05b6
            r11.DxDJysLV5r(r13, r3)
        L_0x05b6:
            return
        L_0x05b7:
            int r14 = r10.checkInitializedCount
            r3 = r0
        L_0x05ba:
            int r15 = r10.repeatedFieldOffsetStart
            if (r14 >= r15) goto L_0x05cd
            int[] r15 = r10.intArray
            r2 = r15[r14]
            r0 = r10
            r1 = r13
            r4 = r11
            r5 = r13
            java.lang.Object r3 = r0.cWbN6pumKk(r1, r2, r3, r4, r5)
            int r14 = r14 + 1
            goto L_0x05ba
        L_0x05cd:
            if (r3 == 0) goto L_0x05d2
            r11.DxDJysLV5r(r13, r3)
        L_0x05d2:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.OooO0oO(androidx.datastore.preferences.protobuf.OooOOO0, oOOO0O0O.o000oOoo.OooOOo0, java.lang.Object, oOOO0O0O.o000oOoo.OooooOo, oOOO0O0O.o000oOoo.OooOOOo):void");
    }

    public final void OooO0oo(Object obj, int i, Object obj2, C1688OooOOOo oooOOOo, C1729OooooOo oooooOo) {
        long Oooo000 = (long) (Oooo000(i) & 1048575);
        Object OooOO0 = C1745o00oO0O.OooOO0(obj, Oooo000);
        if (OooOO0 == null) {
            OooOO0 = ((C1718OoooO0O) this.mapFieldSchema).R7N8DF4OVS();
            C1745o00oO0O.OooOo0o(obj, Oooo000, OooOO0);
        } else if (((C1718OoooO0O) this.mapFieldSchema).DxDJysLV5r(OooOO0)) {
            MapFieldLite R7N8DF4OVS = ((C1718OoooO0O) this.mapFieldSchema).R7N8DF4OVS();
            ((C1718OoooO0O) this.mapFieldSchema).BsUTWEAMAI(R7N8DF4OVS, OooOO0);
            C1745o00oO0O.OooOo0o(obj, Oooo000, R7N8DF4OVS);
            OooOO0 = R7N8DF4OVS;
        }
        ((C1718OoooO0O) this.mapFieldSchema).getClass();
        ((C1718OoooO0O) this.mapFieldSchema).getClass();
        ((SJowARcXwM) oooooOo).OooOOOo((MapFieldLite) OooOO0, ((C1717OoooO00) obj2).eyd3OXAZgV(), oooOOOo);
    }

    public final void OooOO0(Object obj, Object obj2, int i) {
        int i2 = this.buffer[i];
        if (OooO0o(obj2, i2, i)) {
            long Oooo000 = (long) (Oooo000(i) & 1048575);
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, Oooo000);
            if (object != null) {
                C1731Oooooo0 OooO00o = OooO00o(i);
                if (!OooO0o(obj, i2, i)) {
                    if (!OooO0o0(object)) {
                        unsafe.putObject(obj, Oooo000, object);
                    } else {
                        C0353OooO0Oo newInstance = OooO00o.newInstance();
                        OooO00o.mergeFrom(newInstance, object);
                        unsafe.putObject(obj, Oooo000, newInstance);
                    }
                    OooOoOO(obj, i2, i);
                    return;
                }
                Object object2 = unsafe.getObject(obj, Oooo000);
                if (!OooO0o0(object2)) {
                    C0353OooO0Oo newInstance2 = OooO00o.newInstance();
                    OooO00o.mergeFrom(newInstance2, object2);
                    unsafe.putObject(obj, Oooo000, newInstance2);
                    object2 = newInstance2;
                }
                OooO00o.mergeFrom(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.buffer[i] + " is present but null: " + obj2);
        }
    }

    public final Object OooOO0O(Object obj, int i) {
        C1731Oooooo0 OooO00o = OooO00o(i);
        long Oooo000 = (long) (Oooo000(i) & 1048575);
        if (!OooO0OO(obj, i)) {
            return OooO00o.newInstance();
        }
        Object object = UNSAFE.getObject(obj, Oooo000);
        if (OooO0o0(object)) {
            return object;
        }
        C0353OooO0Oo newInstance = OooO00o.newInstance();
        if (object != null) {
            OooO00o.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    public final Object OooOO0o(Object obj, int i, int i2) {
        C1731Oooooo0 OooO00o = OooO00o(i2);
        if (!OooO0o(obj, i, i2)) {
            return OooO00o.newInstance();
        }
        Object object = UNSAFE.getObject(obj, (long) (Oooo000(i2) & 1048575));
        if (OooO0o0(object)) {
            return object;
        }
        C0353OooO0Oo newInstance = OooO00o.newInstance();
        if (object != null) {
            OooO00o.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: androidx.datastore.preferences.protobuf.OooOOO} */
    /* JADX WARNING: type inference failed for: r0v46, types: [oOOO0O0O.o000oOoo.OooOooO, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02b2, code lost:
        r19 = r7;
        r26 = r8;
        r27 = r10;
        r2 = r11;
        r8 = r13;
        r7 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x034d, code lost:
        if (r0 != r15) goto L_0x034f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0369, code lost:
        r8 = r32;
        r7 = r34;
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0399, code lost:
        if (r0 != r15) goto L_0x034f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x03bd, code lost:
        if (r0 != r15) goto L_0x034f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ef, code lost:
        r4 = r7 | r22;
        r11 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f3, code lost:
        r2 = r8;
        r3 = r13;
        r1 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0129, code lost:
        r4 = r7 | r22;
        r11 = r34;
        r0 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x012f, code lost:
        r11 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0249, code lost:
        r0 = r11 + 8;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x03ef  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OooOOo(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r35) {
        /*
            r29 = this;
            r15 = r29
            r14 = r30
            r12 = r31
            r13 = r33
            r11 = r34
            r9 = r35
            BsUTWEAMAI(r30)
            sun.misc.Unsafe r10 = UNSAFE
            r0 = r32
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001a:
            if (r0 >= r13) goto L_0x040a
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0029
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo0o(r0, r12, r3, r9)
            int r3 = r9.HISPj7KHQ7
            goto L_0x002e
        L_0x0029:
            r28 = r3
            r3 = r0
            r0 = r28
        L_0x002e:
            int r8 = r3 >>> 3
            r6 = r3 & 7
            r7 = 3
            if (r8 <= r1) goto L_0x0047
            int r2 = r2 / r7
            int r1 = r15.minFieldNumber
            if (r8 < r1) goto L_0x0043
            int r1 = r15.maxFieldNumber
            if (r8 > r1) goto L_0x0043
            int r1 = r15.OooOoo0(r8, r2)
            goto L_0x0044
        L_0x0043:
            r1 = -1
        L_0x0044:
            r2 = 0
        L_0x0045:
            r7 = -1
            goto L_0x0058
        L_0x0047:
            int r1 = r15.minFieldNumber
            if (r8 < r1) goto L_0x0055
            int r1 = r15.maxFieldNumber
            if (r8 > r1) goto L_0x0055
            r2 = 0
            int r1 = r15.OooOoo0(r8, r2)
            goto L_0x0045
        L_0x0055:
            r2 = 0
            r1 = -1
            goto L_0x0045
        L_0x0058:
            if (r1 != r7) goto L_0x006d
            r16 = r2
            r26 = r16
            r19 = r4
            r25 = r5
            r17 = r7
            r18 = r8
            r27 = r10
            r7 = r11
            r2 = r0
            r8 = r3
            goto L_0x03c0
        L_0x006d:
            int[] r2 = r15.buffer
            int r17 = r1 + 1
            r2 = r2[r17]
            int r11 = OooOooo(r2)
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r2 & r16
            r20 = r2
            r19 = r3
            long r2 = (long) r7
            r7 = 17
            r21 = r0
            if (r11 > r7) goto L_0x02be
            int[] r7 = r15.buffer
            int r22 = r1 + 2
            r7 = r7[r22]
            int r22 = r7 >>> 20
            r0 = 1
            int r22 = r0 << r22
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r7 & r13
            r16 = r1
            if (r7 == r5) goto L_0x00ad
            if (r5 == r13) goto L_0x00a0
            long r0 = (long) r5
            r10.putInt(r14, r0, r4)
        L_0x00a0:
            if (r7 != r13) goto L_0x00a4
            r0 = 0
            goto L_0x00a9
        L_0x00a4:
            long r0 = (long) r7
            int r0 = r10.getInt(r14, r0)
        L_0x00a9:
            r25 = r7
            r7 = r0
            goto L_0x00b0
        L_0x00ad:
            r7 = r4
            r25 = r5
        L_0x00b0:
            r0 = 5
            switch(r11) {
                case 0: goto L_0x029b;
                case 1: goto L_0x0282;
                case 2: goto L_0x0266;
                case 3: goto L_0x0266;
                case 4: goto L_0x024d;
                case 5: goto L_0x022e;
                case 6: goto L_0x0215;
                case 7: goto L_0x01f2;
                case 8: goto L_0x01cd;
                case 9: goto L_0x01a5;
                case 10: goto L_0x018b;
                case 11: goto L_0x024d;
                case 12: goto L_0x014e;
                case 13: goto L_0x0215;
                case 14: goto L_0x022e;
                case 15: goto L_0x0132;
                case 16: goto L_0x010b;
                case 17: goto L_0x00c2;
                default: goto L_0x00b4;
            }
        L_0x00b4:
            r18 = r8
            r8 = r16
            r13 = r19
            r11 = r21
            r16 = 0
            r17 = -1
            goto L_0x02b2
        L_0x00c2:
            r0 = 3
            if (r6 != r0) goto L_0x00fd
            r1 = r16
            java.lang.Object r11 = r15.OooOO0O(r14, r1)
            int r0 = r8 << 3
            r5 = r0 | 4
            oOOO0O0O.o000oOoo.Oooooo0 r2 = r15.OooO00o(r1)
            r4 = r21
            r0 = r11
            r6 = r1
            r1 = r2
            r16 = 0
            r2 = r31
            r13 = r19
            r3 = r4
            r4 = r33
            r18 = r8
            r17 = -1
            r8 = r6
            r6 = r35
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoo0(r0, r1, r2, r3, r4, r5, r6)
            r15.OooOoo(r14, r8, r11)
        L_0x00ef:
            r4 = r7 | r22
            r11 = r34
        L_0x00f3:
            r2 = r8
            r3 = r13
            r1 = r18
        L_0x00f7:
            r5 = r25
            r13 = r33
            goto L_0x001a
        L_0x00fd:
            r18 = r8
            r8 = r16
            r13 = r19
            r16 = 0
            r17 = -1
            r11 = r21
            goto L_0x02b2
        L_0x010b:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r16 = 0
            r17 = -1
            if (r6 != 0) goto L_0x012f
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO(r12, r4, r9)
            long r0 = r9.Wja3o2vx62
            long r4 = oOOO0O0O.o000oOoo.C1681OooO0oo.eyd3OXAZgV(r0)
            r0 = r10
            r1 = r30
            r0.putLong(r1, r2, r4)
        L_0x0129:
            r4 = r7 | r22
            r11 = r34
            r0 = r6
            goto L_0x00f3
        L_0x012f:
            r11 = r4
            goto L_0x02b2
        L_0x0132:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r16 = 0
            r17 = -1
            if (r6 != 0) goto L_0x012f
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo(r12, r4, r9)
            int r1 = r9.HISPj7KHQ7
            int r1 = oOOO0O0O.o000oOoo.C1681OooO0oo.Wja3o2vx62(r1)
            r10.putInt(r14, r2, r1)
            goto L_0x00ef
        L_0x014e:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r16 = 0
            r17 = -1
            if (r6 != 0) goto L_0x012f
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo(r12, r4, r9)
            int r1 = r9.HISPj7KHQ7
            oOOO0O0O.o000oOoo.OooOoo r4 = r15.SJowARcXwM(r8)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r20 & r5
            if (r5 == 0) goto L_0x0186
            if (r4 == 0) goto L_0x0186
            boolean r4 = r4.isInRange(r1)
            if (r4 == 0) goto L_0x0175
            goto L_0x0186
        L_0x0175:
            androidx.datastore.preferences.protobuf.OooOOO r2 = OooO0O0(r30)
            long r3 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r2.OooO00o(r13, r1)
            r11 = r34
            r4 = r7
            goto L_0x00f3
        L_0x0186:
            r10.putInt(r14, r2, r1)
            goto L_0x00ef
        L_0x018b:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r0 = 2
            r16 = 0
            r17 = -1
            if (r6 != r0) goto L_0x012f
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.Wja3o2vx62(r12, r4, r9)
            java.lang.Object r1 = r9.eyd3OXAZgV
            r10.putObject(r14, r2, r1)
            goto L_0x00ef
        L_0x01a5:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r0 = 2
            r16 = 0
            r17 = -1
            if (r6 != r0) goto L_0x012f
            java.lang.Object r6 = r15.OooOO0O(r14, r8)
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r15.OooO00o(r8)
            r0 = r6
            r2 = r31
            r3 = r4
            r4 = r33
            r5 = r35
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoo(r0, r1, r2, r3, r4, r5)
            r15.OooOoo(r14, r8, r6)
            goto L_0x00ef
        L_0x01cd:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r0 = 2
            r16 = 0
            r17 = -1
            if (r6 != r0) goto L_0x012f
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r20 & r0
            if (r0 == 0) goto L_0x01e7
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo0(r12, r4, r9)
            goto L_0x01eb
        L_0x01e7:
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOo(r12, r4, r9)
        L_0x01eb:
            java.lang.Object r1 = r9.eyd3OXAZgV
            r10.putObject(r14, r2, r1)
            goto L_0x00ef
        L_0x01f2:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r16 = 0
            r17 = -1
            if (r6 != 0) goto L_0x012f
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO(r12, r4, r9)
            long r4 = r9.Wja3o2vx62
            r19 = 0
            int r1 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r1 == 0) goto L_0x020e
            r1 = 1
            goto L_0x0210
        L_0x020e:
            r1 = r16
        L_0x0210:
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOO(r14, r2, r1)
            goto L_0x00ef
        L_0x0215:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r16 = 0
            r17 = -1
            if (r6 != r0) goto L_0x012f
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.cWbN6pumKk(r12, r4)
            r10.putInt(r14, r2, r0)
            int r0 = r4 + 4
            goto L_0x00ef
        L_0x022e:
            r18 = r8
            r8 = r16
            r13 = r19
            r4 = r21
            r0 = 1
            r16 = 0
            r17 = -1
            if (r6 != r0) goto L_0x012f
            long r5 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OyIbF7L6XB(r12, r4)
            r0 = r10
            r1 = r30
            r11 = r4
            r4 = r5
            r0.putLong(r1, r2, r4)
        L_0x0249:
            int r0 = r11 + 8
            goto L_0x00ef
        L_0x024d:
            r18 = r8
            r8 = r16
            r13 = r19
            r11 = r21
            r16 = 0
            r17 = -1
            if (r6 != 0) goto L_0x02b2
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo(r12, r11, r9)
            int r1 = r9.HISPj7KHQ7
            r10.putInt(r14, r2, r1)
            goto L_0x00ef
        L_0x0266:
            r18 = r8
            r8 = r16
            r13 = r19
            r11 = r21
            r16 = 0
            r17 = -1
            if (r6 != 0) goto L_0x02b2
            int r6 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO(r12, r11, r9)
            long r4 = r9.Wja3o2vx62
            r0 = r10
            r1 = r30
            r0.putLong(r1, r2, r4)
            goto L_0x0129
        L_0x0282:
            r18 = r8
            r8 = r16
            r13 = r19
            r11 = r21
            r16 = 0
            r17 = -1
            if (r6 != r0) goto L_0x02b2
            float r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0O0(r12, r11)
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOo00(r14, r2, r0)
            int r0 = r11 + 4
            goto L_0x00ef
        L_0x029b:
            r18 = r8
            r8 = r16
            r13 = r19
            r11 = r21
            r0 = 1
            r16 = 0
            r17 = -1
            if (r6 != r0) goto L_0x02b2
            double r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.DxDJysLV5r(r12, r11)
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOoo(r14, r2, r0)
            goto L_0x0249
        L_0x02b2:
            r19 = r7
            r26 = r8
            r27 = r10
            r2 = r11
            r8 = r13
            r7 = r34
            goto L_0x03c0
        L_0x02be:
            r18 = r8
            r13 = r19
            r7 = r21
            r16 = 0
            r17 = -1
            r8 = r1
            r0 = 27
            if (r11 != r0) goto L_0x031d
            r0 = 2
            if (r6 != r0) goto L_0x0310
            java.lang.Object r0 = r10.getObject(r14, r2)
            oOOO0O0O.o000oOoo.OooOooO r0 = (oOOO0O0O.o000oOoo.C1702OooOooO) r0
            oOOO0O0O.o000oOoo.eyd3OXAZgV r0 = (oOOO0O0O.o000oOoo.C1739eyd3OXAZgV) r0
            boolean r1 = r0.isModifiable()
            if (r1 != 0) goto L_0x02f0
            int r1 = r0.size()
            if (r1 != 0) goto L_0x02e7
            r1 = 10
            goto L_0x02e9
        L_0x02e7:
            int r1 = r1 * 2
        L_0x02e9:
            oOOO0O0O.o000oOoo.OooOooO r0 = r0.mutableCopyWithCapacity(r1)
            r10.putObject(r14, r2, r0)
        L_0x02f0:
            r6 = r0
            oOOO0O0O.o000oOoo.Oooooo0 r0 = r15.OooO00o(r8)
            r1 = r13
            r2 = r31
            r3 = r7
            r19 = r4
            r4 = r33
            r25 = r5
            r5 = r6
            r6 = r35
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0o(r0, r1, r2, r3, r4, r5, r6)
            r11 = r34
            r2 = r8
            r3 = r13
            r1 = r18
            r4 = r19
            goto L_0x00f7
        L_0x0310:
            r19 = r4
            r25 = r5
            r15 = r7
            r26 = r8
            r27 = r10
            r32 = r13
            goto L_0x039c
        L_0x031d:
            r19 = r4
            r25 = r5
            r0 = 49
            if (r11 > r0) goto L_0x0370
            r4 = r20
            long r4 = (long) r4
            r0 = r29
            r1 = r30
            r20 = r2
            r2 = r31
            r3 = r7
            r22 = r4
            r4 = r33
            r5 = r13
            r24 = r6
            r6 = r18
            r15 = r7
            r7 = r24
            r26 = r8
            r27 = r10
            r9 = r22
            r32 = r13
            r12 = r20
            r14 = r35
            int r0 = r0.OooOo00(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x0369
        L_0x034f:
            r15 = r29
            r14 = r30
            r12 = r31
            r3 = r32
            r13 = r33
            r11 = r34
            r9 = r35
        L_0x035d:
            r1 = r18
            r4 = r19
            r5 = r25
            r2 = r26
            r10 = r27
            goto L_0x001a
        L_0x0369:
            r8 = r32
            r7 = r34
            r2 = r0
            goto L_0x03c0
        L_0x0370:
            r24 = r6
            r15 = r7
            r26 = r8
            r27 = r10
            r32 = r13
            r4 = r20
            r20 = r2
            r0 = 50
            if (r11 != r0) goto L_0x03a2
            r7 = r24
            r0 = 2
            if (r7 != r0) goto L_0x039c
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r15
            r4 = r33
            r5 = r26
            r6 = r20
            r8 = r35
            int r0 = r0.OooOOo0(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x0369
            goto L_0x034f
        L_0x039c:
            r8 = r32
            r7 = r34
            r2 = r15
            goto L_0x03c0
        L_0x03a2:
            r7 = r24
            r0 = r29
            r1 = r30
            r8 = r4
            r2 = r31
            r3 = r15
            r4 = r33
            r5 = r32
            r6 = r18
            r9 = r11
            r10 = r20
            r12 = r26
            r13 = r35
            int r0 = r0.OooOOoo(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x0369
            goto L_0x034f
        L_0x03c0:
            if (r8 != r7) goto L_0x03cf
            if (r7 == 0) goto L_0x03cf
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r29
            r6 = r2
            r4 = r19
            r5 = r25
            goto L_0x0417
        L_0x03cf:
            r9 = r29
            boolean r0 = r9.hasExtensions
            r10 = r35
            if (r0 == 0) goto L_0x03ef
            oOOO0O0O.o000oOoo.OooOOOo r0 = r10.DxDJysLV5r
            oOOO0O0O.o000oOoo.OooOOOo r1 = oOOO0O0O.o000oOoo.C1688OooOOOo.Wja3o2vx62()
            if (r0 == r1) goto L_0x03ef
            oOOO0O0O.o000oOoo.o000oOoO r5 = r9.defaultInstance
            r0 = r8
            r1 = r31
            r3 = r33
            r4 = r30
            r6 = r35
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.R7N8DF4OVS(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x03fe
        L_0x03ef:
            androidx.datastore.preferences.protobuf.OooOOO r4 = OooO0O0(r30)
            r0 = r8
            r1 = r31
            r3 = r33
            r5 = r35
            int r0 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo0O(r0, r1, r2, r3, r4, r5)
        L_0x03fe:
            r14 = r30
            r12 = r31
            r13 = r33
            r11 = r7
            r3 = r8
            r15 = r9
            r9 = r10
            goto L_0x035d
        L_0x040a:
            r19 = r4
            r25 = r5
            r27 = r10
            r7 = r11
            r9 = r15
            r6 = r0
            r8 = r3
            r0 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0417:
            if (r5 == r0) goto L_0x0422
            long r0 = (long) r5
            r10 = r30
            r2 = r27
            r2.putInt(r10, r0, r4)
            goto L_0x0424
        L_0x0422:
            r10 = r30
        L_0x0424:
            int r0 = r9.checkInitializedCount
            r1 = 0
            r11 = r0
            r3 = r1
        L_0x0429:
            int r0 = r9.repeatedFieldOffsetStart
            if (r11 >= r0) goto L_0x0443
            int[] r0 = r9.intArray
            r2 = r0[r11]
            androidx.datastore.preferences.protobuf.OooOOO0 r4 = r9.unknownFieldSchema
            r0 = r29
            r1 = r30
            r5 = r30
            java.lang.Object r0 = r0.cWbN6pumKk(r1, r2, r3, r4, r5)
            r3 = r0
            androidx.datastore.preferences.protobuf.OooOOO r3 = (androidx.datastore.preferences.protobuf.OooOOO) r3
            int r11 = r11 + 1
            goto L_0x0429
        L_0x0443:
            if (r3 == 0) goto L_0x044a
            androidx.datastore.preferences.protobuf.OooOOO0 r0 = r9.unknownFieldSchema
            r0.DxDJysLV5r(r10, r3)
        L_0x044a:
            if (r7 != 0) goto L_0x0456
            r0 = r33
            if (r6 != r0) goto L_0x0451
            goto L_0x045c
        L_0x0451:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        L_0x0456:
            r0 = r33
            if (r6 > r0) goto L_0x045d
            if (r8 != r7) goto L_0x045d
        L_0x045c:
            return r6
        L_0x045d:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.OooOOo(java.lang.Object, byte[], int, int, int, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r1v10, types: [int, byte] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OooOOo0(java.lang.Object r18, byte[] r19, int r20, int r21, int r22, long r23, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r25) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r7 = r19
            r8 = r21
            r2 = r23
            r9 = r25
            sun.misc.Unsafe r4 = UNSAFE
            r5 = r22
            java.lang.Object r5 = r0.OyIbF7L6XB(r5)
            java.lang.Object r6 = r4.getObject(r1, r2)
            oOOO0O0O.o000oOoo.OoooO0 r10 = r0.mapFieldSchema
            oOOO0O0O.o000oOoo.OoooO0O r10 = (oOOO0O0O.o000oOoo.C1718OoooO0O) r10
            boolean r10 = r10.DxDJysLV5r(r6)
            if (r10 == 0) goto L_0x0035
            oOOO0O0O.o000oOoo.OoooO0 r10 = r0.mapFieldSchema
            oOOO0O0O.o000oOoo.OoooO0O r10 = (oOOO0O0O.o000oOoo.C1718OoooO0O) r10
            androidx.datastore.preferences.protobuf.MapFieldLite r10 = r10.R7N8DF4OVS()
            oOOO0O0O.o000oOoo.OoooO0 r11 = r0.mapFieldSchema
            oOOO0O0O.o000oOoo.OoooO0O r11 = (oOOO0O0O.o000oOoo.C1718OoooO0O) r11
            r11.BsUTWEAMAI(r10, r6)
            r4.putObject(r1, r2, r10)
            r6 = r10
        L_0x0035:
            oOOO0O0O.o000oOoo.OoooO0 r1 = r0.mapFieldSchema
            oOOO0O0O.o000oOoo.OoooO0O r1 = (oOOO0O0O.o000oOoo.C1718OoooO0O) r1
            oOOO0O0O.o000oOoo.Oooo r10 = r1.HISPj7KHQ7(r5)
            oOOO0O0O.o000oOoo.OoooO0 r1 = r0.mapFieldSchema
            oOOO0O0O.o000oOoo.OoooO0O r1 = (oOOO0O0O.o000oOoo.C1718OoooO0O) r1
            androidx.datastore.preferences.protobuf.MapFieldLite r11 = r1.Wja3o2vx62(r6)
            r1 = r20
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo(r7, r1, r9)
            int r2 = r9.HISPj7KHQ7
            if (r2 < 0) goto L_0x00bc
            int r3 = r8 - r1
            if (r2 > r3) goto L_0x00bc
            int r12 = r1 + r2
            java.lang.Object r2 = r10.Wja3o2vx62
            java.lang.Object r13 = r10.DxDJysLV5r
            r14 = r2
            r15 = r13
        L_0x005b:
            if (r1 >= r12) goto L_0x00b1
            int r2 = r1 + 1
            byte r1 = r7[r1]
            if (r1 >= 0) goto L_0x006e
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo0o(r1, r7, r2, r9)
            int r2 = r9.HISPj7KHQ7
            r16 = r2
            r2 = r1
            r1 = r16
        L_0x006e:
            int r3 = r1 >>> 3
            r4 = r1 & 7
            r5 = 1
            if (r3 == r5) goto L_0x0094
            r5 = 2
            if (r3 == r5) goto L_0x0079
            goto L_0x00ac
        L_0x0079:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r3 = r10.eyd3OXAZgV
            int r3 = r3.getWireType()
            if (r4 != r3) goto L_0x00ac
            java.lang.Class r5 = r13.getClass()
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r10.eyd3OXAZgV
            r1 = r19
            r3 = r21
            r6 = r25
            int r1 = R7N8DF4OVS(r1, r2, r3, r4, r5, r6)
            java.lang.Object r15 = r9.eyd3OXAZgV
            goto L_0x005b
        L_0x0094:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r3 = r10.HISPj7KHQ7
            int r3 = r3.getWireType()
            if (r4 != r3) goto L_0x00ac
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r10.HISPj7KHQ7
            r5 = 0
            r1 = r19
            r3 = r21
            r6 = r25
            int r1 = R7N8DF4OVS(r1, r2, r3, r4, r5, r6)
            java.lang.Object r14 = r9.eyd3OXAZgV
            goto L_0x005b
        L_0x00ac:
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOooO(r1, r7, r2, r8, r9)
            goto L_0x005b
        L_0x00b1:
            if (r1 != r12) goto L_0x00b7
            r11.put(r14, r15)
            return r12
        L_0x00b7:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r1 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r1
        L_0x00bc:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r1 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.OooOOo0(java.lang.Object, byte[], int, int, int, long, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }

    public final int OooOOoo(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C1670BsUTWEAMAI bsUTWEAMAI) {
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i9 = i;
        int i10 = i3;
        int i11 = i4;
        int i12 = i5;
        long j2 = j;
        int i13 = i8;
        C1670BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        Unsafe unsafe = UNSAFE;
        long j3 = (long) (this.buffer[i13 + 2] & 1048575);
        boolean z = true;
        switch (i7) {
            case 51:
                if (i12 == 1) {
                    unsafe.putObject(obj2, j2, Double.valueOf(C1735R7N8DF4OVS.DxDJysLV5r(bArr, i)));
                    int i14 = i9 + 8;
                    unsafe.putInt(obj2, j3, i11);
                    return i14;
                }
                break;
            case 52:
                if (i12 == 5) {
                    unsafe.putObject(obj2, j2, Float.valueOf(C1735R7N8DF4OVS.OooO0O0(bArr, i)));
                    int i15 = i9 + 4;
                    unsafe.putInt(obj2, j3, i11);
                    return i15;
                }
                break;
            case 53:
            case 54:
                if (i12 == 0) {
                    int OooOoO = C1735R7N8DF4OVS.OooOoO(bArr2, i9, bsUTWEAMAI2);
                    unsafe.putObject(obj2, j2, Long.valueOf(bsUTWEAMAI2.Wja3o2vx62));
                    unsafe.putInt(obj2, j3, i11);
                    return OooOoO;
                }
                break;
            case 55:
            case 62:
                if (i12 == 0) {
                    int OooOo = C1735R7N8DF4OVS.OooOo(bArr2, i9, bsUTWEAMAI2);
                    unsafe.putObject(obj2, j2, Integer.valueOf(bsUTWEAMAI2.HISPj7KHQ7));
                    unsafe.putInt(obj2, j3, i11);
                    return OooOo;
                }
                break;
            case 56:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /*65*/:
                if (i12 == 1) {
                    unsafe.putObject(obj2, j2, Long.valueOf(C1735R7N8DF4OVS.OyIbF7L6XB(bArr, i)));
                    int i16 = i9 + 8;
                    unsafe.putInt(obj2, j3, i11);
                    return i16;
                }
                break;
            case 57:
            case 64:
                if (i12 == 5) {
                    unsafe.putObject(obj2, j2, Integer.valueOf(C1735R7N8DF4OVS.cWbN6pumKk(bArr, i)));
                    int i17 = i9 + 4;
                    unsafe.putInt(obj2, j3, i11);
                    return i17;
                }
                break;
            case 58:
                if (i12 == 0) {
                    int OooOoO2 = C1735R7N8DF4OVS.OooOoO(bArr2, i9, bsUTWEAMAI2);
                    if (bsUTWEAMAI2.Wja3o2vx62 == 0) {
                        z = false;
                    }
                    unsafe.putObject(obj2, j2, Boolean.valueOf(z));
                    unsafe.putInt(obj2, j3, i11);
                    return OooOoO2;
                }
                break;
            case R.styleable.AppCompatTheme_dialogCornerRadius /*59*/:
                if (i12 == 2) {
                    int OooOo2 = C1735R7N8DF4OVS.OooOo(bArr2, i9, bsUTWEAMAI2);
                    int i18 = bsUTWEAMAI2.HISPj7KHQ7;
                    if (i18 == 0) {
                        unsafe.putObject(obj2, j2, "");
                    } else if ((i6 & ENFORCE_UTF8_MASK) == 0 || C0359OooOOo0.OooO00o(bArr2, OooOo2, OooOo2 + i18)) {
                        unsafe.putObject(obj2, j2, new String(bArr2, OooOo2, i18, C1703OooOooo.HISPj7KHQ7));
                        OooOo2 += i18;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putInt(obj2, j3, i11);
                    return OooOo2;
                }
                break;
            case 60:
                if (i12 == 2) {
                    Object OooOO0o = OooOO0o(obj2, i11, i13);
                    int OooOoo = C1735R7N8DF4OVS.OooOoo(OooOO0o, OooO00o(i13), bArr, i, i2, bsUTWEAMAI);
                    OooOooO(obj2, i11, i13, OooOO0o);
                    return OooOoo;
                }
                break;
            case R.styleable.AppCompatTheme_dialogTheme /*61*/:
                if (i12 == 2) {
                    int Wja3o2vx62 = C1735R7N8DF4OVS.Wja3o2vx62(bArr2, i9, bsUTWEAMAI2);
                    unsafe.putObject(obj2, j2, bsUTWEAMAI2.eyd3OXAZgV);
                    unsafe.putInt(obj2, j3, i11);
                    return Wja3o2vx62;
                }
                break;
            case R.styleable.AppCompatTheme_dividerVertical /*63*/:
                if (i12 == 0) {
                    int OooOo3 = C1735R7N8DF4OVS.OooOo(bArr2, i9, bsUTWEAMAI2);
                    int i19 = bsUTWEAMAI2.HISPj7KHQ7;
                    C1700OooOoo SJowARcXwM = SJowARcXwM(i13);
                    if (SJowARcXwM == null || SJowARcXwM.isInRange(i19)) {
                        unsafe.putObject(obj2, j2, Integer.valueOf(i19));
                        unsafe.putInt(obj2, j3, i11);
                    } else {
                        OooO0O0(obj).OooO00o(i10, Long.valueOf((long) i19));
                    }
                    return OooOo3;
                }
                break;
            case R.styleable.AppCompatTheme_editTextBackground /*66*/:
                if (i12 == 0) {
                    int OooOo4 = C1735R7N8DF4OVS.OooOo(bArr2, i9, bsUTWEAMAI2);
                    unsafe.putObject(obj2, j2, Integer.valueOf(C1681OooO0oo.Wja3o2vx62(bsUTWEAMAI2.HISPj7KHQ7)));
                    unsafe.putInt(obj2, j3, i11);
                    return OooOo4;
                }
                break;
            case R.styleable.AppCompatTheme_editTextColor /*67*/:
                if (i12 == 0) {
                    int OooOoO3 = C1735R7N8DF4OVS.OooOoO(bArr2, i9, bsUTWEAMAI2);
                    unsafe.putObject(obj2, j2, Long.valueOf(C1681OooO0oo.eyd3OXAZgV(bsUTWEAMAI2.Wja3o2vx62)));
                    unsafe.putInt(obj2, j3, i11);
                    return OooOoO3;
                }
                break;
            case R.styleable.AppCompatTheme_editTextStyle /*68*/:
                if (i12 == 3) {
                    Object OooOO0o2 = OooOO0o(obj2, i11, i13);
                    int i20 = (i10 & -8) | 4;
                    int OooOoo0 = C1735R7N8DF4OVS.OooOoo0(OooOO0o2, OooO00o(i13), bArr, i, i2, i20, bsUTWEAMAI);
                    OooOooO(obj2, i11, i13, OooOO0o2);
                    return OooOoo0;
                }
                break;
        }
        return i9;
    }

    public final void OooOo(int i, Object obj, C1729OooooOo oooooOo) {
        if ((ENFORCE_UTF8_MASK & i) != 0) {
            ((SJowARcXwM) oooooOo).OooOoOO(((C1705Oooo0) this.listFieldSchema).Wja3o2vx62((long) (i & 1048575), obj), true);
            return;
        }
        ((SJowARcXwM) oooooOo).OooOoOO(((C1705Oooo0) this.listFieldSchema).Wja3o2vx62((long) (i & 1048575), obj), false);
    }

    public final void OooOo0(Object obj, long j, C1729OooooOo oooooOo, C1731Oooooo0 oooooo0, C1688OooOOOo oooOOOo) {
        ((SJowARcXwM) oooooOo).OooOO0O(((C1705Oooo0) this.listFieldSchema).Wja3o2vx62(j, obj), oooooo0, oooOOOo);
    }

    /* JADX WARNING: type inference failed for: r10v4, types: [oOOO0O0O.o000oOoo.OooOooO, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OooOo00(java.lang.Object r14, byte[] r15, int r16, int r17, int r18, int r19, int r20, int r21, long r22, int r24, long r25, oOOO0O0O.o000oOoo.C1670BsUTWEAMAI r27) {
        /*
            r13 = this;
            r0 = r13
            r1 = r14
            r3 = r15
            r4 = r16
            r2 = r20
            r8 = r21
            r5 = r25
            r7 = r27
            sun.misc.Unsafe r9 = UNSAFE
            java.lang.Object r10 = r9.getObject(r14, r5)
            oOOO0O0O.o000oOoo.OooOooO r10 = (oOOO0O0O.o000oOoo.C1702OooOooO) r10
            oOOO0O0O.o000oOoo.eyd3OXAZgV r10 = (oOOO0O0O.o000oOoo.C1739eyd3OXAZgV) r10
            boolean r11 = r10.isModifiable()
            r12 = 2
            if (r11 != 0) goto L_0x002f
            int r11 = r10.size()
            if (r11 != 0) goto L_0x0027
            r11 = 10
            goto L_0x0028
        L_0x0027:
            int r11 = r11 * r12
        L_0x0028:
            oOOO0O0O.o000oOoo.OooOooO r10 = r10.mutableCopyWithCapacity(r11)
            r9.putObject(r14, r5, r10)
        L_0x002f:
            r5 = 1
            r6 = 5
            switch(r24) {
                case 18: goto L_0x01a5;
                case 19: goto L_0x018d;
                case 20: goto L_0x0175;
                case 21: goto L_0x0175;
                case 22: goto L_0x015c;
                case 23: goto L_0x0142;
                case 24: goto L_0x0128;
                case 25: goto L_0x010e;
                case 26: goto L_0x00e1;
                case 27: goto L_0x00c7;
                case 28: goto L_0x00b5;
                case 29: goto L_0x015c;
                case 30: goto L_0x0085;
                case 31: goto L_0x0128;
                case 32: goto L_0x0142;
                case 33: goto L_0x006b;
                case 34: goto L_0x0051;
                case 35: goto L_0x01a5;
                case 36: goto L_0x018d;
                case 37: goto L_0x0175;
                case 38: goto L_0x0175;
                case 39: goto L_0x015c;
                case 40: goto L_0x0142;
                case 41: goto L_0x0128;
                case 42: goto L_0x010e;
                case 43: goto L_0x015c;
                case 44: goto L_0x0085;
                case 45: goto L_0x0128;
                case 46: goto L_0x0142;
                case 47: goto L_0x006b;
                case 48: goto L_0x0051;
                case 49: goto L_0x0036;
                default: goto L_0x0034;
            }
        L_0x0034:
            goto L_0x01bd
        L_0x0036:
            r1 = 3
            if (r2 != r1) goto L_0x01bd
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r13.OooO00o(r8)
            r19 = r1
            r20 = r18
            r21 = r15
            r22 = r16
            r23 = r17
            r24 = r10
            r25 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0o0(r19, r20, r21, r22, r23, r24, r25)
            goto L_0x01be
        L_0x0051:
            if (r2 != r12) goto L_0x0059
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOO0(r15, r4, r10, r7)
            goto L_0x01be
        L_0x0059:
            if (r2 != 0) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOo0(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x006b:
            if (r2 != r12) goto L_0x0073
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOO0o(r15, r4, r10, r7)
            goto L_0x01be
        L_0x0073:
            if (r2 != 0) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOOo(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x0085:
            if (r2 != r12) goto L_0x008c
            int r2 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOO(r15, r4, r10, r7)
            goto L_0x009c
        L_0x008c:
            if (r2 != 0) goto L_0x01bd
            r2 = r18
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r10
            r7 = r27
            int r2 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO0(r2, r3, r4, r5, r6, r7)
        L_0x009c:
            oOOO0O0O.o000oOoo.OooOoo r3 = r13.SJowARcXwM(r8)
            r4 = 0
            androidx.datastore.preferences.protobuf.OooOOO0 r5 = r0.unknownFieldSchema
            r20 = r14
            r21 = r19
            r22 = r10
            r23 = r3
            r24 = r4
            r25 = r5
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOOo0(r20, r21, r22, r23, r24, r25)
            r1 = r2
            goto L_0x01be
        L_0x00b5:
            if (r2 != r12) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.eyd3OXAZgV(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x00c7:
            if (r2 != r12) goto L_0x01bd
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r13.OooO00o(r8)
            r19 = r1
            r20 = r18
            r21 = r15
            r22 = r16
            r23 = r17
            r24 = r10
            r25 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0o(r19, r20, r21, r22, r23, r24, r25)
            goto L_0x01be
        L_0x00e1:
            if (r2 != r12) goto L_0x01bd
            r1 = 536870912(0x20000000, double:2.652494739E-315)
            long r1 = r22 & r1
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x00fe
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOoo(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x00fe:
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOo00(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x010e:
            if (r2 != r12) goto L_0x0116
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0oO(r15, r4, r10, r7)
            goto L_0x01be
        L_0x0116:
            if (r2 != 0) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.HISPj7KHQ7(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x0128:
            if (r2 != r12) goto L_0x0130
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO(r15, r4, r10, r7)
            goto L_0x01be
        L_0x0130:
            if (r2 != r6) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.SJowARcXwM(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x0142:
            if (r2 != r12) goto L_0x014a
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOO0(r15, r4, r10, r7)
            goto L_0x01be
        L_0x014a:
            if (r2 != r5) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO00o(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x015c:
            if (r2 != r12) goto L_0x0164
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOO(r15, r4, r10, r7)
            goto L_0x01be
        L_0x0164:
            if (r2 != 0) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoO0(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x0175:
            if (r2 != r12) goto L_0x017c
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOOOO(r15, r4, r10, r7)
            goto L_0x01be
        L_0x017c:
            if (r2 != 0) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOoOO(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x018d:
            if (r2 != r12) goto L_0x0194
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooOO0O(r15, r4, r10, r7)
            goto L_0x01be
        L_0x0194:
            if (r2 != r6) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0OO(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x01a5:
            if (r2 != r12) goto L_0x01ac
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.OooO0oo(r15, r4, r10, r7)
            goto L_0x01be
        L_0x01ac:
            if (r2 != r5) goto L_0x01bd
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r27
            int r1 = oOOO0O0O.o000oOoo.C1735R7N8DF4OVS.BsUTWEAMAI(r18, r19, r20, r21, r22, r23)
            goto L_0x01be
        L_0x01bd:
            r1 = r4
        L_0x01be:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.OooOo00(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, oOOO0O0O.o000oOoo.BsUTWEAMAI):int");
    }

    public final void OooOo0O(Object obj, int i, C1729OooooOo oooooOo, C1731Oooooo0 oooooo0, C1688OooOOOo oooOOOo) {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) oooooOo;
        sJowARcXwM.OooOOo0(((C1705Oooo0) this.listFieldSchema).Wja3o2vx62((long) (i & 1048575), obj), oooooo0, oooOOOo);
    }

    public final void OooOo0o(int i, Object obj, C1729OooooOo oooooOo) {
        if ((ENFORCE_UTF8_MASK & i) != 0) {
            C1745o00oO0O.OooOo0o(obj, (long) (i & 1048575), ((SJowARcXwM) oooooOo).OooOoo0());
        } else if (this.lite) {
            C1745o00oO0O.OooOo0o(obj, (long) (i & 1048575), ((SJowARcXwM) oooooOo).OooOoO());
        } else {
            C1745o00oO0O.OooOo0o(obj, (long) (i & 1048575), ((SJowARcXwM) oooooOo).cWbN6pumKk());
        }
    }

    public final void OooOoO(Object obj, int i) {
        int i2 = this.buffer[i + 2];
        long j = (long) (1048575 & i2);
        if (j != 1048575) {
            C1745o00oO0O.OooOo0(obj, j, (1 << (i2 >>> 20)) | C1745o00oO0O.OooO0oO(obj, j));
        }
    }

    public final void OooOoOO(Object obj, int i, int i2) {
        C1745o00oO0O.OooOo0(obj, (long) (this.buffer[i2 + 2] & 1048575), i);
    }

    public final void OooOoo(Object obj, int i, Object obj2) {
        UNSAFE.putObject(obj, (long) (Oooo000(i) & 1048575), obj2);
        OooOoO(obj, i);
    }

    public final int OooOoo0(int i, int i2) {
        int length = (this.buffer.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.buffer[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void OooOooO(Object obj, int i, int i2, Object obj2) {
        UNSAFE.putObject(obj, (long) (Oooo000(i2) & 1048575), obj2);
        OooOoOO(obj, i, i2);
    }

    public final int Oooo000(int i) {
        return this.buffer[i + 1];
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v14, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v18, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r0v179, types: [int] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo00O(java.lang.Object r19, oOOO0O0O.o000oOoo.C1683OooOO0O r20) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            r8 = r20
            boolean r0 = r6.hasExtensions
            if (r0 != 0) goto L_0x0565
            int[] r0 = r6.buffer
            int r9 = r0.length
            sun.misc.Unsafe r10 = UNSAFE
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r12 = 0
            r0 = r11
            r1 = r12
            r13 = r1
        L_0x0016:
            if (r13 >= r9) goto L_0x0555
            int r2 = r6.Oooo000(r13)
            int[] r3 = r6.buffer
            r14 = r3[r13]
            int r3 = OooOooo(r2)
            r4 = 17
            r5 = 1
            if (r3 > r4) goto L_0x0048
            int[] r4 = r6.buffer
            int r15 = r13 + 2
            r4 = r4[r15]
            r15 = r4 & r11
            if (r15 == r0) goto L_0x003e
            if (r15 != r11) goto L_0x0037
            r1 = r12
            goto L_0x003d
        L_0x0037:
            long r0 = (long) r15
            int r0 = r10.getInt(r7, r0)
            r1 = r0
        L_0x003d:
            r0 = r15
        L_0x003e:
            int r4 = r4 >>> 20
            int r4 = r5 << r4
            r15 = r0
            r16 = r1
            r17 = r4
            goto L_0x004d
        L_0x0048:
            r15 = r0
            r16 = r1
            r17 = r12
        L_0x004d:
            r0 = r2 & r11
            long r1 = (long) r0
            switch(r3) {
                case 0: goto L_0x0532;
                case 1: goto L_0x0519;
                case 2: goto L_0x0500;
                case 3: goto L_0x04e7;
                case 4: goto L_0x04cd;
                case 5: goto L_0x04b3;
                case 6: goto L_0x0499;
                case 7: goto L_0x047f;
                case 8: goto L_0x0465;
                case 9: goto L_0x0447;
                case 10: goto L_0x042b;
                case 11: goto L_0x0411;
                case 12: goto L_0x03f7;
                case 13: goto L_0x03dd;
                case 14: goto L_0x03c3;
                case 15: goto L_0x03a9;
                case 16: goto L_0x038f;
                case 17: goto L_0x0370;
                case 18: goto L_0x0361;
                case 19: goto L_0x0352;
                case 20: goto L_0x0343;
                case 21: goto L_0x0334;
                case 22: goto L_0x0325;
                case 23: goto L_0x0316;
                case 24: goto L_0x0307;
                case 25: goto L_0x02f8;
                case 26: goto L_0x02e9;
                case 27: goto L_0x02d6;
                case 28: goto L_0x02c7;
                case 29: goto L_0x02b8;
                case 30: goto L_0x02a9;
                case 31: goto L_0x029a;
                case 32: goto L_0x028b;
                case 33: goto L_0x027c;
                case 34: goto L_0x026d;
                case 35: goto L_0x025e;
                case 36: goto L_0x024f;
                case 37: goto L_0x0240;
                case 38: goto L_0x0231;
                case 39: goto L_0x0222;
                case 40: goto L_0x0213;
                case 41: goto L_0x0204;
                case 42: goto L_0x01f5;
                case 43: goto L_0x01e6;
                case 44: goto L_0x01d7;
                case 45: goto L_0x01c8;
                case 46: goto L_0x01b9;
                case 47: goto L_0x01aa;
                case 48: goto L_0x019b;
                case 49: goto L_0x0188;
                case 50: goto L_0x017f;
                case 51: goto L_0x016a;
                case 52: goto L_0x0155;
                case 53: goto L_0x0146;
                case 54: goto L_0x0137;
                case 55: goto L_0x0128;
                case 56: goto L_0x0119;
                case 57: goto L_0x010a;
                case 58: goto L_0x00f5;
                case 59: goto L_0x00e6;
                case 60: goto L_0x00d3;
                case 61: goto L_0x00c2;
                case 62: goto L_0x00b3;
                case 63: goto L_0x00a4;
                case 64: goto L_0x0095;
                case 65: goto L_0x0086;
                case 66: goto L_0x0077;
                case 67: goto L_0x0068;
                case 68: goto L_0x0055;
                default: goto L_0x0053;
            }
        L_0x0053:
            goto L_0x054a
        L_0x0055:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r1)
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r13)
            r8.OooO0oO(r14, r0, r1)
            goto L_0x054a
        L_0x0068:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            long r0 = OooOOOo(r7, r1)
            r8.OooOo00(r14, r0)
            goto L_0x054a
        L_0x0077:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            int r0 = OooOOOO(r7, r1)
            r8.OooOOo(r14, r0)
            goto L_0x054a
        L_0x0086:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            long r0 = OooOOOo(r7, r1)
            r8.OooOOOo(r14, r0)
            goto L_0x054a
        L_0x0095:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            int r0 = OooOOOO(r7, r1)
            r8.OooOOO(r14, r0)
            goto L_0x054a
        L_0x00a4:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            int r0 = OooOOOO(r7, r1)
            r8.SJowARcXwM(r14, r0)
            goto L_0x054a
        L_0x00b3:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            int r0 = OooOOOO(r7, r1)
            r8.OooOoO0(r14, r0)
            goto L_0x054a
        L_0x00c2:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r1)
            androidx.datastore.preferences.protobuf.ByteString r0 = (androidx.datastore.preferences.protobuf.ByteString) r0
            r8.eyd3OXAZgV(r14, r0)
            goto L_0x054a
        L_0x00d3:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r1)
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r13)
            r8.OooOOO0(r14, r0, r1)
            goto L_0x054a
        L_0x00e6:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r1)
            Oooo0(r14, r0, r8)
            goto L_0x054a
        L_0x00f5:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r7, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r8.HISPj7KHQ7(r14, r0)
            goto L_0x054a
        L_0x010a:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            int r0 = OooOOOO(r7, r1)
            r8.OooO00o(r14, r0)
            goto L_0x054a
        L_0x0119:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            long r0 = OooOOOo(r7, r1)
            r8.OooO0OO(r14, r0)
            goto L_0x054a
        L_0x0128:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            int r0 = OooOOOO(r7, r1)
            r8.OooO0oo(r14, r0)
            goto L_0x054a
        L_0x0137:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            long r0 = OooOOOo(r7, r1)
            r8.OooOoOO(r14, r0)
            goto L_0x054a
        L_0x0146:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            long r0 = OooOOOo(r7, r1)
            r8.OooOO0(r14, r0)
            goto L_0x054a
        L_0x0155:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r7, r1)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r8.OooO0o0(r14, r0)
            goto L_0x054a
        L_0x016a:
            boolean r0 = r6.OooO0o(r7, r14, r13)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r7, r1)
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            r8.BsUTWEAMAI(r14, r0)
            goto L_0x054a
        L_0x017f:
            java.lang.Object r0 = r10.getObject(r7, r1)
            r6.Oooo00o(r8, r14, r0, r13)
            goto L_0x054a
        L_0x0188:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o000oOoo.Oooooo0 r2 = r6.OooO00o(r13)
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOooo(r0, r1, r8, r2)
            goto L_0x054a
        L_0x019b:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0o0(r0, r1, r8, r5)
            goto L_0x054a
        L_0x01aa:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0OO(r0, r1, r8, r5)
            goto L_0x054a
        L_0x01b9:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0O0(r0, r1, r8, r5)
            goto L_0x054a
        L_0x01c8:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0(r0, r1, r8, r5)
            goto L_0x054a
        L_0x01d7:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoOO(r0, r1, r8, r5)
            goto L_0x054a
        L_0x01e6:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0oO(r0, r1, r8, r5)
            goto L_0x054a
        L_0x01f5:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo(r0, r1, r8, r5)
            goto L_0x054a
        L_0x0204:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoo0(r0, r1, r8, r5)
            goto L_0x054a
        L_0x0213:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoo(r0, r1, r8, r5)
            goto L_0x054a
        L_0x0222:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo000(r0, r1, r8, r5)
            goto L_0x054a
        L_0x0231:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0oo(r0, r1, r8, r5)
            goto L_0x054a
        L_0x0240:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo00O(r0, r1, r8, r5)
            goto L_0x054a
        L_0x024f:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOooO(r0, r1, r8, r5)
            goto L_0x054a
        L_0x025e:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoO(r0, r1, r8, r5)
            goto L_0x054a
        L_0x026d:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0o0(r0, r1, r8, r12)
            goto L_0x054a
        L_0x027c:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0OO(r0, r1, r8, r12)
            goto L_0x054a
        L_0x028b:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0O0(r0, r1, r8, r12)
            goto L_0x054a
        L_0x029a:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0(r0, r1, r8, r12)
            goto L_0x054a
        L_0x02a9:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoOO(r0, r1, r8, r12)
            goto L_0x054a
        L_0x02b8:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0oO(r0, r1, r8, r12)
            goto L_0x054a
        L_0x02c7:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoO0(r0, r1, r8)
            goto L_0x054a
        L_0x02d6:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o000oOoo.Oooooo0 r2 = r6.OooO00o(r13)
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo00o(r0, r1, r8, r2)
            goto L_0x054a
        L_0x02e9:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0o(r0, r1, r8)
            goto L_0x054a
        L_0x02f8:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0307:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoo0(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0316:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoo(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0325:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo000(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0334:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo0oo(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0343:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.Oooo00O(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0352:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOooO(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0361:
            int[] r0 = r6.buffer
            r0 = r0[r13]
            java.lang.Object r1 = r10.getObject(r7, r1)
            java.util.List r1 = (java.util.List) r1
            androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOoO(r0, r1, r8, r12)
            goto L_0x054a
        L_0x0370:
            r0 = r18
            r4 = r1
            r1 = r19
            r2 = r13
            r3 = r15
            r11 = r4
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r11)
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r13)
            r8.OooO0oO(r14, r0, r1)
            goto L_0x054a
        L_0x038f:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            long r0 = r10.getLong(r7, r11)
            r8.OooOo00(r14, r0)
            goto L_0x054a
        L_0x03a9:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            int r0 = r10.getInt(r7, r11)
            r8.OooOOo(r14, r0)
            goto L_0x054a
        L_0x03c3:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            long r0 = r10.getLong(r7, r11)
            r8.OooOOOo(r14, r0)
            goto L_0x054a
        L_0x03dd:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            int r0 = r10.getInt(r7, r11)
            r8.OooOOO(r14, r0)
            goto L_0x054a
        L_0x03f7:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            int r0 = r10.getInt(r7, r11)
            r8.SJowARcXwM(r14, r0)
            goto L_0x054a
        L_0x0411:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            int r0 = r10.getInt(r7, r11)
            r8.OooOoO0(r14, r0)
            goto L_0x054a
        L_0x042b:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r11)
            androidx.datastore.preferences.protobuf.ByteString r0 = (androidx.datastore.preferences.protobuf.ByteString) r0
            r8.eyd3OXAZgV(r14, r0)
            goto L_0x054a
        L_0x0447:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r11)
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r13)
            r8.OooOOO0(r14, r0, r1)
            goto L_0x054a
        L_0x0465:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            java.lang.Object r0 = r10.getObject(r7, r11)
            Oooo0(r14, r0, r8)
            goto L_0x054a
        L_0x047f:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            boolean r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OyIbF7L6XB(r7, r11)
            r8.HISPj7KHQ7(r14, r0)
            goto L_0x054a
        L_0x0499:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            int r0 = r10.getInt(r7, r11)
            r8.OooO00o(r14, r0)
            goto L_0x054a
        L_0x04b3:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            long r0 = r10.getLong(r7, r11)
            r8.OooO0OO(r14, r0)
            goto L_0x054a
        L_0x04cd:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            int r0 = r10.getInt(r7, r11)
            r8.OooO0oo(r14, r0)
            goto L_0x054a
        L_0x04e7:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            long r0 = r10.getLong(r7, r11)
            r8.OooOoOO(r14, r0)
            goto L_0x054a
        L_0x0500:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            long r0 = r10.getLong(r7, r11)
            r8.OooOO0(r14, r0)
            goto L_0x054a
        L_0x0519:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            float r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o(r7, r11)
            r8.OooO0o0(r14, r0)
            goto L_0x054a
        L_0x0532:
            r11 = r1
            r0 = r18
            r1 = r19
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x054a
            double r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o0(r7, r11)
            r8.BsUTWEAMAI(r14, r0)
        L_0x054a:
            int r13 = r13 + 3
            r0 = r15
            r1 = r16
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r12 = 0
            goto L_0x0016
        L_0x0555:
            androidx.datastore.preferences.protobuf.OooOOO0 r0 = r6.unknownFieldSchema
            androidx.datastore.preferences.protobuf.OooOOOO r0 = (androidx.datastore.preferences.protobuf.OooOOOO) r0
            r0.getClass()
            r0 = r7
            androidx.datastore.preferences.protobuf.OooO0Oo r0 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r0
            androidx.datastore.preferences.protobuf.OooOOO r0 = r0.unknownFields
            r0.OooO0O0(r8)
            return
        L_0x0565:
            oOOO0O0O.o000oOoo.OooOOo0 r0 = r6.extensionSchema
            r0.HISPj7KHQ7(r7)
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.Oooo00O(java.lang.Object, oOOO0O0O.o000oOoo.OooOO0O):void");
    }

    public final void Oooo00o(C1683OooOO0O oooOO0O, int i, Object obj, int i2) {
        if (obj != null) {
            C1716OoooO0 ooooO0 = this.mapFieldSchema;
            Object OyIbF7L6XB = OyIbF7L6XB(i2);
            ((C1718OoooO0O) ooooO0).getClass();
            C1704Oooo eyd3OXAZgV = ((C1717OoooO00) OyIbF7L6XB).eyd3OXAZgV();
            ((C1718OoooO0O) this.mapFieldSchema).getClass();
            oooOO0O.OooOO0o(i, eyd3OXAZgV, (MapFieldLite) obj);
        }
    }

    public final Object OyIbF7L6XB(int i) {
        return this.objects[(i / 3) * 2];
    }

    public final C1700OooOoo SJowARcXwM(int i) {
        return (C1700OooOoo) this.objects[((i / 3) * 2) + 1];
    }

    public final void Wja3o2vx62(Object obj, C1729OooooOo oooooOo, C1688OooOOOo oooOOOo) {
        oooOOOo.getClass();
        BsUTWEAMAI(obj);
        OooO0oO(this.unknownFieldSchema, this.extensionSchema, obj, oooooOo, oooOOOo);
    }

    public final Object cWbN6pumKk(Object obj, int i, Object obj2, OooOOO0 oooOOO0, Object obj3) {
        C1700OooOoo SJowARcXwM;
        int i2 = this.buffer[i];
        Object OooOO0 = C1745o00oO0O.OooOO0(obj, (long) (Oooo000(i) & 1048575));
        if (OooOO0 == null || (SJowARcXwM = SJowARcXwM(i)) == null) {
            return obj2;
        }
        ((C1718OoooO0O) this.mapFieldSchema).getClass();
        C1716OoooO0 ooooO0 = this.mapFieldSchema;
        Object OyIbF7L6XB = OyIbF7L6XB(i);
        ((C1718OoooO0O) ooooO0).getClass();
        C1704Oooo eyd3OXAZgV = ((C1717OoooO00) OyIbF7L6XB).eyd3OXAZgV();
        Iterator it2 = ((MapFieldLite) OooOO0).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (!SJowARcXwM.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = oooOOO0.HISPj7KHQ7(obj3);
                }
                HISPj7KHQ7 newCodedBuilder = ByteString.newCodedBuilder(C1717OoooO00.Wja3o2vx62(eyd3OXAZgV, entry.getKey(), entry.getValue()));
                try {
                    C1717OoooO00.DxDJysLV5r(newCodedBuilder.Wja3o2vx62(), eyd3OXAZgV, entry.getKey(), entry.getValue());
                    ByteString HISPj7KHQ7 = newCodedBuilder.HISPj7KHQ7();
                    ((OooOOOO) oooOOO0).getClass();
                    ((OooOOO) obj2).OooO00o((i2 << 3) | 2, HISPj7KHQ7);
                    it2.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006e, code lost:
        if (androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6), oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)) != false) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0082, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0094, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a8, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ba, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00cc, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00de, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f4, code lost:
        if (androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6), oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)) != false) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010a, code lost:
        if (androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6), oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)) != false) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0120, code lost:
        if (androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6), oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)) != false) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0132, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OyIbF7L6XB(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OyIbF7L6XB(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0144, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0158, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0169, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x017c, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x018f, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6) == oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01a8, code lost:
        if (java.lang.Float.floatToIntBits(oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o(r10, r6)) == java.lang.Float.floatToIntBits(oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o(r11, r6))) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01c3, code lost:
        if (java.lang.Double.doubleToLongBits(oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o0(r10, r6)) == java.lang.Double.doubleToLongBits(oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o0(r11, r6))) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6), oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)) != false) goto L_0x01c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        r3 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            int[] r0 = r9.buffer
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            r3 = 1
            if (r2 >= r0) goto L_0x01cc
            int r4 = r9.Oooo000(r2)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r4 & r5
            long r6 = (long) r6
            int r4 = OooOooo(r4)
            switch(r4) {
                case 0: goto L_0x01ab;
                case 1: goto L_0x0192;
                case 2: goto L_0x017f;
                case 3: goto L_0x016c;
                case 4: goto L_0x015b;
                case 5: goto L_0x0148;
                case 6: goto L_0x0136;
                case 7: goto L_0x0124;
                case 8: goto L_0x010e;
                case 9: goto L_0x00f8;
                case 10: goto L_0x00e2;
                case 11: goto L_0x00d0;
                case 12: goto L_0x00be;
                case 13: goto L_0x00ac;
                case 14: goto L_0x0098;
                case 15: goto L_0x0086;
                case 16: goto L_0x0072;
                case 17: goto L_0x005c;
                case 18: goto L_0x004e;
                case 19: goto L_0x004e;
                case 20: goto L_0x004e;
                case 21: goto L_0x004e;
                case 22: goto L_0x004e;
                case 23: goto L_0x004e;
                case 24: goto L_0x004e;
                case 25: goto L_0x004e;
                case 26: goto L_0x004e;
                case 27: goto L_0x004e;
                case 28: goto L_0x004e;
                case 29: goto L_0x004e;
                case 30: goto L_0x004e;
                case 31: goto L_0x004e;
                case 32: goto L_0x004e;
                case 33: goto L_0x004e;
                case 34: goto L_0x004e;
                case 35: goto L_0x004e;
                case 36: goto L_0x004e;
                case 37: goto L_0x004e;
                case 38: goto L_0x004e;
                case 39: goto L_0x004e;
                case 40: goto L_0x004e;
                case 41: goto L_0x004e;
                case 42: goto L_0x004e;
                case 43: goto L_0x004e;
                case 44: goto L_0x004e;
                case 45: goto L_0x004e;
                case 46: goto L_0x004e;
                case 47: goto L_0x004e;
                case 48: goto L_0x004e;
                case 49: goto L_0x004e;
                case 50: goto L_0x0040;
                case 51: goto L_0x001b;
                case 52: goto L_0x001b;
                case 53: goto L_0x001b;
                case 54: goto L_0x001b;
                case 55: goto L_0x001b;
                case 56: goto L_0x001b;
                case 57: goto L_0x001b;
                case 58: goto L_0x001b;
                case 59: goto L_0x001b;
                case 60: goto L_0x001b;
                case 61: goto L_0x001b;
                case 62: goto L_0x001b;
                case 63: goto L_0x001b;
                case 64: goto L_0x001b;
                case 65: goto L_0x001b;
                case 66: goto L_0x001b;
                case 67: goto L_0x001b;
                case 68: goto L_0x001b;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x01c5
        L_0x001b:
            int[] r4 = r9.buffer
            int r8 = r2 + 2
            r4 = r4[r8]
            r4 = r4 & r5
            long r4 = (long) r4
            int r8 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r4)
            int r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r4)
            if (r8 != r4) goto L_0x003d
            java.lang.Object r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6)
            java.lang.Object r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)
            boolean r4 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(r4, r5)
            if (r4 == 0) goto L_0x003d
            goto L_0x01c5
        L_0x003d:
            r3 = r1
            goto L_0x01c5
        L_0x0040:
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6)
            java.lang.Object r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)
            boolean r3 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(r3, r4)
            goto L_0x01c5
        L_0x004e:
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6)
            java.lang.Object r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)
            boolean r3 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(r3, r4)
            goto L_0x01c5
        L_0x005c:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            java.lang.Object r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6)
            java.lang.Object r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)
            boolean r4 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(r4, r5)
            if (r4 == 0) goto L_0x003d
            goto L_0x01c5
        L_0x0072:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            long r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6)
            long r6 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x003d
            goto L_0x01c5
        L_0x0086:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            int r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6)
            int r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x0098:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            long r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6)
            long r6 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x003d
            goto L_0x01c5
        L_0x00ac:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            int r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6)
            int r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x00be:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            int r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6)
            int r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x00d0:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            int r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6)
            int r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x00e2:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            java.lang.Object r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6)
            java.lang.Object r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)
            boolean r4 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(r4, r5)
            if (r4 == 0) goto L_0x003d
            goto L_0x01c5
        L_0x00f8:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            java.lang.Object r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6)
            java.lang.Object r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)
            boolean r4 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(r4, r5)
            if (r4 == 0) goto L_0x003d
            goto L_0x01c5
        L_0x010e:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            java.lang.Object r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r10, r6)
            java.lang.Object r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r6)
            boolean r4 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOo00(r4, r5)
            if (r4 == 0) goto L_0x003d
            goto L_0x01c5
        L_0x0124:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            boolean r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OyIbF7L6XB(r10, r6)
            boolean r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OyIbF7L6XB(r11, r6)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x0136:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            int r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6)
            int r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x0148:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            long r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6)
            long r6 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x003d
            goto L_0x01c5
        L_0x015b:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            int r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r10, r6)
            int r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r6)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x016c:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            long r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6)
            long r6 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x003d
            goto L_0x01c5
        L_0x017f:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            long r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r10, r6)
            long r6 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x003d
            goto L_0x01c5
        L_0x0192:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            float r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o(r10, r6)
            int r4 = java.lang.Float.floatToIntBits(r4)
            float r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o(r11, r6)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r4 != r5) goto L_0x003d
            goto L_0x01c5
        L_0x01ab:
            boolean r4 = r9.DxDJysLV5r(r10, r11, r2)
            if (r4 == 0) goto L_0x003d
            double r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o0(r10, r6)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            double r6 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o0(r11, r6)
            long r6 = java.lang.Double.doubleToLongBits(r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x003d
        L_0x01c5:
            if (r3 != 0) goto L_0x01c8
            return r1
        L_0x01c8:
            int r2 = r2 + 3
            goto L_0x0005
        L_0x01cc:
            androidx.datastore.preferences.protobuf.OooOOO0 r0 = r9.unknownFieldSchema
            androidx.datastore.preferences.protobuf.OooOOOO r0 = (androidx.datastore.preferences.protobuf.OooOOOO) r0
            r0.getClass()
            r0 = r10
            androidx.datastore.preferences.protobuf.OooO0Oo r0 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r0
            androidx.datastore.preferences.protobuf.OooOOO r0 = r0.unknownFields
            androidx.datastore.preferences.protobuf.OooOOO0 r2 = r9.unknownFieldSchema
            androidx.datastore.preferences.protobuf.OooOOOO r2 = (androidx.datastore.preferences.protobuf.OooOOOO) r2
            r2.getClass()
            androidx.datastore.preferences.protobuf.OooO0Oo r11 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r11
            androidx.datastore.preferences.protobuf.OooOOO r11 = r11.unknownFields
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto L_0x01ea
            return r1
        L_0x01ea:
            boolean r11 = r9.hasExtensions
            if (r11 != 0) goto L_0x01ef
            return r3
        L_0x01ef:
            oOOO0O0O.o000oOoo.OooOOo0 r11 = r9.extensionSchema
            oOOO0O0O.o000oOoo.OooOOo r11 = (oOOO0O0O.o000oOoo.C1689OooOOo) r11
            r11.getClass()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r10)
            r10 = 0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.equals(java.lang.Object, java.lang.Object):boolean");
    }

    public final void eyd3OXAZgV(Object obj, byte[] bArr, int i, int i2, C1670BsUTWEAMAI bsUTWEAMAI) {
        OooOOo(obj, bArr, i, i2, 0, bsUTWEAMAI);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00fe, code lost:
        r12 = r0 + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01b3, code lost:
        r12 = r12 + ((r2 + r1) + r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getSerializedSize(java.lang.Object r18) {
        /*
            r17 = this;
            r6 = r17
            r7 = r18
            sun.misc.Unsafe r8 = UNSAFE
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r10
            r1 = 0
            r11 = 0
            r12 = 0
        L_0x000d:
            int[] r2 = r6.buffer
            int r2 = r2.length
            if (r11 >= r2) goto L_0x05df
            int r2 = r6.Oooo000(r11)
            int r3 = OooOooo(r2)
            int[] r4 = r6.buffer
            r13 = r4[r11]
            int r5 = r11 + 2
            r4 = r4[r5]
            r5 = r4 & r10
            r14 = 17
            if (r3 > r14) goto L_0x003f
            if (r5 == r0) goto L_0x0035
            if (r5 != r10) goto L_0x002e
            r1 = 0
            goto L_0x0034
        L_0x002e:
            long r0 = (long) r5
            int r0 = r8.getInt(r7, r0)
            r1 = r0
        L_0x0034:
            r0 = r5
        L_0x0035:
            int r4 = r4 >>> 20
            r14 = 1
            int r4 = r14 << r4
            r14 = r0
            r15 = r1
            r16 = r4
            goto L_0x0043
        L_0x003f:
            r14 = r0
            r15 = r1
            r16 = 0
        L_0x0043:
            r0 = r2 & r10
            long r1 = (long) r0
            androidx.datastore.preferences.protobuf.FieldType r0 = androidx.datastore.preferences.protobuf.FieldType.DOUBLE_LIST_PACKED
            int r0 = r0.id()
            if (r3 < r0) goto L_0x0057
            androidx.datastore.preferences.protobuf.FieldType r0 = androidx.datastore.preferences.protobuf.FieldType.SINT64_LIST_PACKED
            int r0 = r0.id()
            if (r3 > r0) goto L_0x0057
            goto L_0x0058
        L_0x0057:
            r5 = 0
        L_0x0058:
            switch(r3) {
                case 0: goto L_0x05c1;
                case 1: goto L_0x05ac;
                case 2: goto L_0x0592;
                case 3: goto L_0x0578;
                case 4: goto L_0x055e;
                case 5: goto L_0x0549;
                case 6: goto L_0x0534;
                case 7: goto L_0x051f;
                case 8: goto L_0x04f7;
                case 9: goto L_0x04d9;
                case 10: goto L_0x04bd;
                case 11: goto L_0x04a3;
                case 12: goto L_0x0489;
                case 13: goto L_0x0474;
                case 14: goto L_0x045f;
                case 15: goto L_0x0445;
                case 16: goto L_0x042b;
                case 17: goto L_0x040a;
                case 18: goto L_0x03fe;
                case 19: goto L_0x03f2;
                case 20: goto L_0x03e6;
                case 21: goto L_0x03da;
                case 22: goto L_0x03ce;
                case 23: goto L_0x03c2;
                case 24: goto L_0x03b6;
                case 25: goto L_0x03aa;
                case 26: goto L_0x039e;
                case 27: goto L_0x038e;
                case 28: goto L_0x0382;
                case 29: goto L_0x0376;
                case 30: goto L_0x036a;
                case 31: goto L_0x035e;
                case 32: goto L_0x0352;
                case 33: goto L_0x0346;
                case 34: goto L_0x033a;
                case 35: goto L_0x031c;
                case 36: goto L_0x02fe;
                case 37: goto L_0x02e0;
                case 38: goto L_0x02c2;
                case 39: goto L_0x02a4;
                case 40: goto L_0x0286;
                case 41: goto L_0x0268;
                case 42: goto L_0x024a;
                case 43: goto L_0x022c;
                case 44: goto L_0x020f;
                case 45: goto L_0x01f2;
                case 46: goto L_0x01d5;
                case 47: goto L_0x01b8;
                case 48: goto L_0x0197;
                case 49: goto L_0x0187;
                case 50: goto L_0x0175;
                case 51: goto L_0x0169;
                case 52: goto L_0x015d;
                case 53: goto L_0x014d;
                case 54: goto L_0x013d;
                case 55: goto L_0x012d;
                case 56: goto L_0x0121;
                case 57: goto L_0x0115;
                case 58: goto L_0x0109;
                case 59: goto L_0x00ea;
                case 60: goto L_0x00d7;
                case 61: goto L_0x00c6;
                case 62: goto L_0x00b7;
                case 63: goto L_0x00a8;
                case 64: goto L_0x009d;
                case 65: goto L_0x0092;
                case 66: goto L_0x0083;
                case 67: goto L_0x0074;
                case 68: goto L_0x005d;
                default: goto L_0x005b;
            }
        L_0x005b:
            goto L_0x05d6
        L_0x005d:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r1)
            oOOO0O0O.o000oOoo.o000oOoO r0 = (oOOO0O0O.o000oOoo.C1740o000oOoO) r0
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r11)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0OO(r13, r0, r1)
        L_0x0071:
            int r12 = r12 + r0
            goto L_0x05d6
        L_0x0074:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            long r0 = OooOOOo(r7, r1)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOO0(r13, r0)
            goto L_0x0071
        L_0x0083:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = OooOOOO(r7, r1)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0oo(r13, r0)
            goto L_0x0071
        L_0x0092:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0oO(r13)
            goto L_0x0071
        L_0x009d:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0o(r13)
            goto L_0x0071
        L_0x00a8:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = OooOOOO(r7, r1)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.SJowARcXwM(r13, r0)
            goto L_0x0071
        L_0x00b7:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = OooOOOO(r7, r1)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOO(r13, r0)
            goto L_0x0071
        L_0x00c6:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r1)
            androidx.datastore.preferences.protobuf.ByteString r0 = (androidx.datastore.preferences.protobuf.ByteString) r0
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.BsUTWEAMAI(r13, r0)
            goto L_0x0071
        L_0x00d7:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r1)
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r11)
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0o(r13, r0, r1)
            goto L_0x0071
        L_0x00ea:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r1)
            boolean r1 = r0 instanceof androidx.datastore.preferences.protobuf.ByteString
            if (r1 == 0) goto L_0x0102
            androidx.datastore.preferences.protobuf.ByteString r0 = (androidx.datastore.preferences.protobuf.ByteString) r0
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.BsUTWEAMAI(r13, r0)
        L_0x00fe:
            int r0 = r0 + r12
            r12 = r0
            goto L_0x05d6
        L_0x0102:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOO0o(r13, r0)
            goto L_0x00fe
        L_0x0109:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.DxDJysLV5r(r13)
            goto L_0x0071
        L_0x0115:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OyIbF7L6XB(r13)
            goto L_0x0071
        L_0x0121:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO00o(r13)
            goto L_0x0071
        L_0x012d:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = OooOOOO(r7, r1)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0Oo(r13, r0)
            goto L_0x0071
        L_0x013d:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            long r0 = OooOOOo(r7, r1)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOo0(r13, r0)
            goto L_0x0071
        L_0x014d:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            long r0 = OooOOOo(r7, r1)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0o0(r13, r0)
            goto L_0x0071
        L_0x015d:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0O0(r13)
            goto L_0x0071
        L_0x0169:
            boolean r0 = r6.OooO0o(r7, r13, r11)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.cWbN6pumKk(r13)
            goto L_0x0071
        L_0x0175:
            oOOO0O0O.o000oOoo.OoooO0 r0 = r6.mapFieldSchema
            java.lang.Object r1 = r8.getObject(r7, r1)
            java.lang.Object r2 = r6.OyIbF7L6XB(r11)
            oOOO0O0O.o000oOoo.OoooO0O r0 = (oOOO0O0O.o000oOoo.C1718OoooO0O) r0
            int r0 = r0.eyd3OXAZgV(r13, r1, r2)
            goto L_0x0071
        L_0x0187:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r11)
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO00o(r13, r0, r1)
            goto L_0x0071
        L_0x0197:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOO0O(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x01ab
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x01ab:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
        L_0x01b3:
            int r2 = r2 + r1
            int r2 = r2 + r0
            int r12 = r12 + r2
            goto L_0x05d6
        L_0x01b8:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x01cc
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x01cc:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x01d5:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OyIbF7L6XB(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x01e9
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x01e9:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x01f2:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.cWbN6pumKk(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0206
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0206:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x020f:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.BsUTWEAMAI(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0223
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0223:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x022c:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOOO(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0240
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0240:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x024a:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.Wja3o2vx62(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x025e
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x025e:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x0268:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.cWbN6pumKk(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x027c
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x027c:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x0286:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OyIbF7L6XB(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x029a
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x029a:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x02a4:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0OO(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x02b8
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x02b8:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x02c2:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOOOo(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x02d6
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x02d6:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x02e0:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0o0(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x02f4
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x02f4:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x02fe:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.cWbN6pumKk(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0312
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0312:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x031c:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OyIbF7L6XB(r0)
            if (r0 <= 0) goto L_0x05d6
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0330
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0330:
            int r1 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOO(r13)
            int r2 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOo(r0)
            goto L_0x01b3
        L_0x033a:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOO0(r13, r0)
            goto L_0x0071
        L_0x0346:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0oo(r13, r0)
            goto L_0x0071
        L_0x0352:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.SJowARcXwM(r13, r0)
            goto L_0x0071
        L_0x035e:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.R7N8DF4OVS(r13, r0)
            goto L_0x0071
        L_0x036a:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.DxDJysLV5r(r13, r0)
            goto L_0x0071
        L_0x0376:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOOO0(r13, r0)
            goto L_0x0071
        L_0x0382:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.eyd3OXAZgV(r13, r0)
            goto L_0x0071
        L_0x038e:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r11)
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0oO(r13, r0, r1)
            goto L_0x0071
        L_0x039e:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOO0o(r13, r0)
            goto L_0x0071
        L_0x03aa:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.HISPj7KHQ7(r13, r0)
            goto L_0x0071
        L_0x03b6:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.R7N8DF4OVS(r13, r0)
            goto L_0x0071
        L_0x03c2:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.SJowARcXwM(r13, r0)
            goto L_0x0071
        L_0x03ce:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0O0(r13, r0)
            goto L_0x0071
        L_0x03da:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooOOOO(r13, r0)
            goto L_0x0071
        L_0x03e6:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0Oo(r13, r0)
            goto L_0x0071
        L_0x03f2:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.R7N8DF4OVS(r13, r0)
            goto L_0x0071
        L_0x03fe:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.SJowARcXwM(r13, r0)
            goto L_0x0071
        L_0x040a:
            r0 = r17
            r4 = r1
            r1 = r18
            r2 = r11
            r3 = r14
            r9 = r4
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r9)
            oOOO0O0O.o000oOoo.o000oOoO r0 = (oOOO0O0O.o000oOoo.C1740o000oOoO) r0
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r11)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0OO(r13, r0, r1)
            goto L_0x0071
        L_0x042b:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            long r0 = r8.getLong(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOO0(r13, r0)
            goto L_0x0071
        L_0x0445:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0oo(r13, r0)
            goto L_0x0071
        L_0x045f:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0oO(r13)
            goto L_0x0071
        L_0x0474:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0o(r13)
            goto L_0x0071
        L_0x0489:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.SJowARcXwM(r13, r0)
            goto L_0x0071
        L_0x04a3:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOOO(r13, r0)
            goto L_0x0071
        L_0x04bd:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r9)
            androidx.datastore.preferences.protobuf.ByteString r0 = (androidx.datastore.preferences.protobuf.ByteString) r0
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.BsUTWEAMAI(r13, r0)
            goto L_0x0071
        L_0x04d9:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r9)
            oOOO0O0O.o000oOoo.Oooooo0 r1 = r6.OooO00o(r11)
            int r0 = androidx.datastore.preferences.protobuf.C0357OooOO0o.OooO0o(r13, r0, r1)
            goto L_0x0071
        L_0x04f7:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            java.lang.Object r0 = r8.getObject(r7, r9)
            boolean r1 = r0 instanceof androidx.datastore.preferences.protobuf.ByteString
            if (r1 == 0) goto L_0x0517
            androidx.datastore.preferences.protobuf.ByteString r0 = (androidx.datastore.preferences.protobuf.ByteString) r0
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.BsUTWEAMAI(r13, r0)
            goto L_0x00fe
        L_0x0517:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOO0o(r13, r0)
            goto L_0x00fe
        L_0x051f:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.DxDJysLV5r(r13)
            goto L_0x0071
        L_0x0534:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OyIbF7L6XB(r13)
            goto L_0x0071
        L_0x0549:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO00o(r13)
            goto L_0x0071
        L_0x055e:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0Oo(r13, r0)
            goto L_0x0071
        L_0x0578:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            long r0 = r8.getLong(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooOOo0(r13, r0)
            goto L_0x0071
        L_0x0592:
            r9 = r1
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            long r0 = r8.getLong(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0o0(r13, r0)
            goto L_0x0071
        L_0x05ac:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.OooO0O0(r13)
            goto L_0x0071
        L_0x05c1:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            boolean r0 = r0.OooO0Oo(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x05d6
            int r0 = androidx.datastore.preferences.protobuf.OooO0O0.cWbN6pumKk(r13)
            goto L_0x0071
        L_0x05d6:
            int r11 = r11 + 3
            r0 = r14
            r1 = r15
            r10 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000d
        L_0x05df:
            androidx.datastore.preferences.protobuf.OooOOO0 r0 = r6.unknownFieldSchema
            androidx.datastore.preferences.protobuf.OooOOOO r0 = (androidx.datastore.preferences.protobuf.OooOOOO) r0
            r0.getClass()
            r0 = r7
            androidx.datastore.preferences.protobuf.OooO0Oo r0 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r0
            androidx.datastore.preferences.protobuf.OooOOO r0 = r0.unknownFields
            int r0 = r0.eyd3OXAZgV()
            int r0 = r0 + r12
            boolean r1 = r6.hasExtensions
            if (r1 != 0) goto L_0x05f5
            return r0
        L_0x05f5:
            oOOO0O0O.o000oOoo.OooOOo0 r0 = r6.extensionSchema
            r0.HISPj7KHQ7(r7)
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.getSerializedSize(java.lang.Object):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d7, code lost:
        if (r3 != false) goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d9, code lost:
        r7 = 1231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00da, code lost:
        r2 = r7 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0186, code lost:
        r2 = (r2 * 53) + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0033, code lost:
        r2 = r3 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01f0, code lost:
        if (r3 != false) goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0244, code lost:
        r1 = r1 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int hashCode(java.lang.Object r11) {
        /*
            r10 = this;
            int[] r0 = r10.buffer
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r1 >= r0) goto L_0x0248
            int r3 = r10.Oooo000(r1)
            int[] r4 = r10.buffer
            r4 = r4[r1]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r3
            long r5 = (long) r5
            int r3 = OooOooo(r3)
            r7 = 1237(0x4d5, float:1.733E-42)
            r8 = 1231(0x4cf, float:1.725E-42)
            r9 = 37
            switch(r3) {
                case 0: goto L_0x0234;
                case 1: goto L_0x0228;
                case 2: goto L_0x021c;
                case 3: goto L_0x0210;
                case 4: goto L_0x0208;
                case 5: goto L_0x01fc;
                case 6: goto L_0x01f4;
                case 7: goto L_0x01e8;
                case 8: goto L_0x01da;
                case 9: goto L_0x01cf;
                case 10: goto L_0x01c3;
                case 11: goto L_0x01bb;
                case 12: goto L_0x01b3;
                case 13: goto L_0x01ab;
                case 14: goto L_0x019f;
                case 15: goto L_0x0197;
                case 16: goto L_0x018b;
                case 17: goto L_0x017c;
                case 18: goto L_0x0170;
                case 19: goto L_0x0170;
                case 20: goto L_0x0170;
                case 21: goto L_0x0170;
                case 22: goto L_0x0170;
                case 23: goto L_0x0170;
                case 24: goto L_0x0170;
                case 25: goto L_0x0170;
                case 26: goto L_0x0170;
                case 27: goto L_0x0170;
                case 28: goto L_0x0170;
                case 29: goto L_0x0170;
                case 30: goto L_0x0170;
                case 31: goto L_0x0170;
                case 32: goto L_0x0170;
                case 33: goto L_0x0170;
                case 34: goto L_0x0170;
                case 35: goto L_0x0170;
                case 36: goto L_0x0170;
                case 37: goto L_0x0170;
                case 38: goto L_0x0170;
                case 39: goto L_0x0170;
                case 40: goto L_0x0170;
                case 41: goto L_0x0170;
                case 42: goto L_0x0170;
                case 43: goto L_0x0170;
                case 44: goto L_0x0170;
                case 45: goto L_0x0170;
                case 46: goto L_0x0170;
                case 47: goto L_0x0170;
                case 48: goto L_0x0170;
                case 49: goto L_0x0170;
                case 50: goto L_0x0164;
                case 51: goto L_0x0148;
                case 52: goto L_0x0130;
                case 53: goto L_0x011e;
                case 54: goto L_0x010c;
                case 55: goto L_0x00fe;
                case 56: goto L_0x00ec;
                case 57: goto L_0x00de;
                case 58: goto L_0x00c3;
                case 59: goto L_0x00af;
                case 60: goto L_0x009e;
                case 61: goto L_0x008d;
                case 62: goto L_0x0080;
                case 63: goto L_0x0073;
                case 64: goto L_0x0066;
                case 65: goto L_0x0055;
                case 66: goto L_0x0048;
                case 67: goto L_0x0037;
                case 68: goto L_0x0023;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x0244
        L_0x0023:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
        L_0x0033:
            int r3 = r3 + r2
            r2 = r3
            goto L_0x0244
        L_0x0037:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            long r3 = OooOOOo(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0048:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            int r3 = OooOOOO(r11, r5)
            goto L_0x0033
        L_0x0055:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            long r3 = OooOOOo(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0066:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            int r3 = OooOOOO(r11, r5)
            goto L_0x0033
        L_0x0073:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            int r3 = OooOOOO(r11, r5)
            goto L_0x0033
        L_0x0080:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            int r3 = OooOOOO(r11, r5)
            goto L_0x0033
        L_0x008d:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            int r3 = r3.hashCode()
            goto L_0x0033
        L_0x009e:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
            goto L_0x0033
        L_0x00af:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0033
        L_0x00c3:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.nio.charset.Charset r4 = oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7
            if (r3 == 0) goto L_0x00da
        L_0x00d9:
            r7 = r8
        L_0x00da:
            int r7 = r7 + r2
            r2 = r7
            goto L_0x0244
        L_0x00de:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            int r3 = OooOOOO(r11, r5)
            goto L_0x0033
        L_0x00ec:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            long r3 = OooOOOo(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x00fe:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            int r3 = OooOOOO(r11, r5)
            goto L_0x0033
        L_0x010c:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            long r3 = OooOOOo(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x011e:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            long r3 = OooOOOo(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0130:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x0033
        L_0x0148:
            boolean r3 = r10.OooO0o(r11, r4, r1)
            if (r3 == 0) goto L_0x0244
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            java.lang.Double r3 = (java.lang.Double) r3
            double r3 = r3.doubleValue()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0164:
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            int r3 = r3.hashCode()
            goto L_0x0033
        L_0x0170:
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            int r3 = r3.hashCode()
            goto L_0x0033
        L_0x017c:
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            if (r3 == 0) goto L_0x0186
            int r9 = r3.hashCode()
        L_0x0186:
            int r2 = r2 * 53
            int r2 = r2 + r9
            goto L_0x0244
        L_0x018b:
            int r2 = r2 * 53
            long r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0197:
            int r2 = r2 * 53
            int r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r5)
            goto L_0x0033
        L_0x019f:
            int r2 = r2 * 53
            long r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x01ab:
            int r2 = r2 * 53
            int r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r5)
            goto L_0x0033
        L_0x01b3:
            int r2 = r2 * 53
            int r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r5)
            goto L_0x0033
        L_0x01bb:
            int r2 = r2 * 53
            int r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r5)
            goto L_0x0033
        L_0x01c3:
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            int r3 = r3.hashCode()
            goto L_0x0033
        L_0x01cf:
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            if (r3 == 0) goto L_0x0186
            int r9 = r3.hashCode()
            goto L_0x0186
        L_0x01da:
            int r2 = r2 * 53
            java.lang.Object r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r11, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0033
        L_0x01e8:
            int r2 = r2 * 53
            boolean r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OyIbF7L6XB(r11, r5)
            java.nio.charset.Charset r4 = oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7
            if (r3 == 0) goto L_0x00da
            goto L_0x00d9
        L_0x01f4:
            int r2 = r2 * 53
            int r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r5)
            goto L_0x0033
        L_0x01fc:
            int r2 = r2 * 53
            long r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0208:
            int r2 = r2 * 53
            int r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oO(r11, r5)
            goto L_0x0033
        L_0x0210:
            int r2 = r2 * 53
            long r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x021c:
            int r2 = r2 * 53
            long r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r11, r5)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0228:
            int r2 = r2 * 53
            float r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o(r11, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x0033
        L_0x0234:
            int r2 = r2 * 53
            double r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0o0(r11, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r3 = oOOO0O0O.o000oOoo.C1703OooOooo.Wja3o2vx62(r3)
            goto L_0x0033
        L_0x0244:
            int r1 = r1 + 3
            goto L_0x0005
        L_0x0248:
            int r2 = r2 * 53
            androidx.datastore.preferences.protobuf.OooOOO0 r0 = r10.unknownFieldSchema
            androidx.datastore.preferences.protobuf.OooOOOO r0 = (androidx.datastore.preferences.protobuf.OooOOOO) r0
            r0.getClass()
            r0 = r11
            androidx.datastore.preferences.protobuf.OooO0Oo r0 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r0
            androidx.datastore.preferences.protobuf.OooOOO r0 = r0.unknownFields
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            boolean r1 = r10.hasExtensions
            if (r1 != 0) goto L_0x0260
            return r0
        L_0x0260:
            oOOO0O0O.o000oOoo.OooOOo0 r0 = r10.extensionSchema
            oOOO0O0O.o000oOoo.OooOOo r0 = (oOOO0O0O.o000oOoo.C1689OooOOo) r0
            r0.getClass()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r11)
            r11 = 0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.OooO0o.hashCode(java.lang.Object):int");
    }

    public final boolean isInitialized(Object obj) {
        int i;
        int i2;
        Object obj2 = obj;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            C1731Oooooo0 oooooo0 = null;
            if (i5 < this.checkInitializedCount) {
                int i6 = this.intArray[i5];
                int i7 = this.buffer[i6];
                int Oooo000 = Oooo000(i6);
                int i8 = this.buffer[i6 + 2];
                int i9 = i8 & 1048575;
                int i10 = 1 << (i8 >>> 20);
                if (i9 != i3) {
                    if (i9 != 1048575) {
                        i4 = UNSAFE.getInt(obj2, (long) i9);
                    }
                    i = i4;
                    i2 = i9;
                } else {
                    i2 = i3;
                    i = i4;
                }
                if ((REQUIRED_MASK & Oooo000) != 0 && !OooO0Oo(obj, i6, i2, i, i10)) {
                    return false;
                }
                int OooOooo = OooOooo(Oooo000);
                if (OooOooo != 9 && OooOooo != 17) {
                    if (OooOooo != 27) {
                        if (OooOooo == 60 || OooOooo == 68) {
                            if (OooO0o(obj2, i7, i6) && !OooO00o(i6).isInitialized(C1745o00oO0O.OooOO0(obj2, (long) (Oooo000 & 1048575)))) {
                                return false;
                            }
                        } else if (OooOooo != 49) {
                            if (OooOooo != 50) {
                                continue;
                            } else {
                                C1716OoooO0 ooooO0 = this.mapFieldSchema;
                                Object OooOO0 = C1745o00oO0O.OooOO0(obj2, (long) (Oooo000 & 1048575));
                                ((C1718OoooO0O) ooooO0).getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) OooOO0;
                                if (mapFieldLite.isEmpty()) {
                                    continue;
                                } else {
                                    Object OyIbF7L6XB = OyIbF7L6XB(i6);
                                    ((C1718OoooO0O) this.mapFieldSchema).getClass();
                                    if (((C1717OoooO00) OyIbF7L6XB).eyd3OXAZgV().eyd3OXAZgV.getJavaType() != WireFormat$JavaType.MESSAGE) {
                                        continue;
                                    } else {
                                        for (Object next : mapFieldLite.values()) {
                                            if (oooooo0 == null) {
                                                oooooo0 = C1726Ooooo0o.HISPj7KHQ7().Wja3o2vx62(next.getClass());
                                            }
                                            if (!oooooo0.isInitialized(next)) {
                                                return false;
                                            }
                                        }
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                    List list = (List) C1745o00oO0O.OooOO0(obj2, (long) (Oooo000 & 1048575));
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        C1731Oooooo0 OooO00o = OooO00o(i6);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (!OooO00o.isInitialized(list.get(i11))) {
                                return false;
                            }
                        }
                        continue;
                    }
                } else if (OooO0Oo(obj, i6, i2, i, i10) && !OooO00o(i6).isInitialized(C1745o00oO0O.OooOO0(obj2, (long) (Oooo000 & 1048575)))) {
                    return false;
                }
                i5++;
                i3 = i2;
                i4 = i;
            } else if (!this.hasExtensions) {
                return true;
            } else {
                this.extensionSchema.HISPj7KHQ7(obj2);
                throw null;
            }
        }
    }

    public final void makeImmutable(Object obj) {
        if (OooO0o0(obj)) {
            if (obj instanceof C0353OooO0Oo) {
                C0353OooO0Oo oooO0Oo = (C0353OooO0Oo) obj;
                oooO0Oo.eyd3OXAZgV();
                oooO0Oo.Wja3o2vx62();
                oooO0Oo.OooO00o();
            }
            int length = this.buffer.length;
            for (int i = 0; i < length; i += 3) {
                int Oooo000 = Oooo000(i);
                long j = (long) (1048575 & Oooo000);
                int OooOooo = OooOooo(Oooo000);
                if (OooOooo != 9) {
                    if (OooOooo == 60 || OooOooo == 68) {
                        if (OooO0o(obj, this.buffer[i], i)) {
                            OooO00o(i).makeImmutable(UNSAFE.getObject(obj, j));
                        }
                    } else {
                        switch (OooOooo) {
                            case 17:
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((C1705Oooo0) this.listFieldSchema).HISPj7KHQ7(obj, j);
                                continue;
                            case 50:
                                Unsafe unsafe = UNSAFE;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((C1718OoooO0O) this.mapFieldSchema).cWbN6pumKk(object);
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    }
                }
                if (OooO0OO(obj, i)) {
                    OooO00o(i).makeImmutable(UNSAFE.getObject(obj, j));
                }
            }
            this.unknownFieldSchema.Wja3o2vx62(obj);
            if (this.hasExtensions) {
                this.extensionSchema.Wja3o2vx62(obj);
                throw null;
            }
        }
    }

    public final void mergeFrom(Object obj, Object obj2) {
        BsUTWEAMAI(obj);
        obj2.getClass();
        for (int i = 0; i < this.buffer.length; i += 3) {
            int Oooo000 = Oooo000(i);
            long j = (long) (1048575 & Oooo000);
            int i2 = this.buffer[i];
            switch (OooOooo(Oooo000)) {
                case 0:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOOoo(obj, j, C1745o00oO0O.OooO0o0(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 1:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo00(obj, j, C1745o00oO0O.OooO0o(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 2:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0O(obj, j, C1745o00oO0O.OooO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 3:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0O(obj, j, C1745o00oO0O.OooO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 4:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0(obj, j, C1745o00oO0O.OooO0oO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 5:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0O(obj, j, C1745o00oO0O.OooO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 6:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0(obj, j, C1745o00oO0O.OooO0oO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 7:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOOOO(obj, j, C1745o00oO0O.OyIbF7L6XB(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 8:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0o(obj, j, C1745o00oO0O.OooOO0(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 9:
                    OooO(obj, obj2, i);
                    break;
                case 10:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0o(obj, j, C1745o00oO0O.OooOO0(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 11:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0(obj, j, C1745o00oO0O.OooO0oO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 12:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0(obj, j, C1745o00oO0O.OooO0oO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 13:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0(obj, j, C1745o00oO0O.OooO0oO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 14:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0O(obj, j, C1745o00oO0O.OooO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 15:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0(obj, j, C1745o00oO0O.OooO0oO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 16:
                    if (!OooO0OO(obj2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0O(obj, j, C1745o00oO0O.OooO(obj2, j));
                        OooOoO(obj, i);
                        break;
                    }
                case 17:
                    OooO(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    ((C1705Oooo0) this.listFieldSchema).getClass();
                    C1702OooOooO oooOooO = (C1702OooOooO) C1745o00oO0O.OooOO0(obj, j);
                    C1702OooOooO oooOooO2 = (C1702OooOooO) C1745o00oO0O.OooOO0(obj2, j);
                    int size = oooOooO.size();
                    int size2 = oooOooO2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((C1739eyd3OXAZgV) oooOooO).isModifiable()) {
                            oooOooO = oooOooO.mutableCopyWithCapacity(size2 + size);
                        }
                        oooOooO.addAll(oooOooO2);
                    }
                    if (size > 0) {
                        oooOooO2 = oooOooO;
                    }
                    C1745o00oO0O.OooOo0o(obj, j, oooOooO2);
                    break;
                case 50:
                    C1716OoooO0 ooooO0 = this.mapFieldSchema;
                    int i3 = C0357OooOO0o.HISPj7KHQ7;
                    C1745o00oO0O.OooOo0o(obj, j, ((C1718OoooO0O) ooooO0).BsUTWEAMAI(C1745o00oO0O.OooOO0(obj, j), C1745o00oO0O.OooOO0(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case R.styleable.AppCompatTheme_dialogCornerRadius /*59*/:
                    if (!OooO0o(obj2, i2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0o(obj, j, C1745o00oO0O.OooOO0(obj2, j));
                        OooOoOO(obj, i2, i);
                        break;
                    }
                case 60:
                    OooOO0(obj, obj2, i);
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /*61*/:
                case 62:
                case R.styleable.AppCompatTheme_dividerVertical /*63*/:
                case 64:
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /*65*/:
                case R.styleable.AppCompatTheme_editTextBackground /*66*/:
                case R.styleable.AppCompatTheme_editTextColor /*67*/:
                    if (!OooO0o(obj2, i2, i)) {
                        break;
                    } else {
                        C1745o00oO0O.OooOo0o(obj, j, C1745o00oO0O.OooOO0(obj2, j));
                        OooOoOO(obj, i2, i);
                        break;
                    }
                case R.styleable.AppCompatTheme_editTextStyle /*68*/:
                    OooOO0(obj, obj2, i);
                    break;
            }
        }
        C0357OooOO0o.OooOOo(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            ((C1689OooOOo) this.extensionSchema).getClass();
            C2371HISPj7KHQ7.OooOo00(obj2);
            throw null;
        }
    }

    public final C0353OooO0Oo newInstance() {
        C1721OoooOOo ooooOOo = this.newInstanceSchema;
        C1740o000oOoO o000oooo = this.defaultInstance;
        ((C1722OoooOo0) ooooOOo).getClass();
        return ((C0353OooO0Oo) o000oooo).OooO0O0();
    }
}
