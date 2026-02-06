package androidx.test.services.events.discovery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.services.events.discovery.TestDiscoveryEvent;

final class TestDiscoveryEventFactory implements Parcelable.Creator<TestDiscoveryEvent> {

    /* renamed from: androidx.test.services.events.discovery.TestDiscoveryEventFactory$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] HISPj7KHQ7;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.test.services.events.discovery.TestDiscoveryEvent$EventType[] r0 = androidx.test.services.events.discovery.TestDiscoveryEvent.EventType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                HISPj7KHQ7 = r0
                androidx.test.services.events.discovery.TestDiscoveryEvent$EventType r1 = androidx.test.services.events.discovery.TestDiscoveryEvent.EventType.STARTED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = HISPj7KHQ7     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.test.services.events.discovery.TestDiscoveryEvent$EventType r1 = androidx.test.services.events.discovery.TestDiscoveryEvent.EventType.TEST_FOUND     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = HISPj7KHQ7     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.test.services.events.discovery.TestDiscoveryEvent$EventType r1 = androidx.test.services.events.discovery.TestDiscoveryEvent.EventType.ERROR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = HISPj7KHQ7     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.test.services.events.discovery.TestDiscoveryEvent$EventType r1 = androidx.test.services.events.discovery.TestDiscoveryEvent.EventType.FINISHED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.test.services.events.discovery.TestDiscoveryEventFactory.AnonymousClass1.<clinit>():void");
        }
    }

    public final Object createFromParcel(Parcel parcel) {
        Object testFoundEvent;
        TestDiscoveryEvent.EventType valueOf = TestDiscoveryEvent.EventType.valueOf(parcel.readString());
        int i = AnonymousClass1.HISPj7KHQ7[valueOf.ordinal()];
        if (i == 1) {
            return new TestDiscoveryStartedEvent();
        }
        if (i == 2) {
            testFoundEvent = new TestFoundEvent(parcel);
        } else if (i == 3) {
            testFoundEvent = new TestDiscoveryErrorEvent(parcel);
        } else if (i == 4) {
            return new TestDiscoveryFinishedEvent();
        } else {
            throw new IllegalArgumentException("Unhandled event type: " + valueOf);
        }
        return testFoundEvent;
    }

    public final Object[] newArray(int i) {
        return new TestDiscoveryEvent[i];
    }
}
