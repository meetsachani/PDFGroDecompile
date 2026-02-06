package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.OoooO.C0657R7N8DF4OVS;
import oOOO0O0O.OoooO.C0658Wja3o2vx62;

public class MediatorLiveData<T> extends MutableLiveData<T> {
    private C0657R7N8DF4OVS mSources = new C0657R7N8DF4OVS();

    public static class Source<V> implements Observer<V> {
        final LiveData<V> mLiveData;
        final Observer<? super V> mObserver;
        int mVersion = -1;

        public Source(LiveData<V> liveData, Observer<? super V> observer) {
            this.mLiveData = liveData;
            this.mObserver = observer;
        }

        public void onChanged(V v) {
            if (this.mVersion != this.mLiveData.getVersion()) {
                this.mVersion = this.mLiveData.getVersion();
                this.mObserver.onChanged(v);
            }
        }

        public void plug() {
            this.mLiveData.observeForever(this);
        }

        public void unplug() {
            this.mLiveData.removeObserver(this);
        }
    }

    public MediatorLiveData() {
    }

    public <S> void addSource(LiveData<S> liveData, Observer<? super S> observer) {
        if (liveData != null) {
            Source source = new Source(liveData, observer);
            Source source2 = (Source) this.mSources.cWbN6pumKk(liveData, source);
            if (source2 != null && source2.mObserver != observer) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            } else if (source2 == null && hasActiveObservers()) {
                source.plug();
            }
        } else {
            throw new NullPointerException("source cannot be null");
        }
    }

    public void onActive() {
        Iterator it2 = this.mSources.iterator();
        while (true) {
            C0658Wja3o2vx62 wja3o2vx62 = (C0658Wja3o2vx62) it2;
            if (wja3o2vx62.hasNext()) {
                ((Source) ((Map.Entry) wja3o2vx62.next()).getValue()).plug();
            } else {
                return;
            }
        }
    }

    public void onInactive() {
        Iterator it2 = this.mSources.iterator();
        while (true) {
            C0658Wja3o2vx62 wja3o2vx62 = (C0658Wja3o2vx62) it2;
            if (wja3o2vx62.hasNext()) {
                ((Source) ((Map.Entry) wja3o2vx62.next()).getValue()).unplug();
            } else {
                return;
            }
        }
    }

    public <S> void removeSource(LiveData<S> liveData) {
        Source source = (Source) this.mSources.SJowARcXwM(liveData);
        if (source != null) {
            source.unplug();
        }
    }

    public MediatorLiveData(T t) {
        super(t);
    }
}
