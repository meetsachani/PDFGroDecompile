package oOOO0O0O.oOOoOOO0;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00OoO0.C7345HISPj7KHQ7;
import oOOO0O0O.oO00OoOO.C7349OooO00o;
import oOOO0O0O.oO00OoOO.C7350OooO0O0;
import oOOO0O0O.oO00OoOO.C7352OooO0Oo;
import oOOO0O0O.oO00OoOO.C7354OooO0o0;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;
import oOOO0O0O.oO0oOOOo.C8281DxDJysLV5r;
import oOOO0O0O.oO0oOOOo.C8282HISPj7KHQ7;
import oOOO0O0O.oO0oOOOo.C8284SJowARcXwM;
import oOOO0O0O.oO0oOOOo.C8285Wja3o2vx62;
import oOOO0O0O.oO0oOOOo.C8286cWbN6pumKk;
import oOOO0O0O.oO0oOOOo.C8287eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOOoOOO0.OooO0oo  reason: case insensitive filesystem */
public final class C9566OooO0oo extends C9556DxDJysLV5r implements Closeable {
    /* access modifiers changed from: private */
    public boolean isWriting;
    /* access modifiers changed from: private */
    public C8285Wja3o2vx62 randomAccess;
    private final C8286cWbN6pumKk scratchFile;

