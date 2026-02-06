package com.grow.pdfpro.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;

public class ItemSelectSort extends LinearLayout {
    public final Context o0000OO;
    public final ImageView o0000OO0 = ((ImageView) findViewById(R.id.itemSelectSort_img));
    public final TextView o0000OOO = ((TextView) findViewById(R.id.itemSelectSort_tvTitle));

    public ItemSelectSort(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0000OO = context;
        LayoutInflater.from(context).inflate(R.layout.item_select_sort, this, true);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.R7N8DF4OVS);
            int resourceId = obtainStyledAttributes.getResourceId(0, 2131231625);
            if (resourceId > 0) {
                ((ImageView) findViewById(R.id.itemSelectSort_img)).setImageResource(resourceId);
            }
            String string = obtainStyledAttributes.getString(1);
            if (string != null) {
                ((TextView) findViewById(R.id.itemSelectSort_tvTitle)).setText(string);
            }
            obtainStyledAttributes.recycle();
        }
        setClickable(true);
        setFocusable(true);
    }

    public void setImgSort(int i) {
        this.o0000OO0.setImageResource(i);
    }

    public void setText(String str) {
        this.o0000OOO.setText(str);
    }

    public void setTextColorSort(int i) {
        this.o0000OOO.setTextColor(Wja3o2vx62.getColor(this.o0000OO, i));
    }
}
