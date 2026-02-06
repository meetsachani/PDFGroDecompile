package com.google.protobuf;

import oOOO0O0O.o0o00oo0.C6133Oooo00O;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00oo0.oo0o0Oo;

/* renamed from: com.google.protobuf.OooOoo0  reason: case insensitive filesystem */
public final class C5704OooOoo0 implements C6133Oooo00O {
    final C6143OoooO00 enumTypeMap;
    final boolean isPacked;
    final boolean isRepeated;
    final int number;
    final WireFormat$FieldType type;

    public C5704OooOoo0(C6143OoooO00 ooooO00, int i, WireFormat$FieldType wireFormat$FieldType, boolean z, boolean z2) {
        this.enumTypeMap = ooooO00;
        this.number = i;
        this.type = wireFormat$FieldType;
        this.isRepeated = z;
        this.isPacked = z2;
    }

    public C6143OoooO00 getEnumType() {
        return this.enumTypeMap;
    }

    public WireFormat$JavaType getLiteJavaType() {
        return this.type.getJavaType();
    }

    public WireFormat$FieldType getLiteType() {
        return this.type;
    }

    public int getNumber() {
        return this.number;
    }

    public oo0o0Oo internalMergeFrom(oo0o0Oo oo0o0oo, o0O0O00 o0o0o00) {
        return ((C6135Oooo0O0) oo0o0oo).mergeFrom((C5705OooOooO) o0o0o00);
    }

    public boolean isPacked() {
        return this.isPacked;
    }

    public boolean isRepeated() {
        return this.isRepeated;
    }

    public int compareTo(C5704OooOoo0 oooOoo0) {
        return this.number - oooOoo0.number;
    }
}
