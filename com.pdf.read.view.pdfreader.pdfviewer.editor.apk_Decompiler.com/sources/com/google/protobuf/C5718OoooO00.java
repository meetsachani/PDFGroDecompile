package com.google.protobuf;

import java.io.IOException;
import oOOO0O0O.o0o00oo0.C6168o00000oo;
import oOOO0O0O.o0o00oo0.o000O000;

/* renamed from: com.google.protobuf.OoooO00  reason: case insensitive filesystem */
public abstract class C5718OoooO00 {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void mergeFrom(java.lang.Object r4, oOOO0O0O.o0o00oo0.C6168o00000oo r5, int r6) throws java.io.IOException {
        /*
            r3 = this;
        L_0x0000:
            r0 = r5
            com.google.protobuf.OooO0O0 r0 = (com.google.protobuf.OooO0O0) r0
            int r1 = r0.getFieldNumber()
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r2) goto L_0x0012
            boolean r0 = r3.mergeOneFieldFrom(r4, r0, r6)
            if (r0 != 0) goto L_0x0000
        L_0x0012:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5718OoooO00.mergeFrom(java.lang.Object, oOOO0O0O.o0o00oo0.o00000oo, int):void");
    }

    public abstract void addFixed32(Object obj, int i, int i2);

    public abstract void addFixed64(Object obj, int i, long j);

    public abstract void addGroup(Object obj, int i, Object obj2);

    public abstract void addLengthDelimited(Object obj, int i, ByteString byteString);

    public abstract void addVarint(Object obj, int i, long j);

    public abstract Object getBuilderFromMessage(Object obj);

    public abstract Object getFromMessage(Object obj);

    public abstract int getSerializedSize(Object obj);

    public abstract int getSerializedSizeAsMessageSet(Object obj);

    public abstract void makeImmutable(Object obj);

    public abstract Object merge(Object obj, Object obj2);

    public final boolean mergeOneFieldFrom(Object obj, C6168o00000oo o00000oo, int i) throws IOException {
        OooO0O0 oooO0O0 = (OooO0O0) o00000oo;
        int tag = oooO0O0.getTag();
        int tagFieldNumber = C5728OooooO0.getTagFieldNumber(tag);
        int tagWireType = C5728OooooO0.getTagWireType(tag);
        if (tagWireType == 0) {
            addVarint(obj, tagFieldNumber, oooO0O0.readInt64());
            return true;
        } else if (tagWireType == 1) {
            addFixed64(obj, tagFieldNumber, oooO0O0.readFixed64());
            return true;
        } else if (tagWireType == 2) {
            addLengthDelimited(obj, tagFieldNumber, oooO0O0.readBytes());
            return true;
        } else if (tagWireType == 3) {
            Object newBuilder = newBuilder();
            int makeTag = C5728OooooO0.makeTag(tagFieldNumber, 4);
            int i2 = i + 1;
            if (i2 < recursionLimit) {
                mergeFrom(newBuilder, oooO0O0, i2);
                if (makeTag == oooO0O0.getTag()) {
                    addGroup(obj, tagFieldNumber, toImmutable(newBuilder));
                    return true;
                }
                throw InvalidProtocolBufferException.invalidEndTag();
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        } else if (tagWireType == 4) {
            return false;
        } else {
            if (tagWireType == 5) {
                addFixed32(obj, tagFieldNumber, oooO0O0.readFixed32());
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public abstract Object newBuilder();

    public abstract void setBuilderToMessage(Object obj, Object obj2);

    public void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    public abstract void setToMessage(Object obj, Object obj2);

    public abstract boolean shouldDiscardUnknownFields(C6168o00000oo o00000oo);

    public abstract Object toImmutable(Object obj);

    public abstract void writeAsMessageSetTo(Object obj, o000O000 o000o000) throws IOException;

    public abstract void writeTo(Object obj, o000O000 o000o000) throws IOException;
}
