package oOOO0O0O.o0OOo0oO;

import oOOO0O0O.o0Oo0Oo0.OooO00o;

/* renamed from: oOOO0O0O.o0OOo0oO.OooO0oO  reason: case insensitive filesystem */
public interface C4318OooO0oO extends OooO00o {
    int HISPj7KHQ7(int i, int i2, byte[] bArr);

    void advancePeekPosition(int i);

    boolean advancePeekPosition(int i, boolean z);

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] bArr, int i, int i2);

    boolean peekFully(byte[] bArr, int i, int i2, boolean z);

    void readFully(byte[] bArr, int i, int i2);

    boolean readFully(byte[] bArr, int i, int i2, boolean z);

    void resetPeekPosition();

    int skip(int i);

    void skipFully(int i);
}
