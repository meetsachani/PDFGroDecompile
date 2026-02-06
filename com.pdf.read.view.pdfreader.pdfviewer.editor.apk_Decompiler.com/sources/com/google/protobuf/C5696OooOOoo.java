package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0o00oo0.C6126OooOoO0;
import oOOO0O0O.o0o00oo0.C6165o00000Oo;
import oOOO0O0O.o0o00oo0.C6168o00000oo;
import oOOO0O0O.o0o00oo0.C6182o0000oo;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o0000;
import oOOO0O0O.o0o00oo0.o000O000;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00oo0.oo0o0Oo;

/* renamed from: com.google.protobuf.OooOOoo  reason: case insensitive filesystem */
public final class C5696OooOOoo extends C6126OooOoO0 {
    public int extensionNumber(Map.Entry<?, ?> entry) {
        return ((C5704OooOoo0) entry.getKey()).getNumber();
    }

    public Object findExtensionByNumber(OooOo oooOo, o0O0O00 o0o0o00, int i) {
        return oooOo.findLiteExtensionByNumber(o0o0o00, i);
    }

    public C5699OooOo0o getExtensions(Object obj) {
        return ((C5702OooOoOO) obj).extensions;
    }

    public C5699OooOo0o getMutableExtensions(Object obj) {
        return ((C5702OooOoOO) obj).ensureExtensionsAreMutable();
    }

    public boolean hasExtensions(o0O0O00 o0o0o00) {
        return o0o0o00 instanceof C5702OooOoOO;
    }

    public void makeImmutable(Object obj) {
        getExtensions(obj).makeImmutable();
    }

