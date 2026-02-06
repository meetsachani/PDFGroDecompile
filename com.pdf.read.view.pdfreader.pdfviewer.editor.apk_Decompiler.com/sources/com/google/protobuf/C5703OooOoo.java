package com.google.protobuf;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.OooOo00;
import oOOO0O0O.o0o00oo0.o0O0O00;

/* renamed from: com.google.protobuf.OooOoo  reason: case insensitive filesystem */
public final class C5703OooOoo extends OooOo00 {
    final o0O0O00 containingTypeDefaultInstance;
    final Object defaultValue;
    final C5704OooOoo0 descriptor;
    final o0O0O00 messageDefaultInstance;

    public C5703OooOoo(o0O0O00 o0o0o00, Object obj, o0O0O00 o0o0o002, C5704OooOoo0 oooOoo0, Class cls) {
        if (o0o0o00 == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        } else if (oooOoo0.getLiteType() == WireFormat$FieldType.MESSAGE && o0o0o002 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        } else {
            this.containingTypeDefaultInstance = o0o0o00;
            this.defaultValue = obj;
            this.messageDefaultInstance = o0o0o002;
            this.descriptor = oooOoo0;
        }
    }

    public Object fromFieldSetType(Object obj) {
        if (!this.descriptor.isRepeated()) {
            return singularFromFieldSetType(obj);
        }
        if (this.descriptor.getLiteJavaType() != WireFormat$JavaType.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Object singularFromFieldSetType : (List) obj) {
            arrayList.add(singularFromFieldSetType(singularFromFieldSetType));
        }
        return arrayList;
    }

    public o0O0O00 getContainingTypeDefaultInstance() {
        return this.containingTypeDefaultInstance;
    }

    public Object getDefaultValue() {
        return this.defaultValue;
    }

    public WireFormat$FieldType getLiteType() {
        return this.descriptor.getLiteType();
    }

    public o0O0O00 getMessageDefaultInstance() {
        return this.messageDefaultInstance;
    }

    public int getNumber() {
        return this.descriptor.getNumber();
    }

    public boolean isRepeated() {
        return this.descriptor.isRepeated;
    }

    public Object singularFromFieldSetType(Object obj) {
        return this.descriptor.getLiteJavaType() == WireFormat$JavaType.ENUM ? this.descriptor.enumTypeMap.findValueByNumber(((Integer) obj).intValue()) : obj;
    }

    public Object singularToFieldSetType(Object obj) {
        return this.descriptor.getLiteJavaType() == WireFormat$JavaType.ENUM ? Integer.valueOf(((C6132Oooo) obj).getNumber()) : obj;
    }

    public Object toFieldSetType(Object obj) {
        if (!this.descriptor.isRepeated()) {
            return singularToFieldSetType(obj);
        }
        if (this.descriptor.getLiteJavaType() != WireFormat$JavaType.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Object singularToFieldSetType : (List) obj) {
            arrayList.add(singularToFieldSetType(singularToFieldSetType));
        }
        return arrayList;
    }
}
