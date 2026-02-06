package com.bytedance.adsdk.vDE.Is.vDE;

import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.List;

abstract class bTR<T> extends Is<T, T> {
    public bTR(List<? extends Is<T>> list) {
        super(list);
    }
}
