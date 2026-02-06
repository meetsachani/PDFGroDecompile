package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.OyIbF7L6XB;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.o0o00oo0.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C6111DxDJysLV5r implements o00000O {
    private static final OooOo EMPTY_REGISTRY = OooOo.getEmptyRegistry();

    private o0O0O00 checkMessageInitialized(o0O0O00 o0o0o00) throws InvalidProtocolBufferException {
        if (o0o0o00 == null || o0o0o00.isInitialized()) {
            return o0o0o00;
        }
        throw newUninitializedMessageException(o0o0o00).asInvalidProtocolBufferException().setUnfinishedMessage(o0o0o00);
    }

    private UninitializedMessageException newUninitializedMessageException(o0O0O00 o0o0o00) {
        return o0o0o00 instanceof C6163eyd3OXAZgV ? ((C6163eyd3OXAZgV) o0o0o00).newUninitializedMessageException() : new UninitializedMessageException(o0o0o00);
    }

    public abstract /* synthetic */ Object parsePartialFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws InvalidProtocolBufferException;

    public o0O0O00 parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialDelimitedFrom(inputStream, oooOo));
    }

    public o0O0O00 parsePartialDelimitedFrom(InputStream inputStream, OooOo oooOo) throws InvalidProtocolBufferException {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            return parsePartialFrom((InputStream) new C6112HISPj7KHQ7(inputStream, OyIbF7L6XB.readRawVarint32(read, inputStream)), oooOo);
        } catch (IOException e) {
            throw new InvalidProtocolBufferException(e);
        }
    }

    public o0O0O00 parseDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    public o0O0O00 parsePartialDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    public o0O0O00 parsePartialFrom(OyIbF7L6XB oyIbF7L6XB) throws InvalidProtocolBufferException {
        return (o0O0O00) parsePartialFrom(oyIbF7L6XB, EMPTY_REGISTRY);
    }

    public o0O0O00 parsePartialFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
        OyIbF7L6XB newCodedInput = byteString.newCodedInput();
        o0O0O00 o0o0o00 = (o0O0O00) parsePartialFrom(newCodedInput, oooOo);
        try {
            newCodedInput.checkLastTagWas(0);
            return o0o0o00;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(o0o0o00);
        }
    }

    public o0O0O00 parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized((o0O0O00) parsePartialFrom(oyIbF7L6XB, oooOo));
    }

    public o0O0O00 parseFrom(OyIbF7L6XB oyIbF7L6XB) throws InvalidProtocolBufferException {
        return parseFrom(oyIbF7L6XB, EMPTY_REGISTRY);
    }

    public o0O0O00 parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(byteString, oooOo));
    }

    public o0O0O00 parsePartialFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return parsePartialFrom(byteString, EMPTY_REGISTRY);
    }

    public o0O0O00 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return parseFrom(byteString, EMPTY_REGISTRY);
    }

    public o0O0O00 parsePartialFrom(byte[] bArr, int i, int i2, OooOo oooOo) throws InvalidProtocolBufferException {
        OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance(bArr, i, i2);
        o0O0O00 o0o0o00 = (o0O0O00) parsePartialFrom(newInstance, oooOo);
        try {
            newInstance.checkLastTagWas(0);
            return o0o0o00;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(o0o0o00);
        }
    }

    public o0O0O00 parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
        OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance(byteBuffer);
        o0O0O00 o0o0o00 = (o0O0O00) parsePartialFrom(newInstance, oooOo);
        try {
            newInstance.checkLastTagWas(0);
            return checkMessageInitialized(o0o0o00);
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(o0o0o00);
        }
    }

    public o0O0O00 parsePartialFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    public o0O0O00 parsePartialFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, 0, bArr.length, oooOo);
    }

    public o0O0O00 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    public o0O0O00 parsePartialFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    public o0O0O00 parseFrom(byte[] bArr, int i, int i2, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(bArr, i, i2, oooOo));
    }

    public o0O0O00 parsePartialFrom(InputStream inputStream, OooOo oooOo) throws InvalidProtocolBufferException {
        OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance(inputStream);
        o0O0O00 o0o0o00 = (o0O0O00) parsePartialFrom(newInstance, oooOo);
        try {
            newInstance.checkLastTagWas(0);
            return o0o0o00;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(o0o0o00);
        }
    }

    public o0O0O00 parseFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return parseFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    public o0O0O00 parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
        return parseFrom(bArr, 0, bArr.length, oooOo);
    }

    public o0O0O00 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return parseFrom(bArr, EMPTY_REGISTRY);
    }

    public o0O0O00 parseFrom(InputStream inputStream, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(inputStream, oooOo));
    }

    public o0O0O00 parsePartialFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }

    public o0O0O00 parseFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseFrom(inputStream, EMPTY_REGISTRY);
    }
}
