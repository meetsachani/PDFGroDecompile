package com.itextpdf.text;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6645OooO0oO;
import oOOO0O0O.o0oo0ooo.C6648OooOO0O;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0oo0ooo.C6663cWbN6pumKk;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;

public class Section extends ArrayList<C6660R7N8DF4OVS> implements C6660R7N8DF4OVS, C6645OooO0oO, C6798HISPj7KHQ7 {
    public static final int NUMBERSTYLE_DOTTED = 0;
    public static final int NUMBERSTYLE_DOTTED_WITHOUT_FINAL_DOT = 1;
    private static final long serialVersionUID = 3324172577544748043L;
    protected boolean addedCompletely = false;
    protected boolean bookmarkOpen = true;
    protected String bookmarkTitle;
    protected boolean complete = true;
    protected float indentation;
    protected float indentationLeft;
    protected float indentationRight;
    protected boolean notAddedYet = true;
    protected int numberDepth;
    protected int numberStyle = 0;
    protected ArrayList<Integer> numbers = null;
    protected int subsections = 0;
    protected Paragraph title;
    protected boolean triggerNewPage = false;

    public Section() {
        Paragraph paragraph = new Paragraph();
        this.title = paragraph;
        this.numberDepth = 1;
        paragraph.setRole(new PdfName(C8026OyIbF7L6XB.OooO0o0 + this.numberDepth));
    }

