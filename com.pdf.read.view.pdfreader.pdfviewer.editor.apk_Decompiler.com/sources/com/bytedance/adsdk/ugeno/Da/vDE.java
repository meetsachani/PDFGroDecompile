package com.bytedance.adsdk.ugeno.Da;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

public abstract class vDE {
    private final DataSetObservable Is = new DataSetObservable();
    private DataSetObserver vDE;

    public void Eq() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.vDE;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.Is.notifyChanged();
    }

    public float Is(int i) {
        return 1.0f;
    }

    public abstract int Is();

    public abstract boolean Is(View view, Object obj);

    public Parcelable vDE() {
        return null;
    }

    public int Is(Object obj) {
        return -1;
    }

    public Object Is(ViewGroup viewGroup, int i) {
        return Is((View) viewGroup, i);
    }

    public void Is(ViewGroup viewGroup, int i, Object obj) {
        Is((View) viewGroup, i, obj);
    }

    @Deprecated
    public Object Is(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void Is(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void Is(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.vDE = dataSetObserver;
        }
    }
}
