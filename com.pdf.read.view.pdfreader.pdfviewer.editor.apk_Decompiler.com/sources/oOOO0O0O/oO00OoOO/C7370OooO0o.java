package oOOO0O0O.oO00OoOo;

import android.util.Log;
import com.tom_roush.pdfbox.pdfparser.XrefTrailerResolver$XRefType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9564OooO0o0;

/* renamed from: oOOO0O0O.oO00OoOo.OooO0o  reason: case insensitive filesystem */
public final class C7370OooO0o {
    private final Map<Long, C7371OooO0o0> bytePosToXrefMap = new HashMap();
    private C7371OooO0o0 curXrefTrailerObj = null;
    private C7371OooO0o0 resolvedXrefTrailer = null;

    public final void BsUTWEAMAI(long j, XrefTrailerResolver$XRefType xrefTrailerResolver$XRefType) {
        this.curXrefTrailerObj = new C7371OooO0o0();
        this.bytePosToXrefMap.put(Long.valueOf(j), this.curXrefTrailerObj);
        this.curXrefTrailerObj.xrefType = xrefTrailerResolver$XRefType;
    }

    public final XrefTrailerResolver$XRefType DxDJysLV5r() {
        C7371OooO0o0 oooO0o0 = this.resolvedXrefTrailer;
        if (oooO0o0 == null) {
            return null;
        }
        return oooO0o0.xrefType;
    }

    public final C9556DxDJysLV5r HISPj7KHQ7() {
        return this.curXrefTrailerObj.HISPj7KHQ7;
    }

    public final void OyIbF7L6XB(C9564OooO0o0 oooO0o0, long j) {
        C7371OooO0o0 oooO0o02 = this.curXrefTrailerObj;
        if (oooO0o02 == null) {
            Log.w("PdfBox-Android", "Cannot add XRef entry for '" + oooO0o0.Wja3o2vx62() + "' because XRef start was not signalled.");
        } else if (!oooO0o02.xrefTable.containsKey(oooO0o0)) {
            this.curXrefTrailerObj.xrefTable.put(oooO0o0, Long.valueOf(j));
        }
    }

    public final void R7N8DF4OVS() {
        for (C7371OooO0o0 DxDJysLV5r : this.bytePosToXrefMap.values()) {
            DxDJysLV5r.DxDJysLV5r();
        }
        this.curXrefTrailerObj = null;
        this.resolvedXrefTrailer = null;
    }

    public final void SJowARcXwM(C9556DxDJysLV5r dxDJysLV5r) {
        C7371OooO0o0 oooO0o0 = this.curXrefTrailerObj;
        if (oooO0o0 == null) {
            Log.w("PdfBox-Android", "Cannot add trailer because XRef start was not signalled.");
        } else {
            oooO0o0.HISPj7KHQ7 = dxDJysLV5r;
        }
    }

    public final C9556DxDJysLV5r Wja3o2vx62() {
        C7371OooO0o0 oooO0o0 = this.resolvedXrefTrailer;
        if (oooO0o0 == null) {
            return null;
        }
        return oooO0o0.HISPj7KHQ7;
    }

    public final void cWbN6pumKk(long j) {
        if (this.resolvedXrefTrailer != null) {
            Log.w("PdfBox-Android", "Method must be called only ones with last startxref value.");
            return;
        }
        C7371OooO0o0 oooO0o0 = new C7371OooO0o0();
        this.resolvedXrefTrailer = oooO0o0;
        oooO0o0.HISPj7KHQ7 = new C9556DxDJysLV5r();
        C7371OooO0o0 oooO0o02 = this.bytePosToXrefMap.get(Long.valueOf(j));
        ArrayList arrayList = new ArrayList();
        if (oooO0o02 == null) {
            Log.w("PdfBox-Android", "Did not found XRef object at specified startxref position " + j);
            arrayList.addAll(this.bytePosToXrefMap.keySet());
            Collections.sort(arrayList);
        } else {
            this.resolvedXrefTrailer.xrefType = oooO0o02.xrefType;
            arrayList.add(Long.valueOf(j));
            while (true) {
                C9556DxDJysLV5r dxDJysLV5r = oooO0o02.HISPj7KHQ7;
                if (dxDJysLV5r == null) {
                    break;
                }
                long o0O0O00 = dxDJysLV5r.o0O0O00(C9559OooO00o.o00O0OOO);
                if (o0O0O00 == -1) {
                    break;
                }
                oooO0o02 = this.bytePosToXrefMap.get(Long.valueOf(o0O0O00));
                if (oooO0o02 != null) {
                    arrayList.add(Long.valueOf(o0O0O00));
                    if (arrayList.size() >= this.bytePosToXrefMap.size()) {
                        break;
                    }
                } else {
                    Log.w("PdfBox-Android", "Did not found XRef object pointed to by 'Prev' key at position " + o0O0O00);
                    break;
                }
            }
            Collections.reverse(arrayList);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C7371OooO0o0 oooO0o03 = this.bytePosToXrefMap.get((Long) it2.next());
            C9556DxDJysLV5r dxDJysLV5r2 = oooO0o03.HISPj7KHQ7;
            if (dxDJysLV5r2 != null) {
                this.resolvedXrefTrailer.HISPj7KHQ7.OooOOOo(dxDJysLV5r2);
            }
            this.resolvedXrefTrailer.xrefTable.putAll(oooO0o03.xrefTable);
        }
    }

    public final Map eyd3OXAZgV() {
        C7371OooO0o0 oooO0o0 = this.resolvedXrefTrailer;
        if (oooO0o0 == null) {
            return null;
        }
        return oooO0o0.xrefTable;
    }
}
