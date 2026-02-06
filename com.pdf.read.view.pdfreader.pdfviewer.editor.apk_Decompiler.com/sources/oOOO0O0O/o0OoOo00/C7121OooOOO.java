package oOOO0O0O.o0oooo00;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.OooOOO  reason: case insensitive filesystem */
public final class C7121OooOOO extends C0372OooOO0o {
    @NotNull
    private AppCompatImageView ivDrag;
    @NotNull
    private AppCompatImageView ivIcon;
    @NotNull
    private AppCompatImageView ivRemove;
    @NotNull
    private final TextView tvDate;
    @NotNull
    private final TextView tvFileSize;
    @NotNull
    private AppCompatTextView tvName;

    public C7121OooOOO(View view) {
        super(view);
        View findViewById = view.findViewById(R.id.tv_name);
        C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
        this.tvName = (AppCompatTextView) findViewById;
        View findViewById2 = view.findViewById(R.id.tvFileDate);
        C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDate = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tvFileSize);
        C8255OooO0o0.OooOO0O(findViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvFileSize = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.item_pdf_remove);
        C8255OooO0o0.OooOO0O(findViewById4, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        this.ivRemove = (AppCompatImageView) findViewById4;
        View findViewById5 = view.findViewById(R.id.item_drag_iv);
        C8255OooO0o0.OooOO0O(findViewById5, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        this.ivDrag = (AppCompatImageView) findViewById5;
        View findViewById6 = view.findViewById(R.id.iv_icon);
        C8255OooO0o0.OooOO0O(findViewById6, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        this.ivIcon = (AppCompatImageView) findViewById6;
    }

    public final TextView BsUTWEAMAI() {
        return this.tvFileSize;
    }

    public final TextView DxDJysLV5r() {
        return this.tvDate;
    }

    public final AppCompatImageView HISPj7KHQ7() {
        return this.ivDrag;
    }

    public final AppCompatTextView R7N8DF4OVS() {
        return this.tvName;
    }

    public final AppCompatImageView Wja3o2vx62() {
        return this.ivIcon;
    }

    public final AppCompatImageView eyd3OXAZgV() {
        return this.ivRemove;
    }
}