    public C9566OooO0oo(C8286cWbN6pumKk cwbn6pumkk) {
        o0000O0(C9559OooO00o.o000ooo0, 0);
        if (cwbn6pumkk == null) {
            try {
                cwbn6pumkk = new C8286cWbN6pumKk(new C8282HISPj7KHQ7());
            } catch (IOException e) {
                Log.e("PdfBox-Android", "Unexpected exception occurred creating main memory scratch file instance: " + e.getMessage());
                cwbn6pumkk = null;
            }
        }
        this.scratchFile = cwbn6pumkk;
    }

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).Oooo0o0(this);
        return null;
    }

    public final void close() {
        C8285Wja3o2vx62 wja3o2vx62 = this.randomAccess;
        if (wja3o2vx62 != null) {
            wja3o2vx62.close();
        }
    }

    public final C9573SJowARcXwM o0000Oo() {
        InputStream byteArrayInputStream;
        C7349OooO00o oooO00o = C7350OooO0O0.HISPj7KHQ7;
        o0000Oo0();
        if (!this.isWriting) {
            o0000o0o();
            InputStream eyd3oxazgv = new C8287eyd3OXAZgV(this.randomAccess);
            ArrayList o0000o = o0000o();
            C8286cWbN6pumKk cwbn6pumkk = this.scratchFile;
            int i = C9573SJowARcXwM.o0000OO0;
            if (o0000o.isEmpty()) {
                return new C9573SJowARcXwM(eyd3oxazgv, Collections.emptyList());
            }
            ArrayList arrayList = new ArrayList(o0000o.size());
            if (o0000o.size() <= 1 || new HashSet(o0000o).size() == o0000o.size()) {
                InputStream inputStream = eyd3oxazgv;
                for (int i2 = 0; i2 < o0000o.size(); i2++) {
                    if (cwbn6pumkk != null) {
                        C8284SJowARcXwM sJowARcXwM = new C8284SJowARcXwM(cwbn6pumkk);
                        arrayList.add(((C7352OooO0Oo) o0000o.get(i2)).Wja3o2vx62(inputStream, new C8281DxDJysLV5r(sJowARcXwM), this, i2, oooO00o));
                        byteArrayInputStream = new C9575cWbN6pumKk(sJowARcXwM, sJowARcXwM);
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        arrayList.add(((C7352OooO0Oo) o0000o.get(i2)).Wja3o2vx62(inputStream, byteArrayOutputStream, this, i2, oooO00o));
                        byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    }
                    inputStream = byteArrayInputStream;
                }
                return new C9573SJowARcXwM(inputStream, arrayList);
            }
            throw new IOException("Duplicate");
        }
        throw new IllegalStateException("Cannot read while there is an open stream writer");
    }

    public final void o0000Oo0() {
        C8285Wja3o2vx62 wja3o2vx62 = this.randomAccess;
        if (wja3o2vx62 != null && ((C8284SJowARcXwM) wja3o2vx62).isClosed()) {
            throw new IOException("COSStream has been closed and cannot be read. Perhaps its enclosing PDDocument has been closed?");
        }
    }

    public final C9565OooO0oO o0000OoO(C9574Wja3o2vx62 wja3o2vx62) {
        o0000Oo0();
        if (!this.isWriting) {
            if (wja3o2vx62 != null) {
                o000OO(C9559OooO00o.o000o00, wja3o2vx62);
            }
            C4651Wja3o2vx62.OooOOO0(this.randomAccess);
            C8286cWbN6pumKk cwbn6pumkk = this.scratchFile;
            cwbn6pumkk.getClass();
            this.randomAccess = new C8284SJowARcXwM(cwbn6pumkk);
            C9563OooO0o oooO0o = new C9563OooO0o(o0000o(), this, new C8281DxDJysLV5r(this.randomAccess), this.scratchFile);
            this.isWriting = true;
            return new C9565OooO0oO(this, oooO0o, 0);
        }
        throw new IllegalStateException("Cannot have more than one open stream writer.");
    }

    public final ArrayList o0000o() {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(C9559OooO00o.o000o00);
        if (o000oOoO instanceof C9559OooO00o) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(C7354OooO0o0.HISPj7KHQ7.HISPj7KHQ7((C9559OooO00o) o000oOoO));
            return arrayList;
        } else if (!(o000oOoO instanceof C9557HISPj7KHQ7)) {
            return new ArrayList();
        } else {
            C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) o000oOoO;
            ArrayList arrayList2 = new ArrayList(hISPj7KHQ7.size());
            for (int i = 0; i < hISPj7KHQ7.size(); i++) {
                C9574Wja3o2vx62 Oooo0o0 = hISPj7KHQ7.Oooo0o0(i);
                if (!(Oooo0o0 instanceof C9559OooO00o)) {
                    throw new IOException("Forbidden type in filter array: ".concat(Oooo0o0 == null ? "null" : Oooo0o0.getClass().getName()));
                }
                arrayList2.add(C7354OooO0o0.HISPj7KHQ7.HISPj7KHQ7((C9559OooO00o) Oooo0o0));
            }
            return arrayList2;
        }
    }

    public final C8287eyd3OXAZgV o0000o0() {
        o0000Oo0();
        if (!this.isWriting) {
            o0000o0o();
            return new C8287eyd3OXAZgV(this.randomAccess);
        }
        throw new IllegalStateException("Cannot read while there is an open stream writer");
    }

    public final C9565OooO0oO o0000o0O() {
        o0000Oo0();
        if (!this.isWriting) {
            C4651Wja3o2vx62.OooOOO0(this.randomAccess);
            C8286cWbN6pumKk cwbn6pumkk = this.scratchFile;
            cwbn6pumkk.getClass();
            this.randomAccess = new C8284SJowARcXwM(cwbn6pumkk);
            C8281DxDJysLV5r dxDJysLV5r = new C8281DxDJysLV5r(this.randomAccess);
            this.isWriting = true;
            return new C9565OooO0oO(this, dxDJysLV5r, 1);
        }
        throw new IllegalStateException("Cannot have more than one open stream writer.");
    }

    public final void o0000o0o() {
        if (this.randomAccess == null) {
            if (C7345HISPj7KHQ7.HISPj7KHQ7()) {
                Log.d("PdfBox-Android", "Create InputStream called without data being written before to stream.");
            }
            C8286cWbN6pumKk cwbn6pumkk = this.scratchFile;
            cwbn6pumkk.getClass();
            this.randomAccess = new C8284SJowARcXwM(cwbn6pumkk);
        }
    }
}
