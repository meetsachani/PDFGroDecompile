package zendesk.support.requestlist;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oOOOo00.C5661BsUTWEAMAI;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

public final class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ C9741cWbN6pumKk o0000OO;
    public final /* synthetic */ C5661BsUTWEAMAI o0000OO0;

    public HISPj7KHQ7(C5661BsUTWEAMAI bsUTWEAMAI, C9741cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = bsUTWEAMAI;
        this.o0000OO = cwbn6pumkk;
    }

    public final void run() {
        Type type = new TypeToken().getType();
        C5661BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        bsUTWEAMAI.mainThreadExecutor.execute(new C4815DxDJysLV5r(this, 13, (List) bsUTWEAMAI.supportUiStorage.HISPj7KHQ7(bsUTWEAMAI.cacheKey, type), false));
    }
}
