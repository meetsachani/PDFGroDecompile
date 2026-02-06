package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5706OooOooo;
import com.google.protobuf.FieldType;
import java.lang.reflect.Field;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o00oo0.OooOooo  reason: case insensitive filesystem */
public final class C6131OooOooo implements Comparable {
    private final Field cachedSizeField;
    private final boolean enforceUtf8;
    private final C6142OoooO0 enumVerifier;
    private final Field field;
    private final int fieldNumber;
    private final Object mapDefaultEntry;
    private final Class<?> messageClass;
    private final o00000O0 oneof;
    private final Class<?> oneofStoredType;
    private final Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final FieldType type;

    private C6131OooOooo(Field field2, int i, FieldType fieldType, Class<?> cls, Field field3, int i2, boolean z, boolean z2, o00000O0 o00000o0, Class<?> cls2, Object obj, C6142OoooO0 ooooO0, Field field4) {
        this.field = field2;
        this.type = fieldType;
        this.messageClass = cls;
        this.fieldNumber = i;
        this.presenceField = field3;
        this.presenceMask = i2;
        this.required = z;
        this.enforceUtf8 = z2;
        this.oneof = o00000o0;
        this.oneofStoredType = cls2;
        this.mapDefaultEntry = obj;
        this.enumVerifier = ooooO0;
        this.cachedSizeField = field4;
    }

