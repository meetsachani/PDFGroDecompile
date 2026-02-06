package oOOO0O0O.OooOOoo;

import android.content.Context;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import oOOO0O0O.o000OoOo.C1475OyIbF7L6XB;
import oOOO0O0O.o000OoOo.C1476R7N8DF4OVS;
import oOOO0O0O.o000OoOo.C1477SJowARcXwM;

/* renamed from: oOOO0O0O.OooOOoo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0433Wja3o2vx62 implements Callable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Context o0000OOO;
    public final /* synthetic */ int o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public C0433Wja3o2vx62(Context context, C0431HISPj7KHQ7 hISPj7KHQ7, int i, String str) {
        this.o0000OO0 = 0;
        this.o0000OOO = context;
        this.o0000Oo0 = hISPj7KHQ7;
        this.o0000OOo = i;
        this.o0000OO = str;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                cWbN6pumKk Wja3o2vx62 = SJowARcXwM.Wja3o2vx62(this.o0000OOO, (C0431HISPj7KHQ7) this.o0000Oo0, this.o0000OOo);
                Typeface typeface = Wja3o2vx62.Wja3o2vx62;
                if (typeface != null) {
                    SJowARcXwM.eyd3OXAZgV.Wja3o2vx62(this.o0000OO, typeface);
                }
                return Wja3o2vx62;
            case 1:
                ArrayList arrayList = new ArrayList(1);
                Object obj = new Object[]{(C1476R7N8DF4OVS) this.o0000Oo0}[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return C1475OyIbF7L6XB.Wja3o2vx62(this.o0000OOO, Collections.unmodifiableList(arrayList), this.o0000OO, this.o0000OOo);
            default:
                try {
                    return C1475OyIbF7L6XB.Wja3o2vx62(this.o0000OOO, (List) this.o0000Oo0, this.o0000OO, this.o0000OOo);
                } catch (Throwable unused) {
                    return new C1477SJowARcXwM(-3);
                }
        }
    }

    public /* synthetic */ C0433Wja3o2vx62(String str, Context context, Object obj, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = str;
        this.o0000OOO = context;
        this.o0000Oo0 = obj;
        this.o0000OOo = i;
    }
}
