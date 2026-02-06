package oOOO0O0O.o0oOo0OO;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity;
import com.ironsource.d9;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Unit;
import kotlin.coroutines.CombinedContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOo0O.C6345HISPj7KHQ7;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.o0oOo0OO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C6355eyd3OXAZgV implements Function2 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C6355eyd3OXAZgV(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.o0000OOO;
        Object obj4 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return FeedBackActivity.OooOO0o((C6345HISPj7KHQ7) obj4, (FeedBackActivity) obj3, (String) obj, (String) obj2);
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                C8255OooO0o0.OooOOO0(str, d9.h.j0);
                C8255OooO0o0.OooOOO0(str2, "prefKey");
                int i = C7893HISPj7KHQ7.HISPj7KHQ7;
                C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.TRUE, str2);
                String plainString = ((BigDecimal) obj4).divide(BigDecimal.TEN.pow(6), 6, RoundingMode.HALF_UP).toPlainString();
                C8255OooO0o0.OooOO0o(plainString, "toPlainString(...)");
                ((Function2) obj3).invoke(str, plainString);
                return Unit.INSTANCE;
            case 2:
                AdInListDataModel adInListDataModel = (AdInListDataModel) obj;
                Integer num = (Integer) obj2;
                num.intValue();
                if (adInListDataModel != null) {
                    MasterDocsEntity.AdContent adContent = (MasterDocsEntity.AdContent) obj4;
                    adContent.setAdsData(adInListDataModel.getAdDataModel());
                    adContent.setAdRequested(false);
                    adContent.setAdGotLoaded(true);
                    adContent.setAdGotFailed(false);
                    ((Function3) obj3).invoke(num, adContent, Boolean.TRUE);
                }
                return Unit.INSTANCE;
            case 3:
                MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj2;
                int i2 = CustomViewReceiver.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0((Activity) obj, "activity");
                C8255OooO0o0.OooOOO0(masterDocsEntity, "document");
                ((CustomViewReceiver) obj4).getClass();
                Context context = (Context) obj3;
                Intent intent = new Intent(context, HomeActivity.class);
                int i3 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.modifyRedirectionIntent(intent, context, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_doc_view, context), masterDocsEntity.getFilePath());
                Unit unit = Unit.INSTANCE;
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                    intent.addFlags(32768);
                }
                context.startActivity(intent);
                return Unit.INSTANCE;
            default:
                return CombinedContext.writeReplace$lambda$3((C9869SJowARcXwM[]) obj4, (Ref$IntRef) obj3, (Unit) obj, (C9868R7N8DF4OVS) obj2);
        }
    }
}
