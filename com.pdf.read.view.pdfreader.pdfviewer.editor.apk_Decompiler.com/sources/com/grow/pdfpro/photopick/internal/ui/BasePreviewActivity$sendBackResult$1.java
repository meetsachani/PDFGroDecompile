package com.grow.pdfpro.photopick.internal.ui;

import android.content.Intent;
import com.grow.pdfpro.ui.activities.ReorderPhotoActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.pdfpro.photopick.internal.ui.BasePreviewActivity$sendBackResult$1", f = "BasePreviewActivity.kt", l = {}, m = "invokeSuspend")
final class BasePreviewActivity$sendBackResult$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ BasePreviewActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BasePreviewActivity$sendBackResult$1(BasePreviewActivity basePreviewActivity, C9872eyd3OXAZgV<? super BasePreviewActivity$sendBackResult$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = basePreviewActivity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BasePreviewActivity$sendBackResult$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Intent intent = new Intent(this.this$0, ReorderPhotoActivity.class);
            BasePreviewActivity basePreviewActivity = this.this$0;
            intent.putParcelableArrayListExtra("extra_result_selection", new ArrayList(basePreviewActivity.OooO0oo().DxDJysLV5r()));
            intent.putStringArrayListExtra("extra_result_selection_path", new ArrayList(basePreviewActivity.OooO0oo().eyd3OXAZgV()));
            intent.putExtra("extra_result_original_enable", basePreviewActivity.mOriginalEnable);
            this.this$0.startActivity(intent);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BasePreviewActivity$sendBackResult$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
