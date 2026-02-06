package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.oo0o0Oo;

public final class SJowARcXwM implements C1526OooOo0o {
    public final int o0000OO;
    public final int o0000OO0;
    public final Object o0000OOO;

    public /* synthetic */ SJowARcXwM(Object obj, int i, int i2) {
        this.o0000OOO = obj;
        this.o0000OO0 = i;
        this.o0000OO = i2;
    }

    public oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        int i = oo0o0oo.R7N8DF4OVS(7).Wja3o2vx62;
        View view2 = (View) this.o0000OOO;
        int i2 = this.o0000OO0;
        if (i2 >= 0) {
            view2.getLayoutParams().height = i2 + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.o0000OO + i, view2.getPaddingRight(), view2.getPaddingBottom());
        return oo0o0oo;
    }

    public SJowARcXwM(Context context, XmlResourceParser xmlResourceParser) {
        this.o0000OOO = new ArrayList();
        this.o0000OO = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), OooOO0O.SJowARcXwM);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.o0000OO0 = obtainStyledAttributes.getResourceId(index, this.o0000OO0);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.o0000OO);
                this.o0000OO = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                    new C1403OooO0oo().eyd3OXAZgV((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }

    public SJowARcXwM(int i, View view, int i2) {
        this.o0000OO0 = i;
        this.o0000OOO = view;
        this.o0000OO = i2;
    }
}
