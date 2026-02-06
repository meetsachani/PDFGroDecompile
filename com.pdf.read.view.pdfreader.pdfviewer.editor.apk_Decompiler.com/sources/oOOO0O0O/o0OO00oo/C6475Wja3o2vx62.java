package oOOO0O0O.o0oo00oO;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00ooooo.C3574HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoo.C6409HISPj7KHQ7;
import oOOO0O0O.o0oo00o.C6463OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oo00oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6475Wja3o2vx62 extends Dialog {
    @NotNull
    private EditText edtPage;
    @Nullable
    private final C6409HISPj7KHQ7 listener;
    @NotNull
    private LinearLayout llError;
    @NotNull
    private ConstraintLayout rootView;
    @NotNull
    private TextView tvCancel;
    @NotNull
    private TextView tvOk;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6475Wja3o2vx62(Context context, int i, C6463OooO0Oo oooO0Oo) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        setContentView(R.layout.dialog_go_page);
        this.listener = oooO0Oo;
        View findViewById = findViewById(R.id.rootLayout);
        C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rootView = (ConstraintLayout) findViewById;
        View findViewById2 = findViewById(R.id.et_name);
        C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type android.widget.EditText");
        this.edtPage = (EditText) findViewById2;
        View findViewById3 = findViewById(R.id.ll_error_tip);
        C8255OooO0o0.OooOO0O(findViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.llError = (LinearLayout) findViewById3;
        View findViewById4 = findViewById(R.id.tv_bt_positive);
        C8255OooO0o0.OooOO0O(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.tvOk = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.tv_bt_negative);
        C8255OooO0o0.OooOO0O(findViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvCancel = (TextView) findViewById5;
        EditText editText = this.edtPage;
        editText.setHint("(1-" + i + ")");
        this.tvCancel.setOnClickListener(new cWbN6pumKk(this, 24));
        this.tvOk.setOnClickListener(new C3574HISPj7KHQ7(this, i, 2));
    }

    public static void HISPj7KHQ7(C6475Wja3o2vx62 wja3o2vx62, int i) {
        String obj = wja3o2vx62.edtPage.getText().toString();
        if (!TextUtils.isEmpty(obj) && TextUtils.isDigitsOnly(obj)) {
            try {
                C8255OooO0o0.OooOO0(obj);
                int parseInt = Integer.parseInt(obj);
                if (parseInt > 0 && parseInt <= i) {
                    wja3o2vx62.dismiss();
                    C6409HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx62.listener;
                    if (hISPj7KHQ7 != null) {
                        ((C6463OooO0Oo) hISPj7KHQ7).o0000OO0.Oooo00O(Integer.parseInt(obj) - 1);
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        wja3o2vx62.llError.setVisibility(0);
        C5505OooOOO0.o0000OO0(wja3o2vx62.rootView).start();
    }
}
