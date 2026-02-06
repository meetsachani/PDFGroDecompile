package com.itextpdf.text;

import java.util.Iterator;
import oOOO0O0O.o0oo0ooo.C6648OooOO0O;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6663cWbN6pumKk;

public final class HISPj7KHQ7 extends C6648OooOO0O {
    public C6648OooOO0O o0000OO;

    public final C6648OooOO0O HISPj7KHQ7() {
        Section section = (Section) this.o0000OO0;
        return new C6648OooOO0O(Section.constructTitle((Paragraph) this.o0000OO.o0000OO0, section.numbers, section.numberDepth, section.numberStyle));
    }

    public final boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            Iterator it2 = ((Section) this.o0000OO0).iterator();
            while (it2.hasNext()) {
                cwbn6pumkk.BsUTWEAMAI((C6660R7N8DF4OVS) it2.next());
            }
            return true;
        } catch (DocumentException unused) {
            return false;
        }
    }
}
