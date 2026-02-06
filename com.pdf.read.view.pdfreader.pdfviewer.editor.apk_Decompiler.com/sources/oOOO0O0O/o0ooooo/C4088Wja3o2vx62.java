package oOOO0O0O.o0OOOoO;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4088Wja3o2vx62 implements ObjectEncoder {
    private static final FieldDescriptor APPLICATIONBUILD_DESCRIPTOR = FieldDescriptor.of("applicationBuild");
    private static final FieldDescriptor COUNTRY_DESCRIPTOR = FieldDescriptor.of("country");
    private static final FieldDescriptor DEVICE_DESCRIPTOR = FieldDescriptor.of("device");
    private static final FieldDescriptor FINGERPRINT_DESCRIPTOR = FieldDescriptor.of("fingerprint");
    private static final FieldDescriptor HARDWARE_DESCRIPTOR = FieldDescriptor.of("hardware");
    public static final C4088Wja3o2vx62 HISPj7KHQ7 = new Object();
    private static final FieldDescriptor LOCALE_DESCRIPTOR = FieldDescriptor.of("locale");
    private static final FieldDescriptor MANUFACTURER_DESCRIPTOR = FieldDescriptor.of("manufacturer");
    private static final FieldDescriptor MCCMNC_DESCRIPTOR = FieldDescriptor.of("mccMnc");
    private static final FieldDescriptor MODEL_DESCRIPTOR = FieldDescriptor.of("model");
    private static final FieldDescriptor OSBUILD_DESCRIPTOR = FieldDescriptor.of("osBuild");
    private static final FieldDescriptor PRODUCT_DESCRIPTOR = FieldDescriptor.of(AppLovinEventTypes.USER_VIEWED_PRODUCT);
    private static final FieldDescriptor SDKVERSION_DESCRIPTOR = FieldDescriptor.of("sdkVersion");

    public final void encode(Object obj, Object obj2) {
        C4060HISPj7KHQ7 hISPj7KHQ7 = (C4060HISPj7KHQ7) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(SDKVERSION_DESCRIPTOR, (Object) hISPj7KHQ7.OooO0OO());
        objectEncoderContext.add(MODEL_DESCRIPTOR, (Object) hISPj7KHQ7.OyIbF7L6XB());
        objectEncoderContext.add(HARDWARE_DESCRIPTOR, (Object) hISPj7KHQ7.BsUTWEAMAI());
        objectEncoderContext.add(DEVICE_DESCRIPTOR, (Object) hISPj7KHQ7.eyd3OXAZgV());
        objectEncoderContext.add(PRODUCT_DESCRIPTOR, (Object) hISPj7KHQ7.OooO0O0());
        objectEncoderContext.add(OSBUILD_DESCRIPTOR, (Object) hISPj7KHQ7.OooO00o());
        objectEncoderContext.add(MANUFACTURER_DESCRIPTOR, (Object) hISPj7KHQ7.cWbN6pumKk());
        objectEncoderContext.add(FINGERPRINT_DESCRIPTOR, (Object) hISPj7KHQ7.DxDJysLV5r());
        objectEncoderContext.add(LOCALE_DESCRIPTOR, (Object) hISPj7KHQ7.R7N8DF4OVS());
        objectEncoderContext.add(COUNTRY_DESCRIPTOR, (Object) hISPj7KHQ7.Wja3o2vx62());
        objectEncoderContext.add(MCCMNC_DESCRIPTOR, (Object) hISPj7KHQ7.SJowARcXwM());
        objectEncoderContext.add(APPLICATIONBUILD_DESCRIPTOR, (Object) hISPj7KHQ7.HISPj7KHQ7());
    }
}
