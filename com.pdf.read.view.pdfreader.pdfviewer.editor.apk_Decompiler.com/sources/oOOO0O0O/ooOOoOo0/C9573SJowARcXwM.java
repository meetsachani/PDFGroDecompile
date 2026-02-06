package oOOO0O0O.oOOoOOO0;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO00OoOO.C7351OooO0OO;

/* renamed from: oOOO0O0O.oOOoOOO0.SJowARcXwM  reason: case insensitive filesystem */
public final class C9573SJowARcXwM extends FilterInputStream {
    public static final /* synthetic */ int o0000OO0 = 0;
    private final List<C7351OooO0OO> decodeResults;

    public C9573SJowARcXwM(InputStream inputStream, List list) {
        super(inputStream);
        this.decodeResults = list;
    }

    public final C7351OooO0OO Wja3o2vx62() {
        return this.decodeResults.isEmpty() ? C7351OooO0OO.HISPj7KHQ7 : (C7351OooO0OO) C3038OoooO.OooO00o(1, this.decodeResults);
    }
}
