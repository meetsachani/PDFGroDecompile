package oOOO0O0O.o0oooo00;

import android.content.Context;
import android.text.format.Formatter;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import oOOO0O0O.o0o0OO.C6259OyIbF7L6XB;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6415eyd3OXAZgV;
import oOOO0O0O.oO000Ooo.C7226OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7108HISPj7KHQ7 extends C0372OooOO0o {
    @NotNull
    private final C7226OooOo0o binding;

    public C7108HISPj7KHQ7(C7226OooOo0o oooOo0o) {
        super(oooOo0o.HISPj7KHQ7());
        this.binding = oooOo0o;
    }

    public final void HISPj7KHQ7(Context context, MasterDocsEntity masterDocsEntity, C6415eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C7226OooOo0o oooOo0o = this.binding;
        oooOo0o.Wja3o2vx62.setText(masterDocsEntity.getName());
        oooOo0o.eyd3OXAZgV.setText(Formatter.formatShortFileSize(context, masterDocsEntity.getLength()).toString());
        oooOo0o.DxDJysLV5r.setImageDrawable(C8255OooO0o0.Oooo000(context, C6378HISPj7KHQ7.OooOOoo(context, masterDocsEntity.getFilePath())));
        oooOo0o.BsUTWEAMAI.setVisibility(0);
        oooOo0o.R7N8DF4OVS.setText(C8258OooOO0.SJowARcXwM(masterDocsEntity.getLastModified(), "dd/MM/yyyy"));
        boolean isChecked = masterDocsEntity.isChecked();
        AppCompatCheckBox appCompatCheckBox = oooOo0o.HISPj7KHQ7;
        appCompatCheckBox.setChecked(isChecked);
        appCompatCheckBox.setClickable(false);
        appCompatCheckBox.setFocusable(false);
        View view = this.itemView;
        C8255OooO0o0.OooOO0o(view, "itemView");
        HISPj7KHQ7.eyd3OXAZgV(view, new C6259OyIbF7L6XB(masterDocsEntity, context, oooOo0o, eyd3oxazgv, this));
    }
}
