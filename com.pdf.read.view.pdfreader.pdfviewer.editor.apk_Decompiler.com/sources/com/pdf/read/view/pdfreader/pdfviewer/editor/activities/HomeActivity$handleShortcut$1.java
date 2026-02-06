package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity$handleShortcut$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend")
final class HomeActivity$handleShortcut$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<MasterDocsEntity> $documentEntity;
    final /* synthetic */ String $filePath;
    int label;
    final /* synthetic */ HomeActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HomeActivity$handleShortcut$1(Ref$ObjectRef<MasterDocsEntity> ref$ObjectRef, HomeActivity homeActivity, String str, C9872eyd3OXAZgV<? super HomeActivity$handleShortcut$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$documentEntity = ref$ObjectRef;
        this.this$0 = homeActivity;
        this.$filePath = str;
    }

    private static final Unit invokeSuspend$lambda$0(HomeActivity homeActivity, MasterDocsEntity masterDocsEntity) {
        HISPj7KHQ7.SJowARcXwM(Wja3o2vx62.eyd3OXAZgV(), (C9869SJowARcXwM) null, (CoroutineStart) null, new HomeActivity$handleShortcut$1$openDocument$1$1(homeActivity, masterDocsEntity, (C9872eyd3OXAZgV<? super HomeActivity$handleShortcut$1$openDocument$1$1>) null), 3);
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new HomeActivity$handleShortcut$1(this.$documentEntity, this.this$0, this.$filePath, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            Ref$ObjectRef<MasterDocsEntity> ref$ObjectRef = this.$documentEntity;
            DocumentsDao OooOooo = C8255OooO0o0.OooOooo(this.this$0);
            String str = this.$filePath;
            if (str == null) {
                str = "";
            }
            ref$ObjectRef.element = OooOooo.getDocumentByPath(str);
            HomeActivity homeActivity = this.this$0;
            T t = this.$documentEntity.element;
            if (t != null) {
                invokeSuspend$lambda$0(homeActivity, (MasterDocsEntity) t);
            } else {
                File OoooOOO = C6887OooO0oo.OoooOOO(this.$filePath);
                boolean z = false;
                if (OoooOOO != null) {
                    try {
                        z = OoooOOO.exists();
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    String str2 = this.$filePath;
                    invokeSuspend$lambda$0(homeActivity, new MasterDocsEntity(-1, (String) null, str2 == null ? "" : str2, false, 0, 0, (String) null, (String) null, false, false, 0, false, false, false, (MasterDocsEntity.AdContent) null, 32762, (C8263OyIbF7L6XB) null));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((HomeActivity$handleShortcut$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
