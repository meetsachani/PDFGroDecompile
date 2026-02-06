package com.itextpdf.text.pdf;

import com.artifex.mupdf.fitz.Document;
import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.itextpdf.xmp.XMPException;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0oo0ooo.C6642OooO0Oo;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0oo0ooo.C6657OooOo0;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6688HISPj7KHQ7;
import oOOO0O0O.o0ooO0O.C6689Wja3o2vx62;
import oOOO0O0O.o0ooO0O.C6690eyd3OXAZgV;
import oOOO0O0O.o0ooO0OO.C6707OooOOO0;
import oOOO0O0O.o0ooO0OO.C6713OooOo;
import oOOO0O0O.o0ooO0OO.C6733Oooo0o0;
import oOOO0O0O.o0ooO0OO.C6745OoooOoo;
import oOOO0O0O.o0ooO0OO.C6751Oooooo;
import oOOO0O0O.o0ooO0OO.C6754Ooooooo;
import oOOO0O0O.o0ooO0OO.C6761o000000o;
import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooO0OO.C6764o00000oO;
import oOOO0O0O.o0ooO0OO.o0000;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.o0ooO0OO.o000oOoO;
import oOOO0O0O.o0ooO0OO.o00Oo0;
import oOOO0O0O.o0ooO0OO.o0OO00O;
import oOOO0O0O.o0ooO0OO.o0Oo0oo;
import oOOO0O0O.o0ooO0OO.o0OoOo0;
import oOOO0O0O.o0ooOO0o.C6800HISPj7KHQ7;
import oOOO0O0O.o0ooOO0o.C6802eyd3OXAZgV;
import oOOO0O0O.o0ooo0o.C6831Wja3o2vx62;
import oOOO0O0O.o0ooo0oo.C6836OooO00o;
import oOOO0O0O.o0oooO0.C6849DxDJysLV5r;

public abstract class SJowARcXwM extends C6636DxDJysLV5r {
    public static final PdfName o000OoOO = new PdfName("1.2");
    public static final PdfName o000OoOo = new PdfName("1.3");
    public static final PdfName o000Ooo0 = new PdfName("1.4");
    public static final PdfName o000OooO = new PdfName("1.5");
    public static final PdfName o000Oooo = new PdfName("1.6");
    public static final PdfName o000o000 = new PdfName("1.7");
    private static final List<PdfName> standardStructElems_1_4;
    private static final List<PdfName> standardStructElems_1_7;
    private final HashMap<Long, PdfName> images;
    public final int o000;
    public final R7N8DF4OVS o0000OOO;
    public final o000oOoO o0000OOo;
    public C6764o00000oO o0000Oo;
    public final o000oOoO o0000Oo0;
    public final o0OO00O o0000OoO = new o0OO00O(this);
    public final long o0000o = 0;
    public final ArrayList o0000o0 = new ArrayList();
    public int o0000o0O = 1;
    public PdfDictionary o0000o0o = new PdfDictionary();
    public final C6800HISPj7KHQ7 o0000oO0;
    public final byte[] o0000oOO;
    public final C6802eyd3OXAZgV o0000oOo;
    public C6751Oooooo o0000oo0;
    public boolean o0000ooO;
    public int o000O;
    public final HashMap o000O0;
    public final HashMap o000O00;
    public final LinkedHashMap o000O000;
    public int o000O00O;
    public final HashMap o000O0O;
    public final HashSet o000O0O0;
    public int o000O0Oo;
    public final HashMap o000O0o;
    public final HashMap o000O0o0;
    public final HashMap o000O0oO;
    public boolean o000O0oo;
    public PdfStructureTreeRoot o000OO00;
    public final HashSet o000OO0O;
    public final ArrayList o000OO0o;
    public PdfOCProperties o000OOO;
    public PdfArray o000OOo0;
    public PdfArray o000OOoO;
    public oOOO0O0O.o0OO.SJowARcXwM o000Oo;
    public C6761o000000o o000Oo0;
    public final PdfDictionary o000Oo00;
    public final PdfDictionary o000Oo0O;
    public final HashMap o000Oo0o;
    public int o000OoO;
    public int o000Ooo;
    public final LinkedHashSet o0OoO0o;
    private o0Oo0oo pageEvent;
    private boolean rgbTransparencyBlending;
    private float spaceCharRatio;
    private boolean userProperties;

