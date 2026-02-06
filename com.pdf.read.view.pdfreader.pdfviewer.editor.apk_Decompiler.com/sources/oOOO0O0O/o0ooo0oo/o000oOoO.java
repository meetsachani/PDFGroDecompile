package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.ironsource.dc;
import com.itextpdf.awt.geom.AffineTransform;
import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.exceptions.IllegalPdfSyntaxException;
import com.itextpdf.text.pdf.DxDJysLV5r;
import com.itextpdf.text.pdf.HISPj7KHQ7;
import com.itextpdf.text.pdf.OooO00o;
import com.itextpdf.text.pdf.PdfAnnotation;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfFormField;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfShadingPattern;
import com.itextpdf.text.pdf.PdfStructureElement;
import com.itextpdf.text.pdf.R7N8DF4OVS;
import com.itextpdf.text.pdf.SJowARcXwM;
import com.itextpdf.text.pdf.Wja3o2vx62;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o0oo0oo.C6626R7N8DF4OVS;
import oOOO0O0O.o0oo0oo.C6629cWbN6pumKk;
import oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0oo0ooo.C6651OooOOO0;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

public class o000oOoO {
    private static HashMap<PdfName, String> abrev;
    private static final float[] unitRect = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    private boolean inText = false;
    private int mcDepth = 0;
    private ArrayList<C6798HISPj7KHQ7> mcElements = new ArrayList<>();
    public int o0000OO = 0;
    public final C6756R7N8DF4OVS o0000OO0 = new C6756R7N8DF4OVS();
    public SJowARcXwM o0000OOO;
    public R7N8DF4OVS o0000OOo;
    public ArrayList o0000Oo = new ArrayList();
    public C6740OoooOO0 o0000Oo0 = new C6740OoooOO0();
    public int o0000OoO = 10;
    public o000oOoO o0000o0 = null;
    private boolean suppressTagging = false;

    static {
        HashMap<PdfName, String> hashMap = new HashMap<>();
        abrev = hashMap;
        hashMap.put(PdfName.BITSPERCOMPONENT, "/BPC ");
        abrev.put(PdfName.COLORSPACE, "/CS ");
        abrev.put(PdfName.DECODE, "/D ");
        abrev.put(PdfName.DECODEPARMS, "/DP ");
        abrev.put(PdfName.FILTER, "/F ");
        abrev.put(PdfName.HEIGHT, "/H ");
        abrev.put(PdfName.IMAGEMASK, "/IM ");
        abrev.put(PdfName.INTENT, "/Intent ");
        abrev.put(PdfName.INTERPOLATE, "/I ");
        abrev.put(PdfName.WIDTH, "/W ");
    }

