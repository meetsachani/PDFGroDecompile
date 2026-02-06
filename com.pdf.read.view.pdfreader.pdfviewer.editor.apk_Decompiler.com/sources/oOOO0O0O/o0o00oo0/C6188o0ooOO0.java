package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import com.google.protobuf.C5699OooOo0o;
import com.google.protobuf.C5728OooooO0;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.OooO;
import com.google.protobuf.OyIbF7L6XB;
import com.google.protobuf.WireFormat$FieldType;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* renamed from: oOOO0O0O.o0o00oo0.o0ooOO0  reason: case insensitive filesystem */
public final class C6188o0ooOO0 {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final Object key;
    private final o00oO0O metadata;
    private final Object value;

    private C6188o0ooOO0(WireFormat$FieldType wireFormat$FieldType, Object obj, WireFormat$FieldType wireFormat$FieldType2, Object obj2) {
        this.metadata = new o00oO0O(wireFormat$FieldType, obj, wireFormat$FieldType2, obj2);
        this.key = obj;
        this.value = obj2;
    }

    public static <K, V> int computeSerializedSize(o00oO0O o00oo0o, K k, V v) {
        return C5699OooOo0o.computeElementSize(o00oo0o.valueType, 2, v) + C5699OooOo0o.computeElementSize(o00oo0o.keyType, 1, k);
    }

    public static <K, V> C6188o0ooOO0 newDefaultInstance(WireFormat$FieldType wireFormat$FieldType, K k, WireFormat$FieldType wireFormat$FieldType2, V v) {
        return new C6188o0ooOO0(wireFormat$FieldType, k, wireFormat$FieldType2, v);
    }

    public static <T> T parseField(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo, WireFormat$FieldType wireFormat$FieldType, T t) throws IOException {
        int i = C6186o00oO0o.$SwitchMap$com$google$protobuf$WireFormat$FieldType[wireFormat$FieldType.ordinal()];
        if (i == 1) {
            oo0o0Oo builder = ((o0O0O00) t).toBuilder();
            oyIbF7L6XB.readMessage(builder, oooOo);
            return builder.buildPartial();
        } else if (i == 2) {
            return Integer.valueOf(oyIbF7L6XB.readEnum());
        } else {
            if (i != 3) {
                return C5699OooOo0o.readPrimitiveField(oyIbF7L6XB, wireFormat$FieldType, true);
            }
            throw new RuntimeException("Groups are not allowed in maps.");
        }
    }

    public static <K, V> void writeTo(OooO oooO, o00oO0O o00oo0o, K k, V v) throws IOException {
        C5699OooOo0o.writeElement(oooO, o00oo0o.keyType, 1, k);
        C5699OooOo0o.writeElement(oooO, o00oo0o.valueType, 2, v);
    }

    public int computeMessageSize(int i, Object obj, Object obj2) {
        return OooO.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, obj, obj2)) + OooO.computeTagSize(i);
    }

    public Object getKey() {
        return this.key;
    }

    public o00oO0O getMetadata() {
        return this.metadata;
    }

    public Object getValue() {
        return this.value;
    }

    public Map.Entry<Object, Object> parseEntry(ByteString byteString, OooOo oooOo) throws IOException {
        return parseEntry(byteString.newCodedInput(), this.metadata, oooOo);
    }

    public void parseInto(MapFieldLite<Object, Object> mapFieldLite, OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
        int pushLimit = oyIbF7L6XB.pushLimit(oyIbF7L6XB.readRawVarint32());
        o00oO0O o00oo0o = this.metadata;
        Object obj = o00oo0o.defaultKey;
        Object obj2 = o00oo0o.defaultValue;
        while (true) {
            int readTag = oyIbF7L6XB.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == C5728OooooO0.makeTag(1, this.metadata.keyType.getWireType())) {
                obj = parseField(oyIbF7L6XB, oooOo, this.metadata.keyType, obj);
            } else if (readTag == C5728OooooO0.makeTag(2, this.metadata.valueType.getWireType())) {
                obj2 = parseField(oyIbF7L6XB, oooOo, this.metadata.valueType, obj2);
            } else if (!oyIbF7L6XB.skipField(readTag)) {
                break;
            }
        }
        oyIbF7L6XB.checkLastTagWas(0);
        oyIbF7L6XB.popLimit(pushLimit);
        mapFieldLite.put(obj, obj2);
    }

    public void serializeTo(OooO oooO, int i, Object obj, Object obj2) throws IOException {
        oooO.writeTag(i, 2);
        oooO.writeUInt32NoTag(computeSerializedSize(this.metadata, obj, obj2));
        writeTo(oooO, this.metadata, obj, obj2);
    }

    public static <K, V> Map.Entry<K, V> parseEntry(OyIbF7L6XB oyIbF7L6XB, o00oO0O o00oo0o, OooOo oooOo) throws IOException {
        Object obj = o00oo0o.defaultKey;
        Object obj2 = o00oo0o.defaultValue;
        while (true) {
            int readTag = oyIbF7L6XB.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == C5728OooooO0.makeTag(1, o00oo0o.keyType.getWireType())) {
                obj = parseField(oyIbF7L6XB, oooOo, o00oo0o.keyType, obj);
            } else if (readTag == C5728OooooO0.makeTag(2, o00oo0o.valueType.getWireType())) {
                obj2 = parseField(oyIbF7L6XB, oooOo, o00oo0o.valueType, obj2);
            } else if (!oyIbF7L6XB.skipField(readTag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    private C6188o0ooOO0(o00oO0O o00oo0o, Object obj, Object obj2) {
        this.metadata = o00oo0o;
        this.key = obj;
        this.value = obj2;
    }
}
