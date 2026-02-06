package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o00Ooo00.BsUTWEAMAI;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;

public final class SavedStateHandle {
    /* access modifiers changed from: private */
    public static final Class<? extends Object>[] ACCEPTABLE_CLASSES = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final String KEYS = "keys";
    private static final String VALUES = "values";
    /* access modifiers changed from: private */
    public final Map<String, C8491OoooOO0> flows;
    private final Map<String, SavingStateLiveData<?>> liveDatas;
    /* access modifiers changed from: private */
    public final Map<String, Object> regular;
    private final BsUTWEAMAI savedStateProvider;
    private final Map<String, BsUTWEAMAI> savedStateProviders;

    public static final class Companion {
        private Companion() {
        }

        public final SavedStateHandle createHandle(Bundle bundle, Bundle bundle2) {
            if (bundle != null) {
                ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
                C8255OooO0o0.OooOO0(classLoader);
                bundle.setClassLoader(classLoader);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(SavedStateHandle.VALUES);
                if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                    throw new IllegalStateException("Invalid bundle passed as restored state".toString());
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Object obj = parcelableArrayList.get(i);
                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
                }
                return new SavedStateHandle(linkedHashMap);
            } else if (bundle2 == null) {
                return new SavedStateHandle();
            } else {
                HashMap hashMap = new HashMap();
                for (String next : bundle2.keySet()) {
                    C8255OooO0o0.OooOO0o(next, "key");
                    hashMap.put(next, bundle2.get(next));
                }
                return new SavedStateHandle(hashMap);
            }
        }

