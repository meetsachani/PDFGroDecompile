package oOOO0O0O.oO0OoOoO;

import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import java.text.SimpleDateFormat;
import java.util.Date;
import oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI;
import oOOO0O0O.oO0OO0oo.C7776cWbN6pumKk;
import oOOO0O0O.oO0OOo0o.C7875DxDJysLV5r;
import oOOO0O0O.oO0OOo0o.C7876HISPj7KHQ7;
import oOOO0O0O.oO0OOo0o.C7878eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0OoOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7979BsUTWEAMAI extends C7878eyd3OXAZgV implements C7771BsUTWEAMAI {
    public String o000;
    public String o000O0;
    public String o000O00;
    public Date o000O000;
    public String o000O00O;
    public boolean o000O0O;
    public String o000O0O0;
    public String o000O0Oo;
    public SharedPreferences o000O0o;
    public String o000O0o0;
    public String o000OO0O;
    public String o000Oo0;
    public TextView o000OoO;
    public SimpleDateFormat o000Ooo;

    public final int BsUTWEAMAI(C7776cWbN6pumKk cwbn6pumkk, boolean z) {
        if (z) {
            this.o0000OOo.setText(this.o000O0Oo);
            if (this.o000O000 != null) {
                OooO0O0(new Date());
            }
        } else {
            this.o0000OOo.setText(this.o000OO0O);
        }
        ImageView imageView = this.o0000Oo;
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0);
        }
        imageView.setVisibility(8);
        return this.o0000oOO;
    }

    public final void OooO00o(int i) {
        this.o000OoO.setTextColor((16777215 & i) | -872415232);
        this.o0000o0o = true;
        this.o0000OOo.setTextColor(i);
        C7876HISPj7KHQ7 hISPj7KHQ7 = this.o0000o0;
        if (hISPj7KHQ7 != null) {
            ((Paint) hISPj7KHQ7.o0000OO).setColor(i);
            this.o0000Oo0.invalidateDrawable(this.o0000o0);
        }
        C7875DxDJysLV5r dxDJysLV5r = this.o0000o0O;
        if (dxDJysLV5r != null) {
            ((Paint) dxDJysLV5r.o0000OO).setColor(i);
            this.o0000Oo.invalidateDrawable(this.o0000o0O);
        }
    }

    public final void OooO0O0(Date date) {
        this.o000O000 = date;
        this.o000OoO.setText(this.o000Ooo.format(date));
        SharedPreferences sharedPreferences = this.o000O0o;
        if (sharedPreferences != null && !isInEditMode()) {
            sharedPreferences.edit().putLong(this.o000, date.getTime()).apply();
        }
    }

    public final void SJowARcXwM(C7776cWbN6pumKk cwbn6pumkk, RefreshState refreshState, RefreshState refreshState2) {
        ImageView imageView = this.o0000Oo0;
        int i = C7980DxDJysLV5r.HISPj7KHQ7[refreshState2.ordinal()];
        boolean z = this.o000O0O;
        int i2 = 8;
        TextView textView = this.o000OoO;
        switch (i) {
            case 1:
                if (z) {
                    i2 = 0;
                }
                textView.setVisibility(i2);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.o0000OOo.setText(this.o000O00);
                imageView.setVisibility(8);
                return;
            case 5:
                this.o0000OOo.setText(this.o000O0);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.o0000OOo.setText(this.o000O0o0);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                if (z) {
                    i2 = 4;
                }
                textView.setVisibility(i2);
                this.o0000OOo.setText(this.o000O00O);
                return;
            default:
                return;
        }
        this.o0000OOo.setText(this.o000Oo0);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }
}
