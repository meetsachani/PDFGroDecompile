package oOOO0O0O.o0ooO0OO;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfLiteral;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfStream;
import com.itextpdf.text.pdf.SJowARcXwM;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;
import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.o0ooO0OO.o00000oO  reason: case insensitive filesystem */
public final class C6764o00000oO {
    private static final int OBJSINSTREAM = 200;
    public C6756R7N8DF4OVS BsUTWEAMAI;
    public final SJowARcXwM DxDJysLV5r;
    public final TreeSet HISPj7KHQ7;
    public C6756R7N8DF4OVS R7N8DF4OVS;
    public int SJowARcXwM = 0;
    public int Wja3o2vx62;
    public int cWbN6pumKk;
    public long eyd3OXAZgV;

    public C6764o00000oO(SJowARcXwM sJowARcXwM) {
        TreeSet treeSet = new TreeSet();
        this.HISPj7KHQ7 = treeSet;
        treeSet.add(new o0000Ooo(0, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE));
        this.eyd3OXAZgV = sJowARcXwM.o0000OO0.o0000OO;
        this.Wja3o2vx62 = 1;
        this.DxDJysLV5r = sJowARcXwM;
    }

    public final PdfIndirectReference BsUTWEAMAI() {
        return new PdfIndirectReference(0, DxDJysLV5r());
    }

    public final int DxDJysLV5r() {
        int i = this.Wja3o2vx62;
        this.Wja3o2vx62 = i + 1;
        this.HISPj7KHQ7.add(new o0000Ooo(i, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE));
        return i;
    }

    public final o0OoOo0 HISPj7KHQ7(PdfObject pdfObject, int i, int i2, boolean z) {
        TreeSet treeSet = this.HISPj7KHQ7;
        SJowARcXwM sJowARcXwM = this.DxDJysLV5r;
        if (z && pdfObject.canBeInObjStm() && sJowARcXwM.o0000ooO) {
            if (this.SJowARcXwM >= 200) {
                eyd3OXAZgV();
            }
            if (this.BsUTWEAMAI == null) {
                this.BsUTWEAMAI = new C6756R7N8DF4OVS();
                this.R7N8DF4OVS = new C6756R7N8DF4OVS();
                this.cWbN6pumKk = DxDJysLV5r();
                this.SJowARcXwM = 0;
            }
            C6756R7N8DF4OVS r7n8df4ovs = this.R7N8DF4OVS;
            int i3 = r7n8df4ovs.o0000OO0;
            int i4 = this.SJowARcXwM;
            this.SJowARcXwM = i4 + 1;
            C6751Oooooo oooooo = sJowARcXwM.o0000oo0;
            sJowARcXwM.o0000oo0 = null;
            pdfObject.toPdf(sJowARcXwM, r7n8df4ovs);
            sJowARcXwM.o0000oo0 = oooooo;
            this.R7N8DF4OVS.OooO0oo(32);
            C6756R7N8DF4OVS r7n8df4ovs2 = this.BsUTWEAMAI;
            r7n8df4ovs2.Wja3o2vx62((double) i);
            r7n8df4ovs2.OooO0oo(32);
            r7n8df4ovs2.Wja3o2vx62((double) i3);
            r7n8df4ovs2.OooO0oo(32);
            o0000Ooo o0000ooo = new o0000Ooo(i, (long) this.cWbN6pumKk, i4, 0);
            o0OoOo0 o0oooo0 = new o0OoOo0(i, 0, pdfObject, sJowARcXwM);
            if (!treeSet.add(o0000ooo)) {
                treeSet.remove(o0000ooo);
                treeSet.add(o0000ooo);
            }
            return o0oooo0;
        } else if (sJowARcXwM.o0000ooO) {
            o0OoOo0 o0oooo02 = new o0OoOo0(i, 0, pdfObject, sJowARcXwM);
            o0000Ooo o0000ooo2 = new o0000Ooo(i, this.eyd3OXAZgV);
            if (!treeSet.add(o0000ooo2)) {
                treeSet.remove(o0000ooo2);
                treeSet.add(o0000ooo2);
            }
            o0oooo02.Wja3o2vx62(sJowARcXwM.o0000OO0);
            this.eyd3OXAZgV = sJowARcXwM.o0000OO0.o0000OO;
            return o0oooo02;
        } else {
            o0OoOo0 o0oooo03 = new o0OoOo0(i, i2, pdfObject, sJowARcXwM);
            o0000Ooo o0000ooo3 = new o0000Ooo(i, this.eyd3OXAZgV, i2);
            if (!treeSet.add(o0000ooo3)) {
                treeSet.remove(o0000ooo3);
                treeSet.add(o0000ooo3);
            }
            o0oooo03.Wja3o2vx62(sJowARcXwM.o0000OO0);
            this.eyd3OXAZgV = sJowARcXwM.o0000OO0.o0000OO;
            return o0oooo03;
        }
    }

    public final int R7N8DF4OVS() {
        return Math.max(((o0000Ooo) this.HISPj7KHQ7.last()).HISPj7KHQ7() + 1, this.Wja3o2vx62);
    }

    public final void Wja3o2vx62(PdfStream pdfStream, int i) {
        HISPj7KHQ7(pdfStream, i, 0, true);
    }