    public <UT, UB> UB parseExtension(Object obj, C6168o00000oo o00000oo, Object obj2, OooOo oooOo, C5699OooOo0o oooOo0o, UB ub, C5718OoooO00 ooooO00) throws IOException {
        Object obj3;
        Object field;
        ArrayList arrayList;
        C5703OooOoo oooOoo = (C5703OooOoo) obj2;
        int number = oooOoo.getNumber();
        if (!oooOoo.descriptor.isRepeated() || !oooOoo.descriptor.isPacked()) {
            if (oooOoo.getLiteType() != WireFormat$FieldType.ENUM) {
                switch (C5694OooOOo.$SwitchMap$com$google$protobuf$WireFormat$FieldType[oooOoo.getLiteType().ordinal()]) {
                    case 1:
                        obj3 = Double.valueOf(((OooO0O0) o00000oo).readDouble());
                        break;
                    case 2:
                        obj3 = Float.valueOf(((OooO0O0) o00000oo).readFloat());
                        break;
                    case 3:
                        obj3 = Long.valueOf(((OooO0O0) o00000oo).readInt64());
                        break;
                    case 4:
                        obj3 = Long.valueOf(((OooO0O0) o00000oo).readUInt64());
                        break;
                    case 5:
                        obj3 = Integer.valueOf(((OooO0O0) o00000oo).readInt32());
                        break;
                    case 6:
                        obj3 = Long.valueOf(((OooO0O0) o00000oo).readFixed64());
                        break;
                    case 7:
                        obj3 = Integer.valueOf(((OooO0O0) o00000oo).readFixed32());
                        break;
                    case 8:
                        obj3 = Boolean.valueOf(((OooO0O0) o00000oo).readBool());
                        break;
                    case 9:
                        obj3 = Integer.valueOf(((OooO0O0) o00000oo).readUInt32());
                        break;
                    case 10:
                        obj3 = Integer.valueOf(((OooO0O0) o00000oo).readSFixed32());
                        break;
                    case 11:
                        obj3 = Long.valueOf(((OooO0O0) o00000oo).readSFixed64());
                        break;
                    case 12:
                        obj3 = Integer.valueOf(((OooO0O0) o00000oo).readSInt32());
                        break;
                    case 13:
                        obj3 = Long.valueOf(((OooO0O0) o00000oo).readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        obj3 = ((OooO0O0) o00000oo).readBytes();
                        break;
                    case 16:
                        obj3 = ((OooO0O0) o00000oo).readString();
                        break;
                    case 17:
                        if (!oooOoo.isRepeated()) {
                            Object field2 = oooOo0o.getField(oooOoo.descriptor);
                            if (field2 instanceof C5705OooOooO) {
                                o0000 schemaFor = C6165o00000Oo.getInstance().schemaFor(field2);
                                if (!((C5705OooOooO) field2).isMutable()) {
                                    Object newInstance = schemaFor.newInstance();
                                    schemaFor.mergeFrom(newInstance, field2);
                                    oooOo0o.setField(oooOoo.descriptor, newInstance);
                                    field2 = newInstance;
                                }
                                ((OooO0O0) o00000oo).mergeGroupField(field2, schemaFor, oooOo);
                                return ub;
                            }
                        }
                        obj3 = ((OooO0O0) o00000oo).readGroup(oooOoo.getMessageDefaultInstance().getClass(), oooOo);
                        break;
                    case 18:
                        if (!oooOoo.isRepeated()) {
                            Object field3 = oooOo0o.getField(oooOoo.descriptor);
                            if (field3 instanceof C5705OooOooO) {
                                o0000 schemaFor2 = C6165o00000Oo.getInstance().schemaFor(field3);
                                if (!((C5705OooOooO) field3).isMutable()) {
                                    Object newInstance2 = schemaFor2.newInstance();
                                    schemaFor2.mergeFrom(newInstance2, field3);
                                    oooOo0o.setField(oooOoo.descriptor, newInstance2);
                                    field3 = newInstance2;
                                }
                                ((OooO0O0) o00000oo).mergeMessageField(field3, schemaFor2, oooOo);
                                return ub;
                            }
                        }
                        obj3 = ((OooO0O0) o00000oo).readMessage(oooOoo.getMessageDefaultInstance().getClass(), oooOo);
                        break;
                    default:
                        obj3 = null;
                        break;
                }
            } else {
                int readInt32 = ((OooO0O0) o00000oo).readInt32();
                if (oooOoo.descriptor.getEnumType().findValueByNumber(readInt32) == null) {
                    return C6182o0000oo.storeUnknownEnum(obj, number, readInt32, ub, ooooO00);
                }
                obj3 = Integer.valueOf(readInt32);
            }
            if (oooOoo.isRepeated()) {
                oooOo0o.addRepeatedField(oooOoo.descriptor, obj3);
            } else {
                int i = C5694OooOOo.$SwitchMap$com$google$protobuf$WireFormat$FieldType[oooOoo.getLiteType().ordinal()];
                if ((i == 17 || i == 18) && (field = oooOo0o.getField(oooOoo.descriptor)) != null) {
                    obj3 = C5706OooOooo.mergeMessage(field, obj3);
                }
                oooOo0o.setField(oooOoo.descriptor, obj3);
            }
        } else {
            switch (C5694OooOOo.$SwitchMap$com$google$protobuf$WireFormat$FieldType[oooOoo.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    ((OooO0O0) o00000oo).readEnumList(arrayList);
                    ub = C6182o0000oo.filterUnknownEnumList(obj, number, (List<Integer>) arrayList, oooOoo.descriptor.getEnumType(), ub, ooooO00);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + oooOoo.descriptor.getLiteType());
            }
            oooOo0o.setField(oooOoo.descriptor, arrayList);
        }
        return ub;
    }

    public void parseLengthPrefixedMessageSetItem(C6168o00000oo o00000oo, Object obj, OooOo oooOo, C5699OooOo0o oooOo0o) throws IOException {
        C5703OooOoo oooOoo = (C5703OooOoo) obj;
        oooOo0o.setField(oooOoo.descriptor, ((OooO0O0) o00000oo).readMessage(oooOoo.getMessageDefaultInstance().getClass(), oooOo));
    }

    public void parseMessageSetItem(ByteString byteString, Object obj, OooOo oooOo, C5699OooOo0o oooOo0o) throws IOException {
        C5703OooOoo oooOoo = (C5703OooOoo) obj;
        oo0o0Oo newBuilderForType = oooOoo.getMessageDefaultInstance().newBuilderForType();
        OyIbF7L6XB newCodedInput = byteString.newCodedInput();
        newBuilderForType.mergeFrom(newCodedInput, oooOo);
        oooOo0o.setField(oooOoo.descriptor, newBuilderForType.buildPartial());
        newCodedInput.checkLastTagWas(0);
    }

    public void serializeExtension(o000O000 o000o000, Map.Entry<?, ?> entry) throws IOException {
        C5704OooOoo0 oooOoo0 = (C5704OooOoo0) entry.getKey();
        if (oooOoo0.isRepeated()) {
            switch (C5694OooOOo.$SwitchMap$com$google$protobuf$WireFormat$FieldType[oooOoo0.getLiteType().ordinal()]) {
                case 1:
                    C6182o0000oo.writeDoubleList(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 2:
                    C6182o0000oo.writeFloatList(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 3:
                    C6182o0000oo.writeInt64List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 4:
                    C6182o0000oo.writeUInt64List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 5:
                    C6182o0000oo.writeInt32List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 6:
                    C6182o0000oo.writeFixed64List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 7:
                    C6182o0000oo.writeFixed32List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 8:
                    C6182o0000oo.writeBoolList(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 9:
                    C6182o0000oo.writeUInt32List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 10:
                    C6182o0000oo.writeSFixed32List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 11:
                    C6182o0000oo.writeSFixed64List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 12:
                    C6182o0000oo.writeSInt32List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 13:
                    C6182o0000oo.writeSInt64List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 14:
                    C6182o0000oo.writeInt32List(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, oooOoo0.isPacked());
                    return;
                case 15:
                    C6182o0000oo.writeBytesList(oooOoo0.getNumber(), (List) entry.getValue(), o000o000);
                    return;
                case 16:
                    C6182o0000oo.writeStringList(oooOoo0.getNumber(), (List) entry.getValue(), o000o000);
                    return;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        C6182o0000oo.writeGroupList(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, C6165o00000Oo.getInstance().schemaFor(list.get(0).getClass()));
                        return;
                    }
                    return;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        C6182o0000oo.writeMessageList(oooOoo0.getNumber(), (List) entry.getValue(), o000o000, C6165o00000Oo.getInstance().schemaFor(list2.get(0).getClass()));
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            switch (C5694OooOOo.$SwitchMap$com$google$protobuf$WireFormat$FieldType[oooOoo0.getLiteType().ordinal()]) {
                case 1:
                    ((OooOO0O) o000o000).writeDouble(oooOoo0.getNumber(), ((Double) entry.getValue()).doubleValue());
                    return;
                case 2:
                    ((OooOO0O) o000o000).writeFloat(oooOoo0.getNumber(), ((Float) entry.getValue()).floatValue());
                    return;
                case 3:
                    ((OooOO0O) o000o000).writeInt64(oooOoo0.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 4:
                    ((OooOO0O) o000o000).writeUInt64(oooOoo0.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 5:
                    ((OooOO0O) o000o000).writeInt32(oooOoo0.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 6:
                    ((OooOO0O) o000o000).writeFixed64(oooOoo0.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 7:
                    ((OooOO0O) o000o000).writeFixed32(oooOoo0.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 8:
                    ((OooOO0O) o000o000).writeBool(oooOoo0.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    return;
                case 9:
                    ((OooOO0O) o000o000).writeUInt32(oooOoo0.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 10:
                    ((OooOO0O) o000o000).writeSFixed32(oooOoo0.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 11:
                    ((OooOO0O) o000o000).writeSFixed64(oooOoo0.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 12:
                    ((OooOO0O) o000o000).writeSInt32(oooOoo0.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 13:
                    ((OooOO0O) o000o000).writeSInt64(oooOoo0.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 14:
                    ((OooOO0O) o000o000).writeInt32(oooOoo0.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 15:
                    ((OooOO0O) o000o000).writeBytes(oooOoo0.getNumber(), (ByteString) entry.getValue());
                    return;
                case 16:
                    ((OooOO0O) o000o000).writeString(oooOoo0.getNumber(), (String) entry.getValue());
                    return;
                case 17:
                    ((OooOO0O) o000o000).writeGroup(oooOoo0.getNumber(), entry.getValue(), C6165o00000Oo.getInstance().schemaFor(entry.getValue().getClass()));
                    return;
                case 18:
                    ((OooOO0O) o000o000).writeMessage(oooOoo0.getNumber(), entry.getValue(), C6165o00000Oo.getInstance().schemaFor(entry.getValue().getClass()));
                    return;
                default:
                    return;
            }
        }
    }

    public void setExtensions(Object obj, C5699OooOo0o oooOo0o) {
        ((C5702OooOoOO) obj).extensions = oooOo0o;
    }
}
