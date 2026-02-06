package oOOO0O0O.o0oooo00;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0Ooo0O.C8006Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo00.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C7128cWbN6pumKk implements Function1 {
    public final /* synthetic */ MasterDocsEntity o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;
    public final /* synthetic */ C7124OyIbF7L6XB o0000OOO;
    public final /* synthetic */ int o0000OOo;

    public /* synthetic */ C7128cWbN6pumKk(MasterDocsEntity masterDocsEntity, C7124OyIbF7L6XB oyIbF7L6XB, int i) {
        this.o0000OO = masterDocsEntity;
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OOo = i;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(view, "it");
                C7124OyIbF7L6XB oyIbF7L6XB = this.o0000OOO;
                eyd3OXAZgV.OooO0o(oyIbF7L6XB.mActivity, oyIbF7L6XB.permissionManager, this.o0000OO, this.o0000OOo, oyIbF7L6XB, oyIbF7L6XB.DocumentDataUpdater, oyIbF7L6XB.actName);
                return Unit.INSTANCE;
            default:
                C8255OooO0o0.OooOOO0(view, "it");
                MasterDocsEntity masterDocsEntity = this.o0000OO;
                boolean exists = new File(masterDocsEntity.getFilePath()).exists();
                C7124OyIbF7L6XB oyIbF7L6XB2 = this.o0000OOO;
                if (exists) {
                    C8006Wja3o2vx62 eyd3OXAZgV = oyIbF7L6XB2.listener;
                    if (eyd3OXAZgV != null) {
                        ((ChooseFileActivity) eyd3OXAZgV).OooOOOO(this.o0000OOo, masterDocsEntity);
                    }
                } else {
                    C8255OooO0o0.OooooO0(oyIbF7L6XB2.mActivity, R.string.file_not_found, 0);
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C7128cWbN6pumKk(C7124OyIbF7L6XB oyIbF7L6XB, MasterDocsEntity masterDocsEntity, int i) {
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OO = masterDocsEntity;
        this.o0000OOo = i;
    }
}
