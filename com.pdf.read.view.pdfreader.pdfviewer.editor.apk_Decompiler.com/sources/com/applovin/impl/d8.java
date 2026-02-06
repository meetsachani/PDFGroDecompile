package com.applovin.impl;

import android.util.Xml;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

public class d8 {
    /* access modifiers changed from: private */
    public final o a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Stack f3298b;
    /* access modifiers changed from: private */
    public StringBuilder c;
    /* access modifiers changed from: private */
    public long d;
    /* access modifiers changed from: private */
    public b e;

    public class a implements ContentHandler {
        public a() {
        }

        public void characters(char[] cArr, int i, int i2) {
            String trim = new String(Arrays.copyOfRange(cArr, i, i2)).trim();
            if (StringUtils.isValidString(trim)) {
                d8.this.c.append(trim);
            }
        }

        public void endDocument() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - d8.this.d;
            o unused = d8.this.a;
            if (o.a()) {
                d8.this.a.a("XmlParser", C0810OooO0o.OooO0oO("Finished parsing in ", " seconds", seconds));
            }
        }

        public void endElement(String str, String str2, String str3) {
            d8 d8Var = d8.this;
            b unused = d8Var.e = (b) d8Var.f3298b.pop();
            d8.this.e.d(d8.this.c.toString().trim());
            d8.this.c.setLength(0);
        }

        public void endPrefixMapping(String str) {
        }

        public void ignorableWhitespace(char[] cArr, int i, int i2) {
        }

        public void processingInstruction(String str, String str2) {
        }

        public void setDocumentLocator(Locator locator) {
        }

        public void skippedEntity(String str) {
        }

        public void startDocument() {
            o unused = d8.this.a;
            if (o.a()) {
                d8.this.a.a("XmlParser", "Begin parsing...");
            }
            long unused2 = d8.this.d = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) {
            try {
                b bVar = !d8.this.f3298b.isEmpty() ? (b) d8.this.f3298b.peek() : null;
                b bVar2 = new b(str2, d8.this.a(attributes), bVar);
                if (bVar != null) {
                    bVar.a(bVar2);
                }
                d8.this.f3298b.push(bVar2);
            } catch (Exception e) {
                o unused = d8.this.a;
                if (o.a()) {
                    d8.this.a.a("XmlParser", OooOOO0.OooO00o("Unable to process element <", str2, ">"), e);
                }
                throw new SAXException("Failed to start element", e);
            }
        }

        public void startPrefixMapping(String str, String str2) {
        }
    }

    public static class b extends c8 {
        public b(String str, Map map, c8 c8Var) {
            super(str, map, c8Var);
        }

        public void a(c8 c8Var) {
            if (c8Var != null) {
                this.e.add(c8Var);
                return;
            }
            throw new IllegalArgumentException("None specified.");
        }

        public void d(String str) {
            this.d = str;
        }
    }

    public d8(k kVar) {
        if (kVar != null) {
            this.a = kVar.O();
            return;
        }
        throw new IllegalArgumentException("No sdk specified.");
    }

    public static c8 a(String str, k kVar) {
        return new d8(kVar).a(str);
    }

    public c8 a(String str) {
        if (str != null) {
            this.c = new StringBuilder();
            this.f3298b = new Stack();
            this.e = null;
            Xml.parse(str, new a());
            b bVar = this.e;
            if (bVar != null) {
                return bVar;
            }
            throw new SAXException("Unable to parse XML into node");
        }
        throw new IllegalArgumentException("Unable to parse. No XML specified.");
    }

    /* access modifiers changed from: private */
    public Map a(Attributes attributes) {
        if (attributes == null) {
            return Collections.emptyMap();
        }
        int length = attributes.getLength();
        HashMap hashMap = new HashMap(length);
        for (int i = 0; i < length; i++) {
            hashMap.put(attributes.getQName(i), attributes.getValue(i));
        }
        return hashMap;
    }
}
