package oOOO0O0O.o0ooo0oo;

import com.itextpdf.xmp.XMPException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0oooO0.C6850HISPj7KHQ7;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* renamed from: oOOO0O0O.o0ooo0oo.OooO0O0  reason: case insensitive filesystem */
public abstract class C6837OooO0O0 {
    private static final Object XMP_RDF = new Object();
    private static DocumentBuilderFactory factory;

    static {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(true);
        newInstance.setIgnoringComments(true);
        try {
            newInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            newInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            newInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", false);
            newInstance.setXIncludeAware(false);
            newInstance.setExpandEntityReferences(false);
        } catch (Exception unused) {
        }
        factory = newInstance;
    }

    public static Document DxDJysLV5r(C6846Wja3o2vx62 wja3o2vx62, C6850HISPj7KHQ7 hISPj7KHQ7) {
        try {
            return eyd3OXAZgV(new InputSource(wja3o2vx62.BsUTWEAMAI()));
        } catch (XMPException e) {
            if (e.getErrorCode() == 201 || e.getErrorCode() == 204) {
                if (hISPj7KHQ7.DxDJysLV5r(16) && C.UTF8_NAME.equals(wja3o2vx62.R7N8DF4OVS())) {
                    byte[] bArr = new byte[8];
                    C6846Wja3o2vx62 wja3o2vx622 = new C6846Wja3o2vx62((wja3o2vx62.cWbN6pumKk() * 4) / 3);
                    int i = 0;
                    boolean z = false;
                    int i2 = 0;
                    int i3 = 0;
                    while (i < wja3o2vx62.cWbN6pumKk()) {
                        int eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV(i);
                        if (z) {
                            if (i2 <= 0 || (eyd3OXAZgV & PsExtractor.AUDIO_STREAM) != 128) {
                                byte[] HISPj7KHQ7 = C6833BsUTWEAMAI.HISPj7KHQ7(bArr[0]);
                                wja3o2vx622.Wja3o2vx62(HISPj7KHQ7.length, HISPj7KHQ7);
                                i -= i3;
                            } else {
                                int i4 = i3 + 1;
                                bArr[i3] = (byte) eyd3OXAZgV;
                                i2--;
                                if (i2 == 0) {
                                    wja3o2vx622.Wja3o2vx62(i4, bArr);
                                } else {
                                    i3 = i4;
                                }
                            }
                            z = false;
                            i3 = 0;
                        } else if (eyd3OXAZgV < 127) {
                            wja3o2vx622.HISPj7KHQ7((byte) eyd3OXAZgV);
                        } else if (eyd3OXAZgV >= 192) {
                            i2 = -1;
                            int i5 = eyd3OXAZgV;
                            while (i2 < 8 && (i5 & 128) == 128) {
                                i2++;
                                i5 <<= 1;
                            }
                            bArr[i3] = (byte) eyd3OXAZgV;
                            i3++;
                            z = true;
                        } else {
                            byte[] HISPj7KHQ72 = C6833BsUTWEAMAI.HISPj7KHQ7((byte) eyd3OXAZgV);
                            wja3o2vx622.Wja3o2vx62(HISPj7KHQ72.length, HISPj7KHQ72);
                        }
                        i++;
                    }
                    if (z) {
                        for (int i6 = 0; i6 < i3; i6++) {
                            byte[] HISPj7KHQ73 = C6833BsUTWEAMAI.HISPj7KHQ7(bArr[i6]);
                            wja3o2vx622.Wja3o2vx62(HISPj7KHQ73.length, HISPj7KHQ73);
                        }
                    }
                    wja3o2vx62 = wja3o2vx622;
                }
                if (!hISPj7KHQ7.DxDJysLV5r(8)) {
                    return eyd3OXAZgV(new InputSource(wja3o2vx62.BsUTWEAMAI()));
                }
                try {
                    return eyd3OXAZgV(new InputSource(new C6834DxDJysLV5r(new InputStreamReader(wja3o2vx62.BsUTWEAMAI(), wja3o2vx62.R7N8DF4OVS()))));
                } catch (UnsupportedEncodingException unused) {
                    throw new XMPException("Unsupported Encoding", 9, e);
                }
            } else {
                throw e;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [java.lang.Object[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object[] HISPj7KHQ7(org.w3c.dom.Node r7, boolean r8, java.lang.Object[] r9) {
        /*
            org.w3c.dom.NodeList r7 = r7.getChildNodes()
            r0 = 0
            r1 = r0
        L_0x0006:
            int r2 = r7.getLength()
            if (r1 >= r2) goto L_0x0084
            org.w3c.dom.Node r2 = r7.item(r1)
            short r3 = r2.getNodeType()
            r4 = 7
            if (r4 != r3) goto L_0x002e
            r3 = r2
            org.w3c.dom.ProcessingInstruction r3 = (org.w3c.dom.ProcessingInstruction) r3
            java.lang.String r5 = r3.getTarget()
            java.lang.String r6 = "xpacket"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L_0x002e
            r2 = 2
            java.lang.String r3 = r3.getData()
            r9[r2] = r3
            goto L_0x0081
        L_0x002e:
            r3 = 3
            short r5 = r2.getNodeType()
            if (r3 == r5) goto L_0x0081
            short r3 = r2.getNodeType()
            if (r4 == r3) goto L_0x0081
            java.lang.String r3 = r2.getNamespaceURI()
            java.lang.String r4 = r2.getLocalName()
            java.lang.String r5 = "xmpmeta"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L_0x0053
            java.lang.String r5 = "xapmeta"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x0060
        L_0x0053:
            java.lang.String r5 = "adobe:ns:meta/"
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L_0x0060
            java.lang.Object[] r7 = HISPj7KHQ7(r2, r0, r9)
            return r7
        L_0x0060:
            if (r8 != 0) goto L_0x007a
            java.lang.String r5 = "RDF"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x007a
            java.lang.String r4 = "http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x007a
            r9[r0] = r2
            java.lang.Object r7 = XMP_RDF
            r8 = 1
            r9[r8] = r7
            return r9
        L_0x007a:
            java.lang.Object[] r2 = HISPj7KHQ7(r2, r8, r9)
            if (r2 == 0) goto L_0x0081
            return r2
        L_0x0081:
            int r1 = r1 + 1
            goto L_0x0006
        L_0x0084:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0oo.C6837OooO0O0.HISPj7KHQ7(org.w3c.dom.Node, boolean, java.lang.Object[]):java.lang.Object[]");
    }

    public static C6836OooO00o Wja3o2vx62(Object obj) {
        Document document;
        if (!(obj instanceof String) || ((String) obj).length() != 0) {
            C6850HISPj7KHQ7 hISPj7KHQ7 = new C6850HISPj7KHQ7(1, (byte) 0);
            hISPj7KHQ7.cWbN6pumKk(24, true);
            if (obj instanceof InputStream) {
                InputStream inputStream = (InputStream) obj;
                if (hISPj7KHQ7.DxDJysLV5r(16) || hISPj7KHQ7.DxDJysLV5r(8)) {
                    try {
                        document = DxDJysLV5r(new C6846Wja3o2vx62(inputStream), hISPj7KHQ7);
                    } catch (IOException e) {
                        throw new XMPException("Error reading the XML-file", 204, e);
                    }
                } else {
                    document = eyd3OXAZgV(new InputSource(inputStream));
                }
            } else {
                document = DxDJysLV5r(new C6846Wja3o2vx62((byte[]) obj), hISPj7KHQ7);
            }
            Object[] HISPj7KHQ7 = HISPj7KHQ7(document, hISPj7KHQ7.DxDJysLV5r(1), new Object[3]);
            if (HISPj7KHQ7 == null || HISPj7KHQ7[1] != XMP_RDF) {
                return new C6836OooO00o();
            }
            Node node = (Node) HISPj7KHQ7[0];
            C6836OooO00o oooO00o = new C6836OooO00o();
            if (node.hasAttributes()) {
                C6838OooO0OO eyd3OXAZgV = oooO00o.eyd3OXAZgV();
                for (int i = 0; i < node.getChildNodes().getLength(); i++) {
                    Node item = node.getChildNodes().item(i);
                    if (!C3595DxDJysLV5r.Oooo00O(item)) {
                        C3595DxDJysLV5r.OoooO00(oooO00o, eyd3OXAZgV, item, true);
                    }
                }
                oooO00o.cWbN6pumKk((String) HISPj7KHQ7[2]);
                if (!hISPj7KHQ7.DxDJysLV5r(32)) {
                    C6839OooO0Oo.Wja3o2vx62(oooO00o, hISPj7KHQ7);
                }
                return oooO00o;
            }
            throw new XMPException("Invalid attributes of rdf:RDF element", 202);
        }
        throw new XMPException("Parameter must not be null or empty", 4);
    }

    public static Document eyd3OXAZgV(InputSource inputSource) {
        try {
            DocumentBuilder newDocumentBuilder = factory.newDocumentBuilder();
            newDocumentBuilder.setErrorHandler((ErrorHandler) null);
            return newDocumentBuilder.parse(inputSource);
        } catch (SAXException e) {
            throw new XMPException("XML parsing failure", 201, e);
        } catch (ParserConfigurationException e2) {
            throw new XMPException("XML Parser not correctly configured", 0, e2);
        } catch (IOException e3) {
            throw new XMPException("Error reading the XML-file", 204, e3);
        }
    }
}
