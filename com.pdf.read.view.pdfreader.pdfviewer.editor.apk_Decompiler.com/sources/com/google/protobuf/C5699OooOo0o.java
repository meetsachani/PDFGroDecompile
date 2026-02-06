package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6133Oooo00O;
import oOOO0O0O.o0o00oo0.C6152Ooooo0o;
import oOOO0O0O.o0o00oo0.C6153OooooO0;
import oOOO0O0O.o0o00oo0.C6171o0000Oo0;
import oOOO0O0O.o0o00oo0.Oooo000;
import oOOO0O0O.o0o00oo0.o000OOo;
import oOOO0O0O.o0o00oo0.o0O0O00;

/* renamed from: com.google.protobuf.OooOo0o  reason: case insensitive filesystem */
public final class C5699OooOo0o {
    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final C5699OooOo0o DEFAULT_INSTANCE = new C5699OooOo0o(true);
    /* access modifiers changed from: private */
    public final C6171o0000Oo0 fields;
    /* access modifiers changed from: private */
    public boolean hasLazyField;
    private boolean isImmutable;

    public /* synthetic */ C5699OooOo0o(C6171o0000Oo0 o0000oo0, C5698OooOo0O oooOo0O) {
        this(o0000oo0);
    }

    /* access modifiers changed from: private */
    public static <T extends C6133Oooo00O> C6171o0000Oo0 cloneAllFieldsMap(C6171o0000Oo0 o0000oo0, boolean z) {
        C6171o0000Oo0 newFieldMap = C6171o0000Oo0.newFieldMap(16);
        for (int i = 0; i < o0000oo0.getNumArrayEntries(); i++) {
            cloneFieldEntry(newFieldMap, o0000oo0.getArrayEntryAt(i), z);
        }
        for (Map.Entry<Comparable<Object>, Object> cloneFieldEntry : o0000oo0.getOverflowEntries()) {
            cloneFieldEntry(newFieldMap, cloneFieldEntry, z);
        }
        return newFieldMap;
    }

