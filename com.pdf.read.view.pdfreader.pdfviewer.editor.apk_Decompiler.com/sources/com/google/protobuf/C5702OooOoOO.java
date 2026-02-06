package com.google.protobuf;

import java.io.IOException;
import oOOO0O0O.o0o00oo0.C6138Oooo0o0;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.OooOo00;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00oo0.oo0o0Oo;

/* renamed from: com.google.protobuf.OooOoOO  reason: case insensitive filesystem */
public abstract class C5702OooOoOO extends C5705OooOooO implements C6138Oooo0o0 {
    protected C5699OooOo0o extensions = C5699OooOo0o.emptySet();

    private void eagerlyMergeMessageSetExtension(OyIbF7L6XB oyIbF7L6XB, C5703OooOoo oooOoo, OooOo oooOo, int i) throws IOException {
        parseExtension(oyIbF7L6XB, oooOo, oooOoo, C5728OooooO0.makeTag(i, 2), i);
    }

    private void mergeMessageSetExtensionFromBytes(ByteString byteString, OooOo oooOo, C5703OooOoo oooOoo) throws IOException {
        o0O0O00 o0o0o00 = (o0O0O00) this.extensions.getField(oooOoo.descriptor);
        oo0o0Oo builder = o0o0o00 != null ? o0o0o00.toBuilder() : null;
        if (builder == null) {
            builder = oooOoo.getMessageDefaultInstance().newBuilderForType();
        }
        builder.mergeFrom(byteString, oooOo);
        ensureExtensionsAreMutable().setField(oooOoo.descriptor, oooOoo.singularToFieldSetType(builder.build()));
    }

