package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0OOo0O.C4205o00000oo;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0OOo.C4613OooOoo;
import oOOO0O0O.o0Oo0OOo.C4615OooOooO;
import oOOO0O0O.o0Oo0OOo.C4616OooOooo;
import oOOO0O0O.o0Oo0OOo.C4623cWbN6pumKk;
import oOOO0O0O.o0Oo0OOo.Oooo000;
import oOOO0O0O.o0oOoo00.OooOOO0;

public class TrackSelectionView extends LinearLayout {
    private boolean allowAdaptiveSelections;
    private boolean allowMultipleOverrides;
    private final C4615OooOooO componentListener;
    private final CheckedTextView defaultView;
    private final CheckedTextView disableView;
    private final LayoutInflater inflater;
    private boolean isDisabled;
    @Nullable
    private Oooo000 listener;
    private final Map<C4552Ooooooo, OooOOO0> overrides = new HashMap();
    private final int selectableItemBackgroundResourceId;
    private final List<C4205o00000oo> trackGroups = new ArrayList();
    @Nullable
    private Comparator<C4616OooOooo> trackInfoComparator;
    private C4613OooOoo trackNameProvider = new C4623cWbN6pumKk(getResources());
    private CheckedTextView[][] trackViews;

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.selectableItemBackgroundResourceId = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.inflater = from;
        C4615OooOooO oooOooO = new C4615OooOooO(this);
        this.componentListener = oooOooO;
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(17367055, this, false);
        this.disableView = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(oooOooO);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(R.layout.exo_list_divider, this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(17367055, this, false);
        this.defaultView = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(oooOooO);
        addView(checkedTextView2);
    }

    public static void HISPj7KHQ7(TrackSelectionView trackSelectionView, View view) {
        boolean z = true;
        if (view == trackSelectionView.disableView) {
            trackSelectionView.isDisabled = true;
            trackSelectionView.overrides.clear();
        } else if (view == trackSelectionView.defaultView) {
            trackSelectionView.isDisabled = false;
            trackSelectionView.overrides.clear();
        } else {
            trackSelectionView.isDisabled = false;
            Object tag = view.getTag();
            tag.getClass();
            C4616OooOooo oooOooo = (C4616OooOooo) tag;
            C4205o00000oo o00000oo = oooOooo.HISPj7KHQ7;
            C4552Ooooooo HISPj7KHQ7 = o00000oo.HISPj7KHQ7();
            OooOOO0 oooOOO0 = trackSelectionView.overrides.get(HISPj7KHQ7);
            int i = oooOooo.Wja3o2vx62;
            if (oooOOO0 == null) {
                if (!trackSelectionView.allowMultipleOverrides && trackSelectionView.overrides.size() > 0) {
                    trackSelectionView.overrides.clear();
                }
                trackSelectionView.overrides.put(HISPj7KHQ7, new OooOOO0(HISPj7KHQ7, ImmutableList.of(Integer.valueOf(i))));
            } else {
                ArrayList arrayList = new ArrayList(oooOOO0.o0000OO);
                boolean isChecked = ((CheckedTextView) view).isChecked();
                boolean z2 = trackSelectionView.allowAdaptiveSelections && o00000oo.DxDJysLV5r();
                if (!z2 && (!trackSelectionView.allowMultipleOverrides || trackSelectionView.trackGroups.size() <= 1)) {
                    z = false;
                }
                if (isChecked && z) {
                    arrayList.remove(Integer.valueOf(i));
                    if (arrayList.isEmpty()) {
                        trackSelectionView.overrides.remove(HISPj7KHQ7);
                    } else {
                        trackSelectionView.overrides.put(HISPj7KHQ7, new OooOOO0(HISPj7KHQ7, arrayList));
                    }
                } else if (!isChecked) {
                    if (z2) {
                        arrayList.add(Integer.valueOf(i));
                        trackSelectionView.overrides.put(HISPj7KHQ7, new OooOOO0(HISPj7KHQ7, arrayList));
                    } else {
                        trackSelectionView.overrides.put(HISPj7KHQ7, new OooOOO0(HISPj7KHQ7, ImmutableList.of(Integer.valueOf(i))));
                    }
                }
            }
        }
        trackSelectionView.Wja3o2vx62();
    }

