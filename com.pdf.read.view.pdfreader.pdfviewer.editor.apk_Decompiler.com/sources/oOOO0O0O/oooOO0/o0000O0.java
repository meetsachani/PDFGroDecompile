package oOOO0O0O.OoooO0;

import android.view.View;
import android.view.Window;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import oOOO0O0O.OoooO00.C0743HISPj7KHQ7;
import oOOO0O0O.o0oooo00.C7121OooOOO;
import oOOO0O0O.o0oooo00.C7123OooOOOO;

public final class o0000O0 implements View.OnClickListener {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ Object o0000OOO;

    public o0000O0(C7123OooOOOO oooOOOO, MasterDocsEntity masterDocsEntity, C7121OooOOO oooOOO) {
        this.o0000OO = oooOOOO;
        this.o0000OOO = oooOOO;
    }

    public final void onClick(View view) {
        switch (this.o0000OO0) {
            case 0:
                o000OO o000oo = (o000OO) this.o0000OOO;
                Window.Callback callback = o000oo.eyd3OXAZgV;
                if (callback != null && o000oo.DxDJysLV5r) {
                    callback.onMenuItemSelected(0, (C0743HISPj7KHQ7) this.o0000OO);
                    return;
                }
                return;
            default:
                ((C7123OooOOOO) this.o0000OO).Wja3o2vx62((C7121OooOOO) this.o0000OOO);
                return;
        }
    }

    public o0000O0(o000OO o000oo) {
        this.o0000OOO = o000oo;
        this.o0000OO = new C0743HISPj7KHQ7(o000oo.HISPj7KHQ7.getContext(), o000oo.Wja3o2vx62);
    }
}
