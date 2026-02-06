package oOOO0O0O.o0oOoOo;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0oo0O.C6477HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6390eyd3OXAZgV extends C6477HISPj7KHQ7 {
    @NotNull
    private AppCompatImageView imgPhoto;
    @NotNull
    private AppCompatImageView imgRemove;
    @Nullable
    private FrameLayout loadingView;
    @NotNull
    private AppCompatTextView tvNumber;

    public C6390eyd3OXAZgV(View view) {
        super(view);
        View findViewById = view.findViewById(R.id.pageIv);
        C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        this.imgPhoto = (AppCompatImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.removeIv);
        C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        this.imgRemove = (AppCompatImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.pageIndex);
        C8255OooO0o0.OooOO0O(findViewById3, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
        this.tvNumber = (AppCompatTextView) findViewById3;
        this.loadingView = (FrameLayout) view.findViewById(R.id.progressFl);
    }

    public final AppCompatTextView BsUTWEAMAI() {
        return this.tvNumber;
    }

    public final AppCompatImageView DxDJysLV5r() {
        return this.imgRemove;
    }

    public final AppCompatImageView eyd3OXAZgV() {
        return this.imgPhoto;
    }
}