    private static <T extends C6133Oooo00O> void cloneFieldEntry(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z) {
        C6133Oooo00O oooo00O = (C6133Oooo00O) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C6153OooooO0) {
            map.put(oooo00O, ((C6153OooooO0) value).getValue());
        } else if (!z || !(value instanceof List)) {
            map.put(oooo00O, value);
        } else {
            map.put(oooo00O, new ArrayList((List) value));
        }
    }

    /* access modifiers changed from: private */
    public static Object cloneIfMutable(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int computeElementSize(WireFormat$FieldType wireFormat$FieldType, int i, Object obj) {
        int computeTagSize = OooO.computeTagSize(i);
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            computeTagSize *= 2;
        }
        return computeElementSizeNoTag(wireFormat$FieldType, obj) + computeTagSize;
    }

    public static int computeElementSizeNoTag(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        switch (C5698OooOo0O.$SwitchMap$com$google$protobuf$WireFormat$FieldType[wireFormat$FieldType.ordinal()]) {
            case 1:
                return OooO.computeDoubleSizeNoTag(((Double) obj).doubleValue());
            case 2:
                return OooO.computeFloatSizeNoTag(((Float) obj).floatValue());
            case 3:
                return OooO.computeInt64SizeNoTag(((Long) obj).longValue());
            case 4:
                return OooO.computeUInt64SizeNoTag(((Long) obj).longValue());
            case 5:
                return OooO.computeInt32SizeNoTag(((Integer) obj).intValue());
            case 6:
                return OooO.computeFixed64SizeNoTag(((Long) obj).longValue());
            case 7:
                return OooO.computeFixed32SizeNoTag(((Integer) obj).intValue());
            case 8:
                return OooO.computeBoolSizeNoTag(((Boolean) obj).booleanValue());
            case 9:
                return OooO.computeGroupSizeNoTag((o0O0O00) obj);
            case 10:
                return obj instanceof C6153OooooO0 ? OooO.computeLazyFieldSizeNoTag((C6153OooooO0) obj) : OooO.computeMessageSizeNoTag((o0O0O00) obj);
            case 11:
                return obj instanceof ByteString ? OooO.computeBytesSizeNoTag((ByteString) obj) : OooO.computeStringSizeNoTag((String) obj);
            case 12:
                return obj instanceof ByteString ? OooO.computeBytesSizeNoTag((ByteString) obj) : OooO.computeByteArraySizeNoTag((byte[]) obj);
            case 13:
                return OooO.computeUInt32SizeNoTag(((Integer) obj).intValue());
            case 14:
                return OooO.computeSFixed32SizeNoTag(((Integer) obj).intValue());
            case 15:
                return OooO.computeSFixed64SizeNoTag(((Long) obj).longValue());
            case 16:
                return OooO.computeSInt32SizeNoTag(((Integer) obj).intValue());
            case 17:
                return OooO.computeSInt64SizeNoTag(((Long) obj).longValue());
            case 18:
                return obj instanceof C6132Oooo ? OooO.computeEnumSizeNoTag(((C6132Oooo) obj).getNumber()) : OooO.computeEnumSizeNoTag(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int computeFieldSize(C6133Oooo00O oooo00O, Object obj) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        WireFormat$FieldType liteType = oooOoo0.getLiteType();
        int number = oooOoo0.getNumber();
        if (!oooOoo0.isRepeated()) {
            return computeElementSize(liteType, number, obj);
        }
        List<Object> list = (List) obj;
        int i = 0;
        if (!oooOoo0.isPacked()) {
            for (Object computeElementSize : list) {
                i += computeElementSize(liteType, number, computeElementSize);
            }
            return i;
        } else if (list.isEmpty()) {
            return 0;
        } else {
            for (Object computeElementSizeNoTag : list) {
                i += computeElementSizeNoTag(liteType, computeElementSizeNoTag);
            }
            return OooO.computeUInt32SizeNoTag(i) + OooO.computeTagSize(number) + i;
        }
    }

    public static <T extends C6133Oooo00O> C5699OooOo0o emptySet() {
        return DEFAULT_INSTANCE;
    }

    public static int getWireFormatForFieldType(WireFormat$FieldType wireFormat$FieldType, boolean z) {
        if (z) {
            return 2;
        }
        return wireFormat$FieldType.getWireType();
    }

    private static boolean isMessageFieldValueInitialized(Object obj) {
        if (obj instanceof o000OOo) {
            return ((o000OOo) obj).isInitialized();
        }
        if (obj instanceof C6153OooooO0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* access modifiers changed from: private */
    public static boolean isValidType(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        C5706OooOooo.checkNotNull(obj);
        switch (C5698OooOo0O.$SwitchMap$com$google$protobuf$WireFormat$JavaType[wireFormat$FieldType.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof C6132Oooo);
            case 9:
                return (obj instanceof o0O0O00) || (obj instanceof C6153OooooO0);
            default:
                return false;
        }
    }

    private void mergeFromField(Map.Entry<C6133Oooo00O, Object> entry) {
        C6133Oooo00O key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C6153OooooO0) {
            value = ((C6153OooooO0) value).getValue();
        }
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) key;
        if (oooOoo0.isRepeated()) {
            Object field = getField(oooOoo0);
            if (field == null) {
                field = new ArrayList();
            }
            for (Object cloneIfMutable : (List) value) {
                ((List) field).add(cloneIfMutable(cloneIfMutable));
            }
            this.fields.put((Comparable<Object>) oooOoo0, field);
        } else if (oooOoo0.getLiteJavaType() == WireFormat$JavaType.MESSAGE) {
            Object field2 = getField(oooOoo0);
            if (field2 == null) {
                this.fields.put((Comparable<Object>) oooOoo0, cloneIfMutable(value));
                return;
            }
            this.fields.put((Comparable<Object>) oooOoo0, (Object) oooOoo0.internalMergeFrom(((o0O0O00) field2).toBuilder(), (o0O0O00) value).build());
        } else {
            this.fields.put((Comparable<Object>) oooOoo0, cloneIfMutable(value));
        }
    }

    public static <T extends C6133Oooo00O> Oooo000 newBuilder() {
        return new Oooo000((C5698OooOo0O) null);
    }

    public static <T extends C6133Oooo00O> C5699OooOo0o newFieldSet() {
        return new C5699OooOo0o();
    }

    public static Object readPrimitiveField(OyIbF7L6XB oyIbF7L6XB, WireFormat$FieldType wireFormat$FieldType, boolean z) throws IOException {
        return z ? C5728OooooO0.readPrimitiveField(oyIbF7L6XB, wireFormat$FieldType, WireFormat$Utf8Validation.STRICT) : C5728OooooO0.readPrimitiveField(oyIbF7L6XB, wireFormat$FieldType, WireFormat$Utf8Validation.LOOSE);
    }

    private void verifyType(C6133Oooo00O oooo00O, Object obj) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (!isValidType(oooOoo0.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(oooOoo0.getNumber()), oooOoo0.getLiteType().getJavaType(), obj.getClass().getName()}));
        }
    }

    public static void writeElement(OooO oooO, WireFormat$FieldType wireFormat$FieldType, int i, Object obj) throws IOException {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            oooO.writeGroup(i, (o0O0O00) obj);
            return;
        }
        oooO.writeTag(i, getWireFormatForFieldType(wireFormat$FieldType, false));
        writeElementNoTag(oooO, wireFormat$FieldType, obj);
    }

    public static void writeElementNoTag(OooO oooO, WireFormat$FieldType wireFormat$FieldType, Object obj) throws IOException {
        switch (C5698OooOo0O.$SwitchMap$com$google$protobuf$WireFormat$FieldType[wireFormat$FieldType.ordinal()]) {
            case 1:
                oooO.writeDoubleNoTag(((Double) obj).doubleValue());
                return;
            case 2:
                oooO.writeFloatNoTag(((Float) obj).floatValue());
                return;
            case 3:
                oooO.writeInt64NoTag(((Long) obj).longValue());
                return;
            case 4:
                oooO.writeUInt64NoTag(((Long) obj).longValue());
                return;
            case 5:
                oooO.writeInt32NoTag(((Integer) obj).intValue());
                return;
            case 6:
                oooO.writeFixed64NoTag(((Long) obj).longValue());
                return;
            case 7:
                oooO.writeFixed32NoTag(((Integer) obj).intValue());
                return;
            case 8:
                oooO.writeBoolNoTag(((Boolean) obj).booleanValue());
                return;
            case 9:
                oooO.writeGroupNoTag((o0O0O00) obj);
                return;
            case 10:
                oooO.writeMessageNoTag((o0O0O00) obj);
                return;
            case 11:
                if (obj instanceof ByteString) {
                    oooO.writeBytesNoTag((ByteString) obj);
                    return;
                } else {
                    oooO.writeStringNoTag((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof ByteString) {
                    oooO.writeBytesNoTag((ByteString) obj);
                    return;
                } else {
                    oooO.writeByteArrayNoTag((byte[]) obj);
                    return;
                }
            case 13:
                oooO.writeUInt32NoTag(((Integer) obj).intValue());
                return;
            case 14:
                oooO.writeSFixed32NoTag(((Integer) obj).intValue());
                return;
            case 15:
                oooO.writeSFixed64NoTag(((Long) obj).longValue());
                return;
            case 16:
                oooO.writeSInt32NoTag(((Integer) obj).intValue());
                return;
            case 17:
                oooO.writeSInt64NoTag(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof C6132Oooo) {
                    oooO.writeEnumNoTag(((C6132Oooo) obj).getNumber());
                    return;
                } else {
                    oooO.writeEnumNoTag(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    public static void writeField(C6133Oooo00O oooo00O, Object obj, OooO oooO) throws IOException {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        WireFormat$FieldType liteType = oooOoo0.getLiteType();
        int number = oooOoo0.getNumber();
        if (oooOoo0.isRepeated()) {
            List<Object> list = (List) obj;
            if (!oooOoo0.isPacked()) {
                for (Object writeElement : list) {
                    writeElement(oooO, liteType, number, writeElement);
                }
            } else if (!list.isEmpty()) {
                oooO.writeTag(number, 2);
                int i = 0;
                for (Object computeElementSizeNoTag : list) {
                    i += computeElementSizeNoTag(liteType, computeElementSizeNoTag);
                }
                oooO.writeUInt32NoTag(i);
                for (Object writeElementNoTag : list) {
                    writeElementNoTag(oooO, liteType, writeElementNoTag);
                }
            }
        } else if (obj instanceof C6153OooooO0) {
            writeElement(oooO, liteType, number, ((C6153OooooO0) obj).getValue());
        } else {
            writeElement(oooO, liteType, number, obj);
        }
    }

    public void addRepeatedField(C6133Oooo00O oooo00O, Object obj) {
        List list;
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            verifyType(oooOoo0, obj);
            Object field = getField(oooOoo0);
            if (field == null) {
                list = new ArrayList();
                this.fields.put((Comparable<Object>) oooOoo0, (Object) list);
            } else {
                list = (List) field;
            }
            list.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public void clear() {
        this.fields.clear();
        this.hasLazyField = false;
    }

    public void clearField(C6133Oooo00O oooo00O) {
        this.fields.remove(oooo00O);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    public Iterator<Map.Entry<C6133Oooo00O, Object>> descendingIterator() {
        return this.hasLazyField ? new C6152Ooooo0o(this.fields.descendingEntrySet().iterator()) : this.fields.descendingEntrySet().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5699OooOo0o)) {
            return false;
        }
        return this.fields.equals(((C5699OooOo0o) obj).fields);
    }

    public Map<C6133Oooo00O, Object> getAllFields() {
        if (!this.hasLazyField) {
            return this.fields.isImmutable() ? this.fields : Collections.unmodifiableMap(this.fields);
        }
        C6171o0000Oo0 cloneAllFieldsMap = cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable()) {
            cloneAllFieldsMap.makeImmutable();
        }
        return cloneAllFieldsMap;
    }

    public Object getField(C6133Oooo00O oooo00O) {
        Object obj = this.fields.get(oooo00O);
        return obj instanceof C6153OooooO0 ? ((C6153OooooO0) obj).getValue() : obj;
    }

    public int getMessageSetSerializedSize() {
        int i = 0;
        for (int i2 = 0; i2 < this.fields.getNumArrayEntries(); i2++) {
            i += getMessageSetSerializedSize(this.fields.getArrayEntryAt(i2));
        }
        for (Map.Entry<Comparable<Object>, Object> messageSetSerializedSize : this.fields.getOverflowEntries()) {
            i += getMessageSetSerializedSize(messageSetSerializedSize);
        }
        return i;
    }

    public Object getRepeatedField(C6133Oooo00O oooo00O, int i) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            Object field = getField(oooOoo0);
            if (field != null) {
                return ((List) field).get(i);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getRepeatedFieldCount(C6133Oooo00O oooo00O) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            Object field = getField(oooOoo0);
            if (field == null) {
                return 0;
            }
            return ((List) field).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getSerializedSize() {
        int i = 0;
        for (int i2 = 0; i2 < this.fields.getNumArrayEntries(); i2++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i2);
            i += computeFieldSize((C6133Oooo00O) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry next : this.fields.getOverflowEntries()) {
            i += computeFieldSize((C6133Oooo00O) next.getKey(), next.getValue());
        }
        return i;
    }

    public boolean hasField(C6133Oooo00O oooo00O) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (!oooOoo0.isRepeated()) {
            return this.fields.get(oooOoo0) != null;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    public boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public boolean isInitialized() {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            if (!isInitialized(this.fields.getArrayEntryAt(i))) {
                return false;
            }
        }
        for (Map.Entry<Comparable<Object>, Object> isInitialized : this.fields.getOverflowEntries()) {
            if (!isInitialized(isInitialized)) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<C6133Oooo00O, Object>> iterator() {
        return this.hasLazyField ? new C6152Ooooo0o(this.fields.entrySet().iterator()) : this.fields.entrySet().iterator();
    }

    public void makeImmutable() {
        if (!this.isImmutable) {
            for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
                Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
                if (arrayEntryAt.getValue() instanceof C5705OooOooO) {
                    ((C5705OooOooO) arrayEntryAt.getValue()).makeImmutable();
                }
            }
            this.fields.makeImmutable();
            this.isImmutable = true;
        }
    }

    public void mergeFrom(C5699OooOo0o oooOo0o) {
        for (int i = 0; i < oooOo0o.fields.getNumArrayEntries(); i++) {
            mergeFromField(oooOo0o.fields.getArrayEntryAt(i));
        }
        for (Map.Entry<Comparable<Object>, Object> mergeFromField : oooOo0o.fields.getOverflowEntries()) {
            mergeFromField(mergeFromField);
        }
    }

    public void setField(C6133Oooo00O oooo00O, Object obj) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (!oooOoo0.isRepeated()) {
            verifyType(oooOoo0, obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                verifyType(oooOoo0, it2.next());
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof C6153OooooO0) {
            this.hasLazyField = true;
        }
        this.fields.put((Comparable<Object>) oooOoo0, obj);
    }

    public void setRepeatedField(C6133Oooo00O oooo00O, int i, Object obj) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            Object field = getField(oooOoo0);
            if (field != null) {
                verifyType(oooOoo0, obj);
                ((List) field).set(i, obj);
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public void writeMessageSetTo(OooO oooO) throws IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            writeMessageSetTo(this.fields.getArrayEntryAt(i), oooO);
        }
        for (Map.Entry<Comparable<Object>, Object> writeMessageSetTo : this.fields.getOverflowEntries()) {
            writeMessageSetTo(writeMessageSetTo, oooO);
        }
    }

    public void writeTo(OooO oooO) throws IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            writeField((C6133Oooo00O) arrayEntryAt.getKey(), arrayEntryAt.getValue(), oooO);
        }
        for (Map.Entry next : this.fields.getOverflowEntries()) {
            writeField((C6133Oooo00O) next.getKey(), next.getValue(), oooO);
        }
    }

    private C5699OooOo0o() {
        this.fields = C6171o0000Oo0.newFieldMap(16);
    }

    public C5699OooOo0o clone() {
        C5699OooOo0o newFieldSet = newFieldSet();
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            newFieldSet.setField((C6133Oooo00O) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry next : this.fields.getOverflowEntries()) {
            newFieldSet.setField((C6133Oooo00O) next.getKey(), next.getValue());
        }
        newFieldSet.hasLazyField = this.hasLazyField;
        return newFieldSet;
    }

    private C5699OooOo0o(boolean z) {
        this(C6171o0000Oo0.newFieldMap(0));
        makeImmutable();
    }

    private int getMessageSetSerializedSize(Map.Entry<C6133Oooo00O, Object> entry) {
        Object value = entry.getValue();
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) entry.getKey();
        if (oooOoo0.getLiteJavaType() != WireFormat$JavaType.MESSAGE || oooOoo0.isRepeated() || oooOoo0.isPacked()) {
            return computeFieldSize(oooOoo0, value);
        }
        if (value instanceof C6153OooooO0) {
            return OooO.computeLazyFieldMessageSetExtensionSize(((C5704OooOoo0) entry.getKey()).getNumber(), (C6153OooooO0) value);
        }
        return OooO.computeMessageSetExtensionSize(((C5704OooOoo0) entry.getKey()).getNumber(), (o0O0O00) value);
    }

    /* access modifiers changed from: private */
    public static <T extends C6133Oooo00O> boolean isInitialized(Map.Entry<T, Object> entry) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) ((C6133Oooo00O) entry.getKey());
        if (oooOoo0.getLiteJavaType() != WireFormat$JavaType.MESSAGE) {
            return true;
        }
        if (!oooOoo0.isRepeated()) {
            return isMessageFieldValueInitialized(entry.getValue());
        }
        for (Object isMessageFieldValueInitialized : (List) entry.getValue()) {
            if (!isMessageFieldValueInitialized(isMessageFieldValueInitialized)) {
                return false;
            }
        }
        return true;
    }

    private void writeMessageSetTo(Map.Entry<C6133Oooo00O, Object> entry, OooO oooO) throws IOException {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) entry.getKey();
        if (oooOoo0.getLiteJavaType() != WireFormat$JavaType.MESSAGE || oooOoo0.isRepeated() || oooOoo0.isPacked()) {
            writeField(oooOoo0, entry.getValue(), oooO);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof C6153OooooO0) {
            oooO.writeRawMessageSetExtension(((C5704OooOoo0) entry.getKey()).getNumber(), ((C6153OooooO0) value).toByteString());
            return;
        }
        oooO.writeMessageSetExtension(((C5704OooOoo0) entry.getKey()).getNumber(), (o0O0O00) value);
    }

    private C5699OooOo0o(C6171o0000Oo0 o0000oo0) {
        this.fields = o0000oo0;
        makeImmutable();
    }
}
