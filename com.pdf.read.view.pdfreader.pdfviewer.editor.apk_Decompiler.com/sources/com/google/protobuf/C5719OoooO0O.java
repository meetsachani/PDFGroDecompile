package com.google.protobuf;

import java.io.IOException;
import oOOO0O0O.o0o00oo0.C6168o00000oo;
import oOOO0O0O.o0o00oo0.o000O000;

/* renamed from: com.google.protobuf.OoooO0O  reason: case insensitive filesystem */
public final class C5719OoooO0O extends C5718OoooO00 {
    public void makeImmutable(Object obj) {
        getFromMessage(obj).makeImmutable();
    }

    public boolean shouldDiscardUnknownFields(C6168o00000oo o00000oo) {
        return false;
    }

    public void addFixed32(C5717OoooO0 ooooO0, int i, int i2) {
        ooooO0.storeField(C5728OooooO0.makeTag(i, 5), Integer.valueOf(i2));
    }

    public void addFixed64(C5717OoooO0 ooooO0, int i, long j) {
        ooooO0.storeField(C5728OooooO0.makeTag(i, 1), Long.valueOf(j));
    }

    public void addGroup(C5717OoooO0 ooooO0, int i, C5717OoooO0 ooooO02) {
        ooooO0.storeField(C5728OooooO0.makeTag(i, 3), ooooO02);
    }

    public void addLengthDelimited(C5717OoooO0 ooooO0, int i, ByteString byteString) {
        ooooO0.storeField(C5728OooooO0.makeTag(i, 2), byteString);
    }

    public void addVarint(C5717OoooO0 ooooO0, int i, long j) {
        ooooO0.storeField(C5728OooooO0.makeTag(i, 0), Long.valueOf(j));
    }

    public C5717OoooO0 getBuilderFromMessage(Object obj) {
        C5717OoooO0 fromMessage = getFromMessage(obj);
        if (fromMessage != C5717OoooO0.getDefaultInstance()) {
            return fromMessage;
        }
        C5717OoooO0 newInstance = C5717OoooO0.newInstance();
        setToMessage(obj, newInstance);
        return newInstance;
    }

    public C5717OoooO0 getFromMessage(Object obj) {
        return ((C5705OooOooO) obj).unknownFields;
    }

    public int getSerializedSize(C5717OoooO0 ooooO0) {
        return ooooO0.getSerializedSize();
    }

    public int getSerializedSizeAsMessageSet(C5717OoooO0 ooooO0) {
        return ooooO0.getSerializedSizeAsMessageSet();
    }

    public C5717OoooO0 merge(C5717OoooO0 ooooO0, C5717OoooO0 ooooO02) {
        if (C5717OoooO0.getDefaultInstance().equals(ooooO02)) {
            return ooooO0;
        }
        if (C5717OoooO0.getDefaultInstance().equals(ooooO0)) {
            return C5717OoooO0.mutableCopyOf(ooooO0, ooooO02);
        }
        return ooooO0.mergeFrom(ooooO02);
    }

    public C5717OoooO0 newBuilder() {
        return C5717OoooO0.newInstance();
    }

    public void setBuilderToMessage(Object obj, C5717OoooO0 ooooO0) {
        setToMessage(obj, ooooO0);
    }

    public void setToMessage(Object obj, C5717OoooO0 ooooO0) {
        ((C5705OooOooO) obj).unknownFields = ooooO0;
    }

    public C5717OoooO0 toImmutable(C5717OoooO0 ooooO0) {
        ooooO0.makeImmutable();
        return ooooO0;
    }

    public void writeAsMessageSetTo(C5717OoooO0 ooooO0, o000O000 o000o000) throws IOException {
        ooooO0.writeAsMessageSetTo(o000o000);
    }

    public void writeTo(C5717OoooO0 ooooO0, o000O000 o000o000) throws IOException {
        ooooO0.writeTo(o000o000);
    }
}
