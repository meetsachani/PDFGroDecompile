package oOOO0O0O.o00ooOO;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import com.applovin.impl.p0;
import oOOO0O0O.oO0000oO.cWbN6pumKk;

public final /* synthetic */ class OooOOO implements DialogInterface.OnClickListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ OooOOO(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.o0000OO0) {
            case 0:
                ((p0) this.o0000OO).a((Uri) this.o0000OOO, dialogInterface, i);
                return;
            default:
                cWbN6pumKk.eyd3OXAZgV((cWbN6pumKk) this.o0000OO, (Activity) this.o0000OOO, dialogInterface);
                return;
        }
    }
}
