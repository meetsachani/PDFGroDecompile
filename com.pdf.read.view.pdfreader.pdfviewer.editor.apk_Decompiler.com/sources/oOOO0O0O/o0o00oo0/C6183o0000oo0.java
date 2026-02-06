package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.o0o00oo0.o0000oo0  reason: case insensitive filesystem */
public final class C6183o0000oo0 extends AbstractList implements C6158OoooooO, RandomAccess {
    /* access modifiers changed from: private */
    public final C6158OoooooO list;

    public C6183o0000oo0(C6158OoooooO ooooooO) {
        this.list = ooooooO;
    }

    public void add(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    public boolean addAllByteArray(Collection<byte[]> collection) {
        throw new UnsupportedOperationException();
    }

    public boolean addAllByteString(Collection<? extends ByteString> collection) {
        throw new UnsupportedOperationException();
    }

    public List<byte[]> asByteArrayList() {
        return Collections.unmodifiableList(this.list.asByteArrayList());
    }

    public List<ByteString> asByteStringList() {
        return Collections.unmodifiableList(this.list.asByteStringList());
    }

    public byte[] getByteArray(int i) {
        return this.list.getByteArray(i);
    }

    public ByteString getByteString(int i) {
        return this.list.getByteString(i);
    }

    public Object getRaw(int i) {
        return this.list.getRaw(i);
    }

    public List<?> getUnderlyingElements() {
        return this.list.getUnderlyingElements();
    }

    public C6158OoooooO getUnmodifiableView() {
        return this;
    }

    public Iterator<String> iterator() {
        return new C6181o0000oOo(this);
    }

    public ListIterator<String> listIterator(int i) {
        return new C6180o0000oOO(this, i);
    }

    public void mergeFrom(C6158OoooooO ooooooO) {
        throw new UnsupportedOperationException();
    }

    public void set(int i, ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    public int size() {
        return this.list.size();
    }

    public void add(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    public String get(int i) {
        return (String) this.list.get(i);
    }

    public void set(int i, byte[] bArr) {
        throw new UnsupportedOperationException();
    }
}
