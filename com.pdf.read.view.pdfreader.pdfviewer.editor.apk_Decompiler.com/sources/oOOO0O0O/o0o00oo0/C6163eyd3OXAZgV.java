package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import com.google.protobuf.OooO;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.eyd3OXAZgV;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

/* renamed from: oOOO0O0O.o0o00oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C6163eyd3OXAZgV implements o0O0O00 {
    protected int memoizedHashCode = 0;

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        C6161Wja3o2vx62.addAll(iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(ByteString byteString) throws IllegalArgumentException {
        if (!byteString.isValidUtf8()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract /* synthetic */ o0O0O00 getDefaultInstanceForType();

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    public abstract /* synthetic */ o00000O getParserForType();

    public abstract /* synthetic */ int getSerializedSize();

    public int getSerializedSize(o0000 o0000) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize != -1) {
            return memoizedSerializedSize;
        }
        int serializedSize = o0000.getSerializedSize(this);
        setMemoizedSerializedSize(serializedSize);
        return serializedSize;
    }

    public abstract /* synthetic */ boolean isInitialized();

    public abstract /* synthetic */ oo0o0Oo newBuilderForType();

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException((o0O0O00) this);
    }

    public void setMemoizedSerializedSize(int i) {
        throw new UnsupportedOperationException();
    }

    public abstract /* synthetic */ oo0o0Oo toBuilder();

    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            OooO newInstance = OooO.newInstance(bArr);
            writeTo(newInstance);
            newInstance.checkNoSpaceLeft();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    public ByteString toByteString() {
        try {
            eyd3OXAZgV newCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(newCodedBuilder.getCodedOutput());
            return newCodedBuilder.build();
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        OooO newInstance = OooO.newInstance(outputStream, OooO.computePreferredBufferSize(OooO.computeUInt32SizeNoTag(serializedSize) + serializedSize));
        newInstance.writeUInt32NoTag(serializedSize);
        writeTo(newInstance);
        newInstance.flush();
    }

    public abstract /* synthetic */ void writeTo(OooO oooO) throws IOException;

    public void writeTo(OutputStream outputStream) throws IOException {
        OooO newInstance = OooO.newInstance(outputStream, OooO.computePreferredBufferSize(getSerializedSize()));
        writeTo(newInstance);
        newInstance.flush();
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        C6161Wja3o2vx62.addAll(iterable, list);
    }
}
