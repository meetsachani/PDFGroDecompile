package com.bytedance.adsdk.ugeno.eV;

import android.view.View;
import java.util.List;

interface Is {
    int Is(int i, int i2, int i3);

    int Is(View view);

    int Is(View view, int i, int i2);

    View Is(int i);

    void Is(View view, int i, int i2, Eq eq);

    void Is(Eq eq);

    boolean Is();

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<Eq> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void setFlexLines(List<Eq> list);

    int vDE(int i, int i2, int i3);

    View vDE(int i);
}
