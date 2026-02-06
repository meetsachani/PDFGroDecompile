package oOOO0O0O.o0Oo0OOo;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooO0oo  reason: case insensitive filesystem */
public final class C4597OooO0oo extends C0372OooOO0o {
    public final /* synthetic */ C4603OooOOOo Wja3o2vx62;
    /* access modifiers changed from: private */
    public final ImageView iconView;
    /* access modifiers changed from: private */
    public final TextView mainTextView;
    /* access modifiers changed from: private */
    public final TextView subTextView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4597OooO0oo(C4603OooOOOo oooOOOo, View view) {
        super(view);
        this.Wja3o2vx62 = oooOOOo;
        if (C4650Oooo0o0.HISPj7KHQ7 < 26) {
            view.setFocusable(true);
        }
        this.mainTextView = (TextView) view.findViewById(R.id.exo_main_text);
        this.subTextView = (TextView) view.findViewById(R.id.exo_sub_text);
        this.iconView = (ImageView) view.findViewById(R.id.exo_icon);
        view.setOnClickListener(new cWbN6pumKk(this, 17));
    }
}
