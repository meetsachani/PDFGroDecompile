package com.artifex.sonui;

import android.content.Intent;
import com.grow.pdfpro.photopick.ui.MatisseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import kotlin.Unit;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0ooooo0.C7144HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class MainApp$initExecutingSuccessCallback$1 implements C7144HISPj7KHQ7 {
    final /* synthetic */ MainApp this$0;

    public MainApp$initExecutingSuccessCallback$1(MainApp mainApp) {
        this.this$0 = mainApp;
    }

    private static final Unit onMergePdfClick$lambda$1(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, "$this$start");
        intent.setFlags(268435456);
        return Unit.INSTANCE;
    }

    public void onCompressPdfClick() {
        this.this$0.startChooseFileActivity(C6378HISPj7KHQ7.OooO0o0());
    }

    public void onEditPdfClick() {
        this.this$0.startChooseFileActivity(C6378HISPj7KHQ7.OooO0oo());
    }

    public void onHomeScreenClick() {
        MainApp mainApp = this.this$0;
        Intent intent = new Intent(this.this$0, HomeActivity.class);
        intent.setFlags(268435456);
        mainApp.startActivity(intent);
    }

    public void onImageToPdfClick() {
        MainApp mainApp = this.this$0;
        Intent intent = new Intent(this.this$0, MatisseActivity.class);
        intent.setFlags(268435456);
        mainApp.startActivity(intent);
    }

    public void onLockPdfClick() {
        this.this$0.startChooseFileActivity(C6378HISPj7KHQ7.OooO0o());
    }

    public void onMergePdfClick() {
        int i = MergeChooseFileActivity.o0000OOO;
        MainApp mainApp = this.this$0;
        C8255OooO0o0.OooOOO0(mainApp, "context");
        Intent intent = new Intent(mainApp, MergeChooseFileActivity.class);
        onMergePdfClick$lambda$1(intent);
        mainApp.startActivity(intent);
    }

    public void onPdfToImageClick() {
        this.this$0.startChooseFileActivity(C6378HISPj7KHQ7.OooO());
    }

    public void onSplitPdfClick() {
        this.this$0.startChooseFileActivity(C6378HISPj7KHQ7.OooOOO0());
        C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
        if (instance != null) {
            instance.clearArrayListSplit();
        }
    }

    public void onUnlockPdfClick() {
        this.this$0.startChooseFileActivity(C6378HISPj7KHQ7.OooOOOO());
    }
}