        public final boolean validateValue(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : SavedStateHandle.ACCEPTABLE_CLASSES) {
                C8255OooO0o0.OooOO0(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public SavedStateHandle(Map<String, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.regular = linkedHashMap;
        this.savedStateProviders = new LinkedHashMap();
        this.liveDatas = new LinkedHashMap();
        this.flows = new LinkedHashMap();
        this.savedStateProvider = new oOOO0O0O.Oooo000.BsUTWEAMAI(this, 1);
        linkedHashMap.putAll(map);
    }

    public static final SavedStateHandle createHandle(Bundle bundle, Bundle bundle2) {
        return Companion.createHandle(bundle, bundle2);
    }

    private final <T> MutableLiveData<T> getLiveDataInternal(String str, boolean z, T t) {
        SavingStateLiveData savingStateLiveData;
        SavingStateLiveData<?> savingStateLiveData2 = this.liveDatas.get(str);
        MutableLiveData<T> mutableLiveData = savingStateLiveData2 instanceof MutableLiveData ? savingStateLiveData2 : null;
        if (mutableLiveData != null) {
            return mutableLiveData;
        }
        if (this.regular.containsKey(str)) {
            savingStateLiveData = new SavingStateLiveData(this, str, this.regular.get(str));
        } else if (z) {
            this.regular.put(str, t);
            savingStateLiveData = new SavingStateLiveData(this, str, t);
        } else {
            savingStateLiveData = new SavingStateLiveData(this, str);
        }
        this.liveDatas.put(str, savingStateLiveData);
        return savingStateLiveData;
    }

    /* access modifiers changed from: private */
    public static final Bundle savedStateProvider$lambda$0(SavedStateHandle savedStateHandle) {
        C8255OooO0o0.OooOOO0(savedStateHandle, "this$0");
        for (Map.Entry entry : HISPj7KHQ7.OooO0Oo(savedStateHandle.savedStateProviders).entrySet()) {
            savedStateHandle.set((String) entry.getKey(), ((BsUTWEAMAI) entry.getValue()).saveState());
        }
        Set<String> keySet = savedStateHandle.regular.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String next : keySet) {
            arrayList.add(next);
            arrayList2.add(savedStateHandle.regular.get(next));
        }
        return C8258OooOO0.OooO00o(new Pair("keys", arrayList), new Pair(VALUES, arrayList2));
    }

    public final void clearSavedStateProvider(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.savedStateProviders.remove(str);
    }

    public final boolean contains(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return this.regular.containsKey(str);
    }

    public final <T> T get(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        try {
            return this.regular.get(str);
        } catch (ClassCastException unused) {
            remove(str);
            return null;
        }
    }

    public final <T> MutableLiveData<T> getLiveData(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        MutableLiveData<T> liveDataInternal = getLiveDataInternal(str, false, (Object) null);
        C8255OooO0o0.OooOO0O(liveDataInternal, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return liveDataInternal;
    }

    public final <T> C8501OooooOo getStateFlow(String str, T t) {
        C8255OooO0o0.OooOOO0(str, "key");
        Map<String, C8491OoooOO0> map = this.flows;
        C8491OoooOO0 ooooOO0 = map.get(str);
        if (ooooOO0 == null) {
            if (!this.regular.containsKey(str)) {
                this.regular.put(str, t);
            }
            ooooOO0 = C8503Oooooo0.HISPj7KHQ7(this.regular.get(str));
            this.flows.put(str, ooooOO0);
            map.put(str, ooooOO0);
        }
        return kotlinx.coroutines.flow.BsUTWEAMAI.eyd3OXAZgV(ooooOO0);
    }

    public final Set<String> keys() {
        return C8194OooOooO.OooooOo(C8194OooOooO.OooooOo(this.regular.keySet(), this.savedStateProviders.keySet()), this.liveDatas.keySet());
    }

    public final <T> T remove(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        T remove = this.regular.remove(str);
        SavingStateLiveData remove2 = this.liveDatas.remove(str);
        if (remove2 != null) {
            remove2.detach();
        }
        this.flows.remove(str);
        return remove;
    }

    public final BsUTWEAMAI savedStateProvider() {
        return this.savedStateProvider;
    }

    public final <T> void set(String str, T t) {
        C8255OooO0o0.OooOOO0(str, "key");
        if (Companion.validateValue(t)) {
            SavingStateLiveData<?> savingStateLiveData = this.liveDatas.get(str);
            MutableLiveData mutableLiveData = savingStateLiveData instanceof MutableLiveData ? savingStateLiveData : null;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(t);
            } else {
                this.regular.put(str, t);
            }
            C8491OoooOO0 ooooOO0 = this.flows.get(str);
            if (ooooOO0 != null) {
                ((C7031OooOo0o) ooooOO0).OooO0Oo(t);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("Can't put value with type ");
        C8255OooO0o0.OooOO0(t);
        sb.append(t.getClass());
        sb.append(" into saved state");
        throw new IllegalArgumentException(sb.toString());
    }

    public final void setSavedStateProvider(String str, BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, IronSourceConstants.EVENTS_PROVIDER);
        this.savedStateProviders.put(str, bsUTWEAMAI);
    }

    public final <T> MutableLiveData<T> getLiveData(String str, T t) {
        C8255OooO0o0.OooOOO0(str, "key");
        return getLiveDataInternal(str, true, t);
    }

    public static final class SavingStateLiveData<T> extends MutableLiveData<T> {
        private SavedStateHandle handle;
        private String key;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public SavingStateLiveData(SavedStateHandle savedStateHandle, String str, T t) {
            super(t);
            C8255OooO0o0.OooOOO0(str, "key");
            this.key = str;
            this.handle = savedStateHandle;
        }

        public final void detach() {
            this.handle = null;
        }

        public void setValue(T t) {
            SavedStateHandle savedStateHandle = this.handle;
            if (savedStateHandle != null) {
                savedStateHandle.regular.put(this.key, t);
                C8491OoooOO0 ooooOO0 = (C8491OoooOO0) savedStateHandle.flows.get(this.key);
                if (ooooOO0 != null) {
                    ((C7031OooOo0o) ooooOO0).OooO0Oo(t);
                }
            }
            super.setValue(t);
        }

        public SavingStateLiveData(SavedStateHandle savedStateHandle, String str) {
            C8255OooO0o0.OooOOO0(str, "key");
            this.key = str;
            this.handle = savedStateHandle;
        }
    }

    public SavedStateHandle() {
        this.regular = new LinkedHashMap();
        this.savedStateProviders = new LinkedHashMap();
        this.liveDatas = new LinkedHashMap();
        this.flows = new LinkedHashMap();
        this.savedStateProvider = new oOOO0O0O.Oooo000.BsUTWEAMAI(this, 1);
    }
}
