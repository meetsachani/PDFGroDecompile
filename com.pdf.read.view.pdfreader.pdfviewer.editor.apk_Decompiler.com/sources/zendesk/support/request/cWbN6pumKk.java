package zendesk.support.request;

import com.ironsource.d9;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;

public abstract class cWbN6pumKk {
    private static final R7N8DF4OVS REQUEST_ATTACHMENT_COMPARATOR = new Object();
    private static final String REQUEST_BELVEDERE_PATH;
    private static final String SUPPORT_BELVEDERE_BASE_PATH;

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, zendesk.support.request.R7N8DF4OVS] */
    static {
        Locale locale = Locale.US;
        String str = File.separator;
        String OooO00o = OooOOO0.OooO00o("zendesk", str, "support");
        SUPPORT_BELVEDERE_BASE_PATH = OooO00o;
        REQUEST_BELVEDERE_PATH = C0810OooO0o.OooO0oo(OooO00o, str, "request");
    }

    public static String HISPj7KHQ7(List list) {
        ArrayList HISPj7KHQ7 = C7546HISPj7KHQ7.HISPj7KHQ7(list);
        Collections.sort(HISPj7KHQ7, REQUEST_ATTACHMENT_COMPARATOR);
        StringBuilder sb = new StringBuilder();
        int size = HISPj7KHQ7.size();
        for (int i = 0; i < size; i++) {
            sb.append(((StateRequestAttachment) HISPj7KHQ7.get(i)).getName());
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        Locale locale = Locale.US;
        return OooOOO0.OooO00o(d9.i.d, sb.toString(), d9.i.e);
    }
}
