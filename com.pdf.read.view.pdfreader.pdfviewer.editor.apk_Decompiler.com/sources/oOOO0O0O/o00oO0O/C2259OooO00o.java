package oOOO0O0O.o00OO0o;

/* renamed from: oOOO0O0O.o00OO0o.OooO00o  reason: case insensitive filesystem */
public final class C2259OooO00o implements Comparable {
    /* access modifiers changed from: private */
    public final byte[] data;
    /* access modifiers changed from: private */
    public final long timeUs;

    public C2259OooO00o(long j, byte[] bArr) {
        this.timeUs = j;
        this.data = bArr;
    }

    public final int compareTo(Object obj) {
        return Long.compare(this.timeUs, ((C2259OooO00o) obj).timeUs);
    }
}
