package com.itextpdf.text.pdf;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.Anchor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.HISPj7KHQ7;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Section;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6635BsUTWEAMAI;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0oo0ooo.C6647OooOO0;
import oOOO0O0O.o0oo0ooo.C6648OooOO0O;
import oOOO0O0O.o0oo0ooo.C6649OooOO0o;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0oo0ooo.C6657OooOo0;
import oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6678OooO0oO;
import oOOO0O0O.o0ooO0OO.C6706OooOOO;
import oOOO0O0O.o0ooO0OO.C6716OooOo0O;
import oOOO0O0O.o0ooO0OO.C6736OoooO;
import oOOO0O0O.o0ooO0OO.C6739OoooO0O;
import oOOO0O0O.o0ooO0OO.C6746Ooooo00;
import oOOO0O0O.o0ooO0OO.C6753OoooooO;
import oOOO0O0O.o0ooO0OO.C6771o0ooOO0;
import oOOO0O0O.o0ooO0OO.C6773ooOO;
import oOOO0O0O.o0ooO0OO.o000oOoO;
import oOOO0O0O.o0ooO0OO.o00Ooo;
import oOOO0O0O.o0ooOO0O.C6798HISPj7KHQ7;
import oOOO0O0O.o0ooOO0o.C6801Wja3o2vx62;

public final class R7N8DF4OVS extends C6635BsUTWEAMAI {
    private C6739OoooO0O body;
    private HashMap<AccessibleElementId, AccessibleElementId> elementsParents = new HashMap<>();
    private C6678OooO0oO externalCache;
    private HashMap<AccessibleElementId, Object> externallyStoredStructElements = new HashMap<>();
    private ArrayList<C6660R7N8DF4OVS> floatingElements;
    private boolean isToUseExternalCache = false;
    private Stack<Float> leadingStack;
    public o000oOoO o000;
    public SJowARcXwM o0000oOO;
    public boolean o0000oOo = false;
    public final HashMap o0000oo0 = new HashMap();
    public o000oOoO o0000ooO;
    public PdfOutline o000O;
    public float o000O0;
    public float o000O00;
    public float o000O000;
    public float o000O00O;
    public int o000O0O;
    public int o000O0O0;
    public C6773ooOO o000O0Oo;
    public float o000O0o;
    public final C6746Ooooo00 o000O0o0;
    public final PdfDocument$PdfInfo o000O0oO;
    public PdfOutline o000O0oo;
    public final C6801Wja3o2vx62 o000OO00;
    public ArrayList o000OO0O;
    public final HashMap o000OO0o;
    public final HashMap o000OOO;
    public com.moloco.sdk.internal.publisher.R7N8DF4OVS o000OOo0;
    public PdfString o000OOoO;
    public DxDJysLV5r o000Oo;
    public float o000Oo0;
    public C6650OooOOO o000Oo00;
    public HashMap o000Oo0O;
    public final HashMap o000Oo0o;
    public int o000OoO;
    public float o000OoOO;
    public PdfAction o000Ooo;
    public final TreeMap o0OoO0o;
    private boolean pageEmpty;
    private HashMap<AccessibleElementId, PdfStructureElement> structElements = new HashMap<>();

