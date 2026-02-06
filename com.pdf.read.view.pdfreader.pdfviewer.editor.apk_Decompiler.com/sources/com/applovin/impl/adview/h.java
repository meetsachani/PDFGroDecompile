package com.applovin.impl.adview;

import android.content.Context;
import com.applovin.impl.adview.e;

public final class h extends e {
    public h(Context context) {
        super(context);
    }

    public void a(int i) {
        setViewScale(((float) i) / 30.0f);
    }

    public e.a getStyle() {
        return e.a.INVISIBLE;
    }
}
