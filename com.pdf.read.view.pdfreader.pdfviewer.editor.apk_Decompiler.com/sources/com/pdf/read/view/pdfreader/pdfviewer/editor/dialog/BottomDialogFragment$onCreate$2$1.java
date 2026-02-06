package com.pdf.read.view.pdfreader.pdfviewer.editor.dialog;

import androidx.appcompat.widget.AppCompatImageView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.RemoveFavoriteEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.oO000Ooo.C7219OooOO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.BottomDialogFragment$onCreate$2$1", f = "BottomDialogFragment.kt", l = {}, m = "invokeSuspend")
final class BottomDialogFragment$onCreate$2$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomDialogFragment$onCreate$2$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super BottomDialogFragment$onCreate$2$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BottomDialogFragment$onCreate$2$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Wja3o2vx62 wja3o2vx62 = this.this$0;
            int i = Wja3o2vx62.o0000OO;
            wja3o2vx62.OooOOo0("fav");
            if (C8255OooO0o0.OooOooo(this.this$0.mContext).isDocumentFavorite(this.this$0.fileHolder.getId())) {
                C7219OooOO0o oooOO0o = (C7219OooOO0o) this.this$0.OooO0o();
                if (!(oooOO0o == null || (appCompatImageView2 = oooOO0o.OyIbF7L6XB) == null)) {
                    appCompatImageView2.setImageResource(R.drawable.ic_star_unfill);
                }
                C8255OooO0o0.OooOooo(this.this$0.mContext).updateStarred(this.this$0.fileHolder.getId(), false);
                if (C6378HISPj7KHQ7.Wja3o2vx62() == OperationTypes.FAVORITE) {
                    C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new RemoveFavoriteEvent(this.this$0.fileHolder.getId()));
                    this.this$0.dismiss();
                }
            } else {
                C7219OooOO0o oooOO0o2 = (C7219OooOO0o) this.this$0.OooO0o();
                if (!(oooOO0o2 == null || (appCompatImageView = oooOO0o2.OyIbF7L6XB) == null)) {
                    appCompatImageView.setImageResource(R.drawable.ic_stars);
                }
                C8255OooO0o0.OooOooo(this.this$0.mContext).updateStarred(this.this$0.fileHolder.getId(), true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BottomDialogFragment$onCreate$2$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
