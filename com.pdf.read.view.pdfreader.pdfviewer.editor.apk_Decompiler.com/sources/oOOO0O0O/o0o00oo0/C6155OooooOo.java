package oOOO0O0O.o0o00oo0;

import java.util.AbstractList;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.o0o00oo0.OooooOo  reason: case insensitive filesystem */
public final class C6155OooooOo extends AbstractList implements RandomAccess {
    private final C6156Oooooo list;

    public C6155OooooOo(C6156Oooooo oooooo) {
        this.list = oooooo;
    }

    public int size() {
        return this.list.size();
    }

    public void add(int i, byte[] bArr) {
        this.list.add(i, bArr);
        this.modCount++;
    }

    public byte[] get(int i) {
        return this.list.getByteArray(i);
    }

    public byte[] remove(int i) {
        String remove = this.list.remove(i);
        this.modCount++;
        return C6156Oooooo.asByteArray(remove);
    }

    public byte[] set(int i, byte[] bArr) {
        Object access$000 = this.list.setAndReturn(i, bArr);
        this.modCount++;
        return C6156Oooooo.asByteArray(access$000);
    }
}
