package oOOO0O0O.oO0O0ooO;

import io.ktor.utils.io.core.InsufficientSpaceException;
import java.io.EOFException;
import java.nio.ByteBuffer;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0ooO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7739HISPj7KHQ7 {
    private final int capacity;
    private int limit;
    @NotNull
    private final ByteBuffer memory;
    private int readPosition;
    private int startGap;
    private int writePosition;

    public C7739HISPj7KHQ7(ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "memory");
        this.memory = byteBuffer;
        this.limit = byteBuffer.limit();
        this.capacity = byteBuffer.limit();
    }

    public final void BsUTWEAMAI(C7750eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.limit = this.limit;
        eyd3oxazgv.startGap = this.startGap;
        eyd3oxazgv.readPosition = this.readPosition;
        eyd3oxazgv.writePosition = this.writePosition;
    }

    public final void DxDJysLV5r(int i) {
        if (i < 0 || i > this.writePosition) {
            int i2 = this.readPosition;
            C3595DxDJysLV5r.OooOOo(i - i2, this.writePosition - i2);
            throw null;
        } else if (this.readPosition != i) {
            this.readPosition = i;
        }
    }

    public final void HISPj7KHQ7(int i) {
        int i2 = this.writePosition;
        int i3 = i2 + i;
        if (i < 0 || i3 > this.limit) {
            C3595DxDJysLV5r.OooOOO(i, this.limit - i2);
            throw null;
        } else {
            this.writePosition = i3;
        }
    }

    public final void OooO() {
        this.startGap = 0;
        this.readPosition = 0;
        this.writePosition = this.capacity;
    }

    public final int OooO00o() {
        return this.startGap;
    }

    public final int OooO0O0() {
        return this.writePosition;
    }

    public final byte OooO0OO() {
        int i = this.readPosition;
        if (i != this.writePosition) {
            this.readPosition = i + 1;
            return this.memory.get(i);
        }
        throw new EOFException("No readable bytes available.");
    }

    public final void OooO0Oo() {
        this.limit = this.capacity;
    }

    public final void OooO0o() {
        int i = this.capacity - 8;
        int i2 = this.writePosition;
        if (i >= i2) {
            this.limit = i;
        } else if (i < 0) {
            throw new IllegalArgumentException("End gap 8 is too big: capacity is " + this.capacity);
        } else if (i < this.startGap) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0o0(new StringBuilder("End gap 8 is too big: there are already "), this.startGap, " bytes reserved in the beginning"));
        } else if (this.readPosition == i2) {
            this.limit = i;
            this.readPosition = i;
            this.writePosition = i;
        } else {
            throw new IllegalArgumentException("Unable to reserve end gap 8: there are already " + (this.writePosition - this.readPosition) + " content bytes at offset " + this.readPosition);
        }
    }

    public final void OooO0o0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "newReadPosition shouldn't be negative: ").toString());
        } else if (i <= this.readPosition) {
            this.readPosition = i;
            if (this.startGap > i) {
                this.startGap = i;
            }
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "newReadPosition shouldn't be ahead of the read position: ", " > ");
            OooOO0.append(this.readPosition);
            throw new IllegalArgumentException(OooOO0.toString().toString());
        }
    }

    public final void OooO0oO(int i) {
        if (i >= 0) {
            int i2 = this.readPosition;
            if (i2 >= i) {
                this.startGap = i;
            } else if (i2 != this.writePosition) {
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Unable to reserve ", " start gap: there are already ");
                OooOO0.append(this.writePosition - this.readPosition);
                OooOO0.append(" content bytes starting at offset ");
                OooOO0.append(this.readPosition);
                throw new IllegalStateException(OooOO0.toString());
            } else if (i <= this.limit) {
                this.writePosition = i;
                this.readPosition = i;
                this.startGap = i;
            } else if (i > this.capacity) {
                StringBuilder OooOO02 = C2371HISPj7KHQ7.OooOO0(i, "Start gap ", " is bigger than the capacity ");
                OooOO02.append(this.capacity);
                throw new IllegalArgumentException(OooOO02.toString());
            } else {
                StringBuilder OooOO03 = C2371HISPj7KHQ7.OooOO0(i, "Unable to reserve ", " start gap: there are already ");
                OooOO03.append(this.capacity - this.limit);
                OooOO03.append(" bytes reserved in the end");
                throw new IllegalStateException(OooOO03.toString());
            }
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "startGap shouldn't be negative: ").toString());
        }
    }

    public void OooO0oo() {
        OooO0o0(0);
        this.limit = this.capacity;
        OooOO0();
    }

    public final void OooOO0() {
        OooOO0O(this.capacity - this.startGap);
    }

    public final void OooOO0O(int i) {
        int i2 = this.startGap;
        this.readPosition = i2;
        this.writePosition = i2;
        this.limit = i;
    }

    public final void OooOO0o(byte b2) {
        int i = this.writePosition;
        if (i != this.limit) {
            this.memory.put(i, b2);
            this.writePosition = i + 1;
            return;
        }
        throw new InsufficientSpaceException("No free space in the buffer to write a byte");
    }

    public final int OyIbF7L6XB() {
        return this.readPosition;
    }

    public final int R7N8DF4OVS() {
        return this.capacity;
    }

    public final ByteBuffer SJowARcXwM() {
        return this.memory;
    }

    public final void Wja3o2vx62(int i) {
        int i2 = this.limit;
        int i3 = this.writePosition;
        if (i < i3) {
            C3595DxDJysLV5r.OooOOO(i - i3, i2 - i3);
            throw null;
        } else if (i < i2) {
            this.writePosition = i;
        } else if (i == i2) {
            this.writePosition = i;
        } else {
            C3595DxDJysLV5r.OooOOO(i - i3, i2 - i3);
            throw null;
        }
    }

    public final int cWbN6pumKk() {
        return this.limit;
    }

    public final void eyd3OXAZgV(int i) {
        if (i != 0) {
            int i2 = this.readPosition;
            int i3 = i2 + i;
            if (i < 0 || i3 > this.writePosition) {
                C3595DxDJysLV5r.OooOOo(i, this.writePosition - i2);
                throw null;
            } else {
                this.readPosition = i3;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Buffer[0x");
        int hashCode = hashCode();
        C8253OooO0Oo.OooOO0o(16);
        String num = Integer.toString(hashCode, 16);
        C8255OooO0o0.OooOO0o(num, "toString(this, checkRadix(radix))");
        sb.append(num);
        sb.append("](");
        sb.append(this.writePosition - this.readPosition);
        sb.append(" used, ");
        sb.append(this.limit - this.writePosition);
        sb.append(" free, ");
        sb.append((this.capacity - this.limit) + this.startGap);
        sb.append(" reserved of ");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.capacity, ')');
    }
}
