package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import com.google.protobuf.C5706OooOooo;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.OyIbF7L6XB;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: oOOO0O0O.o0o00oo0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6161Wja3o2vx62 implements oo0o0Oo {
    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        addAll(iterable, (List) collection);
    }

    private static <T> void addAllCheckingNulls(Iterable<T> iterable, List<? super T> list) {
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size = list.size();
        for (T next : iterable) {
            if (next == null) {
                String str = "Element at index " + (list.size() - size) + " is null.";
                for (int size2 = list.size() - 1; size2 >= size; size2--) {
                    list.remove(size2);
                }
                throw new NullPointerException(str);
            }
            list.add(next);
        }
    }

    private String getReadingExceptionMessage(String str) {
        return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
    }

    public static UninitializedMessageException newUninitializedMessageException(o0O0O00 o0o0o00) {
        return new UninitializedMessageException(o0o0o00);
    }

    public abstract /* synthetic */ o0O0O00 build();

    public abstract /* synthetic */ o0O0O00 buildPartial();

    public abstract /* synthetic */ oo0o0Oo clear();

    public abstract C6161Wja3o2vx62 clone();

    public abstract /* synthetic */ o0O0O00 getDefaultInstanceForType();

    public abstract C6161Wja3o2vx62 internalMergeFrom(C6163eyd3OXAZgV eyd3oxazgv);

    public abstract /* synthetic */ boolean isInitialized();

    public boolean mergeDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
        int read = inputStream.read();
        if (read == -1) {
            return false;
        }
        mergeFrom((InputStream) new C6112HISPj7KHQ7(inputStream, OyIbF7L6XB.readRawVarint32(read, inputStream)), oooOo);
        return true;
    }

    public abstract C6161Wja3o2vx62 mergeFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException;

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        C5706OooOooo.checkNotNull(iterable);
        if (iterable instanceof C6158OoooooO) {
            List<?> underlyingElements = ((C6158OoooooO) iterable).getUnderlyingElements();
            C6158OoooooO ooooooO = (C6158OoooooO) list;
            int size = list.size();
            for (Object next : underlyingElements) {
                if (next == null) {
                    String str = "Element at index " + (ooooooO.size() - size) + " is null.";
                    for (int size2 = ooooooO.size() - 1; size2 >= size; size2--) {
                        ooooooO.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (next instanceof ByteString) {
                    ooooooO.add((ByteString) next);
                } else {
                    ooooooO.add((String) next);
                }
            }
        } else if (iterable instanceof o00000OO) {
            list.addAll((Collection) iterable);
        } else {
            addAllCheckingNulls(iterable, list);
        }
    }

    public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
        return mergeDelimitedFrom(inputStream, OooOo.getEmptyRegistry());
    }

    public C6161Wja3o2vx62 mergeFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
        return mergeFrom(oyIbF7L6XB, OooOo.getEmptyRegistry());
    }

    public C6161Wja3o2vx62 mergeFrom(ByteString byteString) throws InvalidProtocolBufferException {
        try {
            OyIbF7L6XB newCodedInput = byteString.newCodedInput();
            mergeFrom(newCodedInput);
            newCodedInput.checkLastTagWas(0);
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
        }
    }

    public C6161Wja3o2vx62 mergeFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
        try {
            OyIbF7L6XB newCodedInput = byteString.newCodedInput();
            mergeFrom(newCodedInput, oooOo);
            newCodedInput.checkLastTagWas(0);
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
        }
    }

    public C6161Wja3o2vx62 mergeFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return mergeFrom(bArr, 0, bArr.length);
    }

    public C6161Wja3o2vx62 mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        try {
            OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance(bArr, i, i2);
            mergeFrom(newInstance);
            newInstance.checkLastTagWas(0);
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
        }
    }

    public C6161Wja3o2vx62 mergeFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
        return mergeFrom(bArr, 0, bArr.length, oooOo);
    }

    public C6161Wja3o2vx62 mergeFrom(byte[] bArr, int i, int i2, OooOo oooOo) throws InvalidProtocolBufferException {
        try {
            OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance(bArr, i, i2);
            mergeFrom(newInstance, oooOo);
            newInstance.checkLastTagWas(0);
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
        }
    }

    public C6161Wja3o2vx62 mergeFrom(InputStream inputStream) throws IOException {
        OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance(inputStream);
        mergeFrom(newInstance);
        newInstance.checkLastTagWas(0);
        return this;
    }

    public C6161Wja3o2vx62 mergeFrom(InputStream inputStream, OooOo oooOo) throws IOException {
        OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance(inputStream);
        mergeFrom(newInstance, oooOo);
        newInstance.checkLastTagWas(0);
        return this;
    }

    public C6161Wja3o2vx62 mergeFrom(o0O0O00 o0o0o00) {
        if (getDefaultInstanceForType().getClass().isInstance(o0o0o00)) {
            return internalMergeFrom((C6163eyd3OXAZgV) o0o0o00);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
