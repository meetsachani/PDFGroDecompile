package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OyIbF7L6XB;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements Comparator {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;

    public /* synthetic */ HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final int compare(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        switch (this.o0000OO0) {
            case 0:
                OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
                OyIbF7L6XB oyIbF7L6XB2 = (OyIbF7L6XB) obj2;
                C8255OooO0o0.OooOOO0(oyIbF7L6XB, "c1");
                C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "c2");
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                g$b g_b = new g$b(ref$IntRef, ref$IntRef2);
                Integer num = oyIbF7L6XB.HISPj7KHQ7;
                Integer num2 = oyIbF7L6XB.Wja3o2vx62;
                Integer num3 = (Integer) this.o0000OO;
                Integer num4 = (Integer) this.o0000OOO;
                Double BsUTWEAMAI = C6938OooO0o0.BsUTWEAMAI(num, num2, num3, num4);
                Integer num5 = oyIbF7L6XB2.HISPj7KHQ7;
                Integer num6 = oyIbF7L6XB2.Wja3o2vx62;
                g_b.invoke(C6938OooO0o0.R7N8DF4OVS(BsUTWEAMAI, C6938OooO0o0.BsUTWEAMAI(num5, num6, num3, num4)));
                g_b.invoke(C6938OooO0o0.R7N8DF4OVS(C6938OooO0o0.OyIbF7L6XB(num, num2, num3, num4), C6938OooO0o0.OyIbF7L6XB(num5, num6, num3, num4)));
                g$a g_a = g$a.a;
                Iterator it2 = oyIbF7L6XB.R7N8DF4OVS.iterator();
                while (true) {
                    obj3 = null;
                    if (it2.hasNext()) {
                        obj4 = it2.next();
                        if (((Boolean) g_a.invoke(obj4)).booleanValue()) {
                        }
                    } else {
                        obj4 = null;
                    }
                }
                boolean z = false;
                boolean z2 = obj4 != null;
                Iterator it3 = oyIbF7L6XB2.R7N8DF4OVS.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next = it3.next();
                        if (((Boolean) g_a.invoke(next)).booleanValue()) {
                            obj3 = next;
                        }
                    }
                }
                if (obj3 != null) {
                    z = true;
                }
                g_b.invoke(new Pair(Boolean.valueOf(z2), Boolean.valueOf(z)));
                Pair pair = new Pair(Integer.valueOf(ref$IntRef.element), Integer.valueOf(ref$IntRef2.element));
                return C8255OooO0o0.OooOOo(((Number) pair.component2()).intValue(), ((Number) pair.component1()).intValue());
            default:
                int compare = ((Comparator) this.o0000OO).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                AppLanguageModel appLanguageModel = (AppLanguageModel) obj2;
                String region = appLanguageModel.getRegion();
                Locale locale = Locale.ROOT;
                String str = (String) this.o0000OOO;
                String lowerCase = str.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                boolean OooO0o = C8255OooO0o0.OooO0o(region, lowerCase);
                boolean z3 = true;
                Boolean valueOf = Boolean.valueOf(OooO0o || C8255OooO0o0.OooO0o(appLanguageModel.getLanguageName(), "English"));
                AppLanguageModel appLanguageModel2 = (AppLanguageModel) obj;
                String region2 = appLanguageModel2.getRegion();
                String lowerCase2 = str.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
                if (!C8255OooO0o0.OooO0o(region2, lowerCase2) && !C8255OooO0o0.OooO0o(appLanguageModel2.getLanguageName(), "English")) {
                    z3 = false;
                }
                return eyd3OXAZgV.OooO0o0(valueOf, Boolean.valueOf(z3));
        }
    }
}
