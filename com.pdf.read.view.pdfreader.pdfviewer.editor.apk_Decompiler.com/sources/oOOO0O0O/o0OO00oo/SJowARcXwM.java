package oOOO0O0O.o0oo00oO;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOoOoO.C6395OooO00o;
import oOOO0O0O.o0oOoo0.C6416BsUTWEAMAI;
import oOOO0O0O.o0oOoo0.C6417DxDJysLV5r;
import oOOO0O0O.o0oOoo0.C6418HISPj7KHQ7;
import oOOO0O0O.o0oOoo0.C6419R7N8DF4OVS;
import oOOO0O0O.o0oOoo0.C6421cWbN6pumKk;
import oOOO0O0O.o0oOoo0.C6422eyd3OXAZgV;
import oOOO0O0O.o0oooo0O.C7132HISPj7KHQ7;
import oOOO0O0O.o0oooooO.C7146HISPj7KHQ7;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM extends C7132HISPj7KHQ7 {
    @Nullable
    private C6418HISPj7KHQ7 compressDialogExecutor;
    /* access modifiers changed from: private */
    @NotNull
    public final Activity context;
    @Nullable
    private final MasterDocsEntity filemodle;
    @Nullable
    private C6422eyd3OXAZgV imagesToPdfExecutorByDialog;
    @Nullable
    private C6417DxDJysLV5r lockDocumentExecutor;
    @Nullable
    private C6416BsUTWEAMAI mergedPdfExecutor;
    @Nullable
    private final String newFileName;
    @NotNull
    private final Function1<Long, Unit> onComplete;
    /* access modifiers changed from: private */
    @NotNull
    public final Function0<Unit> onProgressError;
    @NotNull
    private final String password;
    @NotNull
    private final String path;
    @Nullable
    private C6419R7N8DF4OVS pdfToPhotoExecutorDialog;
    @Nullable
    private final ArrayList<String> selectedImages;
    @Nullable
    private C6421cWbN6pumKk splitFileExecutor;
    @Nullable
    private final String title;
    private final int typeTool;
    @Nullable
    private oOOO0O0O.o0oOoo0.SJowARcXwM unlockDocumentExecutor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(MasterDocsEntity masterDocsEntity, Activity activity, String str, int i, String str2, ArrayList<String> arrayList, Function1 function1, Function0 function0, String str3, String str4, int i2) {
        super(activity, R.style.pdfOperationExecutorDialog);
        masterDocsEntity = (i2 & 1) != 0 ? null : masterDocsEntity;
        str2 = (i2 & 16) != 0 ? null : str2;
        arrayList = (i2 & 32) != 0 ? null : arrayList;
        str3 = (i2 & 256) != 0 ? "" : str3;
        str4 = (i2 & 512) != 0 ? "" : str4;
        C8255OooO0o0.OooOOO0(activity, "context");
        C8255OooO0o0.OooOOO0(str3, "path");
        C8255OooO0o0.OooOOO0(str4, "password");
        this.filemodle = masterDocsEntity;
        this.context = activity;
        this.title = str;
        this.typeTool = i;
        this.newFileName = str2;
        this.selectedImages = arrayList;
        this.onComplete = function1;
        this.onProgressError = function0;
        this.path = str3;
        this.password = str4;
    }

    public static void BsUTWEAMAI(SJowARcXwM sJowARcXwM, Function0 function0) {
        if (!sJowARcXwM.context.isFinishing() && !sJowARcXwM.context.isDestroyed() && sJowARcXwM.isShowing()) {
            function0.invoke();
            sJowARcXwM.dismiss();
        }
    }

    public static void DxDJysLV5r(SJowARcXwM sJowARcXwM, long j) {
        if (!sJowARcXwM.context.isFinishing() && !sJowARcXwM.context.isDestroyed() && sJowARcXwM.isShowing()) {
            sJowARcXwM.onComplete.invoke(Long.valueOf(j));
            sJowARcXwM.dismiss();
        }
    }

    public static final void R7N8DF4OVS(SJowARcXwM sJowARcXwM, Function0 function0) {
        C6422eyd3OXAZgV eyd3oxazgv = sJowARcXwM.imagesToPdfExecutorByDialog;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.R7N8DF4OVS();
        }
        C6419R7N8DF4OVS r7n8df4ovs = sJowARcXwM.pdfToPhotoExecutorDialog;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.DxDJysLV5r();
        }
        C6416BsUTWEAMAI bsUTWEAMAI = sJowARcXwM.mergedPdfExecutor;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.cWbN6pumKk();
        }
        C6421cWbN6pumKk cwbn6pumkk = sJowARcXwM.splitFileExecutor;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.BsUTWEAMAI();
        }
        C6417DxDJysLV5r dxDJysLV5r = sJowARcXwM.lockDocumentExecutor;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.BsUTWEAMAI();
        }
        oOOO0O0O.o0oOoo0.SJowARcXwM sJowARcXwM2 = sJowARcXwM.unlockDocumentExecutor;
        if (sJowARcXwM2 != null) {
            sJowARcXwM2.DxDJysLV5r();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new C4504eyd3OXAZgV(16, sJowARcXwM, function0), 500);
    }

    public static final void cWbN6pumKk(SJowARcXwM sJowARcXwM, long j) {
        C6422eyd3OXAZgV eyd3oxazgv = sJowARcXwM.imagesToPdfExecutorByDialog;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.R7N8DF4OVS();
        }
        C6419R7N8DF4OVS r7n8df4ovs = sJowARcXwM.pdfToPhotoExecutorDialog;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.DxDJysLV5r();
        }
        C6416BsUTWEAMAI bsUTWEAMAI = sJowARcXwM.mergedPdfExecutor;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.cWbN6pumKk();
        }
        C6421cWbN6pumKk cwbn6pumkk = sJowARcXwM.splitFileExecutor;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.BsUTWEAMAI();
        }
        C6417DxDJysLV5r dxDJysLV5r = sJowARcXwM.lockDocumentExecutor;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.BsUTWEAMAI();
        }
        oOOO0O0O.o0oOoo0.SJowARcXwM sJowARcXwM2 = sJowARcXwM.unlockDocumentExecutor;
        if (sJowARcXwM2 != null) {
            sJowARcXwM2.DxDJysLV5r();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new C6469BsUTWEAMAI(sJowARcXwM, j, 0), 500);
    }

    public final C2695HISPj7KHQ7 HISPj7KHQ7() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_pdf_execute_operation, (ViewGroup) null, false);
        int i = R.id.frameLoading;
        FrameLayout frameLayout = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.frameLoading, inflate);
        if (frameLayout != null) {
            i = R.id.loaderAnimated;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.loaderAnimated, inflate);
            if (lottieAnimationView != null) {
                i = R.id.progress;
                ProgressBar progressBar = (ProgressBar) HISPj7KHQ7.OooOO0o(R.id.progress, inflate);
                if (progressBar != null) {
                    i = R.id.tvTitle;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate);
                    if (appCompatTextView != null) {
                        return new C6395OooO00o((ConstraintLayout) inflate, frameLayout, lottieAnimationView, progressBar, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void Wja3o2vx62() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        ArrayList<MasterDocsEntity> arrayListMerge;
        int i = 0;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        C6395OooO00o oooO00o = (C6395OooO00o) eyd3OXAZgV();
        if (oooO00o != null) {
            int i2 = DeviceExtKt.HISPj7KHQ7;
            LottieAnimationView lottieAnimationView = oooO00o.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(lottieAnimationView, "loaderAnimated");
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(lottieAnimationView);
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this.context, "dialog_loading", 0, true);
            ProgressBar progressBar = oooO00o.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(progressBar, NotificationCompat.CATEGORY_PROGRESS);
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(progressBar);
        }
        int i3 = this.typeTool;
        if (i3 == C6378HISPj7KHQ7.OooOO0()) {
            C6422eyd3OXAZgV eyd3oxazgv = new C6422eyd3OXAZgV(this.context, this.newFileName, this.selectedImages, new C6474R7N8DF4OVS(this, 1));
            this.imagesToPdfExecutorByDialog = eyd3oxazgv;
            eyd3oxazgv.DxDJysLV5r();
            i = R.string.image_to_pdf_label;
        } else if (i3 == C6378HISPj7KHQ7.OooO()) {
            Activity activity = this.context;
            ArrayList<C7146HISPj7KHQ7> arraylistPdfToImage = C6384eyd3OXAZgV.getInstance().getArraylistPdfToImage();
            C8255OooO0o0.OooOO0o(arraylistPdfToImage, "getArraylistPdfToImage(...)");
            C6419R7N8DF4OVS r7n8df4ovs = new C6419R7N8DF4OVS(activity, arraylistPdfToImage, new C6474R7N8DF4OVS(this, 4));
            this.pdfToPhotoExecutorDialog = r7n8df4ovs;
            r7n8df4ovs.eyd3OXAZgV();
            i = R.string.converting_into_pdf;
        } else if (i3 == C6378HISPj7KHQ7.OooOOO0()) {
            if (this.title != null) {
                Activity activity2 = this.context;
                MasterDocsEntity masterDocsEntity = this.filemodle;
                String valueOf = String.valueOf(masterDocsEntity != null ? masterDocsEntity.getFilePath() : null);
                String str = this.title;
                String str2 = this.password;
                C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
                C6421cWbN6pumKk cwbn6pumkk = new C6421cWbN6pumKk(activity2, valueOf, str2, str, instance != null ? instance.getArrayListSplit() : null, new C6474R7N8DF4OVS(this, 5));
                this.splitFileExecutor = cwbn6pumkk;
                cwbn6pumkk.eyd3OXAZgV();
            }
            i = R.string.splitting_pdf_label;
        } else if (i3 == C6378HISPj7KHQ7.OooO0oO()) {
            if (this.title != null) {
                C6384eyd3OXAZgV instance2 = C6384eyd3OXAZgV.getInstance();
                C6416BsUTWEAMAI bsUTWEAMAI = new C6416BsUTWEAMAI(this.context, this.title, (instance2 == null || (arrayListMerge = instance2.getArrayListMerge()) == null) ? new ArrayList() : new ArrayList(arrayListMerge), new C6474R7N8DF4OVS(this, 3));
                this.mergedPdfExecutor = bsUTWEAMAI;
                bsUTWEAMAI.DxDJysLV5r();
            }
            i = R.string.merging_pdf_label;
        } else if (i3 == C6378HISPj7KHQ7.OooO0o0()) {
            String string = this.context.getString(R.string.CompressPDF);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            C6395OooO00o oooO00o2 = (C6395OooO00o) eyd3OXAZgV();
            if (!(oooO00o2 == null || (appCompatTextView3 = oooO00o2.DxDJysLV5r) == null)) {
                appCompatTextView3.setText(string);
            }
            C6418HISPj7KHQ7 hISPj7KHQ7 = new C6418HISPj7KHQ7(this.context, this.path.toString(), this.password, new C6474R7N8DF4OVS(this, 0));
            this.compressDialogExecutor = hISPj7KHQ7;
            hISPj7KHQ7.BsUTWEAMAI();
            i = R.string.CompressPDF;
        } else if (i3 == C6378HISPj7KHQ7.OooO0o()) {
            String str3 = this.title;
            if (str3 != null) {
                C6417DxDJysLV5r dxDJysLV5r = new C6417DxDJysLV5r(this.context, this.filemodle, str3, new C6474R7N8DF4OVS(this, 2));
                this.lockDocumentExecutor = dxDJysLV5r;
                dxDJysLV5r.eyd3OXAZgV();
            }
            i = R.string.lock_pdf;
        } else if (i3 == C6378HISPj7KHQ7.OooOOOO()) {
            String str4 = this.title;
            if (str4 != null) {
                oOOO0O0O.o0oOoo0.SJowARcXwM sJowARcXwM = new oOOO0O0O.o0oOoo0.SJowARcXwM(this.context, this.filemodle, str4, new C6474R7N8DF4OVS(this, 6));
                this.unlockDocumentExecutor = sJowARcXwM;
                sJowARcXwM.eyd3OXAZgV();
            }
            i = R.string.unlock_pdf;
        }
        if (i != 0) {
            String string2 = this.context.getString(i);
            C8255OooO0o0.OooOO0o(string2, "getString(...)");
            C6395OooO00o oooO00o3 = (C6395OooO00o) eyd3OXAZgV();
            if (oooO00o3 != null && (appCompatTextView2 = oooO00o3.DxDJysLV5r) != null) {
                appCompatTextView2.setText(string2);
                return;
            }
            return;
        }
        C6395OooO00o oooO00o4 = (C6395OooO00o) eyd3OXAZgV();
        if (oooO00o4 != null && (appCompatTextView = oooO00o4.DxDJysLV5r) != null) {
            appCompatTextView.setText("");
        }
    }
}
