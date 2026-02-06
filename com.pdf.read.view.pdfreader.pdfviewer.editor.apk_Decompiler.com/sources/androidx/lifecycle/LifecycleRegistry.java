package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.OoooO.C0655DxDJysLV5r;
import oOOO0O0O.OoooO.C0656HISPj7KHQ7;
import oOOO0O0O.OoooO.C0658Wja3o2vx62;
import oOOO0O0O.OoooO.C0659eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;

public class LifecycleRegistry extends Lifecycle {
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private final C8491OoooOO0 _currentStateFlow;
    private int addingObserverCounter;
    private final boolean enforceMainThread;
    private boolean handlingEvent;
    private final WeakReference<LifecycleOwner> lifecycleOwner;
    private boolean newEventOccurred;
    private C0656HISPj7KHQ7 observerMap;
    private ArrayList<Lifecycle.State> parentStates;
    private Lifecycle.State state;

    public static final class Companion {
        private Companion() {
        }

        public final LifecycleRegistry createUnsafe(LifecycleOwner lifecycleOwner) {
            C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
            return new LifecycleRegistry(lifecycleOwner, false, (C8263OyIbF7L6XB) null);
        }

        public final Lifecycle.State min$lifecycle_runtime_release(Lifecycle.State state, Lifecycle.State state2) {
            C8255OooO0o0.OooOOO0(state, "state1");
            return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class ObserverWithState {
        private LifecycleEventObserver lifecycleObserver;
        private Lifecycle.State state;

        public ObserverWithState(LifecycleObserver lifecycleObserver2, Lifecycle.State state2) {
            C8255OooO0o0.OooOOO0(state2, "initialState");
            C8255OooO0o0.OooOO0(lifecycleObserver2);
            this.lifecycleObserver = Lifecycling.lifecycleEventObserver(lifecycleObserver2);
            this.state = state2;
        }

        public final void dispatchEvent(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
            Lifecycle.State targetState = event.getTargetState();
            this.state = LifecycleRegistry.Companion.min$lifecycle_runtime_release(this.state, targetState);
            LifecycleEventObserver lifecycleEventObserver = this.lifecycleObserver;
            C8255OooO0o0.OooOO0(lifecycleOwner);
            lifecycleEventObserver.onStateChanged(lifecycleOwner, event);
            this.state = targetState;
        }

        public final LifecycleEventObserver getLifecycleObserver() {
            return this.lifecycleObserver;
        }

        public final Lifecycle.State getState() {
            return this.state;
        }

        public final void setLifecycleObserver(LifecycleEventObserver lifecycleEventObserver) {
            C8255OooO0o0.OooOOO0(lifecycleEventObserver, "<set-?>");
            this.lifecycleObserver = lifecycleEventObserver;
        }

        public final void setState(Lifecycle.State state2) {
            C8255OooO0o0.OooOOO0(state2, "<set-?>");
            this.state = state2;
        }
    }

    public /* synthetic */ LifecycleRegistry(LifecycleOwner lifecycleOwner2, boolean z, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(lifecycleOwner2, z);
    }

    private final void backwardPass(LifecycleOwner lifecycleOwner2) {
        C0658Wja3o2vx62 HISPj7KHQ7 = this.observerMap.HISPj7KHQ7();
        while (HISPj7KHQ7.hasNext() && !this.newEventOccurred) {
            Map.Entry entry = (Map.Entry) HISPj7KHQ7.next();
            C8255OooO0o0.OooOO0o(entry, "next()");
            LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
            ObserverWithState observerWithState = (ObserverWithState) entry.getValue();
            while (observerWithState.getState().compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(lifecycleObserver)) {
                Lifecycle.Event downFrom = Lifecycle.Event.Companion.downFrom(observerWithState.getState());
                if (downFrom != null) {
                    pushParentState(downFrom.getTargetState());
                    observerWithState.dispatchEvent(lifecycleOwner2, downFrom);
                    popParentState();
                } else {
                    throw new IllegalStateException("no event down from " + observerWithState.getState());
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r4 = (androidx.lifecycle.LifecycleRegistry.ObserverWithState) r4.o0000OO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final androidx.lifecycle.Lifecycle.State calculateTargetState(androidx.lifecycle.LifecycleObserver r4) {
        /*
            r3 = this;
            oOOO0O0O.OoooO.HISPj7KHQ7 r0 = r3.observerMap
            oOOO0O0O.OoooO.eyd3OXAZgV r4 = r0.OooO00o(r4)
            r0 = 0
            if (r4 == 0) goto L_0x0014
            java.lang.Object r4 = r4.o0000OO
            androidx.lifecycle.LifecycleRegistry$ObserverWithState r4 = (androidx.lifecycle.LifecycleRegistry.ObserverWithState) r4
            if (r4 == 0) goto L_0x0014
            androidx.lifecycle.Lifecycle$State r4 = r4.getState()
            goto L_0x0015
        L_0x0014:
            r4 = r0
        L_0x0015:
            java.util.ArrayList<androidx.lifecycle.Lifecycle$State> r1 = r3.parentStates
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == 0) goto L_0x0027
            java.util.ArrayList<androidx.lifecycle.Lifecycle$State> r0 = r3.parentStates
            java.lang.Object r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.BsUTWEAMAI(r2, r0)
            androidx.lifecycle.Lifecycle$State r0 = (androidx.lifecycle.Lifecycle.State) r0
        L_0x0027:
            androidx.lifecycle.LifecycleRegistry$Companion r1 = Companion
            androidx.lifecycle.Lifecycle$State r2 = r3.state
            androidx.lifecycle.Lifecycle$State r4 = r1.min$lifecycle_runtime_release(r2, r4)
            androidx.lifecycle.Lifecycle$State r4 = r1.min$lifecycle_runtime_release(r4, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.LifecycleRegistry.calculateTargetState(androidx.lifecycle.LifecycleObserver):androidx.lifecycle.Lifecycle$State");
    }

    public static final LifecycleRegistry createUnsafe(LifecycleOwner lifecycleOwner2) {
        return Companion.createUnsafe(lifecycleOwner2);
    }

    private final void enforceMainThreadIfNeeded(String str) {
        if (this.enforceMainThread && !LifecycleRegistry_androidKt.isMainThread()) {
            throw new IllegalStateException(OooOOO0.OooO00o("Method ", str, " must be called on the main thread").toString());
        }
    }

    private final void forwardPass(LifecycleOwner lifecycleOwner2) {
        C0655DxDJysLV5r DxDJysLV5r = this.observerMap.DxDJysLV5r();
        while (DxDJysLV5r.hasNext() && !this.newEventOccurred) {
            Map.Entry entry = (Map.Entry) DxDJysLV5r.next();
            LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
            ObserverWithState observerWithState = (ObserverWithState) entry.getValue();
            while (observerWithState.getState().compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(lifecycleObserver)) {
                pushParentState(observerWithState.getState());
                Lifecycle.Event upFrom = Lifecycle.Event.Companion.upFrom(observerWithState.getState());
                if (upFrom != null) {
                    observerWithState.dispatchEvent(lifecycleOwner2, upFrom);
                    popParentState();
                } else {
                    throw new IllegalStateException("no event up from " + observerWithState.getState());
                }
            }
        }
    }

    private final boolean isSynced() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        C0659eyd3OXAZgV eyd3oxazgv = this.observerMap.o0000OO0;
        C8255OooO0o0.OooOO0(eyd3oxazgv);
        Lifecycle.State state2 = ((ObserverWithState) eyd3oxazgv.o0000OO).getState();
        C0659eyd3OXAZgV BsUTWEAMAI = this.observerMap.BsUTWEAMAI();
        C8255OooO0o0.OooOO0(BsUTWEAMAI);
        Lifecycle.State state3 = ((ObserverWithState) BsUTWEAMAI.o0000OO).getState();
        return state2 == state3 && this.state == state3;
    }

    public static final Lifecycle.State min$lifecycle_runtime_release(Lifecycle.State state2, Lifecycle.State state3) {
        return Companion.min$lifecycle_runtime_release(state2, state3);
    }

    private final void moveToState(Lifecycle.State state2) {
        Lifecycle.State state3 = this.state;
        if (state3 != state2) {
            if (state3 == Lifecycle.State.INITIALIZED && state2 == Lifecycle.State.DESTROYED) {
                throw new IllegalStateException(("State must be at least CREATED to move to " + state2 + ", but was " + this.state + " in component " + this.lifecycleOwner.get()).toString());
            }
            this.state = state2;
            if (this.handlingEvent || this.addingObserverCounter != 0) {
                this.newEventOccurred = true;
                return;
            }
            this.handlingEvent = true;
            sync();
            this.handlingEvent = false;
            if (this.state == Lifecycle.State.DESTROYED) {
                this.observerMap = new C0656HISPj7KHQ7();
            }
        }
    }

    private final void popParentState() {
        ArrayList<Lifecycle.State> arrayList = this.parentStates;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void pushParentState(Lifecycle.State state2) {
        this.parentStates.add(state2);
    }

    private final void sync() {
        LifecycleOwner lifecycleOwner2 = this.lifecycleOwner.get();
        if (lifecycleOwner2 != null) {
            while (!isSynced()) {
                this.newEventOccurred = false;
                Lifecycle.State state2 = this.state;
                C0659eyd3OXAZgV eyd3oxazgv = this.observerMap.o0000OO0;
                C8255OooO0o0.OooOO0(eyd3oxazgv);
                if (state2.compareTo(((ObserverWithState) eyd3oxazgv.o0000OO).getState()) < 0) {
                    backwardPass(lifecycleOwner2);
                }
                C0659eyd3OXAZgV BsUTWEAMAI = this.observerMap.BsUTWEAMAI();
                if (!this.newEventOccurred && BsUTWEAMAI != null && this.state.compareTo(((ObserverWithState) BsUTWEAMAI.o0000OO).getState()) > 0) {
                    forwardPass(lifecycleOwner2);
                }
            }
            this.newEventOccurred = false;
            ((C7031OooOo0o) this._currentStateFlow).OooO0Oo(getCurrentState());
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }

    public void addObserver(LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner2;
        C8255OooO0o0.OooOOO0(lifecycleObserver, "observer");
        enforceMainThreadIfNeeded("addObserver");
        Lifecycle.State state2 = this.state;
        Lifecycle.State state3 = Lifecycle.State.DESTROYED;
        if (state2 != state3) {
            state3 = Lifecycle.State.INITIALIZED;
        }
        ObserverWithState observerWithState = new ObserverWithState(lifecycleObserver, state3);
        if (((ObserverWithState) this.observerMap.cWbN6pumKk(lifecycleObserver, observerWithState)) == null && (lifecycleOwner2 = this.lifecycleOwner.get()) != null) {
            boolean z = this.addingObserverCounter != 0 || this.handlingEvent;
            Lifecycle.State calculateTargetState = calculateTargetState(lifecycleObserver);
            this.addingObserverCounter++;
            while (observerWithState.getState().compareTo(calculateTargetState) < 0 && this.observerMap.contains(lifecycleObserver)) {
                pushParentState(observerWithState.getState());
                Lifecycle.Event upFrom = Lifecycle.Event.Companion.upFrom(observerWithState.getState());
                if (upFrom != null) {
                    observerWithState.dispatchEvent(lifecycleOwner2, upFrom);
                    popParentState();
                    calculateTargetState = calculateTargetState(lifecycleObserver);
                } else {
                    throw new IllegalStateException("no event up from " + observerWithState.getState());
                }
            }
            if (!z) {
                sync();
            }
            this.addingObserverCounter--;
        }
    }

    public Lifecycle.State getCurrentState() {
        return this.state;
    }

    public C8501OooooOo getCurrentStateFlow() {
        return BsUTWEAMAI.eyd3OXAZgV(this._currentStateFlow);
    }

    public int getObserverCount() {
        enforceMainThreadIfNeeded("getObserverCount");
        return this.observerMap.size();
    }

    public void handleLifecycleEvent(Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        enforceMainThreadIfNeeded("handleLifecycleEvent");
        moveToState(event.getTargetState());
    }

    @C8197BsUTWEAMAI
    public void markState(Lifecycle.State state2) {
        C8255OooO0o0.OooOOO0(state2, "state");
        enforceMainThreadIfNeeded("markState");
        setCurrentState(state2);
    }

    public void removeObserver(LifecycleObserver lifecycleObserver) {
        C8255OooO0o0.OooOOO0(lifecycleObserver, "observer");
        enforceMainThreadIfNeeded("removeObserver");
        this.observerMap.SJowARcXwM(lifecycleObserver);
    }

    public void setCurrentState(Lifecycle.State state2) {
        C8255OooO0o0.OooOOO0(state2, "state");
        enforceMainThreadIfNeeded("setCurrentState");
        moveToState(state2);
    }

    private LifecycleRegistry(LifecycleOwner lifecycleOwner2, boolean z) {
        this.enforceMainThread = z;
        this.observerMap = new C0656HISPj7KHQ7();
        Lifecycle.State state2 = Lifecycle.State.INITIALIZED;
        this.state = state2;
        this.parentStates = new ArrayList<>();
        this.lifecycleOwner = new WeakReference<>(lifecycleOwner2);
        this._currentStateFlow = C8503Oooooo0.HISPj7KHQ7(state2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LifecycleRegistry(LifecycleOwner lifecycleOwner2) {
        this(lifecycleOwner2, true);
        C8255OooO0o0.OooOOO0(lifecycleOwner2, IronSourceConstants.EVENTS_PROVIDER);
    }
}
