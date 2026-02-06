package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5706OooOooo;
import com.google.protobuf.FieldType;
import java.lang.reflect.Field;

/* renamed from: oOOO0O0O.o0o00oo0.OooOooO  reason: case insensitive filesystem */
public final class C6130OooOooO {
    private Field cachedSizeField;
    private boolean enforceUtf8;
    private C6142OoooO0 enumVerifier;
    private Field field;
    private int fieldNumber;
    private Object mapDefaultEntry;
    private o00000O0 oneof;
    private Class<?> oneofStoredType;
    private Field presenceField;
    private int presenceMask;
    private boolean required;
    private FieldType type;

    private C6130OooOooO() {
    }

    public C6131OooOooo build() {
        o00000O0 o00000o0 = this.oneof;
        if (o00000o0 != null) {
            return C6131OooOooo.forOneofMemberField(this.fieldNumber, this.type, o00000o0, this.oneofStoredType, this.enforceUtf8, this.enumVerifier);
        }
        Object obj = this.mapDefaultEntry;
        if (obj != null) {
            return C6131OooOooo.forMapField(this.field, this.fieldNumber, obj, this.enumVerifier);
        }
        Field field2 = this.presenceField;
        if (field2 != null) {
            return this.required ? C6131OooOooo.forLegacyRequiredField(this.field, this.fieldNumber, this.type, field2, this.presenceMask, this.enforceUtf8, this.enumVerifier) : C6131OooOooo.forExplicitPresenceField(this.field, this.fieldNumber, this.type, field2, this.presenceMask, this.enforceUtf8, this.enumVerifier);
        }
        C6142OoooO0 ooooO0 = this.enumVerifier;
        if (ooooO0 != null) {
            Field field3 = this.cachedSizeField;
            return field3 == null ? C6131OooOooo.forFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, ooooO0) : C6131OooOooo.forPackedFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, ooooO0, field3);
        }
        Field field4 = this.cachedSizeField;
        return field4 == null ? C6131OooOooo.forField(this.field, this.fieldNumber, this.type, this.enforceUtf8) : C6131OooOooo.forPackedField(this.field, this.fieldNumber, this.type, field4);
    }

    public C6130OooOooO withCachedSizeField(Field field2) {
        this.cachedSizeField = field2;
        return this;
    }

    public C6130OooOooO withEnforceUtf8(boolean z) {
        this.enforceUtf8 = z;
        return this;
    }

    public C6130OooOooO withEnumVerifier(C6142OoooO0 ooooO0) {
        this.enumVerifier = ooooO0;
        return this;
    }

    public C6130OooOooO withField(Field field2) {
        if (this.oneof == null) {
            this.field = field2;
            return this;
        }
        throw new IllegalStateException("Cannot set field when building a oneof.");
    }

    public C6130OooOooO withFieldNumber(int i) {
        this.fieldNumber = i;
        return this;
    }

    public C6130OooOooO withMapDefaultEntry(Object obj) {
        this.mapDefaultEntry = obj;
        return this;
    }

    public C6130OooOooO withOneof(o00000O0 o00000o0, Class<?> cls) {
        if (this.field == null && this.presenceField == null) {
            this.oneof = o00000o0;
            this.oneofStoredType = cls;
            return this;
        }
        throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
    }

    public C6130OooOooO withPresence(Field field2, int i) {
        this.presenceField = (Field) C5706OooOooo.checkNotNull(field2, "presenceField");
        this.presenceMask = i;
        return this;
    }

    public C6130OooOooO withRequired(boolean z) {
        this.required = z;
        return this;
    }

    public C6130OooOooO withType(FieldType fieldType) {
        this.type = fieldType;
        return this;
    }

    public /* synthetic */ C6130OooOooO(C6128OooOoo oooOoo) {
        this();
    }
}
