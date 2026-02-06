package oOOO0O0O.o0o0OOOO;

import android.content.Context;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.o0o0OOOO.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6289Wja3o2vx62 implements Function6 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6289Wja3o2vx62(int i) {
        this.o0000OO0 = i;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        switch (this.o0000OO0) {
            case 0:
                ((Long) obj3).longValue();
                ((Integer) obj5).intValue();
                C8255OooO0o0.OooOOO0((String) obj, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj2, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj4, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj6, "<unused var>");
                return Unit.INSTANCE;
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                Context context = (Context) obj3;
                C8255OooO0o0.OooOOO0(str, "eName");
                C8255OooO0o0.OooOOO0(str2, "pName");
                C8255OooO0o0.OooOOO0(context, "act");
                String name = context.getClass().getName();
                Locale locale = Locale.ROOT;
                String OooO0o = OooOOO0.OooO0o(locale, "ROOT", name, locale, "toLowerCase(...)");
                String o0000o0 = OooOO0.o0000o0('.', OooO0o, OooO0o);
                C6287DxDJysLV5r.DxDJysLV5r().invoke(str, str2, o0000o0, (String) obj4, "", (String) obj5, (String) obj6);
                return Unit.INSTANCE;
        }
    }
}
