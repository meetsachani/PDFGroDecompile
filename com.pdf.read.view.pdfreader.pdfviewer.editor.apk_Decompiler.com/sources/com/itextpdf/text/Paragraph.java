package com.itextpdf.text;

import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0oo0ooo.C6655OooOOo0;
import oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0ooO000.C6666HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6771o0ooOO0;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;

public class Paragraph extends Phrase implements C6666HISPj7KHQ7, C6798HISPj7KHQ7 {
    private static final long serialVersionUID = 7852314969733375514L;
    protected HashMap<PdfName, PdfObject> accessibleAttributes = null;
    protected int alignment = -1;
    private float extraParagraphSpace = 0.0f;
    private float firstLineIndent = 0.0f;
    protected AccessibleElementId id = null;
    protected float indentationLeft;
    protected float indentationRight;
    protected boolean keeptogether = false;
    protected float paddingTop;
    protected PdfName role = PdfName.P;
    protected float spacingAfter;
    protected float spacingBefore;

    public Paragraph() {
    }

    public List<C6660R7N8DF4OVS> breakUp() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        Paragraph paragraph = null;
        while (true) {
            boolean z = true;
            if (it2.hasNext()) {
                C6660R7N8DF4OVS r7n8df4ovs = (C6660R7N8DF4OVS) it2.next();
                if (r7n8df4ovs.type() == 14 || r7n8df4ovs.type() == 23 || r7n8df4ovs.type() == 12) {
                    if (paragraph != null && paragraph.size() > 0) {
                        paragraph.setSpacingAfter(0.0f);
                        arrayList.add(paragraph);
                        paragraph = cloneShallow(false);
                    }
                    if (arrayList.size() == 0) {
                        int type = r7n8df4ovs.type();
                        if (type == 12) {
                            ((Paragraph) r7n8df4ovs).setSpacingBefore(getSpacingBefore());
                        } else if (type == 14) {
                            C5436HISPj7KHQ7.OooOOO(r7n8df4ovs);
                            throw null;
                        } else if (type == 23) {
                            ((C6771o0ooOO0) r7n8df4ovs).o0000oO0 = getSpacingBefore();
                        }
                    }
                    arrayList.add(r7n8df4ovs);
                } else {
                    if (paragraph == null) {
                        if (arrayList.size() != 0) {
                            z = false;
                        }
                        paragraph = cloneShallow(z);
                    }
                    paragraph.add(r7n8df4ovs);
                }
            } else {
                if (paragraph != null && paragraph.size() > 0) {
                    arrayList.add(paragraph);
                }
                if (arrayList.size() != 0) {
                    C6660R7N8DF4OVS r7n8df4ovs2 = (C6660R7N8DF4OVS) C2371HISPj7KHQ7.BsUTWEAMAI(1, arrayList);
                    int type2 = r7n8df4ovs2.type();
                    if (type2 == 12) {
                        ((Paragraph) r7n8df4ovs2).setSpacingAfter(getSpacingAfter());
                    } else if (type2 == 14) {
                        C5436HISPj7KHQ7.OooOOO(r7n8df4ovs2);
                        throw null;
                    } else if (type2 == 23) {
                        ((C6771o0ooOO0) r7n8df4ovs2).o0000oOO = getSpacingAfter();
                    }
                }
                return arrayList;
            }
        }
    }

    public Paragraph cloneShallow(boolean z) {
        Paragraph paragraph = new Paragraph();
        populateProperties(paragraph, z);
        return paragraph;
    }

    public PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap<PdfName, PdfObject> hashMap = this.accessibleAttributes;
        if (hashMap != null) {
            return hashMap.get(pdfName);
        }
        return null;
    }

    public HashMap<PdfName, PdfObject> getAccessibleAttributes() {
        return this.accessibleAttributes;
    }

    public int getAlignment() {
        return this.alignment;
    }

    public float getExtraParagraphSpace() {
        return this.extraParagraphSpace;
    }

    public float getFirstLineIndent() {
        return this.firstLineIndent;
    }

    public AccessibleElementId getId() {
        if (this.id == null) {
            this.id = new AccessibleElementId();
        }
        return this.id;
    }

    public float getIndentationLeft() {
        return this.indentationLeft;
    }

    public float getIndentationRight() {
        return this.indentationRight;
    }

    public boolean getKeepTogether() {
        return this.keeptogether;
    }

    public float getPaddingTop() {
        return this.paddingTop;
    }

    public PdfName getRole() {
        return this.role;
    }

    public float getSpacingAfter() {
        return this.spacingAfter;
    }

    public float getSpacingBefore() {
        return this.spacingBefore;
    }

    public boolean isInline() {
        return false;
    }

    public void populateProperties(Paragraph paragraph, boolean z) {
        paragraph.setFont(getFont());
        paragraph.setAlignment(getAlignment());
        paragraph.setLeading(getLeading(), this.multipliedLeading);
        paragraph.setIndentationLeft(getIndentationLeft());
        paragraph.setIndentationRight(getIndentationRight());
        paragraph.setFirstLineIndent(getFirstLineIndent());
        paragraph.setSpacingAfter(getSpacingAfter());
        if (z) {
            paragraph.setSpacingBefore(getSpacingBefore());
        }
        paragraph.setExtraParagraphSpace(getExtraParagraphSpace());
        paragraph.setRole(this.role);
        paragraph.id = getId();
        if (this.accessibleAttributes != null) {
            paragraph.accessibleAttributes = new HashMap<>(this.accessibleAttributes);
        }
        getTabSettings();
        paragraph.setTabSettings((C6655OooOOo0) null);
        paragraph.setKeepTogether(getKeepTogether());
    }

    public void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.accessibleAttributes == null) {
            this.accessibleAttributes = new HashMap<>();
        }
        this.accessibleAttributes.put(pdfName, pdfObject);
    }

    public void setAlignment(int i) {
        this.alignment = i;
    }

    public void setExtraParagraphSpace(float f) {
        this.extraParagraphSpace = f;
    }

    public void setFirstLineIndent(float f) {
        this.firstLineIndent = f;
    }

    public void setId(AccessibleElementId accessibleElementId) {
        this.id = accessibleElementId;
    }

    public void setIndentationLeft(float f) {
        this.indentationLeft = f;
    }

    public void setIndentationRight(float f) {
        this.indentationRight = f;
    }

    public void setKeepTogether(boolean z) {
        this.keeptogether = z;
    }

    public void setPaddingTop(float f) {
        this.paddingTop = f;
    }

    public void setRole(PdfName pdfName) {
        this.role = pdfName;
    }

    public void setSpacingAfter(float f) {
        this.spacingAfter = f;
    }

    public void setSpacingBefore(float f) {
        this.spacingBefore = f;
    }

    @Deprecated
    public float spacingAfter() {
        return this.spacingAfter;
    }

    @Deprecated
    public float spacingBefore() {
        return getSpacingBefore();
    }

    public int type() {
        return 12;
    }

    public boolean add(C6660R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs instanceof C6641OooO0OO) {
            super.addSpecial(r7n8df4ovs);
            return true;
        } else if (!(r7n8df4ovs instanceof Paragraph)) {
            return super.add(r7n8df4ovs);
        } else {
            super.addSpecial(r7n8df4ovs);
            return true;
        }
    }

    public Paragraph(float f) {
        super(f);
    }

    public Paragraph(C6662Wja3o2vx62 wja3o2vx62) {
        super(wja3o2vx62);
    }

    public Paragraph(float f, C6662Wja3o2vx62 wja3o2vx62) {
        super(f, wja3o2vx62);
    }

    public Paragraph(String str) {
        super(str);
    }

    public Paragraph(String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        super(str, oyIbF7L6XB);
    }

    public Paragraph(float f, String str) {
        super(f, str);
    }

    public Paragraph(float f, String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        super(f, str, oyIbF7L6XB);
    }

    public Paragraph(Phrase phrase) {
        super(phrase);
        if (phrase instanceof Paragraph) {
            Paragraph paragraph = (Paragraph) phrase;
            setAlignment(paragraph.alignment);
            setIndentationLeft(paragraph.getIndentationLeft());
            setIndentationRight(paragraph.getIndentationRight());
            setFirstLineIndent(paragraph.getFirstLineIndent());
            setSpacingAfter(paragraph.getSpacingAfter());
            setSpacingBefore(paragraph.getSpacingBefore());
            setExtraParagraphSpace(paragraph.getExtraParagraphSpace());
            setRole(paragraph.role);
            this.id = paragraph.getId();
            if (paragraph.accessibleAttributes != null) {
                this.accessibleAttributes = new HashMap<>(paragraph.accessibleAttributes);
            }
        }
    }
}
