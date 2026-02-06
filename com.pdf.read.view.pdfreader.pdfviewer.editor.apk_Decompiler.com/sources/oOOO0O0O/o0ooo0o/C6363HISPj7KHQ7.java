package oOOO0O0O.o0oOo0o;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.grow.common.utilities.feedback.custom.CustomTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryData;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackSubCategoryData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0oOo0O.C6348eyd3OXAZgV;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.o0oOo0Oo.C6356BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6363HISPj7KHQ7 extends Dialog {
    @Nullable
    private C6348eyd3OXAZgV binding;
    @NotNull
    private final FeedbackCategoryData categories;
    @NotNull
    private final Activity ctx;
    @NotNull
    private final Function2<String, String, Unit> onClickFeedbackCategory;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6363HISPj7KHQ7(Activity activity, FeedbackCategoryData feedbackCategoryData, C6355eyd3OXAZgV eyd3oxazgv) {
        super(activity, R.style.LibCommonDialog);
        C8255OooO0o0.OooOOO0(activity, "ctx");
        this.ctx = activity;
        this.categories = feedbackCategoryData;
        this.onClickFeedbackCategory = eyd3oxazgv;
    }

    public static Unit HISPj7KHQ7(C6363HISPj7KHQ7 hISPj7KHQ7, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "title");
        C8255OooO0o0.OooOOO0(str2, "id");
        hISPj7KHQ7.onClickFeedbackCategory.invoke(str, str2);
        hISPj7KHQ7.dismiss();
        return Unit.INSTANCE;
    }

    public final void onCreate(Bundle bundle) {
        RecyclerView recyclerView;
        CustomTextView customTextView;
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            C3038OoooO.OooOO0o(window, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(80);
        }
        Window window3 = getWindow();
        WindowManager.LayoutParams attributes = window3 != null ? window3.getAttributes() : null;
        C8255OooO0o0.OooOO0O(attributes, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        attributes.y = (int) ((((float) 10) * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setAttributes(attributes);
        }
        View inflate = getLayoutInflater().inflate(R.layout.dialog_help, (ViewGroup) null, false);
        int i = R.id.rvHelpDialog;
        RecyclerView recyclerView2 = (RecyclerView) HISPj7KHQ7.OooOO0o(R.id.rvHelpDialog, inflate);
        if (recyclerView2 != null) {
            i = R.id.title;
            CustomTextView customTextView2 = (CustomTextView) HISPj7KHQ7.OooOO0o(R.id.title, inflate);
            if (customTextView2 != null) {
                C6348eyd3OXAZgV eyd3oxazgv = new C6348eyd3OXAZgV((CardView) inflate, recyclerView2, customTextView2);
                this.binding = eyd3oxazgv;
                CardView HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
                if (HISPj7KHQ7 != null) {
                    setContentView(HISPj7KHQ7);
                }
                C6348eyd3OXAZgV eyd3oxazgv2 = this.binding;
                if (!(eyd3oxazgv2 == null || (customTextView = eyd3oxazgv2.Wja3o2vx62) == null)) {
                    customTextView.setText(getContext().getResources().getString(R.string.lib_feedback_please_select));
                }
                C6348eyd3OXAZgV eyd3oxazgv3 = this.binding;
                if (eyd3oxazgv3 != null && (recyclerView = eyd3oxazgv3.HISPj7KHQ7) != null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager());
                    Activity activity = this.ctx;
                    ArrayList<FeedbackSubCategoryData> subCategories = this.categories.getSubCategories();
                    if (subCategories == null) {
                        subCategories = new ArrayList<>();
                    }
                    recyclerView.setAdapter(new C6356BsUTWEAMAI(activity, subCategories, new C4056HISPj7KHQ7(this, 3)));
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