    public final void Wja3o2vx62() {
        this.disableView.setChecked(this.isDisabled);
        this.defaultView.setChecked(!this.isDisabled && this.overrides.size() == 0);
        for (int i = 0; i < this.trackViews.length; i++) {
            OooOOO0 oooOOO0 = this.overrides.get(this.trackGroups.get(i).HISPj7KHQ7());
            int i2 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.trackViews[i];
                if (i2 >= checkedTextViewArr.length) {
                    break;
                }
                if (oooOOO0 != null) {
                    Object tag = checkedTextViewArr[i2].getTag();
                    tag.getClass();
                    this.trackViews[i][i2].setChecked(oooOOO0.o0000OO.contains(Integer.valueOf(((C4616OooOooo) tag).Wja3o2vx62)));
                } else {
                    checkedTextViewArr[i2].setChecked(false);
                }
                i2++;
            }
        }
    }

    public final void eyd3OXAZgV() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.trackGroups.isEmpty()) {
            this.disableView.setEnabled(false);
            this.defaultView.setEnabled(false);
            return;
        }
        this.disableView.setEnabled(true);
        this.defaultView.setEnabled(true);
        this.trackViews = new CheckedTextView[this.trackGroups.size()][];
        boolean z = this.allowMultipleOverrides && this.trackGroups.size() > 1;
        for (int i = 0; i < this.trackGroups.size(); i++) {
            C4205o00000oo o00000oo = this.trackGroups.get(i);
            boolean z2 = this.allowAdaptiveSelections && o00000oo.DxDJysLV5r();
            CheckedTextView[][] checkedTextViewArr = this.trackViews;
            int i2 = o00000oo.o0000OO0;
            checkedTextViewArr[i] = new CheckedTextView[i2];
            C4616OooOooo[] oooOoooArr = new C4616OooOooo[i2];
            for (int i3 = 0; i3 < o00000oo.o0000OO0; i3++) {
                oooOoooArr[i3] = new C4616OooOooo(o00000oo, i3);
            }
            Comparator<C4616OooOooo> comparator = this.trackInfoComparator;
            if (comparator != null) {
                Arrays.sort(oooOoooArr, comparator);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (i4 == 0) {
                    addView(this.inflater.inflate(R.layout.exo_list_divider, this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.inflater.inflate((z2 || z) ? 17367056 : 17367055, this, false);
                checkedTextView.setBackgroundResource(this.selectableItemBackgroundResourceId);
                C4613OooOoo oooOoo = this.trackNameProvider;
                C4616OooOooo oooOooo = oooOoooArr[i4];
                checkedTextView.setText(((C4623cWbN6pumKk) oooOoo).eyd3OXAZgV(oooOooo.HISPj7KHQ7.Wja3o2vx62(oooOooo.Wja3o2vx62)));
                checkedTextView.setTag(oooOoooArr[i4]);
                if (o00000oo.cWbN6pumKk(i4)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.componentListener);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.trackViews[i][i4] = checkedTextView;
                addView(checkedTextView);
            }
        }
        Wja3o2vx62();
    }

    public boolean getIsDisabled() {
        return this.isDisabled;
    }

    public Map<C4552Ooooooo, OooOOO0> getOverrides() {
        return this.overrides;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.allowAdaptiveSelections != z) {
            this.allowAdaptiveSelections = z;
            eyd3OXAZgV();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.allowMultipleOverrides != z) {
            this.allowMultipleOverrides = z;
            if (!z && this.overrides.size() > 1) {
                Map<C4552Ooooooo, OooOOO0> map = this.overrides;
                List<C4205o00000oo> list = this.trackGroups;
                HashMap hashMap = new HashMap();
                for (int i = 0; i < list.size(); i++) {
                    OooOOO0 oooOOO0 = map.get(list.get(i).HISPj7KHQ7());
                    if (oooOOO0 != null && hashMap.isEmpty()) {
                        hashMap.put(oooOOO0.o0000OO0, oooOOO0);
                    }
                }
                this.overrides.clear();
                this.overrides.putAll(hashMap);
            }
            eyd3OXAZgV();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.disableView.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(C4613OooOoo oooOoo) {
        oooOoo.getClass();
        this.trackNameProvider = oooOoo;
        eyd3OXAZgV();
    }
}
