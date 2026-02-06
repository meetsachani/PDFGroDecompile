package com.itextpdf.text;

import com.itextpdf.text.pdf.PdfName;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.o0oo0ooo.C6638OooO;
import oOOO0O0O.o0oo0ooo.C6647OooOO0;
import oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;

public class ListItem extends Paragraph {
    private static final long serialVersionUID = 1970670787169329006L;
    private C6638OooO listBody = null;
    private C6647OooOO0 listLabel = null;
    protected C6662Wja3o2vx62 symbol;

    public ListItem() {
        setRole(PdfName.LI);
    }

    public void adjustListSymbolFont() {
        C6662Wja3o2vx62 wja3o2vx62;
        List<C6662Wja3o2vx62> chunks = getChunks();
        if (!chunks.isEmpty() && (wja3o2vx62 = this.symbol) != null) {
            wja3o2vx62.o0000OO = chunks.get(0).o0000OO;
        }
    }

    public Paragraph cloneShallow(boolean z) {
        ListItem listItem = new ListItem();
        populateProperties(listItem, z);
        return listItem;
    }

    public C6638OooO getListBody() {
        if (this.listBody == null) {
            this.listBody = new C6638OooO();
        }
        return this.listBody;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0oo0ooo.OooO, oOOO0O0O.o0oo0ooo.OooOO0] */
    public C6647OooOO0 getListLabel() {
        if (this.listLabel == null) {
            ? oooO = new C6638OooO();
            oooO.o0000OOO = PdfName.LBL;
            oooO.o0000OOo = 0.0f;
            this.listLabel = oooO;
        }
        return this.listLabel;
    }

    public C6662Wja3o2vx62 getListSymbol() {
        return this.symbol;
    }

    public void setIndentationLeft(float f, boolean z) {
        Float f2;
        if (z) {
            C6662Wja3o2vx62 listSymbol = getListSymbol();
            listSymbol.eyd3OXAZgV();
            float OooO0o = listSymbol.o0000OO.DxDJysLV5r(true).OooO0o(listSymbol.Wja3o2vx62(), listSymbol.o0000OO.BsUTWEAMAI());
            HashMap hashMap = listSymbol.o0000OOO;
            float f3 = 1.0f;
            if (!(hashMap == null || (f2 = (Float) hashMap.get("HSCALE")) == null)) {
                f3 = f2.floatValue();
            }
            setIndentationLeft(OooO0o * f3);
            return;
        }
        setIndentationLeft(f);
    }

    public void setListSymbol(C6662Wja3o2vx62 wja3o2vx62) {
        if (this.symbol == null) {
            this.symbol = wja3o2vx62;
            if (wja3o2vx62.o0000OO.OooO00o()) {
                this.symbol.o0000OO = this.font;
            }
        }
    }

    public int type() {
        return 15;
    }

    public ListItem(float f) {
        super(f);
        setRole(PdfName.LI);
    }

    public ListItem(C6662Wja3o2vx62 wja3o2vx62) {
        super(wja3o2vx62);
        setRole(PdfName.LI);
    }

    public ListItem(String str) {
        super(str);
        setRole(PdfName.LI);
    }

    public ListItem(String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        super(str, oyIbF7L6XB);
        setRole(PdfName.LI);
    }

    public ListItem(float f, C6662Wja3o2vx62 wja3o2vx62) {
        super(f, wja3o2vx62);
        setRole(PdfName.LI);
    }

    public ListItem(float f, String str) {
        super(f, str);
        setRole(PdfName.LI);
    }

    public ListItem(float f, String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        super(f, str, oyIbF7L6XB);
        setRole(PdfName.LI);
    }

    public ListItem(Phrase phrase) {
        super(phrase);
        setRole(PdfName.LI);
    }
}
