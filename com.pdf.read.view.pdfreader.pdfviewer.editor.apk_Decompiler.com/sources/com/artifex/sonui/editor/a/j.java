package com.artifex.sonui.editor.a;

import android.graphics.Path;
import com.artifex.sonui.editor.SlideShowConductorView;
import java.util.ArrayList;
import java.util.Random;

public class j extends k {
    private ArrayList<Integer> a = null;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<Integer> f3948b = null;

    public j(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        super(i, z, i2, slideShowConductorView);
        this.d = 10;
    }

    private void b() {
        Random random = new Random();
        this.a = new ArrayList<>();
        this.f3948b = new ArrayList<>();
        int i = 0;
        while (true) {
            int nextInt = random.nextInt((this.d == 10 ? this.f : this.g) / 25);
            this.a.add(new Integer(i));
            this.f3948b.add(new Integer(nextInt));
            i += nextInt;
            if (this.d == 10) {
                if (i >= this.f) {
                    return;
                }
            } else if (i >= this.g) {
                return;
            }
        }
    }

    public void a(float f) {
        Path.Direction direction;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.a == null) {
            b();
        }
        Path path = new Path();
        if (this.c == 1) {
            f = 1.0f - f;
        }
        for (int i = 0; i < this.a.size(); i++) {
            int intValue = this.a.get(i).intValue();
            float intValue2 = ((float) this.f3948b.get(i).intValue()) * f;
            int i2 = this.d;
            if (i2 == 10) {
                float f6 = (float) intValue;
                direction = Path.Direction.CW;
                f3 = (float) this.g;
                f4 = f6;
                f2 = intValue2 + f6;
                f5 = 0.0f;
            } else if (i2 == 5) {
                float f7 = (float) intValue;
                direction = Path.Direction.CW;
                f3 = intValue2 + f7;
                f5 = f7;
                f2 = (float) this.f;
                f4 = 0.0f;
            }
            path.addRect(f5, f4, f3, f2, direction);
        }
        SlideShowConductorView slideShowConductorView = this.e;
        if (slideShowConductorView != null) {
            slideShowConductorView.setClipPath(path);
            this.e.invalidate();
        }
    }
}
