package com.pgl.ssdk;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class m implements q {
    private final FileChannel a;

    /* renamed from: b  reason: collision with root package name */
    private final long f6835b;
    private final long c;

    public m(FileChannel fileChannel, long j, long j2) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j2)));
        } else if (j2 >= 0) {
            this.a = fileChannel;
            this.f6835b = j;
            this.c = j2;
        } else {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        }
    }

    /* renamed from: b */
    public m a(long j, long j2) {
        long a2 = a();
        a(j, j2, a2);
        return (j == 0 && j2 == a2) ? this : new m(this.a, this.f6835b + j, j2);
    }

    private static void a(long j, long j2, long j3) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j)));
        } else if (j2 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        } else if (j <= j3) {
            long j4 = j + j2;
            if (j4 < j) {
                throw new IndexOutOfBoundsException(C2371HISPj7KHQ7.OooO0o(C0810OooO0o.OooOO0o("offset (", ") + size (", j), j2, ") overflow"));
            } else if (j4 > j3) {
                StringBuilder OooOO0o = C0810OooO0o.OooOO0o("offset (", ") + size (", j);
                OooOO0o.append(j2);
                OooOO0o.append(") > source size (");
                OooOO0o.append(j3);
                OooOO0o.append(")");
                throw new IndexOutOfBoundsException(OooOO0o.toString());
            }
        } else {
            throw new IndexOutOfBoundsException(C2371HISPj7KHQ7.OooO0o(C0810OooO0o.OooOO0o("offset (", ") > source size (", j), j3, ")"));
        }
    }

    public long a() {
        long j = this.c;
        if (j != -1) {
            return j;
        }
        try {
            return this.a.size();
        } catch (IOException unused) {
            return 0;
        }
    }

    public void a(long j, int i, ByteBuffer byteBuffer) throws IOException {
        int read;
        long j2 = j;
        a(j2, (long) i, a());
        if (i != 0) {
            if (i <= byteBuffer.remaining()) {
                long j3 = this.f6835b + j;
                int limit = byteBuffer.limit();
                try {
                    byteBuffer.limit(byteBuffer.position() + i);
                    while (i > 0) {
                        synchronized (this.a) {
                            this.a.position(j3);
                            read = this.a.read(byteBuffer);
                        }
                        j3 += (long) read;
                        i -= read;
                    }
                    byteBuffer.limit(limit);
                } catch (Throwable th) {
                    byteBuffer.limit(limit);
                    throw th;
                }
            } else {
                throw new BufferOverflowException();
            }
        }
    }

    public ByteBuffer a(long j, int i) throws IOException {
        if (i >= 0) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            a(j, i, allocate);
            allocate.flip();
            return allocate;
        }
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(i)));
    }
}