    public static Paragraph constructTitle(Paragraph paragraph, ArrayList<Integer> arrayList, int i, int i2) {
        if (paragraph == null) {
            return null;
        }
        int min = Math.min(arrayList.size(), i);
        if (min < 1) {
            return paragraph;
        }
        StringBuffer stringBuffer = new StringBuffer(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        for (int i3 = 0; i3 < min; i3++) {
            stringBuffer.insert(0, ".");
            stringBuffer.insert(0, arrayList.get(i3).intValue());
        }
        if (i2 == 1) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 2);
        }
        Paragraph paragraph2 = new Paragraph((Phrase) paragraph);
        paragraph2.add(0, (C6660R7N8DF4OVS) new C6662Wja3o2vx62(stringBuffer.toString(), paragraph.getFont()));
        return paragraph2;
    }

    private void setNumbers(int i, ArrayList<Integer> arrayList) {
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        this.numbers = arrayList2;
        arrayList2.add(Integer.valueOf(i));
        this.numbers.addAll(arrayList);
    }

    public boolean addAll(Collection<? extends C6660R7N8DF4OVS> collection) {
        if (collection.size() == 0) {
            return false;
        }
        for (C6660R7N8DF4OVS add : collection) {
            add(add);
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0oo0ooo.OooOO0O, com.itextpdf.text.HISPj7KHQ7, oOOO0O0O.o0oo0ooo.R7N8DF4OVS, java.lang.Object] */
    public HISPj7KHQ7 addMarkedSection() {
        Section section = new Section((Paragraph) null, this.numberDepth + 1);
        ? obj = new Object();
        new Properties();
        obj.o0000OO0 = null;
        obj.o0000OO = null;
        Paragraph paragraph = section.title;
        if (paragraph != null) {
            obj.o0000OO = new C6648OooOO0O(paragraph);
            section.setTitle((Paragraph) null);
        }
        obj.o0000OO0 = section;
        add((C6660R7N8DF4OVS) obj);
        return obj;
    }

    public Section addSection(float f, Paragraph paragraph, int i) {
        if (!isAddedCompletely()) {
            Section section = new Section(paragraph, i);
            section.setIndentation(f);
            add((C6660R7N8DF4OVS) section);
            return section;
        }
        throw new IllegalStateException(C6665HISPj7KHQ7.Wja3o2vx62("this.largeelement.has.already.been.added.to.the.document", new Object[0]));
    }

    public void flushContent() {
        setNotAddedYet(false);
        this.title = null;
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            C6660R7N8DF4OVS r7n8df4ovs = (C6660R7N8DF4OVS) it2.next();
            if (r7n8df4ovs instanceof Section) {
                Section section = (Section) r7n8df4ovs;
                if (section.isComplete() || size() != 1) {
                    section.setAddedCompletely(true);
                } else {
                    section.flushContent();
                    return;
                }
            }
            it2.remove();
        }
    }

    public PdfObject getAccessibleAttribute(PdfName pdfName) {
        return this.title.getAccessibleAttribute(pdfName);
    }

    public HashMap<PdfName, PdfObject> getAccessibleAttributes() {
        return this.title.getAccessibleAttributes();
    }

    public Paragraph getBookmarkTitle() {
        String str = this.bookmarkTitle;
        return str == null ? getTitle() : new Paragraph(str);
    }

    public List<C6662Wja3o2vx62> getChunks() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            arrayList.addAll(((C6660R7N8DF4OVS) it2.next()).getChunks());
        }
        return arrayList;
    }

    public int getDepth() {
        return this.numbers.size();
    }

    public AccessibleElementId getId() {
        return this.title.getId();
    }

    public float getIndentation() {
        return this.indentation;
    }

    public float getIndentationLeft() {
        return this.indentationLeft;
    }

    public float getIndentationRight() {
        return this.indentationRight;
    }

    public int getNumberDepth() {
        return this.numberDepth;
    }

    public int getNumberStyle() {
        return this.numberStyle;
    }

    public PdfName getRole() {
        return this.title.getRole();
    }

    public Paragraph getTitle() {
        return constructTitle(this.title, this.numbers, this.numberDepth, this.numberStyle);
    }

    public boolean isAddedCompletely() {
        return this.addedCompletely;
    }

    public boolean isBookmarkOpen() {
        return this.bookmarkOpen;
    }

    public boolean isChapter() {
        return type() == 16;
    }

    public boolean isComplete() {
        return this.complete;
    }

    public boolean isContent() {
        return true;
    }

    public boolean isInline() {
        return false;
    }

    public boolean isNestable() {
        return false;
    }

    public boolean isNotAddedYet() {
        return this.notAddedYet;
    }

    public boolean isSection() {
        return type() == 13;
    }

    public boolean isTriggerNewPage() {
        return this.triggerNewPage && this.notAddedYet;
    }

    public void newPage() {
        add((C6660R7N8DF4OVS) C6662Wja3o2vx62.o0000Oo);
    }

    public boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            Iterator it2 = iterator();
            while (it2.hasNext()) {
                cwbn6pumkk.BsUTWEAMAI((C6660R7N8DF4OVS) it2.next());
            }
            return true;
        } catch (DocumentException unused) {
            return false;
        }
    }

    public void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        this.title.setAccessibleAttribute(pdfName, pdfObject);
    }

    public void setAddedCompletely(boolean z) {
        this.addedCompletely = z;
    }

    public void setBookmarkOpen(boolean z) {
        this.bookmarkOpen = z;
    }

    public void setBookmarkTitle(String str) {
        this.bookmarkTitle = str;
    }

    public void setChapterNumber(int i) {
        ArrayList<Integer> arrayList = this.numbers;
        arrayList.set(arrayList.size() - 1, Integer.valueOf(i));
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next instanceof Section) {
                ((Section) next).setChapterNumber(i);
            }
        }
    }

    public void setComplete(boolean z) {
        this.complete = z;
    }

    public void setId(AccessibleElementId accessibleElementId) {
        this.title.setId(accessibleElementId);
    }

    public void setIndentation(float f) {
        this.indentation = f;
    }

    public void setIndentationLeft(float f) {
        this.indentationLeft = f;
    }

    public void setIndentationRight(float f) {
        this.indentationRight = f;
    }

    public void setNotAddedYet(boolean z) {
        this.notAddedYet = z;
    }

    public void setNumberDepth(int i) {
        this.numberDepth = i;
    }

    public void setNumberStyle(int i) {
        this.numberStyle = i;
    }

    public void setRole(PdfName pdfName) {
        this.title.setRole(pdfName);
    }

    public void setTitle(Paragraph paragraph) {
        this.title = paragraph;
    }

    public void setTriggerNewPage(boolean z) {
        this.triggerNewPage = z;
    }

    public int type() {
        return 13;
    }

    public void add(int i, C6660R7N8DF4OVS r7n8df4ovs) {
        if (!isAddedCompletely()) {
            try {
                if (r7n8df4ovs.isNestable()) {
                    super.add(i, r7n8df4ovs);
                    return;
                }
                throw new ClassCastException(C6665HISPj7KHQ7.Wja3o2vx62("you.can.t.add.a.1.to.a.section", r7n8df4ovs.getClass().getName()));
            } catch (ClassCastException e) {
                throw new ClassCastException(C6665HISPj7KHQ7.Wja3o2vx62("insertion.of.illegal.element.1", e.getMessage()));
            }
        } else {
            throw new IllegalStateException(C6665HISPj7KHQ7.Wja3o2vx62("this.largeelement.has.already.been.added.to.the.document", new Object[0]));
        }
    }

    public Section addSection(float f, Paragraph paragraph) {
        return addSection(f, paragraph, this.numberDepth + 1);
    }

    public Section addSection(Paragraph paragraph, int i) {
        return addSection(0.0f, paragraph, i);
    }

    public Section addSection(Paragraph paragraph) {
        return addSection(0.0f, paragraph, this.numberDepth + 1);
    }

    public boolean add(C6660R7N8DF4OVS r7n8df4ovs) {
        if (!isAddedCompletely()) {
            try {
                if (r7n8df4ovs.type() == 13) {
                    Section section = (Section) r7n8df4ovs;
                    int i = this.subsections + 1;
                    this.subsections = i;
                    section.setNumbers(i, this.numbers);
                    return super.add(section);
                } else if ((r7n8df4ovs instanceof HISPj7KHQ7) && ((C6648OooOO0O) r7n8df4ovs).o0000OO0.type() == 13) {
                    HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) r7n8df4ovs;
                    int i2 = this.subsections + 1;
                    this.subsections = i2;
                    ((Section) hISPj7KHQ7.o0000OO0).setNumbers(i2, this.numbers);
                    return super.add(hISPj7KHQ7);
                } else if (r7n8df4ovs.isNestable()) {
                    return super.add(r7n8df4ovs);
                } else {
                    throw new ClassCastException(C6665HISPj7KHQ7.Wja3o2vx62("you.can.t.add.a.1.to.a.section", r7n8df4ovs.getClass().getName()));
                }
            } catch (ClassCastException e) {
                throw new ClassCastException(C6665HISPj7KHQ7.Wja3o2vx62("insertion.of.illegal.element.1", e.getMessage()));
            }
        } else {
            throw new IllegalStateException(C6665HISPj7KHQ7.Wja3o2vx62("this.largeelement.has.already.been.added.to.the.document", new Object[0]));
        }
    }

    public Section addSection(float f, String str, int i) {
        return addSection(f, new Paragraph(str), i);
    }

    public Section addSection(String str, int i) {
        return addSection(new Paragraph(str), i);
    }

    public Section addSection(float f, String str) {
        return addSection(f, new Paragraph(str));
    }

    public Section addSection(String str) {
        return addSection(new Paragraph(str));
    }

    public Section(Paragraph paragraph, int i) {
        this.numberDepth = i;
        this.title = paragraph;
        if (paragraph != null) {
            paragraph.setRole(new PdfName(C2371HISPj7KHQ7.cWbN6pumKk(i, C8026OyIbF7L6XB.OooO0o0)));
        }
    }
}
