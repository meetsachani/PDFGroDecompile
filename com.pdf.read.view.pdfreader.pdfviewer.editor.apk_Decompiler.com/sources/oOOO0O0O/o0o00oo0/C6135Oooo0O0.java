package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.OooO0O0;
import com.google.protobuf.OyIbF7L6XB;
import java.io.IOException;

/* renamed from: oOOO0O0O.o0o00oo0.Oooo0O0  reason: case insensitive filesystem */
public abstract class C6135Oooo0O0 extends C6161Wja3o2vx62 {
    private final C5705OooOooO defaultInstance;
    protected C5705OooOooO instance;

    public C6135Oooo0O0(C5705OooOooO oooOooO) {
        this.defaultInstance = oooOooO;
        if (!oooOooO.isMutable()) {
            this.instance = newMutableInstance();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static <MessageType> void mergeFromInstance(MessageType messagetype, MessageType messagetype2) {
        C6165o00000Oo.getInstance().schemaFor(messagetype).mergeFrom(messagetype, messagetype2);
    }

    private C5705OooOooO newMutableInstance() {
        return this.defaultInstance.newMutableInstance();
    }

    public final void copyOnWrite() {
        if (!this.instance.isMutable()) {
            copyOnWriteInternal();
        }
    }

    public void copyOnWriteInternal() {
        C5705OooOooO newMutableInstance = newMutableInstance();
        mergeFromInstance(newMutableInstance, this.instance);
        this.instance = newMutableInstance;
    }

    public final boolean isInitialized() {
        return C5705OooOooO.isInitialized(this.instance, false);
    }

    public final C5705OooOooO build() {
        C5705OooOooO buildPartial = buildPartial();
        if (buildPartial.isInitialized()) {
            return buildPartial;
        }
        throw C6161Wja3o2vx62.newUninitializedMessageException(buildPartial);
    }

    public C5705OooOooO buildPartial() {
        if (!this.instance.isMutable()) {
            return this.instance;
        }
        this.instance.makeImmutable();
        return this.instance;
    }

    public final C6135Oooo0O0 clear() {
        if (!this.defaultInstance.isMutable()) {
            this.instance = newMutableInstance();
            return this;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public C5705OooOooO getDefaultInstanceForType() {
        return this.defaultInstance;
    }

    public C6135Oooo0O0 internalMergeFrom(C5705OooOooO oooOooO) {
        return mergeFrom(oooOooO);
    }

    public C6135Oooo0O0 clone() {
        C6135Oooo0O0 newBuilderForType = getDefaultInstanceForType().newBuilderForType();
        newBuilderForType.instance = buildPartial();
        return newBuilderForType;
    }

    public C6135Oooo0O0 mergeFrom(C5705OooOooO oooOooO) {
        if (getDefaultInstanceForType().equals(oooOooO)) {
            return this;
        }
        copyOnWrite();
        mergeFromInstance(this.instance, oooOooO);
        return this;
    }

    public C6135Oooo0O0 mergeFrom(byte[] bArr, int i, int i2, OooOo oooOo) throws InvalidProtocolBufferException {
        copyOnWrite();
        try {
            C6165o00000Oo.getInstance().schemaFor(this.instance).mergeFrom(this.instance, bArr, i, i + i2, new C6162cWbN6pumKk(oooOo));
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        }
    }

    public C6135Oooo0O0 mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return mergeFrom(bArr, i, i2, OooOo.getEmptyRegistry());
    }

    public C6135Oooo0O0 mergeFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
        copyOnWrite();
        try {
            C6165o00000Oo.getInstance().schemaFor(this.instance).mergeFrom(this.instance, OooO0O0.forCodedInput(oyIbF7L6XB), oooOo);
            return this;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }
}
