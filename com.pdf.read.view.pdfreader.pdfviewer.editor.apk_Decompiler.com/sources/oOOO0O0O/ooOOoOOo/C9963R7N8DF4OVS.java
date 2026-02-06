package oOOO0O0O.ooOOOoOo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooOOOoOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9963R7N8DF4OVS extends C9967eyd3OXAZgV implements C9965Wja3o2vx62 {
    @NotNull
    private final List<C9967eyd3OXAZgV> grammars;

    public C9963R7N8DF4OVS(List list) {
        C8255OooO0o0.OooOOO0(list, "sourceGrammars");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C9967eyd3OXAZgV eyd3oxazgv = (C9967eyd3OXAZgV) it2.next();
            if (eyd3oxazgv instanceof C9963R7N8DF4OVS) {
                C8182OooOOOo.o0OOO0o(((C9965Wja3o2vx62) eyd3oxazgv).HISPj7KHQ7(), arrayList);
            } else {
                arrayList.add(eyd3oxazgv);
            }
        }
        this.grammars = arrayList;
    }

    public final List HISPj7KHQ7() {
        return this.grammars;
    }
}
