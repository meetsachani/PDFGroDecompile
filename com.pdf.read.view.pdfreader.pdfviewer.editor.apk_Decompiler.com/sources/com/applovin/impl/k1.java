package com.applovin.impl;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.applovin.impl.j2;
import com.applovin.sdk.R;

public class k1 extends j2 {
    private final l1 n;
    private final Context o;

    public k1(l1 l1Var, Context context) {
        super(j2.c.DETAIL);
        this.n = l1Var;
        this.o = context;
        this.c = r();
        this.d = q();
    }

    private SpannedString q() {
        return new SpannedString("Displayed " + a7.a(this.n.b(), true));
    }

    private SpannedString r() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(this.n.c());
        spannableStringBuilder.append(" - ");
        spannableStringBuilder.append(this.n.d());
        return new SpannedString(spannableStringBuilder);
    }

    public int d() {
        return o() ? R.drawable.applovin_ic_disclosure_arrow : super.h();
    }

    public int e() {
        return i0.a(R.color.applovin_sdk_disclosureButtonColor, this.o);
    }

    public boolean o() {
        return true;
    }
}
