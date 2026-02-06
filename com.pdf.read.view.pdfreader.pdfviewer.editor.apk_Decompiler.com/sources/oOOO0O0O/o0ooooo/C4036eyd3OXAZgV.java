package oOOO0O0O.o0OOOOo;

import android.animation.StateListAnimator;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.cWbN6pumKk;
import com.five_corp.ad.internal.view.a;
import com.five_corp.ad.internal.view.b;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0OO.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0OOOOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4036eyd3OXAZgV extends LinearLayout {
    public final b o0000OO;
    public final a o0000OO0;

    public C4036eyd3OXAZgV(Activity activity, ArrayList arrayList, R7N8DF4OVS r7n8df4ovs, R7N8DF4OVS r7n8df4ovs2) {
        super(activity);
        this.o0000OO = r7n8df4ovs2;
        setOrientation(1);
        int a = r7n8df4ovs.a(8);
        setPadding(a, a, a, a);
        setBackgroundColor(-1);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(pair, 13);
            TextView textView = new TextView(activity);
            int a2 = r7n8df4ovs.a(8);
            int a3 = r7n8df4ovs.a(16);
            textView.setPadding(a3, a2, a3, a2);
            textView.setText((String) pair.first);
            textView.setTextColor(-16777216);
            textView.setGravity(17);
            textView.setOnClickListener(cwbn6pumkk);
            textView.setClickable(true);
            textView.setFocusable(true);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
            shapeDrawable.getPaint().setColor(-1);
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(-3355444), shapeDrawable, (Drawable) null));
            addView(textView);
        }
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, r7n8df4ovs.a(5)));
        addView(view);
        String string = activity.getString(17039360);
        cWbN6pumKk cwbn6pumkk2 = new cWbN6pumKk(this, 14);
        Button button = new Button(activity);
        button.setText(string);
        button.setTextColor(-16777216);
        button.setOnClickListener(cwbn6pumkk2);
        button.setStateListAnimator((StateListAnimator) null);
        button.setElevation(0.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius((float) r7n8df4ovs.a(8));
        gradientDrawable.setStroke(r7n8df4ovs.a(2), -3355444);
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(-3355444), gradientDrawable, (Drawable) null));
        addView(button);
    }
}
