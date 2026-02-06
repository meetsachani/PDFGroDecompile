package oOOO0O0O.o0Oo0OOo;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooO  reason: case insensitive filesystem */
public final class C4589OooO extends OooO0OO {
    public final /* synthetic */ C4603OooOOOo HISPj7KHQ7;
    private final Drawable[] iconIds;
    private final String[] mainTexts;
    private final String[] subTexts;

    public C4589OooO(C4603OooOOOo oooOOOo, String[] strArr, Drawable[] drawableArr) {
        this.HISPj7KHQ7 = oooOOOo;
        this.mainTexts = strArr;
        this.subTexts = new String[strArr.length];
        this.iconIds = drawableArr;
    }

    public final void HISPj7KHQ7(int i, String str) {
        this.subTexts[i] = str;
    }

    public final int getItemCount() {
        return this.mainTexts.length;
    }

    public final long getItemId(int i) {
        return (long) i;
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C4597OooO0oo oooO0oo = (C4597OooO0oo) oooOO0o;
        oooO0oo.mainTextView.setText(this.mainTexts[i]);
        if (this.subTexts[i] == null) {
            oooO0oo.subTextView.setVisibility(8);
        } else {
            oooO0oo.subTextView.setText(this.subTexts[i]);
        }
        if (this.iconIds[i] == null) {
            oooO0oo.iconView.setVisibility(8);
        } else {
            oooO0oo.iconView.setImageDrawable(this.iconIds[i]);
        }
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C4603OooOOOo oooOOOo = this.HISPj7KHQ7;
        return new C4597OooO0oo(oooOOOo, LayoutInflater.from(oooOOOo.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
    }
}
