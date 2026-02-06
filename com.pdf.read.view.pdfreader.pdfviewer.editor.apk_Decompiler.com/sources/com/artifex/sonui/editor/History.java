package com.artifex.sonui.editor;

import java.util.ArrayList;

public class History {
    private ArrayList<HistoryItem> a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private int f3835b = -1;

    public class HistoryItem {

        /* renamed from: b  reason: collision with root package name */
        private int f3836b;
        private int c;
        private float d;

        public HistoryItem(int i, int i2, float f) {
            this.f3836b = i;
            this.c = i2;
            this.d = f;
        }

        public float getScale() {
            return this.d;
        }

        public int getScrollX() {
            return this.f3836b;
        }

        public int getScrollY() {
            return this.c;
        }
    }

    public void add(int i, int i2, float f) {
        HistoryItem historyItem = new HistoryItem(i, i2, f);
        if (this.f3835b + 1 != this.a.size()) {
            this.a = new ArrayList<>(this.a.subList(0, this.f3835b + 1));
        }
        this.a.add(historyItem);
        this.f3835b = this.a.size() - 1;
    }

    public boolean canNext() {
        return this.f3835b < this.a.size() - 1;
    }

    public boolean canPrevious() {
        return this.f3835b > 0;
    }

    public HistoryItem current() {
        int i = this.f3835b;
        if (i < 0) {
            return null;
        }
        return this.a.get(i);
    }

    public HistoryItem next() {
        if (!canNext()) {
            return null;
        }
        int i = this.f3835b + 1;
        this.f3835b = i;
        return this.a.get(i);
    }

    public HistoryItem previous() {
        if (!canPrevious()) {
            return null;
        }
        int i = this.f3835b - 1;
        this.f3835b = i;
        return this.a.get(i);
    }
}
