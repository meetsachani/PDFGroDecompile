package oOOO0O0O.o0O000o;

import android.content.Context;
import android.widget.Toast;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import java.util.HashMap;

/* renamed from: oOOO0O0O.o0O000o.OooOO0o  reason: case insensitive filesystem */
public final class C3587OooOO0o implements Runnable {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ int o0000OOO = 1;

    public C3587OooOO0o(int i, Context context) {
        this.o0000OO0 = i;
        this.o0000OO = context;
    }

    public final void run() {
        HashMap R7N8DF4OVS = HISPj7KHQ7.d;
        int i = this.o0000OO0;
        R7N8DF4OVS.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        Toast.makeText(this.o0000OO, i, this.o0000OOO).show();
    }
}
