package oOOO0O0O.o0oooo00;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.LoadAutoIntClickEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO000Ooo.OooOo;
import oOOO0O0O.oO000o0.C7237OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0oooo00.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C7117OooO0oo implements Function1 {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C7117OooO0oo(Object obj, Object obj2, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000OO = i;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.o0000OOO;
                if (!hISPj7KHQ7.OooO0oO().BsUTWEAMAI()) {
                    eyd3OXAZgV.OooO0o(hISPj7KHQ7.mActivity, hISPj7KHQ7.permissionManager, (MasterDocsEntity) this.o0000OOo, this.o0000OO, hISPj7KHQ7, hISPj7KHQ7.documentDataUpdater, hISPj7KHQ7.actName);
                }
                return Unit.INSTANCE;
            default:
                return C7237OooO0Oo.OooOO0((C7237OooO0Oo) this.o0000OOO, (OooOo) this.o0000OOo, this.o0000OO, (View) obj);
        }
    }
}
