package oOOO0O0O.oOo0000O;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/* renamed from: oOOO0O0O.oOo0000O.Oooo0OO  reason: case insensitive filesystem */
public final class C9625Oooo0OO extends DxDJysLV5r {
    private static final Oooo0 BYTE_ARRAY_OP = new C9674o000O0oo(3);
    private static final Oooo0 BYTE_BUF_OP = new C9674o000O0oo(4);
    private static final Oooo0 SKIP_OP = new C9674o000O0oo(2);
    private static final C9624Oooo0O0 STREAM_OP = new C9674o000O0oo(5);
    private static final Oooo0 UBYTE_OP = new C9674o000O0oo(1);
    private final Queue<C9690o000o00O> buffers;
    private boolean marked;
    private final Deque<C9690o000o00O> readableBuffers;
    private int readableBytes;
    private Deque<C9690o000o00O> rewindableBuffers;

    public C9625Oooo0OO() {
        this.buffers = new ArrayDeque(2);
        this.readableBuffers = new ArrayDeque();
    }

    public final void DxDJysLV5r() {
        if (this.marked) {
            this.rewindableBuffers.add(this.readableBuffers.remove());
            C9690o000o00O peek = this.readableBuffers.peek();
            if (peek != null) {
                peek.o0ooOoO();
                return;
            }
            return;
        }
        this.readableBuffers.remove().close();
    }

    public final int OooO0O0(Oooo0 oooo0, int i, Object obj, int i2) {
        try {
            return OyIbF7L6XB(oooo0, i, obj, i2);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final int OooO0OO() {
        return this.readableBytes;
    }

    public final C9690o000o00O OooOO0(int i) {
        C9690o000o00O o000o00o;
        int i2;
        C9690o000o00O o000o00o2;
        if (i <= 0) {
            return C9693o000o0O0.HISPj7KHQ7();
        }
        Wja3o2vx62(i);
        this.readableBytes -= i;
        C9625Oooo0OO oooo0OO = null;
        C9625Oooo0OO oooo0OO2 = null;
        while (true) {
            C9690o000o00O peek = this.readableBuffers.peek();
            int OooO0OO = peek.OooO0OO();
            if (OooO0OO > i) {
                o000o00o = peek.OooOO0(i);
                i2 = 0;
            } else {
                if (this.marked) {
                    o000o00o2 = peek.OooOO0(OooO0OO);
                    DxDJysLV5r();
                } else {
                    o000o00o2 = this.readableBuffers.poll();
                }
                C9690o000o00O o000o00o3 = o000o00o2;
                i2 = i - OooO0OO;
                o000o00o = o000o00o3;
            }
            if (oooo0OO == null) {
                oooo0OO = o000o00o;
            } else {
                if (oooo0OO2 == null) {
                    int i3 = 2;
                    if (i2 != 0) {
                        i3 = Math.min(this.readableBuffers.size() + 2, 16);
                    }
                    oooo0OO2 = new C9625Oooo0OO(i3);
                    oooo0OO2.eyd3OXAZgV(oooo0OO);
                    oooo0OO = oooo0OO2;
                }
                oooo0OO2.eyd3OXAZgV(o000o00o);
            }
            if (i2 <= 0) {
                return oooo0OO;
            }
            i = i2;
        }
    }

    public final void OoooO0O(ByteBuffer byteBuffer) {
        OooO0O0(BYTE_BUF_OP, byteBuffer.remaining(), byteBuffer, 0);
    }

    public final int OyIbF7L6XB(C9624Oooo0O0 oooo0O0, int i, Object obj, int i2) {
        Wja3o2vx62(i);
        if (!this.readableBuffers.isEmpty() && this.readableBuffers.peek().OooO0OO() == 0) {
            DxDJysLV5r();
        }
        while (i > 0 && !this.readableBuffers.isEmpty()) {
            C9690o000o00O peek = this.readableBuffers.peek();
            int min = Math.min(i, peek.OooO0OO());
            i2 = oooo0O0.OooO0Oo(peek, min, obj, i2);
            i -= min;
            this.readableBytes -= min;
            if (this.readableBuffers.peek().OooO0OO() == 0) {
                DxDJysLV5r();
            }
        }
        if (i <= 0) {
            return i2;
        }
        throw new AssertionError("Failed executing read operation");
    }

    public final void close() {
        while (!this.readableBuffers.isEmpty()) {
            this.readableBuffers.remove().close();
        }
        if (this.rewindableBuffers != null) {
            while (!this.rewindableBuffers.isEmpty()) {
                this.rewindableBuffers.remove().close();
            }
        }
    }

    public final void eyd3OXAZgV(C9690o000o00O o000o00o) {
        boolean z = this.marked && this.readableBuffers.isEmpty();
        if (!(o000o00o instanceof C9625Oooo0OO)) {
            this.readableBuffers.add(o000o00o);
            this.readableBytes = o000o00o.OooO0OO() + this.readableBytes;
        } else {
            C9625Oooo0OO oooo0OO = (C9625Oooo0OO) o000o00o;
            while (!oooo0OO.readableBuffers.isEmpty()) {
                this.readableBuffers.add(oooo0OO.readableBuffers.remove());
            }
            this.readableBytes += oooo0OO.readableBytes;
            oooo0OO.readableBytes = 0;
            oooo0OO.close();
        }
        if (z) {
            this.readableBuffers.peek().o0ooOoO();
        }
    }

    public final boolean markSupported() {
        for (C9690o000o00O markSupported : this.readableBuffers) {
            if (!markSupported.markSupported()) {
                return false;
            }
        }
        return true;
    }

    public final void o000000o(OutputStream outputStream, int i) {
        OyIbF7L6XB(STREAM_OP, i, outputStream, 0);
    }

    public final void o00oO0O(byte[] bArr, int i, int i2) {
        OooO0O0(BYTE_ARRAY_OP, i2, bArr, i);
    }

    public final void o0ooOoO() {
        if (this.rewindableBuffers == null) {
            this.rewindableBuffers = new ArrayDeque(Math.min(this.readableBuffers.size(), 16));
        }
        while (!this.rewindableBuffers.isEmpty()) {
            this.rewindableBuffers.remove().close();
        }
        this.marked = true;
        C9690o000o00O peek = this.readableBuffers.peek();
        if (peek != null) {
            peek.o0ooOoO();
        }
    }

    public final int readUnsignedByte() {
        return OooO0O0(UBYTE_OP, 1, (Object) null, 0);
    }

    public final void reset() {
        if (this.marked) {
            C9690o000o00O peek = this.readableBuffers.peek();
            if (peek != null) {
                int OooO0OO = peek.OooO0OO();
                peek.reset();
                this.readableBytes = (peek.OooO0OO() - OooO0OO) + this.readableBytes;
            }
            while (true) {
                C9690o000o00O pollLast = this.rewindableBuffers.pollLast();
                if (pollLast != null) {
                    pollLast.reset();
                    this.readableBuffers.addFirst(pollLast);
                    this.readableBytes = pollLast.OooO0OO() + this.readableBytes;
                } else {
                    return;
                }
            }
        } else {
            throw new InvalidMarkException();
        }
    }

    public final void skipBytes(int i) {
        OooO0O0(SKIP_OP, i, (Object) null, 0);
    }

    public C9625Oooo0OO(int i) {
        this.buffers = new ArrayDeque(2);
        this.readableBuffers = new ArrayDeque(i);
    }
}
