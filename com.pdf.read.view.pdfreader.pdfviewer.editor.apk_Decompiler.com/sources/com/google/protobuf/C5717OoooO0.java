package com.google.protobuf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;
import oOOO0O0O.o0o00oo0.o000O000;

/* renamed from: com.google.protobuf.OoooO0  reason: case insensitive filesystem */
public final class C5717OoooO0 {
    private static final C5717OoooO0 DEFAULT_INSTANCE = new C5717OoooO0(0, new int[0], new Object[0], false);
    private static final int MIN_CAPACITY = 8;
    private int count;
    private boolean isMutable;
    private int memoizedSerializedSize;
    private Object[] objects;
    private int[] tags;

    private C5717OoooO0() {
        this(0, new int[8], new Object[8], true);
    }

    private void ensureCapacity(int i) {
        int[] iArr = this.tags;
        if (i > iArr.length) {
            int i2 = this.count;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.tags = Arrays.copyOf(iArr, i);
            this.objects = Arrays.copyOf(this.objects, i);
        }
    }

    public static C5717OoooO0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private static int hashCode(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    private com.google.protobuf.C5717OoooO0 mergeFrom(com.google.protobuf.OyIbF7L6XB r2) throws java.io.IOException {
        /*
            r1 = this;
        L_0x0000:
            int r0 = r2.readTag()
            if (r0 == 0) goto L_0x000c
            boolean r0 = r1.mergeFieldFrom(r0, r2)
            if (r0 != 0) goto L_0x0000
        L_0x000c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5717OoooO0.mergeFrom(com.google.protobuf.OyIbF7L6XB):com.google.protobuf.OoooO0");
    }

    public static C5717OoooO0 mutableCopyOf(C5717OoooO0 ooooO0, C5717OoooO0 ooooO02) {
        int i = ooooO0.count + ooooO02.count;
        int[] copyOf = Arrays.copyOf(ooooO0.tags, i);
        System.arraycopy(ooooO02.tags, 0, copyOf, ooooO0.count, ooooO02.count);
        Object[] copyOf2 = Arrays.copyOf(ooooO0.objects, i);
        System.arraycopy(ooooO02.objects, 0, copyOf2, ooooO0.count, ooooO02.count);
        return new C5717OoooO0(i, copyOf, copyOf2, true);
    }

    public static C5717OoooO0 newInstance() {
        return new C5717OoooO0();
    }

    private static boolean objectsEquals(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private static boolean tagsEquals(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static void writeField(int i, Object obj, o000O000 o000o000) throws IOException {
        int tagFieldNumber = C5728OooooO0.getTagFieldNumber(i);
        int tagWireType = C5728OooooO0.getTagWireType(i);
        if (tagWireType == 0) {
            ((OooOO0O) o000o000).writeInt64(tagFieldNumber, ((Long) obj).longValue());
        } else if (tagWireType == 1) {
            ((OooOO0O) o000o000).writeFixed64(tagFieldNumber, ((Long) obj).longValue());
        } else if (tagWireType == 2) {
            ((OooOO0O) o000o000).writeBytes(tagFieldNumber, (ByteString) obj);
        } else if (tagWireType == 3) {
            OooOO0O oooOO0O = (OooOO0O) o000o000;
            if (oooOO0O.fieldOrder() == Writer$FieldOrder.ASCENDING) {
                oooOO0O.writeStartGroup(tagFieldNumber);
                ((C5717OoooO0) obj).writeTo((o000O000) oooOO0O);
                oooOO0O.writeEndGroup(tagFieldNumber);
                return;
            }
            oooOO0O.writeEndGroup(tagFieldNumber);
            ((C5717OoooO0) obj).writeTo((o000O000) oooOO0O);
            oooOO0O.writeStartGroup(tagFieldNumber);
        } else if (tagWireType == 5) {
            ((OooOO0O) o000o000).writeFixed32(tagFieldNumber, ((Integer) obj).intValue());
        } else {
            throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
        }
    }

    public void checkMutable() {
        if (!this.isMutable) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C5717OoooO0)) {
            return false;
        }
        C5717OoooO0 ooooO0 = (C5717OoooO0) obj;
        int i = this.count;
        return i == ooooO0.count && tagsEquals(this.tags, ooooO0.tags, i) && objectsEquals(this.objects, ooooO0.objects, this.count);
    }

    public int getSerializedSize() {
        int computeUInt64Size;
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.tags[i3];
            int tagFieldNumber = C5728OooooO0.getTagFieldNumber(i4);
            int tagWireType = C5728OooooO0.getTagWireType(i4);
            if (tagWireType == 0) {
                computeUInt64Size = OooO.computeUInt64Size(tagFieldNumber, ((Long) this.objects[i3]).longValue());
            } else if (tagWireType == 1) {
                computeUInt64Size = OooO.computeFixed64Size(tagFieldNumber, ((Long) this.objects[i3]).longValue());
            } else if (tagWireType == 2) {
                computeUInt64Size = OooO.computeBytesSize(tagFieldNumber, (ByteString) this.objects[i3]);
            } else if (tagWireType == 3) {
                i2 = ((C5717OoooO0) this.objects[i3]).getSerializedSize() + (OooO.computeTagSize(tagFieldNumber) * 2) + i2;
            } else if (tagWireType == 5) {
                computeUInt64Size = OooO.computeFixed32Size(tagFieldNumber, ((Integer) this.objects[i3]).intValue());
            } else {
                throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
            }
            i2 = computeUInt64Size + i2;
        }
        this.memoizedSerializedSize = i2;
        return i2;
    }

    public int getSerializedSizeAsMessageSet() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            i2 += OooO.computeRawMessageSetExtensionSize(C5728OooooO0.getTagFieldNumber(this.tags[i3]), (ByteString) this.objects[i3]);
        }
        this.memoizedSerializedSize = i2;
        return i2;
    }

    public void makeImmutable() {
        if (this.isMutable) {
            this.isMutable = false;
        }
    }

    public boolean mergeFieldFrom(int i, OyIbF7L6XB oyIbF7L6XB) throws IOException {
        checkMutable();
        int tagFieldNumber = C5728OooooO0.getTagFieldNumber(i);
        int tagWireType = C5728OooooO0.getTagWireType(i);
        if (tagWireType == 0) {
            storeField(i, Long.valueOf(oyIbF7L6XB.readInt64()));
            return true;
        } else if (tagWireType == 1) {
            storeField(i, Long.valueOf(oyIbF7L6XB.readFixed64()));
            return true;
        } else if (tagWireType == 2) {
            storeField(i, oyIbF7L6XB.readBytes());
            return true;
        } else if (tagWireType == 3) {
            C5717OoooO0 ooooO0 = new C5717OoooO0();
            ooooO0.mergeFrom(oyIbF7L6XB);
            oyIbF7L6XB.checkLastTagWas(C5728OooooO0.makeTag(tagFieldNumber, 4));
            storeField(i, ooooO0);
            return true;
        } else if (tagWireType == 4) {
            return false;
        } else {
            if (tagWireType == 5) {
                storeField(i, Integer.valueOf(oyIbF7L6XB.readFixed32()));
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public C5717OoooO0 mergeLengthDelimitedField(int i, ByteString byteString) {
        checkMutable();
        if (i != 0) {
            storeField(C5728OooooO0.makeTag(i, 2), byteString);
            return this;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    public C5717OoooO0 mergeVarintField(int i, int i2) {
        checkMutable();
        if (i != 0) {
            storeField(C5728OooooO0.makeTag(i, 0), Long.valueOf((long) i2));
            return this;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    public final void printWithIndent(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.count; i2++) {
            Oooo000.printField(sb, i, String.valueOf(C5728OooooO0.getTagFieldNumber(this.tags[i2])), this.objects[i2]);
        }
    }

    public void storeField(int i, Object obj) {
        checkMutable();
        ensureCapacity(this.count + 1);
        int[] iArr = this.tags;
        int i2 = this.count;
        iArr[i2] = i;
        this.objects[i2] = obj;
        this.count = i2 + 1;
    }

    public void writeAsMessageSetTo(OooO oooO) throws IOException {
        for (int i = 0; i < this.count; i++) {
            oooO.writeRawMessageSetExtension(C5728OooooO0.getTagFieldNumber(this.tags[i]), (ByteString) this.objects[i]);
        }
    }

    public void writeTo(OooO oooO) throws IOException {
        for (int i = 0; i < this.count; i++) {
            int i2 = this.tags[i];
            int tagFieldNumber = C5728OooooO0.getTagFieldNumber(i2);
            int tagWireType = C5728OooooO0.getTagWireType(i2);
            if (tagWireType == 0) {
                oooO.writeUInt64(tagFieldNumber, ((Long) this.objects[i]).longValue());
            } else if (tagWireType == 1) {
                oooO.writeFixed64(tagFieldNumber, ((Long) this.objects[i]).longValue());
            } else if (tagWireType == 2) {
                oooO.writeBytes(tagFieldNumber, (ByteString) this.objects[i]);
            } else if (tagWireType == 3) {
                oooO.writeTag(tagFieldNumber, 3);
                ((C5717OoooO0) this.objects[i]).writeTo(oooO);
                oooO.writeTag(tagFieldNumber, 4);
            } else if (tagWireType == 5) {
                oooO.writeFixed32(tagFieldNumber, ((Integer) this.objects[i]).intValue());
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    private C5717OoooO0(int i, int[] iArr, Object[] objArr, boolean z) {
        this.memoizedSerializedSize = -1;
        this.count = i;
        this.tags = iArr;
        this.objects = objArr;
        this.isMutable = z;
    }

    private static int hashCode(Object[] objArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + objArr[i3].hashCode();
        }
        return i2;
    }

    public int hashCode() {
        int i = this.count;
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + i) * 31) + hashCode(this.tags, i)) * 31) + hashCode(this.objects, this.count);
    }

    public C5717OoooO0 mergeFrom(C5717OoooO0 ooooO0) {
        if (ooooO0.equals(getDefaultInstance())) {
            return this;
        }
        checkMutable();
        int i = this.count + ooooO0.count;
        ensureCapacity(i);
        System.arraycopy(ooooO0.tags, 0, this.tags, this.count, ooooO0.count);
        System.arraycopy(ooooO0.objects, 0, this.objects, this.count, ooooO0.count);
        this.count = i;
        return this;
    }

    public void writeAsMessageSetTo(o000O000 o000o000) throws IOException {
        OooOO0O oooOO0O = (OooOO0O) o000o000;
        if (oooOO0O.fieldOrder() == Writer$FieldOrder.DESCENDING) {
            for (int i = this.count - 1; i >= 0; i--) {
                oooOO0O.writeMessageSetItem(C5728OooooO0.getTagFieldNumber(this.tags[i]), this.objects[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.count; i2++) {
            oooOO0O.writeMessageSetItem(C5728OooooO0.getTagFieldNumber(this.tags[i2]), this.objects[i2]);
        }
    }

    public void writeTo(o000O000 o000o000) throws IOException {
        if (this.count != 0) {
            OooOO0O oooOO0O = (OooOO0O) o000o000;
            if (oooOO0O.fieldOrder() == Writer$FieldOrder.ASCENDING) {
                for (int i = 0; i < this.count; i++) {
                    writeField(this.tags[i], this.objects[i], oooOO0O);
                }
                return;
            }
            for (int i2 = this.count - 1; i2 >= 0; i2--) {
                writeField(this.tags[i2], this.objects[i2], oooOO0O);
            }
        }
    }
}
