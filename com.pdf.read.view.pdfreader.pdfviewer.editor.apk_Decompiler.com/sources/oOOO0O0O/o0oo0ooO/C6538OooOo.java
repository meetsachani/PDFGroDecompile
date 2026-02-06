package oOOO0O0O.o0oo0OOO;

import android.content.DialogInterface;
import android.webkit.JsResult;
import com.inmobi.media.Ua;

/* renamed from: oOOO0O0O.o0oo0OOO.OooOo  reason: case insensitive filesystem */
public final /* synthetic */ class C6538OooOo implements DialogInterface.OnClickListener {
    public final /* synthetic */ JsResult o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6538OooOo(JsResult jsResult, int i) {
        this.o0000OO0 = i;
        this.o0000OO = jsResult;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.o0000OO0) {
            case 0:
                Ua.b(this.o0000OO, dialogInterface, i);
                return;
            case 1:
                Ua.c(this.o0000OO, dialogInterface, i);
                return;
            default:
                Ua.a(this.o0000OO, dialogInterface, i);
                return;
        }
    }
}
