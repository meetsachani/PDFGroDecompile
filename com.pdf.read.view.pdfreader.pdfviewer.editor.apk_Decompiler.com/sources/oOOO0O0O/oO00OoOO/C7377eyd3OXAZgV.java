package oOOO0O0O.oO00OoOo;

import java.io.BufferedOutputStream;
import oOOO0O0O.oOOoOOO0.C9565OooO0oO;

/* renamed from: oOOO0O0O.oO00OoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7377eyd3OXAZgV extends BufferedOutputStream {
    private boolean hasCR = false;
    private boolean hasLF = false;
    private boolean mustFilter = true;
    private int pos = 0;

    public C7377eyd3OXAZgV(C9565OooO0oO oooO0oO) {
        super(oooO0oO);
    }

    public final synchronized void flush() {
        try {
            if (this.hasCR && !this.hasLF) {
                write(13);
                this.pos++;
            }
            this.hasCR = false;
            this.hasLF = false;
            super.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void write(byte[] bArr, int i, int i2) {
        try {
            if (this.pos == 0 && i2 > 10) {
                this.mustFilter = false;
                int i3 = 0;
                while (true) {
                    if (i3 < 10) {
                        byte b2 = bArr[i3];
                        if (b2 >= 9) {
                            if (b2 > 10 && b2 < 32 && b2 != 13) {
                                break;
                            }
                            i3++;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.mustFilter = true;
            }
            if (this.mustFilter) {
                if (this.hasCR) {
                    this.hasCR = false;
                    if (this.hasLF || i2 != 1 || bArr[i] != 10) {
                        write(13);
                    } else {
                        return;
                    }
                }
                if (this.hasLF) {
                    write(10);
                    this.hasLF = false;
                }
                if (i2 > 0) {
                    byte b3 = bArr[(i + i2) - 1];
                    if (b3 == 13) {
                        this.hasCR = true;
                        i2--;
                    } else if (b3 == 10) {
                        this.hasLF = true;
                        int i4 = i2 - 1;
                        if (i4 <= 0 || bArr[(i + i4) - 1] != 13) {
                            i2 = i4;
                        } else {
                            this.hasCR = true;
                            i2 -= 2;
                        }
                    }
                }
            }
            super.write(bArr, i, i2);
            this.pos += i2;
        } catch (Throwable th) {
            throw th;
        }
    }
}
