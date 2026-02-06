package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OOOo00.C4055eyd3OXAZgV;
import oOOO0O0O.o0Ooo0.C5300R7N8DF4OVS;
import oOOO0O0O.o0Ooo0.SJowARcXwM;
import oOOO0O0O.o0Ooo0.cWbN6pumKk;

class TimePickerView extends ConstraintLayout {
    public static final /* synthetic */ int o0000OoO = 0;
    private final ClockFaceView clockFace = ((ClockFaceView) findViewById(R.id.material_clock_face));
    private final ClockHandView clockHandView;
    private final Chip hourView;
    private final Chip minuteView;
    private C5300R7N8DF4OVS onDoubleTapListener;
    private cWbN6pumKk onPeriodChangeListener;
    private SJowARcXwM onSelectionChangeListener;
    private final View.OnClickListener selectionListener;
    private final MaterialButtonToggleGroup toggle;

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(this);
        this.selectionListener = cwbn6pumkk;
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.toggle = materialButtonToggleGroup;
        materialButtonToggleGroup.HISPj7KHQ7(new R7N8DF4OVS(this));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.minuteView = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.hourView = chip2;
        this.clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        C4055eyd3OXAZgV eyd3oxazgv = new C4055eyd3OXAZgV((Object) new GestureDetector(getContext(), new SJowARcXwM(this)), 1);
        chip.setOnTouchListener(eyd3oxazgv);
        chip2.setOnTouchListener(eyd3oxazgv);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(cwbn6pumkk);
        chip2.setOnClickListener(cwbn6pumkk);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            this.hourView.sendAccessibilityEvent(8);
        }
    }
}
