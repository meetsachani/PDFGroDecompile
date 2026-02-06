package com.itextpdf.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6651OooOOO0;
import oOOO0O0O.o0oo0ooo.C6655OooOOo0;
import oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0oo0ooo.C6663cWbN6pumKk;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6722OooOoo0;

public class Phrase extends ArrayList<C6660R7N8DF4OVS> implements C6660R7N8DF4OVS {
    private static final long serialVersionUID = 2643594602455068231L;
    protected C6659OyIbF7L6XB font;
    protected C6722OooOoo0 hyphenation;
    protected float leading;
    protected float multipliedLeading;
    protected C6655OooOOo0 tabSettings;

    public Phrase() {
        this(16.0f);
    }

    public static final Phrase getInstance(String str) {
        return getInstance(16, str, new C6659OyIbF7L6XB());
    }

    public boolean addAll(Collection<? extends C6660R7N8DF4OVS> collection) {
        for (C6660R7N8DF4OVS add : collection) {
            add(add);
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004d A[Catch:{ ClassCastException -> 0x009f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean addChunk(oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62 r8) {
        /*
            r7 = this;
            java.lang.String r0 = ""
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r1 = r8.o0000OO
            java.lang.String r2 = r8.Wja3o2vx62()
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r3 = r7.font
            if (r3 == 0) goto L_0x001a
            boolean r3 = r3.OooO00o()
            if (r3 != 0) goto L_0x001a
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r1 = r7.font
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r3 = r8.o0000OO
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r1 = r1.Wja3o2vx62(r3)
        L_0x001a:
            int r3 = r7.size()
            if (r3 <= 0) goto L_0x009f
            java.util.HashMap r3 = r8.o0000OOO
            if (r3 == 0) goto L_0x002c
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x002c
            goto L_0x009f
        L_0x002c:
            int r3 = r7.size()     // Catch:{ ClassCastException -> 0x009f }
            r4 = 1
            int r3 = r3 - r4
            java.lang.Object r3 = r7.get(r3)     // Catch:{ ClassCastException -> 0x009f }
            oOOO0O0O.o0oo0ooo.Wja3o2vx62 r3 = (oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62) r3     // Catch:{ ClassCastException -> 0x009f }
            com.itextpdf.text.pdf.PdfName r5 = r3.getRole()     // Catch:{ ClassCastException -> 0x009f }
            com.itextpdf.text.pdf.PdfName r6 = r8.getRole()     // Catch:{ ClassCastException -> 0x009f }
            if (r5 == 0) goto L_0x004a
            if (r6 != 0) goto L_0x0045
            goto L_0x004a
        L_0x0045:
            boolean r5 = r5.equals(r6)     // Catch:{ ClassCastException -> 0x009f }
            goto L_0x004b
        L_0x004a:
            r5 = r4
        L_0x004b:
            if (r5 == 0) goto L_0x009f
            java.util.HashMap r5 = r3.o0000OOO     // Catch:{ ClassCastException -> 0x009f }
            r6 = 0
            if (r5 == 0) goto L_0x005a
            boolean r5 = r5.isEmpty()     // Catch:{ ClassCastException -> 0x009f }
            if (r5 != 0) goto L_0x005a
            r5 = r4
            goto L_0x005b
        L_0x005a:
            r5 = r6
        L_0x005b:
            if (r5 != 0) goto L_0x009f
            java.util.HashMap r5 = r8.o0000Oo0     // Catch:{ ClassCastException -> 0x009f }
            if (r5 == 0) goto L_0x0069
            boolean r5 = r5.isEmpty()     // Catch:{ ClassCastException -> 0x009f }
            if (r5 != 0) goto L_0x0069
            r5 = r4
            goto L_0x006a
        L_0x0069:
            r5 = r6
        L_0x006a:
            if (r5 != 0) goto L_0x009f
            java.util.HashMap r5 = r3.o0000Oo0     // Catch:{ ClassCastException -> 0x009f }
            if (r5 == 0) goto L_0x0077
            boolean r5 = r5.isEmpty()     // Catch:{ ClassCastException -> 0x009f }
            if (r5 != 0) goto L_0x0077
            r6 = r4
        L_0x0077:
            if (r6 != 0) goto L_0x009f
            if (r1 == 0) goto L_0x0083
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r5 = r3.o0000OO     // Catch:{ ClassCastException -> 0x009f }
            int r5 = r1.compareTo(r5)     // Catch:{ ClassCastException -> 0x009f }
            if (r5 != 0) goto L_0x009f
        L_0x0083:
            java.lang.String r5 = r3.Wja3o2vx62()     // Catch:{ ClassCastException -> 0x009f }
            java.lang.String r5 = r5.trim()     // Catch:{ ClassCastException -> 0x009f }
            boolean r5 = r0.equals(r5)     // Catch:{ ClassCastException -> 0x009f }
            if (r5 != 0) goto L_0x009f
            java.lang.String r5 = r2.trim()     // Catch:{ ClassCastException -> 0x009f }
            boolean r0 = r0.equals(r5)     // Catch:{ ClassCastException -> 0x009f }
            if (r0 != 0) goto L_0x009f
            r3.HISPj7KHQ7(r2)     // Catch:{ ClassCastException -> 0x009f }
            return r4
        L_0x009f:
            oOOO0O0O.o0oo0ooo.Wja3o2vx62 r0 = new oOOO0O0O.o0oo0ooo.Wja3o2vx62
            r0.<init>(r2, r1)
            java.util.HashMap r1 = r8.o0000OOO
            r0.o0000OOO = r1
            com.itextpdf.text.pdf.PdfName r1 = r8.getRole()
            r0.o0000OOo = r1
            java.util.HashMap r8 = r8.getAccessibleAttributes()
            r0.o0000Oo0 = r8
            boolean r8 = super.add(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.Phrase.addChunk(oOOO0O0O.o0oo0ooo.Wja3o2vx62):boolean");
    }

    public void addSpecial(C6660R7N8DF4OVS r7n8df4ovs) {
        super.add(r7n8df4ovs);
    }

    public List<C6662Wja3o2vx62> getChunks() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            arrayList.addAll(((C6660R7N8DF4OVS) it2.next()).getChunks());
        }
        return arrayList;
    }

    public String getContent() {
        StringBuffer stringBuffer = new StringBuffer();
        for (C6662Wja3o2vx62 Wja3o2vx62 : getChunks()) {
            stringBuffer.append(Wja3o2vx62.Wja3o2vx62());
        }
        return stringBuffer.toString();
    }

    public C6659OyIbF7L6XB getFont() {
        return this.font;
    }

    public C6722OooOoo0 getHyphenation() {
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r2.font;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public float getLeading() {
        /*
            r2 = this;
            float r0 = r2.leading
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0014
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r0 = r2.font
            if (r0 == 0) goto L_0x0014
            float r0 = r0.BsUTWEAMAI()
            r1 = 1069547520(0x3fc00000, float:1.5)
            float r0 = r0 * r1
            return r0
        L_0x0014:
            float r0 = r2.leading
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.Phrase.getLeading():float");
    }

    public float getMultipliedLeading() {
        return this.multipliedLeading;
    }

    public C6655OooOOo0 getTabSettings() {
        return null;
    }

    public float getTotalLeading() {
        C6659OyIbF7L6XB oyIbF7L6XB = this.font;
        float BsUTWEAMAI = oyIbF7L6XB == null ? this.multipliedLeading * 12.0f : this.multipliedLeading * oyIbF7L6XB.BsUTWEAMAI();
        return (BsUTWEAMAI <= 0.0f || hasLeading()) ? getLeading() + BsUTWEAMAI : BsUTWEAMAI;
    }

    public boolean hasLeading() {
        return !Float.isNaN(this.leading);
    }

    public boolean isContent() {
        return true;
    }

    public boolean isEmpty() {
        int size = size();
        if (size == 0) {
            return true;
        }
        if (size != 1) {
            return false;
        }
        C6660R7N8DF4OVS r7n8df4ovs = (C6660R7N8DF4OVS) get(0);
        return r7n8df4ovs.type() == 10 && ((C6662Wja3o2vx62) r7n8df4ovs).DxDJysLV5r();
    }

    public boolean isNestable() {
        return true;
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

    public void setFont(C6659OyIbF7L6XB oyIbF7L6XB) {
        this.font = oyIbF7L6XB;
    }

    public void setHyphenation(C6722OooOoo0 oooOoo0) {
    }

    public void setLeading(float f, float f2) {
        this.leading = f;
        this.multipliedLeading = f2;
    }

    public void setMultipliedLeading(float f) {
        this.leading = 0.0f;
        this.multipliedLeading = f;
    }

    public void setTabSettings(C6655OooOOo0 oooOOo0) {
    }

    public boolean trim() {
        HashMap hashMap;
        HashMap hashMap2;
        while (size() > 0) {
            C6660R7N8DF4OVS r7n8df4ovs = (C6660R7N8DF4OVS) get(0);
            if (!(r7n8df4ovs instanceof C6662Wja3o2vx62) || (hashMap2 = ((C6662Wja3o2vx62) r7n8df4ovs).o0000OOO) == null || !hashMap2.containsKey("WHITESPACE")) {
                break;
            }
            remove(r7n8df4ovs);
        }
        while (size() > 0) {
            C6660R7N8DF4OVS r7n8df4ovs2 = (C6660R7N8DF4OVS) get(size() - 1);
            if (!(r7n8df4ovs2 instanceof C6662Wja3o2vx62) || (hashMap = ((C6662Wja3o2vx62) r7n8df4ovs2).o0000OOO) == null || !hashMap.containsKey("WHITESPACE")) {
                break;
            }
            remove(r7n8df4ovs2);
        }
        return size() > 0;
    }

    public int type() {
        return 11;
    }

    public Phrase(Phrase phrase) {
        this.leading = Float.NaN;
        this.multipliedLeading = 0.0f;
        addAll(phrase);
        setLeading(phrase.getLeading(), phrase.getMultipliedLeading());
        this.font = phrase.getFont();
        phrase.getTabSettings();
        phrase.getHyphenation();
        setHyphenation((C6722OooOoo0) null);
    }

    public static final Phrase getInstance(int i, String str) {
        return getInstance(i, str, new C6659OyIbF7L6XB());
    }

    public static final Phrase getInstance(int i, String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        Phrase phrase = new Phrase(true);
        phrase.setLeading((float) i);
        phrase.font = oyIbF7L6XB;
        if (oyIbF7L6XB.cWbN6pumKk() != Font$FontFamily.SYMBOL && oyIbF7L6XB.cWbN6pumKk() != Font$FontFamily.ZAPFDINGBATS && oyIbF7L6XB.eyd3OXAZgV() == null) {
            while (true) {
                int length = str.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    } else if (C6651OooOOO0.eyd3OXAZgV(str.charAt(i2)) != ' ') {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 <= -1) {
                    break;
                }
                if (i2 > 0) {
                    phrase.add((C6660R7N8DF4OVS) new C6662Wja3o2vx62(str.substring(0, i2), oyIbF7L6XB));
                    str = str.substring(i2);
                }
                C6659OyIbF7L6XB oyIbF7L6XB2 = new C6659OyIbF7L6XB(Font$FontFamily.SYMBOL, oyIbF7L6XB.SJowARcXwM(), oyIbF7L6XB.OyIbF7L6XB(), oyIbF7L6XB.R7N8DF4OVS());
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(C6651OooOOO0.eyd3OXAZgV(str.charAt(0)));
                str = str.substring(1);
                while (true) {
                    int length2 = str.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            i3 = -1;
                            break;
                        } else if (C6651OooOOO0.eyd3OXAZgV(str.charAt(i3)) != ' ') {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (i3 != 0) {
                        break;
                    }
                    stringBuffer.append(C6651OooOOO0.eyd3OXAZgV(str.charAt(0)));
                    str = str.substring(1);
                }
                phrase.add((C6660R7N8DF4OVS) new C6662Wja3o2vx62(stringBuffer.toString(), oyIbF7L6XB2));
            }
        }
        if (!(str == null || str.length() == 0)) {
            phrase.add((C6660R7N8DF4OVS) new C6662Wja3o2vx62(str, oyIbF7L6XB));
        }
        return phrase;
    }

    public void add(int i, C6660R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs != null) {
            int type = r7n8df4ovs.type();
            if (!(type == 14 || type == 17 || type == 23 || type == 29 || type == 37 || type == 50 || type == 55 || type == 666)) {
                switch (type) {
                    case 10:
                        C6662Wja3o2vx62 wja3o2vx62 = (C6662Wja3o2vx62) r7n8df4ovs;
                        if (!this.font.OooO00o()) {
                            wja3o2vx62.o0000OO = this.font.Wja3o2vx62(wja3o2vx62.o0000OO);
                        }
                        super.add(i, wja3o2vx62);
                        return;
                    case 11:
                    case 12:
                        break;
                    default:
                        throw new ClassCastException(C6665HISPj7KHQ7.Wja3o2vx62("insertion.of.illegal.element.1", r7n8df4ovs.getClass().getName()));
                }
            }
            super.add(i, r7n8df4ovs);
        }
    }

    public void setLeading(float f) {
        this.leading = f;
        this.multipliedLeading = 0.0f;
    }

    public Phrase(float f) {
        this.multipliedLeading = 0.0f;
        this.leading = f;
        this.font = new C6659OyIbF7L6XB();
    }

    public boolean add(String str) {
        if (str == null) {
            return false;
        }
        return super.add(new C6662Wja3o2vx62(str, this.font));
    }

    public Phrase(C6662Wja3o2vx62 wja3o2vx62) {
        this.leading = Float.NaN;
        this.multipliedLeading = 0.0f;
        super.add(wja3o2vx62);
        this.font = wja3o2vx62.o0000OO;
        HashMap hashMap = wja3o2vx62.o0000OOO;
        if (hashMap != null) {
            C2371HISPj7KHQ7.OooOo00(hashMap.get("HYPHENATION"));
        }
        setHyphenation((C6722OooOoo0) null);
    }

    public boolean add(C6660R7N8DF4OVS r7n8df4ovs) {
        boolean add;
        if (r7n8df4ovs == null) {
            return false;
        }
        try {
            int type = r7n8df4ovs.type();
            if (type == 14 || type == 17 || type == 23 || type == 29 || type == 37 || type == 50 || type == 55 || type == 666) {
                return super.add(r7n8df4ovs);
            }
            switch (type) {
                case 10:
                    return addChunk((C6662Wja3o2vx62) r7n8df4ovs);
                case 11:
                case 12:
                    Iterator it2 = ((Phrase) r7n8df4ovs).iterator();
                    boolean z = true;
                    while (it2.hasNext()) {
                        C6660R7N8DF4OVS r7n8df4ovs2 = (C6660R7N8DF4OVS) it2.next();
                        if (r7n8df4ovs2 instanceof C6662Wja3o2vx62) {
                            add = addChunk((C6662Wja3o2vx62) r7n8df4ovs2);
                        } else {
                            add = add(r7n8df4ovs2);
                        }
                        z &= add;
                    }
                    return z;
                default:
                    throw new ClassCastException(String.valueOf(r7n8df4ovs.type()));
            }
        } catch (ClassCastException e) {
            throw new ClassCastException(C6665HISPj7KHQ7.Wja3o2vx62("insertion.of.illegal.element.1", e.getMessage()));
        }
    }

    public Phrase(float f, C6662Wja3o2vx62 wja3o2vx62) {
        this.multipliedLeading = 0.0f;
        this.leading = f;
        super.add(wja3o2vx62);
        this.font = wja3o2vx62.o0000OO;
        HashMap hashMap = wja3o2vx62.o0000OOO;
        if (hashMap != null) {
            C2371HISPj7KHQ7.OooOo00(hashMap.get("HYPHENATION"));
        }
        setHyphenation((C6722OooOoo0) null);
    }

    public Phrase(String str) {
        this(Float.NaN, str, new C6659OyIbF7L6XB());
    }

    public Phrase(String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        this(Float.NaN, str, oyIbF7L6XB);
    }

    public Phrase(float f, String str) {
        this(f, str, new C6659OyIbF7L6XB());
    }

    public Phrase(float f, String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        this.multipliedLeading = 0.0f;
        this.leading = f;
        this.font = oyIbF7L6XB;
        if (str != null && str.length() != 0) {
            super.add(new C6662Wja3o2vx62(str, oyIbF7L6XB));
        }
    }

    private Phrase(boolean z) {
        this.leading = Float.NaN;
        this.multipliedLeading = 0.0f;
    }
}