    static {
        new DecimalFormat("0000000000000000");
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.o0ooO0OO.Ooooo00, java.lang.Object] */
    public R7N8DF4OVS() {
        new HashMap();
        this.o000O000 = 0.0f;
        this.o000OoO = 0;
        this.o000O0o = 0.0f;
        this.o000Ooo = null;
        this.leadingStack = new Stack<>();
        this.o000O0Oo = null;
        this.o000OO0O = new ArrayList();
        this.o000O0O0 = -1;
        ? obj = new Object();
        obj.HISPj7KHQ7 = 0.0f;
        obj.Wja3o2vx62 = 0.0f;
        obj.eyd3OXAZgV = 0.0f;
        obj.DxDJysLV5r = 0.0f;
        obj.BsUTWEAMAI = 0.0f;
        this.o000O0o0 = obj;
        this.o000O0oO = new PdfDocument$PdfInfo();
        this.o000OO00 = new C6801Wja3o2vx62();
        this.o0OoO0o = new TreeMap();
        this.o000OO0o = new HashMap();
        this.o000OOO = new HashMap();
        this.o000Oo00 = null;
        this.o000Oo0O = new HashMap();
        this.o000Oo0o = new HashMap();
        this.pageEmpty = true;
        this.o000OoOO = -1.0f;
        this.floatingElements = new ArrayList<>();
        try {
            BsUTWEAMAI(new C6649OooOO0o(5, C6657OooOo0.HISPj7KHQ7().eyd3OXAZgV()));
            try {
                BsUTWEAMAI(new C6649OooOO0o(6, new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy").format(new Date())));
            } catch (DocumentException e) {
                throw new ExceptionConverter(e);
            }
        } catch (DocumentException e2) {
            throw new ExceptionConverter(e2);
        }
    }

    public static boolean OooOOo(SJowARcXwM sJowARcXwM) {
        return sJowARcXwM != null && sJowARcXwM.o000O0oo;
    }

    public static void OooOoO0(PdfOutline pdfOutline) {
        ArrayList<PdfOutline> kids = pdfOutline.getKids();
        PdfOutline parent = pdfOutline.parent();
        if (!kids.isEmpty()) {
            for (int i = 0; i < kids.size(); i++) {
                OooOoO0(kids.get(i));
            }
            if (parent == null) {
                return;
            }
            if (pdfOutline.isOpen()) {
                parent.setCount(parent.getCount() + pdfOutline.getCount() + 1);
                return;
            }
            parent.setCount(parent.getCount() + 1);
            pdfOutline.setCount(-pdfOutline.getCount());
        } else if (parent != null) {
            parent.setCount(parent.getCount() + 1);
        }
    }

    public final boolean BsUTWEAMAI(C6660R7N8DF4OVS r7n8df4ovs) {
        try {
            if (r7n8df4ovs.type() != 37) {
                OooO0o0();
            }
            int type = r7n8df4ovs.type();
            boolean z = false;
            if (type == 23) {
                C6771o0ooOO0 o0oooo0 = (C6771o0ooOO0) r7n8df4ovs;
                if (o0oooo0.o0000OO0.size() > o0oooo0.o0000o0O) {
                    OooO0Oo();
                    OooO0o();
                    SJowARcXwM(o0oooo0);
                    this.pageEmpty = false;
                    OooOOoo();
                }
            } else if (type == 50) {
                if (r7n8df4ovs instanceof HISPj7KHQ7) {
                    ((HISPj7KHQ7) r7n8df4ovs).HISPj7KHQ7().process(this);
                }
                ((C6648OooOO0O) r7n8df4ovs).process(this);
            } else if (type == 55) {
                C2371HISPj7KHQ7.OooOo00(r7n8df4ovs);
                OooOOO0();
                OooOO0o();
                OooOOO();
                OooOOOO();
                OooOOOO();
                this.leadingStack.size();
                throw null;
            } else if (type != 666) {
                if (type == 29) {
                    if (this.o000O0Oo == null) {
                        OooO0O0();
                    }
                    C2371HISPj7KHQ7.OooOo00(r7n8df4ovs);
                    this.o000O0Oo.getClass();
                    OooOOO();
                    this.o000O0Oo.getClass();
                    throw null;
                } else if (type != 30) {
                    PdfDocument$PdfInfo pdfDocument$PdfInfo = this.o000O0oO;
                    switch (type) {
                        case 0:
                            pdfDocument$PdfInfo.addkey(((C6649OooOO0o) r7n8df4ovs).Wja3o2vx62(), ((C6649OooOO0o) r7n8df4ovs).HISPj7KHQ7());
                            break;
                        case 1:
                            pdfDocument$PdfInfo.addTitle(((C6649OooOO0o) r7n8df4ovs).HISPj7KHQ7());
                            break;
                        case 2:
                            pdfDocument$PdfInfo.addSubject(((C6649OooOO0o) r7n8df4ovs).HISPj7KHQ7());
                            break;
                        case 3:
                            pdfDocument$PdfInfo.addKeywords(((C6649OooOO0o) r7n8df4ovs).HISPj7KHQ7());
                            break;
                        case 4:
                            pdfDocument$PdfInfo.addAuthor(((C6649OooOO0o) r7n8df4ovs).HISPj7KHQ7());
                            break;
                        case 5:
                            pdfDocument$PdfInfo.addProducer();
                            break;
                        case 6:
                            pdfDocument$PdfInfo.addCreationDate();
                            break;
                        case 7:
                            pdfDocument$PdfInfo.addCreator(((C6649OooOO0o) r7n8df4ovs).HISPj7KHQ7());
                            break;
                        case 8:
                            OooOo0o(((C6649OooOO0o) r7n8df4ovs).HISPj7KHQ7());
                            break;
                        default:
                            C6746Ooooo00 ooooo00 = this.o000O0o0;
                            switch (type) {
                                case 10:
                                    if (this.o000O0Oo == null) {
                                        OooO0O0();
                                    }
                                    C6736OoooO ooooO = new C6736OoooO((C6662Wja3o2vx62) r7n8df4ovs, this.o000Ooo);
                                    while (true) {
                                        C6736OoooO HISPj7KHQ7 = this.o000O0Oo.HISPj7KHQ7(ooooO, this.o000O000);
                                        if (HISPj7KHQ7 == null) {
                                            this.pageEmpty = false;
                                            if (ooooO.R7N8DF4OVS("NEWPAGE")) {
                                                HISPj7KHQ7();
                                                break;
                                            }
                                        } else {
                                            OooO0O0();
                                            if (!ooooO.SJowARcXwM) {
                                                HISPj7KHQ7.OooO00o();
                                            }
                                            ooooO = HISPj7KHQ7;
                                        }
                                    }
                                    break;
                                case 11:
                                    ((Phrase) r7n8df4ovs).getTabSettings();
                                    float totalLeading = ((Phrase) r7n8df4ovs).getTotalLeading();
                                    this.o000O000 = totalLeading;
                                    this.leadingStack.push(Float.valueOf(totalLeading));
                                    r7n8df4ovs.process(this);
                                    OooOo0();
                                    break;
                                case 12:
                                    ((Phrase) r7n8df4ovs).getTabSettings();
                                    Paragraph paragraph = (Paragraph) r7n8df4ovs;
                                    if (OooOOo(this.o0000oOO)) {
                                        OooO0o();
                                        this.o0000ooO.Oooo000(paragraph);
                                    }
                                    OyIbF7L6XB(paragraph.getSpacingBefore(), this.o000O000, paragraph.getFont(), false);
                                    this.o000OoO = paragraph.getAlignment();
                                    float totalLeading2 = paragraph.getTotalLeading();
                                    this.o000O000 = totalLeading2;
                                    this.leadingStack.push(Float.valueOf(totalLeading2));
                                    OooO0O0();
                                    float f = this.o000O0o;
                                    float f2 = this.o000O0Oo.BsUTWEAMAI;
                                    float f3 = this.o000O000;
                                    if (f2 != f3) {
                                        f2 += f3;
                                    }
                                    if (f + f2 > OooOOOO() - OooOO0o()) {
                                        HISPj7KHQ7();
                                    }
                                    ooooo00.HISPj7KHQ7 += paragraph.getIndentationLeft();
                                    ooooo00.DxDJysLV5r += paragraph.getIndentationRight();
                                    OooO0O0();
                                    this.o0000oOO.getClass();
                                    if (paragraph.getKeepTogether()) {
                                        OooO0O0();
                                        C6771o0ooOO0 o0oooo02 = new C6771o0ooOO0(0);
                                        o0oooo02.OooOoO0(paragraph.getKeepTogether());
                                        o0oooo02.o0000o0o = 100.0f;
                                        o00Ooo o00ooo = new o00Ooo();
                                        o00ooo.OooO0o0(paragraph);
                                        o00ooo.o0000OoO = 0;
                                        o00ooo.OooOooo(0.0f);
                                        o0oooo02.HISPj7KHQ7(o00ooo);
                                        ooooo00.HISPj7KHQ7 -= paragraph.getIndentationLeft();
                                        ooooo00.DxDJysLV5r -= paragraph.getIndentationRight();
                                        BsUTWEAMAI(o0oooo02);
                                        ooooo00.HISPj7KHQ7 += paragraph.getIndentationLeft();
                                        ooooo00.DxDJysLV5r += paragraph.getIndentationRight();
                                    } else {
                                        this.o000O0Oo.OyIbF7L6XB(paragraph.getFirstLineIndent());
                                        float f4 = this.o000O0o;
                                        r7n8df4ovs.process(this);
                                        OooO0O0();
                                        if (f4 != this.o000O0o || this.o000OO0O.size() > 0) {
                                            OyIbF7L6XB(paragraph.getSpacingAfter(), paragraph.getTotalLeading(), paragraph.getFont(), true);
                                        }
                                    }
                                    this.o000OoO = 0;
                                    ArrayList<C6660R7N8DF4OVS> arrayList = this.floatingElements;
                                    if (!(arrayList == null || arrayList.size() == 0)) {
                                        OooO0o0();
                                    }
                                    ooooo00.HISPj7KHQ7 -= paragraph.getIndentationLeft();
                                    ooooo00.DxDJysLV5r -= paragraph.getIndentationRight();
                                    OooO0O0();
                                    OooOo0();
                                    if (OooOOo(this.o0000oOO)) {
                                        OooO0o();
                                        this.o0000ooO.OooO0oO(paragraph);
                                        break;
                                    }
                                    break;
                                case 13:
                                case 16:
                                    Section section = (Section) r7n8df4ovs;
                                    this.o0000oOO.getClass();
                                    if (section.isNotAddedYet() && section.getTitle() != null) {
                                        z = true;
                                    }
                                    if (section.isTriggerNewPage()) {
                                        HISPj7KHQ7();
                                    }
                                    if (z) {
                                        float OooOOOO = OooOOOO() - this.o000O0o;
                                        int eyd3OXAZgV = this.o0000OOo.eyd3OXAZgV();
                                        if (eyd3OXAZgV == 90 || eyd3OXAZgV == 180) {
                                            OooOOOO = this.o0000OOo.Wja3o2vx62() - OooOOOO;
                                        }
                                        PdfDestination pdfDestination = new PdfDestination(2, OooOOOO);
                                        while (this.o000O.level() >= section.getDepth()) {
                                            this.o000O = this.o000O.parent();
                                        }
                                        this.o000O = new PdfOutline(this.o000O, pdfDestination, section.getBookmarkTitle(), section.isBookmarkOpen());
                                    }
                                    OooO0O0();
                                    ooooo00.Wja3o2vx62 += section.getIndentationLeft();
                                    ooooo00.BsUTWEAMAI += section.getIndentationRight();
                                    section.isNotAddedYet();
                                    if (z) {
                                        BsUTWEAMAI(section.getTitle());
                                    }
                                    ooooo00.Wja3o2vx62 += section.getIndentation();
                                    r7n8df4ovs.process(this);
                                    OooO0o();
                                    ooooo00.Wja3o2vx62 -= section.getIndentationLeft() + section.getIndentation();
                                    ooooo00.BsUTWEAMAI -= section.getIndentationRight();
                                    section.isComplete();
                                    break;
                                case 14:
                                    C2371HISPj7KHQ7.OooOo00(r7n8df4ovs);
                                    if (OooOOo(this.o0000oOO)) {
                                        OooO0o();
                                        this.o0000ooO.Oooo000((C6798HISPj7KHQ7) null);
                                    }
                                    throw null;
                                case 15:
                                    ListItem listItem = (ListItem) r7n8df4ovs;
                                    if (OooOOo(this.o0000oOO)) {
                                        OooO0o();
                                        this.o0000ooO.Oooo000(listItem);
                                    }
                                    OyIbF7L6XB(listItem.getSpacingBefore(), this.o000O000, listItem.getFont(), false);
                                    this.o000OoO = listItem.getAlignment();
                                    ooooo00.eyd3OXAZgV += listItem.getIndentationLeft();
                                    ooooo00.DxDJysLV5r += listItem.getIndentationRight();
                                    float totalLeading3 = listItem.getTotalLeading();
                                    this.o000O000 = totalLeading3;
                                    this.leadingStack.push(Float.valueOf(totalLeading3));
                                    OooO0O0();
                                    this.o000O0Oo.OyIbF7L6XB = listItem;
                                    r7n8df4ovs.process(this);
                                    OyIbF7L6XB(listItem.getSpacingAfter(), listItem.getTotalLeading(), listItem.getFont(), true);
                                    if (this.o000O0Oo.BsUTWEAMAI()) {
                                        this.o000O0Oo.SJowARcXwM();
                                    }
                                    OooO0O0();
                                    ooooo00.eyd3OXAZgV -= listItem.getIndentationLeft();
                                    ooooo00.DxDJysLV5r -= listItem.getIndentationRight();
                                    OooOo0();
                                    if (OooOOo(this.o0000oOO)) {
                                        OooO0o();
                                        this.o0000ooO.OooO0oO(listItem.getListBody());
                                        this.o0000ooO.OooO0oO(listItem);
                                        break;
                                    }
                                    break;
                                case 17:
                                    Anchor anchor = (Anchor) r7n8df4ovs;
                                    String reference = anchor.getReference();
                                    float leading = anchor.getLeading();
                                    this.o000O000 = leading;
                                    this.leadingStack.push(Float.valueOf(leading));
                                    if (reference != null) {
                                        this.o000Ooo = new PdfAction(reference);
                                    }
                                    r7n8df4ovs.process(this);
                                    this.o000Ooo = null;
                                    OooOo0();
                                    break;
                                default:
                                    switch (type) {
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                            if (OooOOo(this.o0000oOO)) {
                                                ((C6641OooO0OO) r7n8df4ovs).getClass();
                                                OooO0o();
                                                this.o0000ooO.Oooo000((C6641OooO0OO) r7n8df4ovs);
                                            }
                                            R7N8DF4OVS((C6641OooO0OO) r7n8df4ovs);
                                            if (OooOOo(this.o0000oOO)) {
                                                ((C6641OooO0OO) r7n8df4ovs).getClass();
                                                OooO0o();
                                                this.o0000ooO.OooO0oO((C6641OooO0OO) r7n8df4ovs);
                                                break;
                                            }
                                            break;
                                        case 37:
                                            OooO0Oo();
                                            OooO0o();
                                            C2371HISPj7KHQ7.OooOo00(r7n8df4ovs);
                                            cWbN6pumKk();
                                            this.pageEmpty = false;
                                            break;
                                        case 38:
                                            C2371HISPj7KHQ7.OooOo00(r7n8df4ovs);
                                            this.o000.Oooo0O0((C6650OooOOO) null);
                                            throw null;
                                        default:
                                            return false;
                                    }
                            }
                    }
                } else {
                    this.o000.Oooo0O0((C6650OooOOO) r7n8df4ovs);
                    this.pageEmpty = false;
                }
            } else if (this.o0000oOO != null) {
                C2371HISPj7KHQ7.OooOo00(r7n8df4ovs);
                throw null;
            }
            this.o000O0O0 = r7n8df4ovs.type();
            return true;
        } catch (Exception e) {
            throw new DocumentException(e);
        }
    }

    public final boolean HISPj7KHQ7() {
        if (OooOOo0()) {
            OooOo();
            return false;
        } else if (!this.o0000OO || this.o0000OOO) {
            throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("the.document.is.not.open", new Object[0]));
        } else {
            ArrayList OooO0OO = OooO0OO();
            super.HISPj7KHQ7();
            this.o000O0o0.getClass();
            try {
                if (OooOOo(this.o0000oOO)) {
                    OooO0oO();
                    o000oOoO OooOoO0 = this.o0000oOO.OooOoO0();
                    if (OooOoO0.OooOoO0() && OooO0OO != null) {
                        OooOoO0.OooooOO(OooO0OO);
                        for (int i = 0; i < OooOoO0.OooOo0o().size(); i++) {
                            OooOoO0.Oooo00O((C6798HISPj7KHQ7) OooOoO0.OooOo0o().get(i));
                        }
                    }
                }
                OooOOOo();
                return true;
            } catch (DocumentException e) {
                throw new ExceptionConverter(e);
            }
        }
    }

    public final PdfStructureElement OooO(AccessibleElementId accessibleElementId) {
        PdfStructureElement pdfStructureElement = this.structElements.get(accessibleElementId);
        if (this.isToUseExternalCache && pdfStructureElement == null) {
            C2371HISPj7KHQ7.OooOo00(this.externallyStoredStructElements.get(accessibleElementId));
        }
        return pdfStructureElement;
    }

    public final void OooO00o(SJowARcXwM sJowARcXwM) {
        if (this.o0000oOO == null) {
            this.o0000oOO = sJowARcXwM;
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r7n8df4ovs = new com.moloco.sdk.internal.publisher.R7N8DF4OVS(14);
            r7n8df4ovs.o0000OOO = new ArrayList();
            r7n8df4ovs.o0000OOo = new ArrayList();
            r7n8df4ovs.o0000OO = new PdfAcroForm(sJowARcXwM);
            this.o000OOo0 = r7n8df4ovs;
            return;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("you.can.only.add.a.writer.to.a.pdfdocument.once", new Object[0]));
    }

    public final void OooO0O0() {
        if (this.o000OO0O == null) {
            this.o000OO0O = new ArrayList();
        }
        C6773ooOO oooo = this.o000O0Oo;
        if (oooo != null && oooo.HISPj7KHQ7.size() > 0) {
            float f = this.o000O0o;
            float f2 = this.o000O0Oo.BsUTWEAMAI;
            float f3 = this.o000O000;
            if (f2 != f3) {
                f2 += f3;
            }
            if (f2 + f > OooOOOO() - OooOO0o() && this.o000O0o != 0.0f) {
                C6773ooOO oooo2 = this.o000O0Oo;
                this.o000O0Oo = null;
                HISPj7KHQ7();
                this.o000O0Oo = oooo2;
                oooo2.Wja3o2vx62 = OooOOO0();
            }
            float f4 = this.o000O0o;
            C6773ooOO oooo3 = this.o000O0Oo;
            this.o000O0o = f4 + oooo3.BsUTWEAMAI;
            this.o000OO0O.add(oooo3);
            this.pageEmpty = false;
        }
        float f5 = this.o000OoOO;
        if (f5 > -1.0f && this.o000O0o > f5) {
            this.o000OoOO = -1.0f;
            this.o000O0o0.getClass();
        }
        this.o000O0Oo = new C6773ooOO(OooOOO0(), OooOOO(), this.o000OoO, this.o000O000);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00f5 A[Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0100 A[Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0115 A[Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList OooO0OO() {
        /*
            r11 = this;
            boolean r0 = r11.OooOOo0()
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            r11.OooO0o0()     // Catch:{ DocumentException -> 0x014f }
            r0 = -1
            r11.o000O0O0 = r0
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO
            r0.getClass()
            r11.OooO0o()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0oo0ooo.OooOOO r0 = r11.o0000OOo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            int r0 = r0.eyd3OXAZgV()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r2 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0ooOO0o.eyd3OXAZgV r2 = r2.o0000oOo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.getClass()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.DxDJysLV5r r2 = r11.o000Oo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r3 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfDictionary r3 = r3.o000Oo00     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfDictionary r2 = r2.eyd3OXAZgV     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.mergeDifferent(r3)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r2 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            boolean r2 = r2.Oooo00o()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r2 == 0) goto L_0x0050
            com.itextpdf.text.pdf.PdfDictionary r2 = new com.itextpdf.text.pdf.PdfDictionary     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.<init>()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.CS     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.DEVICERGB     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.put(r3, r4)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.DxDJysLV5r r3 = r11.o000Oo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfDictionary r3 = r3.eyd3OXAZgV     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r3.mergeDifferent(r2)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            goto L_0x0050
        L_0x004a:
            r0 = move-exception
            goto L_0x0143
        L_0x004d:
            r0 = move-exception
            goto L_0x0149
        L_0x0050:
            com.itextpdf.text.pdf.DxDJysLV5r r2 = r11.o000Oo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfDictionary r2 = r2.Wja3o2vx62()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfPage r3 = new com.itextpdf.text.pdf.PdfPage     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfRectangle r4 = new com.itextpdf.text.pdf.PdfRectangle     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0oo0ooo.OooOOO r5 = r11.o0000OOo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r4.<init>((oOOO0O0O.o0oo0ooo.C6650OooOOO) r5, (int) r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            java.util.HashMap r5 = r11.o000Oo0O     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r3.<init>(r4, r5, r2, r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            boolean r0 = OooOOo(r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r0 == 0) goto L_0x0074
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.TABS     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.S     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r3.put(r0, r2)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            goto L_0x007e
        L_0x0074:
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.TABS     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r2 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.getClass()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r3.put(r0, r1)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
        L_0x007e:
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfDictionary r0 = r0.o0000o0o     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r3.putAll(r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r0.getClass()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfDictionary r2 = new com.itextpdf.text.pdf.PdfDictionary     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.<init>()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r0.o0000o0o = r2     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r0 = r11.o000OOo0     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            java.lang.Object r0 = r0.o0000OOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            boolean r0 = r0.isEmpty()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2 = 1
            r0 = r0 ^ r2
            if (r0 == 0) goto L_0x00b4
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r0 = r11.o000OOo0     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r4 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0oo0ooo.OooOOO r5 = r11.o0000OOo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfArray r0 = r0.OooO0OO(r4, r5)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            int r4 = r0.size()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r4 == 0) goto L_0x00b4
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.ANNOTS     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r3.put(r4, r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
        L_0x00b4:
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            boolean r0 = OooOOo(r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r0 == 0) goto L_0x00d2
            com.itextpdf.text.pdf.PdfName r0 = com.itextpdf.text.pdf.PdfName.STRUCTPARENTS     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfNumber r4 = new com.itextpdf.text.pdf.PdfNumber     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r5 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            int r6 = r5.o0000o0O     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfIndirectReference r5 = r5.OooOoo0(r6)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            int r5 = r11.OooOO0O(r5)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r4.<init>((int) r5)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r3.put(r0, r4)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
        L_0x00d2:
            oOOO0O0O.o0ooO0OO.o000oOoO r0 = r11.o0000ooO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            int r0 = r0.o00Ooo(r2)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            int r2 = r11.o000O0O     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r0 > r2) goto L_0x00e8
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            boolean r0 = OooOOo(r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r0 == 0) goto L_0x00e5
            goto L_0x00e8
        L_0x00e5:
            r11.o0000ooO = r1     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            goto L_0x00ed
        L_0x00e8:
            oOOO0O0O.o0ooO0OO.o000oOoO r0 = r11.o0000ooO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r0.OooOOOo()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
        L_0x00ed:
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            boolean r0 = OooOOo(r0)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r0 == 0) goto L_0x0100
            com.itextpdf.text.pdf.SJowARcXwM r0 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0ooO0OO.o000oOoO r0 = r0.OooOo()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            java.util.ArrayList r0 = r0.OoooO00()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            goto L_0x0101
        L_0x0100:
            r0 = r1
        L_0x0101:
            com.itextpdf.text.pdf.SJowARcXwM r2 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.PdfContents r10 = new com.itextpdf.text.pdf.PdfContents     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r4 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0ooO0OO.o000oOoO r5 = r4.OooOoO0()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0ooO0OO.o000oOoO r6 = r11.o000     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r4 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            boolean r4 = OooOOo(r4)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            if (r4 != 0) goto L_0x0117
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r11.o0000ooO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
        L_0x0117:
            r7 = r1
            com.itextpdf.text.pdf.SJowARcXwM r1 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0ooO0OO.o000oOoO r8 = r1.OooOo()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0oo0ooo.OooOOO r9 = r11.o0000OOo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r4 = r10
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.cWbN6pumKk(r3, r10)     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r1 = r11.o000OOo0     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            java.lang.Object r2 = r1.o0000OOo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r1.o0000OOO = r2     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.<init>()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r1.o0000OOo = r2     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            com.itextpdf.text.pdf.SJowARcXwM r1 = r11.o0000oOO     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0ooO0OO.o000oOoO r2 = r1.o0000OOo     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r2.Oooo0OO()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            oOOO0O0O.o0ooO0OO.o000oOoO r1 = r1.o0000Oo0     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            r1.Oooo0OO()     // Catch:{ DocumentException -> 0x004d, IOException -> 0x004a }
            return r0
        L_0x0143:
            com.itextpdf.text.ExceptionConverter r1 = new com.itextpdf.text.ExceptionConverter
            r1.<init>(r0)
            throw r1
        L_0x0149:
            com.itextpdf.text.ExceptionConverter r1 = new com.itextpdf.text.ExceptionConverter
            r1.<init>(r0)
            throw r1
        L_0x014f:
            r0 = move-exception
            com.itextpdf.text.ExceptionConverter r1 = new com.itextpdf.text.ExceptionConverter
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.R7N8DF4OVS.OooO0OO():java.util.ArrayList");
    }

    public final void OooO0Oo() {
        try {
            int i = this.o000O0O0;
            if (i == 11 || i == 10) {
                OooOOoo();
                OooO0o();
            }
        } catch (DocumentException e) {
            throw new ExceptionConverter(e);
        }
    }

    public final void OooO0o() {
        ListItem listItem;
        C6647OooOO0 oooOO0;
        if (this.o000OO0O != null) {
            C6773ooOO oooo = this.o000O0Oo;
            if (oooo != null && oooo.HISPj7KHQ7.size() > 0) {
                this.o000OO0O.add(this.o000O0Oo);
                this.o000O0Oo = new C6773ooOO(OooOOO0(), OooOOO(), this.o000OoO, this.o000O000);
            }
            if (!this.o000OO0O.isEmpty()) {
                Object[] objArr = new Object[2];
                objArr[1] = new Float(0.0f);
                Iterator it2 = this.o000OO0O.iterator();
                C6753OoooooO ooooooO = null;
                while (it2.hasNext()) {
                    C6773ooOO oooo2 = (C6773ooOO) it2.next();
                    float R7N8DF4OVS = oooo2.R7N8DF4OVS() - OooOOO0();
                    C6746Ooooo00 ooooo00 = this.o000O0o0;
                    float f = R7N8DF4OVS + ooooo00.HISPj7KHQ7 + ooooo00.eyd3OXAZgV + ooooo00.Wja3o2vx62;
                    this.o0000ooO.OooOoo0(f, -oooo2.BsUTWEAMAI);
                    oooo2.eyd3OXAZgV();
                    ListItem listItem2 = oooo2.OyIbF7L6XB;
                    if ((listItem2 != null ? listItem2.getListSymbol() : null) != null) {
                        ListItem listItem3 = oooo2.OyIbF7L6XB;
                        C6662Wja3o2vx62 listSymbol = listItem3 != null ? listItem3.getListSymbol() : null;
                        if (OooOOo(this.o0000oOO)) {
                            oooOO0 = oooo2.OyIbF7L6XB.getListLabel();
                            this.o000.Oooo000(oooOO0);
                            C6662Wja3o2vx62 wja3o2vx62 = new C6662Wja3o2vx62(listSymbol);
                            wja3o2vx62.setRole((PdfName) null);
                            listSymbol = wja3o2vx62;
                        } else {
                            oooOO0 = null;
                        }
                        o000oOoO o000oooo = this.o000;
                        Phrase phrase = new Phrase(listSymbol);
                        float f2 = this.o0000ooO.o0000Oo0.DxDJysLV5r;
                        ListItem listItem4 = oooo2.OyIbF7L6XB;
                        C6706OooOOO.OooOO0o(o000oooo, phrase, f2 - (listItem4 != null ? listItem4.getIndentationLeft() : 0.0f), this.o0000ooO.o0000Oo0.BsUTWEAMAI);
                        if (oooOO0 != null) {
                            this.o000.OooO0oO(oooOO0);
                        }
                    }
                    objArr[0] = ooooooO;
                    if (OooOOo(this.o0000oOO) && (listItem = oooo2.OyIbF7L6XB) != null) {
                        this.o0000ooO.Oooo000(listItem.getListBody());
                    }
                    OooOoO(oooo2, this.o0000ooO, this.o000, objArr, this.o0000oOO.OooOooo());
                    ooooooO = (C6753OoooooO) objArr[0];
                    this.o0000ooO.OooOoo0(-f, 0.0f);
                }
                this.o000OO0O = new ArrayList();
            }
        }
    }

    public final void OooO0o0() {
        ArrayList<C6660R7N8DF4OVS> arrayList = this.floatingElements;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<C6660R7N8DF4OVS> arrayList2 = this.floatingElements;
            this.floatingElements = null;
            C6716OooOo0O oooOo0O = new C6716OooOo0O(arrayList2, false);
            int i = 0;
            while (true) {
                OooOOO0();
                oooOo0O.Wja3o2vx62(OooOOO0(), OooOO0o(), OooOOO(), OooOOOO() - this.o000O0o);
                try {
                    if ((oooOo0O.HISPj7KHQ7(OooOOo(this.o0000oOO) ? this.o0000ooO : this.o0000oOO.OooOo(), false) & 1) != 0) {
                        if (OooOOo(this.o0000oOO)) {
                            this.o0000ooO.OooooOo(OooOOO0(), oooOo0O.BsUTWEAMAI);
                        } else {
                            this.o0000ooO.OooOoo0(0.0f, (oooOo0O.BsUTWEAMAI - OooOOOO()) + this.o000O0o);
                        }
                        this.o000O0o = OooOOOO() - oooOo0O.BsUTWEAMAI;
                        return;
                    }
                    i = (OooOOOO() - this.o000O0o == oooOo0O.BsUTWEAMAI || OooOOo0()) ? i + 1 : 0;
                    if (i != 2) {
                        HISPj7KHQ7();
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    public final void OooO0oO() {
        if (this.isToUseExternalCache) {
            for (Map.Entry next : this.structElements.entrySet()) {
                if (!((PdfStructureElement) next.getValue()).getStructureType().equals(PdfName.DOCUMENT)) {
                    try {
                        PdfDictionary parent = ((PdfStructureElement) next.getValue()).getParent();
                        PdfStructureElement pdfStructureElement = parent instanceof PdfStructureElement ? (PdfStructureElement) parent : null;
                        if (pdfStructureElement != null) {
                            this.elementsParents.put(next.getKey(), pdfStructureElement.getElementId());
                        }
                        throw null;
                    } catch (IOException e) {
                        throw new ExceptionConverter(e);
                    }
                }
            }
        }
    }

    public final PdfDocument$PdfCatalog OooO0oo(PdfIndirectReference pdfIndirectReference) {
        PdfDocument$PdfCatalog pdfDocument$PdfCatalog = new PdfDocument$PdfCatalog(pdfIndirectReference, this.o0000oOO);
        if (this.o000O0oo.getKids().size() > 0) {
            pdfDocument$PdfCatalog.put(PdfName.PAGEMODE, PdfName.USEOUTLINES);
            pdfDocument$PdfCatalog.put(PdfName.OUTLINES, this.o000O0oo.indirectReference());
        }
        PdfName pdfName = this.o0000oOO.o0000oO0.DxDJysLV5r;
        if (pdfName != null) {
            pdfDocument$PdfCatalog.put(PdfName.VERSION, pdfName);
        }
        this.o000OO00.HISPj7KHQ7(pdfDocument$PdfCatalog);
        pdfDocument$PdfCatalog.addNames(this.o0OoO0o, this.o000OO0o, this.o000OOO, this.o0000oOO);
        if (((PdfAcroForm) this.o000OOo0.o0000OO).isValid()) {
            try {
                pdfDocument$PdfCatalog.put(PdfName.ACROFORM, this.o0000oOO.OooO((PdfAcroForm) this.o000OOo0.o0000OO).HISPj7KHQ7());
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        }
        PdfString pdfString = this.o000OOoO;
        if (pdfString != null) {
            pdfDocument$PdfCatalog.put(PdfName.LANG, pdfString);
        }
        return pdfDocument$PdfCatalog;
    }

    public final HashSet OooOO0() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.externallyStoredStructElements.keySet());
        hashSet.addAll(this.structElements.keySet());
        return hashSet;
    }

    public final int OooOO0O(Object obj) {
        HashMap hashMap = this.o0000oo0;
        int[] iArr = (int[]) hashMap.get(obj);
        if (iArr == null) {
            iArr = new int[]{hashMap.size(), 0};
            hashMap.put(obj, iArr);
        }
        return iArr[0];
    }

    public final float OooOO0o() {
        this.o000O0o0.getClass();
        return this.o0000OOo.o0000OO + this.o0000o0 + 0.0f;
    }

    public final float OooOOO() {
        C6746Ooooo00 ooooo00 = this.o000O0o0;
        C6650OooOOO oooOOO = this.o0000OOo;
        float f = this.o0000Oo;
        return oooOOO.o0000OOO - (f + ((ooooo00.DxDJysLV5r + ooooo00.BsUTWEAMAI) + 0.0f));
    }

    public final float OooOOO0() {
        C6746Ooooo00 ooooo00 = this.o000O0o0;
        float f = ooooo00.HISPj7KHQ7 + ooooo00.eyd3OXAZgV + 0.0f + ooooo00.Wja3o2vx62;
        return this.o0000OOo.o0000OO0 + this.o0000Oo0 + f;
    }

    public final float OooOOOO() {
        this.o000O0o0.getClass();
        return this.o0000OOo.o0000OOo - (this.o0000OoO + 0.0f);
    }

    public final void OooOOOo() {
        this.o000Oo = new DxDJysLV5r();
        if (OooOOo(this.o0000oOO)) {
            this.o000 = this.o0000oOO.OooOoO0().OooOOoo();
            this.o0000oOO.OooOo().o0000o0 = this.o000;
        } else {
            this.o000 = new o000oOoO(this.o0000oOO);
        }
        OooOo();
        this.o000OoOO = -1.0f;
        this.o000O0o0.getClass();
        this.o000O0o = 0.0f;
        this.o000Oo0O = new HashMap(this.o000Oo0o);
        C6650OooOOO oooOOO = this.o0000OOo;
        if (!(oooOOO.o0000Oo == null && !oooOOO.cWbN6pumKk() && this.o0000OOo.o0000oOo == null)) {
            BsUTWEAMAI(this.o0000OOo);
        }
        float f = this.o000O000;
        int i = this.o000OoO;
        this.pageEmpty = true;
        this.o000O000 = f;
        this.o000OoO = i;
        OooO0O0();
        this.o0000oOO.getClass();
    }

    public final boolean OooOOo0() {
        if (OooOOo(this.o0000oOO)) {
            SJowARcXwM sJowARcXwM = this.o0000oOO;
            if (sJowARcXwM == null) {
                return true;
            }
            if (sJowARcXwM.OooOo().o00Ooo(false) == 0 && this.o0000oOO.OooOoO0().o00Ooo(false) == 0 && this.o0000ooO.o00Ooo(false) - this.o000O0O == 0) {
                if (this.pageEmpty) {
                    return true;
                }
                this.o0000oOO.getClass();
            }
            return false;
        }
        SJowARcXwM sJowARcXwM2 = this.o0000oOO;
        if (sJowARcXwM2 == null) {
            return true;
        }
        if (sJowARcXwM2.OooOo().o00Ooo(true) == 0 && this.o0000oOO.OooOoO0().o00Ooo(true) == 0) {
            if (this.pageEmpty) {
                return true;
            }
            this.o0000oOO.getClass();
        }
        return false;
    }

    public final void OooOOoo() {
        this.o000O0O0 = -1;
        OooO0O0();
        ArrayList arrayList = this.o000OO0O;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.o000OO0O.add(this.o000O0Oo);
            this.o000O0o += this.o000O0Oo.BsUTWEAMAI;
        }
        this.o000O0Oo = new C6773ooOO(OooOOO0(), OooOOO(), this.o000OoO, this.o000O000);
    }

    public final void OooOo() {
        this.o0000OOo = this.o000Oo00;
        this.o0000Oo0 = this.o000Oo0;
        this.o0000Oo = this.o000O00;
        this.o0000OoO = this.o000O00O;
        this.o0000o0 = this.o000O0;
        if (!OooOOo(this.o0000oOO)) {
            o000oOoO o000oooo = new o000oOoO(this.o0000oOO);
            this.o0000ooO = o000oooo;
            o000oooo.Oooo0OO();
        } else {
            this.o0000ooO = this.o000;
        }
        this.o0000ooO.OooO0OO(false);
        o000oOoO o000oooo2 = this.o0000ooO;
        C6650OooOOO oooOOO = this.o0000OOo;
        o000oooo2.OooOoo0(oooOOO.o0000OO0 + this.o0000Oo0, oooOOO.o0000OOo - this.o0000OoO);
        if (OooOOo(this.o0000oOO)) {
            this.o000O0O = this.o0000ooO.o00Ooo(true);
        }
    }

    public final void OooOo0() {
        this.o000O000 = this.leadingStack.pop().floatValue();
        if (this.leadingStack.size() > 0) {
            this.o000O000 = this.leadingStack.peek().floatValue();
        }
    }

    public final void OooOo00(PdfOutline pdfOutline) {
        pdfOutline.setIndirectReference(this.o0000oOO.o0000Oo.BsUTWEAMAI());
        if (pdfOutline.parent() != null) {
            pdfOutline.put(PdfName.PARENT, pdfOutline.parent().indirectReference());
        }
        ArrayList<PdfOutline> kids = pdfOutline.getKids();
        int size = kids.size();
        for (int i = 0; i < size; i++) {
            OooOo00(kids.get(i));
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                kids.get(i2).put(PdfName.PREV, kids.get(i2 - 1).indirectReference());
            }
            if (i2 < size - 1) {
                kids.get(i2).put(PdfName.NEXT, kids.get(i2 + 1).indirectReference());
            }
        }
        if (size > 0) {
            pdfOutline.put(PdfName.FIRST, kids.get(0).indirectReference());
            pdfOutline.put(PdfName.LAST, kids.get(size - 1).indirectReference());
        }
        for (int i3 = 0; i3 < size; i3++) {
            PdfOutline pdfOutline2 = kids.get(i3);
            this.o0000oOO.OooOO0(pdfOutline2, pdfOutline2.indirectReference());
        }
    }

    public final void OooOo0O(AccessibleElementId accessibleElementId, PdfStructureElement pdfStructureElement) {
        this.structElements.put(accessibleElementId, pdfStructureElement);
    }

    public final void OooOo0o(String str) {
        this.o000OOoO = new PdfString(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r59v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r58v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v7, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v15, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v8, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v9, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r58v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r59v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r59v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r58v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r58v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r59v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v7, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v28, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v0, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r59v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r58v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v8, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v13, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v46, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v47, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v34, resolved type: oOOO0O0O.o0ooO0OO.OoooOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v59, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v60, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v36, resolved type: oOOO0O0O.o0ooO0OO.OoooOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v38, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v64, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v66, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v67, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v68, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v80, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v82, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v52, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v53, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v66, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v68, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v26, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v27, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v55, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v51, resolved type: float[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v14, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v8, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v52, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v29, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v31, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v12, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v16, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v67, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v68, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v14, resolved type: float[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v9, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v69, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v70, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v11, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v13, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v15, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v77, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v79, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v30, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v33, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v39, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v43, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v45, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v47, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v55, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v56, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v59, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v24, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v75, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v56, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v67, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v61, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v56, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v76, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v62, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v70, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v59, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v74, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v76, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v78, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v36, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v75, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v77, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v79, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v80, resolved type: oOOO0O0O.o0ooO0OO.OoooOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v81, resolved type: oOOO0O0O.o0ooO0OO.OoooOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v81, resolved type: oOOO0O0O.o0ooO0OO.OoooOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v82, resolved type: oOOO0O0O.o0ooO0OO.OoooOoo} */
    /* JADX WARNING: type inference failed for: r4v14, types: [oOOO0O0O.o0ooO0OO.o00000o0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r16v2 */
    /* JADX WARNING: type inference failed for: r16v3 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02ae  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x039d  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0452  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x0464  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x04ff  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x050a  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x05bd  */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x062b  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x066c  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x067f  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x06e8  */
    /* JADX WARNING: Removed duplicated region for block: B:286:0x06f1  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x06f5  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x06fc  */
    /* JADX WARNING: Removed duplicated region for block: B:292:0x0721  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x074c  */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x0756  */
    /* JADX WARNING: Removed duplicated region for block: B:335:0x0816  */
    /* JADX WARNING: Removed duplicated region for block: B:336:0x081b  */
    /* JADX WARNING: Removed duplicated region for block: B:339:0x0822  */
    /* JADX WARNING: Removed duplicated region for block: B:342:0x082b  */
    /* JADX WARNING: Removed duplicated region for block: B:345:0x0834  */
    /* JADX WARNING: Removed duplicated region for block: B:346:0x0848  */
    /* JADX WARNING: Removed duplicated region for block: B:388:0x0981  */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x0987  */
    /* JADX WARNING: Removed duplicated region for block: B:392:0x098c  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x0992  */
    /* JADX WARNING: Removed duplicated region for block: B:397:0x099b  */
    /* JADX WARNING: Removed duplicated region for block: B:402:0x09aa  */
    /* JADX WARNING: Removed duplicated region for block: B:403:0x09af  */
    /* JADX WARNING: Removed duplicated region for block: B:406:0x09bb  */
    /* JADX WARNING: Removed duplicated region for block: B:420:0x0a0e  */
    /* JADX WARNING: Removed duplicated region for block: B:425:0x0a21  */
    /* JADX WARNING: Removed duplicated region for block: B:441:0x0293 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:443:0x0759 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0171 A[LOOP:4: B:66:0x015c->B:69:0x0171, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0195  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float OooOoO(oOOO0O0O.o0ooO0OO.C6773ooOO r62, oOOO0O0O.o0ooO0OO.o000oOoO r63, oOOO0O0O.o0ooO0OO.o000oOoO r64, java.lang.Object[] r65, float r66) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r9 = r63
            r10 = r64
            r11 = 0
            r2 = r65[r11]
            oOOO0O0O.o0ooO0OO.OoooooO r2 = (oOOO0O0O.o0ooO0OO.C6753OoooooO) r2
            r12 = 1
            r3 = r65[r12]
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            oOOO0O0O.o0ooO0OO.OoooOO0 r4 = r9.o0000Oo0
            float r4 = r4.DxDJysLV5r
            float r5 = r1.cWbN6pumKk
            float r4 = r4 + r5
            java.util.ArrayList r5 = r1.HISPj7KHQ7
            java.util.Iterator r6 = r5.iterator()
            r13 = r11
        L_0x0024:
            boolean r7 = r6.hasNext()
            r14 = 32
            if (r7 == 0) goto L_0x0047
            java.lang.Object r7 = r6.next()
            oOOO0O0O.o0ooO0OO.OoooO r7 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r7
            java.lang.String r7 = r7.HISPj7KHQ7
            int r8 = r7.length()
            r15 = r11
        L_0x0039:
            if (r15 >= r8) goto L_0x0024
            char r11 = r7.charAt(r15)
            if (r11 != r14) goto L_0x0043
            int r13 = r13 + 1
        L_0x0043:
            int r15 = r15 + 1
            r11 = 0
            goto L_0x0039
        L_0x0047:
            java.util.Iterator r6 = r5.iterator()
            r7 = 0
        L_0x004c:
            boolean r8 = r6.hasNext()
            java.lang.String r11 = "Identity-H"
            if (r8 == 0) goto L_0x0093
            java.lang.Object r8 = r6.next()
            oOOO0O0O.o0ooO0OO.OoooO r8 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r8
            java.lang.String r15 = r8.Wja3o2vx62
            boolean r11 = r11.equals(r15)
            if (r11 != 0) goto L_0x0069
            java.lang.String r8 = r8.HISPj7KHQ7
            int r8 = r8.length()
            goto L_0x008f
        L_0x0069:
            java.lang.String r11 = r8.HISPj7KHQ7
            int r11 = r11.length()
            r15 = 0
            r17 = 0
        L_0x0072:
            if (r15 >= r11) goto L_0x008d
            java.lang.String r14 = r8.HISPj7KHQ7
            char r14 = r14.charAt(r15)
            r12 = 55296(0xd800, float:7.7486E-41)
            if (r14 < r12) goto L_0x0086
            r12 = 56319(0xdbff, float:7.892E-41)
            if (r14 > r12) goto L_0x0086
            int r15 = r15 + 1
        L_0x0086:
            int r17 = r17 + 1
            r12 = 1
            int r15 = r15 + r12
            r14 = 32
            goto L_0x0072
        L_0x008d:
            r8 = r17
        L_0x008f:
            int r7 = r7 + r8
            r14 = 32
            goto L_0x004c
        L_0x0093:
            boolean r6 = r62.BsUTWEAMAI()
            if (r6 == 0) goto L_0x009f
            if (r13 != 0) goto L_0x009d
            if (r7 <= r12) goto L_0x009f
        L_0x009d:
            r12 = 1
            goto L_0x00a0
        L_0x009f:
            r12 = 0
        L_0x00a0:
            int r6 = r62.DxDJysLV5r()
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r6 <= 0) goto L_0x00b7
            float r7 = r1.eyd3OXAZgV
            float r6 = (float) r6
            float r7 = r7 / r6
            r15 = r3
            r19 = r4
            r6 = r7
            r4 = 0
            r7 = 0
        L_0x00b2:
            r14 = -1
        L_0x00b3:
            r21 = 0
            goto L_0x0154
        L_0x00b7:
            if (r12 == 0) goto L_0x0140
            if (r6 != 0) goto L_0x0140
            boolean r6 = r62.cWbN6pumKk()
            if (r6 == 0) goto L_0x00e0
            float r6 = r1.eyd3OXAZgV
            float r14 = (float) r13
            float r14 = r14 * r66
            float r15 = (float) r7
            float r14 = r14 + r15
            float r14 = r14 - r8
            float r14 = r14 * r3
            int r15 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r15 < 0) goto L_0x00e0
            boolean r7 = r1.SJowARcXwM
            if (r7 == 0) goto L_0x00d7
            float r6 = r6 - r14
            r7 = 0
            r9.OooOoo0(r6, r7)
        L_0x00d7:
            float r6 = r66 * r3
            r7 = r3
            r15 = r7
            r19 = r4
            r4 = r6
            r6 = 0
            goto L_0x00b2
        L_0x00e0:
            float r3 = r1.eyd3OXAZgV
            int r6 = r5.size()
            r14 = 1
            int r6 = r6 - r14
            if (r6 < 0) goto L_0x00fa
            java.util.ArrayList r14 = r1.HISPj7KHQ7
            int r15 = r14.size()
            if (r6 < r15) goto L_0x00f3
            goto L_0x00fa
        L_0x00f3:
            java.lang.Object r6 = r14.get(r6)
            oOOO0O0O.o0ooO0OO.OoooO r6 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r6
            goto L_0x00fb
        L_0x00fa:
            r6 = 0
        L_0x00fb:
            if (r6 == 0) goto L_0x012c
            java.lang.String r14 = r6.HISPj7KHQ7
            int r15 = r14.length()
            if (r15 <= 0) goto L_0x012c
            int r15 = r14.length()
            r18 = 1
            int r15 = r15 + -1
            char r14 = r14.charAt(r15)
            java.lang.String r15 = ".,;:'"
            int r15 = r15.indexOf(r14)
            if (r15 < 0) goto L_0x012c
            oOOO0O0O.o0ooO0OO.OoooooO r6 = r6.eyd3OXAZgV
            float r6 = r6.BsUTWEAMAI(r14)
            r14 = 1053609165(0x3ecccccd, float:0.4)
            float r6 = r6 * r14
            float r6 = r6 + r3
            float r3 = r6 - r3
            r60 = r6
            r6 = r3
            r3 = r60
            goto L_0x012d
        L_0x012c:
            r6 = 0
        L_0x012d:
            float r14 = (float) r13
            float r14 = r14 * r66
            float r7 = (float) r7
            float r14 = r14 + r7
            float r14 = r14 - r8
            float r3 = r3 / r14
            float r7 = r66 * r3
            r15 = r3
            r19 = r4
            r21 = r6
            r4 = r7
            r6 = 0
            r14 = -1
            r7 = r15
            goto L_0x0154
        L_0x0140:
            int r6 = r1.DxDJysLV5r
            r14 = -1
            if (r6 == 0) goto L_0x0150
            if (r6 != r14) goto L_0x0148
            goto L_0x0150
        L_0x0148:
            r15 = r3
            r19 = r4
            r4 = 0
            r6 = 0
            r7 = 0
            goto L_0x00b3
        L_0x0150:
            float r6 = r1.eyd3OXAZgV
            float r4 = r4 - r6
            goto L_0x0148
        L_0x0154:
            int r3 = r5.size()
            r18 = 1
            int r3 = r3 + -1
        L_0x015c:
            if (r3 < 0) goto L_0x0177
            java.lang.Object r22 = r5.get(r3)
            r14 = r22
            oOOO0O0O.o0ooO0OO.OoooO r14 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r14
            java.util.HashMap r14 = r14.R7N8DF4OVS
            boolean r14 = r14.isEmpty()
            r14 = r14 ^ 1
            if (r14 == 0) goto L_0x0171
            goto L_0x0177
        L_0x0171:
            int r3 = r3 + -1
            r14 = -1
            r18 = 1
            goto L_0x015c
        L_0x0177:
            oOOO0O0O.o0ooO0OO.OoooOO0 r14 = r9.o0000Oo0
            r22 = r6
            float r6 = r14.DxDJysLV5r
            float r14 = r14.BsUTWEAMAI
            java.util.Iterator r30 = r5.iterator()
            r5 = 2143289344(0x7fc00000, float:NaN)
            r31 = r5
            r24 = r6
            r23 = 0
            r32 = 0
            r5 = r2
            r2 = 0
        L_0x018f:
            boolean r25 = r30.hasNext()
            if (r25 == 0) goto L_0x0a03
            java.lang.Object r25 = r30.next()
            r8 = r25
            oOOO0O0O.o0ooO0OO.OoooO r8 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r8
            r33 = r5
            com.itextpdf.text.pdf.SJowARcXwM r5 = r0.o0000oOO
            boolean r5 = OooOOo(r5)
            if (r5 == 0) goto L_0x01ae
            oOOO0O0O.o0ooOO0O.HISPj7KHQ7 r5 = r8.OooO0o0
            if (r5 == 0) goto L_0x01ae
            r9.Oooo000(r5)
        L_0x01ae:
            java.util.HashMap r5 = r8.cWbN6pumKk
            r34 = r15
            java.lang.String r15 = "COLOR"
            java.lang.Object r5 = r5.get(r15)
            r15 = r5
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r15 = (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r15
            oOOO0O0O.o0ooO0OO.OoooooO r5 = r8.eyd3OXAZgV
            float r5 = r5.DxDJysLV5r()
            boolean r25 = r8.cWbN6pumKk()
            r35 = r11
            if (r25 == 0) goto L_0x01f1
            boolean r5 = r8.cWbN6pumKk()
            if (r5 != 0) goto L_0x01ec
            oOOO0O0O.o0ooO0OO.OoooooO r5 = r8.eyd3OXAZgV
            float r5 = r5.DxDJysLV5r()
            boolean r25 = r8.cWbN6pumKk()
            if (r25 != 0) goto L_0x01e7
            oOOO0O0O.o0ooO0OO.OoooooO r11 = r8.eyd3OXAZgV
            float r11 = r11.DxDJysLV5r()
            r36 = r13
            r37 = r15
            r13 = 0
            goto L_0x0210
        L_0x01e7:
            r8.getClass()
            r1 = 0
            throw r1
        L_0x01ec:
            r8.getClass()
            r1 = 0
            throw r1
        L_0x01f1:
            oOOO0O0O.o0ooO0OO.OoooooO r11 = r8.eyd3OXAZgV
            com.itextpdf.text.pdf.HISPj7KHQ7 r11 = r11.eyd3OXAZgV()
            r36 = r13
            r13 = 1
            float r11 = r11.SJowARcXwM(r5, r13)
            oOOO0O0O.o0ooO0OO.OoooooO r13 = r8.eyd3OXAZgV
            com.itextpdf.text.pdf.HISPj7KHQ7 r13 = r13.eyd3OXAZgV()
            r25 = r11
            r11 = 3
            float r13 = r13.SJowARcXwM(r5, r11)
            r11 = r5
            r37 = r15
            r5 = r25
        L_0x0210:
            java.lang.String r15 = "HSCALE"
            r38 = r15
            java.lang.String r15 = "SKEW"
            r39 = r15
            java.lang.String r15 = "SEPARATOR"
            r40 = r11
            java.lang.String r11 = "CHAR_SPACING"
            r41 = r11
            java.lang.String r11 = "WORD_SPACING"
            r42 = r11
            java.lang.String r11 = "TAB"
            if (r2 > r3) goto L_0x0784
            if (r12 == 0) goto L_0x0261
            r8.getClass()
            r43 = r3
            r9 = 0
            r26 = -1
        L_0x0232:
            java.lang.String r3 = r8.HISPj7KHQ7
            r44 = r12
            r18 = 1
            int r12 = r26 + 1
            r45 = r5
            r5 = 32
            int r26 = r3.indexOf(r5, r12)
            if (r26 < 0) goto L_0x024b
            int r9 = r9 + 1
            r12 = r44
            r5 = r45
            goto L_0x0232
        L_0x024b:
            oOOO0O0O.o0ooO0OO.OoooooO r3 = r8.eyd3OXAZgV
            java.lang.String r5 = r8.HISPj7KHQ7
            float r3 = r3.R7N8DF4OVS(r5)
            java.lang.String r5 = r8.HISPj7KHQ7
            int r5 = r5.length()
            float r5 = (float) r5
            float r5 = r5 * r7
            float r5 = r5 + r3
            float r3 = (float) r9
            float r3 = r3 * r4
            float r3 = r3 + r5
        L_0x025f:
            r9 = r3
            goto L_0x026e
        L_0x0261:
            r43 = r3
            r45 = r5
            r44 = r12
            java.lang.String r3 = r8.HISPj7KHQ7
            float r3 = r8.OooO0OO(r3)
            goto L_0x025f
        L_0x026e:
            java.util.HashMap r3 = r8.R7N8DF4OVS
            boolean r3 = r3.isEmpty()
            r5 = 1
            r3 = r3 ^ r5
            if (r3 == 0) goto L_0x075e
            int r3 = r2 + 1
            if (r3 < 0) goto L_0x028c
            java.util.ArrayList r5 = r1.HISPj7KHQ7
            int r12 = r5.size()
            if (r3 < r12) goto L_0x0285
            goto L_0x028c
        L_0x0285:
            java.lang.Object r3 = r5.get(r3)
            oOOO0O0O.o0ooO0OO.OoooO r3 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r3
            goto L_0x028d
        L_0x028c:
            r3 = 0
        L_0x028d:
            boolean r5 = r8.R7N8DF4OVS(r15)
            if (r5 == 0) goto L_0x02ae
            java.lang.Object r1 = r8.Wja3o2vx62(r15)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r2 = 0
            r2 = r1[r2]
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r2)
            r2 = 1
            r1 = r1[r2]
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x02ac
            r1 = 0
            throw r1
        L_0x02ac:
            r1 = 0
            throw r1
        L_0x02ae:
            boolean r5 = r8.R7N8DF4OVS(r11)
            if (r5 == 0) goto L_0x02f8
            java.lang.String r5 = "TABSETTINGS"
            boolean r5 = r8.R7N8DF4OVS(r5)
            if (r5 == 0) goto L_0x02cf
            java.util.HashMap r5 = r8.R7N8DF4OVS
            java.lang.String r12 = "TABSTOP"
            java.lang.Object r5 = r5.get(r12)
            oOOO0O0O.o0oo0ooo.OooOo00 r5 = (oOOO0O0O.o0oo0ooo.C6658OooOo00) r5
            if (r5 == 0) goto L_0x02cc
            float r5 = r5.HISPj7KHQ7
            float r5 = r5 + r6
            goto L_0x02f3
        L_0x02cc:
            r5 = r24
            goto L_0x02f3
        L_0x02cf:
            java.lang.Object r5 = r8.Wja3o2vx62(r11)
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            r12 = 0
            r23 = r5[r12]
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r23)
            r12 = 1
            r23 = r5[r12]
            java.lang.Float r23 = (java.lang.Float) r23
            float r12 = r23.floatValue()
            r23 = 3
            r5 = r5[r23]
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            float r5 = r5 + r12
            int r12 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r12 > 0) goto L_0x02f6
        L_0x02f3:
            r17 = r24
            goto L_0x02fc
        L_0x02f6:
            r12 = 0
            throw r12
        L_0x02f8:
            r17 = r23
            r5 = r24
        L_0x02fc:
            java.lang.String r12 = "BACKGROUND"
            boolean r23 = r8.R7N8DF4OVS(r12)
            if (r23 == 0) goto L_0x0391
            java.lang.Object r23 = r8.Wja3o2vx62(r12)
            java.lang.Object[] r23 = (java.lang.Object[]) r23
            r16 = 0
            r24 = r23[r16]
            if (r24 == 0) goto L_0x0391
            boolean r24 = r64.OooOo0()
            if (r24 == 0) goto L_0x0321
            com.itextpdf.text.pdf.SJowARcXwM r1 = r0.o0000oOO
            boolean r1 = OooOOo(r1)
            if (r1 == 0) goto L_0x0321
            r64.OooOOOo()
        L_0x0321:
            r64.OoooO0()
            if (r3 == 0) goto L_0x032e
            boolean r1 = r3.R7N8DF4OVS(r12)
            if (r1 == 0) goto L_0x032e
            r1 = 0
            goto L_0x0330
        L_0x032e:
            r1 = r34
        L_0x0330:
            if (r3 != 0) goto L_0x0334
            float r1 = r1 + r21
        L_0x0334:
            r12 = 0
            r16 = r23[r12]
            r12 = r16
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r12 = (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r12
            r10.OoooOO0(r12)
            r12 = 1
            r16 = r23[r12]
            r23 = r16
            float[] r23 = (float[]) r23
            r16 = 0
            r18 = r23[r16]
            r53 = r2
            float r2 = r5 - r18
            float r18 = r14 + r13
            r26 = r23[r12]
            float r18 = r18 - r26
            float r26 = r8.BsUTWEAMAI()
            float r12 = r26 + r18
            float r1 = r9 - r1
            r18 = r23[r16]
            float r1 = r1 + r18
            r18 = 2
            r26 = r23[r18]
            float r1 = r1 + r26
            float r26 = r45 - r13
            r18 = 1
            r27 = r23[r18]
            float r26 = r26 + r27
            r27 = 3
            r23 = r23[r27]
            r54 = r4
            float r4 = r26 + r23
            r10.Oooo0(r2, r12, r1, r4)
            r64.OooOOo0()
            r1 = 0
            r10.OoooOoO(r1)
            r64.Oooo0oO()
            if (r24 == 0) goto L_0x0395
            com.itextpdf.text.pdf.SJowARcXwM r1 = r0.o0000oOO
            boolean r1 = OooOOo(r1)
            if (r1 == 0) goto L_0x0395
            r1 = 1
            r10.OooO0OO(r1)
            goto L_0x0395
        L_0x0391:
            r53 = r2
            r54 = r4
        L_0x0395:
            java.lang.String r1 = "UNDERLINE"
            boolean r2 = r8.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x0452
            boolean r2 = r64.OooOo0()
            if (r2 == 0) goto L_0x03ae
            com.itextpdf.text.pdf.SJowARcXwM r12 = r0.o0000oOO
            boolean r12 = OooOOo(r12)
            if (r12 == 0) goto L_0x03ae
            r64.OooOOOo()
        L_0x03ae:
            if (r3 == 0) goto L_0x03b8
            boolean r12 = r3.R7N8DF4OVS(r1)
            if (r12 == 0) goto L_0x03b8
            r12 = 0
            goto L_0x03ba
        L_0x03b8:
            r12 = r34
        L_0x03ba:
            if (r3 != 0) goto L_0x03be
            float r12 = r12 + r21
        L_0x03be:
            java.lang.Object r1 = r8.Wja3o2vx62(r1)
            java.lang.Object[][] r1 = (java.lang.Object[][]) r1
            r55 = r6
            r4 = 0
        L_0x03c7:
            int r6 = r1.length
            if (r4 >= r6) goto L_0x043a
            r6 = r1[r4]
            r16 = 0
            r24 = r6[r16]
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r24 = (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r24
            r18 = 1
            r6 = r6[r18]
            float[] r6 = (float[]) r6
            r26 = r1
            if (r24 != 0) goto L_0x03df
            r1 = r37
            goto L_0x03e1
        L_0x03df:
            r1 = r24
        L_0x03e1:
            if (r1 == 0) goto L_0x03e6
            r10.OoooOOO(r1)
        L_0x03e6:
            r24 = r6[r16]
            r56 = r7
            oOOO0O0O.o0ooO0OO.OoooooO r7 = r8.eyd3OXAZgV
            float r7 = r7.DxDJysLV5r()
            r18 = 1
            r27 = r6[r18]
            float r7 = r7 * r27
            float r7 = r7 + r24
            r10.Ooooo0o(r7)
            r7 = 2
            r24 = r6[r7]
            oOOO0O0O.o0ooO0OO.OoooooO r7 = r8.eyd3OXAZgV
            float r7 = r7.DxDJysLV5r()
            r27 = 3
            r28 = r6[r27]
            float r7 = r7 * r28
            float r7 = r7 + r24
            r23 = 4
            r6 = r6[r23]
            int r6 = (int) r6
            if (r6 == 0) goto L_0x0416
            r10.OoooOoo(r6)
        L_0x0416:
            float r7 = r7 + r14
            r10.OooOooO(r5, r7)
            float r24 = r5 + r9
            r57 = r11
            float r11 = r24 - r12
            r10.OooOoOO(r11, r7)
            r64.o00o0O()
            if (r1 == 0) goto L_0x042b
            r64.Oooo0o()
        L_0x042b:
            if (r6 == 0) goto L_0x0431
            r1 = 0
            r10.OoooOoo(r1)
        L_0x0431:
            int r4 = r4 + 1
            r1 = r26
            r7 = r56
            r11 = r57
            goto L_0x03c7
        L_0x043a:
            r56 = r7
            r57 = r11
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.Ooooo0o(r1)
            if (r2 == 0) goto L_0x045a
            com.itextpdf.text.pdf.SJowARcXwM r2 = r0.o0000oOO
            boolean r2 = OooOOo(r2)
            if (r2 == 0) goto L_0x045a
            r2 = 1
            r10.OooO0OO(r2)
            goto L_0x045a
        L_0x0452:
            r55 = r6
            r56 = r7
            r57 = r11
            r1 = 1065353216(0x3f800000, float:1.0)
        L_0x045a:
            java.lang.String r2 = "ACTION"
            boolean r4 = r8.R7N8DF4OVS(r2)
            float r6 = r8.OooO0O0
            if (r4 == 0) goto L_0x04ff
            if (r3 == 0) goto L_0x046e
            boolean r4 = r3.R7N8DF4OVS(r2)
            if (r4 == 0) goto L_0x046e
            r4 = 0
            goto L_0x0470
        L_0x046e:
            r4 = r34
        L_0x0470:
            if (r3 != 0) goto L_0x0474
            float r4 = r4 + r21
        L_0x0474:
            boolean r6 = r8.cWbN6pumKk()
            if (r6 != 0) goto L_0x04fa
            com.itextpdf.text.pdf.SJowARcXwM r6 = r0.o0000oOO
            float r7 = r14 + r13
            float r11 = r8.BsUTWEAMAI()
            float r49 = r11 + r7
            float r7 = r5 + r9
            float r50 = r7 - r4
            float r4 = r14 + r45
            float r7 = r8.BsUTWEAMAI()
            float r51 = r7 + r4
            java.lang.Object r2 = r8.Wja3o2vx62(r2)
            r52 = r2
            com.itextpdf.text.pdf.PdfAction r52 = (com.itextpdf.text.pdf.PdfAction) r52
            r6.getClass()
            com.itextpdf.text.pdf.PdfAnnotation r2 = new com.itextpdf.text.pdf.PdfAnnotation
            r46 = r2
            r47 = r6
            r48 = r5
            r46.<init>(r47, r48, r49, r50, r51, r52)
            r11 = r63
            r12 = 2
            oOOO0O0O.o0ooO0OO.OoooOO0 r4 = r11.o0000Oo0
            com.itextpdf.awt.geom.AffineTransform r4 = r4.OooO0oo
            int r4 = r4.getType()
            if (r4 == 0) goto L_0x04ba
            oOOO0O0O.o0ooO0OO.OoooOO0 r4 = r11.o0000Oo0
            com.itextpdf.awt.geom.AffineTransform r4 = r4.OooO0oo
            r2.applyCTM(r4)
        L_0x04ba:
            r11.DxDJysLV5r(r2)
            com.itextpdf.text.pdf.SJowARcXwM r4 = r0.o0000oOO
            boolean r4 = OooOOo(r4)
            if (r4 == 0) goto L_0x0502
            oOOO0O0O.o0ooOO0O.HISPj7KHQ7 r4 = r8.OooO0o0
            if (r4 == 0) goto L_0x0502
            com.itextpdf.text.AccessibleElementId r4 = r4.getId()
            com.itextpdf.text.pdf.PdfStructureElement r4 = r0.OooO(r4)
            if (r4 == 0) goto L_0x0502
            int r6 = r0.OooOO0O(r2)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.STRUCTPARENT
            com.itextpdf.text.pdf.PdfNumber r1 = new com.itextpdf.text.pdf.PdfNumber
            r1.<init>((int) r6)
            r2.put(r7, r1)
            com.itextpdf.text.pdf.SJowARcXwM r1 = r0.o0000oOO
            int r7 = r1.o0000o0O
            com.itextpdf.text.pdf.PdfIndirectReference r1 = r1.OooOoo0(r7)
            r4.setAnnotation(r2, r1)
            com.itextpdf.text.pdf.SJowARcXwM r1 = r0.o0000oOO
            com.itextpdf.text.pdf.PdfStructureTreeRoot r1 = r1.Oooo00O()
            com.itextpdf.text.pdf.PdfIndirectReference r2 = r4.getReference()
            r1.setAnnotationMark(r6, r2)
            goto L_0x0502
        L_0x04fa:
            r8.getClass()
            r1 = 0
            throw r1
        L_0x04ff:
            r11 = r63
            r12 = 2
        L_0x0502:
            java.lang.String r1 = "REMOTEGOTO"
            boolean r2 = r8.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x05b5
            if (r3 == 0) goto L_0x0514
            boolean r2 = r3.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x0514
            r2 = 0
            goto L_0x0516
        L_0x0514:
            r2 = r34
        L_0x0516:
            if (r3 != 0) goto L_0x051a
            float r2 = r2 + r21
        L_0x051a:
            java.lang.Object r1 = r8.Wja3o2vx62(r1)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r4 = 0
            r6 = r1[r4]
            java.lang.String r6 = (java.lang.String) r6
            r4 = 1
            r1 = r1[r4]
            boolean r4 = r1 instanceof java.lang.String
            if (r4 == 0) goto L_0x0563
            java.lang.String r1 = (java.lang.String) r1
            float r4 = r14 + r13
            float r7 = r8.BsUTWEAMAI()
            float r49 = r7 + r4
            float r4 = r5 + r9
            float r50 = r4 - r2
            float r2 = r14 + r45
            float r4 = r8.BsUTWEAMAI()
            float r51 = r4 + r2
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r2 = r0.o000OOo0
            com.itextpdf.text.pdf.SJowARcXwM r4 = r0.o0000oOO
            com.itextpdf.text.pdf.PdfAction r7 = new com.itextpdf.text.pdf.PdfAction
            r7.<init>((java.lang.String) r6, (java.lang.String) r1)
            r4.getClass()
            com.itextpdf.text.pdf.PdfAnnotation r1 = new com.itextpdf.text.pdf.PdfAnnotation
            r46 = r1
            r47 = r4
            r48 = r5
            r52 = r7
            r46.<init>(r47, r48, r49, r50, r51, r52)
            java.lang.Object r2 = r2.o0000OOO
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
            goto L_0x05b5
        L_0x0563:
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            float r4 = r14 + r13
            float r7 = r8.BsUTWEAMAI()
            float r49 = r7 + r4
            float r4 = r5 + r9
            float r50 = r4 - r2
            float r2 = r14 + r45
            float r4 = r8.BsUTWEAMAI()
            float r51 = r4 + r2
            com.itextpdf.text.pdf.SJowARcXwM r2 = r0.o0000oOO
            com.itextpdf.text.pdf.PdfAction r4 = new com.itextpdf.text.pdf.PdfAction
            r4.<init>((java.lang.String) r6, (int) r1)
            r2.getClass()
            com.itextpdf.text.pdf.PdfAnnotation r1 = new com.itextpdf.text.pdf.PdfAnnotation
            r46 = r1
            r47 = r2
            r48 = r5
            r52 = r4
            r46.<init>(r47, r48, r49, r50, r51, r52)
            r2 = 0
            r0.pageEmpty = r2
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r2 = r0.o000OOo0
            r2.getClass()
            boolean r4 = r1.isForm()
            if (r4 == 0) goto L_0x05ae
            com.itextpdf.text.pdf.PdfFormField r1 = (com.itextpdf.text.pdf.PdfFormField) r1
            com.itextpdf.text.pdf.PdfFormField r4 = r1.getParent()
            if (r4 != 0) goto L_0x05b5
            r2.cWbN6pumKk(r1)
            goto L_0x05b5
        L_0x05ae:
            java.lang.Object r2 = r2.o0000OOO
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
        L_0x05b5:
            java.lang.String r1 = "LOCALGOTO"
            boolean r2 = r8.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x0623
            if (r3 == 0) goto L_0x05c7
            boolean r2 = r3.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x05c7
            r2 = 0
            goto L_0x05c9
        L_0x05c7:
            r2 = r34
        L_0x05c9:
            if (r3 != 0) goto L_0x05cd
            float r2 = r2 + r21
        L_0x05cd:
            java.lang.Object r1 = r8.Wja3o2vx62(r1)
            java.lang.String r1 = (java.lang.String) r1
            float r4 = r5 + r9
            float r27 = r4 - r2
            float r28 = r14 + r40
            java.util.TreeMap r2 = r0.o0OoO0o
            java.lang.Object r4 = r2.get(r1)
            oOOO0O0O.o0ooO0OO.OoooOoo r4 = (oOOO0O0O.o0ooO0OO.C6745OoooOoo) r4
            if (r4 != 0) goto L_0x05e8
            oOOO0O0O.o0ooO0OO.OoooOoo r4 = new oOOO0O0O.o0ooO0OO.OoooOoo
            r4.<init>()
        L_0x05e8:
            com.itextpdf.text.pdf.PdfAction r6 = r4.HISPj7KHQ7
            if (r6 != 0) goto L_0x0606
            com.itextpdf.text.pdf.PdfIndirectReference r6 = r4.Wja3o2vx62
            if (r6 != 0) goto L_0x05fa
            com.itextpdf.text.pdf.SJowARcXwM r6 = r0.o0000oOO
            oOOO0O0O.o0ooO0OO.o00000oO r6 = r6.o0000Oo
            com.itextpdf.text.pdf.PdfIndirectReference r6 = r6.BsUTWEAMAI()
            r4.Wja3o2vx62 = r6
        L_0x05fa:
            com.itextpdf.text.pdf.PdfAction r6 = new com.itextpdf.text.pdf.PdfAction
            com.itextpdf.text.pdf.PdfIndirectReference r7 = r4.Wja3o2vx62
            r6.<init>((com.itextpdf.text.pdf.PdfIndirectReference) r7)
            r4.HISPj7KHQ7 = r6
            r2.put(r1, r4)
        L_0x0606:
            r29 = r6
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r1 = r0.o000OOo0
            com.itextpdf.text.pdf.SJowARcXwM r2 = r0.o0000oOO
            r2.getClass()
            com.itextpdf.text.pdf.PdfAnnotation r4 = new com.itextpdf.text.pdf.PdfAnnotation
            r23 = r4
            r24 = r2
            r25 = r5
            r26 = r14
            r23.<init>(r24, r25, r26, r27, r28, r29)
            java.lang.Object r1 = r1.o0000OOO
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r4)
        L_0x0623:
            java.lang.String r1 = "LOCALDESTINATION"
            boolean r2 = r8.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x0664
            java.lang.Object r1 = r8.Wja3o2vx62(r1)
            java.lang.String r1 = (java.lang.String) r1
            com.itextpdf.text.pdf.PdfDestination r2 = new com.itextpdf.text.pdf.PdfDestination
            float r4 = r14 + r40
            r6 = 0
            r7 = 0
            r2.<init>(r6, r5, r4, r7)
            java.util.TreeMap r4 = r0.o0OoO0o
            java.lang.Object r6 = r4.get(r1)
            oOOO0O0O.o0ooO0OO.OoooOoo r6 = (oOOO0O0O.o0ooO0OO.C6745OoooOoo) r6
            if (r6 != 0) goto L_0x0649
            oOOO0O0O.o0ooO0OO.OoooOoo r6 = new oOOO0O0O.o0ooO0OO.OoooOoo
            r6.<init>()
        L_0x0649:
            com.itextpdf.text.pdf.PdfDestination r7 = r6.eyd3OXAZgV
            if (r7 == 0) goto L_0x064e
            goto L_0x0664
        L_0x064e:
            r6.eyd3OXAZgV = r2
            r4.put(r1, r6)
            boolean r1 = r2.hasPage()
            if (r1 != 0) goto L_0x0664
            com.itextpdf.text.pdf.SJowARcXwM r1 = r0.o0000oOO
            int r4 = r1.o0000o0O
            com.itextpdf.text.pdf.PdfIndirectReference r1 = r1.OooOoo0(r4)
            r2.addPage(r1)
        L_0x0664:
            java.lang.String r1 = "GENERICTAG"
            boolean r2 = r8.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x0677
            if (r3 == 0) goto L_0x0672
            boolean r1 = r3.R7N8DF4OVS(r1)
        L_0x0672:
            com.itextpdf.text.pdf.SJowARcXwM r1 = r0.o0000oOO
            r1.getClass()
        L_0x0677:
            java.lang.String r1 = "PDFANNOTATION"
            boolean r2 = r8.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x06bd
            if (r3 == 0) goto L_0x0689
            boolean r2 = r3.R7N8DF4OVS(r1)
            if (r2 == 0) goto L_0x0689
            r2 = 0
            goto L_0x068b
        L_0x0689:
            r2 = r34
        L_0x068b:
            if (r3 != 0) goto L_0x068f
            float r2 = r2 + r21
        L_0x068f:
            java.lang.Object r1 = r8.Wja3o2vx62(r1)
            com.itextpdf.text.pdf.PdfAnnotation r1 = (com.itextpdf.text.pdf.PdfAnnotation) r1
            com.itextpdf.text.pdf.PdfAnnotation r1 = com.itextpdf.text.pdf.PdfFormField.shallowDuplicate(r1)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.RECT
            com.itextpdf.text.pdf.PdfRectangle r4 = new com.itextpdf.text.pdf.PdfRectangle
            float r13 = r13 + r14
            float r6 = r5 + r9
            float r6 = r6 - r2
            float r2 = r14 + r45
            r4.<init>(r5, r13, r6, r2)
            r1.put(r3, r4)
            oOOO0O0O.o0ooO0OO.OoooOO0 r2 = r11.o0000Oo0
            com.itextpdf.awt.geom.AffineTransform r2 = r2.OooO0oo
            int r2 = r2.getType()
            if (r2 == 0) goto L_0x06ba
            oOOO0O0O.o0ooO0OO.OoooOO0 r2 = r11.o0000Oo0
            com.itextpdf.awt.geom.AffineTransform r2 = r2.OooO0oo
            r1.applyCTM(r2)
        L_0x06ba:
            r11.DxDJysLV5r(r1)
        L_0x06bd:
            r1 = r39
            java.lang.Object r2 = r8.Wja3o2vx62(r1)
            float[] r2 = (float[]) r2
            r13 = r38
            java.lang.Object r3 = r8.Wja3o2vx62(r13)
            java.lang.Float r3 = (java.lang.Float) r3
            if (r2 != 0) goto L_0x06e6
            if (r3 == 0) goto L_0x06d2
            goto L_0x06e6
        L_0x06d2:
            r24 = r5
            r0 = r8
            r10 = r22
            r12 = r33
            r26 = r43
            r25 = r53
            r58 = r54
            r22 = r55
            r59 = r56
            r8 = 1065353216(0x3f800000, float:1.0)
            goto L_0x071f
        L_0x06e6:
            if (r2 == 0) goto L_0x06f1
            r4 = 0
            r6 = r2[r4]
            r4 = 1
            r2 = r2[r4]
            r4 = r6
            r6 = r2
            goto L_0x06f3
        L_0x06f1:
            r4 = 0
            r6 = 0
        L_0x06f3:
            if (r3 == 0) goto L_0x06fc
            float r2 = r3.floatValue()
            r23 = r2
            goto L_0x06fe
        L_0x06fc:
            r23 = 1065353216(0x3f800000, float:1.0)
        L_0x06fe:
            r7 = 1065353216(0x3f800000, float:1.0)
            r25 = r53
            r2 = r63
            r26 = r43
            r3 = r23
            r58 = r54
            r24 = r5
            r12 = r33
            r5 = r6
            r10 = r22
            r22 = r55
            r6 = r7
            r59 = r56
            r7 = r24
            r0 = r8
            r8 = r14
            r2.Oooooo0(r3, r4, r5, r6, r7, r8)
            r8 = r23
        L_0x071f:
            if (r44 != 0) goto L_0x074c
            r2 = r42
            boolean r3 = r0.R7N8DF4OVS(r2)
            if (r3 == 0) goto L_0x0736
            java.lang.Object r3 = r0.Wja3o2vx62(r2)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r11.Ooooooo(r3)
        L_0x0736:
            r3 = r41
            boolean r4 = r0.R7N8DF4OVS(r3)
            if (r4 == 0) goto L_0x0750
            java.lang.Object r4 = r0.Wja3o2vx62(r3)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            r11.OoooO0O(r4)
            goto L_0x0750
        L_0x074c:
            r3 = r41
            r2 = r42
        L_0x0750:
            boolean r4 = r0.cWbN6pumKk()
            if (r4 != 0) goto L_0x0759
            r23 = r17
            goto L_0x077b
        L_0x0759:
            r0.getClass()
            r0 = 0
            throw r0
        L_0x075e:
            r25 = r2
            r58 = r4
            r59 = r7
            r0 = r8
            r57 = r11
            r10 = r22
            r12 = r33
            r13 = r38
            r1 = r39
            r3 = r41
            r2 = r42
            r26 = r43
            r11 = r63
            r22 = r6
            r8 = 1065353216(0x3f800000, float:1.0)
        L_0x077b:
            float r24 = r24 + r9
            int r4 = r25 + 1
            r25 = r4
            r4 = r24
            goto L_0x07a5
        L_0x0784:
            r25 = r2
            r26 = r3
            r58 = r4
            r59 = r7
            r0 = r8
            r57 = r11
            r44 = r12
            r10 = r22
            r12 = r33
            r13 = r38
            r1 = r39
            r3 = r41
            r2 = r42
            r11 = r63
            r22 = r6
            r4 = r24
            r8 = 1065353216(0x3f800000, float:1.0)
        L_0x07a5:
            boolean r5 = r0.cWbN6pumKk()
            if (r5 != 0) goto L_0x07c1
            oOOO0O0O.o0ooO0OO.OoooooO r5 = r0.eyd3OXAZgV
            int r5 = r5.compareTo(r12)
            if (r5 == 0) goto L_0x07c1
            oOOO0O0O.o0ooO0OO.OoooooO r5 = r0.eyd3OXAZgV
            com.itextpdf.text.pdf.HISPj7KHQ7 r6 = r5.eyd3OXAZgV()
            float r7 = r5.DxDJysLV5r()
            r11.OoooOOo(r6, r7)
            goto L_0x07c2
        L_0x07c1:
            r5 = r12
        L_0x07c2:
            java.lang.String r6 = "TEXTRENDERMODE"
            java.lang.Object r6 = r0.Wja3o2vx62(r6)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            java.lang.String r7 = "SUBSUPSCRIPT"
            java.lang.Object r7 = r0.Wja3o2vx62(r7)
            java.lang.Float r7 = (java.lang.Float) r7
            if (r6 == 0) goto L_0x0811
            r9 = 0
            r12 = r6[r9]
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r9 = r12.intValue()
            r12 = 3
            r9 = r9 & r12
            if (r9 == 0) goto L_0x07e4
            r11.Oooooo(r9)
        L_0x07e4:
            r12 = 1
            if (r9 == r12) goto L_0x07f0
            r12 = 2
            if (r9 != r12) goto L_0x07ec
            r12 = 1
            goto L_0x07f0
        L_0x07ec:
            r6 = 0
        L_0x07ed:
            r12 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0814
        L_0x07f0:
            r17 = r6[r12]
            java.lang.Float r17 = (java.lang.Float) r17
            float r12 = r17.floatValue()
            r17 = 1065353216(0x3f800000, float:1.0)
            int r24 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r24 == 0) goto L_0x0801
            r11.Ooooo0o(r12)
        L_0x0801:
            r17 = 2
            r6 = r6[r17]
            oOOO0O0O.o0oo0ooo.HISPj7KHQ7 r6 = (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r6
            if (r6 != 0) goto L_0x080b
            r6 = r37
        L_0x080b:
            if (r6 == 0) goto L_0x0814
            r11.OoooOOO(r6)
            goto L_0x0814
        L_0x0811:
            r6 = 0
            r9 = 0
            goto L_0x07ed
        L_0x0814:
            if (r7 == 0) goto L_0x081b
            float r7 = r7.floatValue()
            goto L_0x081c
        L_0x081b:
            r7 = 0
        L_0x081c:
            r17 = r5
            r5 = r37
            if (r37 == 0) goto L_0x0825
            r11.OoooOO0(r5)
        L_0x0825:
            r20 = 0
            int r24 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r24 == 0) goto L_0x082e
            r11.OoooooO(r7)
        L_0x082e:
            boolean r7 = r0.cWbN6pumKk()
            if (r7 == 0) goto L_0x0848
            r42 = r2
            r41 = r3
            r27 = r4
            r28 = r10
            r29 = r14
            r2 = r58
            r15 = r59
            r14 = 32
            r32 = 1
            goto L_0x097f
        L_0x0848:
            boolean r7 = r0.R7N8DF4OVS(r15)
            if (r7 == 0) goto L_0x085f
            java.lang.Object r7 = r0.Wja3o2vx62(r15)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            r15 = 1
            r7 = r7[r15]
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r7 = r7 ^ r15
            goto L_0x0860
        L_0x085f:
            r7 = 0
        L_0x0860:
            r15 = 1148846080(0x447a0000, float:1000.0)
            if (r7 == 0) goto L_0x087c
            oOOO0O0O.o0ooO0OO.o00000o0 r7 = new oOOO0O0O.o0ooO0OO.o00000o0
            r7.<init>()
            r42 = r2
            float r2 = -r10
            float r2 = r2 * r15
            oOOO0O0O.o0ooO0OO.OoooooO r15 = r0.eyd3OXAZgV
            float r15 = r15.DxDJysLV5r()
            float r2 = r2 / r15
            float r2 = r2 / r8
            r7.HISPj7KHQ7(r2)
            r11.ooOO(r7)
            goto L_0x08a0
        L_0x087c:
            r42 = r2
            r2 = r57
            boolean r2 = r0.R7N8DF4OVS(r2)
            if (r2 == 0) goto L_0x08b0
            int r2 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x08b0
            oOOO0O0O.o0ooO0OO.o00000o0 r2 = new oOOO0O0O.o0ooO0OO.o00000o0
            r2.<init>()
            float r7 = r23 - r4
            float r7 = r7 * r15
            oOOO0O0O.o0ooO0OO.OoooooO r15 = r0.eyd3OXAZgV
            float r15 = r15.DxDJysLV5r()
            float r7 = r7 / r15
            float r7 = r7 / r8
            r2.HISPj7KHQ7(r7)
            r11.ooOO(r2)
        L_0x08a0:
            r41 = r3
            r27 = r4
            r28 = r10
            r29 = r14
            r2 = r58
            r15 = r59
        L_0x08ac:
            r14 = 32
            goto L_0x097f
        L_0x08b0:
            if (r44 == 0) goto L_0x095d
            if (r36 <= 0) goto L_0x095d
            java.lang.String r2 = r0.Wja3o2vx62
            java.lang.String r7 = "UnicodeBigUnmarked"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L_0x08d9
            r7 = r35
            boolean r2 = r2.equals(r7)
            if (r2 == 0) goto L_0x08c7
            goto L_0x08db
        L_0x08c7:
            r41 = r3
            r27 = r4
            r35 = r7
        L_0x08cd:
            r28 = r10
            r29 = r14
            r2 = r58
            r15 = r59
            r14 = 32
            goto L_0x0963
        L_0x08d9:
            r7 = r35
        L_0x08db:
            int r2 = (r8 > r31 ? 1 : (r8 == r31 ? 0 : -1))
            if (r2 == 0) goto L_0x08f8
            r2 = r58
            float r15 = r2 / r8
            r11.Ooooooo(r15)
            r15 = r59
            float r28 = r15 / r8
            r35 = r7
            oOOO0O0O.o0ooO0OO.OoooOO0 r7 = r11.o0000Oo0
            float r7 = r7.OooO0OO
            float r7 = r28 + r7
            r11.OoooO0O(r7)
            r31 = r8
            goto L_0x08fe
        L_0x08f8:
            r35 = r7
            r2 = r58
            r15 = r59
        L_0x08fe:
            java.lang.String r7 = r0.HISPj7KHQ7
            r41 = r3
            r28 = r10
            r10 = 32
            int r3 = r7.indexOf(r10)
            if (r3 >= 0) goto L_0x0914
            r11.o0OoOo0(r7)
            r27 = r4
            r29 = r14
            goto L_0x08ac
        L_0x0914:
            float r10 = -r2
            r27 = 1148846080(0x447a0000, float:1000.0)
            float r10 = r10 * r27
            r27 = r4
            oOOO0O0O.o0ooO0OO.OoooooO r4 = r0.eyd3OXAZgV
            float r4 = r4.DxDJysLV5r()
            float r10 = r10 / r4
            float r10 = r10 / r8
            oOOO0O0O.o0ooO0OO.o00000o0 r4 = new oOOO0O0O.o0ooO0OO.o00000o0
            r29 = r14
            r8 = 0
            java.lang.String r14 = r7.substring(r8, r3)
            r4.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r4.HISPj7KHQ7 = r8
            r4.Wja3o2vx62(r14)
        L_0x0939:
            int r8 = r3 + 1
            r14 = 32
            int r8 = r7.indexOf(r14, r8)
            if (r8 < 0) goto L_0x094f
            r4.HISPj7KHQ7(r10)
            java.lang.String r3 = r7.substring(r3, r8)
            r4.Wja3o2vx62(r3)
            r3 = r8
            goto L_0x0939
        L_0x094f:
            r4.HISPj7KHQ7(r10)
            java.lang.String r3 = r7.substring(r3)
            r4.Wja3o2vx62(r3)
            r11.ooOO(r4)
            goto L_0x097f
        L_0x095d:
            r41 = r3
            r27 = r4
            goto L_0x08cd
        L_0x0963:
            if (r44 == 0) goto L_0x097a
            int r3 = (r8 > r31 ? 1 : (r8 == r31 ? 0 : -1))
            if (r3 == 0) goto L_0x097a
            float r4 = r2 / r8
            r11.Ooooooo(r4)
            float r7 = r15 / r8
            oOOO0O0O.o0ooO0OO.OoooOO0 r3 = r11.o0000Oo0
            float r3 = r3.OooO0OO
            float r7 = r7 + r3
            r11.OoooO0O(r7)
            r31 = r8
        L_0x097a:
            java.lang.String r3 = r0.HISPj7KHQ7
            r11.o0OoOo0(r3)
        L_0x097f:
            if (r24 == 0) goto L_0x0985
            r3 = 0
            r11.OoooooO(r3)
        L_0x0985:
            if (r5 == 0) goto L_0x098a
            r63.Oooo0o0()
        L_0x098a:
            if (r9 == 0) goto L_0x0990
            r3 = 0
            r11.Oooooo(r3)
        L_0x0990:
            if (r6 == 0) goto L_0x0995
            r63.Oooo0o()
        L_0x0995:
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x099e
            r11.Ooooo0o(r3)
        L_0x099e:
            boolean r1 = r0.R7N8DF4OVS(r1)
            if (r1 != 0) goto L_0x09aa
            boolean r1 = r0.R7N8DF4OVS(r13)
            if (r1 == 0) goto L_0x09af
        L_0x09aa:
            r4 = r27
            r1 = r29
            goto L_0x09b4
        L_0x09af:
            r4 = r27
            r1 = r29
            goto L_0x09b9
        L_0x09b4:
            r11.OooooOo(r4, r1)
            r32 = 1
        L_0x09b9:
            if (r44 != 0) goto L_0x09d1
            r5 = r41
            boolean r5 = r0.R7N8DF4OVS(r5)
            if (r5 == 0) goto L_0x09c6
            r11.OoooO0O(r15)
        L_0x09c6:
            r5 = r42
            boolean r5 = r0.R7N8DF4OVS(r5)
            if (r5 == 0) goto L_0x09d1
            r11.Ooooooo(r2)
        L_0x09d1:
            r5 = r3
            r3 = r61
            com.itextpdf.text.pdf.SJowARcXwM r6 = r3.o0000oOO
            boolean r6 = OooOOo(r6)
            if (r6 == 0) goto L_0x09e3
            oOOO0O0O.o0ooOO0O.HISPj7KHQ7 r0 = r0.OooO0o0
            if (r0 == 0) goto L_0x09e3
            r11.OooO0oO(r0)
        L_0x09e3:
            r10 = r64
            r14 = r1
            r0 = r3
            r24 = r4
            r8 = r5
            r9 = r11
            r7 = r15
            r5 = r17
            r6 = r22
            r3 = r26
            r22 = r28
            r15 = r34
            r11 = r35
            r13 = r36
            r12 = r44
            r1 = r62
            r4 = r2
            r2 = r25
            goto L_0x018f
        L_0x0a03:
            r3 = r0
            r22 = r6
            r11 = r9
            r44 = r12
            r34 = r15
            r12 = r5
            if (r44 == 0) goto L_0x0a1d
            r0 = 0
            r11.Ooooooo(r0)
            r11.OoooO0O(r0)
            boolean r0 = r62.cWbN6pumKk()
            if (r0 == 0) goto L_0x0a1d
            r7 = 0
            goto L_0x0a1f
        L_0x0a1d:
            r7 = r34
        L_0x0a1f:
            if (r32 == 0) goto L_0x0a2b
            oOOO0O0O.o0ooO0OO.OoooOO0 r0 = r11.o0000Oo0
            float r0 = r0.DxDJysLV5r
            float r6 = r22 - r0
            r0 = 0
            r11.OooOoo0(r6, r0)
        L_0x0a2b:
            r0 = 0
            r65[r0] = r12
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r7)
            r1 = 1
            r65[r1] = r0
            return r19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.R7N8DF4OVS.OooOoO(oOOO0O0O.o0ooO0OO.ooOO, oOOO0O0O.o0ooO0OO.o000oOoO, oOOO0O0O.o0ooO0OO.o000oOoO, java.lang.Object[], float):float");
    }

    public final void OyIbF7L6XB(float f, float f2, C6659OyIbF7L6XB oyIbF7L6XB, boolean z) {
        float f3;
        if (f != 0.0f && !this.pageEmpty) {
            if (z) {
                f3 = f;
            } else {
                f3 = this.o000O0Oo.BsUTWEAMAI;
                float f4 = this.o000O000;
                if (f3 != f4) {
                    f3 += f4;
                }
            }
            if (this.o000O0o + f3 > OooOOOO() - OooOO0o()) {
                HISPj7KHQ7();
                return;
            }
            this.o000O000 = f;
            OooO0O0();
            if (oyIbF7L6XB.OooO0OO() || oyIbF7L6XB.OooO0O0()) {
                C6659OyIbF7L6XB oyIbF7L6XB2 = new C6659OyIbF7L6XB(oyIbF7L6XB);
                oyIbF7L6XB2.OooO0Oo(oyIbF7L6XB2.OyIbF7L6XB() & -13);
                oyIbF7L6XB = oyIbF7L6XB2;
            }
            C6662Wja3o2vx62 wja3o2vx62 = new C6662Wja3o2vx62(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, oyIbF7L6XB);
            if (z && this.pageEmpty) {
                wja3o2vx62 = new C6662Wja3o2vx62("", oyIbF7L6XB);
            }
            wja3o2vx62.process(this);
            OooO0O0();
            this.o000O000 = f2;
        }
    }

    public final void R7N8DF4OVS(C6641OooO0OO oooO0OO) {
        if (!Float.isNaN(oooO0OO.o000O0o)) {
            this.o000.BsUTWEAMAI(oooO0OO);
            this.pageEmpty = false;
            return;
        }
        if (this.o000O0o != 0.0f) {
            oooO0OO.getClass();
            if ((OooOOOO() - this.o000O0o) - 0.0f < OooOO0o()) {
                return;
            }
        }
        this.pageEmpty = false;
        float f = this.o000O000 / 2.0f;
        oooO0OO.getClass();
        float OooOOOO = ((OooOOOO() - this.o000O0o) - 0.0f) - f;
        float[] OooOO0O = oooO0OO.OooOO0O(1.0f);
        float OooOOO0 = OooOOO0() - OooOO0O[4];
        if (!Float.isNaN(oooO0OO.o000OoO)) {
            OooOOO0 = oooO0OO.o000OoO;
        }
        float f2 = OooOOO0 + 0.0f;
        this.o000.cWbN6pumKk(oooO0OO, OooOO0O[0], OooOO0O[1], OooOO0O[2], OooOO0O[3], f2, OooOOOO - OooOO0O[5]);
        float f3 = this.o000O0o;
        oooO0OO.getClass();
        this.o000O0o = 0.0f + f + f3;
        OooO0o();
        o000oOoO o000oooo = this.o0000ooO;
        oooO0OO.getClass();
        o000oooo.OooOoo0(0.0f, -(0.0f + f));
        OooOOoo();
    }

    public final void SJowARcXwM(C6771o0ooOO0 o0oooo0) {
        C6706OooOOO oooOOO = new C6706OooOOO(OooOOo(this.o0000oOO) ? this.o0000ooO : this.o0000oOO.OooOo());
        oooOOO.OooO0oO(o0oooo0.o0000o);
        if (o0oooo0.OooO0o()) {
            if (!o0oooo0.OooOOOO()) {
                o0oooo0.OooOoo(((OooOOO() - OooOOO0()) * o0oooo0.o0000o0o) / 100.0f);
            }
            OooO0Oo();
            if ((o0oooo0.OooOOOo() ? o0oooo0.o0000OO - o0oooo0.OooO0Oo() : o0oooo0.o0000OO) + (this.o000O0o > 0.0f ? o0oooo0.o0000oO0 : 0.0f) > ((OooOOOO() - this.o000O0o) - OooOO0o()) - 0.0f && this.o000O0o > 0.0f) {
                HISPj7KHQ7();
                if (OooOOo(this.o0000oOO)) {
                    oooOOO.OooO0Oo(this.o0000ooO);
                }
            }
        }
        if (this.o000O0o == 0.0f) {
            oooOOO.OooO0OO();
        }
        oooOOO.HISPj7KHQ7(o0oooo0);
        boolean OooOOO = o0oooo0.OooOOO();
        o0oooo0.OooOo0o(true);
        int i = 0;
        while (true) {
            oooOOO.OooO0oo(OooOOO0(), OooOO0o(), OooOOO(), OooOOOO() - this.o000O0o);
            if ((oooOOO.OyIbF7L6XB(false) & 1) != 0) {
                if (OooOOo(this.o0000oOO)) {
                    this.o0000ooO.OooooOo(OooOOO0(), oooOOO.OooO00o);
                } else {
                    this.o0000ooO.OooOoo0(0.0f, (oooOOO.OooO00o - OooOOOO()) + this.o000O0o);
                }
                this.o000O0o = OooOOOO() - oooOOO.OooO00o;
                o0oooo0.OooOo0o(OooOOO);
                return;
            }
            i = OooOOOO() - this.o000O0o == oooOOO.OooO00o ? i + 1 : 0;
            if (i != 3) {
                this.o000O0o = OooOOOO() - oooOOO.OooO00o;
                HISPj7KHQ7();
                o0oooo0.OooOoOO();
                if (OooOOo(this.o0000oOO)) {
                    oooOOO.OooO0Oo(this.o0000ooO);
                }
            } else {
                throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("infinite.table.loop", new Object[0]));
            }
        }
    }

    public final void Wja3o2vx62(C6650OooOOO oooOOO) {
        this.o000Oo00 = new C6650OooOOO(oooOOO);
    }

    public final void cWbN6pumKk() {
        if (this.floatingElements == null) {
            this.floatingElements = new ArrayList<>();
        }
        this.floatingElements.add((Object) null);
    }

    public final void close() {
        int size;
        if (!this.o0000OOO) {
            try {
                if (OooOOo(this.o0000oOO)) {
                    OooO0o0();
                    OooO0o();
                    this.o0000oOO.OooOOoo();
                    this.o0000oOO.OooOo00();
                    if (OooOOo0() && (size = this.o0000oOO.o0000o0.size()) > 0) {
                        SJowARcXwM sJowARcXwM = this.o0000oOO;
                        if (sJowARcXwM.o0000o0O == size) {
                            sJowARcXwM.o0000o0.remove(size - 1);
                        }
                    }
                } else {
                    this.o0000oOO.OooOOoo();
                }
                OooO0OO();
                if (OooOOo(this.o0000oOO)) {
                    this.o0000oOO.OooOo().OooO0oO(this);
                }
                if (!(!((ArrayList) this.o000OOo0.o0000OOO).isEmpty())) {
                    this.o0000oOO.getClass();
                    super.close();
                    this.o0000oOO.OooO0OO(this.o0OoO0o);
                    if (this.o000O0oo.getKids().size() != 0) {
                        OooOoO0(this.o000O0oo);
                    }
                    if (this.o000O0oo.getKids().size() != 0) {
                        OooOo00(this.o000O0oo);
                        SJowARcXwM sJowARcXwM2 = this.o0000oOO;
                        PdfOutline pdfOutline = this.o000O0oo;
                        sJowARcXwM2.OooOO0(pdfOutline, pdfOutline.indirectReference());
                    }
                    this.o0000oOO.close();
                    return;
                }
                throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("not.all.annotations.could.be.added.to.the.document.the.document.doesn.t.have.enough.pages", new Object[0]));
            } catch (Exception e) {
                throw ExceptionConverter.convertException(e);
            }
        }
    }

    public final boolean eyd3OXAZgV(float f, float f2, float f3, float f4) {
        SJowARcXwM sJowARcXwM = this.o0000oOO;
        if (sJowARcXwM != null) {
            sJowARcXwM.getClass();
        }
        this.o000Oo0 = f;
        this.o000O00 = f2;
        this.o000O00O = f3;
        this.o000O0 = f4;
        return true;
    }

    public final void open() {
        if (!this.o0000OO) {
            super.open();
            this.o0000oOO.open();
            PdfOutline pdfOutline = new PdfOutline(this.o0000oOO);
            this.o000O0oo = pdfOutline;
            this.o000O = pdfOutline;
        }
        try {
            if (OooOOo(this.o0000oOO)) {
                this.o0000oOo = true;
            }
            OooOOOo();
        } catch (DocumentException e) {
            throw new ExceptionConverter(e);
        }
    }
}
