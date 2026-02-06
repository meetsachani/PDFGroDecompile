package oOOO0O0O.o0oo0ooo;

import com.itextpdf.text.DocumentException;
import java.util.List;
import java.util.Properties;

/* renamed from: oOOO0O0O.o0oo0ooo.OooOO0O  reason: case insensitive filesystem */
public class C6648OooOO0O implements C6660R7N8DF4OVS {
    public C6660R7N8DF4OVS o0000OO0;

    public C6648OooOO0O(C6660R7N8DF4OVS r7n8df4ovs) {
        new Properties();
        this.o0000OO0 = r7n8df4ovs;
    }

    public final List getChunks() {
        return this.o0000OO0.getChunks();
    }

    public final boolean isContent() {
        return true;
    }

    public final boolean isNestable() {
        return true;
    }

    public boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            return cwbn6pumkk.BsUTWEAMAI(this.o0000OO0);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public final int type() {
        return 50;
    }
}
