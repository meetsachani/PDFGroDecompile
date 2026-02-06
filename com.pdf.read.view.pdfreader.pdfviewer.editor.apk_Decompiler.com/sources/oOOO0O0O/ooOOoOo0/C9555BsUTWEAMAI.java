package oOOO0O0O.oOOoOOO0;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;
import oOOO0O0O.oO0oOOOo.C8286cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOoOOO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9555BsUTWEAMAI extends C9574Wja3o2vx62 implements Closeable {
    private boolean closed = false;
    private long highestXRefObjectNumber;
    private boolean isDecrypted = false;
    private boolean isXRefStream;
    private final Map<C9564OooO0o0, C9562OooO0Oo> objectPool = new HashMap();
    private C8286cWbN6pumKk scratchFile;
    private long startXref;
    private final List<C9566OooO0oo> streams = new ArrayList();
    private C9556DxDJysLV5r trailer;
    private float version = 1.4f;
    private boolean warnMissingClose = true;
    private final Map<C9564OooO0o0, Long> xrefTable = new HashMap();

    public C9555BsUTWEAMAI(C8286cWbN6pumKk cwbn6pumkk) {
        this.scratchFile = cwbn6pumkk;
    }

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).OooOOoo(this);
        return null;
    }

    public final void OooOOOo(Map map) {
        this.xrefTable.putAll(map);
    }

    public final C9566OooO0oo OooOo0o() {
        C9566OooO0oo oooO0oo = new C9566OooO0oo(this.scratchFile);
        this.streams.add(oooO0oo);
        return oooO0oo;
    }

    public final C9566OooO0oo OooOoOO(C9556DxDJysLV5r dxDJysLV5r) {
        C9566OooO0oo oooO0oo = new C9566OooO0oo(this.scratchFile);
        for (Map.Entry entry : dxDJysLV5r.o0000OO0.entrySet()) {
            oooO0oo.o000OO((C9559OooO00o) entry.getKey(), (C9574Wja3o2vx62) entry.getValue());
        }
        return oooO0oo;
    }

    public final C9557HISPj7KHQ7 Oooo000() {
        return this.trailer.Oooo000(C9559OooO00o.o000o0o);
    }

    public final C9556DxDJysLV5r Oooo00O() {
        return this.trailer.Oooo00O(C9559OooO00o.o000OooO);
    }

    public final long Oooo0o0() {
        return this.highestXRefObjectNumber;
    }

    public final C9562OooO0Oo OoooO00(C9564OooO0o0 oooO0o0) {
        C9562OooO0Oo oooO0Oo = oooO0o0 != null ? this.objectPool.get(oooO0o0) : null;
        if (oooO0Oo == null) {
            oooO0Oo = new C9562OooO0Oo((C9574Wja3o2vx62) null);
            if (oooO0o0 != null) {
                oooO0Oo.OoooOoO(oooO0o0.Wja3o2vx62());
                oooO0Oo.OoooO00(oooO0o0.HISPj7KHQ7());
                this.objectPool.put(oooO0o0, oooO0Oo);
            }
        }
        return oooO0Oo;
    }

    public final C9556DxDJysLV5r OoooOoO() {
        return this.trailer;
    }

    public final void close() {
        if (!this.closed) {
            Iterator it2 = new ArrayList(this.objectPool.values()).iterator();
            IOException iOException = null;
            while (it2.hasNext()) {
                C9574Wja3o2vx62 Oooo00O = ((C9562OooO0Oo) it2.next()).Oooo00O();
                if (Oooo00O instanceof C9566OooO0oo) {
                    iOException = C4651Wja3o2vx62.OooOO0o((C9566OooO0oo) Oooo00O, "COSStream", iOException);
                }
            }
            for (C9566OooO0oo OooOO0o : this.streams) {
                iOException = C4651Wja3o2vx62.OooOO0o(OooOO0o, "COSStream", iOException);
            }
            C8286cWbN6pumKk cwbn6pumkk = this.scratchFile;
            if (cwbn6pumkk != null) {
                iOException = C4651Wja3o2vx62.OooOO0o(cwbn6pumkk, "ScratchFile", iOException);
            }
            this.closed = true;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    public final void finalize() {
        if (!this.closed) {
            if (this.warnMissingClose) {
                Log.w("PdfBox-Android", "Warning: You did not close a PDF Document");
            }
            close();
        }
    }

    public final boolean isClosed() {
        return this.closed;
    }

    public final void o000000() {
        this.isDecrypted = true;
    }

    public final void o00000o0(long j) {
        this.highestXRefObjectNumber = j;
    }

    public final void o0000O0(long j) {
        this.startXref = j;
    }

    public final void o0000O0O(C9556DxDJysLV5r dxDJysLV5r) {
        this.trailer = dxDJysLV5r;
    }

    public final void o0000oO(boolean z) {
        this.isXRefStream = z;
    }

    public final void o000OO(float f) {
        this.version = f;
    }

    public final long o000oOoO() {
        return this.startXref;
    }

    public final float o00ooo() {
        return this.version;
    }

    public final boolean o0O0O00() {
        return this.isXRefStream;
    }

    public final Map o0OOO0o() {
        return this.xrefTable;
    }

    public final boolean o0Oo0oo() {
        C9556DxDJysLV5r dxDJysLV5r = this.trailer;
        if (dxDJysLV5r != null) {
            return dxDJysLV5r.o000oOoO(C9559OooO00o.o000OooO) instanceof C9556DxDJysLV5r;
        }
        return false;
    }
}
