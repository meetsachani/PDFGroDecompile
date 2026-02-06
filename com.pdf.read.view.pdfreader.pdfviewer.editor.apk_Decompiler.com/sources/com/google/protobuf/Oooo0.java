package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0o00oo0.C6126OooOoO0;
import oOOO0O0O.o0o00oo0.C6133Oooo00O;
import oOOO0O0O.o0o00oo0.C6151Ooooo00;
import oOOO0O0O.o0o00oo0.C6168o00000oo;
import oOOO0O0O.o0o00oo0.C6182o0000oo;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o0000;
import oOOO0O0O.o0o00oo0.o000O000;
import oOOO0O0O.o0o00oo0.o0O0O00;

public final class Oooo0 implements o0000 {
    private final o0O0O00 defaultInstance;
    private final C6126OooOoO0 extensionSchema;
    private final boolean hasExtensions;
    private final C5718OoooO00 unknownFieldSchema;

    private Oooo0(C5718OoooO00 ooooO00, C6126OooOoO0 oooOoO0, o0O0O00 o0o0o00) {
        this.unknownFieldSchema = ooooO00;
        this.hasExtensions = oooOoO0.hasExtensions(o0o0o00);
        this.extensionSchema = oooOoO0;
        this.defaultInstance = o0o0o00;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(C5718OoooO00 ooooO00, Object obj) {
        return ooooO00.getSerializedSizeAsMessageSet(ooooO00.getFromMessage(obj));
    }

    private <UT, UB, ET extends C6133Oooo00O> void mergeFromHelper(C5718OoooO00 ooooO00, C6126OooOoO0 oooOoO0, Object obj, C6168o00000oo o00000oo, OooOo oooOo) throws IOException {
        OooO0O0 oooO0O0;
        Object builderFromMessage = ooooO00.getBuilderFromMessage(obj);
        C5699OooOo0o mutableExtensions = oooOoO0.getMutableExtensions(obj);
        do {
            try {
                oooO0O0 = (OooO0O0) o00000oo;
                if (oooO0O0.getFieldNumber() == Integer.MAX_VALUE) {
                    ooooO00.setBuilderToMessage(obj, builderFromMessage);
                    return;
                }
            } finally {
                ooooO00.setBuilderToMessage(obj, builderFromMessage);
            }
        } while (parseMessageSetItemOrUnknownField(oooO0O0, oooOo, oooOoO0, mutableExtensions, ooooO00, builderFromMessage));
    }

    public static <T> Oooo0 newSchema(C5718OoooO00 ooooO00, C6126OooOoO0 oooOoO0, o0O0O00 o0o0o00) {
        return new Oooo0(ooooO00, oooOoO0, o0o0o00);
    }

    private <UT, UB, ET extends C6133Oooo00O> boolean parseMessageSetItemOrUnknownField(C6168o00000oo o00000oo, OooOo oooOo, C6126OooOoO0 oooOoO0, C5699OooOo0o oooOo0o, C5718OoooO00 ooooO00, UB ub) throws IOException {
        OooO0O0 oooO0O0 = (OooO0O0) o00000oo;
        int tag = oooO0O0.getTag();
        int i = 0;
        if (tag == C5728OooooO0.MESSAGE_SET_ITEM_TAG) {
            Object obj = null;
            ByteString byteString = null;
            while (oooO0O0.getFieldNumber() != Integer.MAX_VALUE) {
                int tag2 = oooO0O0.getTag();
                if (tag2 == C5728OooooO0.MESSAGE_SET_TYPE_ID_TAG) {
                    i = oooO0O0.readUInt32();
                    obj = oooOoO0.findExtensionByNumber(oooOo, this.defaultInstance, i);
                } else if (tag2 == C5728OooooO0.MESSAGE_SET_MESSAGE_TAG) {
                    if (obj != null) {
                        oooOoO0.parseLengthPrefixedMessageSetItem(oooO0O0, obj, oooOo, oooOo0o);
                    } else {
                        byteString = oooO0O0.readBytes();
                    }
                } else if (!oooO0O0.skipField()) {
                    break;
                }
            }
            if (oooO0O0.getTag() == C5728OooooO0.MESSAGE_SET_ITEM_END_TAG) {
                if (byteString != null) {
                    if (obj != null) {
                        oooOoO0.parseMessageSetItem(byteString, obj, oooOo, oooOo0o);
                    } else {
                        ooooO00.addLengthDelimited(ub, i, byteString);
                    }
                }
                return true;
            }
            throw InvalidProtocolBufferException.invalidEndTag();
        } else if (C5728OooooO0.getTagWireType(tag) != 2) {
            return oooO0O0.skipField();
        } else {
            Object findExtensionByNumber = oooOoO0.findExtensionByNumber(oooOo, this.defaultInstance, C5728OooooO0.getTagFieldNumber(tag));
            if (findExtensionByNumber == null) {
                return ooooO00.mergeOneFieldFrom(ub, oooO0O0, 0);
            }
            oooOoO0.parseLengthPrefixedMessageSetItem(oooO0O0, findExtensionByNumber, oooOo, oooOo0o);
            return true;
        }
    }

    private <UT, UB> void writeUnknownFieldsHelper(C5718OoooO00 ooooO00, Object obj, o000O000 o000o000) throws IOException {
        ooooO00.writeAsMessageSetTo(ooooO00.getFromMessage(obj), o000o000);
    }

    public boolean equals(Object obj, Object obj2) {
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    public int getSerializedSize(Object obj) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(obj).getMessageSetSerializedSize() : unknownFieldsSerializedSize;
    }

    public int hashCode(Object obj) {
        int hashCode = this.unknownFieldSchema.getFromMessage(obj).hashCode();
        return this.hasExtensions ? (hashCode * 53) + this.extensionSchema.getExtensions(obj).hashCode() : hashCode;
    }

    public final boolean isInitialized(Object obj) {
        return this.extensionSchema.getExtensions(obj).isInitialized();
    }

    public void makeImmutable(Object obj) {
        this.unknownFieldSchema.makeImmutable(obj);
        this.extensionSchema.makeImmutable(obj);
    }

    public void mergeFrom(Object obj, Object obj2) {
        C6182o0000oo.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            C6182o0000oo.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    public Object newInstance() {
        o0O0O00 o0o0o00 = this.defaultInstance;
        return o0o0o00 instanceof C5705OooOooO ? ((C5705OooOooO) o0o0o00).newMutableInstance() : o0o0o00.newBuilderForType().buildPartial();
    }

    public void writeTo(Object obj, o000O000 o000o000) throws IOException {
        Iterator<Map.Entry<C6133Oooo00O, Object>> it2 = this.extensionSchema.getExtensions(obj).iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            C5704OooOoo0 oooOoo0 = (C5704OooOoo0) ((C6133Oooo00O) next.getKey());
            if (oooOoo0.getLiteJavaType() != WireFormat$JavaType.MESSAGE || oooOoo0.isRepeated() || oooOoo0.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            } else if (next instanceof C6151Ooooo00) {
                ((OooOO0O) o000o000).writeMessageSetItem(oooOoo0.getNumber(), ((C6151Ooooo00) next).getField().toByteString());
            } else {
                ((OooOO0O) o000o000).writeMessageSetItem(oooOoo0.getNumber(), next.getValue());
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, obj, o000o000);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: com.google.protobuf.OooOoo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void mergeFrom(java.lang.Object r11, byte[] r12, int r13, int r14, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r15) throws java.io.IOException {
        /*
            r10 = this;
            r0 = r11
            com.google.protobuf.OooOooO r0 = (com.google.protobuf.C5705OooOooO) r0
            com.google.protobuf.OoooO0 r1 = r0.unknownFields
            com.google.protobuf.OoooO0 r2 = com.google.protobuf.C5717OoooO0.getDefaultInstance()
            if (r1 != r2) goto L_0x0011
            com.google.protobuf.OoooO0 r1 = com.google.protobuf.C5717OoooO0.newInstance()
            r0.unknownFields = r1
        L_0x0011:
            com.google.protobuf.OooOoOO r11 = (com.google.protobuf.C5702OooOoOO) r11
            com.google.protobuf.OooOo0o r11 = r11.ensureExtensionsAreMutable()
            r0 = 0
            r2 = r0
        L_0x0019:
            if (r13 >= r14) goto L_0x00d7
            int r4 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r12, r13, r15)
            int r13 = r15.int1
            int r3 = com.google.protobuf.C5728OooooO0.MESSAGE_SET_ITEM_TAG
            r5 = 2
            if (r13 == r3) goto L_0x006b
            int r3 = com.google.protobuf.C5728OooooO0.getTagWireType(r13)
            if (r3 != r5) goto L_0x0066
            oOOO0O0O.o0o00oo0.OooOoO0 r2 = r10.extensionSchema
            oOOO0O0O.o0o00oo0.OooOo r3 = r15.extensionRegistry
            oOOO0O0O.o0o00oo0.o0O0O00 r5 = r10.defaultInstance
            int r6 = com.google.protobuf.C5728OooooO0.getTagFieldNumber(r13)
            java.lang.Object r2 = r2.findExtensionByNumber(r3, r5, r6)
            r8 = r2
            com.google.protobuf.OooOoo r8 = (com.google.protobuf.C5703OooOoo) r8
            if (r8 == 0) goto L_0x005c
            oOOO0O0O.o0o00oo0.o00000Oo r13 = oOOO0O0O.o0o00oo0.C6165o00000Oo.getInstance()
            oOOO0O0O.o0o00oo0.o0O0O00 r2 = r8.getMessageDefaultInstance()
            java.lang.Class r2 = r2.getClass()
            oOOO0O0O.o0o00oo0.o0000 r13 = r13.schemaFor(r2)
            int r13 = com.google.protobuf.Wja3o2vx62.decodeMessageField(r13, r12, r4, r14, r15)
            com.google.protobuf.OooOoo0 r2 = r8.descriptor
            java.lang.Object r3 = r15.object1
            r11.setField(r2, r3)
        L_0x005a:
            r2 = r8
            goto L_0x0019
        L_0x005c:
            r2 = r13
            r3 = r12
            r5 = r14
            r6 = r1
            r7 = r15
            int r13 = com.google.protobuf.Wja3o2vx62.decodeUnknownField(r2, r3, r4, r5, r6, r7)
            goto L_0x005a
        L_0x0066:
            int r13 = com.google.protobuf.Wja3o2vx62.skipField(r13, r12, r4, r14, r15)
            goto L_0x0019
        L_0x006b:
            r13 = 0
            r3 = r0
        L_0x006d:
            if (r4 >= r14) goto L_0x00cb
            int r4 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r12, r4, r15)
            int r6 = r15.int1
            int r7 = com.google.protobuf.C5728OooooO0.getTagFieldNumber(r6)
            int r8 = com.google.protobuf.C5728OooooO0.getTagWireType(r6)
            if (r7 == r5) goto L_0x00ac
            r9 = 3
            if (r7 == r9) goto L_0x0083
            goto L_0x00c1
        L_0x0083:
            if (r2 == 0) goto L_0x00a1
            oOOO0O0O.o0o00oo0.o00000Oo r6 = oOOO0O0O.o0o00oo0.C6165o00000Oo.getInstance()
            oOOO0O0O.o0o00oo0.o0O0O00 r7 = r2.getMessageDefaultInstance()
            java.lang.Class r7 = r7.getClass()
            oOOO0O0O.o0o00oo0.o0000 r6 = r6.schemaFor(r7)
            int r4 = com.google.protobuf.Wja3o2vx62.decodeMessageField(r6, r12, r4, r14, r15)
            com.google.protobuf.OooOoo0 r6 = r2.descriptor
            java.lang.Object r7 = r15.object1
            r11.setField(r6, r7)
            goto L_0x006d
        L_0x00a1:
            if (r8 != r5) goto L_0x00c1
            int r4 = com.google.protobuf.Wja3o2vx62.decodeBytes(r12, r4, r15)
            java.lang.Object r3 = r15.object1
            com.google.protobuf.ByteString r3 = (com.google.protobuf.ByteString) r3
            goto L_0x006d
        L_0x00ac:
            if (r8 != 0) goto L_0x00c1
            int r4 = com.google.protobuf.Wja3o2vx62.decodeVarint32(r12, r4, r15)
            int r13 = r15.int1
            oOOO0O0O.o0o00oo0.OooOoO0 r2 = r10.extensionSchema
            oOOO0O0O.o0o00oo0.OooOo r6 = r15.extensionRegistry
            oOOO0O0O.o0o00oo0.o0O0O00 r7 = r10.defaultInstance
            java.lang.Object r2 = r2.findExtensionByNumber(r6, r7, r13)
            com.google.protobuf.OooOoo r2 = (com.google.protobuf.C5703OooOoo) r2
            goto L_0x006d
        L_0x00c1:
            int r7 = com.google.protobuf.C5728OooooO0.MESSAGE_SET_ITEM_END_TAG
            if (r6 != r7) goto L_0x00c6
            goto L_0x00cb
        L_0x00c6:
            int r4 = com.google.protobuf.Wja3o2vx62.skipField(r6, r12, r4, r14, r15)
            goto L_0x006d
        L_0x00cb:
            if (r3 == 0) goto L_0x00d4
            int r13 = com.google.protobuf.C5728OooooO0.makeTag(r13, r5)
            r1.storeField(r13, r3)
        L_0x00d4:
            r13 = r4
            goto L_0x0019
        L_0x00d7:
            if (r13 != r14) goto L_0x00da
            return
        L_0x00da:
            com.google.protobuf.InvalidProtocolBufferException r11 = com.google.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Oooo0.mergeFrom(java.lang.Object, byte[], int, int, oOOO0O0O.o0o00oo0.cWbN6pumKk):void");
    }

    public void mergeFrom(Object obj, C6168o00000oo o00000oo, OooOo oooOo) throws IOException {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, o00000oo, oooOo);
    }
}
