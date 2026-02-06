package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.OooOO0O;
import com.google.protobuf.OyIbF7L6XB;
import java.io.IOException;

/* renamed from: oOOO0O0O.o0o00oo0.OooooOO  reason: case insensitive filesystem */
public class C6154OooooOO {
    private static final OooOo EMPTY_REGISTRY = OooOo.getEmptyRegistry();
    private ByteString delayedBytes;
    private OooOo extensionRegistry;
    private volatile ByteString memoizedBytes;
    protected volatile o0O0O00 value;

    public C6154OooooOO() {
    }

    private static void checkArguments(OooOo oooOo, ByteString byteString) {
        if (oooOo == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        } else if (byteString == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static C6154OooooOO fromValue(o0O0O00 o0o0o00) {
        C6154OooooOO oooooOO = new C6154OooooOO();
        oooooOO.setValue(o0o0o00);
        return oooooOO;
    }

    private static o0O0O00 mergeValueAndBytes(o0O0O00 o0o0o00, ByteString byteString, OooOo oooOo) {
        try {
            return o0o0o00.toBuilder().mergeFrom(byteString, oooOo).build();
        } catch (InvalidProtocolBufferException unused) {
            return o0o0o00;
        }
    }

    public void clear() {
        this.delayedBytes = null;
        this.value = null;
        this.memoizedBytes = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r2.delayedBytes;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean containsDefaultInstance() {
        /*
            r2 = this;
            com.google.protobuf.ByteString r0 = r2.memoizedBytes
            com.google.protobuf.ByteString r1 = com.google.protobuf.ByteString.EMPTY
            if (r0 == r1) goto L_0x0013
            oOOO0O0O.o0o00oo0.o0O0O00 r0 = r2.value
            if (r0 != 0) goto L_0x0011
            com.google.protobuf.ByteString r0 = r2.delayedBytes
            if (r0 == 0) goto L_0x0013
            if (r0 != r1) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r0 = 0
            goto L_0x0014
        L_0x0013:
            r0 = 1
        L_0x0014:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o00oo0.C6154OooooOO.containsDefaultInstance():boolean");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r3.value = r4;
        r3.memoizedBytes = com.google.protobuf.ByteString.EMPTY;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0030 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void ensureInitialized(oOOO0O0O.o0o00oo0.o0O0O00 r4) {
        /*
            r3 = this;
            oOOO0O0O.o0o00oo0.o0O0O00 r0 = r3.value
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r3)
            oOOO0O0O.o0o00oo0.o0O0O00 r0 = r3.value     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x000e
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            return
        L_0x000c:
            r4 = move-exception
            goto L_0x0038
        L_0x000e:
            com.google.protobuf.ByteString r0 = r3.delayedBytes     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            if (r0 == 0) goto L_0x0029
            oOOO0O0O.o0o00oo0.o00000O r0 = r4.getParserForType()     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            com.google.protobuf.ByteString r1 = r3.delayedBytes     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            oOOO0O0O.o0o00oo0.OooOo r2 = r3.extensionRegistry     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            oOOO0O0O.o0o00oo0.DxDJysLV5r r0 = (oOOO0O0O.o0o00oo0.C6111DxDJysLV5r) r0     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            java.lang.Object r0 = r0.parseFrom((com.google.protobuf.ByteString) r1, (oOOO0O0O.o0o00oo0.OooOo) r2)     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            oOOO0O0O.o0o00oo0.o0O0O00 r0 = (oOOO0O0O.o0o00oo0.o0O0O00) r0     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            r3.value = r0     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            com.google.protobuf.ByteString r0 = r3.delayedBytes     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            r3.memoizedBytes = r0     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            goto L_0x0036
        L_0x0029:
            r3.value = r4     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            com.google.protobuf.ByteString r0 = com.google.protobuf.ByteString.EMPTY     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            r3.memoizedBytes = r0     // Catch:{ InvalidProtocolBufferException -> 0x0030 }
            goto L_0x0036
        L_0x0030:
            r3.value = r4     // Catch:{ all -> 0x000c }
            com.google.protobuf.ByteString r4 = com.google.protobuf.ByteString.EMPTY     // Catch:{ all -> 0x000c }
            r3.memoizedBytes = r4     // Catch:{ all -> 0x000c }
        L_0x0036:
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            return
        L_0x0038:
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o00oo0.C6154OooooOO.ensureInitialized(oOOO0O0O.o0o00oo0.o0O0O00):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6154OooooOO)) {
            return false;
        }
        C6154OooooOO oooooOO = (C6154OooooOO) obj;
        o0O0O00 o0o0o00 = this.value;
        o0O0O00 o0o0o002 = oooooOO.value;
        return (o0o0o00 == null && o0o0o002 == null) ? toByteString().equals(oooooOO.toByteString()) : (o0o0o00 == null || o0o0o002 == null) ? o0o0o00 != null ? o0o0o00.equals(oooooOO.getValue(o0o0o00.getDefaultInstanceForType())) : getValue(o0o0o002.getDefaultInstanceForType()).equals(o0o0o002) : o0o0o00.equals(o0o0o002);
    }

    public int getSerializedSize() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes.size();
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.value != null) {
            return this.value.getSerializedSize();
        }
        return 0;
    }

    public o0O0O00 getValue(o0O0O00 o0o0o00) {
        ensureInitialized(o0o0o00);
        return this.value;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(C6154OooooOO oooooOO) {
        ByteString byteString;
        if (!oooooOO.containsDefaultInstance()) {
            if (containsDefaultInstance()) {
                set(oooooOO);
                return;
            }
            if (this.extensionRegistry == null) {
                this.extensionRegistry = oooooOO.extensionRegistry;
            }
            ByteString byteString2 = this.delayedBytes;
            if (byteString2 != null && (byteString = oooooOO.delayedBytes) != null) {
                this.delayedBytes = byteString2.concat(byteString);
            } else if (this.value == null && oooooOO.value != null) {
                setValue(mergeValueAndBytes(oooooOO.value, this.delayedBytes, this.extensionRegistry));
            } else if (this.value == null || oooooOO.value != null) {
                setValue(this.value.toBuilder().mergeFrom(oooooOO.value).build());
            } else {
                setValue(mergeValueAndBytes(this.value, oooooOO.delayedBytes, oooooOO.extensionRegistry));
            }
        }
    }

    public void mergeFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
        if (containsDefaultInstance()) {
            setByteString(oyIbF7L6XB.readBytes(), oooOo);
            return;
        }
        if (this.extensionRegistry == null) {
            this.extensionRegistry = oooOo;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            setByteString(byteString.concat(oyIbF7L6XB.readBytes()), this.extensionRegistry);
            return;
        }
        try {
            setValue(this.value.toBuilder().mergeFrom(oyIbF7L6XB, oooOo).build());
        } catch (InvalidProtocolBufferException unused) {
        }
    }

    public void set(C6154OooooOO oooooOO) {
        this.delayedBytes = oooooOO.delayedBytes;
        this.value = oooooOO.value;
        this.memoizedBytes = oooooOO.memoizedBytes;
        OooOo oooOo = oooooOO.extensionRegistry;
        if (oooOo != null) {
            this.extensionRegistry = oooOo;
        }
    }

    public void setByteString(ByteString byteString, OooOo oooOo) {
        checkArguments(oooOo, byteString);
        this.delayedBytes = byteString;
        this.extensionRegistry = oooOo;
        this.value = null;
        this.memoizedBytes = null;
    }

    public o0O0O00 setValue(o0O0O00 o0o0o00) {
        o0O0O00 o0o0o002 = this.value;
        this.delayedBytes = null;
        this.memoizedBytes = null;
        this.value = o0o0o00;
        return o0o0o002;
    }

    public ByteString toByteString() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.memoizedBytes != null) {
                    ByteString byteString2 = this.memoizedBytes;
                    return byteString2;
                }
                if (this.value == null) {
                    this.memoizedBytes = ByteString.EMPTY;
                } else {
                    this.memoizedBytes = this.value.toByteString();
                }
                ByteString byteString3 = this.memoizedBytes;
                return byteString3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void writeTo(o000O000 o000o000, int i) throws IOException {
        if (this.memoizedBytes != null) {
            ((OooOO0O) o000o000).writeBytes(i, this.memoizedBytes);
            return;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            ((OooOO0O) o000o000).writeBytes(i, byteString);
        } else if (this.value != null) {
            ((OooOO0O) o000o000).writeMessage(i, this.value);
        } else {
            ((OooOO0O) o000o000).writeBytes(i, ByteString.EMPTY);
        }
    }

    public C6154OooooOO(OooOo oooOo, ByteString byteString) {
        checkArguments(oooOo, byteString);
        this.extensionRegistry = oooOo;
        this.delayedBytes = byteString;
    }
}