    public final void cWbN6pumKk(OutputStream outputStream, PdfIndirectReference pdfIndirectReference, PdfIndirectReference pdfIndirectReference2, PdfIndirectReference pdfIndirectReference3, PdfLiteral pdfLiteral, long j) {
        int i;
        int i2;
        OutputStream outputStream2 = outputStream;
        PdfIndirectReference pdfIndirectReference4 = pdfIndirectReference3;
        long j2 = j;
        SJowARcXwM sJowARcXwM = this.DxDJysLV5r;
        boolean z = sJowARcXwM.o0000ooO;
        TreeSet treeSet = this.HISPj7KHQ7;
        if (z) {
            eyd3OXAZgV();
            i = DxDJysLV5r();
            treeSet.add(new o0000Ooo(i, this.eyd3OXAZgV));
        } else {
            i = 0;
        }
        int HISPj7KHQ72 = ((o0000Ooo) treeSet.first()).HISPj7KHQ7();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = treeSet.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            o0000Ooo o0000ooo = (o0000Ooo) it2.next();
            if (HISPj7KHQ72 + i3 == o0000ooo.HISPj7KHQ7()) {
                i3++;
            } else {
                arrayList.add(Integer.valueOf(HISPj7KHQ72));
                arrayList.add(Integer.valueOf(i3));
                HISPj7KHQ72 = o0000ooo.HISPj7KHQ7();
                i3 = 1;
            }
        }
        arrayList.add(Integer.valueOf(HISPj7KHQ72));
        arrayList.add(Integer.valueOf(i3));
        if (sJowARcXwM.o0000ooO) {
            int i4 = 5;
            long j3 = 1095216660480L;
            for (i2 = 1; i4 > i2 && (this.eyd3OXAZgV & j3) == 0; i2 = 1) {
                j3 >>>= 8;
                i4--;
            }
            C6756R7N8DF4OVS r7n8df4ovs = new C6756R7N8DF4OVS();
            Iterator it3 = treeSet.iterator();
            while (it3.hasNext()) {
                ((o0000Ooo) it3.next()).Wja3o2vx62(i4, r7n8df4ovs);
            }
            PdfStream pdfStream = new PdfStream(r7n8df4ovs.OooOOOo());
            pdfStream.flateCompress(sJowARcXwM.o000);
            pdfStream.put(PdfName.SIZE, new PdfNumber(R7N8DF4OVS()));
            pdfStream.put(PdfName.ROOT, pdfIndirectReference);
            pdfStream.put(PdfName.INFO, pdfIndirectReference2);
            if (pdfIndirectReference4 != null) {
                pdfStream.put(PdfName.ENCRYPT, pdfIndirectReference4);
            }
            pdfStream.put(PdfName.ID, pdfLiteral);
            pdfStream.put(PdfName.W, new PdfArray(new int[]{1, i4, 2}));
            pdfStream.put(PdfName.TYPE, PdfName.XREF);
            PdfArray pdfArray = new PdfArray();
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                pdfArray.add((PdfObject) new PdfNumber(((Integer) arrayList.get(i5)).intValue()));
            }
            pdfStream.put(PdfName.INDEX, pdfArray);
            if (j2 > 0) {
                pdfStream.put(PdfName.PREV, new PdfNumber(j2));
            }
            C6751Oooooo oooooo = sJowARcXwM.o0000oo0;
            sJowARcXwM.o0000oo0 = null;
            new o0OoOo0(i, 0, pdfStream, sJowARcXwM).Wja3o2vx62(sJowARcXwM.o0000OO0);
            sJowARcXwM.o0000oo0 = oooooo;
            return;
        }
        outputStream2.write(C6636DxDJysLV5r.R7N8DF4OVS("xref\n"));
        Iterator it4 = treeSet.iterator();
        for (int i6 = 0; i6 < arrayList.size(); i6 += 2) {
            int intValue = ((Integer) arrayList.get(i6)).intValue();
            int intValue2 = ((Integer) arrayList.get(i6 + 1)).intValue();
            outputStream2.write(C6636DxDJysLV5r.R7N8DF4OVS(String.valueOf(intValue)));
            outputStream2.write(C6636DxDJysLV5r.R7N8DF4OVS(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
            outputStream2.write(C6636DxDJysLV5r.R7N8DF4OVS(String.valueOf(intValue2)));
            outputStream2.write(10);
            while (true) {
                int i7 = intValue2 - 1;
                if (intValue2 <= 0) {
                    break;
                }
                ((o0000Ooo) it4.next()).eyd3OXAZgV(outputStream2);
                intValue2 = i7;
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (this.SJowARcXwM != 0) {
            C6756R7N8DF4OVS r7n8df4ovs = this.BsUTWEAMAI;
            int i = r7n8df4ovs.o0000OO0;
            C6756R7N8DF4OVS r7n8df4ovs2 = this.R7N8DF4OVS;
            r7n8df4ovs.eyd3OXAZgV(0, r7n8df4ovs2.o0000OO0, r7n8df4ovs2.o0000OO);
            PdfStream pdfStream = new PdfStream(this.BsUTWEAMAI.OooOOOo());
            pdfStream.flateCompress(this.DxDJysLV5r.o000);
            pdfStream.put(PdfName.TYPE, PdfName.OBJSTM);
            pdfStream.put(PdfName.N, new PdfNumber(this.SJowARcXwM));
            pdfStream.put(PdfName.FIRST, new PdfNumber(i));
            Wja3o2vx62(pdfStream, this.cWbN6pumKk);
            this.BsUTWEAMAI = null;
            this.R7N8DF4OVS = null;
            this.SJowARcXwM = 0;
        }
    }
}