    static {
        C6689Wja3o2vx62.HISPj7KHQ7();
        PdfName pdfName = PdfName.WP;
        PdfName pdfName2 = PdfName.DOCUMENT;
        PdfName pdfName3 = PdfName.PART;
        PdfName pdfName4 = PdfName.ART;
        PdfName pdfName5 = PdfName.SECT;
        PdfName pdfName6 = PdfName.DIV;
        PdfName pdfName7 = PdfName.BLOCKQUOTE;
        PdfName pdfName8 = PdfName.CAPTION;
        PdfName pdfName9 = PdfName.TOC;
        PdfName pdfName10 = PdfName.TOCI;
        PdfName pdfName11 = PdfName.INDEX;
        PdfName pdfName12 = PdfName.NONSTRUCT;
        PdfName pdfName13 = PdfName.PRIVATE;
        PdfName pdfName14 = PdfName.P;
        PdfName pdfName15 = PdfName.H;
        PdfName pdfName16 = PdfName.H1;
        PdfName pdfName17 = PdfName.H2;
        PdfName pdfName18 = PdfName.H3;
        PdfName pdfName19 = PdfName.H4;
        PdfName pdfName20 = PdfName.H5;
        PdfName pdfName21 = PdfName.H6;
        PdfName pdfName22 = PdfName.L;
        PdfName pdfName23 = PdfName.LBL;
        PdfName pdfName24 = PdfName.LI;
        PdfName pdfName25 = PdfName.LBODY;
        PdfName pdfName26 = PdfName.TABLE;
        PdfName pdfName27 = PdfName.TR;
        PdfName pdfName28 = PdfName.TH;
        PdfName pdfName29 = PdfName.TD;
        PdfName pdfName30 = PdfName.SPAN;
        PdfName pdfName31 = PdfName.QUOTE;
        PdfName pdfName32 = PdfName.NOTE;
        PdfName pdfName33 = PdfName.REFERENCE;
        PdfName pdfName34 = PdfName.BIBENTRY;
        PdfName pdfName35 = PdfName.CODE;
        PdfName pdfName36 = PdfName.LINK;
        PdfName pdfName37 = PdfName.FIGURE;
        PdfName pdfName38 = PdfName.FORMULA;
        PdfName pdfName39 = PdfName.FORM;
        standardStructElems_1_4 = Arrays.asList(new PdfName[]{pdfName2, pdfName3, pdfName4, pdfName5, pdfName6, pdfName7, pdfName8, pdfName9, pdfName10, pdfName11, pdfName12, pdfName13, pdfName14, pdfName15, pdfName16, pdfName17, pdfName18, pdfName19, pdfName20, pdfName21, pdfName22, pdfName23, pdfName24, pdfName25, pdfName26, pdfName27, pdfName28, pdfName29, pdfName30, pdfName31, pdfName32, pdfName33, pdfName34, pdfName35, pdfName36, pdfName37, pdfName38, pdfName39});
        standardStructElems_1_7 = Arrays.asList(new PdfName[]{pdfName2, pdfName3, pdfName4, pdfName5, pdfName6, pdfName7, pdfName8, pdfName9, pdfName10, pdfName11, pdfName12, pdfName13, pdfName14, pdfName15, pdfName16, pdfName17, pdfName18, pdfName19, pdfName20, pdfName21, pdfName22, pdfName23, pdfName24, pdfName25, pdfName26, pdfName27, pdfName28, pdfName29, PdfName.THEAD, PdfName.TBODY, PdfName.TFOOT, pdfName30, pdfName31, pdfName32, pdfName33, pdfName34, pdfName35, pdfName36, PdfName.ANNOT, PdfName.RUBY, PdfName.RB, PdfName.RT, PdfName.RP, PdfName.WARICHU, PdfName.WT, pdfName, pdfName37, pdfName38, pdfName39});
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, oOOO0O0O.o0ooOO0o.HISPj7KHQ7] */
    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.o0ooOO0o.eyd3OXAZgV, java.lang.Object] */
    public SJowARcXwM(R7N8DF4OVS r7n8df4ovs, FileOutputStream fileOutputStream) {
        this.o0000OO = false;
        this.o0000OO0 = new C6733Oooo0o0(new BufferedOutputStream(fileOutputStream));
        ? obj = new Object();
        obj.HISPj7KHQ7 = false;
        obj.Wja3o2vx62 = false;
        obj.eyd3OXAZgV = '4';
        obj.DxDJysLV5r = null;
        obj.BsUTWEAMAI = '4';
        this.o0000oO0 = obj;
        this.o0000oOO = null;
        ? obj2 = new Object();
        obj2.HISPj7KHQ7 = this;
        this.o0000oOo = obj2;
        this.o0000ooO = false;
        this.o000 = -1;
        this.o000O000 = new LinkedHashMap();
        this.o000OoO = 1;
        this.o000O0o = new HashMap();
        this.o000Ooo = 1;
        this.o000O0O = new HashMap();
        this.o000O00 = new HashMap();
        this.o000O00O = 1;
        this.o000O0 = new HashMap();
        this.o000O0Oo = 1;
        this.o000OO0O = new HashSet();
        this.o000O0O0 = new HashSet();
        this.o000O0o0 = new HashMap();
        this.o000O0oO = new HashMap();
        this.o000O0oo = false;
        this.o000O = 1;
        this.o0OoO0o = new LinkedHashSet();
        this.o000OO0o = new ArrayList();
        this.o000OOo0 = new PdfArray();
        this.o000OOoO = new PdfArray();
        this.spaceCharRatio = 2.5f;
        this.o000Oo00 = new PdfDictionary();
        new HashMap();
        this.o000Oo0O = new PdfDictionary();
        this.images = new HashMap<>();
        this.o000Oo0o = new HashMap();
        this.o000Oo = null;
        this.o0000OOO = r7n8df4ovs;
        o000oOoO o000oooo = new o000oOoO(this);
        this.o0000Oo0 = o000oooo;
        this.o0000OOo = o000oooo.OooOOoo();
    }

    public static void OooOOOO(SJowARcXwM sJowARcXwM, int i, Object obj) {
        SJowARcXwM sJowARcXwM2;
        if (sJowARcXwM != null && (sJowARcXwM2 = sJowARcXwM.o0000oOo.HISPj7KHQ7) != null) {
            C6802eyd3OXAZgV eyd3oxazgv = sJowARcXwM2.o0000oOo;
            if (eyd3oxazgv instanceof C6802eyd3OXAZgV) {
                eyd3oxazgv.getClass();
            }
        }
    }

    public static R7N8DF4OVS OooOOo0(ByteArrayOutputStream byteArrayOutputStream, PdfDictionary pdfDictionary) {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(15);
        r7n8df4ovs.o0000OOO = byteArrayOutputStream;
        C6849DxDJysLV5r dxDJysLV5r = new C6849DxDJysLV5r();
        r7n8df4ovs.o0000OOo = dxDJysLV5r;
        dxDJysLV5r.OooO0o0();
        int i = C6831Wja3o2vx62.HISPj7KHQ7;
        C6836OooO00o oooO00o = new C6836OooO00o();
        r7n8df4ovs.o0000OO = oooO00o;
        oooO00o.R7N8DF4OVS("xmpmeta");
        oooO00o.R7N8DF4OVS("");
        try {
            oooO00o.SJowARcXwM(DublinCoreSchema.DEFAULT_XPATH_URI, Document.META_FORMAT, "application/pdf");
            oooO00o.SJowARcXwM(PdfSchema.DEFAULT_XPATH_URI, "Producer", C6657OooOo0.HISPj7KHQ7().eyd3OXAZgV());
        } catch (XMPException unused) {
        }
        for (PdfName next : pdfDictionary.getKeys()) {
            PdfObject pdfObject = pdfDictionary.get(next);
            if (pdfObject != null && pdfObject.isString()) {
                try {
                    r7n8df4ovs.R7N8DF4OVS(next, ((PdfString) pdfObject).toUnicodeString());
                } catch (XMPException e) {
                    throw new IOException(e.getMessage());
                }
            }
        }
        return r7n8df4ovs;
    }

    public static void OooOoOO(PdfArray pdfArray, PdfLayer pdfLayer) {
        if (pdfLayer.isOnPanel()) {
            if (pdfLayer.getTitle() == null) {
                pdfArray.add((PdfObject) pdfLayer.getRef());
            }
            ArrayList<PdfLayer> children = pdfLayer.getChildren();
            if (children != null) {
                PdfArray pdfArray2 = new PdfArray();
                if (pdfLayer.getTitle() != null) {
                    pdfArray2.add((PdfObject) new PdfString(pdfLayer.getTitle(), PdfObject.TEXT_UNICODE));
                }
                for (int i = 0; i < children.size(); i++) {
                    OooOoOO(pdfArray2, children.get(i));
                }
                if (pdfArray2.size() > 0) {
                    pdfArray.add((PdfObject) pdfArray2);
                }
            }
        }
    }

    public static void Oooo0O0(OutputStream outputStream) {
        String Wja3o2vx62 = C6657OooOo0.HISPj7KHQ7().Wja3o2vx62();
        if (Wja3o2vx62 == null) {
            Wja3o2vx62 = "iText";
        }
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS("%" + Wja3o2vx62 + "-5.5.13.4\n"));
    }

    public final o0OoOo0 OooO(PdfObject pdfObject) {
        C6764o00000oO o00000oo = this.o0000Oo;
        o0OoOo0 HISPj7KHQ7 = o00000oo.HISPj7KHQ7(pdfObject, o00000oo.DxDJysLV5r(), 0, true);
        OooOOO(HISPj7KHQ7);
        return HISPj7KHQ7;
    }

    public final PdfName OooO00o(C6641OooO0OO oooO0OO) {
        byte[] OooOOO;
        HashMap<Long, PdfName> hashMap = this.images;
        oooO0OO.getClass();
        boolean containsKey = hashMap.containsKey((Object) null);
        oooO0OO.getClass();
        if (containsKey) {
            return this.images.get((Object) null);
        }
        oooO0OO.getClass();
        PdfIndirectReference OooO0o = oooO0OO.OooO0o();
        PdfDictionary pdfDictionary = this.o000Oo0O;
        if (OooO0o != null) {
            PdfName pdfName = new PdfName("img" + this.images.size());
            this.images.put((Object) null, pdfName);
            pdfDictionary.put(pdfName, OooO0o);
            return pdfName;
        }
        oooO0OO.getClass();
        PdfImage pdfImage = new PdfImage(oooO0OO, "img" + this.images.size(), (PdfIndirectReference) null);
        if ((oooO0OO instanceof C6642OooO0Oo) && (OooOOO = ((C6642OooO0Oo) oooO0OO).OooOOO()) != null) {
            PdfDictionary pdfDictionary2 = new PdfDictionary();
            pdfDictionary2.put(PdfName.JBIG2GLOBALS, OooOooO(OooOOO));
            pdfImage.put(PdfName.DECODEPARMS, pdfDictionary2);
        }
        oooO0OO.getClass();
        if (!pdfDictionary.contains(pdfImage.name())) {
            OooOOOO(this, 5, pdfImage);
            try {
                pdfDictionary.put(pdfImage.name(), OooO(pdfImage).HISPj7KHQ7());
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        } else {
            PdfIndirectReference pdfIndirectReference = (PdfIndirectReference) pdfDictionary.get(pdfImage.name());
        }
        PdfName name = pdfImage.name();
        this.images.put((Object) null, name);
        return name;
    }

    public final PdfName OooO0O0(PdfName pdfName, C6762o00000Oo o00000oo) {
        PdfIndirectReference o00oO0O = o00000oo.o00oO0O();
        HashMap hashMap = this.o000O0o;
        Object[] objArr = (Object[]) hashMap.get(o00oO0O);
        if (objArr != null) {
            return (PdfName) objArr[0];
        }
        if (pdfName == null) {
            try {
                pdfName = new PdfName("Xf" + this.o000Ooo);
                this.o000Ooo = this.o000Ooo + 1;
            } catch (Exception e) {
                throw new ExceptionConverter(e);
            }
        }
        if (o00000oo.o0000o0O == 2) {
            C6761o000000o o000000o = ((C6754Ooooooo) o00000oo).o000O0o;
            o000000O o000000o2 = o000000o.Wja3o2vx62;
            HashMap hashMap2 = this.o000O0O;
            if (!hashMap2.containsKey(o000000o2)) {
                hashMap2.put(o000000o2, o000000o);
            }
            o00000oo = null;
        }
        hashMap.put(o00oO0O, new Object[]{pdfName, o00000oo});
        return pdfName;
    }

    public final void OooO0OO(TreeMap treeMap) {
        for (Map.Entry entry : treeMap.entrySet()) {
            String str = (String) entry.getKey();
            C6745OoooOoo ooooOoo = (C6745OoooOoo) entry.getValue();
            PdfDestination pdfDestination = ooooOoo.eyd3OXAZgV;
            if (ooooOoo.Wja3o2vx62 == null) {
                ooooOoo.Wja3o2vx62 = this.o0000Oo.BsUTWEAMAI();
            }
            if (pdfDestination == null) {
                OooOO0(new PdfString(C0810OooO0o.OooO0o("invalid_", str)), ooooOoo.Wja3o2vx62);
            } else {
                OooOO0(pdfDestination, ooooOoo.Wja3o2vx62);
            }
        }
    }

    public final void OooO0Oo() {
        byte[] bArr;
        Iterator it2 = this.o000O000.values().iterator();
        while (true) {
            int i = 0;
            if (!it2.hasNext()) {
                break;
            }
            C6713OooOo oooOo = (C6713OooOo) it2.next();
            oooOo.getClass();
            try {
                int i2 = oooOo.OyIbF7L6XB;
                PdfIndirectReference pdfIndirectReference = oooOo.HISPj7KHQ7;
                HISPj7KHQ7 hISPj7KHQ7 = oooOo.eyd3OXAZgV;
                if (i2 == 0 || i2 == 1) {
                    while (true) {
                        bArr = oooOo.R7N8DF4OVS;
                        if (i >= 256) {
                            break;
                        } else if (bArr[i] != 0) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    int i3 = 255;
                    int i4 = 255;
                    while (true) {
                        if (i4 < i) {
                            break;
                        } else if (bArr[i4] != 0) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    if (i > 255) {
                        i = 255;
                    } else {
                        i3 = i4;
                    }
                    hISPj7KHQ7.OooO0oo(this, pdfIndirectReference, new Object[]{Integer.valueOf(i), Integer.valueOf(i3), bArr, Boolean.valueOf(oooOo.OooO0O0)});
                } else if (i2 == 2) {
                    hISPj7KHQ7.OooO0oo(this, pdfIndirectReference, new Object[]{oooOo.SJowARcXwM});
                } else if (i2 == 3) {
                    hISPj7KHQ7.OooO0oo(this, pdfIndirectReference, new Object[]{oooOo.cWbN6pumKk, Boolean.valueOf(oooOo.OooO0O0)});
                } else if (i2 == 5) {
                    hISPj7KHQ7.OooO0oo(this, pdfIndirectReference, (Object[]) null);
                }
            } catch (Exception e) {
                throw new ExceptionConverter(e);
            }
        }
        for (Object[] objArr : this.o000O0o.values()) {
            C6762o00000Oo o00000oo = (C6762o00000Oo) objArr[1];
            if ((o00000oo == null || !(o00000oo.o00oO0O() instanceof PRIndirectReference)) && o00000oo != null && o00000oo.o0000o0O == 1) {
                OooOO0(o00000oo.o00oO0o(this.o000), o00000oo.o00oO0O());
            }
        }
        for (C6761o000000o o000000o : this.o000O0O.values()) {
            this.o000Oo0 = o000000o;
            o0000 o0000 = o000000o.eyd3OXAZgV;
            try {
                o0000.DxDJysLV5r();
                for (C6754Ooooooo ooooooo : o000000o.DxDJysLV5r.values()) {
                    if (ooooooo.o000O0O) {
                        SJowARcXwM sJowARcXwM = o000000o.BsUTWEAMAI;
                        sJowARcXwM.OooOO0(ooooooo.o00oO0o(sJowARcXwM.o000), ooooooo.o00oO0O());
                        ooooooo.o000O0O = false;
                    }
                }
                o000000o.HISPj7KHQ7();
                try {
                    o0000.close();
                } catch (Exception unused) {
                }
            } finally {
                try {
                    o0000.close();
                } catch (Exception unused2) {
                }
            }
        }
        this.o000Oo0 = null;
        Iterator it3 = this.o000O00.values().iterator();
        if (!it3.hasNext()) {
            Iterator it4 = this.o000O0.keySet().iterator();
            if (!it4.hasNext()) {
                Iterator it5 = this.o000OO0O.iterator();
                while (it5.hasNext()) {
                    ((PdfShadingPattern) it5.next()).addToBody();
                }
                Iterator it6 = this.o000O0O0.iterator();
                if (!it6.hasNext()) {
                    for (Map.Entry entry : this.o000O0o0.entrySet()) {
                        OooOO0((PdfDictionary) entry.getKey(), (PdfIndirectReference) ((PdfObject[]) entry.getValue())[1]);
                    }
                    for (Map.Entry entry2 : this.o000O0oO.entrySet()) {
                        Object key = entry2.getKey();
                        PdfObject[] pdfObjectArr = (PdfObject[]) entry2.getValue();
                        if (key instanceof PdfLayerMembership) {
                            PdfLayerMembership pdfLayerMembership = (PdfLayerMembership) key;
                            OooOO0(pdfLayerMembership.getPdfObject(), pdfLayerMembership.getRef());
                        } else if ((key instanceof PdfDictionary) && !(key instanceof PdfLayer)) {
                            OooOO0((PdfDictionary) key, (PdfIndirectReference) pdfObjectArr[1]);
                        }
                    }
                    return;
                }
                C2371HISPj7KHQ7.OooOo00(it6.next());
                throw null;
            }
            C2371HISPj7KHQ7.OooOo00(it4.next());
            throw null;
        }
        ((C6707OooOOO0) it3.next()).getClass();
        throw null;
    }

    public final C6713OooOo OooO0o(HISPj7KHQ7 hISPj7KHQ7) {
        LinkedHashMap linkedHashMap = this.o000O000;
        C6713OooOo oooOo = (C6713OooOo) linkedHashMap.get(hISPj7KHQ7);
        if (oooOo == null) {
            OooOOOO(this, 4, hISPj7KHQ7);
            if (hISPj7KHQ7.o0000OO0 == 4) {
                StringBuilder sb = new StringBuilder("F");
                int i = this.o000OoO;
                this.o000OoO = i + 1;
                sb.append(i);
                oooOo = new C6713OooOo(new PdfName(sb.toString()), ((eyd3OXAZgV) hISPj7KHQ7).OooO(), hISPj7KHQ7);
            } else {
                StringBuilder sb2 = new StringBuilder("F");
                int i2 = this.o000OoO;
                this.o000OoO = i2 + 1;
                sb2.append(i2);
                oooOo = new C6713OooOo(new PdfName(sb2.toString()), this.o0000Oo.BsUTWEAMAI(), hISPj7KHQ7);
            }
            linkedHashMap.put(hISPj7KHQ7, oooOo);
        }
        return oooOo;
    }

    public final C6707OooOOO0 OooO0o0() {
        HashMap hashMap = this.o000O00;
        C6707OooOOO0 oooOOO0 = (C6707OooOOO0) hashMap.get((Object) null);
        if (oooOOO0 != null) {
            return oooOOO0;
        }
        C6707OooOOO0 oooOOO02 = new C6707OooOOO0(OooOo0O(), this.o0000Oo.BsUTWEAMAI());
        hashMap.put((Object) null, oooOOO02);
        return oooOOO02;
    }

    public final PdfObject[] OooO0oO(Object obj, PdfIndirectReference pdfIndirectReference) {
        HashMap hashMap = this.o000O0oO;
        if (!hashMap.containsKey(obj)) {
            if (obj instanceof o00Oo0) {
                OooOOOO(this, 7, obj);
            }
            hashMap.put(obj, new PdfObject[]{new PdfName("Pr" + (hashMap.size() + 1)), pdfIndirectReference});
        }
        return (PdfObject[]) hashMap.get(obj);
    }

    public final void OooO0oo(PdfShadingPattern pdfShadingPattern) {
        HashSet hashSet = this.o000OO0O;
        if (!hashSet.contains(pdfShadingPattern)) {
            pdfShadingPattern.setName(this.o000O0Oo);
            this.o000O0Oo++;
            hashSet.add(pdfShadingPattern);
            pdfShadingPattern.getShading();
            HashSet hashSet2 = this.o000O0O0;
            if (!hashSet2.contains((Object) null)) {
                hashSet2.add((Object) null);
                hashSet2.size();
                throw null;
            }
        }
    }

    public o0OoOo0 OooOO0(PdfObject pdfObject, PdfIndirectReference pdfIndirectReference) {
        C6764o00000oO o00000oo = this.o0000Oo;
        o00000oo.getClass();
        o0OoOo0 HISPj7KHQ7 = o00000oo.HISPj7KHQ7(pdfObject, pdfIndirectReference.getNumber(), pdfIndirectReference.getGeneration(), true);
        OooOOO(HISPj7KHQ7);
        return HISPj7KHQ7;
    }

    public o0OoOo0 OooOO0O(PdfObject pdfObject, PdfIndirectReference pdfIndirectReference, boolean z) {
        C6764o00000oO o00000oo = this.o0000Oo;
        o00000oo.getClass();
        o0OoOo0 HISPj7KHQ7 = o00000oo.HISPj7KHQ7(pdfObject, pdfIndirectReference.getNumber(), pdfIndirectReference.getGeneration(), z);
        OooOOO(HISPj7KHQ7);
        return HISPj7KHQ7;
    }

    public final o0OoOo0 OooOO0o(PdfObject pdfObject) {
        C6764o00000oO o00000oo = this.o0000Oo;
        o0OoOo0 HISPj7KHQ7 = o00000oo.HISPj7KHQ7(pdfObject, o00000oo.DxDJysLV5r(), 0, false);
        OooOOO(HISPj7KHQ7);
        return HISPj7KHQ7;
    }

    public void OooOOO(o0OoOo0 o0oooo0) {
    }

    public final void OooOOO0(PdfDictionary pdfDictionary) {
        R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
        if (this.o000O0oo) {
            try {
                Oooo00O().buildTree();
                Iterator it2 = r7n8df4ovs.OooOO0().iterator();
                while (it2.hasNext()) {
                    PdfStructureElement OooO = r7n8df4ovs.OooO((AccessibleElementId) it2.next());
                    OooOO0(OooO, OooO.getReference());
                }
                pdfDictionary.put(PdfName.STRUCTTREEROOT, this.o000OO00.getReference());
                PdfDictionary pdfDictionary2 = new PdfDictionary();
                PdfName pdfName = PdfName.MARKED;
                PdfBoolean pdfBoolean = PdfBoolean.PDFTRUE;
                pdfDictionary2.put(pdfName, pdfBoolean);
                if (this.userProperties) {
                    pdfDictionary2.put(PdfName.USERPROPERTIES, pdfBoolean);
                }
                pdfDictionary.put(PdfName.MARKINFO, pdfDictionary2);
            } catch (Exception e) {
                throw new ExceptionConverter(e);
            }
        }
    }

    public final PdfAnnotation OooOOOo(C6650OooOOO oooOOO, PdfName pdfName) {
        PdfAnnotation pdfAnnotation = new PdfAnnotation(this, oooOOO);
        if (pdfName != null) {
            pdfAnnotation.put(PdfName.SUBTYPE, pdfName);
        }
        return pdfAnnotation;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a0, code lost:
        r2 = com.itextpdf.text.pdf.PdfName.NAME;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOo() {
        /*
            r6 = this;
            com.itextpdf.text.pdf.PdfOCProperties r0 = r6.o000OOO
            if (r0 != 0) goto L_0x000b
            com.itextpdf.text.pdf.PdfOCProperties r0 = new com.itextpdf.text.pdf.PdfOCProperties
            r0.<init>()
            r6.o000OOO = r0
        L_0x000b:
            com.itextpdf.text.pdf.PdfOCProperties r0 = r6.o000OOO
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.OCGS
            com.itextpdf.text.pdf.PdfObject r0 = r0.get(r1)
            java.util.LinkedHashSet r1 = r6.o0OoO0o
            if (r0 != 0) goto L_0x003b
            com.itextpdf.text.pdf.PdfArray r0 = new com.itextpdf.text.pdf.PdfArray
            r0.<init>()
            java.util.Iterator r2 = r1.iterator()
        L_0x0020:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0034
            java.lang.Object r3 = r2.next()
            com.itextpdf.text.pdf.PdfLayer r3 = (com.itextpdf.text.pdf.PdfLayer) r3
            com.itextpdf.text.pdf.PdfIndirectReference r3 = r3.getRef()
            r0.add((com.itextpdf.text.pdf.PdfObject) r3)
            goto L_0x0020
        L_0x0034:
            com.itextpdf.text.pdf.PdfOCProperties r2 = r6.o000OOO
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.OCGS
            r2.put(r3, r0)
        L_0x003b:
            com.itextpdf.text.pdf.PdfOCProperties r0 = r6.o000OOO
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.D
            com.itextpdf.text.pdf.PdfObject r0 = r0.get(r2)
            if (r0 == 0) goto L_0x0046
            return
        L_0x0046:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r2 = r6.o000OO0o
            r0.<init>(r2)
            java.util.Iterator r2 = r0.iterator()
        L_0x0051:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0067
            java.lang.Object r3 = r2.next()
            com.itextpdf.text.pdf.PdfLayer r3 = (com.itextpdf.text.pdf.PdfLayer) r3
            com.itextpdf.text.pdf.PdfLayer r3 = r3.getParent()
            if (r3 == 0) goto L_0x0051
            r2.remove()
            goto L_0x0051
        L_0x0067:
            com.itextpdf.text.pdf.PdfArray r2 = new com.itextpdf.text.pdf.PdfArray
            r2.<init>()
            java.util.Iterator r3 = r0.iterator()
        L_0x0070:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0080
            java.lang.Object r4 = r3.next()
            com.itextpdf.text.pdf.PdfLayer r4 = (com.itextpdf.text.pdf.PdfLayer) r4
            OooOoOO(r2, r4)
            goto L_0x0070
        L_0x0080:
            com.itextpdf.text.pdf.PdfDictionary r3 = new com.itextpdf.text.pdf.PdfDictionary
            r3.<init>()
            com.itextpdf.text.pdf.PdfOCProperties r4 = r6.o000OOO
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.D
            r4.put(r5, r3)
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.ORDER
            r3.put(r4, r2)
            int r2 = r0.size()
            if (r2 <= 0) goto L_0x00b1
            r2 = 0
            java.lang.Object r4 = r0.get(r2)
            boolean r4 = r4 instanceof com.itextpdf.text.pdf.PdfLayer
            if (r4 == 0) goto L_0x00b1
            java.lang.Object r0 = r0.get(r2)
            com.itextpdf.text.pdf.PdfLayer r0 = (com.itextpdf.text.pdf.PdfLayer) r0
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.NAME
            com.itextpdf.text.pdf.PdfString r0 = r0.getAsString(r2)
            if (r0 == 0) goto L_0x00b1
            r3.put(r2, r0)
        L_0x00b1:
            com.itextpdf.text.pdf.PdfArray r0 = new com.itextpdf.text.pdf.PdfArray
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x00ba:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00d4
            java.lang.Object r2 = r1.next()
            com.itextpdf.text.pdf.PdfLayer r2 = (com.itextpdf.text.pdf.PdfLayer) r2
            boolean r4 = r2.isOn()
            if (r4 != 0) goto L_0x00ba
            com.itextpdf.text.pdf.PdfIndirectReference r2 = r2.getRef()
            r0.add((com.itextpdf.text.pdf.PdfObject) r2)
            goto L_0x00ba
        L_0x00d4:
            int r1 = r0.size()
            if (r1 <= 0) goto L_0x00df
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.OFF
            r3.put(r1, r0)
        L_0x00df:
            com.itextpdf.text.pdf.PdfArray r0 = r6.o000OOo0
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x00ee
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.RBGROUPS
            com.itextpdf.text.pdf.PdfArray r1 = r6.o000OOo0
            r3.put(r0, r1)
        L_0x00ee:
            com.itextpdf.text.pdf.PdfArray r0 = r6.o000OOoO
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x00fd
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.LOCKED
            com.itextpdf.text.pdf.PdfArray r1 = r6.o000OOoO
            r3.put(r0, r1)
        L_0x00fd:
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.VIEW
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.ZOOM
            r6.SJowARcXwM(r0, r1)
            r6.SJowARcXwM(r0, r0)
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.PRINT
            r6.SJowARcXwM(r0, r0)
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.EXPORT
            r6.SJowARcXwM(r0, r0)
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.LISTMODE
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.VISIBLEPAGES
            r3.put(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.SJowARcXwM.OooOOo():void");
    }

    public void OooOOoo() {
    }

    public o000oOoO OooOo() {
        if (this.o0000OO) {
            return this.o0000OOo;
        }
        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.is.not.open", new Object[0]));
    }

    public PdfDictionary OooOo0(PdfIndirectReference pdfIndirectReference) {
        PdfDocument$PdfCatalog OooO0oo = this.o0000OOO.OooO0oo(pdfIndirectReference);
        OooOOO0(OooO0oo);
        if (!this.o0OoO0o.isEmpty()) {
            OooOOo();
            OooO0oo.put(PdfName.OCPROPERTIES, this.o000OOO);
        }
        return OooO0oo;
    }

    public void OooOo00() {
    }

    public final PdfName OooOo0O() {
        StringBuilder sb = new StringBuilder("CS");
        int i = this.o000O00O;
        this.o000O00O = i + 1;
        sb.append(i);
        return new PdfName(sb.toString());
    }

    public abstract C6688HISPj7KHQ7 OooOo0o();

    public int OooOoO(o000000O o000000o, int i, int i2) {
        C6761o000000o o000000o2 = this.o000Oo0;
        if (o000000o2 == null || o000000o2.Wja3o2vx62 != o000000o) {
            this.o000Oo0 = OooOoo(o000000o);
        }
        C6761o000000o o000000o3 = this.o000Oo0;
        int[] iArr = o000000o3.HISPj7KHQ7;
        if (iArr[i] == 0) {
            iArr[i] = o000000o3.BsUTWEAMAI.o0000Oo.DxDJysLV5r();
            o000000o3.cWbN6pumKk.add(Integer.valueOf(i));
        }
        return iArr[i];
    }

    public o000oOoO OooOoO0() {
        if (this.o0000OO) {
            return this.o0000Oo0;
        }
        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.is.not.open", new Object[0]));
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0ooO0OO.o000000o, java.lang.Object] */
    public final C6761o000000o OooOoo(o000000O o000000o) {
        HashMap hashMap = this.o000O0O;
        C6761o000000o o000000o2 = (C6761o000000o) hashMap.get(o000000o);
        if (o000000o2 != null) {
            return o000000o2;
        }
        o000000o.getClass();
        ? obj = new Object();
        obj.DxDJysLV5r = new HashMap();
        obj.R7N8DF4OVS = new HashSet();
        obj.cWbN6pumKk = new ArrayList();
        obj.Wja3o2vx62 = o000000o;
        obj.BsUTWEAMAI = this;
        obj.eyd3OXAZgV = o000000o.HISPj7KHQ7.cWbN6pumKk();
        obj.HISPj7KHQ7 = new int[o000000o.BsUTWEAMAI.size()];
        hashMap.put(o000000o, obj);
        return obj;
    }

    public PdfIndirectReference OooOoo0(int i) {
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.o0000o0;
            if (i2 < arrayList.size()) {
                PdfIndirectReference pdfIndirectReference = (PdfIndirectReference) arrayList.get(i2);
                if (pdfIndirectReference != null) {
                    return pdfIndirectReference;
                }
                PdfIndirectReference BsUTWEAMAI = this.o0000Oo.BsUTWEAMAI();
                arrayList.set(i2, BsUTWEAMAI);
                return BsUTWEAMAI;
            }
            int size = i2 - arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add((Object) null);
            }
            PdfIndirectReference BsUTWEAMAI2 = this.o0000Oo.BsUTWEAMAI();
            arrayList.add(BsUTWEAMAI2);
            return BsUTWEAMAI2;
        }
        throw new IndexOutOfBoundsException(C6665HISPj7KHQ7.Wja3o2vx62("the.page.number.must.be.gt.eq.1", new Object[0]));
    }

    public final PdfIndirectReference OooOooO(byte[] bArr) {
        HashMap hashMap = this.o000Oo0o;
        for (PdfStream pdfStream : hashMap.keySet()) {
            if (Arrays.equals(bArr, pdfStream.getBytes())) {
                return (PdfIndirectReference) hashMap.get(pdfStream);
            }
        }
        PdfStream pdfStream2 = new PdfStream(bArr);
        try {
            o0OoOo0 OooO = OooO(pdfStream2);
            hashMap.put(pdfStream2, OooO.HISPj7KHQ7());
            return OooO.HISPj7KHQ7();
        } catch (IOException unused) {
            return null;
        }
    }

    public final float OooOooo() {
        return this.spaceCharRatio;
    }

    public void Oooo0(o00Oo0 o00oo0) {
        OooOOOO(this, 7, o00oo0);
        if (o00oo0 instanceof PdfLayer) {
            String title = ((PdfLayer) o00oo0).getTitle();
            ArrayList arrayList = this.o000OO0o;
            if (title == null) {
                LinkedHashSet linkedHashSet = this.o0OoO0o;
                if (!linkedHashSet.contains(o00oo0)) {
                    linkedHashSet.add(o00oo0);
                    arrayList.add(o00oo0);
                    return;
                }
                return;
            }
            arrayList.add(o00oo0);
            return;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("only.pdflayer.is.accepted", new Object[0]));
    }

    public final List Oooo000() {
        return this.o0000oO0.BsUTWEAMAI < '7' ? standardStructElems_1_4 : standardStructElems_1_7;
    }

    public final PdfStructureTreeRoot Oooo00O() {
        if (this.o000O0oo && this.o000OO00 == null) {
            this.o000OO00 = new PdfStructureTreeRoot(this);
        }
        return this.o000OO00;
    }

    public final boolean Oooo00o() {
        return this.rgbTransparencyBlending;
    }

    public abstract void OyIbF7L6XB(PdfAnnotation pdfAnnotation);

    public final void SJowARcXwM(PdfName pdfName, PdfName pdfName2) {
        PdfArray pdfArray = new PdfArray();
        Iterator it2 = this.o0OoO0o.iterator();
        while (it2.hasNext()) {
            PdfLayer pdfLayer = (PdfLayer) it2.next();
            PdfDictionary asDict = pdfLayer.getAsDict(PdfName.USAGE);
            if (!(asDict == null || asDict.get(pdfName2) == null)) {
                pdfArray.add((PdfObject) pdfLayer.getRef());
            }
        }
        if (pdfArray.size() != 0) {
            PdfDictionary asDict2 = this.o000OOO.getAsDict(PdfName.D);
            PdfName pdfName3 = PdfName.AS;
            PdfArray asArray = asDict2.getAsArray(pdfName3);
            if (asArray == null) {
                asArray = new PdfArray();
                asDict2.put(pdfName3, asArray);
            }
            PdfDictionary pdfDictionary = new PdfDictionary();
            pdfDictionary.put(PdfName.EVENT, pdfName);
            pdfDictionary.put(PdfName.CATEGORY, new PdfArray((PdfObject) pdfName2));
            pdfDictionary.put(PdfName.OCGS, pdfArray);
            asArray.add((PdfObject) pdfDictionary);
        }
    }

    public void cWbN6pumKk(PdfPage pdfPage, PdfContents pdfContents) {
        if (this.o0000OO) {
            try {
                pdfPage.add(OooO(pdfContents).HISPj7KHQ7());
                if (this.rgbTransparencyBlending) {
                    PdfDictionary pdfDictionary = new PdfDictionary();
                    PdfName pdfName = PdfName.TYPE;
                    PdfName pdfName2 = PdfName.GROUP;
                    pdfDictionary.put(pdfName, pdfName2);
                    pdfDictionary.put(PdfName.S, PdfName.TRANSPARENCY);
                    pdfDictionary.put(PdfName.CS, PdfName.DEVICERGB);
                    pdfPage.put(pdfName2, pdfDictionary);
                }
                this.o0000OoO.HISPj7KHQ7(pdfPage);
                this.o0000o0O++;
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        } else {
            throw new PdfException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.is.not.open", new Object[0]));
        }
    }

    public void close() {
        PdfLiteral pdfLiteral;
        PdfIndirectReference pdfIndirectReference;
        boolean z = this.o0000OO;
        C6733Oooo0o0 oooo0o0 = this.o0000OO0;
        if (z) {
            int i = this.o0000o0O - 1;
            ArrayList arrayList = this.o0000o0;
            if (i == arrayList.size()) {
                R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
                r7n8df4ovs.close();
                try {
                    OooO0Oo();
                    LinkedHashSet linkedHashSet = this.o0OoO0o;
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        o00Oo0 o00oo0 = (o00Oo0) it2.next();
                        OooOO0(o00oo0.getPdfObject(), o00oo0.getRef());
                    }
                    PdfDictionary OooOo0 = OooOo0(this.o0000OoO.Wja3o2vx62());
                    if (!linkedHashSet.isEmpty()) {
                        OooOOOO(this, 7, this.o000OOO);
                    }
                    if (this.o0000oOO != null) {
                        PdfStream pdfStream = new PdfStream(this.o0000oOO);
                        PdfName pdfName = PdfName.TYPE;
                        PdfName pdfName2 = PdfName.METADATA;
                        pdfStream.put(pdfName, pdfName2);
                        pdfStream.put(PdfName.SUBTYPE, PdfName.XML);
                        C6751Oooooo oooooo = this.o0000oo0;
                        if (oooooo != null && !oooooo.OooO00o()) {
                            PdfArray pdfArray = new PdfArray();
                            pdfArray.add((PdfObject) PdfName.CRYPT);
                            pdfStream.put(PdfName.FILTER, pdfArray);
                        }
                        C6764o00000oO o00000oo = this.o0000Oo;
                        OooOo0.put(pdfName2, o00000oo.HISPj7KHQ7(pdfStream, o00000oo.DxDJysLV5r(), 0, true).HISPj7KHQ7());
                    }
                    r7n8df4ovs.o000O0oO.put(PdfName.PRODUCER, new PdfString(C6657OooOo0.HISPj7KHQ7().eyd3OXAZgV()));
                    C6802eyd3OXAZgV eyd3oxazgv = this.o0000oOo;
                    if (eyd3oxazgv instanceof C6802eyd3OXAZgV) {
                        eyd3oxazgv.getClass();
                    }
                    o0OoOo0 OooOO0o = OooOO0o(OooOo0);
                    o0OoOo0 OooOO0o2 = OooOO0o(r7n8df4ovs.o000O0oO);
                    this.o0000Oo.eyd3OXAZgV();
                    C6751Oooooo oooooo2 = this.o0000oo0;
                    if (oooooo2 != null) {
                        pdfIndirectReference = OooOO0o(oooooo2.cWbN6pumKk()).HISPj7KHQ7();
                        pdfLiteral = C6751Oooooo.DxDJysLV5r(false, this.o0000oo0.OooO00o);
                    } else {
                        pdfLiteral = C6751Oooooo.DxDJysLV5r(false, C6751Oooooo.eyd3OXAZgV());
                        pdfIndirectReference = null;
                    }
                    this.o0000Oo.cWbN6pumKk(this.o0000OO0, OooOO0o.HISPj7KHQ7(), OooOO0o2.HISPj7KHQ7(), pdfIndirectReference, pdfLiteral, this.o0000o);
                    if (this.o0000ooO) {
                        Oooo0O0(oooo0o0);
                        oooo0o0.write(C6636DxDJysLV5r.R7N8DF4OVS("startxref\n"));
                        oooo0o0.write(C6636DxDJysLV5r.R7N8DF4OVS(String.valueOf(this.o0000Oo.eyd3OXAZgV)));
                        oooo0o0.write(C6636DxDJysLV5r.R7N8DF4OVS("\n%%EOF\n"));
                    } else {
                        PdfWriter$PdfTrailer pdfWriter$PdfTrailer = r7;
                        PdfWriter$PdfTrailer pdfWriter$PdfTrailer2 = new PdfWriter$PdfTrailer(this.o0000Oo.R7N8DF4OVS(), this.o0000Oo.eyd3OXAZgV, OooOO0o.HISPj7KHQ7(), OooOO0o2.HISPj7KHQ7(), pdfIndirectReference, pdfLiteral, this.o0000o);
                        pdfWriter$PdfTrailer.toPdf(this, oooo0o0);
                    }
                    C6733Oooo0o0 oooo0o02 = this.o0000OO0;
                    this.o0000OO = false;
                    try {
                        oooo0o02.flush();
                        oooo0o02.close();
                    } catch (IOException e) {
                        throw new ExceptionConverter(e);
                    }
                } catch (IOException e2) {
                    throw new ExceptionConverter(e2);
                } catch (Throwable th) {
                    C6733Oooo0o0 oooo0o03 = this.o0000OO0;
                    this.o0000OO = false;
                    try {
                        oooo0o03.flush();
                        oooo0o03.close();
                        throw th;
                    } catch (IOException e3) {
                        throw new ExceptionConverter(e3);
                    }
                }
            } else {
                throw new RuntimeException("The page " + arrayList.size() + " was requested but the document has only " + (this.o0000o0O - 1) + " pages.");
            }
        }
        C6688HISPj7KHQ7 OooOo0o = OooOo0o();
        long j = oooo0o0.o0000OO;
        ((C6690eyd3OXAZgV) OooOo0o).HISPj7KHQ7();
    }

    public final void open() {
        this.o0000OO = true;
        try {
            this.o0000oO0.Wja3o2vx62(this.o0000OO0);
            this.o0000Oo = new C6764o00000oO(this);
            C6802eyd3OXAZgV eyd3oxazgv = this.o0000oOo;
            if (eyd3oxazgv instanceof C6802eyd3OXAZgV) {
                eyd3oxazgv.getClass();
            }
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }
}