    private <MessageType extends o0O0O00> void mergeMessageSetExtensionFromCodedStream(MessageType messagetype, OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
        int i = 0;
        ByteString byteString = null;
        C5703OooOoo oooOoo = null;
        while (true) {
            int readTag = oyIbF7L6XB.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == C5728OooooO0.MESSAGE_SET_TYPE_ID_TAG) {
                i = oyIbF7L6XB.readUInt32();
                if (i != 0) {
                    oooOoo = oooOo.findLiteExtensionByNumber(messagetype, i);
                }
            } else if (readTag == C5728OooooO0.MESSAGE_SET_MESSAGE_TAG) {
                if (i == 0 || oooOoo == null) {
                    byteString = oyIbF7L6XB.readBytes();
                } else {
                    eagerlyMergeMessageSetExtension(oyIbF7L6XB, oooOoo, oooOo, i);
                    byteString = null;
                }
            } else if (!oyIbF7L6XB.skipField(readTag)) {
                break;
            }
        }
        oyIbF7L6XB.checkLastTagWas(C5728OooooO0.MESSAGE_SET_ITEM_END_TAG);
        if (byteString != null && i != 0) {
            if (oooOoo != null) {
                mergeMessageSetExtensionFromBytes(byteString, oooOo, oooOoo);
            } else {
                mergeLengthDelimitedField(i, byteString);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d0, code lost:
        r9 = (oOOO0O0O.o0o00oo0.o0O0O00) r5.extensions.getField(r8.descriptor);
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean parseExtension(com.google.protobuf.OyIbF7L6XB r6, oOOO0O0O.o0o00oo0.OooOo r7, com.google.protobuf.C5703OooOoo r8, int r9, int r10) throws java.io.IOException {
        /*
            r5 = this;
            int r0 = com.google.protobuf.C5728OooooO0.getTagWireType(r9)
            r1 = 1
            r2 = 0
            if (r8 != 0) goto L_0x000b
        L_0x0008:
            r0 = r1
            r3 = r2
            goto L_0x0036
        L_0x000b:
            com.google.protobuf.OooOoo0 r3 = r8.descriptor
            com.google.protobuf.WireFormat$FieldType r3 = r3.getLiteType()
            int r3 = com.google.protobuf.C5699OooOo0o.getWireFormatForFieldType(r3, r2)
            if (r0 != r3) goto L_0x001a
            r0 = r2
            r3 = r0
            goto L_0x0036
        L_0x001a:
            com.google.protobuf.OooOoo0 r3 = r8.descriptor
            boolean r4 = r3.isRepeated
            if (r4 == 0) goto L_0x0008
            com.google.protobuf.WireFormat$FieldType r3 = r3.type
            boolean r3 = r3.isPackable()
            if (r3 == 0) goto L_0x0008
            com.google.protobuf.OooOoo0 r3 = r8.descriptor
            com.google.protobuf.WireFormat$FieldType r3 = r3.getLiteType()
            int r3 = com.google.protobuf.C5699OooOo0o.getWireFormatForFieldType(r3, r1)
            if (r0 != r3) goto L_0x0008
            r3 = r1
            r0 = r2
        L_0x0036:
            if (r0 == 0) goto L_0x003d
            boolean r6 = r5.parseUnknownField(r9, r6)
            return r6
        L_0x003d:
            r5.ensureExtensionsAreMutable()
            if (r3 == 0) goto L_0x0094
            int r7 = r6.readRawVarint32()
            int r7 = r6.pushLimit(r7)
            com.google.protobuf.OooOoo0 r9 = r8.descriptor
            com.google.protobuf.WireFormat$FieldType r9 = r9.getLiteType()
            com.google.protobuf.WireFormat$FieldType r10 = com.google.protobuf.WireFormat$FieldType.ENUM
            if (r9 != r10) goto L_0x0077
        L_0x0054:
            int r9 = r6.getBytesUntilLimit()
            if (r9 <= 0) goto L_0x008f
            int r9 = r6.readEnum()
            com.google.protobuf.OooOoo0 r10 = r8.descriptor
            oOOO0O0O.o0o00oo0.OoooO00 r10 = r10.getEnumType()
            oOOO0O0O.o0o00oo0.Oooo r9 = r10.findValueByNumber(r9)
            if (r9 != 0) goto L_0x006b
            return r1
        L_0x006b:
            com.google.protobuf.OooOo0o r10 = r5.extensions
            com.google.protobuf.OooOoo0 r0 = r8.descriptor
            java.lang.Object r9 = r8.singularToFieldSetType(r9)
            r10.addRepeatedField(r0, r9)
            goto L_0x0054
        L_0x0077:
            int r9 = r6.getBytesUntilLimit()
            if (r9 <= 0) goto L_0x008f
            com.google.protobuf.OooOoo0 r9 = r8.descriptor
            com.google.protobuf.WireFormat$FieldType r9 = r9.getLiteType()
            java.lang.Object r9 = com.google.protobuf.C5699OooOo0o.readPrimitiveField(r6, r9, r2)
            com.google.protobuf.OooOo0o r10 = r5.extensions
            com.google.protobuf.OooOoo0 r0 = r8.descriptor
            r10.addRepeatedField(r0, r9)
            goto L_0x0077
        L_0x008f:
            r6.popLimit(r7)
            goto L_0x0124
        L_0x0094:
            int[] r9 = com.google.protobuf.C5701OooOoO0.$SwitchMap$com$google$protobuf$WireFormat$JavaType
            com.google.protobuf.OooOoo0 r0 = r8.descriptor
            com.google.protobuf.WireFormat$JavaType r0 = r0.getLiteJavaType()
            int r0 = r0.ordinal()
            r9 = r9[r0]
            if (r9 == r1) goto L_0x00c8
            r7 = 2
            if (r9 == r7) goto L_0x00b2
            com.google.protobuf.OooOoo0 r7 = r8.descriptor
            com.google.protobuf.WireFormat$FieldType r7 = r7.getLiteType()
            java.lang.Object r6 = com.google.protobuf.C5699OooOo0o.readPrimitiveField(r6, r7, r2)
            goto L_0x0105
        L_0x00b2:
            int r6 = r6.readEnum()
            com.google.protobuf.OooOoo0 r7 = r8.descriptor
            oOOO0O0O.o0o00oo0.OoooO00 r7 = r7.getEnumType()
            oOOO0O0O.o0o00oo0.Oooo r7 = r7.findValueByNumber(r6)
            if (r7 != 0) goto L_0x00c6
            r5.mergeVarintField(r10, r6)
            return r1
        L_0x00c6:
            r6 = r7
            goto L_0x0105
        L_0x00c8:
            com.google.protobuf.OooOoo0 r9 = r8.descriptor
            boolean r9 = r9.isRepeated()
            if (r9 != 0) goto L_0x00e1
            com.google.protobuf.OooOo0o r9 = r5.extensions
            com.google.protobuf.OooOoo0 r10 = r8.descriptor
            java.lang.Object r9 = r9.getField(r10)
            oOOO0O0O.o0o00oo0.o0O0O00 r9 = (oOOO0O0O.o0o00oo0.o0O0O00) r9
            if (r9 == 0) goto L_0x00e1
            oOOO0O0O.o0o00oo0.oo0o0Oo r9 = r9.toBuilder()
            goto L_0x00e2
        L_0x00e1:
            r9 = 0
        L_0x00e2:
            if (r9 != 0) goto L_0x00ec
            oOOO0O0O.o0o00oo0.o0O0O00 r9 = r8.getMessageDefaultInstance()
            oOOO0O0O.o0o00oo0.oo0o0Oo r9 = r9.newBuilderForType()
        L_0x00ec:
            com.google.protobuf.OooOoo0 r10 = r8.descriptor
            com.google.protobuf.WireFormat$FieldType r10 = r10.getLiteType()
            com.google.protobuf.WireFormat$FieldType r0 = com.google.protobuf.WireFormat$FieldType.GROUP
            if (r10 != r0) goto L_0x00fe
            int r10 = r8.getNumber()
            r6.readGroup((int) r10, (oOOO0O0O.o0o00oo0.oo0o0Oo) r9, (oOOO0O0O.o0o00oo0.OooOo) r7)
            goto L_0x0101
        L_0x00fe:
            r6.readMessage((oOOO0O0O.o0o00oo0.oo0o0Oo) r9, (oOOO0O0O.o0o00oo0.OooOo) r7)
        L_0x0101:
            oOOO0O0O.o0o00oo0.o0O0O00 r6 = r9.build()
        L_0x0105:
            com.google.protobuf.OooOoo0 r7 = r8.descriptor
            boolean r7 = r7.isRepeated()
            if (r7 == 0) goto L_0x0119
            com.google.protobuf.OooOo0o r7 = r5.extensions
            com.google.protobuf.OooOoo0 r9 = r8.descriptor
            java.lang.Object r6 = r8.singularToFieldSetType(r6)
            r7.addRepeatedField(r9, r6)
            goto L_0x0124
        L_0x0119:
            com.google.protobuf.OooOo0o r7 = r5.extensions
            com.google.protobuf.OooOoo0 r9 = r8.descriptor
            java.lang.Object r6 = r8.singularToFieldSetType(r6)
            r7.setField(r9, r6)
        L_0x0124:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5702OooOoOO.parseExtension(com.google.protobuf.OyIbF7L6XB, oOOO0O0O.o0o00oo0.OooOo, com.google.protobuf.OooOoo, int, int):boolean");
    }

    private void verifyExtensionContainingType(C5703OooOoo oooOoo) {
        if (oooOoo.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public C5699OooOo0o ensureExtensionsAreMutable() {
        if (this.extensions.isImmutable()) {
            this.extensions = this.extensions.clone();
        }
        return this.extensions;
    }

    public boolean extensionsAreInitialized() {
        return this.extensions.isInitialized();
    }

    public int extensionsSerializedSize() {
        return this.extensions.getSerializedSize();
    }

    public int extensionsSerializedSizeAsMessageSet() {
        return this.extensions.getMessageSetSerializedSize();
    }

    public /* bridge */ /* synthetic */ o0O0O00 getDefaultInstanceForType() {
        return getDefaultInstanceForType();
    }

    public final <Type> Type getExtension(OooOo00 oooOo00) {
        C5703OooOoo access$000 = C5705OooOooO.checkIsLite(oooOo00);
        verifyExtensionContainingType(access$000);
        Object field = this.extensions.getField(access$000.descriptor);
        if (field == null) {
            return access$000.defaultValue;
        }
        return access$000.fromFieldSetType(field);
    }

    public final <Type> int getExtensionCount(OooOo00 oooOo00) {
        C5703OooOoo access$000 = C5705OooOooO.checkIsLite(oooOo00);
        verifyExtensionContainingType(access$000);
        return this.extensions.getRepeatedFieldCount(access$000.descriptor);
    }

    public final <Type> boolean hasExtension(OooOo00 oooOo00) {
        C5703OooOoo access$000 = C5705OooOooO.checkIsLite(oooOo00);
        verifyExtensionContainingType(access$000);
        return this.extensions.hasField(access$000.descriptor);
    }

    public final void mergeExtensionFields(C5702OooOoOO oooOoOO) {
        if (this.extensions.isImmutable()) {
            this.extensions = this.extensions.clone();
        }
        this.extensions.mergeFrom(oooOoOO.extensions);
    }

    public /* bridge */ /* synthetic */ oo0o0Oo newBuilderForType() {
        return newBuilderForType();
    }

    public C5700OooOoO newExtensionWriter() {
        return new C5700OooOoO(this, false, (C5701OooOoO0) null);
    }

    public C5700OooOoO newMessageSetExtensionWriter() {
        return new C5700OooOoO(this, true, (C5701OooOoO0) null);
    }

    public <MessageType extends o0O0O00> boolean parseUnknownField(MessageType messagetype, OyIbF7L6XB oyIbF7L6XB, OooOo oooOo, int i) throws IOException {
        int tagFieldNumber = C5728OooooO0.getTagFieldNumber(i);
        return parseExtension(oyIbF7L6XB, oooOo, oooOo.findLiteExtensionByNumber(messagetype, tagFieldNumber), i, tagFieldNumber);
    }

    public <MessageType extends o0O0O00> boolean parseUnknownFieldAsMessageSet(MessageType messagetype, OyIbF7L6XB oyIbF7L6XB, OooOo oooOo, int i) throws IOException {
        if (i != C5728OooooO0.MESSAGE_SET_ITEM_TAG) {
            return C5728OooooO0.getTagWireType(i) == 2 ? parseUnknownField(messagetype, oyIbF7L6XB, oooOo, i) : oyIbF7L6XB.skipField(i);
        }
        mergeMessageSetExtensionFromCodedStream(messagetype, oyIbF7L6XB, oooOo);
        return true;
    }

    public /* bridge */ /* synthetic */ oo0o0Oo toBuilder() {
        return toBuilder();
    }

    public final <Type> Type getExtension(OooOo00 oooOo00, int i) {
        C5703OooOoo access$000 = C5705OooOooO.checkIsLite(oooOo00);
        verifyExtensionContainingType(access$000);
        return access$000.singularFromFieldSetType(this.extensions.getRepeatedField(access$000.descriptor, i));
    }
}
