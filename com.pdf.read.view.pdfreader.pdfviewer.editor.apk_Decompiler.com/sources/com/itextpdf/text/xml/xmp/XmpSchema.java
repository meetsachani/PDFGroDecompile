package com.itextpdf.text.xml.xmp;

import java.util.Enumeration;
import java.util.Properties;
import oOOO0O0O.o00O00O.HISPj7KHQ7;

@Deprecated
public abstract class XmpSchema extends Properties {
    private static final long serialVersionUID = -176374295948945272L;
    protected String xmlns;

    public XmpSchema(String str) {
        this.xmlns = str;
    }

    public static String escape(String str) {
        return HISPj7KHQ7.OooOO0O(str);
    }

    public Object addProperty(String str, String str2) {
        return setProperty(str, str2);
    }

    public String getXmlns() {
        return this.xmlns;
    }

    public void process(StringBuffer stringBuffer, Object obj) {
        stringBuffer.append('<');
        stringBuffer.append(obj);
        stringBuffer.append('>');
        stringBuffer.append(get(obj));
        stringBuffer.append("</");
        stringBuffer.append(obj);
        stringBuffer.append('>');
    }

    public Object setProperty(String str, String str2) {
        return super.setProperty(str, HISPj7KHQ7.OooOO0O(str2));
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Enumeration<?> propertyNames = propertyNames();
        while (propertyNames.hasMoreElements()) {
            process(stringBuffer, propertyNames.nextElement());
        }
        return stringBuffer.toString();
    }

    public Object setProperty(String str, XmpArray xmpArray) {
        return super.setProperty(str, xmpArray.toString());
    }

    public Object setProperty(String str, LangAlt langAlt) {
        return super.setProperty(str, langAlt.toString());
    }
}
