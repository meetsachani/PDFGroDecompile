package com.bytedance.adsdk.ugeno.Is;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.List;

public class rJU {
    private Eq EM;
    private Context Eq;
    private List<Eq> Is;
    private List<Is> vDE;

    public rJU(Context context, Eq eq, List<Eq> list) {
        this.EM = eq;
        this.Eq = context;
        this.Is = list;
        EM();
    }

    private void EM() {
        this.vDE = new ArrayList();
        List<Eq> list = this.Is;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.Is.size(); i++) {
                Eq eq = this.Is.get(i);
                if (eq != null) {
                    this.vDE.add(new Is(this.Eq, this.EM, eq));
                }
            }
        }
    }

    public void Eq() {
        List<Is> list = this.vDE;
        if (list != null && !list.isEmpty()) {
            for (Is next : this.vDE) {
                if (next != null) {
                    next.Eq();
                }
            }
        }
    }

    public void Is() {
        List<Is> list = this.vDE;
        if (list != null && !list.isEmpty()) {
            for (Is next : this.vDE) {
                if (next != null) {
                    next.EM();
                }
            }
        }
    }

    public void vDE() {
        List<Is> list = this.vDE;
        if (list != null && !list.isEmpty()) {
            for (Is next : this.vDE) {
                if (next != null) {
                    next.Is();
                }
            }
        }
    }

    public void Is(Canvas canvas) {
        List<Is> list = this.vDE;
        if (list != null && !list.isEmpty()) {
            for (Is next : this.vDE) {
                if (next != null) {
                    next.Is(canvas);
                }
            }
        }
    }

    public void vDE(Canvas canvas) {
        List<Is> list = this.vDE;
        if (list != null && !list.isEmpty()) {
            for (Is next : this.vDE) {
                if (next != null) {
                    next.vDE(canvas);
                }
            }
        }
    }

    public void Is(int i, int i2) {
        List<Is> list = this.vDE;
        if (list != null && !list.isEmpty()) {
            for (Is next : this.vDE) {
                if (next != null) {
                    next.Is(i, i2);
                }
            }
        }
    }

    public Is Is(String str) {
        List<Is> list = this.vDE;
        if (list != null && !list.isEmpty()) {
            for (Is next : this.vDE) {
                if (next != null && TextUtils.equals(next.eV(), str)) {
                    return next;
                }
            }
        }
        return null;
    }
}
