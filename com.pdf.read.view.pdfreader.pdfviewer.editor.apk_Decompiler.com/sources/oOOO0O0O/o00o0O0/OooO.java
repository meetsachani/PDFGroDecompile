package oOOO0O0O.o00o0O0;

import android.app.Activity;
import androidx.window.embedding.cWbN6pumKk;
import com.facebook.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO {
    private final Activity activity;
    private final C1505Wja3o2vx62 callback;
    private final Executor executor;
    private List<C2780OooOOo0> lastValue;

    public OooO(Activity activity2, C0758HISPj7KHQ7 hISPj7KHQ7, cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
        this.executor = hISPj7KHQ7;
        this.callback = cwbn6pumkk;
    }

    public static void HISPj7KHQ7(OooO oooO, ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(oooO, "this$0");
        oooO.callback.accept(arrayList);
    }

    public final void Wja3o2vx62(List list) {
        C8255OooO0o0.OooOOO0(list, "splitInfoList");
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (((C2780OooOOo0) next).HISPj7KHQ7(this.activity)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.equals(this.lastValue)) {
            this.lastValue = arrayList;
            this.executor.execute(new HISPj7KHQ7(24, this, arrayList));
        }
    }

    public final C1505Wja3o2vx62 eyd3OXAZgV() {
        return this.callback;
    }
}
