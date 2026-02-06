package oOOO0O0O.oO000oo0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO000Ooo.C7221OooOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class cWbN6pumKk extends OooO0OO {
    @NotNull
    private ArrayList<AppLanguageModel> defaultLanguageList;
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<String, Unit> mCallback;
    /* access modifiers changed from: private */
    @NotNull
    public final Context mContext;
    @Nullable
    private AppLanguageModel selectedLanguage;

    public cWbN6pumKk(Context context, ArrayList arrayList, AppLanguageModel appLanguageModel, C7252HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        C8255OooO0o0.OooOOO0(arrayList, "defaultLanguageList");
        this.mContext = context;
        this.defaultLanguageList = arrayList;
        this.selectedLanguage = appLanguageModel;
        this.mCallback = hISPj7KHQ7;
    }

    public final void BsUTWEAMAI(AppLanguageModel appLanguageModel) {
        this.selectedLanguage = appLanguageModel;
    }

    public final AppLanguageModel DxDJysLV5r() {
        return this.selectedLanguage;
    }

    public final void R7N8DF4OVS(ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(arrayList, "list");
        this.defaultLanguageList = arrayList;
        notifyDataSetChanged();
    }

    public final void cWbN6pumKk(AppLanguageModel appLanguageModel) {
        this.selectedLanguage = appLanguageModel;
        notifyDataSetChanged();
    }

    public final ArrayList eyd3OXAZgV() {
        return this.defaultLanguageList;
    }

    public final int getItemCount() {
        return this.defaultLanguageList.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C7253R7N8DF4OVS r7n8df4ovs = (C7253R7N8DF4OVS) oooOO0o;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "holder");
        r7n8df4ovs.HISPj7KHQ7(i, this.defaultLanguageList);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_app_language, viewGroup, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.languageName, inflate);
        if (appCompatTextView != null) {
            return new C7253R7N8DF4OVS(this, new C7221OooOOo(constraintLayout, appCompatTextView));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(R.id.languageName)));
    }
}
