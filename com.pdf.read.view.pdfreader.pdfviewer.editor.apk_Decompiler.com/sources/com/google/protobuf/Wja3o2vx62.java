package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import oOOO0O0O.o0o00oo0.C6121OooOOoo;
import oOOO0O0O.o0o00oo0.C6134Oooo00o;
import oOOO0O0O.o0o00oo0.C6137Oooo0o;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6162cWbN6pumKk;
import oOOO0O0O.o0o00oo0.SJowARcXwM;
import oOOO0O0O.o0o00oo0.o0000;
import oOOO0O0O.o0o00oo0.o00Oo0;
import oOOO0O0O.o0o00oo0.o0O0O00;

public final class Wja3o2vx62 {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    private Wja3o2vx62() {
    }

    private static void checkRecursionLimit(int i) throws InvalidProtocolBufferException {
        if (i >= recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    public static int decodeBoolList(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) ooooOOo;
        int decodeVarint64 = decodeVarint64(bArr, i2, cwbn6pumkk);
        sJowARcXwM.addBoolean(cwbn6pumkk.long1 != 0);
        while (decodeVarint64 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeVarint64, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            decodeVarint64 = decodeVarint64(bArr, decodeVarint32, cwbn6pumkk);
            sJowARcXwM.addBoolean(cwbn6pumkk.long1 != 0);
        }
        return decodeVarint64;
    }

    public static int decodeBytes(byte[] bArr, int i, C6162cWbN6pumKk cwbn6pumkk) throws InvalidProtocolBufferException {
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i2 > bArr.length - decodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (i2 == 0) {
            cwbn6pumkk.object1 = ByteString.EMPTY;
            return decodeVarint32;
        } else {
            cwbn6pumkk.object1 = ByteString.copyFrom(bArr, decodeVarint32, i2);
            return decodeVarint32 + i2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x004d A[EDGE_INSN: B:30:0x004d->B:22:0x004d ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int decodeBytesList(int r2, byte[] r3, int r4, int r5, oOOO0O0O.o0o00oo0.C6147OoooOOo r6, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r7) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            int r4 = decodeVarint32(r3, r4, r7)
            int r0 = r7.int1
            if (r0 < 0) goto L_0x0053
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x004e
            if (r0 != 0) goto L_0x0014
            com.google.protobuf.ByteString r0 = com.google.protobuf.ByteString.EMPTY
            r6.add(r0)
            goto L_0x001c
        L_0x0014:
            com.google.protobuf.ByteString r1 = com.google.protobuf.ByteString.copyFrom(r3, r4, r0)
            r6.add(r1)
        L_0x001b:
            int r4 = r4 + r0
        L_0x001c:
            if (r4 >= r5) goto L_0x004d
            int r0 = decodeVarint32(r3, r4, r7)
            int r1 = r7.int1
            if (r2 == r1) goto L_0x0027
            goto L_0x004d
        L_0x0027:
            int r4 = decodeVarint32(r3, r0, r7)
            int r0 = r7.int1
            if (r0 < 0) goto L_0x0048
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x0043
            if (r0 != 0) goto L_0x003b
            com.google.protobuf.ByteString r0 = com.google.protobuf.ByteString.EMPTY
            r6.add(r0)
            goto L_0x001c
        L_0x003b:
            com.google.protobuf.ByteString r1 = com.google.protobuf.ByteString.copyFrom(r3, r4, r0)
            r6.add(r1)
            goto L_0x001b
        L_0x0043:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L_0x0048:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        L_0x004d:
            return r4
        L_0x004e:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L_0x0053:
            com.google.protobuf.InvalidProtocolBufferException r2 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Wja3o2vx62.decodeBytesList(int, byte[], int, int, oOOO0O0O.o0o00oo0.OoooOOo, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    public static double decodeDouble(byte[] bArr, int i) {
        return Double.longBitsToDouble(decodeFixed64(bArr, i));
    }

    public static int decodeDoubleList(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        C6121OooOOoo oooOOoo = (C6121OooOOoo) ooooOOo;
        oooOOoo.addDouble(decodeDouble(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            oooOOoo.addDouble(decodeDouble(bArr, decodeVarint32));
            i4 = decodeVarint32 + 8;
        }
        return i4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01fa, code lost:
        r10 = r10 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0205, code lost:
        r10 = r10 + 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int decodeExtension(int r8, byte[] r9, int r10, int r11, com.google.protobuf.C5702OooOoOO r12, com.google.protobuf.C5703OooOoo r13, com.google.protobuf.C5718OoooO00 r14, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r15) throws java.io.IOException {
        /*
            com.google.protobuf.OooOo0o r0 = r12.extensions
            int r2 = r8 >>> 3
            com.google.protobuf.OooOoo0 r8 = r13.descriptor
            boolean r8 = r8.isRepeated()
            if (r8 == 0) goto L_0x00ea
            com.google.protobuf.OooOoo0 r8 = r13.descriptor
            boolean r8 = r8.isPacked()
            if (r8 == 0) goto L_0x00ea
            int[] r8 = com.google.protobuf.HISPj7KHQ7.$SwitchMap$com$google$protobuf$WireFormat$FieldType
            com.google.protobuf.WireFormat$FieldType r11 = r13.getLiteType()
            int r11 = r11.ordinal()
            r8 = r8[r11]
            switch(r8) {
                case 1: goto L_0x00da;
                case 2: goto L_0x00ca;
                case 3: goto L_0x00ba;
                case 4: goto L_0x00ba;
                case 5: goto L_0x00aa;
                case 6: goto L_0x00aa;
                case 7: goto L_0x009a;
                case 8: goto L_0x009a;
                case 9: goto L_0x008a;
                case 10: goto L_0x008a;
                case 11: goto L_0x007a;
                case 12: goto L_0x006a;
                case 13: goto L_0x005a;
                case 14: goto L_0x003d;
                default: goto L_0x0023;
            }
        L_0x0023:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Type cannot be packed: "
            r9.<init>(r10)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            com.google.protobuf.WireFormat$FieldType r10 = r10.getLiteType()
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x003d:
            oOOO0O0O.o0o00oo0.Oooo0o r8 = new oOOO0O0O.o0o00oo0.Oooo0o
            r8.<init>()
            int r9 = decodePackedVarint32List(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            oOOO0O0O.o0o00oo0.OoooO00 r4 = r10.getEnumType()
            r5 = 0
            r1 = r12
            r3 = r8
            r6 = r14
            oOOO0O0O.o0o00oo0.C6182o0000oo.filterUnknownEnumList((java.lang.Object) r1, (int) r2, (java.util.List<java.lang.Integer>) r3, (oOOO0O0O.o0o00oo0.C6143OoooO00) r4, r5, (com.google.protobuf.C5718OoooO00) r6)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x005a:
            oOOO0O0O.o0o00oo0.o00Oo0 r8 = new oOOO0O0O.o0o00oo0.o00Oo0
            r8.<init>()
            int r9 = decodePackedSInt64List(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x006a:
            oOOO0O0O.o0o00oo0.Oooo0o r8 = new oOOO0O0O.o0o00oo0.Oooo0o
            r8.<init>()
            int r9 = decodePackedSInt32List(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x007a:
            oOOO0O0O.o0o00oo0.SJowARcXwM r8 = new oOOO0O0O.o0o00oo0.SJowARcXwM
            r8.<init>()
            int r9 = decodePackedBoolList(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x008a:
            oOOO0O0O.o0o00oo0.Oooo0o r8 = new oOOO0O0O.o0o00oo0.Oooo0o
            r8.<init>()
            int r9 = decodePackedFixed32List(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x009a:
            oOOO0O0O.o0o00oo0.o00Oo0 r8 = new oOOO0O0O.o0o00oo0.o00Oo0
            r8.<init>()
            int r9 = decodePackedFixed64List(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x00aa:
            oOOO0O0O.o0o00oo0.Oooo0o r8 = new oOOO0O0O.o0o00oo0.Oooo0o
            r8.<init>()
            int r9 = decodePackedVarint32List(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x00ba:
            oOOO0O0O.o0o00oo0.o00Oo0 r8 = new oOOO0O0O.o0o00oo0.o00Oo0
            r8.<init>()
            int r9 = decodePackedVarint64List(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x00ca:
            oOOO0O0O.o0o00oo0.Oooo00o r8 = new oOOO0O0O.o0o00oo0.Oooo00o
            r8.<init>()
            int r9 = decodePackedFloatList(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x00da:
            oOOO0O0O.o0o00oo0.OooOOoo r8 = new oOOO0O0O.o0o00oo0.OooOOoo
            r8.<init>()
            int r9 = decodePackedDoubleList(r9, r10, r8, r15)
            com.google.protobuf.OooOoo0 r10 = r13.descriptor
            r0.setField(r10, r8)
            goto L_0x0242
        L_0x00ea:
            com.google.protobuf.WireFormat$FieldType r8 = r13.getLiteType()
            com.google.protobuf.WireFormat$FieldType r1 = com.google.protobuf.WireFormat$FieldType.ENUM
            r3 = 0
            if (r8 != r1) goto L_0x0113
            int r10 = decodeVarint32(r9, r10, r15)
            com.google.protobuf.OooOoo0 r8 = r13.descriptor
            oOOO0O0O.o0o00oo0.OoooO00 r8 = r8.getEnumType()
            int r9 = r15.int1
            oOOO0O0O.o0o00oo0.Oooo r8 = r8.findValueByNumber(r9)
            if (r8 != 0) goto L_0x010b
            int r8 = r15.int1
            oOOO0O0O.o0o00oo0.C6182o0000oo.storeUnknownEnum(r12, r2, r8, r3, r14)
            return r10
        L_0x010b:
            int r8 = r15.int1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            goto L_0x0230
        L_0x0113:
            int[] r8 = com.google.protobuf.HISPj7KHQ7.$SwitchMap$com$google$protobuf$WireFormat$FieldType
            com.google.protobuf.WireFormat$FieldType r12 = r13.getLiteType()
            int r12 = r12.ordinal()
            r8 = r8[r12]
            switch(r8) {
                case 1: goto L_0x0227;
                case 2: goto L_0x021e;
                case 3: goto L_0x0213;
                case 4: goto L_0x0213;
                case 5: goto L_0x0208;
                case 6: goto L_0x0208;
                case 7: goto L_0x01fd;
                case 8: goto L_0x01fd;
                case 9: goto L_0x01f2;
                case 10: goto L_0x01f2;
                case 11: goto L_0x01de;
                case 12: goto L_0x01cf;
                case 13: goto L_0x01c0;
                case 14: goto L_0x01b8;
                case 15: goto L_0x01b0;
                case 16: goto L_0x01a8;
                case 17: goto L_0x0161;
                case 18: goto L_0x0124;
                default: goto L_0x0122;
            }
        L_0x0122:
            goto L_0x0230
        L_0x0124:
            oOOO0O0O.o0o00oo0.o00000Oo r8 = oOOO0O0O.o0o00oo0.C6165o00000Oo.getInstance()
            oOOO0O0O.o0o00oo0.o0O0O00 r12 = r13.getMessageDefaultInstance()
            java.lang.Class r12 = r12.getClass()
            oOOO0O0O.o0o00oo0.o0000 r2 = r8.schemaFor(r12)
            boolean r8 = r13.isRepeated()
            if (r8 == 0) goto L_0x0146
            int r8 = decodeMessageField(r2, r9, r10, r11, r15)
            com.google.protobuf.OooOoo0 r9 = r13.descriptor
            java.lang.Object r10 = r15.object1
            r0.addRepeatedField(r9, r10)
            goto L_0x0160
        L_0x0146:
            com.google.protobuf.OooOoo0 r8 = r13.descriptor
            java.lang.Object r8 = r0.getField(r8)
            if (r8 != 0) goto L_0x0157
            java.lang.Object r8 = r2.newInstance()
            com.google.protobuf.OooOoo0 r12 = r13.descriptor
            r0.setField(r12, r8)
        L_0x0157:
            r1 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r15
            int r8 = mergeMessageField(r1, r2, r3, r4, r5, r6)
        L_0x0160:
            return r8
        L_0x0161:
            int r8 = r2 << 3
            r6 = r8 | 4
            oOOO0O0O.o0o00oo0.o00000Oo r8 = oOOO0O0O.o0o00oo0.C6165o00000Oo.getInstance()
            oOOO0O0O.o0o00oo0.o0O0O00 r12 = r13.getMessageDefaultInstance()
            java.lang.Class r12 = r12.getClass()
            oOOO0O0O.o0o00oo0.o0000 r2 = r8.schemaFor(r12)
            boolean r8 = r13.isRepeated()
            if (r8 == 0) goto L_0x018d
            r1 = r2
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r6
            r6 = r15
            int r8 = decodeGroupField(r1, r2, r3, r4, r5, r6)
            com.google.protobuf.OooOoo0 r9 = r13.descriptor
            java.lang.Object r10 = r15.object1
            r0.addRepeatedField(r9, r10)
            goto L_0x01a7
        L_0x018d:
            com.google.protobuf.OooOoo0 r8 = r13.descriptor
            java.lang.Object r8 = r0.getField(r8)
            if (r8 != 0) goto L_0x019e
            java.lang.Object r8 = r2.newInstance()
            com.google.protobuf.OooOoo0 r12 = r13.descriptor
            r0.setField(r12, r8)
        L_0x019e:
            r1 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r15
            int r8 = mergeGroupField(r1, r2, r3, r4, r5, r6, r7)
        L_0x01a7:
            return r8
        L_0x01a8:
            int r10 = decodeString(r9, r10, r15)
            java.lang.Object r3 = r15.object1
            goto L_0x0230
        L_0x01b0:
            int r10 = decodeBytes(r9, r10, r15)
            java.lang.Object r3 = r15.object1
            goto L_0x0230
        L_0x01b8:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Shouldn't reach here."
            r8.<init>(r9)
            throw r8
        L_0x01c0:
            int r10 = decodeVarint64(r9, r10, r15)
            long r8 = r15.long1
            long r8 = com.google.protobuf.OyIbF7L6XB.decodeZigZag64(r8)
            java.lang.Long r3 = java.lang.Long.valueOf(r8)
            goto L_0x0230
        L_0x01cf:
            int r10 = decodeVarint32(r9, r10, r15)
            int r8 = r15.int1
            int r8 = com.google.protobuf.OyIbF7L6XB.decodeZigZag32(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            goto L_0x0230
        L_0x01de:
            int r10 = decodeVarint64(r9, r10, r15)
            long r8 = r15.long1
            r11 = 0
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L_0x01ec
            r8 = 1
            goto L_0x01ed
        L_0x01ec:
            r8 = 0
        L_0x01ed:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r8)
            goto L_0x0230
        L_0x01f2:
            int r8 = decodeFixed32(r9, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
        L_0x01fa:
            int r10 = r10 + 4
            goto L_0x0230
        L_0x01fd:
            long r8 = decodeFixed64(r9, r10)
            java.lang.Long r3 = java.lang.Long.valueOf(r8)
        L_0x0205:
            int r10 = r10 + 8
            goto L_0x0230
        L_0x0208:
            int r10 = decodeVarint32(r9, r10, r15)
            int r8 = r15.int1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            goto L_0x0230
        L_0x0213:
            int r10 = decodeVarint64(r9, r10, r15)
            long r8 = r15.long1
            java.lang.Long r3 = java.lang.Long.valueOf(r8)
            goto L_0x0230
        L_0x021e:
            float r8 = decodeFloat(r9, r10)
            java.lang.Float r3 = java.lang.Float.valueOf(r8)
            goto L_0x01fa
        L_0x0227:
            double r8 = decodeDouble(r9, r10)
            java.lang.Double r3 = java.lang.Double.valueOf(r8)
            goto L_0x0205
        L_0x0230:
            boolean r8 = r13.isRepeated()
            if (r8 == 0) goto L_0x023c
            com.google.protobuf.OooOoo0 r8 = r13.descriptor
            r0.addRepeatedField(r8, r3)
            goto L_0x0241
        L_0x023c:
            com.google.protobuf.OooOoo0 r8 = r13.descriptor
            r0.setField(r8, r3)
        L_0x0241:
            r9 = r10
        L_0x0242:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Wja3o2vx62.decodeExtension(int, byte[], int, int, com.google.protobuf.OooOoOO, com.google.protobuf.OooOoo, com.google.protobuf.OoooO00, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    public static int decodeExtensionOrUnknownField(int i, byte[] bArr, int i2, int i3, Object obj, o0O0O00 o0o0o00, C5718OoooO00 ooooO00, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        C5703OooOoo findLiteExtensionByNumber = cwbn6pumkk.extensionRegistry.findLiteExtensionByNumber(o0o0o00, i >>> 3);
        if (findLiteExtensionByNumber == null) {
            return decodeUnknownField(i, bArr, i2, i3, C5709Oooo00o.getMutableUnknownFields(obj), cwbn6pumkk);
        }
        C5702OooOoOO oooOoOO = (C5702OooOoOO) obj;
        oooOoOO.ensureExtensionsAreMutable();
        return decodeExtension(i, bArr, i2, i3, oooOoOO, findLiteExtensionByNumber, ooooO00, cwbn6pumkk);
    }

    public static int decodeFixed32(byte[] bArr, int i) {
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public static int decodeFixed32List(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        C6137Oooo0o oooo0o = (C6137Oooo0o) ooooOOo;
        oooo0o.addInt(decodeFixed32(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            oooo0o.addInt(decodeFixed32(bArr, decodeVarint32));
            i4 = decodeVarint32 + 4;
        }
        return i4;
    }

    public static long decodeFixed64(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int decodeFixed64List(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        o00Oo0 o00oo0 = (o00Oo0) ooooOOo;
        o00oo0.addLong(decodeFixed64(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            o00oo0.addLong(decodeFixed64(bArr, decodeVarint32));
            i4 = decodeVarint32 + 8;
        }
        return i4;
    }

    public static float decodeFloat(byte[] bArr, int i) {
        return Float.intBitsToFloat(decodeFixed32(bArr, i));
    }

    public static int decodeFloatList(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        C6134Oooo00o oooo00o = (C6134Oooo00o) ooooOOo;
        oooo00o.addFloat(decodeFloat(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, i4, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            oooo00o.addFloat(decodeFloat(bArr, decodeVarint32));
            i4 = decodeVarint32 + 4;
        }
        return i4;
    }

    public static int decodeGroupField(o0000 o0000, byte[] bArr, int i, int i2, int i3, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        Object newInstance = o0000.newInstance();
        int mergeGroupField = mergeGroupField(newInstance, o0000, bArr, i, i2, i3, cwbn6pumkk);
        o0000.makeImmutable(newInstance);
        cwbn6pumkk.object1 = newInstance;
        return mergeGroupField;
    }

    public static int decodeGroupList(o0000 o0000, int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        int i4 = (i & -8) | 4;
        int decodeGroupField = decodeGroupField(o0000, bArr, i2, i3, i4, cwbn6pumkk);
        ooooOOo.add(cwbn6pumkk.object1);
        while (decodeGroupField < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeGroupField, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            decodeGroupField = decodeGroupField(o0000, bArr, decodeVarint32, i3, i4, cwbn6pumkk);
            ooooOOo.add(cwbn6pumkk.object1);
        }
        return decodeGroupField;
    }

    public static int decodeMessageField(o0000 o0000, byte[] bArr, int i, int i2, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        Object newInstance = o0000.newInstance();
        int mergeMessageField = mergeMessageField(newInstance, o0000, bArr, i, i2, cwbn6pumkk);
        o0000.makeImmutable(newInstance);
        cwbn6pumkk.object1 = newInstance;
        return mergeMessageField;
    }

    public static int decodeMessageList(o0000 o0000, int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        int decodeMessageField = decodeMessageField(o0000, bArr, i2, i3, cwbn6pumkk);
        ooooOOo.add(cwbn6pumkk.object1);
        while (decodeMessageField < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeMessageField, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            decodeMessageField = decodeMessageField(o0000, bArr, decodeVarint32, i3, cwbn6pumkk);
            ooooOOo.add(cwbn6pumkk.object1);
        }
        return decodeMessageField;
    }

    public static int decodePackedBoolList(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint64(bArr, decodeVarint32, cwbn6pumkk);
            sJowARcXwM.addBoolean(cwbn6pumkk.long1 != 0);
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedDoubleList(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        C6121OooOOoo oooOOoo = (C6121OooOOoo) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            oooOOoo.addDouble(decodeDouble(bArr, decodeVarint32));
            decodeVarint32 += 8;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed32List(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        C6137Oooo0o oooo0o = (C6137Oooo0o) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            oooo0o.addInt(decodeFixed32(bArr, decodeVarint32));
            decodeVarint32 += 4;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed64List(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        o00Oo0 o00oo0 = (o00Oo0) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            o00oo0.addLong(decodeFixed64(bArr, decodeVarint32));
            decodeVarint32 += 8;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFloatList(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        C6134Oooo00o oooo00o = (C6134Oooo00o) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            oooo00o.addFloat(decodeFloat(bArr, decodeVarint32));
            decodeVarint32 += 4;
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt32List(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        C6137Oooo0o oooo0o = (C6137Oooo0o) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint32(bArr, decodeVarint32, cwbn6pumkk);
            oooo0o.addInt(OyIbF7L6XB.decodeZigZag32(cwbn6pumkk.int1));
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt64List(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        o00Oo0 o00oo0 = (o00Oo0) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint64(bArr, decodeVarint32, cwbn6pumkk);
            o00oo0.addLong(OyIbF7L6XB.decodeZigZag64(cwbn6pumkk.long1));
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint32List(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        C6137Oooo0o oooo0o = (C6137Oooo0o) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint32(bArr, decodeVarint32, cwbn6pumkk);
            oooo0o.addInt(cwbn6pumkk.int1);
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint64List(byte[] bArr, int i, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        o00Oo0 o00oo0 = (o00Oo0) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1 + decodeVarint32;
        while (decodeVarint32 < i2) {
            decodeVarint32 = decodeVarint64(bArr, decodeVarint32, cwbn6pumkk);
            o00oo0.addLong(cwbn6pumkk.long1);
        }
        if (decodeVarint32 == i2) {
            return decodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodeSInt32List(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        C6137Oooo0o oooo0o = (C6137Oooo0o) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i2, cwbn6pumkk);
        oooo0o.addInt(OyIbF7L6XB.decodeZigZag32(cwbn6pumkk.int1));
        while (decodeVarint32 < i3) {
            int decodeVarint322 = decodeVarint32(bArr, decodeVarint32, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            decodeVarint32 = decodeVarint32(bArr, decodeVarint322, cwbn6pumkk);
            oooo0o.addInt(OyIbF7L6XB.decodeZigZag32(cwbn6pumkk.int1));
        }
        return decodeVarint32;
    }

    public static int decodeSInt64List(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        o00Oo0 o00oo0 = (o00Oo0) ooooOOo;
        int decodeVarint64 = decodeVarint64(bArr, i2, cwbn6pumkk);
        o00oo0.addLong(OyIbF7L6XB.decodeZigZag64(cwbn6pumkk.long1));
        while (decodeVarint64 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeVarint64, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            decodeVarint64 = decodeVarint64(bArr, decodeVarint32, cwbn6pumkk);
            o00oo0.addLong(OyIbF7L6XB.decodeZigZag64(cwbn6pumkk.long1));
        }
        return decodeVarint64;
    }

    public static int decodeString(byte[] bArr, int i, C6162cWbN6pumKk cwbn6pumkk) throws InvalidProtocolBufferException {
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i2 == 0) {
            cwbn6pumkk.object1 = "";
            return decodeVarint32;
        } else {
            cwbn6pumkk.object1 = new String(bArr, decodeVarint32, i2, C5706OooOooo.UTF_8);
            return decodeVarint32 + i2;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044 A[EDGE_INSN: B:21:0x0044->B:17:0x0044 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001d  */
    public static int decodeStringList(int r4, byte[] r5, int r6, int r7, oOOO0O0O.o0o00oo0.C6147OoooOOo r8, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r9) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            int r6 = decodeVarint32(r5, r6, r9)
            int r0 = r9.int1
            if (r0 < 0) goto L_0x0045
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
            r8.add(r1)
            goto L_0x001b
        L_0x0010:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.C5706OooOooo.UTF_8
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
        L_0x001a:
            int r6 = r6 + r0
        L_0x001b:
            if (r6 >= r7) goto L_0x0044
            int r0 = decodeVarint32(r5, r6, r9)
            int r2 = r9.int1
            if (r4 == r2) goto L_0x0026
            goto L_0x0044
        L_0x0026:
            int r6 = decodeVarint32(r5, r0, r9)
            int r0 = r9.int1
            if (r0 < 0) goto L_0x003f
            if (r0 != 0) goto L_0x0034
            r8.add(r1)
            goto L_0x001b
        L_0x0034:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.C5706OooOooo.UTF_8
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
            goto L_0x001a
        L_0x003f:
            com.google.protobuf.InvalidProtocolBufferException r4 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        L_0x0044:
            return r6
        L_0x0045:
            com.google.protobuf.InvalidProtocolBufferException r4 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Wja3o2vx62.decodeStringList(int, byte[], int, int, oOOO0O0O.o0o00oo0.OoooOOo, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003c, code lost:
        r2 = r7 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0042, code lost:
        if (com.google.protobuf.C5726Ooooo00.isValidUtf8(r6, r7, r2) == false) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0044, code lost:
        r9.add(new java.lang.String(r6, r7, r0, com.google.protobuf.C5706OooOooo.UTF_8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0053, code lost:
        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0059 A[EDGE_INSN: B:28:0x0059->B:23:0x0059 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int decodeStringListRequireUtf8(int r5, byte[] r6, int r7, int r8, oOOO0O0O.o0o00oo0.C6147OoooOOo r9, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r10) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            int r7 = decodeVarint32(r6, r7, r10)
            int r0 = r10.int1
            if (r0 < 0) goto L_0x005f
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
            r9.add(r1)
            goto L_0x0023
        L_0x0010:
            int r2 = r7 + r0
            boolean r3 = com.google.protobuf.C5726Ooooo00.isValidUtf8(r6, r7, r2)
            if (r3 == 0) goto L_0x005a
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = com.google.protobuf.C5706OooOooo.UTF_8
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
        L_0x0022:
            r7 = r2
        L_0x0023:
            if (r7 >= r8) goto L_0x0059
            int r0 = decodeVarint32(r6, r7, r10)
            int r2 = r10.int1
            if (r5 == r2) goto L_0x002e
            goto L_0x0059
        L_0x002e:
            int r7 = decodeVarint32(r6, r0, r10)
            int r0 = r10.int1
            if (r0 < 0) goto L_0x0054
            if (r0 != 0) goto L_0x003c
            r9.add(r1)
            goto L_0x0023
        L_0x003c:
            int r2 = r7 + r0
            boolean r3 = com.google.protobuf.C5726Ooooo00.isValidUtf8(r6, r7, r2)
            if (r3 == 0) goto L_0x004f
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = com.google.protobuf.C5706OooOooo.UTF_8
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
            goto L_0x0022
        L_0x004f:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L_0x0054:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        L_0x0059:
            return r7
        L_0x005a:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L_0x005f:
            com.google.protobuf.InvalidProtocolBufferException r5 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Wja3o2vx62.decodeStringListRequireUtf8(int, byte[], int, int, oOOO0O0O.o0o00oo0.OoooOOo, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    public static int decodeStringRequireUtf8(byte[] bArr, int i, C6162cWbN6pumKk cwbn6pumkk) throws InvalidProtocolBufferException {
        int decodeVarint32 = decodeVarint32(bArr, i, cwbn6pumkk);
        int i2 = cwbn6pumkk.int1;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i2 == 0) {
            cwbn6pumkk.object1 = "";
            return decodeVarint32;
        } else {
            cwbn6pumkk.object1 = C5726Ooooo00.decodeUtf8(bArr, decodeVarint32, i2);
            return decodeVarint32 + i2;
        }
    }

    public static int decodeUnknownField(int i, byte[] bArr, int i2, int i3, C5717OoooO0 ooooO0, C6162cWbN6pumKk cwbn6pumkk) throws InvalidProtocolBufferException {
        if (C5728OooooO0.getTagFieldNumber(i) != 0) {
            int tagWireType = C5728OooooO0.getTagWireType(i);
            if (tagWireType == 0) {
                int decodeVarint64 = decodeVarint64(bArr, i2, cwbn6pumkk);
                ooooO0.storeField(i, Long.valueOf(cwbn6pumkk.long1));
                return decodeVarint64;
            } else if (tagWireType == 1) {
                ooooO0.storeField(i, Long.valueOf(decodeFixed64(bArr, i2)));
                return i2 + 8;
            } else if (tagWireType == 2) {
                int decodeVarint32 = decodeVarint32(bArr, i2, cwbn6pumkk);
                int i4 = cwbn6pumkk.int1;
                if (i4 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                } else if (i4 <= bArr.length - decodeVarint32) {
                    if (i4 == 0) {
                        ooooO0.storeField(i, ByteString.EMPTY);
                    } else {
                        ooooO0.storeField(i, ByteString.copyFrom(bArr, decodeVarint32, i4));
                    }
                    return decodeVarint32 + i4;
                } else {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } else if (tagWireType == 3) {
                C5717OoooO0 newInstance = C5717OoooO0.newInstance();
                int i5 = (i & -8) | 4;
                int i6 = cwbn6pumkk.recursionDepth + 1;
                cwbn6pumkk.recursionDepth = i6;
                checkRecursionLimit(i6);
                int i7 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int decodeVarint322 = decodeVarint32(bArr, i2, cwbn6pumkk);
                    int i8 = cwbn6pumkk.int1;
                    if (i8 == i5) {
                        i7 = i8;
                        i2 = decodeVarint322;
                        break;
                    }
                    i7 = i8;
                    i2 = decodeUnknownField(i8, bArr, decodeVarint322, i3, newInstance, cwbn6pumkk);
                }
                cwbn6pumkk.recursionDepth--;
                if (i2 > i3 || i7 != i5) {
                    throw InvalidProtocolBufferException.parseFailure();
                }
                ooooO0.storeField(i, newInstance);
                return i2;
            } else if (tagWireType == 5) {
                ooooO0.storeField(i, Integer.valueOf(decodeFixed32(bArr, i2)));
                return i2 + 4;
            } else {
                throw InvalidProtocolBufferException.invalidTag();
            }
        } else {
            throw InvalidProtocolBufferException.invalidTag();
        }
    }

    public static int decodeVarint32(byte[] bArr, int i, C6162cWbN6pumKk cwbn6pumkk) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return decodeVarint32(b2, bArr, i2, cwbn6pumkk);
        }
        cwbn6pumkk.int1 = b2;
        return i2;
    }

    public static int decodeVarint32List(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        C6137Oooo0o oooo0o = (C6137Oooo0o) ooooOOo;
        int decodeVarint32 = decodeVarint32(bArr, i2, cwbn6pumkk);
        oooo0o.addInt(cwbn6pumkk.int1);
        while (decodeVarint32 < i3) {
            int decodeVarint322 = decodeVarint32(bArr, decodeVarint32, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            decodeVarint32 = decodeVarint32(bArr, decodeVarint322, cwbn6pumkk);
            oooo0o.addInt(cwbn6pumkk.int1);
        }
        return decodeVarint32;
    }

    public static int decodeVarint64(byte[] bArr, int i, C6162cWbN6pumKk cwbn6pumkk) {
        int i2 = i + 1;
        long j = (long) bArr[i];
        if (j < 0) {
            return decodeVarint64(j, bArr, i2, cwbn6pumkk);
        }
        cwbn6pumkk.long1 = j;
        return i2;
    }

    public static int decodeVarint64List(int i, byte[] bArr, int i2, int i3, C6147OoooOOo ooooOOo, C6162cWbN6pumKk cwbn6pumkk) {
        o00Oo0 o00oo0 = (o00Oo0) ooooOOo;
        int decodeVarint64 = decodeVarint64(bArr, i2, cwbn6pumkk);
        o00oo0.addLong(cwbn6pumkk.long1);
        while (decodeVarint64 < i3) {
            int decodeVarint32 = decodeVarint32(bArr, decodeVarint64, cwbn6pumkk);
            if (i != cwbn6pumkk.int1) {
                break;
            }
            decodeVarint64 = decodeVarint64(bArr, decodeVarint32, cwbn6pumkk);
            o00oo0.addLong(cwbn6pumkk.long1);
        }
        return decodeVarint64;
    }

    public static int mergeGroupField(Object obj, o0000 o0000, byte[] bArr, int i, int i2, int i3, C6162cWbN6pumKk cwbn6pumkk) throws IOException {
        int i4 = cwbn6pumkk.recursionDepth + 1;
        cwbn6pumkk.recursionDepth = i4;
        checkRecursionLimit(i4);
        int parseMessage = ((C5709Oooo00o) o0000).parseMessage(obj, bArr, i, i2, i3, cwbn6pumkk);
        cwbn6pumkk.recursionDepth--;
        cwbn6pumkk.object1 = obj;
        return parseMessage;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int mergeMessageField(java.lang.Object r6, oOOO0O0O.o0o00oo0.o0000 r7, byte[] r8, int r9, int r10, oOOO0O0O.o0o00oo0.C6162cWbN6pumKk r11) throws java.io.IOException {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = decodeVarint32(r9, r8, r0, r11)
            int r9 = r11.int1
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x002d
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x002d
            int r10 = r11.recursionDepth
            int r10 = r10 + 1
            r11.recursionDepth = r10
            checkRecursionLimit(r10)
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.mergeFrom(r1, r2, r3, r4, r5)
            int r7 = r11.recursionDepth
            int r7 = r7 + -1
            r11.recursionDepth = r7
            r11.object1 = r6
            return r9
        L_0x002d:
            com.google.protobuf.InvalidProtocolBufferException r6 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Wja3o2vx62.mergeMessageField(java.lang.Object, oOOO0O0O.o0o00oo0.o0000, byte[], int, int, oOOO0O0O.o0o00oo0.cWbN6pumKk):int");
    }

    public static void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    public static int skipField(int i, byte[] bArr, int i2, int i3, C6162cWbN6pumKk cwbn6pumkk) throws InvalidProtocolBufferException {
        if (C5728OooooO0.getTagFieldNumber(i) != 0) {
            int tagWireType = C5728OooooO0.getTagWireType(i);
            if (tagWireType == 0) {
                return decodeVarint64(bArr, i2, cwbn6pumkk);
            }
            if (tagWireType == 1) {
                return i2 + 8;
            }
            if (tagWireType == 2) {
                return decodeVarint32(bArr, i2, cwbn6pumkk) + cwbn6pumkk.int1;
            }
            if (tagWireType == 3) {
                int i4 = (i & -8) | 4;
                int i5 = 0;
                while (i2 < i3) {
                    i2 = decodeVarint32(bArr, i2, cwbn6pumkk);
                    i5 = cwbn6pumkk.int1;
                    if (i5 == i4) {
                        break;
                    }
                    i2 = skipField(i5, bArr, i2, i3, cwbn6pumkk);
                }
                if (i2 <= i3 && i5 == i4) {
                    return i2;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } else if (tagWireType == 5) {
                return i2 + 4;
            } else {
                throw InvalidProtocolBufferException.invalidTag();
            }
        } else {
            throw InvalidProtocolBufferException.invalidTag();
        }
    }

    public static int decodeVarint32(int i, byte[] bArr, int i2, C6162cWbN6pumKk cwbn6pumkk) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            cwbn6pumkk.int1 = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            cwbn6pumkk.int1 = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            cwbn6pumkk.int1 = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            cwbn6pumkk.int1 = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                cwbn6pumkk.int1 = i11;
                return i12;
            }
        }
    }

    public static int decodeVarint64(long j, byte[] bArr, int i, C6162cWbN6pumKk cwbn6pumkk) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        long j2 = (j & 127) | (((long) (b2 & Byte.MAX_VALUE)) << 7);
        int i3 = 7;
        while (b2 < 0) {
            int i4 = i2 + 1;
            byte b3 = bArr[i2];
            i3 += 7;
            j2 |= ((long) (b3 & Byte.MAX_VALUE)) << i3;
            byte b4 = b3;
            i2 = i4;
            b2 = b4;
        }
        cwbn6pumkk.long1 = j2;
        return i2;
    }
}