    private static void checkFieldNumber(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "fieldNumber must be positive: "));
        }
    }

    public static C6131OooOooo forExplicitPresenceField(Field field2, int i, FieldType fieldType, Field field3, int i2, boolean z, C6142OoooO0 ooooO0) {
        Field field4 = field3;
        checkFieldNumber(i);
        Field field5 = field2;
        C5706OooOooo.checkNotNull(field2, "field");
        C5706OooOooo.checkNotNull(fieldType, "fieldType");
        C5706OooOooo.checkNotNull(field4, "presenceField");
        if (field4 == null || isExactlyOneBitSet(i2)) {
            int i3 = i2;
            return new C6131OooOooo(field2, i, fieldType, (Class<?>) null, field3, i2, false, z, (o00000O0) null, (Class<?>) null, (Object) null, ooooO0, (Field) null);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "presenceMask must have exactly one bit set: "));
    }

    public static C6131OooOooo forField(Field field2, int i, FieldType fieldType, boolean z) {
        FieldType fieldType2 = fieldType;
        checkFieldNumber(i);
        Field field3 = field2;
        C5706OooOooo.checkNotNull(field2, "field");
        C5706OooOooo.checkNotNull(fieldType2, "fieldType");
        if (fieldType2 != FieldType.MESSAGE_LIST && fieldType2 != FieldType.GROUP_LIST) {
            return new C6131OooOooo(field2, i, fieldType, (Class<?>) null, (Field) null, 0, false, z, (o00000O0) null, (Class<?>) null, (Object) null, (C6142OoooO0) null, (Field) null);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static C6131OooOooo forFieldWithEnumVerifier(Field field2, int i, FieldType fieldType, C6142OoooO0 ooooO0) {
        checkFieldNumber(i);
        C5706OooOooo.checkNotNull(field2, "field");
        return new C6131OooOooo(field2, i, fieldType, (Class<?>) null, (Field) null, 0, false, false, (o00000O0) null, (Class<?>) null, (Object) null, ooooO0, (Field) null);
    }

    public static C6131OooOooo forLegacyRequiredField(Field field2, int i, FieldType fieldType, Field field3, int i2, boolean z, C6142OoooO0 ooooO0) {
        Field field4 = field3;
        checkFieldNumber(i);
        Field field5 = field2;
        C5706OooOooo.checkNotNull(field2, "field");
        C5706OooOooo.checkNotNull(fieldType, "fieldType");
        C5706OooOooo.checkNotNull(field4, "presenceField");
        if (field4 == null || isExactlyOneBitSet(i2)) {
            int i3 = i2;
            return new C6131OooOooo(field2, i, fieldType, (Class<?>) null, field3, i2, true, z, (o00000O0) null, (Class<?>) null, (Object) null, ooooO0, (Field) null);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "presenceMask must have exactly one bit set: "));
    }

    public static C6131OooOooo forMapField(Field field2, int i, Object obj, C6142OoooO0 ooooO0) {
        Object obj2 = obj;
        C5706OooOooo.checkNotNull(obj2, "mapDefaultEntry");
        checkFieldNumber(i);
        C5706OooOooo.checkNotNull(field2, "field");
        return new C6131OooOooo(field2, i, FieldType.MAP, (Class<?>) null, (Field) null, 0, false, true, (o00000O0) null, (Class<?>) null, obj2, ooooO0, (Field) null);
    }

    public static C6131OooOooo forOneofMemberField(int i, FieldType fieldType, o00000O0 o00000o0, Class<?> cls, boolean z, C6142OoooO0 ooooO0) {
        FieldType fieldType2 = fieldType;
        checkFieldNumber(i);
        C5706OooOooo.checkNotNull(fieldType2, "fieldType");
        C5706OooOooo.checkNotNull(o00000o0, "oneof");
        C5706OooOooo.checkNotNull(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new C6131OooOooo((Field) null, i, fieldType, (Class<?>) null, (Field) null, 0, false, z, o00000o0, cls, (Object) null, ooooO0, (Field) null);
        }
        StringBuilder sb = new StringBuilder("Oneof is only supported for scalar fields. Field ");
        int i2 = i;
        sb.append(i);
        sb.append(" is of type ");
        sb.append(fieldType2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static C6131OooOooo forPackedField(Field field2, int i, FieldType fieldType, Field field3) {
        FieldType fieldType2 = fieldType;
        checkFieldNumber(i);
        Field field4 = field2;
        C5706OooOooo.checkNotNull(field2, "field");
        C5706OooOooo.checkNotNull(fieldType2, "fieldType");
        if (fieldType2 != FieldType.MESSAGE_LIST && fieldType2 != FieldType.GROUP_LIST) {
            return new C6131OooOooo(field2, i, fieldType, (Class<?>) null, (Field) null, 0, false, false, (o00000O0) null, (Class<?>) null, (Object) null, (C6142OoooO0) null, field3);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static C6131OooOooo forPackedFieldWithEnumVerifier(Field field2, int i, FieldType fieldType, C6142OoooO0 ooooO0, Field field3) {
        checkFieldNumber(i);
        C5706OooOooo.checkNotNull(field2, "field");
        return new C6131OooOooo(field2, i, fieldType, (Class<?>) null, (Field) null, 0, false, false, (o00000O0) null, (Class<?>) null, (Object) null, ooooO0, field3);
    }

    public static C6131OooOooo forRepeatedMessageField(Field field2, int i, FieldType fieldType, Class<?> cls) {
        checkFieldNumber(i);
        C5706OooOooo.checkNotNull(field2, "field");
        FieldType fieldType2 = fieldType;
        C5706OooOooo.checkNotNull(fieldType2, "fieldType");
        Class<?> cls2 = cls;
        C5706OooOooo.checkNotNull(cls2, "messageClass");
        return new C6131OooOooo(field2, i, fieldType2, cls2, (Field) null, 0, false, false, (o00000O0) null, (Class<?>) null, (Object) null, (C6142OoooO0) null, (Field) null);
    }

    private static boolean isExactlyOneBitSet(int i) {
        return i != 0 && (i & (i + -1)) == 0;
    }

    public static C6130OooOooO newBuilder() {
        return new C6130OooOooO((C6128OooOoo) null);
    }

    public Field getCachedSizeField() {
        return this.cachedSizeField;
    }

    public C6142OoooO0 getEnumVerifier() {
        return this.enumVerifier;
    }

    public Field getField() {
        return this.field;
    }

    public int getFieldNumber() {
        return this.fieldNumber;
    }

    public Class<?> getListElementType() {
        return this.messageClass;
    }

    public Object getMapDefaultEntry() {
        return this.mapDefaultEntry;
    }

    public Class<?> getMessageFieldClass() {
        int i = C6128OooOoo.$SwitchMap$com$google$protobuf$FieldType[this.type.ordinal()];
        if (i == 1 || i == 2) {
            Field field2 = this.field;
            return field2 != null ? field2.getType() : this.oneofStoredType;
        } else if (i == 3 || i == 4) {
            return this.messageClass;
        } else {
            return null;
        }
    }

    public o00000O0 getOneof() {
        return this.oneof;
    }

    public Class<?> getOneofStoredType() {
        return this.oneofStoredType;
    }

    public Field getPresenceField() {
        return this.presenceField;
    }

    public int getPresenceMask() {
        return this.presenceMask;
    }

    public FieldType getType() {
        return this.type;
    }

    public boolean isEnforceUtf8() {
        return this.enforceUtf8;
    }

    public boolean isRequired() {
        return this.required;
    }

    public int compareTo(C6131OooOooo oooOooo) {
        return this.fieldNumber - oooOooo.fieldNumber;
    }
}
