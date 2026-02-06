package com.google.protobuf;

import com.artifex.sonui.editor.R;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0o00oo0.C6126OooOoO0;
import oOOO0O0O.o0o00oo0.C6131OooOooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6162cWbN6pumKk;
import oOOO0O0O.o0o00oo0.C6165o00000Oo;
import oOOO0O0O.o0o00oo0.C6167o00000oO;
import oOOO0O0O.o0o00oo0.C6168o00000oo;
import oOOO0O0O.o0o00oo0.C6172o0000OoO;
import oOOO0O0O.o0o00oo0.C6182o0000oo;
import oOOO0O0O.o0o00oo0.C6188o0ooOO0;
import oOOO0O0O.o0o00oo0.C6189o0ooOoO;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o0000;
import oOOO0O0O.o0o00oo0.o000000;
import oOOO0O0O.o0o00oo0.o000000O;
import oOOO0O0O.o0o00oo0.o000O000;
import oOOO0O0O.o0o00oo0.o00O0O;
import oOOO0O0O.o0o00oo0.o00oO0O;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00oo0.o0Oo0oo;
import oOOO0O0O.o0o00oo0.o0ooOOo;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.Oooo00o  reason: case insensitive filesystem */
public final class C5709Oooo00o implements o0000 {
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
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_BIT = 256;
    private static final int REQUIRED_MASK = 268435456;
    private static final Unsafe UNSAFE = C5722OoooOOo.getUnsafe();
    private static final int UTF8_CHECK_BIT = 512;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final o0O0O00 defaultInstance;
    private final C6126OooOoO0 extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final o00O0O listFieldSchema;
    private final boolean lite;
    private final o0ooOOo mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final o000000 newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final ProtoSyntax syntax;
    private final C5718OoooO00 unknownFieldSchema;
    private final boolean useCachedSizeField;

