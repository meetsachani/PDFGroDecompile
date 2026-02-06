package oOOO0O0O.o0oooo0o;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ToolItem;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7137HISPj7KHQ7 extends C0372OooOO0o {
    public final /* synthetic */ C7138Wja3o2vx62 Wja3o2vx62;
    @NotNull
    private final View background;
    @NotNull
    private final ImageView icon;
    @NotNull
    private final TextView label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7137HISPj7KHQ7(C7138Wja3o2vx62 wja3o2vx62, View view) {
        super(view);
        this.Wja3o2vx62 = wja3o2vx62;
        View findViewById = view.findViewById(R.id.toolIcon);
        C8255OooO0o0.OooOO0o(findViewById, "findViewById(...)");
        this.icon = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.toolLabel);
        C8255OooO0o0.OooOO0o(findViewById2, "findViewById(...)");
        this.label = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.iconBackground);
        C8255OooO0o0.OooOO0o(findViewById3, "findViewById(...)");
        this.background = findViewById3;
    }

    public final void HISPj7KHQ7(ToolItem toolItem) {
        C8255OooO0o0.OooOOO0(toolItem, "tool");
        this.icon.setImageResource(toolItem.getIconResId());
        this.label.setText(toolItem.getLabel());
        this.background.setBackgroundTintList(ColorStateList.valueOf(toolItem.getBackgroundColor()));
        View view = this.itemView;
        C8255OooO0o0.OooOO0o(view, "itemView");
        HISPj7KHQ7.eyd3OXAZgV(view, new C2516DxDJysLV5r(25, this.Wja3o2vx62, toolItem));
    }
}
