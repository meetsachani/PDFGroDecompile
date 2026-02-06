package com.google.firebase.inappmessaging;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum EventType implements C6132Oooo {
    UNKNOWN_EVENT_TYPE(0),
    IMPRESSION_EVENT_TYPE(1),
    CLICK_EVENT_TYPE(2);
    
    public static final int CLICK_EVENT_TYPE_VALUE = 2;
    public static final int IMPRESSION_EVENT_TYPE_VALUE = 1;
    public static final int UNKNOWN_EVENT_TYPE_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    public static final class EventTypeVerifier implements C6142OoooO0 {
        static final C6142OoooO0 INSTANCE = null;

        static {
            INSTANCE = new EventTypeVerifier();
        }

        private EventTypeVerifier() {
        }

        public boolean isInRange(int i) {
            return EventType.forNumber(i) != null;
        }
    }

    static {
        internalValueMap = new C6143OoooO00() {
            public EventType findValueByNumber(int i) {
                return EventType.forNumber(i);
            }
        };
    }

    private EventType(int i) {
        this.value = i;
    }

    public static EventType forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_EVENT_TYPE;
        }
        if (i == 1) {
            return IMPRESSION_EVENT_TYPE;
        }
        if (i != 2) {
            return null;
        }
        return CLICK_EVENT_TYPE;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return EventTypeVerifier.INSTANCE;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static EventType valueOf(int i) {
        return forNumber(i);
    }
}
