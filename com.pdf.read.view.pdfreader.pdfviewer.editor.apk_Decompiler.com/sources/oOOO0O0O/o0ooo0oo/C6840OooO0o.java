package oOOO0O0O.o0ooo0oo;

import com.artifex.mupdf.fitz.Document;
import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.itextpdf.text.xml.xmp.XmpBasicSchema;
import com.itextpdf.text.xml.xmp.XmpMMSchema;
import com.itextpdf.xmp.XMPException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooo0o.C6832eyd3OXAZgV;
import oOOO0O0O.o0oooO0.C6850HISPj7KHQ7;
import oOOO0O0O.o0oooO0.C6851Wja3o2vx62;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0ooo0oo.OooO0o  reason: case insensitive filesystem */
public final class C6840OooO0o implements C6832eyd3OXAZgV {
    private Map aliasMap = new HashMap();
    private Map namespaceToPrefixMap = new HashMap();
    private Pattern p = Pattern.compile("[/*?\\[\\]]");
    private Map prefixToNamespaceMap = new HashMap();

    public C6840OooO0o() {
        try {
            cWbN6pumKk();
            R7N8DF4OVS();
        } catch (XMPException unused) {
            throw new RuntimeException("The XMPSchemaRegistry cannot be initialized!");
        }
    }

