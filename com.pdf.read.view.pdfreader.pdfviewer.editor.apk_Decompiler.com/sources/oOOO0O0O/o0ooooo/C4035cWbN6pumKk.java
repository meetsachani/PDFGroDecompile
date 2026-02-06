package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.five_corp.ad.internal.layouter.k;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.DxDJysLV5r;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OOOOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4035cWbN6pumKk extends FrameLayout implements k {
    public final C4033SJowARcXwM o0000OO;
    public final TextView o0000OO0;
    public final float o0000OOO;
    public final C4017HISPj7KHQ7 o0000OOo;

    public C4035cWbN6pumKk(Context context, BsUTWEAMAI bsUTWEAMAI, int i, C4017HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        float f;
        this.o0000OOo = hISPj7KHQ7;
        C4033SJowARcXwM sJowARcXwM = new C4033SJowARcXwM(context, bsUTWEAMAI, hISPj7KHQ7);
        this.o0000OO = sJowARcXwM;
        addView(sJowARcXwM, new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(context);
        this.o0000OO0 = textView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        textView.setTextSize(0, ((float) getHeight()) * 0.8f);
        textView.setTextColor(Wja3o2vx62.eyd3OXAZgV((String) bsUTWEAMAI.o0000Oo0));
        textView.setSingleLine();
        addView(textView, layoutParams);
        if (i >= 100000) {
            f = 0.5f;
        } else if (i >= 10000) {
            f = 0.65f;
        } else {
            this.o0000OOO = 0.8f;
            return;
        }
        this.o0000OOO = f;
    }

    public final void a(DxDJysLV5r dxDJysLV5r) {
        TextView textView = this.o0000OO0;
        Locale locale = Locale.ENGLISH;
        StringBuilder sb = new StringBuilder();
        sb.append(dxDJysLV5r.Wja3o2vx62 / 1000);
        textView.setText(sb.toString());
        C4033SJowARcXwM sJowARcXwM = this.o0000OO;
        sJowARcXwM.getClass();
        sJowARcXwM.o0000OOo = dxDJysLV5r.DxDJysLV5r;
        sJowARcXwM.invalidate();
        invalidate();
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        try {
            this.o0000OO0.setTextSize(0, ((float) getHeight()) * this.o0000OOO);
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            Iterator it2 = this.o0000OOo.OooO0O0.OooOOOo().iterator();
            while (it2.hasNext()) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
                C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ7.Wja3o2vx62, stackTraceString, hISPj7KHQ7.HISPj7KHQ7);
            }
        }
    }
}
