package com.itextpdf.text;

import com.facebook.share.internal.ShareConstants;
import com.itextpdf.text.pdf.PdfAction;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfString;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6662Wja3o2vx62;
import oOOO0O0O.o0oo0ooo.C6663cWbN6pumKk;

public class Anchor extends Phrase {
    private static final long serialVersionUID = -852278536049236911L;
    protected String name = null;
    protected String reference = null;

    public Anchor() {
        super(16.0f);
    }

    public boolean applyAnchor(C6662Wja3o2vx62 wja3o2vx62, boolean z, boolean z2) {
        if (this.name != null && z && !wja3o2vx62.DxDJysLV5r()) {
            wja3o2vx62.BsUTWEAMAI(this.name, "LOCALDESTINATION");
            z = false;
        }
        if (z2) {
            wja3o2vx62.BsUTWEAMAI(this.reference.substring(1), "LOCALGOTO");
        } else {
            String str = this.reference;
            if (str != null) {
                wja3o2vx62.getClass();
                wja3o2vx62.setRole(PdfName.LINK);
                wja3o2vx62.setAccessibleAttribute(PdfName.ALT, new PdfString(str));
                wja3o2vx62.BsUTWEAMAI(new PdfAction(str), ShareConstants.ACTION);
            }
        }
        return z;
    }

    public List<C6662Wja3o2vx62> getChunks() {
        String str = this.reference;
        boolean z = true;
        boolean z2 = str != null && str.startsWith("#");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            C6660R7N8DF4OVS r7n8df4ovs = (C6660R7N8DF4OVS) it2.next();
            if (r7n8df4ovs instanceof C6662Wja3o2vx62) {
                C6662Wja3o2vx62 wja3o2vx62 = (C6662Wja3o2vx62) r7n8df4ovs;
                z = applyAnchor(wja3o2vx62, z, z2);
                arrayList.add(wja3o2vx62);
            } else {
                for (C6662Wja3o2vx62 wja3o2vx622 : r7n8df4ovs.getChunks()) {
                    z = applyAnchor(wja3o2vx622, z, z2);
                    arrayList.add(wja3o2vx622);
                }
            }
        }
        return arrayList;
    }

    public String getName() {
        return this.name;
    }

    public String getReference() {
        return this.reference;
    }

    public URL getUrl() {
        try {
            return new URL(this.reference);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            String str = this.reference;
            boolean z = str != null && str.startsWith("#");
            boolean z2 = true;
            for (C6662Wja3o2vx62 next : getChunks()) {
                if (this.name != null && z2 && !next.DxDJysLV5r()) {
                    next.BsUTWEAMAI(this.name, "LOCALDESTINATION");
                    z2 = false;
                }
                if (z) {
                    next.BsUTWEAMAI(this.reference.substring(1), "LOCALGOTO");
                }
                cwbn6pumkk.BsUTWEAMAI(next);
            }
            return true;
        } catch (DocumentException unused) {
            return false;
        }
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setReference(String str) {
        this.reference = str;
    }

    public int type() {
        return 17;
    }

    public Anchor(float f) {
        super(f);
    }

    public Anchor(C6662Wja3o2vx62 wja3o2vx62) {
        super(wja3o2vx62);
    }

    public Anchor(String str) {
        super(str);
    }

    public Anchor(String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        super(str, oyIbF7L6XB);
    }

    public Anchor(float f, C6662Wja3o2vx62 wja3o2vx62) {
        super(f, wja3o2vx62);
    }

    public Anchor(float f, String str) {
        super(f, str);
    }

    public Anchor(float f, String str, C6659OyIbF7L6XB oyIbF7L6XB) {
        super(f, str, oyIbF7L6XB);
    }

    public Anchor(Phrase phrase) {
        super(phrase);
        if (phrase instanceof Anchor) {
            Anchor anchor = (Anchor) phrase;
            setName(anchor.name);
            setReference(anchor.reference);
        }
    }
}
