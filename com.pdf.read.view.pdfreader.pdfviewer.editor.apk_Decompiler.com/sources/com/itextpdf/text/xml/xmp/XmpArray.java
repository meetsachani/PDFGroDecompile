package com.itextpdf.text.xml.xmp;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00O00O.HISPj7KHQ7;

@Deprecated
public class XmpArray extends ArrayList<String> {
    public static final String ALTERNATIVE = "rdf:Alt";
    public static final String ORDERED = "rdf:Seq";
    public static final String UNORDERED = "rdf:Bag";
    private static final long serialVersionUID = 5722854116328732742L;
    protected String type;

    public XmpArray(String str) {
        this.type = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("<");
        stringBuffer.append(this.type);
        stringBuffer.append('>');
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            stringBuffer.append("<rdf:li>");
            stringBuffer.append(HISPj7KHQ7.OooOO0O((String) it2.next()));
            stringBuffer.append("</rdf:li>");
        }
        stringBuffer.append("</");
        stringBuffer.append(this.type);
        stringBuffer.append('>');
        return stringBuffer.toString();
    }
}