    public o000oOoO(SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM != null) {
            this.o0000OOO = sJowARcXwM;
            this.o0000OOo = sJowARcXwM.o0000OOO;
        }
    }

    public static boolean OooOO0(C6637HISPj7KHQ7 hISPj7KHQ7, C6637HISPj7KHQ7 hISPj7KHQ72) {
        if (hISPj7KHQ7 == null && hISPj7KHQ72 == null) {
            return true;
        }
        if (hISPj7KHQ7 == null || hISPj7KHQ72 == null) {
            return false;
        }
        return hISPj7KHQ7 instanceof C6711OooOOo0 ? hISPj7KHQ7.equals(hISPj7KHQ72) : hISPj7KHQ72.equals(hISPj7KHQ7);
    }

    public final void BsUTWEAMAI(C6641OooO0OO oooO0OO) {
        C6641OooO0OO oooO0OO2 = oooO0OO;
        if (!Float.isNaN(oooO0OO2.o000O0o)) {
            float[] OooOO0O = oooO0OO2.OooOO0O(1.0f);
            float f = oooO0OO2.o000OoO - OooOO0O[4];
            OooOO0O[4] = f;
            float f2 = oooO0OO2.o000O0o - OooOO0O[5];
            OooOO0O[5] = f2;
            float f3 = OooOO0O[0];
            float f4 = OooOO0O[1];
            float f5 = OooOO0O[2];
            R7N8DF4OVS(oooO0OO, (double) f3, (double) f4, (double) f5, (double) OooOO0O[3], (double) f, (double) f2);
            return;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.image.must.have.absolute.positioning", new Object[0]));
    }

    public void DxDJysLV5r(PdfAnnotation pdfAnnotation) {
        boolean z = OooOoO0() && pdfAnnotation.getRole() != null && (!(pdfAnnotation instanceof PdfFormField) || ((PdfFormField) pdfAnnotation).getKids() == null);
        if (z) {
            Oooo000(pdfAnnotation);
        }
        this.o0000OOO.OyIbF7L6XB(pdfAnnotation);
        if (z) {
            PdfStructureElement OooO = this.o0000OOo.OooO(pdfAnnotation.getId());
            if (OooO != null) {
                int OooOO0O = this.o0000OOo.OooOO0O(pdfAnnotation);
                pdfAnnotation.put(PdfName.STRUCTPARENT, new PdfNumber(OooOO0O));
                OooO.setAnnotation(pdfAnnotation, OooOOo());
                this.o0000OOO.Oooo00O().setAnnotationMark(OooOO0O, OooO.getReference());
            }
            OooO0oO(pdfAnnotation);
        }
    }

    public final void HISPj7KHQ7(float f, float f2, float f3, float f4) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f2);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f3);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f4);
    }

    public final void OooO() {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        SJowARcXwM.OooOOOO(this.o0000OOO, 1, this.o0000Oo0.OooO0o);
        SJowARcXwM.OooOOOO(this.o0000OOO, 6, this.o0000Oo0.OooO);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r("s");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OooO00o(PdfName pdfName, PdfDictionary pdfDictionary, boolean z) {
        PdfObject[] pdfObjectArr;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        int i = r7n8df4ovs.o0000OO0;
        if (pdfDictionary == null) {
            byte[] bytes = pdfName.getBytes();
            r7n8df4ovs.eyd3OXAZgV(0, bytes.length, bytes);
            r7n8df4ovs.DxDJysLV5r(" BMC");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
            OooooO0(OooOo0O() + 1);
        } else {
            byte[] bytes2 = pdfName.getBytes();
            r7n8df4ovs.eyd3OXAZgV(0, bytes2.length, bytes2);
            r7n8df4ovs.OooO0oo(32);
            if (z) {
                try {
                    pdfDictionary.toPdf(this.o0000OOO, r7n8df4ovs);
                } catch (Exception e) {
                    throw new ExceptionConverter(e);
                }
            } else {
                if (this.o0000OOO.o000O0oO.containsKey(pdfDictionary)) {
                    pdfObjectArr = this.o0000OOO.OooO0oO(pdfDictionary, (PdfIndirectReference) null);
                } else {
                    SJowARcXwM sJowARcXwM = this.o0000OOO;
                    pdfObjectArr = sJowARcXwM.OooO0oO(pdfDictionary, sJowARcXwM.o0000Oo.BsUTWEAMAI());
                }
                DxDJysLV5r OooOo = OooOo();
                PdfName eyd3OXAZgV = OooOo.eyd3OXAZgV((PdfName) pdfObjectArr[0]);
                OooOo.cWbN6pumKk.put(eyd3OXAZgV, (PdfIndirectReference) pdfObjectArr[1]);
                r7n8df4ovs.OyIbF7L6XB(eyd3OXAZgV.getBytes());
            }
            r7n8df4ovs.DxDJysLV5r(" BDC");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
            OooooO0(OooOo0O() + 1);
        }
        this.o0000OO = (r7n8df4ovs.o0000OO0 - i) + this.o0000OO;
    }

    public final void OooO0O0(PdfStructureElement pdfStructureElement, String str) {
        PdfArray pdfArray;
        PdfName pdfName = PdfName.K;
        PdfObject pdfObject = pdfStructureElement.get(pdfName);
        R7N8DF4OVS r7n8df4ovs = this.o0000OOo;
        PdfIndirectReference OooOOo = OooOOo();
        HashMap hashMap = r7n8df4ovs.o0000oo0;
        int[] iArr = (int[]) hashMap.get(OooOOo);
        if (iArr == null) {
            iArr = new int[]{hashMap.size(), 0};
            hashMap.put(OooOOo, iArr);
        }
        int i = iArr[1];
        iArr[1] = i + 1;
        int[] iArr2 = {iArr[0], i};
        int i2 = iArr2[0];
        int i3 = iArr2[1];
        if (pdfObject != null) {
            if (pdfObject.isNumber()) {
                pdfArray = new PdfArray();
                pdfArray.add(pdfObject);
                pdfStructureElement.put(pdfName, pdfArray);
            } else if (pdfObject.isArray()) {
                pdfArray = (PdfArray) pdfObject;
            } else {
                throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("unknown.object.at.k.1", pdfObject.getClass().toString()));
            }
            if (pdfArray.getAsNumber(0) != null) {
                PdfDictionary pdfDictionary = new PdfDictionary(PdfName.MCR);
                pdfDictionary.put(PdfName.PG, OooOOo());
                pdfDictionary.put(PdfName.MCID, new PdfNumber(i3));
                pdfArray.add((PdfObject) pdfDictionary);
            }
            pdfStructureElement.setPageMark(this.o0000OOo.OooOO0O(OooOOo()), -1);
        } else {
            pdfStructureElement.setPageMark(i2, i3);
            pdfStructureElement.put(PdfName.PG, OooOOo());
        }
        OooooO0(OooOo0O() + 1);
        C6756R7N8DF4OVS r7n8df4ovs2 = this.o0000OO0;
        int i4 = r7n8df4ovs2.o0000OO0;
        byte[] bytes = pdfStructureElement.get(PdfName.S).getBytes();
        r7n8df4ovs2.eyd3OXAZgV(0, bytes.length, bytes);
        r7n8df4ovs2.DxDJysLV5r(" <</MCID ");
        r7n8df4ovs2.Wja3o2vx62((double) i3);
        if (str != null) {
            r7n8df4ovs2.DxDJysLV5r("/E (");
            r7n8df4ovs2.DxDJysLV5r(str);
            r7n8df4ovs2.DxDJysLV5r(")");
        }
        r7n8df4ovs2.DxDJysLV5r(">> BDC");
        r7n8df4ovs2.OooO0oo(this.o0000OoO);
        this.o0000OO = (r7n8df4ovs2.o0000OO0 - i4) + this.o0000OO;
    }

    public final void OooO0OO(boolean z) {
        if (!this.inText) {
            this.inText = true;
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            r7n8df4ovs.DxDJysLV5r("BT");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
            if (z) {
                C6740OoooOO0 ooooOO0 = this.o0000Oo0;
                float f = ooooOO0.DxDJysLV5r;
                float f2 = ooooOO0.OooO00o;
                Oooooo0(ooooOO0.R7N8DF4OVS, ooooOO0.cWbN6pumKk, ooooOO0.SJowARcXwM, ooooOO0.OyIbF7L6XB, f2, ooooOO0.BsUTWEAMAI);
                C6740OoooOO0 ooooOO02 = this.o0000Oo0;
                ooooOO02.DxDJysLV5r = f;
                ooooOO02.OooO00o = f2;
                return;
            }
            C6740OoooOO0 ooooOO03 = this.o0000Oo0;
            ooooOO03.DxDJysLV5r = 0.0f;
            ooooOO03.BsUTWEAMAI = 0.0f;
            ooooOO03.OooO00o = 0.0f;
        } else if (!OooOoO0()) {
            throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("unbalanced.begin.end.text.operators", new Object[0]));
        }
    }

    public final void OooO0Oo() {
        boolean z;
        C6740OoooOO0 ooooOO0 = this.o0000Oo0;
        int i = ooooOO0.OooO0oO;
        boolean z2 = false;
        if (i == 0) {
            z = false;
            z2 = true;
        } else if (i == 1) {
            z = true;
        } else if (i == 2) {
            z = true;
            z2 = true;
        } else {
            z = false;
        }
        if (z2) {
            SJowARcXwM.OooOOOO(this.o0000OOO, 1, ooooOO0.OooO0o0);
        }
        if (z) {
            SJowARcXwM.OooOOOO(this.o0000OOO, 1, this.o0000Oo0.OooO0o);
        }
        SJowARcXwM.OooOOOO(this.o0000OOO, 6, this.o0000Oo0.OooO);
    }

    public final void OooO0o() {
        if (this.inText && OooOoO0()) {
            OooOOOo();
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r("W");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OooO0o0() {
        if (this.o0000OOO == null) {
            throw new NullPointerException(C6665HISPj7KHQ7.Wja3o2vx62("the.writer.in.pdfcontentbyte.is.null", new Object[0]));
        }
    }

    public final void OooO0oO(C6798HISPj7KHQ7 hISPj7KHQ7) {
        if (OooOoO0() && hISPj7KHQ7 != null && OooOo0o().contains(hISPj7KHQ7)) {
            OooO0oo(hISPj7KHQ7);
            OooOo0o().remove(hISPj7KHQ7);
        }
    }

    public final void OooO0oo(C6798HISPj7KHQ7 hISPj7KHQ7) {
        if (OooOoO0() && hISPj7KHQ7.getRole() != null) {
            PdfStructureElement OooO = this.o0000OOo.OooO(hISPj7KHQ7.getId());
            if (OooO != null) {
                OooO.writeAttributes(hISPj7KHQ7);
            }
            if ((this.o0000OOO.o000O & 1) == 0 || hISPj7KHQ7.isInline() || PdfName.ARTIFACT.equals(hISPj7KHQ7.getRole())) {
                boolean z = this.inText;
                if (z) {
                    OooOOOo();
                }
                OooOOOO();
                if (z) {
                    OooO0OO(true);
                }
            }
        }
    }

    public final void OooOO0O(double d, double d2, double d3, double d4, double d5, double d6) {
        if (this.inText && OooOoO0()) {
            OooOOOo();
        }
        this.o0000Oo0.OooO0oo.concatenate(new AffineTransform(d, d2, d3, d4, d5, d6));
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d2);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d3);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d4);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d5);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d6);
        r7n8df4ovs.DxDJysLV5r(" cm");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OooOO0o(double d, double d2, double d3, double d4, double d5, double d6) {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d2);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d3);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d4);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d5);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d6);
        r7n8df4ovs.DxDJysLV5r(" c");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OooOOO(float f, float f2) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5 = (double) 0.0f;
        double d6 = (double) f;
        double d7 = (double) f2;
        if (d5 > d6) {
            d = d5;
            d2 = d6;
        } else {
            d2 = d5;
            d = d6;
        }
        if (d5 > d7) {
            d3 = d5;
            d4 = d7;
        } else {
            d4 = d5;
            d3 = d7;
        }
        OoooO0();
        OoooOOO(new C6637HISPj7KHQ7(PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM));
        Ooooo0o(1.0f);
        OoooOoo(0);
        double d8 = d - d2;
        double d9 = d3 - d4;
        Oooo00o(d2, d4, d8, d9);
        o00o0O();
        Ooooo0o(1.0f);
        OoooOoo(0);
        OoooOO0(new C6637HISPj7KHQ7(255, 255, 255));
        Oooo00o(d2 + 0.5d, d4 + 0.5d, d8 - 1.0d, d9 - 1.0d);
        OooOOo0();
        OoooOOO(new C6637HISPj7KHQ7(PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM));
        Ooooo0o(1.0f);
        OoooOoo(0);
        double d10 = d2 + 1.0d;
        double d11 = d4 + 1.5d;
        OooOoo(d10, d11);
        double d12 = d;
        double d13 = d12 - 1.5d;
        OooOoO(d13, d11);
        double d14 = d3 - 1.0d;
        OooOoO(d13, d14);
        o00o0O();
        OoooOOO(new C6637HISPj7KHQ7(160, 160, 160));
        Ooooo0o(1.0f);
        OoooOoo(0);
        OooOoo(d10, d4 + 1.0d);
        OooOoO(d10, d14);
        OooOoO(d12 - 1.0d, d14);
        o00o0O();
        OoooOOO(new C6637HISPj7KHQ7(0, 0, 0));
        Ooooo0o(1.0f);
        OoooOoo(0);
        double d15 = d2 + 2.0d;
        OooOoo(d15, d4 + 2.0d);
        double d16 = d3 - 2.0d;
        OooOoO(d15, d16);
        OooOoO(d12 - 2.0d, d16);
        o00o0O();
        Oooo0oO();
    }

    public final void OooOOO0(float f, float f2, boolean z) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5 = (double) 0.0f;
        double d6 = (double) f;
        double d7 = (double) f2;
        if (d5 > d6) {
            d = d5;
            d2 = d6;
        } else {
            d2 = d5;
            d = d6;
        }
        if (d5 > d7) {
            d3 = d5;
            d4 = d7;
        } else {
            d4 = d5;
            d3 = d7;
        }
        OoooO0();
        Ooooo0o(1.0f);
        OoooOoo(1);
        OoooOOO(new C6637HISPj7KHQ7(PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM));
        OyIbF7L6XB(d2 + 1.0d, d4 + 1.0d, d - 1.0d, d3 - 1.0d, 0.0d, 360.0d);
        o00o0O();
        Ooooo0o(1.0f);
        OoooOoo(1);
        OoooOOO(new C6637HISPj7KHQ7(160, 160, 160));
        double d8 = d2;
        OyIbF7L6XB(d8 + 0.5d, d4 + 0.5d, d - 0.5d, d3 - 0.5d, 45.0d, 180.0d);
        o00o0O();
        Ooooo0o(1.0f);
        OoooOoo(1);
        OoooOOO(new C6637HISPj7KHQ7(0, 0, 0));
        OyIbF7L6XB(d8 + 1.5d, d4 + 1.5d, d - 1.5d, d3 - 1.5d, 45.0d, 180.0d);
        o00o0O();
        if (z) {
            Ooooo0o(1.0f);
            OoooOoo(1);
            OoooOO0(new C6637HISPj7KHQ7(0, 0, 0));
            OyIbF7L6XB(d8 + 4.0d, d4 + 4.0d, d - 4.0d, d3 - 4.0d, 0.0d, 360.0d);
            OooOOo0();
        }
        Oooo0oO();
    }

    public final void OooOOOO() {
        if (OooOo0O() != 0) {
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            int i = r7n8df4ovs.o0000OO0;
            OooooO0(OooOo0O() - 1);
            r7n8df4ovs.DxDJysLV5r("EMC");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
            this.o0000OO = (r7n8df4ovs.o0000OO0 - i) + this.o0000OO;
            return;
        }
        throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("unbalanced.begin.end.marked.content.operators", new Object[0]));
    }

    public final void OooOOOo() {
        if (this.inText) {
            this.inText = false;
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            r7n8df4ovs.DxDJysLV5r("ET");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
        } else if (!OooOoO0()) {
            throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("unbalanced.begin.end.text.operators", new Object[0]));
        }
    }

    public PdfIndirectReference OooOOo() {
        SJowARcXwM sJowARcXwM = this.o0000OOO;
        return sJowARcXwM.OooOoo0(sJowARcXwM.o0000o0O);
    }

    public final void OooOOo0() {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        SJowARcXwM.OooOOOO(this.o0000OOO, 1, this.o0000Oo0.OooO0o0);
        SJowARcXwM.OooOOOO(this.o0000OOO, 6, this.o0000Oo0.OooO);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r("f");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public o000oOoO OooOOoo() {
        o000oOoO o000oooo = new o000oOoO(this.o0000OOO);
        o000oooo.o0000o0 = this;
        return o000oooo;
    }

    public DxDJysLV5r OooOo() {
        return this.o0000OOo.o000Oo;
    }

    public final boolean OooOo0() {
        return this.inText;
    }

    public final float OooOo00(String str) {
        C6740OoooOO0 ooooOO0 = this.o0000Oo0;
        HISPj7KHQ7 hISPj7KHQ7 = ooooOO0.HISPj7KHQ7.eyd3OXAZgV;
        float OooO0o = hISPj7KHQ7.OooO0o(str, ooooOO0.eyd3OXAZgV);
        if (this.o0000Oo0.OooO0OO != 0.0f && str.length() > 1) {
            OooO0o += this.o0000Oo0.OooO0OO * ((float) (str.length() - 1));
        }
        if (this.o0000Oo0.OooO0Oo != 0.0f && !hISPj7KHQ7.OooO0oO()) {
            for (int i = 0; i < str.length() - 1; i++) {
                if (str.charAt(i) == ' ') {
                    OooO0o += this.o0000Oo0.OooO0Oo;
                }
            }
        }
        float f = this.o0000Oo0.OooO0O0;
        return ((double) f) != 100.0d ? (OooO0o * f) / 100.0f : OooO0o;
    }

    public final int OooOo0O() {
        o000oOoO o000oooo = this.o0000o0;
        return o000oooo != null ? o000oooo.OooOo0O() : this.mcDepth;
    }

    public final ArrayList OooOo0o() {
        o000oOoO o000oooo = this.o0000o0;
        return o000oooo != null ? o000oooo.OooOo0o() : this.mcElements;
    }

    public final void OooOoO(double d, double d2) {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d2);
        r7n8df4ovs.DxDJysLV5r(" l");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public boolean OooOoO0() {
        SJowARcXwM sJowARcXwM = this.o0000OOO;
        return sJowARcXwM != null && sJowARcXwM.o000O0oo && !this.suppressTagging;
    }

    public final void OooOoOO(float f, float f2) {
        OooOoO((double) f, (double) f2);
    }

    public final void OooOoo(double d, double d2) {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d2);
        r7n8df4ovs.DxDJysLV5r(" m");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OooOoo0(float f, float f2) {
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        C6740OoooOO0 ooooOO0 = this.o0000Oo0;
        ooooOO0.DxDJysLV5r += f;
        ooooOO0.BsUTWEAMAI += f2;
        if (OooOoO0()) {
            C6740OoooOO0 ooooOO02 = this.o0000Oo0;
            float f3 = ooooOO02.DxDJysLV5r;
            if (f3 != ooooOO02.OooO00o) {
                Oooooo0(ooooOO02.R7N8DF4OVS, ooooOO02.cWbN6pumKk, ooooOO02.SJowARcXwM, ooooOO02.OyIbF7L6XB, f3, ooooOO02.BsUTWEAMAI);
                return;
            }
        }
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f2);
        r7n8df4ovs.DxDJysLV5r(" Td");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OooOooO(float f, float f2) {
        OooOoo((double) f, (double) f2);
    }

    public final void OooOooo() {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r(dc.q);
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void Oooo(C6637HISPj7KHQ7 hISPj7KHQ7, boolean z) {
        if (z) {
            this.o0000Oo0.OooO0o0 = hISPj7KHQ7;
        } else {
            this.o0000Oo0.OooO0o = hISPj7KHQ7;
        }
    }

    public final void Oooo0(float f, float f2, float f3, float f4) {
        Oooo00o((double) f, (double) f2, (double) f3, (double) f4);
    }

    public final void Oooo000(C6798HISPj7KHQ7 hISPj7KHQ7) {
        if (OooOoO0()) {
            R7N8DF4OVS r7n8df4ovs = this.o0000OOo;
            if (r7n8df4ovs.o0000oOo) {
                r7n8df4ovs.o0000oOo = false;
                this.o0000OOO.OooOoO0().Oooo000(this.o0000OOo);
            }
            if (hISPj7KHQ7 != null && !OooOo0o().contains(hISPj7KHQ7)) {
                PdfStructureElement Oooo00O = Oooo00O(hISPj7KHQ7);
                OooOo0o().add(hISPj7KHQ7);
                if (Oooo00O != null) {
                    this.o0000OOo.OooOo0O(hISPj7KHQ7.getId(), Oooo00O);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.itextpdf.text.pdf.PdfStructureElement Oooo00O(oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7 r8) {
        /*
            r7 = this;
            boolean r0 = r7.OooOoO0()
            r1 = 0
            if (r0 == 0) goto L_0x0162
            java.util.ArrayList r0 = r7.OooOo0o()
            int r0 = r0.size()
            r2 = 1
            if (r0 <= 0) goto L_0x0026
            java.util.ArrayList r0 = r7.OooOo0o()
            java.util.ArrayList r3 = r7.OooOo0o()
            int r3 = r3.size()
            int r3 = r3 - r2
            java.lang.Object r0 = r0.get(r3)
            oOOO0O0O.o0ooOO0O.HISPj7KHQ7 r0 = (oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7) r0
            goto L_0x0027
        L_0x0026:
            r0 = r1
        L_0x0027:
            com.itextpdf.text.pdf.SJowARcXwM r3 = r7.o0000OOO
            if (r0 == 0) goto L_0x0044
            r3.getClass()
            com.itextpdf.text.pdf.PdfName r4 = r0.getRole()
            if (r4 == 0) goto L_0x0040
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.ARTIFACT
            com.itextpdf.text.pdf.PdfName r5 = r0.getRole()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0044
        L_0x0040:
            r8.setRole(r1)
            goto L_0x006d
        L_0x0044:
            int r3 = r3.o000O
            r3 = r3 & r2
            if (r3 == 0) goto L_0x006d
            boolean r3 = r8.isInline()
            if (r3 == 0) goto L_0x006d
            com.itextpdf.text.pdf.PdfName r3 = r8.getRole()
            if (r3 != 0) goto L_0x006d
            if (r0 == 0) goto L_0x005e
            boolean r0 = r0.isInline()
            if (r0 == 0) goto L_0x005e
            goto L_0x006d
        L_0x005e:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "inline.elements.with.role.null.are.not.allowed"
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r0)
            r8.<init>(r0)
            throw r8
        L_0x006d:
            com.itextpdf.text.pdf.PdfName r0 = r8.getRole()
            if (r0 == 0) goto L_0x0162
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.ARTIFACT
            com.itextpdf.text.pdf.PdfName r3 = r8.getRole()
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00ca
            com.itextpdf.text.pdf.R7N8DF4OVS r3 = r7.o0000OOo
            com.itextpdf.text.AccessibleElementId r4 = r8.getId()
            com.itextpdf.text.pdf.PdfStructureElement r3 = r3.OooO(r4)
            if (r3 != 0) goto L_0x00cb
            com.itextpdf.text.pdf.PdfStructureElement r3 = new com.itextpdf.text.pdf.PdfStructureElement
            java.util.ArrayList r4 = r7.OooOo0o()
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x00b5
            com.itextpdf.text.pdf.R7N8DF4OVS r4 = r7.o0000OOo
            java.util.ArrayList r5 = r7.OooOo0o()
            java.util.ArrayList r6 = r7.OooOo0o()
            int r6 = r6.size()
            int r6 = r6 - r2
            java.lang.Object r5 = r5.get(r6)
            oOOO0O0O.o0ooOO0O.HISPj7KHQ7 r5 = (oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7) r5
            com.itextpdf.text.AccessibleElementId r5 = r5.getId()
            com.itextpdf.text.pdf.PdfStructureElement r4 = r4.OooO(r5)
            goto L_0x00b6
        L_0x00b5:
            r4 = r1
        L_0x00b6:
            if (r4 != 0) goto L_0x00be
            com.itextpdf.text.pdf.SJowARcXwM r4 = r7.o0000OOO
            com.itextpdf.text.pdf.PdfStructureTreeRoot r4 = r4.Oooo00O()
        L_0x00be:
            com.itextpdf.text.pdf.PdfName r5 = r8.getRole()
            com.itextpdf.text.AccessibleElementId r6 = r8.getId()
            r3.<init>(r4, r5, r6)
            goto L_0x00cb
        L_0x00ca:
            r3 = r1
        L_0x00cb:
            com.itextpdf.text.pdf.PdfName r4 = r8.getRole()
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x011e
            java.util.HashMap r0 = r8.getAccessibleAttributes()
            if (r0 == 0) goto L_0x010a
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L_0x010a
            com.itextpdf.text.pdf.PdfDictionary r1 = new com.itextpdf.text.pdf.PdfDictionary
            r1.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x00ee:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x010a
            java.lang.Object r4 = r0.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            com.itextpdf.text.pdf.PdfName r5 = (com.itextpdf.text.pdf.PdfName) r5
            java.lang.Object r4 = r4.getValue()
            com.itextpdf.text.pdf.PdfObject r4 = (com.itextpdf.text.pdf.PdfObject) r4
            r1.put(r5, r4)
            goto L_0x00ee
        L_0x010a:
            boolean r0 = r7.inText
            if (r0 == 0) goto L_0x0111
            r7.OooOOOo()
        L_0x0111:
            com.itextpdf.text.pdf.PdfName r8 = r8.getRole()
            r7.OooO00o(r8, r1, r2)
            if (r0 == 0) goto L_0x0161
            r7.OooO0OO(r2)
            goto L_0x0161
        L_0x011e:
            com.itextpdf.text.pdf.SJowARcXwM r4 = r7.o0000OOO
            int r4 = r4.o000O
            r4 = r4 & r2
            if (r4 == 0) goto L_0x0135
            boolean r4 = r8.isInline()
            if (r4 != 0) goto L_0x0135
            com.itextpdf.text.pdf.PdfName r4 = r8.getRole()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x0161
        L_0x0135:
            boolean r0 = r7.inText
            if (r0 == 0) goto L_0x013c
            r7.OooOOOo()
        L_0x013c:
            java.util.HashMap r4 = r8.getAccessibleAttributes()
            if (r4 == 0) goto L_0x0159
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.E
            com.itextpdf.text.pdf.PdfObject r5 = r8.getAccessibleAttribute(r4)
            if (r5 == 0) goto L_0x0159
            com.itextpdf.text.pdf.PdfObject r5 = r8.getAccessibleAttribute(r4)
            java.lang.String r5 = r5.toString()
            r7.OooO0O0(r3, r5)
            r8.setAccessibleAttribute(r4, r1)
            goto L_0x015c
        L_0x0159:
            r7.OooO0O0(r3, r1)
        L_0x015c:
            if (r0 == 0) goto L_0x0161
            r7.OooO0OO(r2)
        L_0x0161:
            r1 = r3
        L_0x0162:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000oOoO.Oooo00O(oOOO0O0O.o0ooOO0O.HISPj7KHQ7):com.itextpdf.text.pdf.PdfStructureElement");
    }

    public final void Oooo00o(double d, double d2, double d3, double d4) {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d2);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d3);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62(d4);
        r7n8df4ovs.DxDJysLV5r(" re");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    /* JADX WARNING: Removed duplicated region for block: B:77:0x0162  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0O0(oOOO0O0O.o0oo0ooo.C6650OooOOO r25) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            float r2 = r1.o0000OO0
            float r3 = r1.o0000OO
            float r4 = r1.o0000OOO
            float r5 = r1.o0000OOo
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r6 = r1.o0000Oo
            if (r6 == 0) goto L_0x0023
            r24.OoooO0()
            r0.OoooOO0(r6)
            float r6 = r4 - r2
            float r7 = r5 - r3
            r0.Oooo0(r2, r3, r6, r7)
            r24.OooOOo0()
            r24.Oooo0oO()
        L_0x0023:
            boolean r6 = r25.cWbN6pumKk()
            if (r6 != 0) goto L_0x002a
            return
        L_0x002a:
            boolean r6 = r1.o0000o0
            r7 = 4
            r8 = 8
            r9 = 2
            r10 = 1
            if (r6 == 0) goto L_0x01d4
            float r2 = r1.o0000OOo
            float r3 = r1.o0000OO
            float r4 = r1.o0000OOO
            float r5 = r1.o0000OO0
            float r6 = r1.o0000oO0
            float r6 = r1.DxDJysLV5r(r6, r10)
            float r11 = r1.o0000oOO
            float r9 = r1.DxDJysLV5r(r11, r9)
            float r11 = r1.o0000o
            float r8 = r1.DxDJysLV5r(r11, r8)
            float r11 = r1.o0000o0o
            float r7 = r1.DxDJysLV5r(r11, r7)
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r11 = r1.o000
            if (r11 != 0) goto L_0x0059
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r11 = r1.o0000oOo
        L_0x0059:
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r12 = r1.o000O000
            if (r12 != 0) goto L_0x005f
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r12 = r1.o0000oOo
        L_0x005f:
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r13 = r1.o0000ooO
            if (r13 != 0) goto L_0x0065
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r13 = r1.o0000oOo
        L_0x0065:
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r14 = r1.o0000oo0
            if (r14 != 0) goto L_0x006b
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r14 = r1.o0000oOo
        L_0x006b:
            r24.OoooO0()
            r1 = 0
            r0.OoooOoo(r1)
            r0.Ooooo00(r1)
            r15 = 0
            int r16 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            r17 = 0
            r18 = 1073741824(0x40000000, float:2.0)
            if (r16 <= 0) goto L_0x009c
            r0.Ooooo0o(r6)
            if (r11 != 0) goto L_0x0087
            r24.Oooo0o()
            goto L_0x008a
        L_0x0087:
            r0.OoooOOO(r11)
        L_0x008a:
            float r16 = r6 / r18
            float r1 = r2 - r16
            r0.OooOooO(r5, r1)
            r0.OooOoOO(r4, r1)
            r24.o00o0O()
            r1 = r6
            r16 = r10
            r10 = r11
            goto L_0x00a1
        L_0x009c:
            r1 = r15
            r10 = r17
            r16 = 0
        L_0x00a1:
            int r20 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r20 <= 0) goto L_0x00cf
            int r20 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r20 == 0) goto L_0x00ad
            r0.Ooooo0o(r9)
            r1 = r9
        L_0x00ad:
            if (r16 == 0) goto L_0x00b5
            boolean r20 = OooOO0(r10, r12)
            if (r20 != 0) goto L_0x00c1
        L_0x00b5:
            if (r12 != 0) goto L_0x00bb
            r24.Oooo0o()
            goto L_0x00be
        L_0x00bb:
            r0.OoooOOO(r12)
        L_0x00be:
            r10 = r12
            r16 = 1
        L_0x00c1:
            float r20 = r9 / r18
            float r15 = r20 + r3
            r0.OooOooO(r4, r15)
            r0.OooOoOO(r5, r15)
            r24.o00o0O()
            r15 = 0
        L_0x00cf:
            int r20 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r20 <= 0) goto L_0x015b
            int r15 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r15 == 0) goto L_0x00db
            r0.Ooooo0o(r8)
            r1 = r8
        L_0x00db:
            if (r16 == 0) goto L_0x00e3
            boolean r15 = OooOO0(r10, r13)
            if (r15 != 0) goto L_0x00ef
        L_0x00e3:
            if (r13 != 0) goto L_0x00e9
            r24.Oooo0o()
            goto L_0x00ec
        L_0x00e9:
            r0.OoooOOO(r13)
        L_0x00ec:
            r10 = r13
            r16 = 1
        L_0x00ef:
            boolean r15 = OooOO0(r11, r13)
            boolean r20 = OooOO0(r12, r13)
            float r21 = r8 / r18
            r22 = r1
            float r1 = r4 - r21
            if (r15 == 0) goto L_0x0103
            r23 = r10
            r10 = r2
            goto L_0x0109
        L_0x0103:
            float r21 = r2 - r6
            r23 = r10
            r10 = r21
        L_0x0109:
            r0.OooOooO(r1, r10)
            if (r20 == 0) goto L_0x0110
            r10 = r3
            goto L_0x0112
        L_0x0110:
            float r10 = r3 + r9
        L_0x0112:
            r0.OooOoOO(r1, r10)
            r24.o00o0O()
            if (r15 == 0) goto L_0x0127
            if (r20 != 0) goto L_0x011d
            goto L_0x0127
        L_0x011d:
            r13 = r17
            r1 = r22
            r10 = r23
        L_0x0123:
            r4 = 0
            r19 = 0
            goto L_0x015e
        L_0x0127:
            if (r13 != 0) goto L_0x012d
            r24.Oooo0o0()
            goto L_0x0130
        L_0x012d:
            r0.OoooOO0(r13)
        L_0x0130:
            if (r15 != 0) goto L_0x0142
            r0.OooOooO(r4, r2)
            float r1 = r2 - r6
            r0.OooOoOO(r4, r1)
            float r10 = r4 - r8
            r0.OooOoOO(r10, r1)
            r24.OooOOo0()
        L_0x0142:
            if (r20 != 0) goto L_0x0153
            r0.OooOooO(r4, r3)
            float r1 = r3 + r9
            r0.OooOoOO(r4, r1)
            float r4 = r4 - r8
            r0.OooOoOO(r4, r1)
            r24.OooOOo0()
        L_0x0153:
            r1 = r22
            r10 = r23
            r4 = 0
            r19 = 1
            goto L_0x015e
        L_0x015b:
            r13 = r17
            goto L_0x0123
        L_0x015e:
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x01d0
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x0169
            r0.Ooooo0o(r7)
        L_0x0169:
            if (r16 == 0) goto L_0x0171
            boolean r1 = OooOO0(r10, r14)
            if (r1 != 0) goto L_0x017a
        L_0x0171:
            if (r14 != 0) goto L_0x0177
            r24.Oooo0o()
            goto L_0x017a
        L_0x0177:
            r0.OoooOOO(r14)
        L_0x017a:
            boolean r1 = OooOO0(r11, r14)
            boolean r4 = OooOO0(r12, r14)
            float r8 = r7 / r18
            float r8 = r8 + r5
            if (r1 == 0) goto L_0x0189
            r10 = r2
            goto L_0x018b
        L_0x0189:
            float r10 = r2 - r6
        L_0x018b:
            r0.OooOooO(r8, r10)
            if (r4 == 0) goto L_0x0192
            r10 = r3
            goto L_0x0194
        L_0x0192:
            float r10 = r3 + r9
        L_0x0194:
            r0.OooOoOO(r8, r10)
            r24.o00o0O()
            if (r1 == 0) goto L_0x019e
            if (r4 != 0) goto L_0x01d0
        L_0x019e:
            if (r19 == 0) goto L_0x01a6
            boolean r8 = OooOO0(r13, r14)
            if (r8 != 0) goto L_0x01af
        L_0x01a6:
            if (r14 != 0) goto L_0x01ac
            r24.Oooo0o0()
            goto L_0x01af
        L_0x01ac:
            r0.OoooOO0(r14)
        L_0x01af:
            if (r1 != 0) goto L_0x01c0
            r0.OooOooO(r5, r2)
            float r2 = r2 - r6
            r0.OooOoOO(r5, r2)
            float r1 = r5 + r7
            r0.OooOoOO(r1, r2)
            r24.OooOOo0()
        L_0x01c0:
            if (r4 != 0) goto L_0x01d0
            r0.OooOooO(r5, r3)
            float r3 = r3 + r9
            r0.OooOoOO(r5, r3)
            float r5 = r5 + r7
            r0.OooOoOO(r5, r3)
            r24.OooOOo0()
        L_0x01d0:
            r24.Oooo0oO()
            goto L_0x022d
        L_0x01d4:
            float r6 = r1.o0000o0O
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r10 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r10 == 0) goto L_0x01df
            r0.Ooooo0o(r6)
        L_0x01df:
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r6 = r1.o0000oOo
            if (r6 == 0) goto L_0x01e6
            r0.OoooOOO(r6)
        L_0x01e6:
            r10 = 15
            boolean r10 = r1.R7N8DF4OVS(r10)
            if (r10 == 0) goto L_0x01f4
            float r4 = r4 - r2
            float r5 = r5 - r3
            r0.Oooo0(r2, r3, r4, r5)
            goto L_0x0225
        L_0x01f4:
            boolean r8 = r1.R7N8DF4OVS(r8)
            if (r8 == 0) goto L_0x0200
            r0.OooOooO(r4, r3)
            r0.OooOoOO(r4, r5)
        L_0x0200:
            boolean r7 = r1.R7N8DF4OVS(r7)
            if (r7 == 0) goto L_0x020c
            r0.OooOooO(r2, r3)
            r0.OooOoOO(r2, r5)
        L_0x020c:
            boolean r7 = r1.R7N8DF4OVS(r9)
            if (r7 == 0) goto L_0x0218
            r0.OooOooO(r2, r3)
            r0.OooOoOO(r4, r3)
        L_0x0218:
            r3 = 1
            boolean r1 = r1.R7N8DF4OVS(r3)
            if (r1 == 0) goto L_0x0225
            r0.OooOooO(r2, r5)
            r0.OooOoOO(r4, r5)
        L_0x0225:
            r24.o00o0O()
            if (r6 == 0) goto L_0x022d
            r24.Oooo0o()
        L_0x022d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o000oOoO.Oooo0O0(oOOO0O0O.o0oo0ooo.OooOOO):void");
    }

    public final void Oooo0OO() {
        this.o0000OO0.o0000OO0 = 0;
        this.o0000OO = 0;
        Oooo0oo();
        this.o0000Oo0 = new C6740OoooOO0();
        this.o0000Oo = new ArrayList();
    }

    public final void Oooo0o() {
        Oooo(new C6720OooOoOO(), false);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r("0 G");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void Oooo0o0() {
        Oooo(new C6720OooOoOO(), true);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r("0 g");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void Oooo0oO() {
        SJowARcXwM.OooOOOO(this.o0000OOO, 12, "Q");
        if (this.inText && OooOoO0()) {
            OooOOOo();
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r("Q");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
        int size = this.o0000Oo.size() - 1;
        if (size >= 0) {
            this.o0000Oo0.HISPj7KHQ7((C6740OoooOO0) this.o0000Oo.get(size));
            this.o0000Oo.remove(size);
            return;
        }
        throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("unbalanced.save.restore.state.operators", new Object[0]));
    }

    public final void Oooo0oo() {
        if (OooOo0O() == 0) {
            if (this.inText) {
                if (OooOoO0()) {
                    OooOOOo();
                } else {
                    throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("unbalanced.begin.end.text.operators", new Object[0]));
                }
            }
            if (!this.o0000Oo.isEmpty()) {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("unbalanced.save.restore.state.operators", new Object[0]));
            }
            return;
        }
        throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("unbalanced.marked.content.operators", new Object[0]));
    }

    public void OoooO() {
        OooO0o0();
        this.o0000Oo0.Wja3o2vx62 = this.o0000OOO.OooO0o0();
        DxDJysLV5r OooOo = OooOo();
        C6707OooOOO0 oooOOO0 = this.o0000Oo0.Wja3o2vx62;
        OooOo.HISPj7KHQ7(oooOOO0.Wja3o2vx62, oooOOO0.HISPj7KHQ7);
        throw null;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0ooO0OO.OoooOO0, java.lang.Object] */
    public final void OoooO0() {
        SJowARcXwM.OooOOOO(this.o0000OOO, 12, CampaignEx.JSON_KEY_AD_Q);
        if (this.inText && OooOoO0()) {
            OooOOOo();
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r(CampaignEx.JSON_KEY_AD_Q);
        r7n8df4ovs.OooO0oo(this.o0000OoO);
        ArrayList arrayList = this.o0000Oo;
        C6740OoooOO0 ooooOO0 = this.o0000Oo0;
        ? obj = new Object();
        obj.DxDJysLV5r = 0.0f;
        obj.BsUTWEAMAI = 0.0f;
        obj.R7N8DF4OVS = 1.0f;
        obj.cWbN6pumKk = 0.0f;
        obj.SJowARcXwM = 0.0f;
        obj.OyIbF7L6XB = 1.0f;
        obj.OooO00o = 0.0f;
        obj.OooO0O0 = 100.0f;
        obj.OooO0OO = 0.0f;
        obj.OooO0Oo = 0.0f;
        obj.OooO0o0 = new C6720OooOoOO();
        obj.OooO0o = new C6720OooOoOO();
        obj.OooO0oO = 0;
        obj.OooO0oo = new AffineTransform();
        obj.OooO = null;
        obj.HISPj7KHQ7(ooooOO0);
        arrayList.add(obj);
    }

    public final ArrayList OoooO00() {
        ArrayList arrayList = new ArrayList();
        if (OooOoO0()) {
            arrayList = OooOo0o();
            for (int i = 0; i < arrayList.size(); i++) {
                OooO0oo((C6798HISPj7KHQ7) arrayList.get(i));
            }
            OooooOO(new ArrayList());
        }
        return arrayList;
    }

    public final void OoooO0O(float f) {
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        this.o0000Oo0.OooO0OO = f;
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.DxDJysLV5r(" Tc");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OoooOO0(C6637HISPj7KHQ7 hISPj7KHQ7) {
        int R7N8DF4OVS = C6711OooOOo0.R7N8DF4OVS(hISPj7KHQ7);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        switch (R7N8DF4OVS) {
            case 1:
                OoooOoO(((C6720OooOoOO) hISPj7KHQ7).SJowARcXwM());
                break;
            case 2:
                C6705OooOO0o oooOO0o = (C6705OooOO0o) hISPj7KHQ7;
                float f = oooOO0o.DxDJysLV5r;
                float f2 = oooOO0o.BsUTWEAMAI;
                float f3 = oooOO0o.R7N8DF4OVS;
                float f4 = oooOO0o.cWbN6pumKk;
                Oooo(new C6705OooOO0o(f, f2, f3, f4), true);
                HISPj7KHQ7(f, f2, f3, f4);
                r7n8df4ovs.DxDJysLV5r(" k");
                r7n8df4ovs.OooO0oo(this.o0000OoO);
                break;
            case 3:
                ((C6766o0000oO) hISPj7KHQ7).getClass();
                OoooO();
                throw null;
            case 4:
                ((C6725Oooo) hISPj7KHQ7).getClass();
                throw null;
            case 5:
                PdfShadingPattern pdfShadingPattern = ((C6767o0000oo) hISPj7KHQ7).DxDJysLV5r;
                this.o0000OOO.OooO0oo(pdfShadingPattern);
                DxDJysLV5r OooOo = OooOo();
                PdfName patternName = pdfShadingPattern.getPatternName();
                PdfIndirectReference patternReference = pdfShadingPattern.getPatternReference();
                PdfName eyd3OXAZgV = OooOo.eyd3OXAZgV(patternName);
                OooOo.DxDJysLV5r.put(eyd3OXAZgV, patternReference);
                Oooo(new C6767o0000oo(pdfShadingPattern), true);
                byte[] bytes = PdfName.PATTERN.getBytes();
                r7n8df4ovs.getClass();
                r7n8df4ovs.eyd3OXAZgV(0, bytes.length, bytes);
                r7n8df4ovs.DxDJysLV5r(" cs ");
                byte[] bytes2 = eyd3OXAZgV.getBytes();
                r7n8df4ovs.eyd3OXAZgV(0, bytes2.length, bytes2);
                r7n8df4ovs.DxDJysLV5r(" scn");
                r7n8df4ovs.OooO0oo(this.o0000OoO);
                C6707OooOOO0 colorDetails = pdfShadingPattern.getColorDetails();
                if (colorDetails != null) {
                    OooOo.HISPj7KHQ7(colorDetails.Wja3o2vx62, colorDetails.HISPj7KHQ7);
                    break;
                }
                break;
            case 6:
                ((C6709OooOOOo) hISPj7KHQ7).getClass();
                OooO0o0();
                this.o0000Oo0.Wja3o2vx62 = this.o0000OOO.OooO0o0();
                DxDJysLV5r OooOo2 = OooOo();
                C6707OooOOO0 oooOOO0 = this.o0000Oo0.Wja3o2vx62;
                OooOo2.HISPj7KHQ7(oooOOO0.Wja3o2vx62, oooOOO0.HISPj7KHQ7);
                new C6709OooOOOo();
                throw null;
            case 7:
                C6728Oooo00O oooo00O = (C6728Oooo00O) hISPj7KHQ7;
                oooo00O.getClass();
                float OooO00o = oooo00O.OooO00o();
                float SJowARcXwM = oooo00O.SJowARcXwM();
                float OyIbF7L6XB = oooo00O.OyIbF7L6XB();
                OooO0o0();
                this.o0000Oo0.Wja3o2vx62 = this.o0000OOO.OooO0o0();
                DxDJysLV5r OooOo3 = OooOo();
                C6707OooOOO0 oooOOO02 = this.o0000Oo0.Wja3o2vx62;
                OooOo3.HISPj7KHQ7(oooOOO02.Wja3o2vx62, oooOOO02.HISPj7KHQ7);
                new C6728Oooo00O(OooO00o, SJowARcXwM, OyIbF7L6XB);
                throw null;
            default:
                int DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
                int eyd3OXAZgV2 = hISPj7KHQ7.eyd3OXAZgV();
                int Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
                Oooo(new C6637HISPj7KHQ7(DxDJysLV5r, eyd3OXAZgV2, Wja3o2vx62), true);
                Wja3o2vx62(((float) (DxDJysLV5r & 255)) / 255.0f, ((float) (eyd3OXAZgV2 & 255)) / 255.0f, ((float) (Wja3o2vx62 & 255)) / 255.0f);
                r7n8df4ovs.DxDJysLV5r(" rg");
                r7n8df4ovs.OooO0oo(this.o0000OoO);
                break;
        }
        int HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
        if (HISPj7KHQ7 < 255) {
            PdfGState pdfGState = new PdfGState();
            pdfGState.setFillOpacity(((float) HISPj7KHQ7) / 255.0f);
            OoooOo0(pdfGState);
        }
    }

    public final void OoooOOO(C6637HISPj7KHQ7 hISPj7KHQ7) {
        int R7N8DF4OVS = C6711OooOOo0.R7N8DF4OVS(hISPj7KHQ7);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        switch (R7N8DF4OVS) {
            case 1:
                float SJowARcXwM = ((C6720OooOoOO) hISPj7KHQ7).SJowARcXwM();
                Oooo(new C6720OooOoOO(SJowARcXwM), false);
                C6756R7N8DF4OVS r7n8df4ovs2 = this.o0000OO0;
                r7n8df4ovs2.Wja3o2vx62((double) SJowARcXwM);
                r7n8df4ovs2.DxDJysLV5r(" G");
                r7n8df4ovs2.OooO0oo(this.o0000OoO);
                break;
            case 2:
                C6705OooOO0o oooOO0o = (C6705OooOO0o) hISPj7KHQ7;
                float f = oooOO0o.DxDJysLV5r;
                float f2 = oooOO0o.BsUTWEAMAI;
                float f3 = oooOO0o.R7N8DF4OVS;
                float f4 = oooOO0o.cWbN6pumKk;
                Oooo(new C6705OooOO0o(f, f2, f3, f4), false);
                HISPj7KHQ7(f, f2, f3, f4);
                r7n8df4ovs.DxDJysLV5r(" K");
                r7n8df4ovs.OooO0oo(this.o0000OoO);
                break;
            case 3:
                ((C6766o0000oO) hISPj7KHQ7).getClass();
                o000oOoO();
                throw null;
            case 4:
                ((C6725Oooo) hISPj7KHQ7).getClass();
                throw null;
            case 5:
                PdfShadingPattern pdfShadingPattern = ((C6767o0000oo) hISPj7KHQ7).DxDJysLV5r;
                this.o0000OOO.OooO0oo(pdfShadingPattern);
                DxDJysLV5r OooOo = OooOo();
                PdfName patternName = pdfShadingPattern.getPatternName();
                PdfIndirectReference patternReference = pdfShadingPattern.getPatternReference();
                PdfName eyd3OXAZgV = OooOo.eyd3OXAZgV(patternName);
                OooOo.DxDJysLV5r.put(eyd3OXAZgV, patternReference);
                Oooo(new C6767o0000oo(pdfShadingPattern), false);
                byte[] bytes = PdfName.PATTERN.getBytes();
                r7n8df4ovs.getClass();
                r7n8df4ovs.eyd3OXAZgV(0, bytes.length, bytes);
                r7n8df4ovs.DxDJysLV5r(" CS ");
                byte[] bytes2 = eyd3OXAZgV.getBytes();
                r7n8df4ovs.eyd3OXAZgV(0, bytes2.length, bytes2);
                r7n8df4ovs.DxDJysLV5r(" SCN");
                r7n8df4ovs.OooO0oo(this.o0000OoO);
                C6707OooOOO0 colorDetails = pdfShadingPattern.getColorDetails();
                if (colorDetails != null) {
                    OooOo.HISPj7KHQ7(colorDetails.Wja3o2vx62, colorDetails.HISPj7KHQ7);
                    break;
                }
                break;
            case 6:
                ((C6709OooOOOo) hISPj7KHQ7).getClass();
                OooO0o0();
                this.o0000Oo0.Wja3o2vx62 = this.o0000OOO.OooO0o0();
                DxDJysLV5r OooOo2 = OooOo();
                C6707OooOOO0 oooOOO0 = this.o0000Oo0.Wja3o2vx62;
                OooOo2.HISPj7KHQ7(oooOOO0.Wja3o2vx62, oooOOO0.HISPj7KHQ7);
                new C6709OooOOOo();
                throw null;
            case 7:
                C6728Oooo00O oooo00O = (C6728Oooo00O) hISPj7KHQ7;
                oooo00O.getClass();
                float OooO00o = oooo00O.OooO00o();
                float SJowARcXwM2 = oooo00O.SJowARcXwM();
                float OyIbF7L6XB = oooo00O.OyIbF7L6XB();
                OooO0o0();
                this.o0000Oo0.Wja3o2vx62 = this.o0000OOO.OooO0o0();
                DxDJysLV5r OooOo3 = OooOo();
                C6707OooOOO0 oooOOO02 = this.o0000Oo0.Wja3o2vx62;
                OooOo3.HISPj7KHQ7(oooOOO02.Wja3o2vx62, oooOOO02.HISPj7KHQ7);
                new C6728Oooo00O(OooO00o, SJowARcXwM2, OyIbF7L6XB);
                throw null;
            default:
                int DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
                int eyd3OXAZgV2 = hISPj7KHQ7.eyd3OXAZgV();
                int Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
                Oooo(new C6637HISPj7KHQ7(DxDJysLV5r, eyd3OXAZgV2, Wja3o2vx62), false);
                Wja3o2vx62(((float) (DxDJysLV5r & 255)) / 255.0f, ((float) (eyd3OXAZgV2 & 255)) / 255.0f, ((float) (Wja3o2vx62 & 255)) / 255.0f);
                r7n8df4ovs.DxDJysLV5r(" RG");
                r7n8df4ovs.OooO0oo(this.o0000OoO);
                break;
        }
        int HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
        if (HISPj7KHQ7 < 255) {
            PdfGState pdfGState = new PdfGState();
            pdfGState.setStrokeOpacity(((float) HISPj7KHQ7) / 255.0f);
            OoooOo0(pdfGState);
        }
    }

    public void OoooOOo(HISPj7KHQ7 hISPj7KHQ7, float f) {
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        OooO0o0();
        if (f >= 1.0E-4f || f <= -1.0E-4f) {
            C6740OoooOO0 ooooOO0 = this.o0000Oo0;
            ooooOO0.eyd3OXAZgV = f;
            ooooOO0.HISPj7KHQ7 = this.o0000OOO.OooO0o(hISPj7KHQ7);
            DxDJysLV5r OooOo = OooOo();
            C6713OooOo oooOo = this.o0000Oo0.HISPj7KHQ7;
            PdfName pdfName = oooOo.Wja3o2vx62;
            PdfIndirectReference pdfIndirectReference = oooOo.HISPj7KHQ7;
            PdfName eyd3OXAZgV = OooOo.eyd3OXAZgV(pdfName);
            OooOo.HISPj7KHQ7.put(eyd3OXAZgV, pdfIndirectReference);
            byte[] bytes = eyd3OXAZgV.getBytes();
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            r7n8df4ovs.getClass();
            r7n8df4ovs.eyd3OXAZgV(0, bytes.length, bytes);
            r7n8df4ovs.OooO0oo(32);
            r7n8df4ovs.Wja3o2vx62((double) f);
            r7n8df4ovs.DxDJysLV5r(" Tf");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
            return;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("font.size.too.small.1", String.valueOf(f)));
    }

    public final void OoooOo0(PdfGState pdfGState) {
        SJowARcXwM sJowARcXwM = this.o0000OOO;
        HashMap hashMap = sJowARcXwM.o000O0o0;
        if (!hashMap.containsKey(pdfGState)) {
            hashMap.put(pdfGState, new PdfObject[]{new PdfName("GS" + (hashMap.size() + 1)), sJowARcXwM.o0000Oo.BsUTWEAMAI()});
        }
        PdfObject[] pdfObjectArr = (PdfObject[]) hashMap.get(pdfGState);
        DxDJysLV5r OooOo = OooOo();
        PdfName eyd3OXAZgV = OooOo.eyd3OXAZgV((PdfName) pdfObjectArr[0]);
        OooOo.R7N8DF4OVS.put(eyd3OXAZgV, (PdfIndirectReference) pdfObjectArr[1]);
        this.o0000Oo0.OooO = pdfGState;
        byte[] bytes = eyd3OXAZgV.getBytes();
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.getClass();
        r7n8df4ovs.eyd3OXAZgV(0, bytes.length, bytes);
        r7n8df4ovs.DxDJysLV5r(" gs");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OoooOoO(float f) {
        Oooo(new C6720OooOoOO(f), true);
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.DxDJysLV5r(" g");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OoooOoo(int i) {
        if (i >= 0 && i <= 2) {
            double d = (double) i;
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            r7n8df4ovs.Wja3o2vx62(d);
            r7n8df4ovs.DxDJysLV5r(" J");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
        }
    }

    public final void Ooooo00(int i) {
        if (i >= 0 && i <= 2) {
            double d = (double) i;
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            r7n8df4ovs.Wja3o2vx62(d);
            r7n8df4ovs.DxDJysLV5r(" j");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
        }
    }

    public final void Ooooo0o(float f) {
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.DxDJysLV5r(" w");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OooooO0(int i) {
        o000oOoO o000oooo = this.o0000o0;
        if (o000oooo != null) {
            o000oooo.OooooO0(i);
        } else {
            this.mcDepth = i;
        }
    }

    public final void OooooOO(ArrayList arrayList) {
        o000oOoO o000oooo = this.o0000o0;
        if (o000oooo != null) {
            o000oooo.OooooOO(arrayList);
        } else {
            this.mcElements = arrayList;
        }
    }

    public final void OooooOo(float f, float f2) {
        Oooooo0(1.0f, 0.0f, 0.0f, 1.0f, f, f2);
    }

    public final void Oooooo(int i) {
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        this.o0000Oo0.OooO0oO = i;
        double d = (double) i;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.DxDJysLV5r(" Tr");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void Oooooo0(float f, float f2, float f3, float f4, float f5, float f6) {
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        C6740OoooOO0 ooooOO0 = this.o0000Oo0;
        ooooOO0.DxDJysLV5r = f5;
        ooooOO0.BsUTWEAMAI = f6;
        ooooOO0.R7N8DF4OVS = f;
        ooooOO0.cWbN6pumKk = f2;
        ooooOO0.SJowARcXwM = f3;
        ooooOO0.OyIbF7L6XB = f4;
        ooooOO0.OooO00o = f5;
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f2);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f3);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f4);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f5);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f6);
        r7n8df4ovs.DxDJysLV5r(" Tm");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OoooooO(float f) {
        double d = (double) f;
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.DxDJysLV5r(" Ts");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void Ooooooo(float f) {
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        this.o0000Oo0.OooO0Oo = f;
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.DxDJysLV5r(" Tw");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void OyIbF7L6XB(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        int i;
        if (d > d3) {
            d7 = d;
            d8 = d3;
        } else {
            d8 = d;
            d7 = d3;
        }
        if (d4 > d2) {
            d9 = d2;
            d10 = d4;
        } else {
            d10 = d2;
            d9 = d4;
        }
        if (Math.abs(d6) <= 90.0d) {
            d11 = d6;
            i = 1;
        } else {
            i = (int) Math.ceil(Math.abs(d6) / 90.0d);
            d11 = d6 / ((double) i);
        }
        double d12 = (d8 + d7) / 2.0d;
        double d13 = (d10 + d9) / 2.0d;
        double d14 = (d7 - d8) / 2.0d;
        double d15 = (d9 - d10) / 2.0d;
        double d16 = 3.141592653589793d;
        double d17 = (d11 * 3.141592653589793d) / 360.0d;
        double abs = Math.abs(((1.0d - Math.cos(d17)) * 1.3333333333333333d) / Math.sin(d17));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < i) {
            double d18 = (((((double) i2) * d11) + d5) * d16) / 180.0d;
            i2++;
            int i3 = i;
            double d19 = (((((double) i2) * d11) + d5) * d16) / 180.0d;
            double cos = Math.cos(d18);
            double cos2 = Math.cos(d19);
            double sin = Math.sin(d18);
            double sin2 = Math.sin(d19);
            if (d11 > 0.0d) {
                arrayList.add(new double[]{(d14 * cos) + d12, d13 - (d15 * sin), ((cos - (abs * sin)) * d14) + d12, d13 - (((cos * abs) + sin) * d15), (((abs * sin2) + cos2) * d14) + d12, d13 - ((sin2 - (abs * cos2)) * d15), (cos2 * d14) + d12, d13 - (sin2 * d15)});
            } else {
                arrayList.add(new double[]{(d14 * cos) + d12, d13 - (d15 * sin), (((abs * sin) + cos) * d14) + d12, d13 - ((sin - (cos * abs)) * d15), ((cos2 - (abs * sin2)) * d14) + d12, d13 - (((abs * cos2) + sin2) * d15), (cos2 * d14) + d12, d13 - (sin2 * d15)});
            }
            i = i3;
            d16 = 3.141592653589793d;
        }
        if (!arrayList.isEmpty()) {
            double[] dArr = (double[]) arrayList.get(0);
            OooOoo(dArr[0], dArr[1]);
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                double[] dArr2 = (double[]) arrayList.get(i4);
                OooOO0o(dArr2[2], dArr2[3], dArr2[4], dArr2[5], dArr2[6], dArr2[7]);
            }
        }
    }

    public final void R7N8DF4OVS(C6641OooO0OO oooO0OO, double d, double d2, double d3, double d4, double d5, double d6) {
        double d7;
        double d8;
        double d9;
        C6641OooO0OO oooO0OO2 = oooO0OO;
        double d10 = d;
        double d11 = d2;
        double d12 = d3;
        double d13 = d4;
        try {
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            AffineTransform affineTransform = new AffineTransform(d, d2, d3, d4, d5, d6);
            oooO0OO.getClass();
            if (OooOoO0()) {
                try {
                    if (this.inText) {
                        OooOOOo();
                    }
                    C6626R7N8DF4OVS[] r7n8df4ovsArr = new C6626R7N8DF4OVS[4];
                    affineTransform.transform((C6629cWbN6pumKk[]) new C6626R7N8DF4OVS[]{new C6626R7N8DF4OVS(0.0f, 0.0f), new C6626R7N8DF4OVS(1.0f, 0.0f), new C6626R7N8DF4OVS(1.0f, 1.0f), new C6626R7N8DF4OVS(0.0f, 1.0f)}, 0, (C6629cWbN6pumKk[]) r7n8df4ovsArr, 0, 4);
                    float f = -3.4028235E38f;
                    float f2 = Float.MAX_VALUE;
                    float f3 = Float.MAX_VALUE;
                    float f4 = -3.4028235E38f;
                    for (int i = 0; i < 4; i++) {
                        C6626R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovsArr[i];
                        double d14 = (double) r7n8df4ovs2.o0000OO0;
                        if (d14 < ((double) f2)) {
                            f2 = (float) d14;
                        }
                        if (d14 > ((double) f)) {
                            f = (float) d14;
                        }
                        double d15 = (double) r7n8df4ovs2.o0000OO;
                        if (d15 < ((double) f3)) {
                            f3 = (float) d15;
                        }
                        if (d15 > ((double) f4)) {
                            f4 = (float) d15;
                        }
                    }
                    PdfName pdfName = PdfName.BBOX;
                    float[] fArr = new float[4];
                    fArr[0] = f2;
                    fArr[1] = f3;
                    fArr[2] = f;
                    fArr[3] = f4;
                    oooO0OO2.setAccessibleAttribute(pdfName, new PdfArray(fArr));
                } catch (IOException e) {
                    e = e;
                    throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("add.image.exception", C6665HISPj7KHQ7.Wja3o2vx62("unknown", new Object[0])), e);
                }
            }
            if (this.o0000OOO != null) {
                oooO0OO.getClass();
            }
            C6756R7N8DF4OVS r7n8df4ovs3 = r7n8df4ovs;
            r7n8df4ovs3.DxDJysLV5r("q ");
            if (!affineTransform.isIdentity()) {
                r7n8df4ovs3.Wja3o2vx62(d);
                r7n8df4ovs3.OooO0oo(32);
                d9 = d2;
                r7n8df4ovs3.Wja3o2vx62(d9);
                r7n8df4ovs3.OooO0oo(32);
                d8 = d3;
                r7n8df4ovs3.Wja3o2vx62(d8);
                r7n8df4ovs3.OooO0oo(32);
                d7 = d4;
                r7n8df4ovs3.Wja3o2vx62(d7);
                r7n8df4ovs3.OooO0oo(32);
                r7n8df4ovs3.Wja3o2vx62(d5);
                r7n8df4ovs3.OooO0oo(32);
                r7n8df4ovs3.Wja3o2vx62(d6);
                r7n8df4ovs3.DxDJysLV5r(" cm");
            } else {
                d9 = d2;
                d8 = d3;
                d7 = d4;
                double d16 = d5;
                double d17 = d6;
            }
            DxDJysLV5r OooOo = OooOo();
            oooO0OO.getClass();
            PdfName OooO00o = this.o0000OOO.OooO00o(oooO0OO2);
            PdfName eyd3OXAZgV = OooOo.eyd3OXAZgV(OooO00o);
            OooOo.Wja3o2vx62.put(eyd3OXAZgV, (PdfIndirectReference) this.o0000OOO.o000Oo0O.get(OooO00o));
            r7n8df4ovs3.OooO0oo(32);
            byte[] bytes = eyd3OXAZgV.getBytes();
            r7n8df4ovs3.eyd3OXAZgV(0, bytes.length, bytes);
            r7n8df4ovs3.DxDJysLV5r(" Do Q");
            r7n8df4ovs3.OooO0oo(this.o0000OoO);
            if (oooO0OO.cWbN6pumKk()) {
                OoooO0();
                double BsUTWEAMAI = (double) oooO0OO.BsUTWEAMAI();
                double d18 = d / BsUTWEAMAI;
                double d19 = d9 / BsUTWEAMAI;
                double Wja3o2vx62 = (double) oooO0OO.Wja3o2vx62();
                OooOO0O(d18, d19, d8 / Wja3o2vx62, d7 / Wja3o2vx62, d5, d6);
                Oooo0O0(oooO0OO);
                Oooo0oO();
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public final void SJowARcXwM(C6762o00000Oo o00000oo, double d, double d2, double d3, double d4, double d5, double d6, boolean z) {
        C6762o00000Oo o00000oo2 = o00000oo;
        OooO0o0();
        if (o00000oo2.o0000o0O != 3) {
            SJowARcXwM.OooOOOO(this.o0000OOO, 20, o00000oo);
            PdfName OooO0O0 = this.o0000OOO.OooO0O0((PdfName) null, o00000oo);
            DxDJysLV5r OooOo = OooOo();
            PdfIndirectReference o00oO0O = o00000oo.o00oO0O();
            PdfName eyd3OXAZgV = OooOo.eyd3OXAZgV(OooO0O0);
            OooOo.Wja3o2vx62.put(eyd3OXAZgV, o00oO0O);
            if (OooOoO0() && z) {
                if (this.inText) {
                    OooOOOo();
                }
                if (!o00000oo2.o000) {
                    SJowARcXwM sJowARcXwM = this.o0000OOO;
                    o00000oo2.o0000ooO = sJowARcXwM.OooOoo0(sJowARcXwM.o0000o0O);
                    Oooo000(o00000oo);
                } else {
                    throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("template.with.tagged.could.not.be.used.more.than.once", new Object[0]));
                }
            }
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            r7n8df4ovs.DxDJysLV5r("q ");
            double d7 = d;
            r7n8df4ovs.Wja3o2vx62(d);
            r7n8df4ovs.OooO0oo(32);
            double d8 = d2;
            r7n8df4ovs.Wja3o2vx62(d2);
            r7n8df4ovs.OooO0oo(32);
            r7n8df4ovs.Wja3o2vx62(d3);
            r7n8df4ovs.OooO0oo(32);
            r7n8df4ovs.Wja3o2vx62(d4);
            r7n8df4ovs.OooO0oo(32);
            r7n8df4ovs.Wja3o2vx62(d5);
            r7n8df4ovs.OooO0oo(32);
            r7n8df4ovs.Wja3o2vx62(d6);
            r7n8df4ovs.DxDJysLV5r(" cm ");
            byte[] bytes = eyd3OXAZgV.getBytes();
            r7n8df4ovs.eyd3OXAZgV(0, bytes.length, bytes);
            r7n8df4ovs.DxDJysLV5r(" Do Q");
            r7n8df4ovs.OooO0oo(this.o0000OoO);
            if (OooOoO0() && z) {
                OooO0oO(o00000oo);
                o00000oo.o0ooOOo((AccessibleElementId) null);
                return;
            }
            return;
        }
        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("invalid.use.of.a.pattern.a.template.was.expected", new Object[0]));
    }

    public final void Wja3o2vx62(float f, float f2, float f3) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        double d = (double) f;
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.Wja3o2vx62(d);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f2);
        r7n8df4ovs.OooO0oo(32);
        r7n8df4ovs.Wja3o2vx62((double) f3);
    }

    public void cWbN6pumKk(C6641OooO0OO oooO0OO, float f, float f2, float f3, float f4, float f5, float f6) {
        R7N8DF4OVS(oooO0OO, (double) f, (double) f2, (double) f3, (double) f4, (double) f5, (double) f6);
    }

    public final void eyd3OXAZgV(o000oOoO o000oooo) {
        SJowARcXwM sJowARcXwM = o000oooo.o0000OOO;
        if (sJowARcXwM == null || this.o0000OOO == sJowARcXwM) {
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            C6756R7N8DF4OVS r7n8df4ovs2 = o000oooo.o0000OO0;
            r7n8df4ovs.getClass();
            r7n8df4ovs.eyd3OXAZgV(0, r7n8df4ovs2.o0000OO0, r7n8df4ovs2.o0000OO);
            this.o0000OO += o000oooo.o0000OO;
            return;
        }
        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("inconsistent.writers.are.you.mixing.two.documents", new Object[0]));
    }

    public void o000oOoO() {
        OooO0o0();
        this.o0000Oo0.Wja3o2vx62 = this.o0000OOO.OooO0o0();
        DxDJysLV5r OooOo = OooOo();
        C6707OooOOO0 oooOOO0 = this.o0000Oo0.Wja3o2vx62;
        OooOo.HISPj7KHQ7(oooOOO0.Wja3o2vx62, oooOOO0.HISPj7KHQ7);
        throw null;
    }

    public final void o00O0O(String str) {
        byte[] bArr;
        int i;
        int i2;
        int i3;
        String str2 = str;
        C6713OooOo oooOo = this.o0000Oo0.HISPj7KHQ7;
        char c = 0;
        if (oooOo != null) {
            HISPj7KHQ7 hISPj7KHQ7 = oooOo.eyd3OXAZgV;
            int i4 = oooOo.OyIbF7L6XB;
            if (i4 == 0 || i4 == 1) {
                bArr = hISPj7KHQ7.Wja3o2vx62(str2);
                for (byte b2 : bArr) {
                    oooOo.R7N8DF4OVS[b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] = 1;
                }
            } else if (i4 == 2) {
                int length = str.length();
                Wja3o2vx62 wja3o2vx62 = oooOo.BsUTWEAMAI;
                boolean OooOOO0 = wja3o2vx62.OooOOO0();
                C6724OooOooo oooOooo = oooOo.SJowARcXwM;
                if (OooOOO0) {
                    for (int i5 = 0; i5 < length; i5++) {
                        oooOooo.BsUTWEAMAI(str2.charAt(i5), 0);
                    }
                } else {
                    int i6 = 0;
                    while (i6 < length) {
                        if (C6651OooOOO0.DxDJysLV5r(i6, str2)) {
                            i = C6651OooOOO0.HISPj7KHQ7(i6, str2);
                            i6++;
                        } else {
                            i = str2.charAt(i6);
                        }
                        oooOooo.BsUTWEAMAI(wja3o2vx62.OooOO0O(i), 0);
                        i6++;
                    }
                }
                bArr = wja3o2vx62.Wja3o2vx62(str2);
            } else if (i4 != 3) {
                bArr = i4 != 4 ? i4 != 5 ? null : hISPj7KHQ7.Wja3o2vx62(str2) : hISPj7KHQ7.Wja3o2vx62(str2);
            } else {
                try {
                    int length2 = str.length();
                    char[] cArr = new char[length2];
                    boolean z = oooOo.OooO00o;
                    HashMap hashMap = oooOo.cWbN6pumKk;
                    OooO00o oooO00o = oooOo.DxDJysLV5r;
                    if (z) {
                        byte[] eyd3OXAZgV = C6752Oooooo0.eyd3OXAZgV(str2, "symboltt");
                        int length3 = eyd3OXAZgV.length;
                        int i7 = 0;
                        i2 = 0;
                        while (i7 < length3) {
                            int[] OooOOo0 = oooO00o.OooOOo0(eyd3OXAZgV[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                            if (OooOOo0 != null) {
                                hashMap.put(Integer.valueOf(OooOOo0[c]), new int[]{OooOOo0[c], OooOOo0[1], oooO00o.o0000OOo[eyd3OXAZgV[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED]});
                                cArr[i2] = (char) OooOOo0[0];
                                i2++;
                            }
                            i7++;
                            c = 0;
                        }
                    } else if (oooOo.OyIbF7L6XB != 3 || oooO00o.OooOooO() == null) {
                        int i8 = 0;
                        i2 = 0;
                        while (i8 < length2) {
                            if (C6651OooOOO0.DxDJysLV5r(i8, str2)) {
                                i3 = C6651OooOOO0.HISPj7KHQ7(i8, str2);
                                i8++;
                            } else {
                                i3 = str2.charAt(i8);
                            }
                            int[] OooOOo02 = oooO00o.OooOOo0(i3);
                            if (OooOOo02 != null) {
                                int i9 = OooOOo02[0];
                                Integer valueOf = Integer.valueOf(i9);
                                if (!hashMap.containsKey(valueOf)) {
                                    hashMap.put(valueOf, new int[]{i9, OooOOo02[1], i3});
                                }
                                cArr[i2] = (char) i9;
                                i2++;
                            }
                            i8++;
                        }
                    } else {
                        bArr = oooOo.HISPj7KHQ7(str2);
                    }
                    if (i2 >= 0) {
                        char[] cArr2 = new char[i2];
                        System.arraycopy(cArr, 0, cArr2, 0, Math.min(length2, i2));
                        int i10 = o0000O0O.HISPj7KHQ7;
                        byte[] bArr2 = new byte[(i2 * 2)];
                        for (int i11 = 0; i11 < i2; i11++) {
                            int i12 = i11 * 2;
                            char c2 = cArr2[i11];
                            bArr2[i12] = (byte) (c2 / 256);
                            bArr2[i12 + 1] = (byte) (c2 % 256);
                        }
                        bArr = bArr2;
                    } else {
                        throw new IllegalArgumentException(0 + " > " + i2);
                    }
                } catch (UnsupportedEncodingException e) {
                    throw new ExceptionConverter(e);
                }
            }
            o0000O0O.HISPj7KHQ7(bArr, this.o0000OO0);
            return;
        }
        throw new NullPointerException(C6665HISPj7KHQ7.Wja3o2vx62("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
    }

    public final void o00Oo0(int i, String str, float f, float f2) {
        float OooOo00;
        if (this.o0000Oo0.HISPj7KHQ7 != null) {
            if (i != 1) {
                if (i == 2) {
                    OooOo00 = OooOo00(str);
                }
                OooooOo(f, f2);
                o0OoOo0(str);
                return;
            }
            OooOo00 = OooOo00(str) / 2.0f;
            f -= OooOo00;
            OooooOo(f, f2);
            o0OoOo0(str);
            return;
        }
        throw new NullPointerException(C6665HISPj7KHQ7.Wja3o2vx62("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
    }

    public final int o00Ooo(boolean z) {
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        return z ? r7n8df4ovs.o0000OO0 : r7n8df4ovs.o0000OO0 - this.o0000OO;
    }

    public final void o00o0O() {
        if (this.inText) {
            if (OooOoO0()) {
                OooOOOo();
            } else {
                throw new IllegalPdfSyntaxException(C6665HISPj7KHQ7.Wja3o2vx62("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        SJowARcXwM.OooOOOO(this.o0000OOO, 1, this.o0000Oo0.OooO0o);
        SJowARcXwM.OooOOOO(this.o0000OOO, 6, this.o0000Oo0.OooO);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r(oOOO0O0O.oO00o00.HISPj7KHQ7.o0000OO0);
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void o00ooo(String str, float f) {
        C6740OoooOO0 ooooOO0 = this.o0000Oo0;
        float f2 = ooooOO0.OooO00o;
        HISPj7KHQ7 hISPj7KHQ7 = ooooOO0.HISPj7KHQ7.eyd3OXAZgV;
        float OooO0o = hISPj7KHQ7.OooO0o(str, ooooOO0.eyd3OXAZgV);
        if (this.o0000Oo0.OooO0OO != 0.0f && str.length() > 0) {
            OooO0o += this.o0000Oo0.OooO0OO * ((float) str.length());
        }
        if (this.o0000Oo0.OooO0Oo != 0.0f && !hISPj7KHQ7.OooO0oO()) {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ' ') {
                    OooO0o += this.o0000Oo0.OooO0Oo;
                }
            }
        }
        C6740OoooOO0 ooooOO02 = this.o0000Oo0;
        float f3 = OooO0o - ((f / 1000.0f) * ooooOO02.eyd3OXAZgV);
        float f4 = ooooOO02.OooO0O0;
        if (((double) f4) != 100.0d) {
            f3 = (f3 * f4) / 100.0f;
        }
        ooooOO0.OooO00o = f2 + f3;
    }

    public final void o0OoOo0(String str) {
        OooO0Oo();
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        o00O0O(str);
        o00ooo(str, 0.0f);
        C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.DxDJysLV5r("Tj");
        r7n8df4ovs.OooO0oo(this.o0000OoO);
    }

    public final void ooOO(C6763o00000o0 o00000o0) {
        OooO0Oo();
        if (!this.inText && OooOoO0()) {
            OooO0OO(true);
        }
        if (this.o0000Oo0.HISPj7KHQ7 != null) {
            C6756R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            r7n8df4ovs.DxDJysLV5r(d9.i.d);
            Iterator it2 = o00000o0.HISPj7KHQ7.iterator();
            while (true) {
                boolean z = false;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (next instanceof String) {
                        String str = (String) next;
                        o00O0O(str);
                        o00ooo(str, 0.0f);
                    } else {
                        if (z) {
                            r7n8df4ovs.OooO0oo(32);
                        } else {
                            z = true;
                        }
                        Float f = (Float) next;
                        r7n8df4ovs.Wja3o2vx62((double) f.floatValue());
                        o00ooo("", f.floatValue());
                    }
                }
                r7n8df4ovs.DxDJysLV5r("]TJ");
                r7n8df4ovs.OooO0oo(this.o0000OoO);
                return;
            }
        }
        throw new NullPointerException(C6665HISPj7KHQ7.Wja3o2vx62("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
    }

    public final String toString() {
        return this.o0000OO0.toString();
    }
}
