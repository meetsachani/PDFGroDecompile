package oOOO0O0O.o0oooo00;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6415eyd3OXAZgV;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO000Ooo.C7226OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7127Wja3o2vx62 extends OooO0OO {
    @NotNull
    private final Context context;
    @NotNull
    private ArrayList<MasterDocsEntity> filteredData = new ArrayList<>(this.originalData);
    private boolean isSelectedAll;
    @NotNull
    private final C6415eyd3OXAZgV listener;
    @NotNull
    private ArrayList<MasterDocsEntity> operationData = new ArrayList<>(this.originalData);
    @NotNull
    private ArrayList<MasterDocsEntity> originalData;

    public C7127Wja3o2vx62(Context context2, ArrayList arrayList, C3471R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(arrayList, "originalData");
        this.context = context2;
        this.originalData = arrayList;
        this.listener = r7n8df4ovs;
    }

    public final ArrayList HISPj7KHQ7() {
        ArrayList<MasterDocsEntity> arrayList = this.operationData;
        ArrayList arrayList2 = new ArrayList();
        for (T next : arrayList) {
            if (((MasterDocsEntity) next).isChecked()) {
                arrayList2.add(next);
            }
        }
        return new ArrayList(arrayList2);
    }

    public final void Wja3o2vx62(ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(arrayList, "newList");
        this.filteredData = arrayList;
        notifyDataSetChanged();
    }

    public final int getItemCount() {
        return this.filteredData.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C7108HISPj7KHQ7 hISPj7KHQ7 = (C7108HISPj7KHQ7) oooOO0o;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "holder");
        MasterDocsEntity masterDocsEntity = this.filteredData.get(i);
        C8255OooO0o0.OooOO0o(masterDocsEntity, "get(...)");
        hISPj7KHQ7.HISPj7KHQ7(this.context, masterDocsEntity, this.listener);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_pdf_list, viewGroup, false);
        int i2 = R.id.cb_selection;
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) HISPj7KHQ7.OooOO0o(R.id.cb_selection, inflate);
        if (appCompatCheckBox != null) {
            i2 = R.id.clMainContent;
            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clMainContent, inflate)) != null) {
                i2 = R.id.fileNameTv;
                TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.fileNameTv, inflate);
                if (textView != null) {
                    i2 = R.id.fileSizeTv;
                    TextView textView2 = (TextView) HISPj7KHQ7.OooOO0o(R.id.fileSizeTv, inflate);
                    if (textView2 != null) {
                        i2 = R.id.imgFile;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgFile, inflate);
                        if (appCompatImageView != null) {
                            i2 = R.id.ivDot;
                            if (((ImageView) HISPj7KHQ7.OooOO0o(R.id.ivDot, inflate)) != null) {
                                i2 = R.id.llSelection;
                                LinearLayout linearLayout = (LinearLayout) HISPj7KHQ7.OooOO0o(R.id.llSelection, inflate);
                                if (linearLayout != null) {
                                    i2 = R.id.llText;
                                    if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.llText, inflate)) != null) {
                                        i2 = R.id.optionMenu;
                                        if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.optionMenu, inflate)) != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                            i2 = R.id.tvFileModified;
                                            TextView textView3 = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvFileModified, inflate);
                                            if (textView3 != null) {
                                                i2 = R.id.view_edit;
                                                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.view_edit, inflate)) != null) {
                                                    return new C7108HISPj7KHQ7(new C7226OooOo0o(constraintLayout, appCompatCheckBox, textView, textView2, appCompatImageView, linearLayout, textView3));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
