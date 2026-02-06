package oOOO0O0O.o0oo0ooo;

import com.facebook.share.internal.ShareConstants;
import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oo0ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6662Wja3o2vx62 implements C6660R7N8DF4OVS, C6798HISPj7KHQ7 {
    public static final C6662Wja3o2vx62 o0000Oo;
    private String contentWithNoTabs;
    private AccessibleElementId id;
    public C6659OyIbF7L6XB o0000OO;
    public final StringBuffer o0000OO0;
    public HashMap o0000OOO;
    public PdfName o0000OOo;
    public HashMap o0000Oo0;

    static {
        new C6662Wja3o2vx62("\n").setRole(PdfName.P);
        C6662Wja3o2vx62 wja3o2vx62 = new C6662Wja3o2vx62("");
        o0000Oo = wja3o2vx62;
        wja3o2vx62.BsUTWEAMAI((Object) null, "NEWPAGE");
        new C6662Wja3o2vx62(false);
        new C6662Wja3o2vx62(true);
    }

    public C6662Wja3o2vx62(C6662Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = null;
        this.o0000OO = null;
        this.o0000OOO = null;
        this.o0000OOo = null;
        this.o0000Oo0 = null;
        this.id = null;
        this.contentWithNoTabs = null;
        StringBuffer stringBuffer = wja3o2vx62.o0000OO0;
        if (stringBuffer != null) {
            this.o0000OO0 = new StringBuffer(stringBuffer.toString());
        }
        C6659OyIbF7L6XB oyIbF7L6XB = wja3o2vx62.o0000OO;
        if (oyIbF7L6XB != null) {
            this.o0000OO = new C6659OyIbF7L6XB(oyIbF7L6XB);
        }
        if (wja3o2vx62.o0000OOO != null) {
            this.o0000OOO = new HashMap(wja3o2vx62.o0000OOO);
        }
        this.o0000OOo = wja3o2vx62.o0000OOo;
        if (wja3o2vx62.o0000Oo0 != null) {
            this.o0000Oo0 = new HashMap(wja3o2vx62.o0000Oo0);
        }
        this.id = wja3o2vx62.getId();
    }

    public final void BsUTWEAMAI(Object obj, String str) {
        if (this.o0000OOO == null) {
            this.o0000OOO = new HashMap();
        }
        this.o0000OOO.put(str, obj);
    }

    public final boolean DxDJysLV5r() {
        StringBuffer stringBuffer = this.o0000OO0;
        return stringBuffer.toString().trim().length() == 0 && stringBuffer.toString().indexOf("\n") == -1 && this.o0000OOO == null;
    }

    public final StringBuffer HISPj7KHQ7(String str) {
        this.contentWithNoTabs = null;
        StringBuffer stringBuffer = this.o0000OO0;
        stringBuffer.append(str);
        return stringBuffer;
    }

    public final String Wja3o2vx62() {
        if (this.contentWithNoTabs == null) {
            this.contentWithNoTabs = this.o0000OO0.toString().replaceAll("\t", "");
        }
        return this.contentWithNoTabs;
    }

    public final C6641OooO0OO eyd3OXAZgV() {
        Object[] objArr;
        HashMap hashMap = this.o0000OOO;
        if (hashMap == null || (objArr = (Object[]) hashMap.get(ShareConstants.IMAGE_URL)) == null) {
            return null;
        }
        return (C6641OooO0OO) objArr[0];
    }

    public final PdfObject getAccessibleAttribute(PdfName pdfName) {
        eyd3OXAZgV();
        HashMap hashMap = this.o0000Oo0;
        if (hashMap != null) {
            return (PdfObject) hashMap.get(pdfName);
        }
        return null;
    }

    public final HashMap getAccessibleAttributes() {
        eyd3OXAZgV();
        return this.o0000Oo0;
    }

    public final List getChunks() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        return arrayList;
    }

    public final AccessibleElementId getId() {
        if (this.id == null) {
            this.id = new AccessibleElementId();
        }
        return this.id;
    }

    public final PdfName getRole() {
        eyd3OXAZgV();
        return this.o0000OOo;
    }

    public final boolean isContent() {
        return true;
    }

    public final boolean isInline() {
        return true;
    }

    public final boolean isNestable() {
        return true;
    }

    public final boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            return cwbn6pumkk.BsUTWEAMAI(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public final void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        eyd3OXAZgV();
        if (this.o0000Oo0 == null) {
            this.o0000Oo0 = new HashMap();
        }
        this.o0000Oo0.put(pdfName, pdfObject);
    }

    public final void setRole(PdfName pdfName) {
        eyd3OXAZgV();
        this.o0000OOo = pdfName;
    }

    public final String toString() {
        return Wja3o2vx62();
    }

    public final int type() {
        return 10;
    }

    public C6662Wja3o2vx62(String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = null;
        this.o0000OO = null;
        this.o0000OOO = null;
        this.o0000OOo = null;
        this.o0000Oo0 = null;
        this.id = null;
        this.contentWithNoTabs = null;
        this.o0000OO0 = new StringBuffer(str);
        this.o0000OO = oyIbF7L6XB;
        this.o0000OOo = PdfName.SPAN;
    }

    public C6662Wja3o2vx62(String str) {
        this(str, new C6659OyIbF7L6XB());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C6662Wja3o2vx62(boolean z) {
        this("￼", new C6659OyIbF7L6XB());
        Float valueOf = Float.valueOf(Float.NaN);
        BsUTWEAMAI(new Object[]{valueOf, Boolean.valueOf(z)}, "TAB");
        BsUTWEAMAI(C6654OooOOo.HISPj7KHQ7, "SPLITCHARACTER");
        BsUTWEAMAI((Object) null, "TABSETTINGS");
        this.o0000OOo = PdfName.ARTIFACT;
    }
}
