package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import com.google.protobuf.C5699OooOo0o;
import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.C5718OoooO00;
import com.google.protobuf.C5719OoooO0O;
import com.google.protobuf.C5722OoooOOo;
import com.google.protobuf.OooO;
import com.google.protobuf.OooOO0O;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.o0o00oo0.o0000oo  reason: case insensitive filesystem */
public final class C6182o0000oo {
    private static final int DEFAULT_LOOK_UP_START_NUMBER = 40;
    private static final Class<?> GENERATED_MESSAGE_CLASS = getGeneratedMessageClass();
    private static final C5718OoooO00 UNKNOWN_FIELD_SET_FULL_SCHEMA = getUnknownFieldSetSchema();
    private static final C5718OoooO00 UNKNOWN_FIELD_SET_LITE_SCHEMA = new C5719OoooO0O();

    private C6182o0000oo() {
    }

    public static int computeSizeBoolList(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z) {
            return OooO.computeBoolSize(i, true) * size;
        }
        return OooO.computeLengthDelimitedFieldSize(size) + OooO.computeTagSize(i);
    }

    public static int computeSizeBoolListNoTag(List<?> list) {
        return list.size();
    }

    public static int computeSizeByteStringList(int i, List<ByteString> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeTagSize = OooO.computeTagSize(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            computeTagSize += OooO.computeBytesSizeNoTag(list.get(i2));
        }
        return computeTagSize;
    }

    public static int computeSizeEnumList(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeSizeEnumListNoTag = computeSizeEnumListNoTag(list);
        if (!z) {
            return (OooO.computeTagSize(i) * size) + computeSizeEnumListNoTag;
        }
        return OooO.computeLengthDelimitedFieldSize(computeSizeEnumListNoTag) + OooO.computeTagSize(i);
    }

    public static int computeSizeEnumListNoTag(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C6137Oooo0o) {
            C6137Oooo0o oooo0o = (C6137Oooo0o) list;
            i = 0;
            while (i2 < size) {
                i += OooO.computeEnumSizeNoTag(oooo0o.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO.computeEnumSizeNoTag(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int computeSizeFixed32List(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z) {
            return OooO.computeFixed32Size(i, 0) * size;
        }
        return OooO.computeLengthDelimitedFieldSize(size * 4) + OooO.computeTagSize(i);
    }

    public static int computeSizeFixed32ListNoTag(List<?> list) {
        return list.size() * 4;
    }

    public static int computeSizeFixed64List(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z) {
            return OooO.computeFixed64Size(i, 0) * size;
        }
        return OooO.computeLengthDelimitedFieldSize(size * 8) + OooO.computeTagSize(i);
    }

    public static int computeSizeFixed64ListNoTag(List<?> list) {
        return list.size() * 8;
    }

    public static int computeSizeGroupList(int i, List<o0O0O00> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += OooO.computeGroupSize(i, list.get(i3));
        }
        return i2;
    }

    public static int computeSizeInt32List(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeSizeInt32ListNoTag = computeSizeInt32ListNoTag(list);
        if (!z) {
            return (OooO.computeTagSize(i) * size) + computeSizeInt32ListNoTag;
        }
        return OooO.computeLengthDelimitedFieldSize(computeSizeInt32ListNoTag) + OooO.computeTagSize(i);
    }

    public static int computeSizeInt32ListNoTag(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C6137Oooo0o) {
            C6137Oooo0o oooo0o = (C6137Oooo0o) list;
            i = 0;
            while (i2 < size) {
                i += OooO.computeInt32SizeNoTag(oooo0o.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO.computeInt32SizeNoTag(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int computeSizeInt64List(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int computeSizeInt64ListNoTag = computeSizeInt64ListNoTag(list);
        if (z) {
            return OooO.computeLengthDelimitedFieldSize(computeSizeInt64ListNoTag) + OooO.computeTagSize(i);
        }
        return (OooO.computeTagSize(i) * list.size()) + computeSizeInt64ListNoTag;
    }

    public static int computeSizeInt64ListNoTag(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof o00Oo0) {
            o00Oo0 o00oo0 = (o00Oo0) list;
            i = 0;
            while (i2 < size) {
                i += OooO.computeInt64SizeNoTag(o00oo0.getLong(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO.computeInt64SizeNoTag(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int computeSizeMessage(int i, Object obj, o0000 o0000) {
        return obj instanceof C6154OooooOO ? OooO.computeLazyFieldSize(i, (C6154OooooOO) obj) : OooO.computeMessageSize(i, (o0O0O00) obj, o0000);
    }

    public static int computeSizeMessageList(int i, List<?> list) {
        int computeMessageSizeNoTag;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeTagSize = OooO.computeTagSize(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof C6154OooooOO) {
                computeMessageSizeNoTag = OooO.computeLazyFieldSizeNoTag((C6154OooooOO) obj);
            } else {
                computeMessageSizeNoTag = OooO.computeMessageSizeNoTag((o0O0O00) obj);
            }
            computeTagSize = computeMessageSizeNoTag + computeTagSize;
        }
        return computeTagSize;
    }

    public static int computeSizeSInt32List(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeSizeSInt32ListNoTag = computeSizeSInt32ListNoTag(list);
        if (!z) {
            return (OooO.computeTagSize(i) * size) + computeSizeSInt32ListNoTag;
        }
        return OooO.computeLengthDelimitedFieldSize(computeSizeSInt32ListNoTag) + OooO.computeTagSize(i);
    }

    public static int computeSizeSInt32ListNoTag(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C6137Oooo0o) {
            C6137Oooo0o oooo0o = (C6137Oooo0o) list;
            i = 0;
            while (i2 < size) {
                i += OooO.computeSInt32SizeNoTag(oooo0o.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO.computeSInt32SizeNoTag(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int computeSizeSInt64List(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeSizeSInt64ListNoTag = computeSizeSInt64ListNoTag(list);
        if (!z) {
            return (OooO.computeTagSize(i) * size) + computeSizeSInt64ListNoTag;
        }
        return OooO.computeLengthDelimitedFieldSize(computeSizeSInt64ListNoTag) + OooO.computeTagSize(i);
    }

    public static int computeSizeSInt64ListNoTag(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof o00Oo0) {
            o00Oo0 o00oo0 = (o00Oo0) list;
            i = 0;
            while (i2 < size) {
                i += OooO.computeSInt64SizeNoTag(o00oo0.getLong(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO.computeSInt64SizeNoTag(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int computeSizeStringList(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int computeTagSize = OooO.computeTagSize(i) * size;
        if (list instanceof C6158OoooooO) {
            C6158OoooooO ooooooO = (C6158OoooooO) list;
            while (i2 < size) {
                Object raw = ooooooO.getRaw(i2);
                computeTagSize = (raw instanceof ByteString ? OooO.computeBytesSizeNoTag((ByteString) raw) : OooO.computeStringSizeNoTag((String) raw)) + computeTagSize;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                computeTagSize = (obj instanceof ByteString ? OooO.computeBytesSizeNoTag((ByteString) obj) : OooO.computeStringSizeNoTag((String) obj)) + computeTagSize;
                i2++;
            }
        }
        return computeTagSize;
    }

    public static int computeSizeUInt32List(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeSizeUInt32ListNoTag = computeSizeUInt32ListNoTag(list);
        if (!z) {
            return (OooO.computeTagSize(i) * size) + computeSizeUInt32ListNoTag;
        }
        return OooO.computeLengthDelimitedFieldSize(computeSizeUInt32ListNoTag) + OooO.computeTagSize(i);
    }

    public static int computeSizeUInt32ListNoTag(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C6137Oooo0o) {
            C6137Oooo0o oooo0o = (C6137Oooo0o) list;
            i = 0;
            while (i2 < size) {
                i += OooO.computeUInt32SizeNoTag(oooo0o.getInt(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO.computeUInt32SizeNoTag(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int computeSizeUInt64List(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeSizeUInt64ListNoTag = computeSizeUInt64ListNoTag(list);
        if (!z) {
            return (OooO.computeTagSize(i) * size) + computeSizeUInt64ListNoTag;
        }
        return OooO.computeLengthDelimitedFieldSize(computeSizeUInt64ListNoTag) + OooO.computeTagSize(i);
    }

    public static int computeSizeUInt64ListNoTag(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof o00Oo0) {
            o00Oo0 o00oo0 = (o00Oo0) list;
            i = 0;
            while (i2 < size) {
                i += OooO.computeUInt64SizeNoTag(o00oo0.getLong(i2));
                i2++;
            }
        } else {
            int i3 = 0;
            while (i2 < size) {
                i3 = i + OooO.computeUInt64SizeNoTag(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static <UT, UB> UB filterUnknownEnumList(Object obj, int i, List<Integer> list, C6143OoooO00 ooooO00, UB ub, C5718OoooO00 ooooO002) {
        if (ooooO00 == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int intValue = num.intValue();
                if (ooooO00.findValueByNumber(intValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = storeUnknownEnum(obj, i, intValue, ub, ooooO002);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                int intValue2 = it2.next().intValue();
                if (ooooO00.findValueByNumber(intValue2) == null) {
                    ub = storeUnknownEnum(obj, i, intValue2, ub, ooooO002);
                    it2.remove();
                }
            }
        }
        return ub;
    }

    private static Class<?> getGeneratedMessageClass() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object getMapDefaultEntry(Class<?> cls, String str) {
        try {
            Field[] declaredFields = Class.forName(cls.getName() + "$" + toCamelCase(str, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return C5722OoooOOo.getStaticObject(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private static C5718OoooO00 getUnknownFieldSetSchema() {
        try {
            Class<?> unknownFieldSetSchemaClass = getUnknownFieldSetSchemaClass();
            if (unknownFieldSetSchemaClass == null) {
                return null;
            }
            return (C5718OoooO00) unknownFieldSetSchemaClass.getConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> getUnknownFieldSetSchemaClass() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static <T, FT extends C6133Oooo00O> void mergeExtensions(C6126OooOoO0 oooOoO0, T t, T t2) {
        C5699OooOo0o extensions = oooOoO0.getExtensions(t2);
        if (!extensions.isEmpty()) {
            oooOoO0.getMutableExtensions(t).mergeFrom(extensions);
        }
    }

    public static <T> void mergeMap(o0ooOOo o0ooooo, T t, T t2, long j) {
        C5722OoooOOo.putObject((Object) t, j, ((C6189o0ooOoO) o0ooooo).mergeFrom(C5722OoooOOo.getObject((Object) t, j), C5722OoooOOo.getObject((Object) t2, j)));
    }

    public static <T, UT, UB> void mergeUnknownFields(C5718OoooO00 ooooO00, T t, T t2) {
        ooooO00.setToMessage(t, ooooO00.merge(ooooO00.getFromMessage(t), ooooO00.getFromMessage(t2)));
    }

    public static void requireGeneratedMessage(Class<?> cls) {
        Class<?> cls2;
        if (!C5705OooOooO.class.isAssignableFrom(cls) && (cls2 = GENERATED_MESSAGE_CLASS) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    public static boolean safeEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean shouldUseTableSwitch(C6131OooOooo[] oooOoooArr) {
        if (oooOoooArr.length == 0) {
            return false;
        }
        return shouldUseTableSwitch(oooOoooArr[0].getFieldNumber(), oooOoooArr[oooOoooArr.length - 1].getFieldNumber(), oooOoooArr.length);
    }

    public static <UT, UB> UB storeUnknownEnum(Object obj, int i, int i2, UB ub, C5718OoooO00 ooooO00) {
        if (ub == null) {
            ub = ooooO00.getBuilderFromMessage(obj);
        }
        ooooO00.addVarint(ub, i, (long) i2);
        return ub;
    }

    public static String toCamelCase(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if ('a' > charAt || charAt > 'z') {
                if ('A' > charAt || charAt > 'Z') {
                    if ('0' <= charAt && charAt <= '9') {
                        sb.append(charAt);
                    }
                    z = true;
                } else if (i != 0 || z) {
                    sb.append(charAt);
                } else {
                    sb.append((char) (charAt + ' '));
                }
            } else if (z) {
                sb.append((char) (charAt - ' '));
            } else {
                sb.append(charAt);
            }
            z = false;
        }
        return sb.toString();
    }

    public static C5718OoooO00 unknownFieldSetFullSchema() {
        return UNKNOWN_FIELD_SET_FULL_SCHEMA;
    }

    public static C5718OoooO00 unknownFieldSetLiteSchema() {
        return UNKNOWN_FIELD_SET_LITE_SCHEMA;
    }

    public static void writeBool(int i, boolean z, o000O000 o000o000) throws IOException {
        if (z) {
            ((OooOO0O) o000o000).writeBool(i, true);
        }
    }

    public static void writeBoolList(int i, List<Boolean> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeBoolList(i, list, z);
        }
    }

    public static void writeBytes(int i, ByteString byteString, o000O000 o000o000) throws IOException {
        if (byteString != null && !byteString.isEmpty()) {
            ((OooOO0O) o000o000).writeBytes(i, byteString);
        }
    }

    public static void writeBytesList(int i, List<ByteString> list, o000O000 o000o000) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeBytesList(i, list);
        }
    }

    public static void writeDouble(int i, double d, o000O000 o000o000) throws IOException {
        if (Double.doubleToRawLongBits(d) != 0) {
            ((OooOO0O) o000o000).writeDouble(i, d);
        }
    }

    public static void writeDoubleList(int i, List<Double> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeDoubleList(i, list, z);
        }
    }

    public static void writeEnum(int i, int i2, o000O000 o000o000) throws IOException {
        if (i2 != 0) {
            ((OooOO0O) o000o000).writeEnum(i, i2);
        }
    }

    public static void writeEnumList(int i, List<Integer> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeEnumList(i, list, z);
        }
    }

    public static void writeFixed32(int i, int i2, o000O000 o000o000) throws IOException {
        if (i2 != 0) {
            ((OooOO0O) o000o000).writeFixed32(i, i2);
        }
    }

    public static void writeFixed32List(int i, List<Integer> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeFixed32List(i, list, z);
        }
    }

    public static void writeFixed64(int i, long j, o000O000 o000o000) throws IOException {
        if (j != 0) {
            ((OooOO0O) o000o000).writeFixed64(i, j);
        }
    }

    public static void writeFixed64List(int i, List<Long> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeFixed64List(i, list, z);
        }
    }

    public static void writeFloat(int i, float f, o000O000 o000o000) throws IOException {
        if (Float.floatToRawIntBits(f) != 0) {
            ((OooOO0O) o000o000).writeFloat(i, f);
        }
    }

    public static void writeFloatList(int i, List<Float> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeFloatList(i, list, z);
        }
    }

    public static void writeGroupList(int i, List<?> list, o000O000 o000o000) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeGroupList(i, list);
        }
    }

    public static void writeInt32(int i, int i2, o000O000 o000o000) throws IOException {
        if (i2 != 0) {
            ((OooOO0O) o000o000).writeInt32(i, i2);
        }
    }

    public static void writeInt32List(int i, List<Integer> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeInt32List(i, list, z);
        }
    }

    public static void writeInt64(int i, long j, o000O000 o000o000) throws IOException {
        if (j != 0) {
            ((OooOO0O) o000o000).writeInt64(i, j);
        }
    }

    public static void writeInt64List(int i, List<Long> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeInt64List(i, list, z);
        }
    }

    public static void writeLazyFieldList(int i, List<?> list, o000O000 o000o000) throws IOException {
        if (list != null && !list.isEmpty()) {
            Iterator<?> it2 = list.iterator();
            while (it2.hasNext()) {
                ((C6154OooooOO) it2.next()).writeTo(o000o000, i);
            }
        }
    }

    public static void writeMessage(int i, Object obj, o000O000 o000o000) throws IOException {
        if (obj != null) {
            ((OooOO0O) o000o000).writeMessage(i, obj);
        }
    }

    public static void writeMessageList(int i, List<?> list, o000O000 o000o000) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeMessageList(i, list);
        }
    }

    public static void writeSFixed32(int i, int i2, o000O000 o000o000) throws IOException {
        if (i2 != 0) {
            ((OooOO0O) o000o000).writeSFixed32(i, i2);
        }
    }

    public static void writeSFixed32List(int i, List<Integer> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeSFixed32List(i, list, z);
        }
    }

    public static void writeSFixed64(int i, long j, o000O000 o000o000) throws IOException {
        if (j != 0) {
            ((OooOO0O) o000o000).writeSFixed64(i, j);
        }
    }

    public static void writeSFixed64List(int i, List<Long> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeSFixed64List(i, list, z);
        }
    }

    public static void writeSInt32(int i, int i2, o000O000 o000o000) throws IOException {
        if (i2 != 0) {
            ((OooOO0O) o000o000).writeSInt32(i, i2);
        }
    }

    public static void writeSInt32List(int i, List<Integer> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeSInt32List(i, list, z);
        }
    }

    public static void writeSInt64(int i, long j, o000O000 o000o000) throws IOException {
        if (j != 0) {
            ((OooOO0O) o000o000).writeSInt64(i, j);
        }
    }

    public static void writeSInt64List(int i, List<Long> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeSInt64List(i, list, z);
        }
    }

    public static void writeString(int i, Object obj, o000O000 o000o000) throws IOException {
        if (obj instanceof String) {
            writeStringInternal(i, (String) obj, o000o000);
        } else {
            writeBytes(i, (ByteString) obj, o000o000);
        }
    }

    private static void writeStringInternal(int i, String str, o000O000 o000o000) throws IOException {
        if (str != null && !str.isEmpty()) {
            ((OooOO0O) o000o000).writeString(i, str);
        }
    }

    public static void writeStringList(int i, List<String> list, o000O000 o000o000) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeStringList(i, list);
        }
    }

    public static void writeUInt32(int i, int i2, o000O000 o000o000) throws IOException {
        if (i2 != 0) {
            ((OooOO0O) o000o000).writeUInt32(i, i2);
        }
    }

    public static void writeUInt32List(int i, List<Integer> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeUInt32List(i, list, z);
        }
    }

    public static void writeUInt64(int i, long j, o000O000 o000o000) throws IOException {
        if (j != 0) {
            ((OooOO0O) o000o000).writeUInt64(i, j);
        }
    }

    public static void writeUInt64List(int i, List<Long> list, o000O000 o000o000, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeUInt64List(i, list, z);
        }
    }

    public static int computeSizeGroupList(int i, List<o0O0O00> list, o0000 o0000) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += OooO.computeGroupSize(i, list.get(i3), o0000);
        }
        return i2;
    }

    public static void writeGroupList(int i, List<?> list, o000O000 o000o000, o0000 o0000) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeGroupList(i, list, o0000);
        }
    }

    public static void writeMessageList(int i, List<?> list, o000O000 o000o000, o0000 o0000) throws IOException {
        if (list != null && !list.isEmpty()) {
            ((OooOO0O) o000o000).writeMessageList(i, list, o0000);
        }
    }

    public static boolean shouldUseTableSwitch(int i, int i2, int i3) {
        if (i2 < 40) {
            return true;
        }
        long j = ((long) i2) - ((long) i);
        long j2 = (long) i3;
        return j + 10 <= ((j2 + 3) * 3) + ((2 * j2) + 3);
    }

    public static int computeSizeMessageList(int i, List<?> list, o0000 o0000) {
        int computeMessageSizeNoTag;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int computeTagSize = OooO.computeTagSize(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof C6154OooooOO) {
                computeMessageSizeNoTag = OooO.computeLazyFieldSizeNoTag((C6154OooooOO) obj);
            } else {
                computeMessageSizeNoTag = OooO.computeMessageSizeNoTag((o0O0O00) obj, o0000);
            }
            computeTagSize = computeMessageSizeNoTag + computeTagSize;
        }
        return computeTagSize;
    }

    public static <UT, UB> UB filterUnknownEnumList(Object obj, int i, List<Integer> list, C6142OoooO0 ooooO0, UB ub, C5718OoooO00 ooooO00) {
        if (ooooO0 == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int intValue = num.intValue();
                if (ooooO0.isInRange(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = storeUnknownEnum(obj, i, intValue, ub, ooooO00);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                int intValue2 = it2.next().intValue();
                if (!ooooO0.isInRange(intValue2)) {
                    ub = storeUnknownEnum(obj, i, intValue2, ub, ooooO00);
                    it2.remove();
                }
            }
        }
        return ub;
    }
}
