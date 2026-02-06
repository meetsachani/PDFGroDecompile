package com.ironsource;

import java.util.ArrayList;

public interface ag {

    public static class a {
        private final ArrayList<zb> a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f4618b;
        private int c;
        private Exception d;

        public a(ArrayList<zb> arrayList) {
            this.f4618b = false;
            this.c = -1;
            this.a = arrayList;
        }

        public a a(int i) {
            return new a(this.a, i, this.f4618b, this.d);
        }

        public ArrayList<zb> b() {
            return this.a;
        }

        public boolean c() {
            return this.f4618b;
        }

        public String toString() {
            return "EventSendResult{success=" + this.f4618b + ", responseCode=" + this.c + ", exception=" + this.d + '}';
        }

        public a(ArrayList<zb> arrayList, int i, boolean z, Exception exc) {
            this.a = arrayList;
            this.f4618b = z;
            this.d = exc;
            this.c = i;
        }

        public a a(Exception exc) {
            return new a(this.a, this.c, this.f4618b, exc);
        }

        public a a(boolean z) {
            return new a(this.a, this.c, z, this.d);
        }

        public String a() {
            if (this.f4618b) {
                return "";
            }
            return "rc=" + this.c + ", ex=" + this.d;
        }
    }

    void a(a aVar);
}
