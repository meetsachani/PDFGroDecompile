package com.artifex.sonui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

public class SOFileGrid extends GridView implements AdapterView.OnItemClickListener {
    private Listener a;

    public interface Listener {
        void a(int i);
    }

    public SOFileGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
    }

    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Listener listener = this.a;
        if (listener != null) {
            listener.a(i);
        }
    }

    public void setListener(Listener listener) {
        this.a = listener;
    }
}
