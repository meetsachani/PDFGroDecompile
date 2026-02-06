package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import java.util.AbstractList;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.o0o00oo0.Oooooo0  reason: case insensitive filesystem */
public final class C6157Oooooo0 extends AbstractList implements RandomAccess {
    private final C6156Oooooo list;

    public C6157Oooooo0(C6156Oooooo oooooo) {
        this.list = oooooo;
    }

    public int size() {
        return this.list.size();
    }

    public void add(int i, ByteString byteString) {
        this.list.add(i, byteString);
        this.modCount++;
    }

    public ByteString get(int i) {
        return this.list.getByteString(i);
    }

    public ByteString remove(int i) {
        String remove = this.list.remove(i);
        this.modCount++;
        return C6156Oooooo.asByteString(remove);
    }

    public ByteString set(int i, ByteString byteString) {
        Object access$300 = this.list.setAndReturn(i, byteString);
        this.modCount++;
        return C6156Oooooo.asByteString(access$300);
    }
}
