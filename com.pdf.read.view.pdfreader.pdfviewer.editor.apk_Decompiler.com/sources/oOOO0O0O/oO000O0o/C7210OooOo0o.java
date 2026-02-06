package oOOO0O0O.oO000O0O;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ToolItem;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0oooo0o.C7138Wja3o2vx62;
import oOOO0O0O.o0ooooo0.C7144HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7181OooOooo;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO000O0O.OooOo0o  reason: case insensitive filesystem */
public final class C7210OooOo0o extends C7134Wja3o2vx62 {
    @NotNull
    private final AppCompatActivity mContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7210OooOo0o(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
        C8255OooO0o0.OooOOO0(appCompatActivity, "mContext");
        this.mContext = appCompatActivity;
    }

    public static Unit OooO(C7210OooOo0o oooOo0o, int i) {
        AppCompatActivity appCompatActivity = oooOo0o.mContext;
        Application application = appCompatActivity != null ? appCompatActivity.getApplication() : null;
        BaseApplication baseApplication = application instanceof BaseApplication ? (BaseApplication) application : null;
        C7144HISPj7KHQ7 executingSuccessCallback = baseApplication != null ? baseApplication.getExecutingSuccessCallback() : null;
        if (executingSuccessCallback != null) {
            switch (i) {
                case 1:
                    HISPj7KHQ7.OooO0o((Bundle) null, "congrats_more_merge_pdf");
                    executingSuccessCallback.onMergePdfClick();
                    break;
                case 2:
                    HISPj7KHQ7.OooO0o((Bundle) null, "congrats_more_com_pdf");
                    executingSuccessCallback.onCompressPdfClick();
                    oooOo0o.mContext.finish();
                    break;
                case 3:
                    HISPj7KHQ7.OooO0o((Bundle) null, "congrats_more_img_pdf");
                    executingSuccessCallback.onImageToPdfClick();
                    oooOo0o.mContext.finish();
                    break;
                case 4:
                    HISPj7KHQ7.OooO0o((Bundle) null, "congrats_more_unlock_pdf");
                    executingSuccessCallback.onUnlockPdfClick();
                    oooOo0o.mContext.finish();
                    break;
                case 5:
                    HISPj7KHQ7.OooO0o((Bundle) null, "congrats_more_pdf_img");
                    executingSuccessCallback.onPdfToImageClick();
                    oooOo0o.mContext.finish();
                    break;
                case 6:
                    HISPj7KHQ7.OooO0o((Bundle) null, "congrats_more_view_pdf");
                    executingSuccessCallback.onEditPdfClick();
                    oooOo0o.mContext.finish();
                    break;
                case 7:
                    HISPj7KHQ7.OooO0o((Bundle) null, "congrats_more_lock_pdf");
                    executingSuccessCallback.onLockPdfClick();
                    oooOo0o.mContext.finish();
                    break;
            }
        }
        oooOo0o.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(C7210OooOo0o oooOo0o, int i) {
        C7209OooOo0O oooOo0O = new C7209OooOo0O(oooOo0o, i);
        oooOo0o.getClass();
        int i2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(oooOo0o.mContext, R.string.screen_cong, false, oooOo0O);
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.tools_bottom_dialog, (ViewGroup) null, false);
        int i = R.id.imgDialogLine;
        View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
        if (OooOO0o != null) {
            i = R.id.subtitleText;
            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.subtitleText, inflate)) != null) {
                i = R.id.titleText;
                if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.titleText, inflate)) != null) {
                    i = R.id.toolRecyclerView;
                    RecyclerView recyclerView = (RecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolRecyclerView, inflate);
                    if (recyclerView != null) {
                        return new C7181OooOooo((ConstraintLayout) inflate, OooOO0o, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        RecyclerView recyclerView;
        super.onCreate(bundle);
        C7181OooOooo oooOooo = (C7181OooOooo) OooO0o();
        if (oooOooo != null && (recyclerView = oooOooo.Wja3o2vx62) != null) {
            String string = getContext().getString(R.string.merge_pdf);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            ToolItem toolItem = new ToolItem(1, R.drawable.ic_merge_pdf, string, Wja3o2vx62.getColor(getContext(), R.color.merge_pdf_background));
            String string2 = getContext().getString(R.string.compress_pdf);
            C8255OooO0o0.OooOO0o(string2, "getString(...)");
            ToolItem toolItem2 = new ToolItem(2, R.drawable.ic_compress_pdf, string2, Wja3o2vx62.getColor(getContext(), R.color.compress_image_background));
            String string3 = getContext().getString(R.string.image_to_pdf);
            C8255OooO0o0.OooOO0o(string3, "getString(...)");
            ToolItem toolItem3 = new ToolItem(3, R.drawable.ic_image_to_pdf, string3, Wja3o2vx62.getColor(getContext(), R.color.image_to_pdf_background));
            String string4 = getContext().getString(R.string.unlock_pdf);
            C8255OooO0o0.OooOO0o(string4, "getString(...)");
            ToolItem toolItem4 = new ToolItem(4, R.drawable.ic_unlock_pdf, string4, Wja3o2vx62.getColor(getContext(), R.color.unlock_pdf_background));
            String string5 = getContext().getString(R.string.pdf_to_image);
            C8255OooO0o0.OooOO0o(string5, "getString(...)");
            ToolItem toolItem5 = new ToolItem(5, R.drawable.ic_pdf_to_images, string5, Wja3o2vx62.getColor(getContext(), R.color.pdf_to_image_background));
            String string6 = getContext().getString(R.string.str_action_view_pdf);
            C8255OooO0o0.OooOO0o(string6, "getString(...)");
            ToolItem toolItem6 = new ToolItem(6, R.drawable.ic_edit_pdf, string6, Wja3o2vx62.getColor(getContext(), R.color.edit_pdf_background));
            String string7 = getContext().getString(R.string.lock_pdf);
            C8255OooO0o0.OooOO0o(string7, "getString(...)");
            List o00Ooo = OooOO0O.o00Ooo(toolItem, toolItem2, toolItem3, toolItem4, toolItem5, toolItem6, new ToolItem(7, R.drawable.ic_lock_pdf, string7, Wja3o2vx62.getColor(getContext(), R.color.lock_pdf_background)));
            getContext();
            recyclerView.setLayoutManager(new GridLayoutManager(4));
            recyclerView.setAdapter(new C7138Wja3o2vx62(o00Ooo, new eyd3OXAZgV(this, 23)));
        }
    }
}
