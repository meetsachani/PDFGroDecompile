package oOOO0O0O.o0oo0OOO;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;
import com.inmobi.media.Ua;

/* renamed from: oOOO0O0O.o0oo0OOO.OooOoO  reason: case insensitive filesystem */
public final /* synthetic */ class C6543OooOoO implements DialogInterface.OnClickListener {
    public final /* synthetic */ GeolocationPermissions.Callback o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ C6543OooOoO(GeolocationPermissions.Callback callback, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = callback;
        this.o0000OOO = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.o0000OO0) {
            case 0:
                Ua.a(this.o0000OO, this.o0000OOO, dialogInterface, i);
                return;
            default:
                Ua.b(this.o0000OO, this.o0000OOO, dialogInterface, i);
                return;
        }
    }
}
