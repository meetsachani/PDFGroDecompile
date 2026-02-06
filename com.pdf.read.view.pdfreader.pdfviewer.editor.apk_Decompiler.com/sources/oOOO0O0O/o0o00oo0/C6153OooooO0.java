package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;

/* renamed from: oOOO0O0O.o0o00oo0.OooooO0  reason: case insensitive filesystem */
public final class C6153OooooO0 extends C6154OooooOO {
    private final o0O0O00 defaultInstance;

    public C6153OooooO0(o0O0O00 o0o0o00, OooOo oooOo, ByteString byteString) {
        super(oooOo, byteString);
        this.defaultInstance = o0o0o00;
    }

    public boolean containsDefaultInstance() {
        return super.containsDefaultInstance() || this.value == this.defaultInstance;
    }

    public boolean equals(Object obj) {
        return getValue().equals(obj);
    }

    public o0O0O00 getValue() {
        return getValue(this.defaultInstance);
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
