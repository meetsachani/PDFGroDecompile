package oOOO0O0O.oOOoOOO0;

import java.io.FilterOutputStream;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO00OoOO.C7352OooO0Oo;
import oOOO0O0O.oO0oOOOo.C8281DxDJysLV5r;
import oOOO0O0O.oO0oOOOo.C8284SJowARcXwM;
import oOOO0O0O.oO0oOOOo.C8285Wja3o2vx62;
import oOOO0O0O.oO0oOOOo.C8286cWbN6pumKk;
import oOOO0O0O.oO0oOOOo.C8287eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOOoOOO0.OooO0o  reason: case insensitive filesystem */
public final class C9563OooO0o extends FilterOutputStream {
    private C8285Wja3o2vx62 buffer;
    private final List<C7352OooO0Oo> filters;
    private final C9556DxDJysLV5r parameters;
    private final C8286cWbN6pumKk scratchFile;

    public C9563OooO0o(ArrayList arrayList, C9566OooO0oo oooO0oo, C8281DxDJysLV5r dxDJysLV5r, C8286cWbN6pumKk cwbn6pumkk) {
        super(dxDJysLV5r);
        this.filters = arrayList;
        this.parameters = oooO0oo;
        this.scratchFile = cwbn6pumkk;
        if (arrayList.isEmpty()) {
            this.buffer = null;
            return;
        }
        cwbn6pumkk.getClass();
        this.buffer = new C8284SJowARcXwM(cwbn6pumkk);
    }

    public final void close() {
        C8287eyd3OXAZgV eyd3oxazgv;
        C8281DxDJysLV5r dxDJysLV5r;
        try {
            if (this.buffer != null) {
                try {
                    for (int size = this.filters.size() - 1; size >= 0; size--) {
                        eyd3oxazgv = new C8287eyd3OXAZgV(this.buffer);
                        if (size == 0) {
                            this.filters.get(size).eyd3OXAZgV(eyd3oxazgv, this.out, this.parameters);
                        } else {
                            C8286cWbN6pumKk cwbn6pumkk = this.scratchFile;
                            cwbn6pumkk.getClass();
                            C8285Wja3o2vx62 sJowARcXwM = new C8284SJowARcXwM(cwbn6pumkk);
                            try {
                                dxDJysLV5r = new C8281DxDJysLV5r(sJowARcXwM);
                                this.filters.get(size).eyd3OXAZgV(eyd3oxazgv, dxDJysLV5r, this.parameters);
                                dxDJysLV5r.close();
                                C8285Wja3o2vx62 wja3o2vx62 = this.buffer;
                                try {
                                    this.buffer = sJowARcXwM;
                                    wja3o2vx62.close();
                                } catch (Throwable th) {
                                    th = th;
                                    sJowARcXwM = wja3o2vx62;
                                    sJowARcXwM.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sJowARcXwM.close();
                                throw th;
                            }
                        }
                        eyd3oxazgv.close();
                    }
                    this.buffer.close();
                    this.buffer = null;
                } catch (Throwable th3) {
                    this.buffer.close();
                    this.buffer = null;
                    throw th3;
                }
            }
        } finally {
            super.close();
        }
    }

    public final void flush() {
        if (this.buffer == null) {
            super.flush();
        }
    }

    public final void write(byte[] bArr) {
        C8285Wja3o2vx62 wja3o2vx62 = this.buffer;
        if (wja3o2vx62 != null) {
            ((C8284SJowARcXwM) wja3o2vx62).OooO0O0(bArr, 0, bArr.length);
        } else {
            super.write(bArr);
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        C8285Wja3o2vx62 wja3o2vx62 = this.buffer;
        if (wja3o2vx62 != null) {
            ((C8284SJowARcXwM) wja3o2vx62).OooO0O0(bArr, i, i2);
        } else {
            super.write(bArr, i, i2);
        }
    }

    public final void write(int i) {
        C8285Wja3o2vx62 wja3o2vx62 = this.buffer;
        if (wja3o2vx62 != null) {
            ((C8284SJowARcXwM) wja3o2vx62).OyIbF7L6XB(i);
        } else {
            super.write(i);
        }
    }
}
