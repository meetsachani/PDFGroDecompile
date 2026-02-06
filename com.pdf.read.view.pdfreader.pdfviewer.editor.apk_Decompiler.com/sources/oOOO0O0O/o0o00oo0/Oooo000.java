package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5698OooOo0O;
import com.google.protobuf.C5699OooOo0o;
import com.google.protobuf.C5704OooOoo0;
import com.google.protobuf.WireFormat$JavaType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class Oooo000 {
    private C6171o0000Oo0 fields;
    private boolean hasLazyField;
    private boolean hasNestedBuilders;
    private boolean isMutable;

    public /* synthetic */ Oooo000(C5698OooOo0O oooOo0O) {
        this();
    }

    private C5699OooOo0o buildImpl(boolean z) {
        if (this.fields.isEmpty()) {
            return C5699OooOo0o.emptySet();
        }
        this.isMutable = false;
        C6171o0000Oo0 o0000oo0 = this.fields;
        if (this.hasNestedBuilders) {
            o0000oo0 = C5699OooOo0o.cloneAllFieldsMap(o0000oo0, false);
            replaceBuilders(o0000oo0, z);
        }
        C5699OooOo0o oooOo0o = new C5699OooOo0o(o0000oo0, (C5698OooOo0O) null);
        boolean unused = oooOo0o.hasLazyField = this.hasLazyField;
        return oooOo0o;
    }

    private void ensureIsMutable() {
        if (!this.isMutable) {
            this.fields = C5699OooOo0o.cloneAllFieldsMap(this.fields, true);
            this.isMutable = true;
        }
    }

    public static <T extends C6133Oooo00O> Oooo000 fromFieldSet(C5699OooOo0o oooOo0o) {
        Oooo000 oooo000 = new Oooo000(C5699OooOo0o.cloneAllFieldsMap(oooOo0o.fields, true));
        oooo000.hasLazyField = oooOo0o.hasLazyField;
        return oooo000;
    }

    private void mergeFromField(Map.Entry<C6133Oooo00O, Object> entry) {
        C6133Oooo00O key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C6153OooooO0) {
            value = ((C6153OooooO0) value).getValue();
        }
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) key;
        if (oooOoo0.isRepeated()) {
            List list = (List) getFieldAllowBuilders(oooOoo0);
            if (list == null) {
                list = new ArrayList();
                this.fields.put((Comparable<Object>) oooOoo0, (Object) list);
            }
            for (Object access$700 : (List) value) {
                list.add(C5699OooOo0o.cloneIfMutable(access$700));
            }
        } else if (oooOoo0.getLiteJavaType() == WireFormat$JavaType.MESSAGE) {
            Object fieldAllowBuilders = getFieldAllowBuilders(oooOoo0);
            if (fieldAllowBuilders == null) {
                this.fields.put((Comparable<Object>) oooOoo0, C5699OooOo0o.cloneIfMutable(value));
            } else if (fieldAllowBuilders instanceof oo0o0Oo) {
                oooOoo0.internalMergeFrom((oo0o0Oo) fieldAllowBuilders, (o0O0O00) value);
            } else {
                this.fields.put((Comparable<Object>) oooOoo0, (Object) oooOoo0.internalMergeFrom(((o0O0O00) fieldAllowBuilders).toBuilder(), (o0O0O00) value).build());
            }
        } else {
            this.fields.put((Comparable<Object>) oooOoo0, C5699OooOo0o.cloneIfMutable(value));
        }
    }

    private static Object replaceBuilder(Object obj, boolean z) {
        if (!(obj instanceof oo0o0Oo)) {
            return obj;
        }
        oo0o0Oo oo0o0oo = (oo0o0Oo) obj;
        return z ? oo0o0oo.buildPartial() : oo0o0oo.build();
    }

    private static <T extends C6133Oooo00O> void replaceBuilders(C6171o0000Oo0 o0000oo0, boolean z) {
        for (int i = 0; i < o0000oo0.getNumArrayEntries(); i++) {
            replaceBuilders(o0000oo0.getArrayEntryAt(i), z);
        }
        for (Map.Entry<Comparable<Object>, Object> replaceBuilders : o0000oo0.getOverflowEntries()) {
            replaceBuilders(replaceBuilders, z);
        }
    }

    private void verifyType(C6133Oooo00O oooo00O, Object obj) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (C5699OooOo0o.isValidType(oooOoo0.getLiteType(), obj)) {
            return;
        }
        if (oooOoo0.getLiteType().getJavaType() != WireFormat$JavaType.MESSAGE || !(obj instanceof oo0o0Oo)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(oooOoo0.getNumber()), oooOoo0.getLiteType().getJavaType(), obj.getClass().getName()}));
        }
    }

    public void addRepeatedField(C6133Oooo00O oooo00O, Object obj) {
        List list;
        ensureIsMutable();
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof oo0o0Oo);
            verifyType(oooOoo0, obj);
            Object fieldAllowBuilders = getFieldAllowBuilders(oooOoo0);
            if (fieldAllowBuilders == null) {
                list = new ArrayList();
                this.fields.put((Comparable<Object>) oooOoo0, (Object) list);
            } else {
                list = (List) fieldAllowBuilders;
            }
            list.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public C5699OooOo0o build() {
        return buildImpl(false);
    }

    public C5699OooOo0o buildPartial() {
        return buildImpl(true);
    }

    public void clearField(C6133Oooo00O oooo00O) {
        ensureIsMutable();
        this.fields.remove(oooo00O);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    public Map<C6133Oooo00O, Object> getAllFields() {
        if (!this.hasLazyField) {
            return this.fields.isImmutable() ? this.fields : Collections.unmodifiableMap(this.fields);
        }
        C6171o0000Oo0 access$100 = C5699OooOo0o.cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable()) {
            access$100.makeImmutable();
        } else {
            replaceBuilders(access$100, true);
        }
        return access$100;
    }

    public Object getField(C6133Oooo00O oooo00O) {
        return replaceBuilders(oooo00O, getFieldAllowBuilders(oooo00O), true);
    }

    public Object getFieldAllowBuilders(C6133Oooo00O oooo00O) {
        Object obj = this.fields.get(oooo00O);
        return obj instanceof C6153OooooO0 ? ((C6153OooooO0) obj).getValue() : obj;
    }

    public Object getRepeatedField(C6133Oooo00O oooo00O, int i) {
        if (this.hasNestedBuilders) {
            ensureIsMutable();
        }
        return replaceBuilder(getRepeatedFieldAllowBuilders(oooo00O, i), true);
    }

    public Object getRepeatedFieldAllowBuilders(C6133Oooo00O oooo00O, int i) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            Object fieldAllowBuilders = getFieldAllowBuilders(oooOoo0);
            if (fieldAllowBuilders != null) {
                return ((List) fieldAllowBuilders).get(i);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getRepeatedFieldCount(C6133Oooo00O oooo00O) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            Object fieldAllowBuilders = getFieldAllowBuilders(oooOoo0);
            if (fieldAllowBuilders == null) {
                return 0;
            }
            return ((List) fieldAllowBuilders).size();
        }
        throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
    }

    public boolean hasField(C6133Oooo00O oooo00O) {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (!oooOoo0.isRepeated()) {
            return this.fields.get(oooOoo0) != null;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public boolean isInitialized() {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            if (!C5699OooOo0o.isInitialized(this.fields.getArrayEntryAt(i))) {
                return false;
            }
        }
        for (Map.Entry<Comparable<Object>, Object> access$600 : this.fields.getOverflowEntries()) {
            if (!C5699OooOo0o.isInitialized(access$600)) {
                return false;
            }
        }
        return true;
    }

    public void mergeFrom(C5699OooOo0o oooOo0o) {
        ensureIsMutable();
        for (int i = 0; i < oooOo0o.fields.getNumArrayEntries(); i++) {
            mergeFromField(oooOo0o.fields.getArrayEntryAt(i));
        }
        for (Map.Entry<Comparable<Object>, Object> mergeFromField : oooOo0o.fields.getOverflowEntries()) {
            mergeFromField(mergeFromField);
        }
    }

    public void setField(C6133Oooo00O oooo00O, Object obj) {
        ensureIsMutable();
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        boolean z = false;
        if (!oooOoo0.isRepeated()) {
            verifyType(oooOoo0, obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList((List) obj);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                verifyType(oooOoo0, next);
                this.hasNestedBuilders = this.hasNestedBuilders || (next instanceof oo0o0Oo);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof C6153OooooO0) {
            this.hasLazyField = true;
        }
        if (this.hasNestedBuilders || (obj instanceof oo0o0Oo)) {
            z = true;
        }
        this.hasNestedBuilders = z;
        this.fields.put((Comparable<Object>) oooOoo0, obj);
    }

    public void setRepeatedField(C6133Oooo00O oooo00O, int i, Object obj) {
        ensureIsMutable();
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) oooo00O;
        if (oooOoo0.isRepeated()) {
            this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof oo0o0Oo);
            Object fieldAllowBuilders = getFieldAllowBuilders(oooOoo0);
            if (fieldAllowBuilders != null) {
                verifyType(oooOoo0, obj);
                ((List) fieldAllowBuilders).set(i, obj);
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    private Oooo000() {
        this(C6171o0000Oo0.newFieldMap(16));
    }

    private Oooo000(C6171o0000Oo0 o0000oo0) {
        this.fields = o0000oo0;
        this.isMutable = true;
    }

    private static <T extends C6133Oooo00O> void replaceBuilders(Map.Entry<T, Object> entry, boolean z) {
        entry.setValue(replaceBuilders((C6133Oooo00O) entry.getKey(), entry.getValue(), z));
    }

    private static <T extends C6133Oooo00O> Object replaceBuilders(T t, Object obj, boolean z) {
        if (obj == null) {
            return obj;
        }
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) t;
        if (oooOoo0.getLiteJavaType() != WireFormat$JavaType.MESSAGE) {
            return obj;
        }
        if (!oooOoo0.isRepeated()) {
            return replaceBuilder(obj, z);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                Object obj2 = list.get(i);
                Object replaceBuilder = replaceBuilder(obj2, z);
                if (replaceBuilder != obj2) {
                    if (list == obj) {
                        list = new ArrayList(list);
                    }
                    list.set(i, replaceBuilder);
                }
            }
            return list;
        }
        throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
    }
}
