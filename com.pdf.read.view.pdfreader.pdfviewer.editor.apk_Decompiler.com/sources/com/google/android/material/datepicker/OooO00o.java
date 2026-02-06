package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.cWbN6pumKk;
import com.google.android.material.internal.CheckableImageButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000O.SJowARcXwM;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000Oooo.o00000;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.o0OoOOO.C5041eyd3OXAZgV;
import oOOO0O0O.o0OoOOO0.C5042HISPj7KHQ7;
import oOOO0O0O.o0OoOOoO.C5067OooO0O0;
import oOOO0O0O.o0OoOOoO.C5071OooO0o0;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o<S> extends cWbN6pumKk {
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
    private static final String DATE_SELECTOR_KEY = "DATE_SELECTOR_KEY";
    private static final String DAY_VIEW_DECORATOR_KEY = "DAY_VIEW_DECORATOR_KEY";
    private static final String INPUT_MODE_KEY = "INPUT_MODE_KEY";
    private static final String NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY";
    private static final String NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY";
    private static final String NEGATIVE_BUTTON_TEXT_KEY = "NEGATIVE_BUTTON_TEXT_KEY";
    private static final String NEGATIVE_BUTTON_TEXT_RES_ID_KEY = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
    private static final String OVERRIDE_THEME_RES_ID = "OVERRIDE_THEME_RES_ID";
    private static final String POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY";
    private static final String POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY";
    private static final String POSITIVE_BUTTON_TEXT_KEY = "POSITIVE_BUTTON_TEXT_KEY";
    private static final String POSITIVE_BUTTON_TEXT_RES_ID_KEY = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
    private static final String TITLE_TEXT_KEY = "TITLE_TEXT_KEY";
    private static final String TITLE_TEXT_RES_ID_KEY = "TITLE_TEXT_RES_ID_KEY";
    @Nullable
    private C5165SJowARcXwM background;
    private MaterialCalendar<S> calendar;
    @Nullable
    private CalendarConstraints calendarConstraints;
    /* access modifiers changed from: private */
    public Button confirmButton;
    @Nullable
    private DateSelector<S> dateSelector;
    @Nullable
    private DayViewDecorator dayViewDecorator;
    private boolean edgeToEdgeEnabled;
    @Nullable
    private CharSequence fullTitleText;
    private boolean fullscreen;
    private TextView headerSelectionText;
    private TextView headerTitleTextView;
    private CheckableImageButton headerToggleButton;
    private int inputMode;
    private CharSequence negativeButtonContentDescription;
    private int negativeButtonContentDescriptionResId;
    private CharSequence negativeButtonText;
    private int negativeButtonTextResId;
    private final LinkedHashSet<DialogInterface.OnCancelListener> onCancelListeners = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnDismissListener> onDismissListeners = new LinkedHashSet<>();
    /* access modifiers changed from: private */
    public final LinkedHashSet<View.OnClickListener> onNegativeButtonClickListeners = new LinkedHashSet<>();
    /* access modifiers changed from: private */
    public final LinkedHashSet<Object> onPositiveButtonClickListeners = new LinkedHashSet<>();
    private int overrideThemeResId;
    private C5071OooO0o0 pickerFragment;
    private CharSequence positiveButtonContentDescription;
    private int positiveButtonContentDescriptionResId;
    private CharSequence positiveButtonText;
    private int positiveButtonTextResId;
    @Nullable
    private CharSequence singleLineTitleText;
    private CharSequence titleText;
    private int titleTextResId;

    public static /* synthetic */ void BsUTWEAMAI(OooO00o oooO00o) {
        oooO00o.confirmButton.setEnabled(oooO00o.OyIbF7L6XB().o000oOoO());
        oooO00o.headerToggleButton.toggle();
        int i = 1;
        if (oooO00o.inputMode == 1) {
            i = 0;
        }
        oooO00o.inputMode = i;
        oooO00o.OooO0o0(oooO00o.headerToggleButton);
        oooO00o.OooO0OO();
    }

    public static int OooO00o(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Month month = new Month(C5075OooOO0O.R7N8DF4OVS());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding);
        int i = month.o0000OOO;
        int i2 = dimensionPixelSize * i;
        return ((i - 1) * dimensionPixelOffset2) + i2 + (dimensionPixelOffset * 2);
    }

    public static boolean OooO0O0(int i, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C8255OooO0o0.OoooOO0(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [androidx.fragment.app.Fragment, oOOO0O0O.o0OoOOoO.OooO0Oo] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0OO() {
        /*
            r8 = this;
            android.content.Context r0 = r8.requireContext()
            int r1 = r8.overrideThemeResId
            if (r1 == 0) goto L_0x0009
            goto L_0x0011
        L_0x0009:
            com.google.android.material.datepicker.DateSelector r1 = r8.OyIbF7L6XB()
            int r1 = r1.OooO0oo(r0)
        L_0x0011:
            com.google.android.material.datepicker.DateSelector r0 = r8.OyIbF7L6XB()
            com.google.android.material.datepicker.CalendarConstraints r2 = r8.calendarConstraints
            com.google.android.material.datepicker.DayViewDecorator r3 = r8.dayViewDecorator
            com.google.android.material.datepicker.MaterialCalendar r4 = new com.google.android.material.datepicker.MaterialCalendar
            r4.<init>()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = "THEME_RES_ID_KEY"
            r5.putInt(r6, r1)
            java.lang.String r7 = "GRID_SELECTOR_KEY"
            r5.putParcelable(r7, r0)
            java.lang.String r0 = "CALENDAR_CONSTRAINTS_KEY"
            r5.putParcelable(r0, r2)
            java.lang.String r7 = "DAY_VIEW_DECORATOR_KEY"
            r5.putParcelable(r7, r3)
            java.lang.String r3 = "CURRENT_MONTH_KEY"
            com.google.android.material.datepicker.Month r2 = r2.OooO0o0()
            r5.putParcelable(r3, r2)
            r4.setArguments(r5)
            r8.calendar = r4
            int r2 = r8.inputMode
            r3 = 1
            if (r2 != r3) goto L_0x0069
            com.google.android.material.datepicker.DateSelector r2 = r8.OyIbF7L6XB()
            com.google.android.material.datepicker.CalendarConstraints r4 = r8.calendarConstraints
            oOOO0O0O.o0OoOOoO.OooO0Oo r5 = new oOOO0O0O.o0OoOOoO.OooO0Oo
            r5.<init>()
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            r7.putInt(r6, r1)
            java.lang.String r1 = "DATE_SELECTOR_KEY"
            r7.putParcelable(r1, r2)
            r7.putParcelable(r0, r4)
            r5.setArguments(r7)
            r4 = r5
        L_0x0069:
            r8.pickerFragment = r4
            android.widget.TextView r0 = r8.headerTitleTextView
            int r1 = r8.inputMode
            r2 = 2
            if (r1 != r3) goto L_0x0081
            android.content.res.Resources r1 = r8.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            if (r1 != r2) goto L_0x0081
            java.lang.CharSequence r1 = r8.singleLineTitleText
            goto L_0x0083
        L_0x0081:
            java.lang.CharSequence r1 = r8.fullTitleText
        L_0x0083:
            r0.setText(r1)
            com.google.android.material.datepicker.DateSelector r0 = r8.OyIbF7L6XB()
            android.content.Context r1 = r8.getContext()
            java.lang.String r0 = r0.OooOo0o(r1)
            r8.OooO0Oo(r0)
            androidx.fragment.app.OooOO0O r0 = r8.getChildFragmentManager()
            r0.getClass()
            androidx.fragment.app.HISPj7KHQ7 r1 = new androidx.fragment.app.HISPj7KHQ7
            r1.<init>((androidx.fragment.app.OooOO0O) r0)
            oOOO0O0O.o0OoOOoO.OooO0o0 r0 = r8.pickerFragment
            r3 = 2131363104(0x7f0a0520, float:1.8346007E38)
            r4 = 0
            r1.eyd3OXAZgV(r3, r0, r4, r2)
            r1.cWbN6pumKk()
            oOOO0O0O.o0OoOOoO.OooO0o0 r0 = r8.pickerFragment
            oOOO0O0O.o0OoOOoO.OooO0OO r1 = new oOOO0O0O.o0OoOOoO.OooO0OO
            r2 = 0
            r1.<init>(r8, r2)
            r0.eyd3OXAZgV(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.OooO00o.OooO0OO():void");
    }

    public final void OooO0Oo(String str) {
        this.headerSelectionText.setContentDescription(OyIbF7L6XB().OooO0O0(requireContext()));
        this.headerSelectionText.setText(str);
    }

    public final void OooO0o0(CheckableImageButton checkableImageButton) {
        this.headerToggleButton.setContentDescription(this.inputMode == 1 ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    public final DateSelector OyIbF7L6XB() {
        if (this.dateSelector == null) {
            this.dateSelector = (DateSelector) getArguments().getParcelable(DATE_SELECTOR_KEY);
        }
        return this.dateSelector;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it2 = this.onCancelListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.overrideThemeResId = bundle.getInt(OVERRIDE_THEME_RES_ID);
        this.dateSelector = (DateSelector) bundle.getParcelable(DATE_SELECTOR_KEY);
        this.calendarConstraints = (CalendarConstraints) bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY);
        this.dayViewDecorator = (DayViewDecorator) bundle.getParcelable(DAY_VIEW_DECORATOR_KEY);
        this.titleTextResId = bundle.getInt(TITLE_TEXT_RES_ID_KEY);
        this.titleText = bundle.getCharSequence(TITLE_TEXT_KEY);
        this.inputMode = bundle.getInt(INPUT_MODE_KEY);
        this.positiveButtonTextResId = bundle.getInt(POSITIVE_BUTTON_TEXT_RES_ID_KEY);
        this.positiveButtonText = bundle.getCharSequence(POSITIVE_BUTTON_TEXT_KEY);
        this.positiveButtonContentDescriptionResId = bundle.getInt(POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY);
        this.positiveButtonContentDescription = bundle.getCharSequence(POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY);
        this.negativeButtonTextResId = bundle.getInt(NEGATIVE_BUTTON_TEXT_RES_ID_KEY);
        this.negativeButtonText = bundle.getCharSequence(NEGATIVE_BUTTON_TEXT_KEY);
        this.negativeButtonContentDescriptionResId = bundle.getInt(NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY);
        this.negativeButtonContentDescription = bundle.getCharSequence(NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY);
        CharSequence charSequence = this.titleText;
        if (charSequence == null) {
            charSequence = requireContext().getResources().getText(this.titleTextResId);
        }
        this.fullTitleText = charSequence;
        if (charSequence != null) {
            CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                charSequence = split[0];
            }
        } else {
            charSequence = null;
        }
        this.singleLineTitleText = charSequence;
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Context requireContext2 = requireContext();
        int i = this.overrideThemeResId;
        if (i == 0) {
            i = OyIbF7L6XB().OooO0oo(requireContext2);
        }
        Dialog dialog = new Dialog(requireContext, i);
        Context context = dialog.getContext();
        this.fullscreen = OooO0O0(16843277, context);
        this.background = new C5165SJowARcXwM(context, (AttributeSet) null, R.attr.materialCalendarStyle, 2132018465);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, C5011HISPj7KHQ7.OooO0oo, R.attr.materialCalendarStyle, 2132018465);
        int color = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.background.OooOOOO(context);
        this.background.OooOo0(ColorStateList.valueOf(color));
        C5165SJowARcXwM sJowARcXwM = this.background;
        View decorView = dialog.getWindow().getDecorView();
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        sJowARcXwM.OooOo00(C1545OoooO00.BsUTWEAMAI(decorView));
        return dialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.fullscreen ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        DayViewDecorator dayViewDecorator2 = this.dayViewDecorator;
        if (dayViewDecorator2 != null) {
            dayViewDecorator2.getClass();
        }
        if (this.fullscreen) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(OooO00o(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(OooO00o(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.headerSelectionText = textView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        textView.setAccessibilityLiveRegion(1);
        this.headerToggleButton = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.headerTitleTextView = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.headerToggleButton.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.headerToggleButton;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, Wja3o2vx62.OooOoo0(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], Wja3o2vx62.OooOoo0(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.headerToggleButton.setChecked(this.inputMode != 0);
        C1550OoooOo0.OooO0o0(this.headerToggleButton, (C1565Wja3o2vx62) null);
        OooO0o0(this.headerToggleButton);
        this.headerToggleButton.setOnClickListener(new com.facebook.cWbN6pumKk(this, 20));
        this.confirmButton = (Button) inflate.findViewById(R.id.confirm_button);
        if (OyIbF7L6XB().o000oOoO()) {
            this.confirmButton.setEnabled(true);
        } else {
            this.confirmButton.setEnabled(false);
        }
        this.confirmButton.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.positiveButtonText;
        if (charSequence != null) {
            this.confirmButton.setText(charSequence);
        } else {
            int i2 = this.positiveButtonTextResId;
            if (i2 != 0) {
                this.confirmButton.setText(i2);
            }
        }
        CharSequence charSequence2 = this.positiveButtonContentDescription;
        if (charSequence2 != null) {
            this.confirmButton.setContentDescription(charSequence2);
        } else if (this.positiveButtonContentDescriptionResId != 0) {
            this.confirmButton.setContentDescription(getContext().getResources().getText(this.positiveButtonContentDescriptionResId));
        }
        this.confirmButton.setOnClickListener(new C5067OooO0O0(this, 0));
        Button button = (Button) inflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.negativeButtonText;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i3 = this.negativeButtonTextResId;
            if (i3 != 0) {
                button.setText(i3);
            }
        }
        CharSequence charSequence4 = this.negativeButtonContentDescription;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.negativeButtonContentDescriptionResId != 0) {
            button.setContentDescription(getContext().getResources().getText(this.negativeButtonContentDescriptionResId));
        }
        button.setOnClickListener(new C5067OooO0O0(this, 1));
        return inflate;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it2 = this.onDismissListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(OVERRIDE_THEME_RES_ID, this.overrideThemeResId);
        bundle.putParcelable(DATE_SELECTOR_KEY, this.dateSelector);
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this.calendarConstraints);
        MaterialCalendar<S> materialCalendar = this.calendar;
        Month OooO0o0 = materialCalendar == null ? null : materialCalendar.OooO0o0();
        if (OooO0o0 != null) {
            wja3o2vx62.Wja3o2vx62(OooO0o0.o0000Oo0);
        }
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, wja3o2vx62.HISPj7KHQ7());
        bundle.putParcelable(DAY_VIEW_DECORATOR_KEY, this.dayViewDecorator);
        bundle.putInt(TITLE_TEXT_RES_ID_KEY, this.titleTextResId);
        bundle.putCharSequence(TITLE_TEXT_KEY, this.titleText);
        bundle.putInt(INPUT_MODE_KEY, this.inputMode);
        bundle.putInt(POSITIVE_BUTTON_TEXT_RES_ID_KEY, this.positiveButtonTextResId);
        bundle.putCharSequence(POSITIVE_BUTTON_TEXT_KEY, this.positiveButtonText);
        bundle.putInt(POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY, this.positiveButtonContentDescriptionResId);
        bundle.putCharSequence(POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY, this.positiveButtonContentDescription);
        bundle.putInt(NEGATIVE_BUTTON_TEXT_RES_ID_KEY, this.negativeButtonTextResId);
        bundle.putCharSequence(NEGATIVE_BUTTON_TEXT_KEY, this.negativeButtonText);
        bundle.putInt(NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY, this.negativeButtonContentDescriptionResId);
        bundle.putCharSequence(NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY, this.negativeButtonContentDescription);
    }

    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.fullscreen) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.background);
            if (!this.edgeToEdgeEnabled) {
                View findViewById = requireView().findViewById(R.id.fullscreen_header);
                ColorStateList HISPj7KHQ7 = C5041eyd3OXAZgV.HISPj7KHQ7(findViewById.getBackground());
                Integer valueOf = HISPj7KHQ7 != null ? Integer.valueOf(HISPj7KHQ7.getDefaultColor()) : null;
                boolean z = false;
                boolean z2 = valueOf == null || valueOf.intValue() == 0;
                int eyd3OXAZgV = C5032HISPj7KHQ7.eyd3OXAZgV(window.getContext(), 16842801, -16777216);
                if (z2) {
                    valueOf = Integer.valueOf(eyd3OXAZgV);
                }
                DxDJysLV5r.OooOoOO(window, false);
                window.getContext();
                window.getContext();
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                new o00000(window.getDecorView(), window).DxDJysLV5r(C5032HISPj7KHQ7.DxDJysLV5r(0) || C5032HISPj7KHQ7.DxDJysLV5r(valueOf.intValue()));
                boolean DxDJysLV5r = C5032HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV);
                if (C5032HISPj7KHQ7.DxDJysLV5r(0) || DxDJysLV5r) {
                    z = true;
                }
                new o00000(window.getDecorView(), window).eyd3OXAZgV(z);
                SJowARcXwM sJowARcXwM = new SJowARcXwM(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop());
                int i = C1550OoooOo0.HISPj7KHQ7;
                C1545OoooO00.OooO0Oo(findViewById, sJowARcXwM);
                this.edgeToEdgeEnabled = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable(this.background, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new C5042HISPj7KHQ7(requireDialog(), rect));
        }
        OooO0OO();
    }

    public final void onStop() {
        this.pickerFragment.o0000OO0.clear();
        super.onStop();
    }
}