    private C5709Oooo00o(int[] iArr, Object[] objArr, int i, int i2, o0O0O00 o0o0o00, ProtoSyntax protoSyntax, boolean z, int[] iArr2, int i3, int i4, o000000 o000000, o00O0O o00o0o, C5718OoooO00 ooooO00, C6126OooOoO0 oooOoO0, o0ooOOo o0ooooo) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i;
        this.maxFieldNumber = i2;
        this.lite = o0o0o00 instanceof C5705OooOooO;
        this.syntax = protoSyntax;
        this.hasExtensions = oooOoO0 != null && oooOoO0.hasExtensions(o0o0o00);
        this.useCachedSizeField = z;
        this.intArray = iArr2;
        this.checkInitializedCount = i3;
        this.repeatedFieldOffsetStart = i4;
        this.newInstanceSchema = o000000;
        this.listFieldSchema = o00o0o;
        this.unknownFieldSchema = ooooO00;
        this.extensionSchema = oooOoO0;
        this.defaultInstance = o0o0o00;
        this.mapFieldSchema = o0ooooo;
    }

    private boolean arePresentForEquals(Object obj, Object obj2, int i) {
        return isFieldPresent(obj, i) == isFieldPresent(obj2, i);
    }

    private static <T> boolean booleanAt(T t, long j) {
        return C5722OoooOOo.getBoolean((Object) t, j);
    }

    private static void checkMutable(Object obj) {
        if (!isMutable(obj)) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0O0(obj, "Mutating immutable message: "));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r0v6, types: [int, byte] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private <K, V> int decodeMapEntry(byte[] r15, int r16, int r17, oOOO0O0O.o0o00oo0.o00oO0O r18, java.util.Map<K, V> r19, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r20) throws java.io.IOException {
        /*
            r14 = this;
            r7 = r15
            r8 = r17
            r9 = r18
            r0 = r16
            r10 = r20
            int r0 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r15, r0, r10)
            int r1 = r10.int1
            if (r1 < 0) goto L_0x0081
            int r2 = r8 - r0
            if (r1 > r2) goto L_0x0081
            int r11 = r0 + r1
            java.lang.Object r1 = r9.defaultKey
            java.lang.Object r2 = r9.defaultValue
            r12 = r1
            r13 = r2
        L_0x001d:
            if (r0 >= r11) goto L_0x0074
            int r1 = r0 + 1
            byte r0 = r7[r0]
            if (r0 >= 0) goto L_0x002e
            int r0 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r0, r15, r1, r10)
            int r1 = r10.int1
            r2 = r0
            r0 = r1
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            int r1 = r0 >>> 3
            r3 = r0 & 7
            r4 = 1
            if (r1 == r4) goto L_0x0057
            r4 = 2
            if (r1 == r4) goto L_0x003a
            goto L_0x006f
        L_0x003a:
            com.google.protobuf.WireFormat$FieldType r1 = r9.valueType
            int r1 = r1.getWireType()
            if (r3 != r1) goto L_0x006f
            com.google.protobuf.WireFormat$FieldType r4 = r9.valueType
            java.lang.Object r0 = r9.defaultValue
            java.lang.Class r5 = r0.getClass()
            r0 = r14
            r1 = r15
            r3 = r17
            r6 = r20
            int r0 = r0.decodeMapEntryValue(r1, r2, r3, r4, r5, r6)
            java.lang.Object r13 = r10.object1
            goto L_0x001d
        L_0x0057:
            com.google.protobuf.WireFormat$FieldType r1 = r9.keyType
            int r1 = r1.getWireType()
            if (r3 != r1) goto L_0x006f
            com.google.protobuf.WireFormat$FieldType r4 = r9.keyType
            r5 = 0
            r0 = r14
            r1 = r15
            r3 = r17
            r6 = r20
            int r0 = r0.decodeMapEntryValue(r1, r2, r3, r4, r5, r6)
            java.lang.Object r12 = r10.object1
            goto L_0x001d
        L_0x006f:
            int r0 = com.google.protobuf.Wja3o2vx62.skipField(r0, r15, r2, r8, r10)
            goto L_0x001d
        L_0x0074:
            if (r0 != r11) goto L_0x007c
            r0 = r19
            r0.put(r12, r13)
            return r11
        L_0x007c:
            com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        L_0x0081:
            com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.decodeMapEntry(byte[], int, int, oOOO0O0O.o0o00oo0.o00oO0O, java.util.Map, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return r3 + 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int decodeMapEntryValue(byte[] r2, int r3, int r4, com.google.protobuf.WireFormat$FieldType r5, java.lang.Class<?> r6, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r7) throws java.io.IOException {
        /*
            r1 = this;
            int[] r0 = com.google.protobuf.C5708Oooo00O.$SwitchMap$com$google$protobuf$WireFormat$FieldType
            int r5 = r5.ordinal()
            r5 = r0[r5]
            switch(r5) {
                case 1: goto L_0x0099;
                case 2: goto L_0x0094;
                case 3: goto L_0x0089;
                case 4: goto L_0x007e;
                case 5: goto L_0x007e;
                case 6: goto L_0x0071;
                case 7: goto L_0x0071;
                case 8: goto L_0x0064;
                case 9: goto L_0x0057;
                case 10: goto L_0x0057;
                case 11: goto L_0x0057;
                case 12: goto L_0x004a;
                case 13: goto L_0x004a;
                case 14: goto L_0x003d;
                case 15: goto L_0x002b;
                case 16: goto L_0x0019;
                case 17: goto L_0x0013;
                default: goto L_0x000b;
            }
        L_0x000b:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "unsupported field type."
            r2.<init>(r3)
            throw r2
        L_0x0013:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeStringRequireUtf8(r2, r3, r7)
            goto L_0x00ae
        L_0x0019:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeVarint64(r2, r3, r7)
            long r3 = r7.long1
            long r3 = com.google.protobuf.OyIbF7L6XB.decodeZigZag64(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r7.object1 = r3
            goto L_0x00ae
        L_0x002b:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r2, r3, r7)
            int r3 = r7.int1
            int r3 = com.google.protobuf.OyIbF7L6XB.decodeZigZag32(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r7.object1 = r3
            goto L_0x00ae
        L_0x003d:
            oOOO0O0O.o0o00oo0.o00000Oo r5 = oOOO0O0O.o0o00oo0.C6165o00000Oo.getInstance()
            oOOO0O0O.o0o00oo0.o0000 r5 = r5.schemaFor(r6)
            int r2 = com.google.protobuf.Wja3o2vx62.decodeMessageField(r5, r2, r3, r4, r7)
            goto L_0x00ae
        L_0x004a:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeVarint64(r2, r3, r7)
            long r3 = r7.long1
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r7.object1 = r3
            goto L_0x00ae
        L_0x0057:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r2, r3, r7)
            int r3 = r7.int1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r7.object1 = r3
            goto L_0x00ae
        L_0x0064:
            float r2 = com.google.protobuf.Wja3o2vx62.decodeFloat(r2, r3)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r7.object1 = r2
        L_0x006e:
            int r2 = r3 + 4
            goto L_0x00ae
        L_0x0071:
            long r4 = com.google.protobuf.Wja3o2vx62.decodeFixed64(r2, r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            r7.object1 = r2
        L_0x007b:
            int r2 = r3 + 8
            goto L_0x00ae
        L_0x007e:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeFixed32(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r7.object1 = r2
            goto L_0x006e
        L_0x0089:
            double r4 = com.google.protobuf.Wja3o2vx62.decodeDouble(r2, r3)
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
            r7.object1 = r2
            goto L_0x007b
        L_0x0094:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeBytes(r2, r3, r7)
            goto L_0x00ae
        L_0x0099:
            int r2 = com.google.protobuf.Wja3o2vx62.decodeVarint64(r2, r3, r7)
            long r3 = r7.long1
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x00a7
            r3 = 1
            goto L_0x00a8
        L_0x00a7:
            r3 = 0
        L_0x00a8:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r7.object1 = r3
        L_0x00ae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.decodeMapEntryValue(byte[], int, int, com.google.protobuf.WireFormat$FieldType, java.lang.Class, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    private static <T> double doubleAt(T t, long j) {
        return C5722OoooOOo.getDouble((Object) t, j);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i, UB ub, C5718OoooO00 ooooO00, Object obj2) {
        C6142OoooO0 enumFieldVerifier;
        int numberAt = numberAt(i);
        Object object = C5722OoooOOo.getObject(obj, offset(typeAndOffsetAt(i)));
        if (object == null || (enumFieldVerifier = getEnumFieldVerifier(i)) == null) {
            return ub;
        }
        return filterUnknownEnumMap(i, numberAt, ((C6189o0ooOoO) this.mapFieldSchema).forMutableMapData(object), enumFieldVerifier, ub, ooooO00, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i, int i2, Map<K, V> map, C6142OoooO0 ooooO0, UB ub, C5718OoooO00 ooooO00, Object obj) {
        o00oO0O forMapMetadata = ((C6189o0ooOoO) this.mapFieldSchema).forMapMetadata(getMapFieldDefaultEntry(i));
        Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            if (!ooooO0.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = ooooO00.getBuilderFromMessage(obj);
                }
                eyd3OXAZgV newCodedBuilder = ByteString.newCodedBuilder(C6188o0ooOO0.computeSerializedSize(forMapMetadata, next.getKey(), next.getValue()));
                try {
                    C6188o0ooOO0.writeTo(newCodedBuilder.getCodedOutput(), forMapMetadata, next.getKey(), next.getValue());
                    ooooO00.addLengthDelimited(ub, i2, newCodedBuilder.build());
                    it2.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T t, long j) {
        return C5722OoooOOo.getFloat((Object) t, j);
    }

    private C6142OoooO0 getEnumFieldVerifier(int i) {
        return (C6142OoooO0) this.objects[((i / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i) {
        return this.objects[(i / 3) * 2];
    }

    private o0000 getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        o0000 o0000 = (o0000) this.objects[i2];
        if (o0000 != null) {
            return o0000;
        }
        o0000 schemaFor = C6165o00000Oo.getInstance().schemaFor((Class) this.objects[i2 + 1]);
        this.objects[i2] = schemaFor;
        return schemaFor;
    }

    public static C5717OoooO0 getMutableUnknownFields(Object obj) {
        C5705OooOooO oooOooO = (C5705OooOooO) obj;
        C5717OoooO0 ooooO0 = oooOooO.unknownFields;
        if (ooooO0 != C5717OoooO0.getDefaultInstance()) {
            return ooooO0;
        }
        C5717OoooO0 newInstance = C5717OoooO0.newInstance();
        oooOooO.unknownFields = newInstance;
        return newInstance;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(C5718OoooO00 ooooO00, Object obj) {
        return ooooO00.getSerializedSize(ooooO00.getFromMessage(obj));
    }

    private static <T> int intAt(T t, long j) {
        return C5722OoooOOo.getInt((Object) t, j);
    }

    private static boolean isEnforceUtf8(int i) {
        return (i & ENFORCE_UTF8_MASK) != 0;
    }

    private boolean isFieldPresent(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return isFieldPresent(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int i) {
        return (i & Integer.MIN_VALUE) != 0;
    }

    private <N> boolean isListInitialized(Object obj, int i, int i2) {
        List list = (List) C5722OoooOOo.getObject(obj, offset(i));
        if (list.isEmpty()) {
            return true;
        }
        o0000 messageFieldSchema = getMessageFieldSchema(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!messageFieldSchema.isInitialized(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    private boolean isMapInitialized(Object obj, int i, int i2) {
        Map<?, ?> forMapData = ((C6189o0ooOoO) this.mapFieldSchema).forMapData(C5722OoooOOo.getObject(obj, offset(i)));
        if (forMapData.isEmpty()) {
            return true;
        }
        if (((C6189o0ooOoO) this.mapFieldSchema).forMapMetadata(getMapFieldDefaultEntry(i2)).valueType.getJavaType() != WireFormat$JavaType.MESSAGE) {
            return true;
        }
        o0000 o0000 = null;
        for (Object next : forMapData.values()) {
            if (o0000 == null) {
                o0000 = C6165o00000Oo.getInstance().schemaFor(next.getClass());
            }
            if (!o0000.isInitialized(next)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C5705OooOooO) {
            return ((C5705OooOooO) obj).isMutable();
        }
        return true;
    }

    private boolean isOneofCaseEqual(Object obj, Object obj2, int i) {
        long presenceMaskAndOffsetAt = (long) (presenceMaskAndOffsetAt(i) & 1048575);
        return C5722OoooOOo.getInt(obj, presenceMaskAndOffsetAt) == C5722OoooOOo.getInt(obj2, presenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(Object obj, int i, int i2) {
        return C5722OoooOOo.getInt(obj, (long) (presenceMaskAndOffsetAt(i2) & 1048575)) == i;
    }

    private static boolean isRequired(int i) {
        return (i & REQUIRED_MASK) != 0;
    }

    private static <T> long longAt(T t, long j) {
        return C5722OoooOOo.getLong((Object) t, j);
    }

    /* JADX WARNING: type inference failed for: r13v77, types: [boolean] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00fb, code lost:
        r14 = r7;
        r13 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x010e, code lost:
        r13 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x010f, code lost:
        r14 = r7;
        r13 = r13;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0614 A[Catch:{ all -> 0x0642 }] */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x063a  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x0680 A[LOOP:6: B:211:0x067c->B:213:0x0680, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x0695  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private <UT, UB, ET extends oOOO0O0O.o0o00oo0.C6133Oooo00O> void mergeFromHelper(com.google.protobuf.C5718OoooO00 r19, oOOO0O0O.o0o00oo0.C6126OooOoO0 r20, java.lang.Object r21, oOOO0O0O.o0o00oo0.C6168o00000oo r22, oOOO0O0O.o0o00oo0.OooOo r23) throws java.io.IOException {
        /*
            r18 = this;
            r8 = r18
            r7 = r19
            r15 = r21
            r0 = r23
            r17 = 0
            r6 = r17
            r9 = r6
        L_0x000d:
            r11 = r22
            com.google.protobuf.OooO0O0 r11 = (com.google.protobuf.OooO0O0) r11     // Catch:{ all -> 0x0672 }
            int r2 = r11.getFieldNumber()     // Catch:{ all -> 0x0672 }
            int r3 = r8.positionForFieldNumber(r2)     // Catch:{ all -> 0x066e }
            r10 = 0
            if (r3 >= 0) goto L_0x00bb
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L_0x0041
            int r0 = r8.checkInitializedCount
            r4 = r6
        L_0x0024:
            int r1 = r8.repeatedFieldOffsetStart
            if (r0 >= r1) goto L_0x003b
            int[] r1 = r8.intArray
            r3 = r1[r0]
            r1 = r18
            r2 = r21
            r5 = r19
            r6 = r21
            java.lang.Object r4 = r1.filterMapUnknownEnumValues(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x0024
        L_0x003b:
            if (r4 == 0) goto L_0x0040
            r7.setBuilderToMessage(r15, r4)
        L_0x0040:
            return
        L_0x0041:
            boolean r1 = r8.hasExtensions     // Catch:{ all -> 0x00b8 }
            if (r1 != 0) goto L_0x004a
            r5 = r20
            r12 = r17
            goto L_0x0053
        L_0x004a:
            oOOO0O0O.o0o00oo0.o0O0O00 r1 = r8.defaultInstance     // Catch:{ all -> 0x00b8 }
            r5 = r20
            java.lang.Object r1 = r5.findExtensionByNumber(r0, r1, r2)     // Catch:{ all -> 0x00b8 }
            r12 = r1
        L_0x0053:
            if (r12 == 0) goto L_0x0079
            if (r9 != 0) goto L_0x0061
            com.google.protobuf.OooOo0o r1 = r20.getMutableExtensions(r21)     // Catch:{ all -> 0x005c }
            goto L_0x0062
        L_0x005c:
            r0 = move-exception
        L_0x005d:
            r14 = r7
            r12 = r15
            goto L_0x0678
        L_0x0061:
            r1 = r9
        L_0x0062:
            r9 = r20
            r10 = r21
            r13 = r23
            r14 = r1
            r4 = r15
            r15 = r6
            r16 = r19
            java.lang.Object r6 = r9.parseExtension(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0074 }
            r9 = r1
        L_0x0072:
            r15 = r4
            goto L_0x000d
        L_0x0074:
            r0 = move-exception
            r12 = r4
        L_0x0076:
            r14 = r7
            goto L_0x0678
        L_0x0079:
            r4 = r15
            boolean r1 = r7.shouldDiscardUnknownFields(r11)     // Catch:{ all -> 0x0074 }
            if (r1 == 0) goto L_0x0087
            boolean r1 = r11.skipField()     // Catch:{ all -> 0x0074 }
            if (r1 == 0) goto L_0x0095
        L_0x0086:
            goto L_0x0072
        L_0x0087:
            if (r6 != 0) goto L_0x008e
            java.lang.Object r1 = r7.getBuilderFromMessage(r4)     // Catch:{ all -> 0x0074 }
            r6 = r1
        L_0x008e:
            boolean r1 = r7.mergeOneFieldFrom(r6, r11, r10)     // Catch:{ all -> 0x0074 }
            if (r1 == 0) goto L_0x0095
            goto L_0x0086
        L_0x0095:
            int r0 = r8.checkInitializedCount
        L_0x0097:
            int r1 = r8.repeatedFieldOffsetStart
            if (r0 >= r1) goto L_0x00b1
            int[] r1 = r8.intArray
            r3 = r1[r0]
            r1 = r18
            r2 = r21
            r12 = r4
            r4 = r6
            r5 = r19
            r6 = r21
            java.lang.Object r6 = r1.filterMapUnknownEnumValues(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            r4 = r12
            goto L_0x0097
        L_0x00b1:
            r12 = r4
            if (r6 == 0) goto L_0x00b7
            r7.setBuilderToMessage(r12, r6)
        L_0x00b7:
            return
        L_0x00b8:
            r0 = move-exception
            r12 = r15
            goto L_0x0076
        L_0x00bb:
            r5 = r20
            r12 = r15
            int r4 = r8.typeAndOffsetAt(r3)     // Catch:{ all -> 0x027b }
            int r1 = type(r4)     // Catch:{ InvalidWireTypeException -> 0x027f }
            switch(r1) {
                case 0: goto L_0x05fc;
                case 1: goto L_0x05eb;
                case 2: goto L_0x05da;
                case 3: goto L_0x05c9;
                case 4: goto L_0x05b8;
                case 5: goto L_0x05a7;
                case 6: goto L_0x0595;
                case 7: goto L_0x0583;
                case 8: goto L_0x0579;
                case 9: goto L_0x0565;
                case 10: goto L_0x0553;
                case 11: goto L_0x0541;
                case 12: goto L_0x051c;
                case 13: goto L_0x050a;
                case 14: goto L_0x04f8;
                case 15: goto L_0x04e6;
                case 16: goto L_0x04d4;
                case 17: goto L_0x04c0;
                case 18: goto L_0x04af;
                case 19: goto L_0x049e;
                case 20: goto L_0x048d;
                case 21: goto L_0x047c;
                case 22: goto L_0x046b;
                case 23: goto L_0x045a;
                case 24: goto L_0x0449;
                case 25: goto L_0x0438;
                case 26: goto L_0x0431;
                case 27: goto L_0x041e;
                case 28: goto L_0x040d;
                case 29: goto L_0x03fc;
                case 30: goto L_0x03dc;
                case 31: goto L_0x03cb;
                case 32: goto L_0x03ba;
                case 33: goto L_0x03a9;
                case 34: goto L_0x0398;
                case 35: goto L_0x0387;
                case 36: goto L_0x0376;
                case 37: goto L_0x0365;
                case 38: goto L_0x0354;
                case 39: goto L_0x0343;
                case 40: goto L_0x0332;
                case 41: goto L_0x0321;
                case 42: goto L_0x0310;
                case 43: goto L_0x02ff;
                case 44: goto L_0x02df;
                case 45: goto L_0x02ce;
                case 46: goto L_0x02bd;
                case 47: goto L_0x02ac;
                case 48: goto L_0x029b;
                case 49: goto L_0x0282;
                case 50: goto L_0x0261;
                case 51: goto L_0x024d;
                case 52: goto L_0x0239;
                case 53: goto L_0x0225;
                case 54: goto L_0x0211;
                case 55: goto L_0x01fd;
                case 56: goto L_0x01e9;
                case 57: goto L_0x01d5;
                case 58: goto L_0x01c1;
                case 59: goto L_0x01b9;
                case 60: goto L_0x01a7;
                case 61: goto L_0x0197;
                case 62: goto L_0x0183;
                case 63: goto L_0x015e;
                case 64: goto L_0x014b;
                case 65: goto L_0x0138;
                case 66: goto L_0x0125;
                case 67: goto L_0x0112;
                case 68: goto L_0x00fe;
                default: goto L_0x00c9;
            }
        L_0x00c9:
            if (r6 != 0) goto L_0x00d5
            java.lang.Object r6 = r7.getBuilderFromMessage(r12)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x00d5
        L_0x00d0:
            r0 = move-exception
            goto L_0x0076
        L_0x00d2:
            r14 = r7
            goto L_0x060e
        L_0x00d5:
            boolean r1 = r7.mergeOneFieldFrom(r6, r11, r10)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            if (r1 != 0) goto L_0x00fb
            int r0 = r8.checkInitializedCount
            r4 = r6
        L_0x00de:
            int r1 = r8.repeatedFieldOffsetStart
            if (r0 >= r1) goto L_0x00f5
            int[] r1 = r8.intArray
            r3 = r1[r0]
            r1 = r18
            r2 = r21
            r5 = r19
            r6 = r21
            java.lang.Object r4 = r1.filterMapUnknownEnumValues(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x00de
        L_0x00f5:
            if (r4 == 0) goto L_0x00fa
            r7.setBuilderToMessage(r12, r4)
        L_0x00fa:
            return
        L_0x00fb:
            r14 = r7
            goto L_0x066a
        L_0x00fe:
            java.lang.Object r1 = r8.mutableOneofMessageFieldForMerge(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            oOOO0O0O.o0o00oo0.o0O0O00 r1 = (oOOO0O0O.o0o00oo0.o0O0O00) r1     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            oOOO0O0O.o0o00oo0.o0000 r4 = r8.getMessageFieldSchema(r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r11.mergeGroupField(r1, r4, r0)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.storeOneofMessageField(r12, r2, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
        L_0x010e:
            r13 = r6
        L_0x010f:
            r14 = r7
            goto L_0x060c
        L_0x0112:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            long r15 = r11.readSInt64()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Long r1 = java.lang.Long.valueOf(r15)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0125:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            int r1 = r11.readSInt32()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0138:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            long r15 = r11.readSFixed64()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Long r1 = java.lang.Long.valueOf(r15)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x014b:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            int r1 = r11.readSFixed32()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x015e:
            int r1 = r11.readEnum()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            oOOO0O0O.o0o00oo0.OoooO0 r13 = r8.getEnumFieldVerifier(r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            if (r13 == 0) goto L_0x0174
            boolean r13 = r13.isInRange(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            if (r13 == 0) goto L_0x016f
            goto L_0x0174
        L_0x016f:
            java.lang.Object r6 = oOOO0O0O.o0o00oo0.C6182o0000oo.storeUnknownEnum(r12, r2, r1, r6, r7)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x00fb
        L_0x0174:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0183:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            int r1 = r11.readUInt32()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0197:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.ByteString r1 = r11.readBytes()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x01a7:
            java.lang.Object r1 = r8.mutableOneofMessageFieldForMerge(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            oOOO0O0O.o0o00oo0.o0O0O00 r1 = (oOOO0O0O.o0o00oo0.o0O0O00) r1     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            oOOO0O0O.o0o00oo0.o0000 r4 = r8.getMessageFieldSchema(r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r11.mergeMessageField(r1, r4, r0)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.storeOneofMessageField(r12, r2, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x01b9:
            r8.readString(r12, r4, r11)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x01c1:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            boolean r1 = r11.readBool()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x01d5:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            int r1 = r11.readFixed32()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x01e9:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            long r15 = r11.readFixed64()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Long r1 = java.lang.Long.valueOf(r15)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x01fd:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            int r1 = r11.readInt32()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0211:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            long r15 = r11.readUInt64()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Long r1 = java.lang.Long.valueOf(r15)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0225:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            long r15 = r11.readInt64()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Long r1 = java.lang.Long.valueOf(r15)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0239:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            float r1 = r11.readFloat()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Float r1 = java.lang.Float.valueOf(r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x024d:
            long r13 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            double r15 = r11.readDouble()     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            java.lang.Double r1 = java.lang.Double.valueOf(r15)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r13, (java.lang.Object) r1)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            r8.setOneofPresent(r12, r2, r3)     // Catch:{ InvalidWireTypeException -> 0x00d2, all -> 0x00d0 }
            goto L_0x010e
        L_0x0261:
            java.lang.Object r4 = r8.getMapFieldDefaultEntry(r3)     // Catch:{ InvalidWireTypeException -> 0x027f }
            r1 = r18
            r2 = r21
            r5 = r23
            r13 = r6
            r6 = r11
            r1.mergeMap(r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x0277, all -> 0x0272 }
            goto L_0x010f
        L_0x0272:
            r0 = move-exception
            r14 = r7
        L_0x0274:
            r6 = r13
            goto L_0x0678
        L_0x0277:
            r14 = r7
        L_0x0278:
            r6 = r13
            goto L_0x060e
        L_0x027b:
            r0 = move-exception
            r13 = r6
            goto L_0x0076
        L_0x027f:
            r13 = r6
            goto L_0x00d2
        L_0x0282:
            r13 = r6
            long r4 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0277, all -> 0x0272 }
            oOOO0O0O.o0o00oo0.o0000 r6 = r8.getMessageFieldSchema(r3)     // Catch:{ InvalidWireTypeException -> 0x0277, all -> 0x0272 }
            r1 = r18
            r2 = r21
            r3 = r4
            r5 = r11
            r14 = r7
            r7 = r23
            r1.readGroupList(r2, r3, r5, r6, r7)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0299:
            r0 = move-exception
            goto L_0x0274
        L_0x029b:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSInt64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x02ac:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSInt32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x02bd:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSFixed64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x02ce:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSFixed32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x02df:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r4 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r4 = r1.mutableListAt(r12, r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readEnumList(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            oOOO0O0O.o0o00oo0.OoooO0 r5 = r8.getEnumFieldVerifier(r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r1 = r21
            r3 = r4
            r4 = r5
            r5 = r13
            r6 = r19
            java.lang.Object r6 = oOOO0O0O.o0o00oo0.C6182o0000oo.filterUnknownEnumList((java.lang.Object) r1, (int) r2, (java.util.List<java.lang.Integer>) r3, (oOOO0O0O.o0o00oo0.C6142OoooO0) r4, r5, (com.google.protobuf.C5718OoooO00) r6)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x066a
        L_0x02ff:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readUInt32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0310:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readBoolList(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0321:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readFixed32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0332:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readFixed64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0343:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readInt32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0354:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readUInt64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0365:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readInt64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0376:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readFloatList(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0387:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readDoubleList(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0398:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSInt64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x03a9:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSInt32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x03ba:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSFixed64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x03cb:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readSFixed32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x03dc:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r4 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r4 = r1.mutableListAt(r12, r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readEnumList(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            oOOO0O0O.o0o00oo0.OoooO0 r5 = r8.getEnumFieldVerifier(r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r1 = r21
            r3 = r4
            r4 = r5
            r5 = r13
            r6 = r19
            java.lang.Object r6 = oOOO0O0O.o0o00oo0.C6182o0000oo.filterUnknownEnumList((java.lang.Object) r1, (int) r2, (java.util.List<java.lang.Integer>) r3, (oOOO0O0O.o0o00oo0.C6142OoooO0) r4, r5, (com.google.protobuf.C5718OoooO00) r6)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x066a
        L_0x03fc:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readUInt32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x040d:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readBytesList(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x041e:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o0000 r5 = r8.getMessageFieldSchema(r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r1 = r18
            r2 = r21
            r3 = r4
            r4 = r11
            r6 = r23
            r1.readMessageList(r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0431:
            r13 = r6
            r14 = r7
            r8.readStringList(r12, r4, r11)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0438:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readBoolList(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0449:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readFixed32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x045a:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readFixed64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x046b:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readInt32List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x047c:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readUInt64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x048d:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readInt64List(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x049e:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readFloatList(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x04af:
            r13 = r6
            r14 = r7
            oOOO0O0O.o0o00oo0.o00O0O r1 = r8.listFieldSchema     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r2 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            java.util.List r1 = r1.mutableListAt(r12, r2)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.readDoubleList(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x04c0:
            r13 = r6
            r14 = r7
            java.lang.Object r1 = r8.mutableMessageFieldForMerge(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            oOOO0O0O.o0o00oo0.o0O0O00 r1 = (oOOO0O0O.o0o00oo0.o0O0O00) r1     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            oOOO0O0O.o0o00oo0.o0000 r2 = r8.getMessageFieldSchema(r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.mergeGroupField(r1, r2, r0)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.storeMessageField(r12, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x04d4:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r4 = r11.readSInt64()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putLong((java.lang.Object) r12, (long) r1, (long) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x04e6:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            int r4 = r11.readSInt32()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putInt((java.lang.Object) r12, (long) r1, (int) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x04f8:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r4 = r11.readSFixed64()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putLong((java.lang.Object) r12, (long) r1, (long) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x050a:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            int r4 = r11.readSFixed32()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putInt((java.lang.Object) r12, (long) r1, (int) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x051c:
            r13 = r6
            r14 = r7
            int r1 = r11.readEnum()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            oOOO0O0O.o0o00oo0.OoooO0 r5 = r8.getEnumFieldVerifier(r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            if (r5 == 0) goto L_0x0535
            boolean r5 = r5.isInRange(r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            if (r5 == 0) goto L_0x052f
            goto L_0x0535
        L_0x052f:
            java.lang.Object r6 = oOOO0O0O.o0o00oo0.C6182o0000oo.storeUnknownEnum(r12, r2, r1, r13, r14)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x066a
        L_0x0535:
            long r4 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putInt((java.lang.Object) r12, (long) r4, (int) r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0541:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            int r4 = r11.readUInt32()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putInt((java.lang.Object) r12, (long) r1, (int) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0553:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.ByteString r4 = r11.readBytes()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r12, (long) r1, (java.lang.Object) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0565:
            r13 = r6
            r14 = r7
            java.lang.Object r1 = r8.mutableMessageFieldForMerge(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            oOOO0O0O.o0o00oo0.o0O0O00 r1 = (oOOO0O0O.o0o00oo0.o0O0O00) r1     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            oOOO0O0O.o0o00oo0.o0000 r2 = r8.getMessageFieldSchema(r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r11.mergeMessageField(r1, r2, r0)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.storeMessageField(r12, r3, r1)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0579:
            r13 = r6
            r14 = r7
            r8.readString(r12, r4, r11)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0583:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            boolean r4 = r11.readBool()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putBoolean((java.lang.Object) r12, (long) r1, (boolean) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x0595:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            int r4 = r11.readFixed32()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putInt((java.lang.Object) r12, (long) r1, (int) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x05a7:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r4 = r11.readFixed64()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putLong((java.lang.Object) r12, (long) r1, (long) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x05b8:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            int r4 = r11.readInt32()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putInt((java.lang.Object) r12, (long) r1, (int) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x05c9:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r4 = r11.readUInt64()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putLong((java.lang.Object) r12, (long) r1, (long) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x05da:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            long r4 = r11.readInt64()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putLong((java.lang.Object) r12, (long) r1, (long) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x05eb:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            float r4 = r11.readFloat()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putFloat((java.lang.Object) r12, (long) r1, (float) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            goto L_0x060c
        L_0x05fc:
            r13 = r6
            r14 = r7
            long r1 = offset(r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            double r4 = r11.readDouble()     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            com.google.protobuf.C5722OoooOOo.putDouble((java.lang.Object) r12, (long) r1, (double) r4)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
            r8.setFieldPresent(r12, r3)     // Catch:{ InvalidWireTypeException -> 0x0278, all -> 0x0299 }
        L_0x060c:
            r6 = r13
            goto L_0x066a
        L_0x060e:
            boolean r1 = r14.shouldDiscardUnknownFields(r11)     // Catch:{ all -> 0x0642 }
            if (r1 == 0) goto L_0x063a
            boolean r1 = r11.skipField()     // Catch:{ all -> 0x0642 }
            if (r1 != 0) goto L_0x066a
            int r0 = r8.checkInitializedCount
            r4 = r6
        L_0x061d:
            int r1 = r8.repeatedFieldOffsetStart
            if (r0 >= r1) goto L_0x0634
            int[] r1 = r8.intArray
            r3 = r1[r0]
            r1 = r18
            r2 = r21
            r5 = r19
            r6 = r21
            java.lang.Object r4 = r1.filterMapUnknownEnumValues(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x061d
        L_0x0634:
            if (r4 == 0) goto L_0x0639
            r14.setBuilderToMessage(r12, r4)
        L_0x0639:
            return
        L_0x063a:
            if (r6 != 0) goto L_0x0644
            java.lang.Object r1 = r14.getBuilderFromMessage(r12)     // Catch:{ all -> 0x0642 }
            r6 = r1
            goto L_0x0644
        L_0x0642:
            r0 = move-exception
            goto L_0x0678
        L_0x0644:
            boolean r1 = r14.mergeOneFieldFrom(r6, r11, r10)     // Catch:{ all -> 0x0642 }
            if (r1 != 0) goto L_0x066a
            int r0 = r8.checkInitializedCount
            r4 = r6
        L_0x064d:
            int r1 = r8.repeatedFieldOffsetStart
            if (r0 >= r1) goto L_0x0664
            int[] r1 = r8.intArray
            r3 = r1[r0]
            r1 = r18
            r2 = r21
            r5 = r19
            r6 = r21
            java.lang.Object r4 = r1.filterMapUnknownEnumValues(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x064d
        L_0x0664:
            if (r4 == 0) goto L_0x0669
            r14.setBuilderToMessage(r12, r4)
        L_0x0669:
            return
        L_0x066a:
            r15 = r12
            r7 = r14
            goto L_0x000d
        L_0x066e:
            r0 = move-exception
            r13 = r6
            goto L_0x005d
        L_0x0672:
            r0 = move-exception
            r13 = r6
            r14 = r7
            r12 = r15
            goto L_0x0274
        L_0x0678:
            int r1 = r8.checkInitializedCount
            r7 = r1
            r4 = r6
        L_0x067c:
            int r1 = r8.repeatedFieldOffsetStart
            if (r7 >= r1) goto L_0x0693
            int[] r1 = r8.intArray
            r3 = r1[r7]
            r1 = r18
            r2 = r21
            r5 = r19
            r6 = r21
            java.lang.Object r4 = r1.filterMapUnknownEnumValues(r2, r3, r4, r5, r6)
            int r7 = r7 + 1
            goto L_0x067c
        L_0x0693:
            if (r4 == 0) goto L_0x0698
            r14.setBuilderToMessage(r12, r4)
        L_0x0698:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.mergeFromHelper(com.google.protobuf.OoooO00, oOOO0O0O.o0o00oo0.OooOoO0, java.lang.Object, oOOO0O0O.o0o00oo0.o00000oo, oOOO0O0O.o0o00oo0.OooOo):void");
    }

    private final <K, V> void mergeMap(Object obj, int i, Object obj2, OooOo oooOo, C6168o00000oo o00000oo) throws IOException {
        long offset = offset(typeAndOffsetAt(i));
        Object object = C5722OoooOOo.getObject(obj, offset);
        if (object == null) {
            object = ((C6189o0ooOoO) this.mapFieldSchema).newMapField(obj2);
            C5722OoooOOo.putObject(obj, offset, object);
        } else if (((C6189o0ooOoO) this.mapFieldSchema).isImmutable(object)) {
            Object newMapField = ((C6189o0ooOoO) this.mapFieldSchema).newMapField(obj2);
            ((C6189o0ooOoO) this.mapFieldSchema).mergeFrom(newMapField, object);
            C5722OoooOOo.putObject(obj, offset, newMapField);
            object = newMapField;
        }
        ((OooO0O0) o00000oo).readMap(((C6189o0ooOoO) this.mapFieldSchema).forMutableMapData(object), ((C6189o0ooOoO) this.mapFieldSchema).forMapMetadata(obj2), oooOo);
    }

    private void mergeMessage(Object obj, Object obj2, int i) {
        if (isFieldPresent(obj2, i)) {
            long offset = offset(typeAndOffsetAt(i));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, offset);
            if (object != null) {
                o0000 messageFieldSchema = getMessageFieldSchema(i);
                if (!isFieldPresent(obj, i)) {
                    if (!isMutable(object)) {
                        unsafe.putObject(obj, offset, object);
                    } else {
                        Object newInstance = messageFieldSchema.newInstance();
                        messageFieldSchema.mergeFrom(newInstance, object);
                        unsafe.putObject(obj, offset, newInstance);
                    }
                    setFieldPresent(obj, i);
                    return;
                }
                Object object2 = unsafe.getObject(obj, offset);
                if (!isMutable(object2)) {
                    Object newInstance2 = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance2, object2);
                    unsafe.putObject(obj, offset, newInstance2);
                    object2 = newInstance2;
                }
                messageFieldSchema.mergeFrom(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
        }
    }

    private void mergeOneofMessage(Object obj, Object obj2, int i) {
        int numberAt = numberAt(i);
        if (isOneofPresent(obj2, numberAt, i)) {
            long offset = offset(typeAndOffsetAt(i));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, offset);
            if (object != null) {
                o0000 messageFieldSchema = getMessageFieldSchema(i);
                if (!isOneofPresent(obj, numberAt, i)) {
                    if (!isMutable(object)) {
                        unsafe.putObject(obj, offset, object);
                    } else {
                        Object newInstance = messageFieldSchema.newInstance();
                        messageFieldSchema.mergeFrom(newInstance, object);
                        unsafe.putObject(obj, offset, newInstance);
                    }
                    setOneofPresent(obj, numberAt, i);
                    return;
                }
                Object object2 = unsafe.getObject(obj, offset);
                if (!isMutable(object2)) {
                    Object newInstance2 = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance2, object2);
                    unsafe.putObject(obj, offset, newInstance2);
                    object2 = newInstance2;
                }
                messageFieldSchema.mergeFrom(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
        }
    }

    private void mergeSingleField(Object obj, Object obj2, int i) {
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        int numberAt = numberAt(i);
        switch (type(typeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putDouble(obj, offset, C5722OoooOOo.getDouble(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 1:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putFloat(obj, offset, C5722OoooOOo.getFloat(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 2:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putLong(obj, offset, C5722OoooOOo.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 3:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putLong(obj, offset, C5722OoooOOo.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 4:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putInt(obj, offset, C5722OoooOOo.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 5:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putLong(obj, offset, C5722OoooOOo.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 6:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putInt(obj, offset, C5722OoooOOo.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 7:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putBoolean(obj, offset, C5722OoooOOo.getBoolean(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 8:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putObject(obj, offset, C5722OoooOOo.getObject(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 9:
                mergeMessage(obj, obj2, i);
                return;
            case 10:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putObject(obj, offset, C5722OoooOOo.getObject(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 11:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putInt(obj, offset, C5722OoooOOo.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 12:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putInt(obj, offset, C5722OoooOOo.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 13:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putInt(obj, offset, C5722OoooOOo.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 14:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putLong(obj, offset, C5722OoooOOo.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 15:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putInt(obj, offset, C5722OoooOOo.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 16:
                if (isFieldPresent(obj2, i)) {
                    C5722OoooOOo.putLong(obj, offset, C5722OoooOOo.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 17:
                mergeMessage(obj, obj2, i);
                return;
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
                this.listFieldSchema.mergeListsAt(obj, obj2, offset);
                return;
            case 50:
                C6182o0000oo.mergeMap(this.mapFieldSchema, obj, obj2, offset);
                return;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case R.styleable.AppCompatTheme_dialogCornerRadius:
                if (isOneofPresent(obj2, numberAt, i)) {
                    C5722OoooOOo.putObject(obj, offset, C5722OoooOOo.getObject(obj2, offset));
                    setOneofPresent(obj, numberAt, i);
                    return;
                }
                return;
            case 60:
                mergeOneofMessage(obj, obj2, i);
                return;
            case R.styleable.AppCompatTheme_dialogTheme:
            case 62:
            case R.styleable.AppCompatTheme_dividerVertical:
            case 64:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
            case R.styleable.AppCompatTheme_editTextBackground:
            case R.styleable.AppCompatTheme_editTextColor:
                if (isOneofPresent(obj2, numberAt, i)) {
                    C5722OoooOOo.putObject(obj, offset, C5722OoooOOo.getObject(obj2, offset));
                    setOneofPresent(obj, numberAt, i);
                    return;
                }
                return;
            case R.styleable.AppCompatTheme_editTextStyle:
                mergeOneofMessage(obj, obj2, i);
                return;
            default:
                return;
        }
    }

    private Object mutableMessageFieldForMerge(Object obj, int i) {
        o0000 messageFieldSchema = getMessageFieldSchema(i);
        long offset = offset(typeAndOffsetAt(i));
        if (!isFieldPresent(obj, i)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset);
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    private Object mutableOneofMessageFieldForMerge(Object obj, int i, int i2) {
        o0000 messageFieldSchema = getMessageFieldSchema(i2);
        if (!isOneofPresent(obj, i, i2)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset(typeAndOffsetAt(i2)));
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    public static <T> C5709Oooo00o newSchema(Class<T> cls, o0Oo0oo o0oo0oo, o000000 o000000, o00O0O o00o0o, C5718OoooO00 ooooO00, C6126OooOoO0 oooOoO0, o0ooOOo o0ooooo) {
        return o0oo0oo instanceof C6167o00000oO ? newSchemaForRawMessageInfo((C6167o00000oO) o0oo0oo, o000000, o00o0o, ooooO00, oooOoO0, o0ooooo) : newSchemaForMessageInfo((C6172o0000OoO) o0oo0oo, o000000, o00o0o, ooooO00, oooOoO0, o0ooooo);
    }

    public static <T> C5709Oooo00o newSchemaForMessageInfo(C6172o0000OoO o0000ooo, o000000 o000000, o00O0O o00o0o, C5718OoooO00 ooooO00, C6126OooOoO0 oooOoO0, o0ooOOo o0ooooo) {
        int i;
        int i2;
        int i3;
        C6131OooOooo[] fields = o0000ooo.getFields();
        if (fields.length == 0) {
            i2 = 0;
            i = 0;
        } else {
            i2 = fields[0].getFieldNumber();
            i = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[(length * 3)];
        Object[] objArr = new Object[(length * 2)];
        int i4 = 0;
        int i5 = 0;
        for (C6131OooOooo oooOooo : fields) {
            if (oooOooo.getType() == FieldType.MAP) {
                i4++;
            } else if (oooOooo.getType().id() >= 18 && oooOooo.getType().id() <= 49) {
                i5++;
            }
        }
        int[] iArr2 = null;
        int[] iArr3 = i4 > 0 ? new int[i4] : null;
        if (i5 > 0) {
            iArr2 = new int[i5];
        }
        int[] checkInitialized = o0000ooo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i6 < fields.length) {
            C6131OooOooo oooOooo2 = fields[i6];
            int fieldNumber = oooOooo2.getFieldNumber();
            storeFieldData(oooOooo2, iArr, i7, objArr);
            if (i8 < checkInitialized.length && checkInitialized[i8] == fieldNumber) {
                checkInitialized[i8] = i7;
                i8++;
            }
            if (oooOooo2.getType() == FieldType.MAP) {
                iArr3[i9] = i7;
                i9++;
            } else if (oooOooo2.getType().id() >= 18 && oooOooo2.getType().id() <= 49) {
                i3 = i7;
                iArr2[i10] = (int) C5722OoooOOo.objectFieldOffset(oooOooo2.getField());
                i10++;
                i6++;
                i7 = i3 + 3;
            }
            i3 = i7;
            i6++;
            i7 = i3 + 3;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[(checkInitialized.length + iArr3.length + iArr2.length)];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length, iArr3.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length + iArr3.length, iArr2.length);
        return new C5709Oooo00o(iArr, objArr, i2, i, o0000ooo.getDefaultInstance(), o0000ooo.getSyntax(), true, iArr4, checkInitialized.length, checkInitialized.length + iArr3.length, o000000, o00o0o, ooooO00, oooOoO0, o0ooooo);
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x0249  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0267  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> com.google.protobuf.C5709Oooo00o newSchemaForRawMessageInfo(oOOO0O0O.o0o00oo0.C6167o00000oO r31, oOOO0O0O.o0o00oo0.o000000 r32, oOOO0O0O.o0o00oo0.o00O0O r33, com.google.protobuf.C5718OoooO00 r34, oOOO0O0O.o0o00oo0.C6126OooOoO0 r35, oOOO0O0O.o0o00oo0.o0ooOOo r36) {
        /*
            java.lang.String r0 = r31.getStringInfo()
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
            if (r6 != 0) goto L_0x004e
            int[] r6 = EMPTY_INT_ARRAY
            r10 = r2
            r11 = r10
            r12 = r11
            r13 = r12
            r15 = r13
            r17 = r15
            r16 = r6
            r6 = r17
            goto L_0x0158
        L_0x004e:
            int r6 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x006d
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r8 = 13
        L_0x005a:
            int r9 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x006a
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r8
            r3 = r3 | r6
            int r8 = r8 + 13
            r6 = r9
            goto L_0x005a
        L_0x006a:
            int r6 = r6 << r8
            r3 = r3 | r6
            r6 = r9
        L_0x006d:
            int r8 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x008c
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0079:
            int r10 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r5) goto L_0x0089
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r9
            r6 = r6 | r8
            int r9 = r9 + 13
            r8 = r10
            goto L_0x0079
        L_0x0089:
            int r8 = r8 << r9
            r6 = r6 | r8
            r8 = r10
        L_0x008c:
            int r9 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r5) goto L_0x00ab
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0098:
            int r11 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r5) goto L_0x00a8
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r8 = r8 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x0098
        L_0x00a8:
            int r9 = r9 << r10
            r8 = r8 | r9
            r9 = r11
        L_0x00ab:
            int r10 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r5) goto L_0x00ca
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x00b7:
            int r12 = r10 + 1
            char r10 = r0.charAt(r10)
            if (r10 < r5) goto L_0x00c7
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x00b7
        L_0x00c7:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00ca:
            int r11 = r10 + 1
            char r10 = r0.charAt(r10)
            if (r10 < r5) goto L_0x00e9
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00d6:
            int r13 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r5) goto L_0x00e6
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00d6
        L_0x00e6:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00e9:
            int r12 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r5) goto L_0x0108
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00f5:
            int r14 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r5) goto L_0x0105
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00f5
        L_0x0105:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x0108:
            int r13 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r5) goto L_0x0127
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x0114:
            int r15 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r5) goto L_0x0124
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x0114
        L_0x0124:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x0127:
            int r14 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r5) goto L_0x0148
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0133:
            int r16 = r14 + 1
            char r14 = r0.charAt(r14)
            if (r14 < r5) goto L_0x0144
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0133
        L_0x0144:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x0148:
            int r15 = r13 + r11
            int r15 = r15 + r12
            int[] r12 = new int[r15]
            int r15 = r3 * 2
            int r15 = r15 + r6
            r6 = r3
            r16 = r12
            r17 = r13
            r3 = r14
            r12 = r8
            r13 = r9
        L_0x0158:
            sun.misc.Unsafe r8 = UNSAFE
            java.lang.Object[] r9 = r31.getObjects()
            oOOO0O0O.o0o00oo0.o0O0O00 r14 = r31.getDefaultInstance()
            java.lang.Class r14 = r14.getClass()
            int r2 = r10 * 3
            int[] r2 = new int[r2]
            int r10 = r10 * 2
            java.lang.Object[] r10 = new java.lang.Object[r10]
            int r19 = r17 + r11
            r21 = r17
            r22 = r19
            r11 = 0
            r20 = 0
        L_0x0177:
            if (r3 >= r1) goto L_0x03bc
            int r23 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x019f
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r7 = r23
            r23 = 13
        L_0x0187:
            int r24 = r7 + 1
            char r7 = r0.charAt(r7)
            if (r7 < r5) goto L_0x0199
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r23
            r3 = r3 | r7
            int r23 = r23 + 13
            r7 = r24
            goto L_0x0187
        L_0x0199:
            int r7 = r7 << r23
            r3 = r3 | r7
            r7 = r24
            goto L_0x01a1
        L_0x019f:
            r7 = r23
        L_0x01a1:
            int r23 = r7 + 1
            char r7 = r0.charAt(r7)
            if (r7 < r5) goto L_0x01c7
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r4 = r23
            r23 = 13
        L_0x01af:
            int r25 = r4 + 1
            char r4 = r0.charAt(r4)
            if (r4 < r5) goto L_0x01c1
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r23
            r7 = r7 | r4
            int r23 = r23 + 13
            r4 = r25
            goto L_0x01af
        L_0x01c1:
            int r4 = r4 << r23
            r7 = r7 | r4
            r4 = r25
            goto L_0x01c9
        L_0x01c7:
            r4 = r23
        L_0x01c9:
            r5 = r7 & 255(0xff, float:3.57E-43)
            r25 = r1
            r1 = r7 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x01d6
            int r1 = r11 + 1
            r16[r11] = r20
            r11 = r1
        L_0x01d6:
            r1 = 51
            r27 = r11
            if (r5 < r1) goto L_0x027f
            int r1 = r4 + 1
            char r4 = r0.charAt(r4)
            r11 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r11) goto L_0x0205
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r29 = 13
        L_0x01eb:
            int r30 = r1 + 1
            char r1 = r0.charAt(r1)
            if (r1 < r11) goto L_0x0200
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            int r1 = r1 << r29
            r4 = r4 | r1
            int r29 = r29 + 13
            r1 = r30
            r11 = 55296(0xd800, float:7.7486E-41)
            goto L_0x01eb
        L_0x0200:
            int r1 = r1 << r29
            r4 = r4 | r1
            r1 = r30
        L_0x0205:
            int r11 = r5 + -51
            r29 = r1
            r1 = 9
            if (r11 == r1) goto L_0x0234
            r1 = 17
            if (r11 != r1) goto L_0x0212
            goto L_0x0234
        L_0x0212:
            r1 = 12
            if (r11 != r1) goto L_0x0241
            com.google.protobuf.ProtoSyntax r1 = r31.getSyntax()
            com.google.protobuf.ProtoSyntax r11 = com.google.protobuf.ProtoSyntax.PROTO2
            boolean r1 = r1.equals(r11)
            if (r1 != 0) goto L_0x0226
            r1 = r7 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0241
        L_0x0226:
            int r1 = r20 / 3
            int r1 = r1 * 2
            r11 = 1
            int r1 = r1 + r11
            int r11 = r15 + 1
            r15 = r9[r15]
            r10[r1] = r15
        L_0x0232:
            r15 = r11
            goto L_0x0241
        L_0x0234:
            int r1 = r20 / 3
            int r1 = r1 * 2
            r11 = 1
            int r1 = r1 + r11
            int r11 = r15 + 1
            r15 = r9[r15]
            r10[r1] = r15
            goto L_0x0232
        L_0x0241:
            int r4 = r4 * 2
            r1 = r9[r4]
            boolean r11 = r1 instanceof java.lang.reflect.Field
            if (r11 == 0) goto L_0x024e
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
        L_0x024b:
            r30 = r12
            goto L_0x0257
        L_0x024e:
            java.lang.String r1 = (java.lang.String) r1
            java.lang.reflect.Field r1 = reflectField(r14, r1)
            r9[r4] = r1
            goto L_0x024b
        L_0x0257:
            long r11 = r8.objectFieldOffset(r1)
            int r1 = (int) r11
            int r4 = r4 + 1
            r11 = r9[r4]
            boolean r12 = r11 instanceof java.lang.reflect.Field
            if (r12 == 0) goto L_0x0267
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
            goto L_0x026f
        L_0x0267:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.reflect.Field r11 = reflectField(r14, r11)
            r9[r4] = r11
        L_0x026f:
            long r11 = r8.objectFieldOffset(r11)
            int r4 = (int) r11
            r26 = r13
            r24 = r15
            r12 = r29
            r15 = r0
            r0 = r4
            r4 = 0
            goto L_0x037a
        L_0x027f:
            r30 = r12
            int r1 = r15 + 1
            r11 = r9[r15]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.reflect.Field r11 = reflectField(r14, r11)
            r12 = 9
            if (r5 == r12) goto L_0x0293
            r12 = 17
            if (r5 != r12) goto L_0x0298
        L_0x0293:
            r26 = r13
            r13 = 1
            goto L_0x0302
        L_0x0298:
            r12 = 27
            if (r5 == r12) goto L_0x02a0
            r12 = 49
            if (r5 != r12) goto L_0x02a4
        L_0x02a0:
            r26 = r13
            r13 = 1
            goto L_0x02f6
        L_0x02a4:
            r12 = 12
            if (r5 == r12) goto L_0x02da
            r12 = 30
            if (r5 == r12) goto L_0x02da
            r12 = 44
            if (r5 != r12) goto L_0x02b1
            goto L_0x02da
        L_0x02b1:
            r12 = 50
            if (r5 != r12) goto L_0x02d1
            int r12 = r21 + 1
            r16[r21] = r20
            int r21 = r20 / 3
            int r21 = r21 * 2
            int r26 = r15 + 2
            r1 = r9[r1]
            r10[r21] = r1
            r1 = r7 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x02d5
            int r21 = r21 + 1
            int r1 = r15 + 3
            r15 = r9[r26]
            r10[r21] = r15
            r21 = r12
        L_0x02d1:
            r26 = r13
        L_0x02d3:
            r13 = 1
            goto L_0x030d
        L_0x02d5:
            r21 = r12
            r1 = r26
            goto L_0x02d1
        L_0x02da:
            com.google.protobuf.ProtoSyntax r12 = r31.getSyntax()
            r26 = r13
            com.google.protobuf.ProtoSyntax r13 = com.google.protobuf.ProtoSyntax.PROTO2
            if (r12 == r13) goto L_0x02e8
            r12 = r7 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L_0x02d3
        L_0x02e8:
            int r12 = r20 / 3
            int r12 = r12 * 2
            r13 = 1
            int r12 = r12 + r13
            int r15 = r15 + 2
            r1 = r9[r1]
            r10[r12] = r1
        L_0x02f4:
            r1 = r15
            goto L_0x030d
        L_0x02f6:
            int r12 = r20 / 3
            int r12 = r12 * 2
            int r12 = r12 + r13
            int r15 = r15 + 2
            r1 = r9[r1]
            r10[r12] = r1
            goto L_0x02f4
        L_0x0302:
            int r12 = r20 / 3
            int r12 = r12 * 2
            int r12 = r12 + r13
            java.lang.Class r15 = r11.getType()
            r10[r12] = r15
        L_0x030d:
            long r11 = r8.objectFieldOffset(r11)
            int r11 = (int) r11
            r12 = r7 & 4096(0x1000, float:5.74E-42)
            if (r12 == 0) goto L_0x0363
            r12 = 17
            if (r5 > r12) goto L_0x0363
            int r12 = r4 + 1
            char r4 = r0.charAt(r4)
            r15 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r15) goto L_0x0340
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r23 = 13
        L_0x0329:
            int r24 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r15) goto L_0x033b
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r23
            r4 = r4 | r12
            int r23 = r23 + 13
            r12 = r24
            goto L_0x0329
        L_0x033b:
            int r12 = r12 << r23
            r4 = r4 | r12
            r12 = r24
        L_0x0340:
            int r23 = r6 * 2
            int r24 = r4 / 32
            int r24 = r24 + r23
            r13 = r9[r24]
            boolean r15 = r13 instanceof java.lang.reflect.Field
            if (r15 == 0) goto L_0x0352
            java.lang.reflect.Field r13 = (java.lang.reflect.Field) r13
        L_0x034e:
            r15 = r0
            r24 = r1
            goto L_0x035b
        L_0x0352:
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = reflectField(r14, r13)
            r9[r24] = r13
            goto L_0x034e
        L_0x035b:
            long r0 = r8.objectFieldOffset(r13)
            int r0 = (int) r0
            int r4 = r4 % 32
            goto L_0x036b
        L_0x0363:
            r15 = r0
            r24 = r1
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r12 = r4
            r4 = 0
        L_0x036b:
            r1 = 18
            if (r5 < r1) goto L_0x0379
            r1 = 49
            if (r5 > r1) goto L_0x0379
            int r1 = r22 + 1
            r16[r22] = r11
            r22 = r1
        L_0x0379:
            r1 = r11
        L_0x037a:
            int r11 = r20 + 1
            r2[r20] = r3
            int r3 = r20 + 2
            r13 = r7 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L_0x0387
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0388
        L_0x0387:
            r13 = 0
        L_0x0388:
            r28 = r6
            r6 = r7 & 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L_0x0391
            r6 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x0392
        L_0x0391:
            r6 = 0
        L_0x0392:
            r6 = r6 | r13
            r7 = r7 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L_0x039a
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x039b
        L_0x039a:
            r7 = 0
        L_0x039b:
            r6 = r6 | r7
            int r5 = r5 << 20
            r5 = r5 | r6
            r1 = r1 | r5
            r2[r11] = r1
            int r20 = r20 + 3
            int r1 = r4 << 20
            r0 = r0 | r1
            r2[r3] = r0
            r3 = r12
            r0 = r15
            r15 = r24
            r1 = r25
            r13 = r26
            r11 = r27
            r6 = r28
            r12 = r30
            r5 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0177
        L_0x03bc:
            r30 = r12
            r26 = r13
            com.google.protobuf.Oooo00o r0 = new com.google.protobuf.Oooo00o
            oOOO0O0O.o0o00oo0.o0O0O00 r13 = r31.getDefaultInstance()
            com.google.protobuf.ProtoSyntax r14 = r31.getSyntax()
            r15 = 0
            r8 = r0
            r9 = r2
            r11 = r30
            r12 = r26
            r18 = r19
            r19 = r32
            r20 = r33
            r21 = r34
            r22 = r35
            r23 = r36
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.newSchemaForRawMessageInfo(oOOO0O0O.o0o00oo0.o00000oO, oOOO0O0O.o0o00oo0.o000000, oOOO0O0O.o0o00oo0.o00O0O, com.google.protobuf.OoooO00, oOOO0O0O.o0o00oo0.OooOoO0, oOOO0O0O.o0o00oo0.o0ooOOo):com.google.protobuf.Oooo00o");
    }

    private int numberAt(int i) {
        return this.buffer[i];
    }

    private static long offset(int i) {
        return (long) (i & 1048575);
    }

    private static <T> boolean oneofBooleanAt(T t, long j) {
        return ((Boolean) C5722OoooOOo.getObject((Object) t, j)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t, long j) {
        return ((Double) C5722OoooOOo.getObject((Object) t, j)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t, long j) {
        return ((Float) C5722OoooOOo.getObject((Object) t, j)).floatValue();
    }

    private static <T> int oneofIntAt(T t, long j) {
        return ((Integer) C5722OoooOOo.getObject((Object) t, j)).intValue();
    }

    private static <T> long oneofLongAt(T t, long j) {
        return ((Long) C5722OoooOOo.getObject((Object) t, j)).longValue();
    }

    private <K, V> int parseMapField(Object obj, byte[] bArr, int i, int i2, int i3, long j, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        Object obj2 = obj;
        long j2 = j;
        Unsafe unsafe = UNSAFE;
        int i4 = i3;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i3);
        Object object = unsafe.getObject(obj, j2);
        if (((C6189o0ooOoO) this.mapFieldSchema).isImmutable(object)) {
            Object newMapField = ((C6189o0ooOoO) this.mapFieldSchema).newMapField(mapFieldDefaultEntry);
            ((C6189o0ooOoO) this.mapFieldSchema).mergeFrom(newMapField, object);
            unsafe.putObject(obj, j2, newMapField);
            object = newMapField;
        }
        return decodeMapEntry(bArr, i, i2, ((C6189o0ooOoO) this.mapFieldSchema).forMapMetadata(mapFieldDefaultEntry), ((C6189o0ooOoO) this.mapFieldSchema).forMutableMapData(object), cwbn6pumkk);
    }

    private int parseOneofField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i9 = i;
        int i10 = i3;
        int i11 = i4;
        int i12 = i5;
        long j2 = j;
        int i13 = i8;
        C6162cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        Unsafe unsafe = UNSAFE;
        long j3 = (long) (this.buffer[i13 + 2] & 1048575);
        switch (i7) {
            case 51:
                if (i12 == 1) {
                    unsafe.putObject(obj2, j2, Double.valueOf(Wja3o2vx62.decodeDouble(bArr, i)));
                    int i14 = i9 + 8;
                    unsafe.putInt(obj2, j3, i11);
                    return i14;
                }
                break;
            case 52:
                if (i12 == 5) {
                    unsafe.putObject(obj2, j2, Float.valueOf(Wja3o2vx62.decodeFloat(bArr, i)));
                    int i15 = i9 + 4;
                    unsafe.putInt(obj2, j3, i11);
                    return i15;
                }
                break;
            case 53:
            case 54:
                if (i12 == 0) {
                    int decodeVarint64 = Wja3o2vx62.decodeVarint64(bArr2, i9, cwbn6pumkk2);
                    unsafe.putObject(obj2, j2, Long.valueOf(cwbn6pumkk2.long1));
                    unsafe.putInt(obj2, j3, i11);
                    return decodeVarint64;
                }
                break;
            case 55:
            case 62:
                if (i12 == 0) {
                    int decodeVarint32 = Wja3o2vx62.decodeVarint32(bArr2, i9, cwbn6pumkk2);
                    unsafe.putObject(obj2, j2, Integer.valueOf(cwbn6pumkk2.int1));
                    unsafe.putInt(obj2, j3, i11);
                    return decodeVarint32;
                }
                break;
            case 56:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
                if (i12 == 1) {
                    unsafe.putObject(obj2, j2, Long.valueOf(Wja3o2vx62.decodeFixed64(bArr, i)));
                    int i16 = i9 + 8;
                    unsafe.putInt(obj2, j3, i11);
                    return i16;
                }
                break;
            case 57:
            case 64:
                if (i12 == 5) {
                    unsafe.putObject(obj2, j2, Integer.valueOf(Wja3o2vx62.decodeFixed32(bArr, i)));
                    int i17 = i9 + 4;
                    unsafe.putInt(obj2, j3, i11);
                    return i17;
                }
                break;
            case 58:
                if (i12 == 0) {
                    int decodeVarint642 = Wja3o2vx62.decodeVarint64(bArr2, i9, cwbn6pumkk2);
                    unsafe.putObject(obj2, j2, Boolean.valueOf(cwbn6pumkk2.long1 != 0));
                    unsafe.putInt(obj2, j3, i11);
                    return decodeVarint642;
                }
                break;
            case R.styleable.AppCompatTheme_dialogCornerRadius:
                if (i12 == 2) {
                    int decodeVarint322 = Wja3o2vx62.decodeVarint32(bArr2, i9, cwbn6pumkk2);
                    int i18 = cwbn6pumkk2.int1;
                    if (i18 == 0) {
                        unsafe.putObject(obj2, j2, "");
                    } else if ((i6 & ENFORCE_UTF8_MASK) == 0 || C5726Ooooo00.isValidUtf8(bArr2, decodeVarint322, decodeVarint322 + i18)) {
                        unsafe.putObject(obj2, j2, new String(bArr2, decodeVarint322, i18, C5706OooOooo.UTF_8));
                        decodeVarint322 += i18;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putInt(obj2, j3, i11);
                    return decodeVarint322;
                }
                break;
            case 60:
                if (i12 == 2) {
                    Object mutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(obj2, i11, i13);
                    int mergeMessageField = Wja3o2vx62.mergeMessageField(mutableOneofMessageFieldForMerge, getMessageFieldSchema(i13), bArr, i, i2, cwbn6pumkk);
                    storeOneofMessageField(obj2, i11, i13, mutableOneofMessageFieldForMerge);
                    return mergeMessageField;
                }
                break;
            case R.styleable.AppCompatTheme_dialogTheme:
                if (i12 == 2) {
                    int decodeBytes = Wja3o2vx62.decodeBytes(bArr2, i9, cwbn6pumkk2);
                    unsafe.putObject(obj2, j2, cwbn6pumkk2.object1);
                    unsafe.putInt(obj2, j3, i11);
                    return decodeBytes;
                }
                break;
            case R.styleable.AppCompatTheme_dividerVertical:
                if (i12 == 0) {
                    int decodeVarint323 = Wja3o2vx62.decodeVarint32(bArr2, i9, cwbn6pumkk2);
                    int i19 = cwbn6pumkk2.int1;
                    C6142OoooO0 enumFieldVerifier = getEnumFieldVerifier(i13);
                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i19)) {
                        unsafe.putObject(obj2, j2, Integer.valueOf(i19));
                        unsafe.putInt(obj2, j3, i11);
                    } else {
                        getMutableUnknownFields(obj).storeField(i10, Long.valueOf((long) i19));
                    }
                    return decodeVarint323;
                }
                break;
            case R.styleable.AppCompatTheme_editTextBackground:
                if (i12 == 0) {
                    int decodeVarint324 = Wja3o2vx62.decodeVarint32(bArr2, i9, cwbn6pumkk2);
                    unsafe.putObject(obj2, j2, Integer.valueOf(OyIbF7L6XB.decodeZigZag32(cwbn6pumkk2.int1)));
                    unsafe.putInt(obj2, j3, i11);
                    return decodeVarint324;
                }
                break;
            case R.styleable.AppCompatTheme_editTextColor:
                if (i12 == 0) {
                    int decodeVarint643 = Wja3o2vx62.decodeVarint64(bArr2, i9, cwbn6pumkk2);
                    unsafe.putObject(obj2, j2, Long.valueOf(OyIbF7L6XB.decodeZigZag64(cwbn6pumkk2.long1)));
                    unsafe.putInt(obj2, j3, i11);
                    return decodeVarint643;
                }
                break;
            case R.styleable.AppCompatTheme_editTextStyle:
                if (i12 == 3) {
                    Object mutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(obj2, i11, i13);
                    int mergeGroupField = Wja3o2vx62.mergeGroupField(mutableOneofMessageFieldForMerge2, getMessageFieldSchema(i13), bArr, i, i2, (i10 & -8) | 4, cwbn6pumkk);
                    storeOneofMessageField(obj2, i11, i13, mutableOneofMessageFieldForMerge2);
                    return mergeGroupField;
                }
                break;
        }
        return i9;
    }

    private int parseRepeatedField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        int i8;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i9 = i;
        int i10 = i5;
        int i11 = i6;
        long j3 = j2;
        C6162cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        Unsafe unsafe = UNSAFE;
        C6147OoooOOo ooooOOo = (C6147OoooOOo) unsafe.getObject(obj, j3);
        if (!ooooOOo.isModifiable()) {
            int size = ooooOOo.size();
            ooooOOo = ooooOOo.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j3, ooooOOo);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedDoubleList(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 1) {
                    return Wja3o2vx62.decodeDoubleList(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 19:
            case 36:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedFloatList(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 5) {
                    return Wja3o2vx62.decodeFloatList(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedVarint64List(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 0) {
                    return Wja3o2vx62.decodeVarint64List(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedVarint32List(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 0) {
                    return Wja3o2vx62.decodeVarint32List(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedFixed64List(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 1) {
                    return Wja3o2vx62.decodeFixed64List(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedFixed32List(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 5) {
                    return Wja3o2vx62.decodeFixed32List(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 25:
            case 42:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedBoolList(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 0) {
                    return Wja3o2vx62.decodeBoolList(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 26:
                if (i10 == 2) {
                    return (j & 536870912) == 0 ? Wja3o2vx62.decodeStringList(i3, bArr, i, i2, ooooOOo, cwbn6pumkk) : Wja3o2vx62.decodeStringListRequireUtf8(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 27:
                if (i10 == 2) {
                    return Wja3o2vx62.decodeMessageList(getMessageFieldSchema(i11), i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 28:
                if (i10 == 2) {
                    return Wja3o2vx62.decodeBytesList(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 30:
            case 44:
                if (i10 == 2) {
                    i8 = Wja3o2vx62.decodePackedVarint32List(bArr, i9, ooooOOo, cwbn6pumkk2);
                } else if (i10 == 0) {
                    i8 = Wja3o2vx62.decodeVarint32List(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                C6182o0000oo.filterUnknownEnumList(obj, i4, (List<Integer>) ooooOOo, getEnumFieldVerifier(i11), null, this.unknownFieldSchema);
                return i8;
            case 33:
            case 47:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedSInt32List(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 0) {
                    return Wja3o2vx62.decodeSInt32List(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 34:
            case 48:
                if (i10 == 2) {
                    return Wja3o2vx62.decodePackedSInt64List(bArr, i9, ooooOOo, cwbn6pumkk2);
                }
                if (i10 == 0) {
                    return Wja3o2vx62.decodeSInt64List(i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
            case 49:
                if (i10 == 3) {
                    return Wja3o2vx62.decodeGroupList(getMessageFieldSchema(i11), i3, bArr, i, i2, ooooOOo, cwbn6pumkk);
                }
                break;
        }
        return i9;
    }

    private int positionForFieldNumber(int i) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, 0);
    }

    private int presenceMaskAndOffsetAt(int i) {
        return this.buffer[i + 2];
    }

    private <E> void readGroupList(Object obj, long j, C6168o00000oo o00000oo, o0000 o0000, OooOo oooOo) throws IOException {
        ((OooO0O0) o00000oo).readGroupList(this.listFieldSchema.mutableListAt(obj, j), o0000, oooOo);
    }

    private <E> void readMessageList(Object obj, int i, C6168o00000oo o00000oo, o0000 o0000, OooOo oooOo) throws IOException {
        OooO0O0 oooO0O0 = (OooO0O0) o00000oo;
        oooO0O0.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i)), o0000, oooOo);
    }

    private void readString(Object obj, int i, C6168o00000oo o00000oo) throws IOException {
        if (isEnforceUtf8(i)) {
            C5722OoooOOo.putObject(obj, offset(i), (Object) ((OooO0O0) o00000oo).readStringRequireUtf8());
        } else if (this.lite) {
            C5722OoooOOo.putObject(obj, offset(i), (Object) ((OooO0O0) o00000oo).readString());
        } else {
            C5722OoooOOo.putObject(obj, offset(i), (Object) ((OooO0O0) o00000oo).readBytes());
        }
    }

    private void readStringList(Object obj, int i, C6168o00000oo o00000oo) throws IOException {
        if (isEnforceUtf8(i)) {
            ((OooO0O0) o00000oo).readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i)));
            return;
        }
        ((OooO0O0) o00000oo).readStringList(this.listFieldSchema.mutableListAt(obj, offset(i)));
    }

    private static Field reflectField(Class<?> cls, String str) {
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

    private void setFieldPresent(Object obj, int i) {
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = (long) (1048575 & presenceMaskAndOffsetAt);
        if (j != 1048575) {
            C5722OoooOOo.putInt(obj, j, (1 << (presenceMaskAndOffsetAt >>> 20)) | C5722OoooOOo.getInt(obj, j));
        }
    }

    private void setOneofPresent(Object obj, int i, int i2) {
        C5722OoooOOo.putInt(obj, (long) (presenceMaskAndOffsetAt(i2) & 1048575), i);
    }

    private int slowPositionForFieldNumber(int i, int i2) {
        int length = (this.buffer.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int numberAt = numberAt(i4);
            if (i == numberAt) {
                return i4;
            }
            if (i < numberAt) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void storeFieldData(oOOO0O0O.o0o00oo0.C6131OooOooo r8, int[] r9, int r10, java.lang.Object[] r11) {
        /*
            oOOO0O0O.o0o00oo0.o00000O0 r0 = r8.getOneof()
            r1 = 0
            if (r0 == 0) goto L_0x0025
            com.google.protobuf.FieldType r2 = r8.getType()
            int r2 = r2.id()
            int r2 = r2 + 51
            java.lang.reflect.Field r3 = r0.getValueField()
            long r3 = com.google.protobuf.C5722OoooOOo.objectFieldOffset(r3)
            int r3 = (int) r3
            java.lang.reflect.Field r0 = r0.getCaseField()
            long r4 = com.google.protobuf.C5722OoooOOo.objectFieldOffset(r0)
        L_0x0022:
            int r0 = (int) r4
            r4 = r1
            goto L_0x006c
        L_0x0025:
            com.google.protobuf.FieldType r0 = r8.getType()
            java.lang.reflect.Field r2 = r8.getField()
            long r2 = com.google.protobuf.C5722OoooOOo.objectFieldOffset(r2)
            int r3 = (int) r2
            int r2 = r0.id()
            boolean r4 = r0.isList()
            if (r4 != 0) goto L_0x005a
            boolean r0 = r0.isMap()
            if (r0 != 0) goto L_0x005a
            java.lang.reflect.Field r0 = r8.getPresenceField()
            if (r0 != 0) goto L_0x004c
            r0 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0051
        L_0x004c:
            long r4 = com.google.protobuf.C5722OoooOOo.objectFieldOffset(r0)
            int r0 = (int) r4
        L_0x0051:
            int r4 = r8.getPresenceMask()
            int r4 = java.lang.Integer.numberOfTrailingZeros(r4)
            goto L_0x006c
        L_0x005a:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            if (r0 != 0) goto L_0x0063
            r0 = r1
            r4 = r0
            goto L_0x006c
        L_0x0063:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            long r4 = com.google.protobuf.C5722OoooOOo.objectFieldOffset(r0)
            goto L_0x0022
        L_0x006c:
            int r5 = r8.getFieldNumber()
            r9[r10] = r5
            int r5 = r10 + 1
            boolean r6 = r8.isEnforceUtf8()
            if (r6 == 0) goto L_0x007d
            r6 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x007e
        L_0x007d:
            r6 = r1
        L_0x007e:
            boolean r7 = r8.isRequired()
            if (r7 == 0) goto L_0x0086
            r1 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x0086:
            r1 = r1 | r6
            int r2 = r2 << 20
            r1 = r1 | r2
            r1 = r1 | r3
            r9[r5] = r1
            int r1 = r10 + 2
            int r2 = r4 << 20
            r0 = r0 | r2
            r9[r1] = r0
            java.lang.Class r9 = r8.getMessageFieldClass()
            java.lang.Object r0 = r8.getMapDefaultEntry()
            if (r0 == 0) goto L_0x00be
            int r10 = r10 / 3
            int r10 = r10 * 2
            java.lang.Object r0 = r8.getMapDefaultEntry()
            r11[r10] = r0
            if (r9 == 0) goto L_0x00af
            int r10 = r10 + 1
            r11[r10] = r9
            goto L_0x00db
        L_0x00af:
            oOOO0O0O.o0o00oo0.OoooO0 r9 = r8.getEnumVerifier()
            if (r9 == 0) goto L_0x00db
            int r10 = r10 + 1
            oOOO0O0O.o0o00oo0.OoooO0 r8 = r8.getEnumVerifier()
            r11[r10] = r8
            goto L_0x00db
        L_0x00be:
            if (r9 == 0) goto L_0x00c9
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            r11[r10] = r9
            goto L_0x00db
        L_0x00c9:
            oOOO0O0O.o0o00oo0.OoooO0 r9 = r8.getEnumVerifier()
            if (r9 == 0) goto L_0x00db
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            oOOO0O0O.o0o00oo0.OoooO0 r8 = r8.getEnumVerifier()
            r11[r10] = r8
        L_0x00db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.storeFieldData(oOOO0O0O.o0o00oo0.OooOooo, int[], int, java.lang.Object[]):void");
    }

    private void storeMessageField(Object obj, int i, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i)), obj2);
        setFieldPresent(obj, i);
    }

    private void storeOneofMessageField(Object obj, int i, int i2, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i2)), obj2);
        setOneofPresent(obj, i, i2);
    }

    private static int type(int i) {
        return (i & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02ef, code lost:
        r19 = r4;
        r20 = r11;
        r16 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x067f, code lost:
        r15 = r15 + 3;
        r0 = r9;
        r1 = r16;
        r2 = r17;
        r11 = r20;
        r13 = 1048575;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0098, code lost:
        r20 = r11;
        r16 = r14;
     */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0691  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void writeFieldsInAscendingOrder(java.lang.Object r22, oOOO0O0O.o0o00oo0.o000O000 r23) throws java.io.IOException {
        /*
            r21 = this;
            r6 = r21
            r7 = r22
            r8 = r23
            boolean r0 = r6.hasExtensions
            if (r0 == 0) goto L_0x0022
            oOOO0O0O.o0o00oo0.OooOoO0 r0 = r6.extensionSchema
            com.google.protobuf.OooOo0o r0 = r0.getExtensions(r7)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0022
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            r10 = r0
            goto L_0x0024
        L_0x0022:
            r1 = 0
            r10 = 0
        L_0x0024:
            int[] r0 = r6.buffer
            int r11 = r0.length
            sun.misc.Unsafe r12 = UNSAFE
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r13
            r2 = 0
            r15 = 0
        L_0x002f:
            if (r15 >= r11) goto L_0x068d
            int r3 = r6.typeAndOffsetAt(r15)
            int r5 = r6.numberAt(r15)
            int r4 = type(r3)
            r9 = 17
            if (r4 > r9) goto L_0x006a
            int[] r9 = r6.buffer
            int r16 = r15 + 2
            r9 = r9[r16]
            r14 = r9 & r13
            if (r14 == r0) goto L_0x005b
            if (r14 != r13) goto L_0x0051
            r17 = r1
            r2 = 0
            goto L_0x0059
        L_0x0051:
            r17 = r1
            long r0 = (long) r14
            int r0 = r12.getInt(r7, r0)
            r2 = r0
        L_0x0059:
            r0 = r14
            goto L_0x005d
        L_0x005b:
            r17 = r1
        L_0x005d:
            int r1 = r9 >>> 20
            r9 = 1
            int r1 = r9 << r1
            r9 = r0
            r18 = r1
            r14 = r17
        L_0x0067:
            r17 = r2
            goto L_0x0072
        L_0x006a:
            r17 = r1
            r9 = r0
            r14 = r17
            r18 = 0
            goto L_0x0067
        L_0x0072:
            if (r14 == 0) goto L_0x0091
            oOOO0O0O.o0o00oo0.OooOoO0 r0 = r6.extensionSchema
            int r0 = r0.extensionNumber(r14)
            if (r0 > r5) goto L_0x0091
            oOOO0O0O.o0o00oo0.OooOoO0 r0 = r6.extensionSchema
            r0.serializeExtension(r8, r14)
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x008f
            java.lang.Object r0 = r10.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r14 = r0
            goto L_0x0072
        L_0x008f:
            r14 = 0
            goto L_0x0072
        L_0x0091:
            long r2 = offset(r3)
            switch(r4) {
                case 0: goto L_0x065d;
                case 1: goto L_0x063a;
                case 2: goto L_0x0617;
                case 3: goto L_0x05f3;
                case 4: goto L_0x05cf;
                case 5: goto L_0x05ab;
                case 6: goto L_0x0587;
                case 7: goto L_0x0563;
                case 8: goto L_0x0542;
                case 9: goto L_0x051a;
                case 10: goto L_0x04f4;
                case 11: goto L_0x04d0;
                case 12: goto L_0x04ac;
                case 13: goto L_0x0488;
                case 14: goto L_0x0464;
                case 15: goto L_0x0440;
                case 16: goto L_0x041c;
                case 17: goto L_0x03f3;
                case 18: goto L_0x03e3;
                case 19: goto L_0x03d3;
                case 20: goto L_0x03c3;
                case 21: goto L_0x03b3;
                case 22: goto L_0x03a3;
                case 23: goto L_0x0393;
                case 24: goto L_0x0383;
                case 25: goto L_0x0373;
                case 26: goto L_0x0364;
                case 27: goto L_0x0351;
                case 28: goto L_0x0342;
                case 29: goto L_0x0333;
                case 30: goto L_0x0324;
                case 31: goto L_0x0315;
                case 32: goto L_0x0306;
                case 33: goto L_0x02f7;
                case 34: goto L_0x02e1;
                case 35: goto L_0x02d1;
                case 36: goto L_0x02c1;
                case 37: goto L_0x02b1;
                case 38: goto L_0x02a1;
                case 39: goto L_0x0291;
                case 40: goto L_0x0281;
                case 41: goto L_0x0271;
                case 42: goto L_0x0261;
                case 43: goto L_0x0251;
                case 44: goto L_0x0241;
                case 45: goto L_0x0231;
                case 46: goto L_0x0221;
                case 47: goto L_0x0211;
                case 48: goto L_0x0201;
                case 49: goto L_0x01ee;
                case 50: goto L_0x01e5;
                case 51: goto L_0x01d3;
                case 52: goto L_0x01c1;
                case 53: goto L_0x01af;
                case 54: goto L_0x019d;
                case 55: goto L_0x018b;
                case 56: goto L_0x0179;
                case 57: goto L_0x0167;
                case 58: goto L_0x0155;
                case 59: goto L_0x0146;
                case 60: goto L_0x0130;
                case 61: goto L_0x011c;
                case 62: goto L_0x010a;
                case 63: goto L_0x00f9;
                case 64: goto L_0x00e8;
                case 65: goto L_0x00d7;
                case 66: goto L_0x00c6;
                case 67: goto L_0x00b5;
                case 68: goto L_0x00a0;
                default: goto L_0x0098;
            }
        L_0x0098:
            r20 = r11
            r16 = r14
            r19 = 0
            goto L_0x067f
        L_0x00a0:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            java.lang.Object r0 = r12.getObject(r7, r2)
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r15)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeGroup(r5, r0, r1)
            goto L_0x0098
        L_0x00b5:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            long r0 = oneofLongAt(r7, r2)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeSInt64(r5, r0)
            goto L_0x0098
        L_0x00c6:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            int r0 = oneofIntAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeSInt32(r5, r0)
            goto L_0x0098
        L_0x00d7:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            long r0 = oneofLongAt(r7, r2)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeSFixed64(r5, r0)
            goto L_0x0098
        L_0x00e8:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            int r0 = oneofIntAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeSFixed32(r5, r0)
            goto L_0x0098
        L_0x00f9:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            int r0 = oneofIntAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeEnum(r5, r0)
            goto L_0x0098
        L_0x010a:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            int r0 = oneofIntAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeUInt32(r5, r0)
            goto L_0x0098
        L_0x011c:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            java.lang.Object r0 = r12.getObject(r7, r2)
            com.google.protobuf.ByteString r0 = (com.google.protobuf.ByteString) r0
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeBytes(r5, r0)
            goto L_0x0098
        L_0x0130:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            java.lang.Object r0 = r12.getObject(r7, r2)
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r15)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeMessage(r5, r0, r1)
            goto L_0x0098
        L_0x0146:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            java.lang.Object r0 = r12.getObject(r7, r2)
            r6.writeString(r5, r0, r8)
            goto L_0x0098
        L_0x0155:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            boolean r0 = oneofBooleanAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeBool(r5, r0)
            goto L_0x0098
        L_0x0167:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            int r0 = oneofIntAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeFixed32(r5, r0)
            goto L_0x0098
        L_0x0179:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            long r0 = oneofLongAt(r7, r2)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeFixed64(r5, r0)
            goto L_0x0098
        L_0x018b:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            int r0 = oneofIntAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeInt32(r5, r0)
            goto L_0x0098
        L_0x019d:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            long r0 = oneofLongAt(r7, r2)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeUInt64(r5, r0)
            goto L_0x0098
        L_0x01af:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            long r0 = oneofLongAt(r7, r2)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeInt64(r5, r0)
            goto L_0x0098
        L_0x01c1:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            float r0 = oneofFloatAt(r7, r2)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeFloat(r5, r0)
            goto L_0x0098
        L_0x01d3:
            boolean r0 = r6.isOneofPresent(r7, r5, r15)
            if (r0 == 0) goto L_0x0098
            double r0 = oneofDoubleAt(r7, r2)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeDouble(r5, r0)
            goto L_0x0098
        L_0x01e5:
            java.lang.Object r0 = r12.getObject(r7, r2)
            r6.writeMapHelper(r8, r5, r0, r15)
            goto L_0x0098
        L_0x01ee:
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.o0000 r2 = r6.getMessageFieldSchema(r15)
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeGroupList(r0, r1, r8, r2)
            goto L_0x0098
        L_0x0201:
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            r4 = 1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt64List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0211:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt32List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0221:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed64List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0231:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed32List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0241:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeEnumList(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0251:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt32List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0261:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeBoolList(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0271:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed32List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0281:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed64List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x0291:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt32List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x02a1:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt64List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x02b1:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt64List(r0, r1, r8, r4)
            goto L_0x0098
        L_0x02c1:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFloatList(r0, r1, r8, r4)
            goto L_0x0098
        L_0x02d1:
            r4 = 1
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeDoubleList(r0, r1, r8, r4)
            goto L_0x0098
        L_0x02e1:
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            r4 = 0
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt64List(r0, r1, r8, r4)
        L_0x02ef:
            r19 = r4
            r20 = r11
            r16 = r14
            goto L_0x067f
        L_0x02f7:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt32List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x0306:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed64List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x0315:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed32List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x0324:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeEnumList(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x0333:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt32List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x0342:
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeBytesList(r0, r1, r8)
            goto L_0x0098
        L_0x0351:
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.o0000 r2 = r6.getMessageFieldSchema(r15)
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeMessageList(r0, r1, r8, r2)
            goto L_0x0098
        L_0x0364:
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeStringList(r0, r1, r8)
            goto L_0x0098
        L_0x0373:
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            r4 = 0
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeBoolList(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x0383:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed32List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x0393:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed64List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x03a3:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt32List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x03b3:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt64List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x03c3:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt64List(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x03d3:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFloatList(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x03e3:
            r4 = 0
            int r0 = r6.numberAt(r15)
            java.lang.Object r1 = r12.getObject(r7, r2)
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeDoubleList(r0, r1, r8, r4)
            goto L_0x02ef
        L_0x03f3:
            r4 = 0
            r0 = r21
            r1 = r22
            r16 = r14
            r13 = r2
            r2 = r15
            r3 = r9
            r19 = r4
            r4 = r17
            r20 = r11
            r11 = r5
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            java.lang.Object r0 = r12.getObject(r7, r13)
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r15)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeGroup(r11, r0, r1)
            goto L_0x067f
        L_0x041c:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            long r0 = r12.getLong(r7, r13)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeSInt64(r11, r0)
            goto L_0x067f
        L_0x0440:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            int r0 = r12.getInt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeSInt32(r11, r0)
            goto L_0x067f
        L_0x0464:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            long r0 = r12.getLong(r7, r13)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeSFixed64(r11, r0)
            goto L_0x067f
        L_0x0488:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            int r0 = r12.getInt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeSFixed32(r11, r0)
            goto L_0x067f
        L_0x04ac:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            int r0 = r12.getInt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeEnum(r11, r0)
            goto L_0x067f
        L_0x04d0:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            int r0 = r12.getInt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeUInt32(r11, r0)
            goto L_0x067f
        L_0x04f4:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            java.lang.Object r0 = r12.getObject(r7, r13)
            com.google.protobuf.ByteString r0 = (com.google.protobuf.ByteString) r0
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeBytes(r11, r0)
            goto L_0x067f
        L_0x051a:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            java.lang.Object r0 = r12.getObject(r7, r13)
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r15)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeMessage(r11, r0, r1)
            goto L_0x067f
        L_0x0542:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            java.lang.Object r0 = r12.getObject(r7, r13)
            r6.writeString(r11, r0, r8)
            goto L_0x067f
        L_0x0563:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            boolean r0 = booleanAt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeBool(r11, r0)
            goto L_0x067f
        L_0x0587:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            int r0 = r12.getInt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeFixed32(r11, r0)
            goto L_0x067f
        L_0x05ab:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            long r0 = r12.getLong(r7, r13)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeFixed64(r11, r0)
            goto L_0x067f
        L_0x05cf:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            int r0 = r12.getInt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeInt32(r11, r0)
            goto L_0x067f
        L_0x05f3:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            long r0 = r12.getLong(r7, r13)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeUInt64(r11, r0)
            goto L_0x067f
        L_0x0617:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            long r0 = r12.getLong(r7, r13)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeInt64(r11, r0)
            goto L_0x067f
        L_0x063a:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            float r0 = floatAt(r7, r13)
            r1 = r8
            com.google.protobuf.OooOO0O r1 = (com.google.protobuf.OooOO0O) r1
            r1.writeFloat(r11, r0)
            goto L_0x067f
        L_0x065d:
            r20 = r11
            r16 = r14
            r19 = 0
            r13 = r2
            r11 = r5
            r0 = r21
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r17
            r5 = r18
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x067f
            double r0 = doubleAt(r7, r13)
            r2 = r8
            com.google.protobuf.OooOO0O r2 = (com.google.protobuf.OooOO0O) r2
            r2.writeDouble(r11, r0)
        L_0x067f:
            int r15 = r15 + 3
            r0 = r9
            r1 = r16
            r2 = r17
            r11 = r20
            r13 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x002f
        L_0x068d:
            r17 = r1
        L_0x068f:
            if (r1 == 0) goto L_0x06a6
            oOOO0O0O.o0o00oo0.OooOoO0 r0 = r6.extensionSchema
            r0.serializeExtension(r8, r1)
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x06a4
            java.lang.Object r0 = r10.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r1 = r0
            goto L_0x068f
        L_0x06a4:
            r1 = 0
            goto L_0x068f
        L_0x06a6:
            com.google.protobuf.OoooO00 r0 = r6.unknownFieldSchema
            r6.writeUnknownInMessageTo(r0, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.writeFieldsInAscendingOrder(java.lang.Object, oOOO0O0O.o0o00oo0.o000O000):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:161:0x05f5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void writeFieldsInDescendingOrder(java.lang.Object r11, oOOO0O0O.o0o00oo0.o000O000 r12) throws java.io.IOException {
        /*
            r10 = this;
            com.google.protobuf.OoooO00 r0 = r10.unknownFieldSchema
            r10.writeUnknownInMessageTo(r0, r11, r12)
            boolean r0 = r10.hasExtensions
            r1 = 0
            if (r0 == 0) goto L_0x0021
            oOOO0O0O.o0o00oo0.OooOoO0 r0 = r10.extensionSchema
            com.google.protobuf.OooOo0o r0 = r0.getExtensions(r11)
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x0021
            java.util.Iterator r0 = r0.descendingIterator()
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            goto L_0x0023
        L_0x0021:
            r0 = r1
            r2 = r0
        L_0x0023:
            int[] r3 = r10.buffer
            int r3 = r3.length
            int r3 = r3 + -3
        L_0x0028:
            if (r3 < 0) goto L_0x05f3
            int r4 = r10.typeAndOffsetAt(r3)
            int r5 = r10.numberAt(r3)
        L_0x0032:
            if (r2 == 0) goto L_0x0050
            oOOO0O0O.o0o00oo0.OooOoO0 r6 = r10.extensionSchema
            int r6 = r6.extensionNumber(r2)
            if (r6 <= r5) goto L_0x0050
            oOOO0O0O.o0o00oo0.OooOoO0 r6 = r10.extensionSchema
            r6.serializeExtension(r12, r2)
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x004e
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            goto L_0x0032
        L_0x004e:
            r2 = r1
            goto L_0x0032
        L_0x0050:
            int r6 = type(r4)
            r7 = 0
            r8 = 1
            switch(r6) {
                case 0: goto L_0x05db;
                case 1: goto L_0x05c6;
                case 2: goto L_0x05b1;
                case 3: goto L_0x059c;
                case 4: goto L_0x0587;
                case 5: goto L_0x0572;
                case 6: goto L_0x055c;
                case 7: goto L_0x0546;
                case 8: goto L_0x0533;
                case 9: goto L_0x0519;
                case 10: goto L_0x0501;
                case 11: goto L_0x04eb;
                case 12: goto L_0x04d5;
                case 13: goto L_0x04bf;
                case 14: goto L_0x04a9;
                case 15: goto L_0x0493;
                case 16: goto L_0x047d;
                case 17: goto L_0x0463;
                case 18: goto L_0x0450;
                case 19: goto L_0x043d;
                case 20: goto L_0x042a;
                case 21: goto L_0x0417;
                case 22: goto L_0x0404;
                case 23: goto L_0x03f1;
                case 24: goto L_0x03de;
                case 25: goto L_0x03cb;
                case 26: goto L_0x03b8;
                case 27: goto L_0x03a1;
                case 28: goto L_0x038e;
                case 29: goto L_0x037b;
                case 30: goto L_0x0368;
                case 31: goto L_0x0355;
                case 32: goto L_0x0342;
                case 33: goto L_0x032f;
                case 34: goto L_0x031c;
                case 35: goto L_0x0309;
                case 36: goto L_0x02f6;
                case 37: goto L_0x02e3;
                case 38: goto L_0x02d0;
                case 39: goto L_0x02bd;
                case 40: goto L_0x02aa;
                case 41: goto L_0x0297;
                case 42: goto L_0x0284;
                case 43: goto L_0x0271;
                case 44: goto L_0x025e;
                case 45: goto L_0x024b;
                case 46: goto L_0x0238;
                case 47: goto L_0x0225;
                case 48: goto L_0x0212;
                case 49: goto L_0x01fb;
                case 50: goto L_0x01ee;
                case 51: goto L_0x01d8;
                case 52: goto L_0x01c2;
                case 53: goto L_0x01ac;
                case 54: goto L_0x0196;
                case 55: goto L_0x0180;
                case 56: goto L_0x016a;
                case 57: goto L_0x0154;
                case 58: goto L_0x013e;
                case 59: goto L_0x012b;
                case 60: goto L_0x0111;
                case 61: goto L_0x00f9;
                case 62: goto L_0x00e3;
                case 63: goto L_0x00cd;
                case 64: goto L_0x00b7;
                case 65: goto L_0x00a1;
                case 66: goto L_0x008b;
                case 67: goto L_0x0075;
                case 68: goto L_0x005b;
                default: goto L_0x0059;
            }
        L_0x0059:
            goto L_0x05ef
        L_0x005b:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            oOOO0O0O.o0o00oo0.o0000 r6 = r10.getMessageFieldSchema(r3)
            r7 = r12
            com.google.protobuf.OooOO0O r7 = (com.google.protobuf.OooOO0O) r7
            r7.writeGroup(r5, r4, r6)
            goto L_0x05ef
        L_0x0075:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = oneofLongAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeSInt64(r5, r6)
            goto L_0x05ef
        L_0x008b:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = oneofIntAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeSInt32(r5, r4)
            goto L_0x05ef
        L_0x00a1:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = oneofLongAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeSFixed64(r5, r6)
            goto L_0x05ef
        L_0x00b7:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = oneofIntAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeSFixed32(r5, r4)
            goto L_0x05ef
        L_0x00cd:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = oneofIntAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeEnum(r5, r4)
            goto L_0x05ef
        L_0x00e3:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = oneofIntAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeUInt32(r5, r4)
            goto L_0x05ef
        L_0x00f9:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            com.google.protobuf.ByteString r4 = (com.google.protobuf.ByteString) r4
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeBytes(r5, r4)
            goto L_0x05ef
        L_0x0111:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            oOOO0O0O.o0o00oo0.o0000 r6 = r10.getMessageFieldSchema(r3)
            r7 = r12
            com.google.protobuf.OooOO0O r7 = (com.google.protobuf.OooOO0O) r7
            r7.writeMessage(r5, r4, r6)
            goto L_0x05ef
        L_0x012b:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            r10.writeString(r5, r4, r12)
            goto L_0x05ef
        L_0x013e:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            boolean r4 = oneofBooleanAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeBool(r5, r4)
            goto L_0x05ef
        L_0x0154:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = oneofIntAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeFixed32(r5, r4)
            goto L_0x05ef
        L_0x016a:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = oneofLongAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeFixed64(r5, r6)
            goto L_0x05ef
        L_0x0180:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = oneofIntAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeInt32(r5, r4)
            goto L_0x05ef
        L_0x0196:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = oneofLongAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeUInt64(r5, r6)
            goto L_0x05ef
        L_0x01ac:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = oneofLongAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeInt64(r5, r6)
            goto L_0x05ef
        L_0x01c2:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            float r4 = oneofFloatAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeFloat(r5, r4)
            goto L_0x05ef
        L_0x01d8:
            boolean r6 = r10.isOneofPresent(r11, r5, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            double r6 = oneofDoubleAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeDouble(r5, r6)
            goto L_0x05ef
        L_0x01ee:
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            r10.writeMapHelper(r12, r5, r4, r3)
            goto L_0x05ef
        L_0x01fb:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.o0000 r6 = r10.getMessageFieldSchema(r3)
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeGroupList(r5, r4, r12, r6)
            goto L_0x05ef
        L_0x0212:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt64List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x0225:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt32List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x0238:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed64List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x024b:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed32List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x025e:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeEnumList(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x0271:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt32List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x0284:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeBoolList(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x0297:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed32List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x02aa:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed64List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x02bd:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt32List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x02d0:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt64List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x02e3:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt64List(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x02f6:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFloatList(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x0309:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeDoubleList(r5, r4, r12, r8)
            goto L_0x05ef
        L_0x031c:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt64List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x032f:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSInt32List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x0342:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed64List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x0355:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeSFixed32List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x0368:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeEnumList(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x037b:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt32List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x038e:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeBytesList(r5, r4, r12)
            goto L_0x05ef
        L_0x03a1:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.o0000 r6 = r10.getMessageFieldSchema(r3)
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeMessageList(r5, r4, r12, r6)
            goto L_0x05ef
        L_0x03b8:
            int r5 = r10.numberAt(r3)
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeStringList(r5, r4, r12)
            goto L_0x05ef
        L_0x03cb:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeBoolList(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x03de:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed32List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x03f1:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFixed64List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x0404:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt32List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x0417:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeUInt64List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x042a:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeInt64List(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x043d:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeFloatList(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x0450:
            int r5 = r10.numberAt(r3)
            long r8 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r8)
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o0o00oo0.C6182o0000oo.writeDoubleList(r5, r4, r12, r7)
            goto L_0x05ef
        L_0x0463:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            oOOO0O0O.o0o00oo0.o0000 r6 = r10.getMessageFieldSchema(r3)
            r7 = r12
            com.google.protobuf.OooOO0O r7 = (com.google.protobuf.OooOO0O) r7
            r7.writeGroup(r5, r4, r6)
            goto L_0x05ef
        L_0x047d:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = longAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeSInt64(r5, r6)
            goto L_0x05ef
        L_0x0493:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = intAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeSInt32(r5, r4)
            goto L_0x05ef
        L_0x04a9:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = longAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeSFixed64(r5, r6)
            goto L_0x05ef
        L_0x04bf:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = intAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeSFixed32(r5, r4)
            goto L_0x05ef
        L_0x04d5:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = intAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeEnum(r5, r4)
            goto L_0x05ef
        L_0x04eb:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = intAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeUInt32(r5, r4)
            goto L_0x05ef
        L_0x0501:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            com.google.protobuf.ByteString r4 = (com.google.protobuf.ByteString) r4
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeBytes(r5, r4)
            goto L_0x05ef
        L_0x0519:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            oOOO0O0O.o0o00oo0.o0000 r6 = r10.getMessageFieldSchema(r3)
            r7 = r12
            com.google.protobuf.OooOO0O r7 = (com.google.protobuf.OooOO0O) r7
            r7.writeMessage(r5, r4, r6)
            goto L_0x05ef
        L_0x0533:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            java.lang.Object r4 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r11, (long) r6)
            r10.writeString(r5, r4, r12)
            goto L_0x05ef
        L_0x0546:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            boolean r4 = booleanAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeBool(r5, r4)
            goto L_0x05ef
        L_0x055c:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = intAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeFixed32(r5, r4)
            goto L_0x05ef
        L_0x0572:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = longAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeFixed64(r5, r6)
            goto L_0x05ef
        L_0x0587:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            int r4 = intAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeInt32(r5, r4)
            goto L_0x05ef
        L_0x059c:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = longAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeUInt64(r5, r6)
            goto L_0x05ef
        L_0x05b1:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            long r6 = longAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeInt64(r5, r6)
            goto L_0x05ef
        L_0x05c6:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            float r4 = floatAt(r11, r6)
            r6 = r12
            com.google.protobuf.OooOO0O r6 = (com.google.protobuf.OooOO0O) r6
            r6.writeFloat(r5, r4)
            goto L_0x05ef
        L_0x05db:
            boolean r6 = r10.isFieldPresent(r11, r3)
            if (r6 == 0) goto L_0x05ef
            long r6 = offset(r4)
            double r6 = doubleAt(r11, r6)
            r4 = r12
            com.google.protobuf.OooOO0O r4 = (com.google.protobuf.OooOO0O) r4
            r4.writeDouble(r5, r6)
        L_0x05ef:
            int r3 = r3 + -3
            goto L_0x0028
        L_0x05f3:
            if (r2 == 0) goto L_0x060a
            oOOO0O0O.o0o00oo0.OooOoO0 r11 = r10.extensionSchema
            r11.serializeExtension(r12, r2)
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x0608
            java.lang.Object r11 = r0.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            r2 = r11
            goto L_0x05f3
        L_0x0608:
            r2 = r1
            goto L_0x05f3
        L_0x060a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.writeFieldsInDescendingOrder(java.lang.Object, oOOO0O0O.o0o00oo0.o000O000):void");
    }

    private <K, V> void writeMapHelper(o000O000 o000o000, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            OooOO0O oooOO0O = (OooOO0O) o000o000;
            oooOO0O.writeMap(i, ((C6189o0ooOoO) this.mapFieldSchema).forMapMetadata(getMapFieldDefaultEntry(i2)), ((C6189o0ooOoO) this.mapFieldSchema).forMapData(obj));
        }
    }

    private void writeString(int i, Object obj, o000O000 o000o000) throws IOException {
        if (obj instanceof String) {
            ((OooOO0O) o000o000).writeString(i, (String) obj);
            return;
        }
        ((OooOO0O) o000o000).writeBytes(i, (ByteString) obj);
    }

    private <UT, UB> void writeUnknownInMessageTo(C5718OoooO00 ooooO00, Object obj, o000O000 o000o000) throws IOException {
        ooooO00.writeTo(ooooO00.getFromMessage(obj), o000o000);
    }

    public boolean equals(Object obj, Object obj2) {
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            if (!equals(obj, obj2, i)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0351, code lost:
        r12 = r12 + r0;
        r15 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x0606, code lost:
        r11 = r11 + 3;
        r0 = r14;
        r1 = r16;
        r10 = 1048575;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b0, code lost:
        r12 = r12 + r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0108, code lost:
        r12 = r0 + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01bf, code lost:
        r12 = r12 + ((r2 + r1) + r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getSerializedSize(java.lang.Object r19) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            sun.misc.Unsafe r8 = UNSAFE
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r10
            r1 = 0
            r11 = 0
            r12 = 0
        L_0x000d:
            int[] r2 = r6.buffer
            int r2 = r2.length
            if (r11 >= r2) goto L_0x0610
            int r2 = r6.typeAndOffsetAt(r11)
            int r3 = type(r2)
            int r13 = r6.numberAt(r11)
            int[] r4 = r6.buffer
            int r5 = r11 + 2
            r4 = r4[r5]
            r5 = r4 & r10
            r14 = 17
            r15 = 1
            if (r3 > r14) goto L_0x0042
            if (r5 == r0) goto L_0x0038
            if (r5 != r10) goto L_0x0031
            r1 = 0
            goto L_0x0037
        L_0x0031:
            long r0 = (long) r5
            int r0 = r8.getInt(r7, r0)
            r1 = r0
        L_0x0037:
            r0 = r5
        L_0x0038:
            int r4 = r4 >>> 20
            int r4 = r15 << r4
            r14 = r0
            r16 = r1
            r17 = r4
            goto L_0x0047
        L_0x0042:
            r14 = r0
            r16 = r1
            r17 = 0
        L_0x0047:
            long r1 = offset(r2)
            com.google.protobuf.FieldType r0 = com.google.protobuf.FieldType.DOUBLE_LIST_PACKED
            int r0 = r0.id()
            if (r3 < r0) goto L_0x005c
            com.google.protobuf.FieldType r0 = com.google.protobuf.FieldType.SINT64_LIST_PACKED
            int r0 = r0.id()
            if (r3 > r0) goto L_0x005c
            goto L_0x005d
        L_0x005c:
            r5 = 0
        L_0x005d:
            r4 = 0
            r9 = 0
            switch(r3) {
                case 0: goto L_0x05ed;
                case 1: goto L_0x05d5;
                case 2: goto L_0x05ba;
                case 3: goto L_0x059f;
                case 4: goto L_0x0584;
                case 5: goto L_0x056e;
                case 6: goto L_0x0556;
                case 7: goto L_0x0540;
                case 8: goto L_0x0517;
                case 9: goto L_0x04f8;
                case 10: goto L_0x04db;
                case 11: goto L_0x04c0;
                case 12: goto L_0x04a5;
                case 13: goto L_0x048e;
                case 14: goto L_0x0478;
                case 15: goto L_0x045d;
                case 16: goto L_0x0442;
                case 17: goto L_0x0421;
                case 18: goto L_0x0414;
                case 19: goto L_0x0407;
                case 20: goto L_0x03fa;
                case 21: goto L_0x03ed;
                case 22: goto L_0x03e0;
                case 23: goto L_0x03d3;
                case 24: goto L_0x03c6;
                case 25: goto L_0x03ba;
                case 26: goto L_0x03ae;
                case 27: goto L_0x039e;
                case 28: goto L_0x0392;
                case 29: goto L_0x0385;
                case 30: goto L_0x0379;
                case 31: goto L_0x036d;
                case 32: goto L_0x0361;
                case 33: goto L_0x0355;
                case 34: goto L_0x0346;
                case 35: goto L_0x0328;
                case 36: goto L_0x030a;
                case 37: goto L_0x02ec;
                case 38: goto L_0x02ce;
                case 39: goto L_0x02b0;
                case 40: goto L_0x0292;
                case 41: goto L_0x0274;
                case 42: goto L_0x0256;
                case 43: goto L_0x0238;
                case 44: goto L_0x021b;
                case 45: goto L_0x01fe;
                case 46: goto L_0x01e1;
                case 47: goto L_0x01c4;
                case 48: goto L_0x01a3;
                case 49: goto L_0x0193;
                case 50: goto L_0x0181;
                case 51: goto L_0x0173;
                case 52: goto L_0x0167;
                case 53: goto L_0x0157;
                case 54: goto L_0x0147;
                case 55: goto L_0x0137;
                case 56: goto L_0x012b;
                case 57: goto L_0x011f;
                case 58: goto L_0x0113;
                case 59: goto L_0x00f4;
                case 60: goto L_0x00e1;
                case 61: goto L_0x00d0;
                case 62: goto L_0x00c1;
                case 63: goto L_0x00b2;
                case 64: goto L_0x00a5;
                case 65: goto L_0x009a;
                case 66: goto L_0x008b;
                case 67: goto L_0x007c;
                case 68: goto L_0x0064;
                default: goto L_0x0063;
            }
        L_0x0063:
            goto L_0x0079
        L_0x0064:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r1)
            oOOO0O0O.o0o00oo0.o0O0O00 r0 = (oOOO0O0O.o0o00oo0.o0O0O00) r0
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r11)
            int r0 = com.google.protobuf.OooO.computeGroupSize(r13, r0, r1)
        L_0x0078:
            int r12 = r12 + r0
        L_0x0079:
            r15 = 0
            goto L_0x0606
        L_0x007c:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            long r0 = oneofLongAt(r7, r1)
            int r0 = com.google.protobuf.OooO.computeSInt64Size(r13, r0)
            goto L_0x0078
        L_0x008b:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = oneofIntAt(r7, r1)
            int r0 = com.google.protobuf.OooO.computeSInt32Size(r13, r0)
            goto L_0x0078
        L_0x009a:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = com.google.protobuf.OooO.computeSFixed64Size(r13, r9)
            goto L_0x0078
        L_0x00a5:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            r0 = 0
            int r1 = com.google.protobuf.OooO.computeSFixed32Size(r13, r0)
        L_0x00b0:
            int r12 = r12 + r1
            goto L_0x0079
        L_0x00b2:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = oneofIntAt(r7, r1)
            int r0 = com.google.protobuf.OooO.computeEnumSize(r13, r0)
            goto L_0x0078
        L_0x00c1:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = oneofIntAt(r7, r1)
            int r0 = com.google.protobuf.OooO.computeUInt32Size(r13, r0)
            goto L_0x0078
        L_0x00d0:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r1)
            com.google.protobuf.ByteString r0 = (com.google.protobuf.ByteString) r0
            int r0 = com.google.protobuf.OooO.computeBytesSize(r13, r0)
            goto L_0x0078
        L_0x00e1:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r1)
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r11)
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeMessage(r13, r0, r1)
            goto L_0x0078
        L_0x00f4:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r1)
            boolean r1 = r0 instanceof com.google.protobuf.ByteString
            if (r1 == 0) goto L_0x010c
            com.google.protobuf.ByteString r0 = (com.google.protobuf.ByteString) r0
            int r0 = com.google.protobuf.OooO.computeBytesSize(r13, r0)
        L_0x0108:
            int r0 = r0 + r12
            r12 = r0
            goto L_0x0079
        L_0x010c:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = com.google.protobuf.OooO.computeStringSize(r13, r0)
            goto L_0x0108
        L_0x0113:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = com.google.protobuf.OooO.computeBoolSize(r13, r15)
            goto L_0x0078
        L_0x011f:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            r0 = 0
            int r1 = com.google.protobuf.OooO.computeFixed32Size(r13, r0)
            goto L_0x00b0
        L_0x012b:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = com.google.protobuf.OooO.computeFixed64Size(r13, r9)
            goto L_0x0078
        L_0x0137:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = oneofIntAt(r7, r1)
            int r0 = com.google.protobuf.OooO.computeInt32Size(r13, r0)
            goto L_0x0078
        L_0x0147:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            long r0 = oneofLongAt(r7, r1)
            int r0 = com.google.protobuf.OooO.computeUInt64Size(r13, r0)
            goto L_0x0078
        L_0x0157:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            long r0 = oneofLongAt(r7, r1)
            int r0 = com.google.protobuf.OooO.computeInt64Size(r13, r0)
            goto L_0x0078
        L_0x0167:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            int r0 = com.google.protobuf.OooO.computeFloatSize(r13, r4)
            goto L_0x0078
        L_0x0173:
            boolean r0 = r6.isOneofPresent(r7, r13, r11)
            if (r0 == 0) goto L_0x0079
            r0 = 0
            int r0 = com.google.protobuf.OooO.computeDoubleSize(r13, r0)
            goto L_0x0078
        L_0x0181:
            oOOO0O0O.o0o00oo0.o0ooOOo r0 = r6.mapFieldSchema
            java.lang.Object r1 = r8.getObject(r7, r1)
            java.lang.Object r2 = r6.getMapFieldDefaultEntry(r11)
            oOOO0O0O.o0o00oo0.o0ooOoO r0 = (oOOO0O0O.o0o00oo0.C6189o0ooOoO) r0
            int r0 = r0.getSerializedSize(r13, r1, r2)
            goto L_0x0078
        L_0x0193:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r11)
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeGroupList(r13, r0, r1)
            goto L_0x0078
        L_0x01a3:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeSInt64ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x01b7
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x01b7:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
        L_0x01bf:
            int r2 = r2 + r1
            int r2 = r2 + r0
            int r12 = r12 + r2
            goto L_0x0079
        L_0x01c4:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeSInt32ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x01d8
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x01d8:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x01e1:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed64ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x01f5
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x01f5:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x01fe:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed32ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0212
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0212:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x021b:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeEnumListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x022f
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x022f:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x0238:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeUInt32ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x024c
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x024c:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x0256:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeBoolListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x026a
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x026a:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x0274:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed32ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0288
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0288:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x0292:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed64ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x02a6
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x02a6:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x02b0:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeInt32ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x02c4
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x02c4:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x02ce:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeUInt64ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x02e2
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x02e2:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x02ec:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeInt64ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x0300
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x0300:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x030a:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed32ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x031e
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x031e:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x0328:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed64ListNoTag(r0)
            if (r0 <= 0) goto L_0x0079
            boolean r1 = r6.useCachedSizeField
            if (r1 == 0) goto L_0x033c
            long r1 = (long) r5
            r8.putInt(r7, r1, r0)
        L_0x033c:
            int r1 = com.google.protobuf.OooO.computeTagSize(r13)
            int r2 = com.google.protobuf.OooO.computeUInt32SizeNoTag(r0)
            goto L_0x01bf
        L_0x0346:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            r3 = 0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeSInt64List(r13, r0, r3)
        L_0x0351:
            int r12 = r12 + r0
            r15 = r3
            goto L_0x0606
        L_0x0355:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeSInt32List(r13, r0, r3)
            goto L_0x0351
        L_0x0361:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed64List(r13, r0, r3)
            goto L_0x0351
        L_0x036d:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed32List(r13, r0, r3)
            goto L_0x0351
        L_0x0379:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeEnumList(r13, r0, r3)
            goto L_0x0351
        L_0x0385:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeUInt32List(r13, r0, r3)
            goto L_0x0078
        L_0x0392:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeByteStringList(r13, r0)
            goto L_0x0078
        L_0x039e:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r11)
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeMessageList(r13, r0, r1)
            goto L_0x0078
        L_0x03ae:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeStringList(r13, r0)
            goto L_0x0078
        L_0x03ba:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            r3 = 0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeBoolList(r13, r0, r3)
            goto L_0x0351
        L_0x03c6:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed32List(r13, r0, r3)
            goto L_0x0351
        L_0x03d3:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed64List(r13, r0, r3)
            goto L_0x0351
        L_0x03e0:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeInt32List(r13, r0, r3)
            goto L_0x0351
        L_0x03ed:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeUInt64List(r13, r0, r3)
            goto L_0x0351
        L_0x03fa:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeInt64List(r13, r0, r3)
            goto L_0x0351
        L_0x0407:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed32List(r13, r0, r3)
            goto L_0x0351
        L_0x0414:
            r3 = 0
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeFixed64List(r13, r0, r3)
            goto L_0x0078
        L_0x0421:
            r0 = r18
            r9 = r1
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r9)
            oOOO0O0O.o0o00oo0.o0O0O00 r0 = (oOOO0O0O.o0o00oo0.o0O0O00) r0
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r11)
            int r0 = com.google.protobuf.OooO.computeGroupSize(r13, r0, r1)
            goto L_0x0078
        L_0x0442:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            long r0 = r8.getLong(r7, r9)
            int r0 = com.google.protobuf.OooO.computeSInt64Size(r13, r0)
            goto L_0x0078
        L_0x045d:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.OooO.computeSInt32Size(r13, r0)
            goto L_0x0078
        L_0x0478:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            int r0 = com.google.protobuf.OooO.computeSFixed64Size(r13, r9)
            goto L_0x0078
        L_0x048e:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            r0 = 0
            int r1 = com.google.protobuf.OooO.computeSFixed32Size(r13, r0)
            goto L_0x00b0
        L_0x04a5:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.OooO.computeEnumSize(r13, r0)
            goto L_0x0078
        L_0x04c0:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.OooO.computeUInt32Size(r13, r0)
            goto L_0x0078
        L_0x04db:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r9)
            com.google.protobuf.ByteString r0 = (com.google.protobuf.ByteString) r0
            int r0 = com.google.protobuf.OooO.computeBytesSize(r13, r0)
            goto L_0x0078
        L_0x04f8:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r9)
            oOOO0O0O.o0o00oo0.o0000 r1 = r6.getMessageFieldSchema(r11)
            int r0 = oOOO0O0O.o0o00oo0.C6182o0000oo.computeSizeMessage(r13, r0, r1)
            goto L_0x0078
        L_0x0517:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            java.lang.Object r0 = r8.getObject(r7, r9)
            boolean r1 = r0 instanceof com.google.protobuf.ByteString
            if (r1 == 0) goto L_0x0538
            com.google.protobuf.ByteString r0 = (com.google.protobuf.ByteString) r0
            int r0 = com.google.protobuf.OooO.computeBytesSize(r13, r0)
            goto L_0x0108
        L_0x0538:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = com.google.protobuf.OooO.computeStringSize(r13, r0)
            goto L_0x0108
        L_0x0540:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            int r0 = com.google.protobuf.OooO.computeBoolSize(r13, r15)
            goto L_0x0078
        L_0x0556:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0079
            r15 = 0
            int r0 = com.google.protobuf.OooO.computeFixed32Size(r13, r15)
        L_0x056b:
            int r12 = r12 + r0
            goto L_0x0606
        L_0x056e:
            r15 = 0
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0606
            int r0 = com.google.protobuf.OooO.computeFixed64Size(r13, r9)
            goto L_0x056b
        L_0x0584:
            r9 = r1
            r15 = 0
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0606
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.OooO.computeInt32Size(r13, r0)
            goto L_0x056b
        L_0x059f:
            r9 = r1
            r15 = 0
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0606
            long r0 = r8.getLong(r7, r9)
            int r0 = com.google.protobuf.OooO.computeUInt64Size(r13, r0)
            goto L_0x056b
        L_0x05ba:
            r9 = r1
            r15 = 0
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0606
            long r0 = r8.getLong(r7, r9)
            int r0 = com.google.protobuf.OooO.computeInt64Size(r13, r0)
            goto L_0x056b
        L_0x05d5:
            r15 = 0
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r9 = r4
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0606
            int r0 = com.google.protobuf.OooO.computeFloatSize(r13, r9)
            goto L_0x056b
        L_0x05ed:
            r15 = 0
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0606
            r0 = 0
            int r0 = com.google.protobuf.OooO.computeDoubleSize(r13, r0)
            goto L_0x056b
        L_0x0606:
            int r11 = r11 + 3
            r0 = r14
            r1 = r16
            r10 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000d
        L_0x0610:
            com.google.protobuf.OoooO00 r0 = r6.unknownFieldSchema
            int r0 = r6.getUnknownFieldsSerializedSize(r0, r7)
            int r12 = r12 + r0
            boolean r0 = r6.hasExtensions
            if (r0 == 0) goto L_0x0626
            oOOO0O0O.o0o00oo0.OooOoO0 r0 = r6.extensionSchema
            com.google.protobuf.OooOo0o r0 = r0.getExtensions(r7)
            int r0 = r0.getSerializedSize()
            int r12 = r12 + r0
        L_0x0626:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.getSerializedSize(java.lang.Object):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r2 = r2 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x016e, code lost:
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002e, code lost:
        r2 = r3 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x022c, code lost:
        r1 = r1 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int hashCode(java.lang.Object r9) {
        /*
            r8 = this;
            int[] r0 = r8.buffer
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r1 >= r0) goto L_0x0230
            int r3 = r8.typeAndOffsetAt(r1)
            int r4 = r8.numberAt(r1)
            long r5 = offset(r3)
            int r3 = type(r3)
            r7 = 37
            switch(r3) {
                case 0: goto L_0x021c;
                case 1: goto L_0x0210;
                case 2: goto L_0x0204;
                case 3: goto L_0x01f8;
                case 4: goto L_0x01f0;
                case 5: goto L_0x01e4;
                case 6: goto L_0x01dc;
                case 7: goto L_0x01d0;
                case 8: goto L_0x01c2;
                case 9: goto L_0x01b7;
                case 10: goto L_0x01ab;
                case 11: goto L_0x01a3;
                case 12: goto L_0x019b;
                case 13: goto L_0x0193;
                case 14: goto L_0x0187;
                case 15: goto L_0x017f;
                case 16: goto L_0x0173;
                case 17: goto L_0x0164;
                case 18: goto L_0x0158;
                case 19: goto L_0x0158;
                case 20: goto L_0x0158;
                case 21: goto L_0x0158;
                case 22: goto L_0x0158;
                case 23: goto L_0x0158;
                case 24: goto L_0x0158;
                case 25: goto L_0x0158;
                case 26: goto L_0x0158;
                case 27: goto L_0x0158;
                case 28: goto L_0x0158;
                case 29: goto L_0x0158;
                case 30: goto L_0x0158;
                case 31: goto L_0x0158;
                case 32: goto L_0x0158;
                case 33: goto L_0x0158;
                case 34: goto L_0x0158;
                case 35: goto L_0x0158;
                case 36: goto L_0x0158;
                case 37: goto L_0x0158;
                case 38: goto L_0x0158;
                case 39: goto L_0x0158;
                case 40: goto L_0x0158;
                case 41: goto L_0x0158;
                case 42: goto L_0x0158;
                case 43: goto L_0x0158;
                case 44: goto L_0x0158;
                case 45: goto L_0x0158;
                case 46: goto L_0x0158;
                case 47: goto L_0x0158;
                case 48: goto L_0x0158;
                case 49: goto L_0x0158;
                case 50: goto L_0x014c;
                case 51: goto L_0x0136;
                case 52: goto L_0x0124;
                case 53: goto L_0x0112;
                case 54: goto L_0x0100;
                case 55: goto L_0x00f2;
                case 56: goto L_0x00e0;
                case 57: goto L_0x00d2;
                case 58: goto L_0x00c0;
                case 59: goto L_0x00ac;
                case 60: goto L_0x009b;
                case 61: goto L_0x008a;
                case 62: goto L_0x007d;
                case 63: goto L_0x0070;
                case 64: goto L_0x0063;
                case 65: goto L_0x0052;
                case 66: goto L_0x0043;
                case 67: goto L_0x0032;
                case 68: goto L_0x001e;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x022c
        L_0x001e:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
        L_0x002e:
            int r3 = r3 + r2
            r2 = r3
            goto L_0x022c
        L_0x0032:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            long r3 = oneofLongAt(r9, r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x0043:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            int r3 = oneofIntAt(r9, r5)
        L_0x004f:
            int r2 = r2 + r3
            goto L_0x022c
        L_0x0052:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            long r3 = oneofLongAt(r9, r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x0063:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            int r3 = oneofIntAt(r9, r5)
            goto L_0x004f
        L_0x0070:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            int r3 = oneofIntAt(r9, r5)
            goto L_0x004f
        L_0x007d:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            int r3 = oneofIntAt(r9, r5)
            goto L_0x004f
        L_0x008a:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            int r3 = r3.hashCode()
            goto L_0x002e
        L_0x009b:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
            goto L_0x002e
        L_0x00ac:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x002e
        L_0x00c0:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            boolean r3 = oneofBooleanAt(r9, r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashBoolean(r3)
            goto L_0x002e
        L_0x00d2:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            int r3 = oneofIntAt(r9, r5)
            goto L_0x004f
        L_0x00e0:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            long r3 = oneofLongAt(r9, r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x00f2:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            int r3 = oneofIntAt(r9, r5)
            goto L_0x004f
        L_0x0100:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            long r3 = oneofLongAt(r9, r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x0112:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            long r3 = oneofLongAt(r9, r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x0124:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            float r3 = oneofFloatAt(r9, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x002e
        L_0x0136:
            boolean r3 = r8.isOneofPresent(r9, r4, r1)
            if (r3 == 0) goto L_0x022c
            int r2 = r2 * 53
            double r3 = oneofDoubleAt(r9, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x014c:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            int r3 = r3.hashCode()
            goto L_0x002e
        L_0x0158:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            int r3 = r3.hashCode()
            goto L_0x002e
        L_0x0164:
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            if (r3 == 0) goto L_0x016e
            int r7 = r3.hashCode()
        L_0x016e:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x022c
        L_0x0173:
            int r2 = r2 * 53
            long r3 = com.google.protobuf.C5722OoooOOo.getLong((java.lang.Object) r9, (long) r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x017f:
            int r2 = r2 * 53
            int r3 = com.google.protobuf.C5722OoooOOo.getInt((java.lang.Object) r9, (long) r5)
            goto L_0x002e
        L_0x0187:
            int r2 = r2 * 53
            long r3 = com.google.protobuf.C5722OoooOOo.getLong((java.lang.Object) r9, (long) r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x0193:
            int r2 = r2 * 53
            int r3 = com.google.protobuf.C5722OoooOOo.getInt((java.lang.Object) r9, (long) r5)
            goto L_0x002e
        L_0x019b:
            int r2 = r2 * 53
            int r3 = com.google.protobuf.C5722OoooOOo.getInt((java.lang.Object) r9, (long) r5)
            goto L_0x002e
        L_0x01a3:
            int r2 = r2 * 53
            int r3 = com.google.protobuf.C5722OoooOOo.getInt((java.lang.Object) r9, (long) r5)
            goto L_0x002e
        L_0x01ab:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            int r3 = r3.hashCode()
            goto L_0x002e
        L_0x01b7:
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            if (r3 == 0) goto L_0x016e
            int r7 = r3.hashCode()
            goto L_0x016e
        L_0x01c2:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.protobuf.C5722OoooOOo.getObject((java.lang.Object) r9, (long) r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x002e
        L_0x01d0:
            int r2 = r2 * 53
            boolean r3 = com.google.protobuf.C5722OoooOOo.getBoolean((java.lang.Object) r9, (long) r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashBoolean(r3)
            goto L_0x002e
        L_0x01dc:
            int r2 = r2 * 53
            int r3 = com.google.protobuf.C5722OoooOOo.getInt((java.lang.Object) r9, (long) r5)
            goto L_0x002e
        L_0x01e4:
            int r2 = r2 * 53
            long r3 = com.google.protobuf.C5722OoooOOo.getLong((java.lang.Object) r9, (long) r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x01f0:
            int r2 = r2 * 53
            int r3 = com.google.protobuf.C5722OoooOOo.getInt((java.lang.Object) r9, (long) r5)
            goto L_0x002e
        L_0x01f8:
            int r2 = r2 * 53
            long r3 = com.google.protobuf.C5722OoooOOo.getLong((java.lang.Object) r9, (long) r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x0204:
            int r2 = r2 * 53
            long r3 = com.google.protobuf.C5722OoooOOo.getLong((java.lang.Object) r9, (long) r5)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x0210:
            int r2 = r2 * 53
            float r3 = com.google.protobuf.C5722OoooOOo.getFloat((java.lang.Object) r9, (long) r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x002e
        L_0x021c:
            int r2 = r2 * 53
            double r3 = com.google.protobuf.C5722OoooOOo.getDouble((java.lang.Object) r9, (long) r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r3 = com.google.protobuf.C5706OooOooo.hashLong(r3)
            goto L_0x002e
        L_0x022c:
            int r1 = r1 + 3
            goto L_0x0005
        L_0x0230:
            int r2 = r2 * 53
            com.google.protobuf.OoooO00 r0 = r8.unknownFieldSchema
            java.lang.Object r0 = r0.getFromMessage(r9)
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            boolean r1 = r8.hasExtensions
            if (r1 == 0) goto L_0x024e
            int r0 = r0 * 53
            oOOO0O0O.o0o00oo0.OooOoO0 r1 = r8.extensionSchema
            com.google.protobuf.OooOo0o r9 = r1.getExtensions(r9)
            int r9 = r9.hashCode()
            int r0 = r0 + r9
        L_0x024e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.hashCode(java.lang.Object):int");
    }

    public final boolean isInitialized(Object obj) {
        int i;
        int i2;
        Object obj2 = obj;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.checkInitializedCount) {
            int i6 = this.intArray[i5];
            int numberAt = numberAt(i6);
            int typeAndOffsetAt = typeAndOffsetAt(i6);
            int i7 = this.buffer[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i4 = UNSAFE.getInt(obj2, (long) i8);
                }
                i = i4;
                i2 = i8;
            } else {
                i2 = i3;
                i = i4;
            }
            if (isRequired(typeAndOffsetAt) && !isFieldPresent(obj, i6, i2, i, i9)) {
                return false;
            }
            int type = type(typeAndOffsetAt);
            if (type != 9 && type != 17) {
                if (type != 27) {
                    if (type == 60 || type == 68) {
                        if (isOneofPresent(obj2, numberAt, i6) && !isInitialized(obj2, typeAndOffsetAt, getMessageFieldSchema(i6))) {
                            return false;
                        }
                    } else if (type != 49) {
                        if (type == 50 && !isMapInitialized(obj2, typeAndOffsetAt, i6)) {
                            return false;
                        }
                    }
                }
                if (!isListInitialized(obj2, typeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (isFieldPresent(obj, i6, i2, i, i9) && !isInitialized(obj2, typeAndOffsetAt, getMessageFieldSchema(i6))) {
                return false;
            }
            i5++;
            i3 = i2;
            i4 = i;
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(obj2).isInitialized();
    }

    public void makeImmutable(Object obj) {
        if (isMutable(obj)) {
            if (obj instanceof C5705OooOooO) {
                C5705OooOooO oooOooO = (C5705OooOooO) obj;
                oooOooO.clearMemoizedSerializedSize();
                oooOooO.clearMemoizedHashCode();
                oooOooO.markImmutable();
            }
            int length = this.buffer.length;
            for (int i = 0; i < length; i += 3) {
                int typeAndOffsetAt = typeAndOffsetAt(i);
                long offset = offset(typeAndOffsetAt);
                int type = type(typeAndOffsetAt);
                if (type != 9) {
                    if (type == 60 || type == 68) {
                        if (isOneofPresent(obj, numberAt(i), i)) {
                            getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(obj, offset));
                        }
                    } else {
                        switch (type) {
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
                                this.listFieldSchema.makeImmutableListAt(obj, offset);
                                continue;
                            case 50:
                                Unsafe unsafe = UNSAFE;
                                Object object = unsafe.getObject(obj, offset);
                                if (object != null) {
                                    unsafe.putObject(obj, offset, ((C6189o0ooOoO) this.mapFieldSchema).toImmutable(object));
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    }
                }
                if (isFieldPresent(obj, i)) {
                    getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(obj, offset));
                }
            }
            this.unknownFieldSchema.makeImmutable(obj);
            if (this.hasExtensions) {
                this.extensionSchema.makeImmutable(obj);
            }
        }
    }

    public void mergeFrom(Object obj, Object obj2) {
        checkMutable(obj);
        obj2.getClass();
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(obj, obj2, i);
        }
        C6182o0000oo.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            C6182o0000oo.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    public Object newInstance() {
        return ((o000000O) this.newInstanceSchema).newInstance(this.defaultInstance);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.google.protobuf.OoooO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v29, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0336, code lost:
        if (r0 != r15) goto L_0x0338;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0352, code lost:
        r8 = r32;
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0382, code lost:
        if (r0 != r15) goto L_0x0338;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x03a3, code lost:
        if (r0 != r15) goto L_0x0338;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00d4, code lost:
        r3 = r13;
        r6 = r22;
        r1 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0108, code lost:
        r5 = r12 | r17;
        r11 = r32;
        r2 = r6;
        r12 = r7;
        r0 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x012a, code lost:
        r5 = r12 | r17;
        r11 = r32;
        r2 = r6;
        r12 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x020b, code lost:
        r0 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0296, code lost:
        r8 = r32;
        r2 = r3;
        r20 = r6;
        r26 = r10;
        r19 = r12;
        r9 = r13;
        r17 = r18;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int parseMessage(java.lang.Object r28, byte[] r29, int r30, int r31, int r32, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r33) throws java.io.IOException {
        /*
            r27 = this;
            r15 = r27
            r14 = r28
            r12 = r29
            r13 = r31
            r11 = r32
            r9 = r33
            checkMutable(r28)
            sun.misc.Unsafe r10 = UNSAFE
            r16 = 0
            r0 = r30
            r2 = r16
            r3 = r2
            r5 = r3
            r1 = -1
            r6 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001d:
            if (r0 >= r13) goto L_0x03fd
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x002e
            int r0 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r0, r12, r3, r9)
            int r3 = r9.int1
            r4 = r3
            r3 = r0
            goto L_0x002f
        L_0x002e:
            r4 = r0
        L_0x002f:
            int r0 = r4 >>> 3
            r8 = r4 & 7
            r7 = 3
            if (r0 <= r1) goto L_0x003e
            int r2 = r2 / r7
            int r1 = r15.positionForFieldNumber(r0, r2)
        L_0x003b:
            r2 = r1
            r1 = -1
            goto L_0x0043
        L_0x003e:
            int r1 = r15.positionForFieldNumber(r0)
            goto L_0x003b
        L_0x0043:
            if (r2 != r1) goto L_0x0056
            r23 = r0
            r17 = r1
            r2 = r3
            r9 = r4
            r19 = r5
            r22 = r6
            r26 = r10
            r8 = r11
            r20 = r16
            goto L_0x03a6
        L_0x0056:
            int[] r1 = r15.buffer
            int r19 = r2 + 1
            r1 = r1[r19]
            int r7 = type(r1)
            long r11 = offset(r1)
            r19 = r4
            r4 = 17
            r20 = r11
            if (r7 > r4) goto L_0x02a4
            int[] r4 = r15.buffer
            int r12 = r2 + 2
            r4 = r4[r12]
            int r12 = r4 >>> 20
            r11 = 1
            int r12 = r11 << r12
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r11
            r17 = r12
            if (r4 == r6) goto L_0x0096
            if (r6 == r11) goto L_0x0088
            long r11 = (long) r6
            r10.putInt(r14, r11, r5)
            r11 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0088:
            if (r4 != r11) goto L_0x008d
            r5 = r16
            goto L_0x0092
        L_0x008d:
            long r5 = (long) r4
            int r5 = r10.getInt(r14, r5)
        L_0x0092:
            r22 = r4
            r12 = r5
            goto L_0x0099
        L_0x0096:
            r12 = r5
            r22 = r6
        L_0x0099:
            r4 = 5
            switch(r7) {
                case 0: goto L_0x027d;
                case 1: goto L_0x0268;
                case 2: goto L_0x0248;
                case 3: goto L_0x0248;
                case 4: goto L_0x0230;
                case 5: goto L_0x020f;
                case 6: goto L_0x01f7;
                case 7: goto L_0x01d5;
                case 8: goto L_0x01b1;
                case 9: goto L_0x018d;
                case 10: goto L_0x0175;
                case 11: goto L_0x0230;
                case 12: goto L_0x0131;
                case 13: goto L_0x01f7;
                case 14: goto L_0x020f;
                case 15: goto L_0x0110;
                case 16: goto L_0x00e8;
                case 17: goto L_0x00a8;
                default: goto L_0x009d;
            }
        L_0x009d:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r18 = -1
            goto L_0x0296
        L_0x00a8:
            r1 = 3
            if (r8 != r1) goto L_0x00dd
            java.lang.Object r7 = r15.mutableMessageFieldForMerge(r14, r2)
            int r1 = r0 << 3
            r5 = r1 | 4
            oOOO0O0O.o0o00oo0.o0000 r1 = r15.getMessageFieldSchema(r2)
            r23 = r0
            r0 = r7
            r18 = -1
            r8 = r2
            r2 = r29
            r6 = r19
            r4 = r31
            r13 = r6
            r6 = r33
            int r0 = com.google.protobuf.Wja3o2vx62.mergeGroupField(r0, r1, r2, r3, r4, r5, r6)
            r15.storeMessageField(r14, r8, r7)
            r5 = r12 | r17
            r12 = r29
            r11 = r32
            r2 = r8
        L_0x00d4:
            r3 = r13
            r6 = r22
            r1 = r23
        L_0x00d9:
            r13 = r31
            goto L_0x001d
        L_0x00dd:
            r23 = r0
            r13 = r19
            r18 = -1
            r7 = r29
            r6 = r2
            goto L_0x0296
        L_0x00e8:
            r23 = r0
            r6 = r2
            r13 = r19
            r18 = -1
            r7 = r29
            if (r8 != 0) goto L_0x0296
            r4 = r20
            int r8 = com.google.protobuf.Wja3o2vx62.decodeVarint64(r7, r3, r9)
            long r0 = r9.long1
            long r19 = com.google.protobuf.OyIbF7L6XB.decodeZigZag64(r0)
            r0 = r10
            r1 = r28
            r2 = r4
            r4 = r19
            r0.putLong(r1, r2, r4)
        L_0x0108:
            r5 = r12 | r17
            r11 = r32
            r2 = r6
            r12 = r7
            r0 = r8
            goto L_0x00d4
        L_0x0110:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r4 = r20
            r18 = -1
            if (r8 != 0) goto L_0x0296
            int r0 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r7, r3, r9)
            int r1 = r9.int1
            int r1 = com.google.protobuf.OyIbF7L6XB.decodeZigZag32(r1)
            r10.putInt(r14, r4, r1)
        L_0x012a:
            r5 = r12 | r17
            r11 = r32
            r2 = r6
            r12 = r7
            goto L_0x00d4
        L_0x0131:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r4 = r20
            r18 = -1
            if (r8 != 0) goto L_0x0296
            int r0 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r7, r3, r9)
            int r2 = r9.int1
            oOOO0O0O.o0o00oo0.OoooO0 r3 = r15.getEnumFieldVerifier(r6)
            boolean r1 = isLegacyEnumIsClosed(r1)
            if (r1 == 0) goto L_0x0171
            if (r3 == 0) goto L_0x0171
            boolean r1 = r3.isInRange(r2)
            if (r1 == 0) goto L_0x0157
            goto L_0x0171
        L_0x0157:
            com.google.protobuf.OoooO0 r1 = getMutableUnknownFields(r28)
            long r2 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.storeField(r13, r2)
            r11 = r32
            r2 = r6
            r5 = r12
            r3 = r13
            r6 = r22
            r1 = r23
            r13 = r31
            r12 = r7
            goto L_0x001d
        L_0x0171:
            r10.putInt(r14, r4, r2)
            goto L_0x012a
        L_0x0175:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r4 = r20
            r0 = 2
            r18 = -1
            if (r8 != r0) goto L_0x0296
            int r0 = com.google.protobuf.Wja3o2vx62.decodeBytes(r7, r3, r9)
            java.lang.Object r1 = r9.object1
            r10.putObject(r14, r4, r1)
            goto L_0x012a
        L_0x018d:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r0 = 2
            r18 = -1
            if (r8 != r0) goto L_0x0296
            java.lang.Object r8 = r15.mutableMessageFieldForMerge(r14, r6)
            oOOO0O0O.o0o00oo0.o0000 r1 = r15.getMessageFieldSchema(r6)
            r0 = r8
            r2 = r29
            r4 = r31
            r5 = r33
            int r0 = com.google.protobuf.Wja3o2vx62.mergeMessageField(r0, r1, r2, r3, r4, r5)
            r15.storeMessageField(r14, r6, r8)
            goto L_0x012a
        L_0x01b1:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r4 = r20
            r0 = 2
            r18 = -1
            if (r8 != r0) goto L_0x0296
            boolean r0 = isEnforceUtf8(r1)
            if (r0 == 0) goto L_0x01ca
            int r0 = com.google.protobuf.Wja3o2vx62.decodeStringRequireUtf8(r7, r3, r9)
            goto L_0x01ce
        L_0x01ca:
            int r0 = com.google.protobuf.Wja3o2vx62.decodeString(r7, r3, r9)
        L_0x01ce:
            java.lang.Object r1 = r9.object1
            r10.putObject(r14, r4, r1)
            goto L_0x012a
        L_0x01d5:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r4 = r20
            r18 = -1
            if (r8 != 0) goto L_0x0296
            int r0 = com.google.protobuf.Wja3o2vx62.decodeVarint64(r7, r3, r9)
            long r1 = r9.long1
            r19 = 0
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r1 == 0) goto L_0x01f0
            r1 = 1
            goto L_0x01f2
        L_0x01f0:
            r1 = r16
        L_0x01f2:
            com.google.protobuf.C5722OoooOOo.putBoolean((java.lang.Object) r14, (long) r4, (boolean) r1)
            goto L_0x012a
        L_0x01f7:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r1 = r20
            r18 = -1
            if (r8 != r4) goto L_0x0296
            int r0 = com.google.protobuf.Wja3o2vx62.decodeFixed32(r7, r3)
            r10.putInt(r14, r1, r0)
        L_0x020b:
            int r0 = r3 + 4
            goto L_0x012a
        L_0x020f:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r1 = r20
            r0 = 1
            r18 = -1
            if (r8 != r0) goto L_0x0296
            long r4 = com.google.protobuf.Wja3o2vx62.decodeFixed64(r7, r3)
            r0 = r10
            r20 = r1
            r1 = r28
            r8 = r3
            r2 = r20
            r0.putLong(r1, r2, r4)
            int r0 = r8 + 8
            goto L_0x012a
        L_0x0230:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r18 = -1
            if (r8 != 0) goto L_0x0296
            int r0 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r7, r3, r9)
            int r1 = r9.int1
            r4 = r20
            r10.putInt(r14, r4, r1)
            goto L_0x012a
        L_0x0248:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r4 = r20
            r18 = -1
            if (r8 != 0) goto L_0x0296
            int r8 = com.google.protobuf.Wja3o2vx62.decodeVarint64(r7, r3, r9)
            long r2 = r9.long1
            r0 = r10
            r1 = r28
            r19 = r2
            r2 = r4
            r4 = r19
            r0.putLong(r1, r2, r4)
            goto L_0x0108
        L_0x0268:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r0 = r20
            r18 = -1
            if (r8 != r4) goto L_0x0296
            float r2 = com.google.protobuf.Wja3o2vx62.decodeFloat(r7, r3)
            com.google.protobuf.C5722OoooOOo.putFloat((java.lang.Object) r14, (long) r0, (float) r2)
            goto L_0x020b
        L_0x027d:
            r7 = r29
            r23 = r0
            r6 = r2
            r13 = r19
            r0 = r20
            r2 = 1
            r18 = -1
            if (r8 != r2) goto L_0x0296
            double r4 = com.google.protobuf.Wja3o2vx62.decodeDouble(r7, r3)
            com.google.protobuf.C5722OoooOOo.putDouble((java.lang.Object) r14, (long) r0, (double) r4)
            int r0 = r3 + 8
            goto L_0x012a
        L_0x0296:
            r8 = r32
            r2 = r3
            r20 = r6
            r26 = r10
            r19 = r12
            r9 = r13
            r17 = r18
            goto L_0x03a6
        L_0x02a4:
            r23 = r0
            r12 = r2
            r17 = r6
            r13 = r19
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r18 = -1
            r19 = r5
            r5 = r20
            r0 = 27
            if (r7 != r0) goto L_0x0306
            r0 = 2
            if (r8 != r0) goto L_0x02f9
            java.lang.Object r0 = r10.getObject(r14, r5)
            oOOO0O0O.o0o00oo0.OoooOOo r0 = (oOOO0O0O.o0o00oo0.C6147OoooOOo) r0
            boolean r1 = r0.isModifiable()
            if (r1 != 0) goto L_0x02d9
            int r1 = r0.size()
            if (r1 != 0) goto L_0x02d0
            r1 = 10
            goto L_0x02d2
        L_0x02d0:
            int r1 = r1 * 2
        L_0x02d2:
            oOOO0O0O.o0o00oo0.OoooOOo r0 = r0.mutableCopyWithCapacity(r1)
            r10.putObject(r14, r5, r0)
        L_0x02d9:
            r5 = r0
            oOOO0O0O.o0o00oo0.o0000 r0 = r15.getMessageFieldSchema(r12)
            r1 = r13
            r2 = r29
            r4 = r31
            r22 = r17
            r6 = r33
            int r0 = com.google.protobuf.Wja3o2vx62.decodeMessageList(r0, r1, r2, r3, r4, r5, r6)
            r11 = r32
            r2 = r12
            r3 = r13
            r5 = r19
            r6 = r22
            r1 = r23
            r12 = r29
            goto L_0x00d9
        L_0x02f9:
            r22 = r17
            r15 = r3
            r26 = r10
            r20 = r12
            r17 = r18
            r18 = r13
            goto L_0x0385
        L_0x0306:
            r22 = r17
            r0 = 49
            if (r7 > r0) goto L_0x0359
            long r1 = (long) r1
            r0 = r27
            r20 = r1
            r1 = r28
            r2 = r29
            r4 = r3
            r15 = r4
            r4 = r31
            r24 = r5
            r5 = r13
            r6 = r23
            r30 = r7
            r17 = r18
            r7 = r8
            r8 = r12
            r26 = r10
            r9 = r20
            r11 = r30
            r20 = r12
            r18 = r13
            r12 = r24
            r14 = r33
            int r0 = r0.parseRepeatedField(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x0352
        L_0x0338:
            r15 = r27
            r14 = r28
            r12 = r29
            r13 = r31
            r11 = r32
            r9 = r33
            r3 = r18
            r5 = r19
            r2 = r20
            r6 = r22
            r1 = r23
            r10 = r26
            goto L_0x001d
        L_0x0352:
            r8 = r32
            r2 = r0
        L_0x0355:
            r9 = r18
            goto L_0x03a6
        L_0x0359:
            r15 = r3
            r24 = r5
            r30 = r7
            r26 = r10
            r20 = r12
            r17 = r18
            r18 = r13
            r0 = 50
            r9 = r30
            if (r9 != r0) goto L_0x0389
            r0 = 2
            if (r8 != r0) goto L_0x0385
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r15
            r4 = r31
            r5 = r20
            r6 = r24
            r8 = r33
            int r0 = r0.parseMapField(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x0352
            goto L_0x0338
        L_0x0385:
            r8 = r32
            r2 = r15
            goto L_0x0355
        L_0x0389:
            r0 = r27
            r10 = r1
            r1 = r28
            r2 = r29
            r3 = r15
            r4 = r31
            r5 = r18
            r6 = r23
            r7 = r8
            r8 = r10
            r10 = r24
            r12 = r20
            r13 = r33
            int r0 = r0.parseOneofField(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x0352
            goto L_0x0338
        L_0x03a6:
            if (r9 != r8) goto L_0x03b6
            if (r8 == 0) goto L_0x03b6
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r27
            r6 = r2
            r5 = r19
            r0 = r22
            goto L_0x040c
        L_0x03b6:
            r10 = r27
            boolean r0 = r10.hasExtensions
            r11 = r33
            if (r0 == 0) goto L_0x03d8
            oOOO0O0O.o0o00oo0.OooOo r0 = r11.extensionRegistry
            oOOO0O0O.o0o00oo0.OooOo r1 = oOOO0O0O.o0o00oo0.OooOo.getEmptyRegistry()
            if (r0 == r1) goto L_0x03d8
            oOOO0O0O.o0o00oo0.o0O0O00 r5 = r10.defaultInstance
            com.google.protobuf.OoooO00 r6 = r10.unknownFieldSchema
            r0 = r9
            r1 = r29
            r3 = r31
            r4 = r28
            r7 = r33
            int r0 = com.google.protobuf.Wja3o2vx62.decodeExtensionOrUnknownField(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x03e7
        L_0x03d8:
            com.google.protobuf.OoooO0 r4 = getMutableUnknownFields(r28)
            r0 = r9
            r1 = r29
            r3 = r31
            r5 = r33
            int r0 = com.google.protobuf.Wja3o2vx62.decodeUnknownField(r0, r1, r2, r3, r4, r5)
        L_0x03e7:
            r14 = r28
            r12 = r29
            r13 = r31
            r3 = r9
            r15 = r10
            r9 = r11
            r5 = r19
            r2 = r20
            r6 = r22
            r1 = r23
            r10 = r26
            r11 = r8
            goto L_0x001d
        L_0x03fd:
            r19 = r5
            r22 = r6
            r26 = r10
            r8 = r11
            r10 = r15
            r6 = r0
            r9 = r3
            r0 = r22
            r1 = 1048575(0xfffff, float:1.469367E-39)
        L_0x040c:
            if (r0 == r1) goto L_0x0417
            long r0 = (long) r0
            r7 = r28
            r2 = r26
            r2.putInt(r7, r0, r5)
            goto L_0x0419
        L_0x0417:
            r7 = r28
        L_0x0419:
            int r0 = r10.checkInitializedCount
            r1 = 0
            r11 = r0
            r3 = r1
        L_0x041e:
            int r0 = r10.repeatedFieldOffsetStart
            if (r11 >= r0) goto L_0x0438
            int[] r0 = r10.intArray
            r2 = r0[r11]
            com.google.protobuf.OoooO00 r4 = r10.unknownFieldSchema
            r0 = r27
            r1 = r28
            r5 = r28
            java.lang.Object r0 = r0.filterMapUnknownEnumValues(r1, r2, r3, r4, r5)
            r3 = r0
            com.google.protobuf.OoooO0 r3 = (com.google.protobuf.C5717OoooO0) r3
            int r11 = r11 + 1
            goto L_0x041e
        L_0x0438:
            if (r3 == 0) goto L_0x043f
            com.google.protobuf.OoooO00 r0 = r10.unknownFieldSchema
            r0.setBuilderToMessage(r7, r3)
        L_0x043f:
            if (r8 != 0) goto L_0x044b
            r0 = r31
            if (r6 != r0) goto L_0x0446
            goto L_0x0451
        L_0x0446:
            com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        L_0x044b:
            r0 = r31
            if (r6 > r0) goto L_0x0452
            if (r9 != r8) goto L_0x0452
        L_0x0451:
            return r6
        L_0x0452:
            com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5709Oooo00o.parseMessage(java.lang.Object, byte[], int, int, int, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    public void writeTo(Object obj, o000O000 o000o000) throws IOException {
        OooOO0O oooOO0O = (OooOO0O) o000o000;
        if (oooOO0O.fieldOrder() == Writer$FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(obj, oooOO0O);
        } else {
            writeFieldsInAscendingOrder(obj, oooOO0O);
        }
    }

    private boolean isFieldPresent(Object obj, int i) {
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = (long) (1048575 & presenceMaskAndOffsetAt);
        if (j == 1048575) {
            int typeAndOffsetAt = typeAndOffsetAt(i);
            long offset = offset(typeAndOffsetAt);
            switch (type(typeAndOffsetAt)) {
                case 0:
                    if (Double.doubleToRawLongBits(C5722OoooOOo.getDouble(obj, offset)) != 0) {
                        return true;
                    }
                    return false;
                case 1:
                    if (Float.floatToRawIntBits(C5722OoooOOo.getFloat(obj, offset)) != 0) {
                        return true;
                    }
                    return false;
                case 2:
                    if (C5722OoooOOo.getLong(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 3:
                    if (C5722OoooOOo.getLong(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 4:
                    if (C5722OoooOOo.getInt(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 5:
                    if (C5722OoooOOo.getLong(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 6:
                    if (C5722OoooOOo.getInt(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 7:
                    return C5722OoooOOo.getBoolean(obj, offset);
                case 8:
                    Object object = C5722OoooOOo.getObject(obj, offset);
                    if (object instanceof String) {
                        return !((String) object).isEmpty();
                    }
                    if (object instanceof ByteString) {
                        return !ByteString.EMPTY.equals(object);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (C5722OoooOOo.getObject(obj, offset) != null) {
                        return true;
                    }
                    return false;
                case 10:
                    return !ByteString.EMPTY.equals(C5722OoooOOo.getObject(obj, offset));
                case 11:
                    if (C5722OoooOOo.getInt(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 12:
                    if (C5722OoooOOo.getInt(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 13:
                    if (C5722OoooOOo.getInt(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 14:
                    if (C5722OoooOOo.getLong(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 15:
                    if (C5722OoooOOo.getInt(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 16:
                    if (C5722OoooOOo.getLong(obj, offset) != 0) {
                        return true;
                    }
                    return false;
                case 17:
                    if (C5722OoooOOo.getObject(obj, offset) != null) {
                        return true;
                    }
                    return false;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            if ((C5722OoooOOo.getInt(obj, j) & (1 << (presenceMaskAndOffsetAt >>> 20))) != 0) {
                return true;
            }
            return false;
        }
    }

    private int positionForFieldNumber(int i, int i2) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, i2);
    }

    public void mergeFrom(Object obj, C6168o00000oo o00000oo, OooOo oooOo) throws IOException {
        oooOo.getClass();
        checkMutable(obj);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, o00000oo, oooOo);
    }

    private boolean equals(Object obj, Object obj2, int i) {
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                if (!arePresentForEquals(obj, obj2, i) || Double.doubleToLongBits(C5722OoooOOo.getDouble(obj, offset)) != Double.doubleToLongBits(C5722OoooOOo.getDouble(obj2, offset))) {
                    return false;
                }
                return true;
            case 1:
                if (!arePresentForEquals(obj, obj2, i) || Float.floatToIntBits(C5722OoooOOo.getFloat(obj, offset)) != Float.floatToIntBits(C5722OoooOOo.getFloat(obj2, offset))) {
                    return false;
                }
                return true;
            case 2:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getLong(obj, offset) != C5722OoooOOo.getLong(obj2, offset)) {
                    return false;
                }
                return true;
            case 3:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getLong(obj, offset) != C5722OoooOOo.getLong(obj2, offset)) {
                    return false;
                }
                return true;
            case 4:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getInt(obj, offset) != C5722OoooOOo.getInt(obj2, offset)) {
                    return false;
                }
                return true;
            case 5:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getLong(obj, offset) != C5722OoooOOo.getLong(obj2, offset)) {
                    return false;
                }
                return true;
            case 6:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getInt(obj, offset) != C5722OoooOOo.getInt(obj2, offset)) {
                    return false;
                }
                return true;
            case 7:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getBoolean(obj, offset) != C5722OoooOOo.getBoolean(obj2, offset)) {
                    return false;
                }
                return true;
            case 8:
                if (!arePresentForEquals(obj, obj2, i) || !C6182o0000oo.safeEquals(C5722OoooOOo.getObject(obj, offset), C5722OoooOOo.getObject(obj2, offset))) {
                    return false;
                }
                return true;
            case 9:
                if (!arePresentForEquals(obj, obj2, i) || !C6182o0000oo.safeEquals(C5722OoooOOo.getObject(obj, offset), C5722OoooOOo.getObject(obj2, offset))) {
                    return false;
                }
                return true;
            case 10:
                if (!arePresentForEquals(obj, obj2, i) || !C6182o0000oo.safeEquals(C5722OoooOOo.getObject(obj, offset), C5722OoooOOo.getObject(obj2, offset))) {
                    return false;
                }
                return true;
            case 11:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getInt(obj, offset) != C5722OoooOOo.getInt(obj2, offset)) {
                    return false;
                }
                return true;
            case 12:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getInt(obj, offset) != C5722OoooOOo.getInt(obj2, offset)) {
                    return false;
                }
                return true;
            case 13:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getInt(obj, offset) != C5722OoooOOo.getInt(obj2, offset)) {
                    return false;
                }
                return true;
            case 14:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getLong(obj, offset) != C5722OoooOOo.getLong(obj2, offset)) {
                    return false;
                }
                return true;
            case 15:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getInt(obj, offset) != C5722OoooOOo.getInt(obj2, offset)) {
                    return false;
                }
                return true;
            case 16:
                if (!arePresentForEquals(obj, obj2, i) || C5722OoooOOo.getLong(obj, offset) != C5722OoooOOo.getLong(obj2, offset)) {
                    return false;
                }
                return true;
            case 17:
                if (!arePresentForEquals(obj, obj2, i) || !C6182o0000oo.safeEquals(C5722OoooOOo.getObject(obj, offset), C5722OoooOOo.getObject(obj2, offset))) {
                    return false;
                }
                return true;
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
                return C6182o0000oo.safeEquals(C5722OoooOOo.getObject(obj, offset), C5722OoooOOo.getObject(obj2, offset));
            case 50:
                return C6182o0000oo.safeEquals(C5722OoooOOo.getObject(obj, offset), C5722OoooOOo.getObject(obj2, offset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case R.styleable.AppCompatTheme_dialogCornerRadius:
            case 60:
            case R.styleable.AppCompatTheme_dialogTheme:
            case 62:
            case R.styleable.AppCompatTheme_dividerVertical:
            case 64:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
            case R.styleable.AppCompatTheme_editTextBackground:
            case R.styleable.AppCompatTheme_editTextColor:
            case R.styleable.AppCompatTheme_editTextStyle:
                if (!isOneofCaseEqual(obj, obj2, i) || !C6182o0000oo.safeEquals(C5722OoooOOo.getObject(obj, offset), C5722OoooOOo.getObject(obj2, offset))) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    public void mergeFrom(Object obj, byte[] bArr, int i, int i2, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        parseMessage(obj, bArr, i, i2, 0, cwbn6pumkk);
    }

    private static boolean isInitialized(Object obj, int i, o0000 o0000) {
        return o0000.isInitialized(C5722OoooOOo.getObject(obj, offset(i)));
    }
}
