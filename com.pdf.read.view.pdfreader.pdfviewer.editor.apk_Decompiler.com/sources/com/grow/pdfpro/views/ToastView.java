package com.grow.pdfpro.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public class ToastView extends FrameLayout {
    private AppCompatTextView tvToast = ((AppCompatTextView) findViewById(R.id.bottomToastTv));

    public ToastView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.layout_toast_view, this, true);
    }

    public void setTvToast(int i) {
        this.tvToast.setText(i);
    }
}