    public final synchronized String BsUTWEAMAI(String str, String str2) {
        try {
            C3607eyd3OXAZgV.OyIbF7L6XB(str);
            if (str2 == null || str2.length() == 0) {
                throw new XMPException("Empty prefix", 4);
            }
            if (str2.charAt(str2.length() - 1) != ':') {
                str2 = str2.concat(":");
            }
            if (C6845SJowARcXwM.DxDJysLV5r(str2.substring(0, str2.length() - 1))) {
                String str3 = (String) this.namespaceToPrefixMap.get(str);
                String str4 = (String) this.prefixToNamespaceMap.get(str2);
                if (str3 != null) {
                    return str3;
                }
                if (str4 != null) {
                    String str5 = str2;
                    int i = 1;
                    while (this.prefixToNamespaceMap.containsKey(str5)) {
                        str5 = str2.substring(0, str2.length() - 1) + "_" + i + "_:";
                        i++;
                    }
                    str2 = str5;
                }
                this.prefixToNamespaceMap.put(str2, str);
                this.namespaceToPrefixMap.put(str, str2);
                return str2;
            }
            throw new XMPException("The prefix is a bad XML name", 201);
        } finally {
        }
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    public final synchronized void DxDJysLV5r(String str, String str2, String str3, String str4, C6850HISPj7KHQ7 hISPj7KHQ7) {
        try {
            C3607eyd3OXAZgV.OyIbF7L6XB(str);
            C3607eyd3OXAZgV.SJowARcXwM(str2);
            C3607eyd3OXAZgV.OyIbF7L6XB(str3);
            C3607eyd3OXAZgV.SJowARcXwM(str4);
            C6850HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7 != null ? new C6850HISPj7KHQ7(C4651Wja3o2vx62.OooooO0(new C6851Wja3o2vx62(hISPj7KHQ7.BsUTWEAMAI()), (Object) null).BsUTWEAMAI()) : new C6850HISPj7KHQ7(0, (byte) 0);
            if (this.p.matcher(str2).find() || this.p.matcher(str4).find()) {
                throw new XMPException("Alias and actual property names must be simple", 102);
            }
            String Wja3o2vx62 = Wja3o2vx62(str);
            String Wja3o2vx622 = Wja3o2vx62(str3);
            if (Wja3o2vx62 == null) {
                throw new XMPException("Alias namespace is not registered", 101);
            } else if (Wja3o2vx622 != null) {
                String concat = Wja3o2vx62.concat(str2);
                if (this.aliasMap.containsKey(concat)) {
                    throw new XMPException("Alias is already existing", 4);
                } else if (!this.aliasMap.containsKey(Wja3o2vx622.concat(str4))) {
                    this.aliasMap.put(concat, new C6841OooO0o0(str3, Wja3o2vx622, str4, hISPj7KHQ72));
                } else {
                    throw new XMPException("Actual property is already an alias, use the base property", 4);
                }
            } else {
                throw new XMPException("Actual namespace is not registered", 101);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized C6841OooO0o0 HISPj7KHQ7(String str) {
        return (C6841OooO0o0) this.aliasMap.get(str);
    }

    public final void R7N8DF4OVS() {
        C6850HISPj7KHQ7 hISPj7KHQ7 = new C6850HISPj7KHQ7(0, (byte) 0);
        hISPj7KHQ7.cWbN6pumKk(1536, true);
        C6850HISPj7KHQ7 hISPj7KHQ72 = new C6850HISPj7KHQ7(0, (byte) 0);
        hISPj7KHQ72.cWbN6pumKk(7680, true);
        DxDJysLV5r(XmpBasicSchema.DEFAULT_XPATH_URI, "Author", DublinCoreSchema.DEFAULT_XPATH_URI, "creator", hISPj7KHQ7);
        DxDJysLV5r(XmpBasicSchema.DEFAULT_XPATH_URI, "Authors", DublinCoreSchema.DEFAULT_XPATH_URI, "creator", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(XmpBasicSchema.DEFAULT_XPATH_URI, "Description", DublinCoreSchema.DEFAULT_XPATH_URI, "description", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(XmpBasicSchema.DEFAULT_XPATH_URI, "Format", DublinCoreSchema.DEFAULT_XPATH_URI, Document.META_FORMAT, (C6850HISPj7KHQ7) null);
        DxDJysLV5r(XmpBasicSchema.DEFAULT_XPATH_URI, "Keywords", DublinCoreSchema.DEFAULT_XPATH_URI, "subject", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(XmpBasicSchema.DEFAULT_XPATH_URI, "Locale", DublinCoreSchema.DEFAULT_XPATH_URI, "language", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(XmpBasicSchema.DEFAULT_XPATH_URI, "Title", DublinCoreSchema.DEFAULT_XPATH_URI, "title", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/xap/1.0/rights/", "Copyright", DublinCoreSchema.DEFAULT_XPATH_URI, "rights", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(PdfSchema.DEFAULT_XPATH_URI, "Author", DublinCoreSchema.DEFAULT_XPATH_URI, "creator", hISPj7KHQ7);
        DxDJysLV5r(PdfSchema.DEFAULT_XPATH_URI, "BaseURL", XmpBasicSchema.DEFAULT_XPATH_URI, "BaseURL", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(PdfSchema.DEFAULT_XPATH_URI, "CreationDate", XmpBasicSchema.DEFAULT_XPATH_URI, "CreateDate", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(PdfSchema.DEFAULT_XPATH_URI, "Creator", XmpBasicSchema.DEFAULT_XPATH_URI, "CreatorTool", (C6850HISPj7KHQ7) null);
        DxDJysLV5r(PdfSchema.DEFAULT_XPATH_URI, "ModDate", XmpBasicSchema.DEFAULT_XPATH_URI, "ModifyDate", (C6850HISPj7KHQ7) null);
        C6850HISPj7KHQ7 hISPj7KHQ73 = hISPj7KHQ72;
        DxDJysLV5r(PdfSchema.DEFAULT_XPATH_URI, "Subject", DublinCoreSchema.DEFAULT_XPATH_URI, "description", hISPj7KHQ73);
        DxDJysLV5r(PdfSchema.DEFAULT_XPATH_URI, "Title", DublinCoreSchema.DEFAULT_XPATH_URI, "title", hISPj7KHQ73);
        DxDJysLV5r("http://ns.adobe.com/photoshop/1.0/", "Author", DublinCoreSchema.DEFAULT_XPATH_URI, "creator", hISPj7KHQ7);
        DxDJysLV5r("http://ns.adobe.com/photoshop/1.0/", C8026OyIbF7L6XB.cWbN6pumKk, DublinCoreSchema.DEFAULT_XPATH_URI, "description", hISPj7KHQ73);
        DxDJysLV5r("http://ns.adobe.com/photoshop/1.0/", "Copyright", DublinCoreSchema.DEFAULT_XPATH_URI, "rights", hISPj7KHQ73);
        DxDJysLV5r("http://ns.adobe.com/photoshop/1.0/", "Keywords", DublinCoreSchema.DEFAULT_XPATH_URI, "subject", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/photoshop/1.0/", "Marked", "http://ns.adobe.com/xap/1.0/rights/", "Marked", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/photoshop/1.0/", "Title", DublinCoreSchema.DEFAULT_XPATH_URI, "title", hISPj7KHQ72);
        DxDJysLV5r("http://ns.adobe.com/photoshop/1.0/", "WebStatement", "http://ns.adobe.com/xap/1.0/rights/", "WebStatement", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/tiff/1.0/", "Artist", DublinCoreSchema.DEFAULT_XPATH_URI, "creator", hISPj7KHQ7);
        DxDJysLV5r("http://ns.adobe.com/tiff/1.0/", "Copyright", DublinCoreSchema.DEFAULT_XPATH_URI, "rights", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/tiff/1.0/", "DateTime", XmpBasicSchema.DEFAULT_XPATH_URI, "ModifyDate", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/tiff/1.0/", "ImageDescription", DublinCoreSchema.DEFAULT_XPATH_URI, "description", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/tiff/1.0/", "Software", XmpBasicSchema.DEFAULT_XPATH_URI, "CreatorTool", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/png/1.0/", "Author", DublinCoreSchema.DEFAULT_XPATH_URI, "creator", hISPj7KHQ7);
        C6850HISPj7KHQ7 hISPj7KHQ74 = hISPj7KHQ72;
        DxDJysLV5r("http://ns.adobe.com/png/1.0/", "Copyright", DublinCoreSchema.DEFAULT_XPATH_URI, "rights", hISPj7KHQ74);
        DxDJysLV5r("http://ns.adobe.com/png/1.0/", "CreationTime", XmpBasicSchema.DEFAULT_XPATH_URI, "CreateDate", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/png/1.0/", "Description", DublinCoreSchema.DEFAULT_XPATH_URI, "description", hISPj7KHQ74);
        DxDJysLV5r("http://ns.adobe.com/png/1.0/", "ModificationTime", XmpBasicSchema.DEFAULT_XPATH_URI, "ModifyDate", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/png/1.0/", "Software", XmpBasicSchema.DEFAULT_XPATH_URI, "CreatorTool", (C6850HISPj7KHQ7) null);
        DxDJysLV5r("http://ns.adobe.com/png/1.0/", "Title", DublinCoreSchema.DEFAULT_XPATH_URI, "title", hISPj7KHQ74);
    }

    public final synchronized String Wja3o2vx62(String str) {
        return (String) this.namespaceToPrefixMap.get(str);
    }

    public final void cWbN6pumKk() {
        BsUTWEAMAI("http://www.w3.org/XML/1998/namespace", "xml");
        BsUTWEAMAI("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "rdf");
        BsUTWEAMAI(DublinCoreSchema.DEFAULT_XPATH_URI, DublinCoreSchema.DEFAULT_XPATH_ID);
        BsUTWEAMAI("http://iptc.org/std/Iptc4xmpCore/1.0/xmlns/", "Iptc4xmpCore");
        BsUTWEAMAI("http://iptc.org/std/Iptc4xmpExt/2008-02-29/", "Iptc4xmpExt");
        BsUTWEAMAI("http://ns.adobe.com/DICOM/", "DICOM");
        BsUTWEAMAI("http://ns.useplus.org/ldf/xmp/1.0/", "plus");
        BsUTWEAMAI("adobe:ns:meta/", "x");
        BsUTWEAMAI("http://ns.adobe.com/iX/1.0/", "iX");
        BsUTWEAMAI(XmpBasicSchema.DEFAULT_XPATH_URI, XmpBasicSchema.DEFAULT_XPATH_ID);
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/rights/", "xmpRights");
        BsUTWEAMAI(XmpMMSchema.DEFAULT_XPATH_URI, XmpMMSchema.DEFAULT_XPATH_ID);
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/bj/", "xmpBJ");
        BsUTWEAMAI("http://ns.adobe.com/xmp/note/", "xmpNote");
        BsUTWEAMAI(PdfSchema.DEFAULT_XPATH_URI, PdfSchema.DEFAULT_XPATH_ID);
        BsUTWEAMAI("http://ns.adobe.com/pdfx/1.3/", "pdfx");
        BsUTWEAMAI("http://www.npes.org/pdfx/ns/id/", "pdfxid");
        BsUTWEAMAI("http://www.aiim.org/pdfa/ns/schema#", "pdfaSchema");
        BsUTWEAMAI("http://www.aiim.org/pdfa/ns/property#", "pdfaProperty");
        BsUTWEAMAI("http://www.aiim.org/pdfa/ns/type#", "pdfaType");
        BsUTWEAMAI("http://www.aiim.org/pdfa/ns/field#", "pdfaField");
        BsUTWEAMAI("http://www.aiim.org/pdfa/ns/id/", "pdfaid");
        BsUTWEAMAI("http://www.aiim.org/pdfua/ns/id/", "pdfuaid");
        BsUTWEAMAI("http://www.aiim.org/pdfa/ns/extension/", "pdfaExtension");
        BsUTWEAMAI("http://ns.adobe.com/photoshop/1.0/", "photoshop");
        BsUTWEAMAI("http://ns.adobe.com/album/1.0/", "album");
        BsUTWEAMAI("http://ns.adobe.com/exif/1.0/", "exif");
        BsUTWEAMAI("http://cipa.jp/exif/1.0/", "exifEX");
        BsUTWEAMAI("http://ns.adobe.com/exif/1.0/aux/", "aux");
        BsUTWEAMAI("http://ns.adobe.com/tiff/1.0/", "tiff");
        BsUTWEAMAI("http://ns.adobe.com/png/1.0/", "png");
        BsUTWEAMAI("http://ns.adobe.com/jpeg/1.0/", "jpeg");
        BsUTWEAMAI("http://ns.adobe.com/jp2k/1.0/", "jp2k");
        BsUTWEAMAI("http://ns.adobe.com/camera-raw-settings/1.0/", "crs");
        BsUTWEAMAI("http://ns.adobe.com/StockPhoto/1.0/", "bmsp");
        BsUTWEAMAI("http://ns.adobe.com/creatorAtom/1.0/", "creatorAtom");
        BsUTWEAMAI("http://ns.adobe.com/asf/1.0/", "asf");
        BsUTWEAMAI("http://ns.adobe.com/xmp/wav/1.0/", "wav");
        BsUTWEAMAI("http://ns.adobe.com/bwf/bext/1.0/", "bext");
        BsUTWEAMAI("http://ns.adobe.com/riff/info/", "riffinfo");
        BsUTWEAMAI("http://ns.adobe.com/xmp/1.0/Script/", "xmpScript");
        BsUTWEAMAI("http://ns.adobe.com/TransformXMP/", "txmp");
        BsUTWEAMAI("http://ns.adobe.com/swf/1.0/", "swf");
        BsUTWEAMAI("http://ns.adobe.com/xmp/1.0/DynamicMedia/", "xmpDM");
        BsUTWEAMAI("http://ns.adobe.com/xmp/transient/1.0/", "xmpx");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/t/", "xmpT");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/t/pg/", "xmpTPg");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/g/", "xmpG");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/g/img/", "xmpGImg");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/sType/Font#", "stFnt");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/sType/Dimensions#", "stDim");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/sType/ResourceEvent#", "stEvt");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/sType/ResourceRef#", "stRef");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/sType/Version#", "stVer");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/sType/Job#", "stJob");
        BsUTWEAMAI("http://ns.adobe.com/xap/1.0/sType/ManifestItem#", "stMfs");
        BsUTWEAMAI("http://ns.adobe.com/xmp/Identifier/qual/1.0/", "xmpidq");
    }

    public final synchronized String eyd3OXAZgV(String str) {
        if (str != null) {
            try {
                if (!str.endsWith(":")) {
                    str = str.concat(":");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (String) this.prefixToNamespaceMap.get(str);
    }
}
