package oOOO0O0O.o0oooo00;

import android.content.Context;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeReorderActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import oOOO0O0O.OoooO0.o0000O0;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0OOOo00.C4055eyd3OXAZgV;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6408DxDJysLV5r;
import oOOO0O0O.o0oOoo.C6411R7N8DF4OVS;
import oOOO0O0O.o0oOoo.C6413Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo00.OooOOOO  reason: case insensitive filesystem */
public final class C7123OooOOOO extends OooO0OO implements C6413Wja3o2vx62 {
    @Nullable
    private ArrayList<MasterDocsEntity> FileHolderModels;
    @Nullable
    private C6408DxDJysLV5r listener;
    @Nullable
    private MergeReorderActivity mActivity;
    @NotNull
    private C6411R7N8DF4OVS mDragStartListener;

    public C7123OooOOOO(MergeReorderActivity mergeReorderActivity, C6411R7N8DF4OVS r7n8df4ovs, ArrayList arrayList, C3471R7N8DF4OVS r7n8df4ovs2) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "mDragStartListener");
        this.mActivity = mergeReorderActivity;
        this.mDragStartListener = r7n8df4ovs;
        this.FileHolderModels = arrayList;
        this.listener = r7n8df4ovs2;
    }

    public final void HISPj7KHQ7(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "motionEvent");
        if (motionEvent.getActionMasked() == 0) {
            this.mDragStartListener.getClass();
        }
    }

    public final void Wja3o2vx62(C7121OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooOOO, "holder");
        C6408DxDJysLV5r dxDJysLV5r = this.listener;
        if (dxDJysLV5r != null) {
            MergeReorderActivity.OooO0o0((MergeReorderActivity) ((C3471R7N8DF4OVS) dxDJysLV5r).o0000OO, oooOOO.getAdapterPosition());
        }
    }

    public final void eyd3OXAZgV(int i, int i2) {
        Collections.swap(this.FileHolderModels, i, i2);
        notifyItemMoved(i, i2);
    }

    public final int getItemCount() {
        ArrayList<MasterDocsEntity> arrayList = this.FileHolderModels;
        if (arrayList == null) {
            return 0;
        }
        C8255OooO0o0.OooOO0(arrayList);
        return arrayList.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C7121OooOOO oooOOO = (C7121OooOOO) oooOO0o;
        C8255OooO0o0.OooOOO0(oooOOO, "holder");
        Context context = oooOOO.Wja3o2vx62().getContext();
        ArrayList<MasterDocsEntity> arrayList = this.FileHolderModels;
        C8255OooO0o0.OooOO0(arrayList);
        MasterDocsEntity masterDocsEntity = arrayList.get(i);
        C8255OooO0o0.OooOO0o(masterDocsEntity, "get(...)");
        MasterDocsEntity masterDocsEntity2 = masterDocsEntity;
        oooOOO.R7N8DF4OVS().setText(masterDocsEntity2.getName());
        TextView DxDJysLV5r = oooOOO.DxDJysLV5r();
        String format = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date(masterDocsEntity2.getLastModified()));
        if (format == null) {
            format = "Unknown date";
        }
        DxDJysLV5r.setText(format);
        if (masterDocsEntity2.getFilePath() != null) {
            AppCompatImageView Wja3o2vx62 = oooOOO.Wja3o2vx62();
            C8255OooO0o0.OooOO0(context);
            int i2 = C6378HISPj7KHQ7.HISPj7KHQ7;
            Wja3o2vx62.setImageDrawable(C8255OooO0o0.Oooo000(context, C6378HISPj7KHQ7.OooOOoo(context, masterDocsEntity2.getFilePath().toString())));
        } else {
            oooOOO.Wja3o2vx62().setImageDrawable(Wja3o2vx62.getDrawable(context, R.drawable.ic_img_pdf));
        }
        long length = masterDocsEntity2.getLength();
        TextView BsUTWEAMAI = oooOOO.BsUTWEAMAI();
        String formatFileSize = Formatter.formatFileSize(this.mActivity, length);
        C8255OooO0o0.OooOO0o(formatFileSize, "formatFileSize(...)");
        BsUTWEAMAI.setText(C8337OooOOo0.o00oO0o(formatFileSize, ",", ".", false));
        oooOOO.HISPj7KHQ7().setOnTouchListener(new C4055eyd3OXAZgV(this, oooOOO));
        oooOOO.eyd3OXAZgV().setOnClickListener(new o0000O0(this, masterDocsEntity2, oooOOO));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_pdf_merge, viewGroup, false);
        C8255OooO0o0.OooOO0o(inflate, "inflate(...)");
        return new C7121OooOOO(inflate);
    }
}
