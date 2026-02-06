package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import java.util.Collection;
import java.util.List;

/* renamed from: oOOO0O0O.o0o00oo0.OoooooO  reason: case insensitive filesystem */
public interface C6158OoooooO extends C6173o0000Ooo {
    void add(ByteString byteString);

    void add(byte[] bArr);

    boolean addAllByteArray(Collection<byte[]> collection);

    boolean addAllByteString(Collection<? extends ByteString> collection);

    List<byte[]> asByteArrayList();

    /* synthetic */ List asByteStringList();

    byte[] getByteArray(int i);

    ByteString getByteString(int i);

    Object getRaw(int i);

    List<?> getUnderlyingElements();

    C6158OoooooO getUnmodifiableView();

    void mergeFrom(C6158OoooooO ooooooO);

    void set(int i, ByteString byteString);

    void set(int i, byte[] bArr);
}
