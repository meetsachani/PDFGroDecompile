package oOOO0O0O.o0oOoOo;

import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOoOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6385BsUTWEAMAI extends C0372OooOO0o {
    @NotNull
    private final AppCompatCheckBox checkBox;
    @NotNull
    private final AppCompatImageView imgThumbnail;
    @NotNull
    private final AppCompatImageView ivBorder;
    @NotNull
    private final AppCompatTextView tvPageNumber;

    public C6385BsUTWEAMAI(View view) {
        super(view);
        View findViewById = view.findViewById(R.id.item_icon);
        C8255OooO0o0.OooOO0o(findViewById, "findViewById(...)");
        this.imgThumbnail = (AppCompatImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.pdf_select_foreground);
        C8255OooO0o0.OooOO0o(findViewById2, "findViewById(...)");
        this.ivBorder = (AppCompatImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.page_count);
        C8255OooO0o0.OooOO0o(findViewById3, "findViewById(...)");
        this.tvPageNumber = (AppCompatTextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.check_view);
        C8255OooO0o0.OooOO0o(findViewById4, "findViewById(...)");
        this.checkBox = (AppCompatCheckBox) findViewById4;
    }

    public final AppCompatTextView DxDJysLV5r() {
        return this.tvPageNumber;
    }

    public final AppCompatCheckBox HISPj7KHQ7() {
        return this.checkBox;
    }

    public final AppCompatImageView Wja3o2vx62() {
        return this.imgThumbnail;
    }

    public final AppCompatImageView eyd3OXAZgV() {
        return this.ivBorder;
    }
}
