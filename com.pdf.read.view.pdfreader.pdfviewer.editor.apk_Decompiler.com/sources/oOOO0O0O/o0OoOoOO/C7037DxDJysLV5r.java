package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import com.grow.pdfpro.ui.activities.ShareImageActivity;
import com.grow.pdfpro.ui.activities.SplitChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C7037DxDJysLV5r implements Function2 {
    public final /* synthetic */ ChooseFileActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7037DxDJysLV5r(ChooseFileActivity chooseFileActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = chooseFileActivity;
    }

    public final Object invoke(Object obj, Object obj2) {
        ChooseFileActivity chooseFileActivity = this.o0000OO;
        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
        String str = (String) obj2;
        switch (this.o0000OO0) {
            case 0:
                int i = ChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(masterDocsEntity, "document");
                C8255OooO0o0.OooOOO0(str, "pass");
                Intent intent = new Intent(chooseFileActivity, ShareImageActivity.class);
                intent.putExtra(C6378HISPj7KHQ7.OooOOO(), C6378HISPj7KHQ7.OooO());
                intent.putExtra(C6378HISPj7KHQ7.eyd3OXAZgV(), masterDocsEntity);
                intent.putExtra(C6378HISPj7KHQ7.DxDJysLV5r(), str);
                chooseFileActivity.startActivity(intent);
                chooseFileActivity.finish();
                return Unit.INSTANCE;
            default:
                int i2 = ChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(masterDocsEntity, "document");
                C8255OooO0o0.OooOOO0(str, "password");
                Intent intent2 = new Intent(chooseFileActivity, SplitChooseFileActivity.class);
                intent2.putExtra(C6378HISPj7KHQ7.eyd3OXAZgV(), masterDocsEntity);
                intent2.putExtra(C6378HISPj7KHQ7.DxDJysLV5r(), str);
                chooseFileActivity.startActivity(intent2);
                chooseFileActivity.finish();
                return Unit.INSTANCE;
        }
    }
}
