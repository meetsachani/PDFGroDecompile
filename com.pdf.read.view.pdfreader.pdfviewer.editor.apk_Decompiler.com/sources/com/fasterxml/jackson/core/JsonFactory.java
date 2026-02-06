package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.format.MatchStrength;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.io.InputDecorator;
import com.fasterxml.jackson.core.io.OutputDecorator;
import com.fasterxml.jackson.core.io.SerializedString;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.CharArrayReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;
import java.lang.ref.SoftReference;
import java.net.URL;
import oOOO0O0O.o0OO0O0.SJowARcXwM;
import oOOO0O0O.o0OO0O0O.BsUTWEAMAI;
import oOOO0O0O.o0OO0O0O.HISPj7KHQ7;
import oOOO0O0O.o0OO0O0O.OyIbF7L6XB;
import oOOO0O0O.o0OO0O0O.R7N8DF4OVS;
import oOOO0O0O.o0OO0O0O.cWbN6pumKk;
import oOOO0O0O.o0OO0OoO.DxDJysLV5r;
import oOOO0O0O.o0OO0OoO.Wja3o2vx62;
import oOOO0O0O.o0OOooO0.C4494HISPj7KHQ7;
import oOOO0O0O.o0OoOoO.C4735BsUTWEAMAI;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4739Wja3o2vx62;
import oOOO0O0O.o0OoOoO.C4740cWbN6pumKk;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

public class JsonFactory implements Serializable {
    protected static final int DEFAULT_FACTORY_FEATURE_FLAGS = Feature.collectDefaults();
    protected static final int DEFAULT_GENERATOR_FEATURE_FLAGS = JsonGenerator$Feature.collectDefaults();
    protected static final int DEFAULT_PARSER_FEATURE_FLAGS = JsonParser$Feature.collectDefaults();
    private static final C4740cWbN6pumKk DEFAULT_ROOT_VALUE_SEPARATOR = DefaultPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
    public static final String FORMAT_NAME_JSON = "JSON";
    protected static final ThreadLocal<SoftReference<C4494HISPj7KHQ7>> _recyclerRef = new ThreadLocal<>();
    private static final long serialVersionUID = 1;
    protected final transient Wja3o2vx62 _byteSymbolCanonicalizer;
    protected CharacterEscapes _characterEscapes;
    protected int _factoryFeatures;
    protected int _generatorFeatures;
    protected InputDecorator _inputDecorator;
    protected C4735BsUTWEAMAI _objectCodec;
    protected OutputDecorator _outputDecorator;
    protected int _parserFeatures;
    protected final transient DxDJysLV5r _rootCharSymbols;
    protected C4740cWbN6pumKk _rootValueSeparator;

    public enum Feature {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true);
        
        private final boolean _defaultState;

        private Feature(boolean z) {
            this._defaultState = z;
        }

        public static int collectDefaults() {
            int i = 0;
            for (Feature feature : values()) {
                if (feature.enabledByDefault()) {
                    i |= feature.getMask();
                }
            }
            return i;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i) {
            return (i & getMask()) != 0;
        }

        public int getMask() {
            return 1 << ordinal();
        }
    }

    public JsonFactory() {
        this((C4735BsUTWEAMAI) null);
    }

    public void _checkInvalidCopy(Class<?> cls) {
        if (getClass() != cls) {
            throw new IllegalStateException("Failed copy(): " + getClass().getName() + " (version: " + version() + ") does not override copy(); it has to");
        }
    }

    public oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext(Object obj, boolean z) {
        return new oOOO0O0O.o0OO0O0.Wja3o2vx62(_getBufferRecycler(), obj, z);
    }

    public C4741eyd3OXAZgV _createGenerator(Writer writer, oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62) throws IOException {
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(wja3o2vx62, this._generatorFeatures, writer);
        CharacterEscapes characterEscapes = this._characterEscapes;
        if (characterEscapes != null) {
            oyIbF7L6XB.o0000Oo = characterEscapes;
            oyIbF7L6XB.o0000o0O = characterEscapes.getEscapeCodesForAscii();
        }
        C4740cWbN6pumKk cwbn6pumkk = this._rootValueSeparator;
        if (cwbn6pumkk != DEFAULT_ROOT_VALUE_SEPARATOR) {
            oyIbF7L6XB.o0000o0o = cwbn6pumkk;
        }
        return oyIbF7L6XB;
    }

    public C4736DxDJysLV5r _createParser(InputStream inputStream, oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62) throws IOException {
        return new HISPj7KHQ7(wja3o2vx62, inputStream).HISPj7KHQ7(this._parserFeatures, this._byteSymbolCanonicalizer, this._rootCharSymbols, this._factoryFeatures);
    }

    public C4741eyd3OXAZgV _createUTF8Generator(OutputStream outputStream, oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62) throws IOException {
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(wja3o2vx62, this._generatorFeatures, outputStream);
        CharacterEscapes characterEscapes = this._characterEscapes;
        if (characterEscapes != null) {
            cwbn6pumkk.o0000Oo = characterEscapes;
            cwbn6pumkk.o0000o0O = characterEscapes.getEscapeCodesForAscii();
        }
        C4740cWbN6pumKk cwbn6pumkk2 = this._rootValueSeparator;
        if (cwbn6pumkk2 != DEFAULT_ROOT_VALUE_SEPARATOR) {
            cwbn6pumkk.o0000o0o = cwbn6pumkk2;
        }
        return cwbn6pumkk;
    }

    public Writer _createWriter(OutputStream outputStream, JsonEncoding jsonEncoding, oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62) throws IOException {
        return jsonEncoding == JsonEncoding.UTF8 ? new SJowARcXwM(wja3o2vx62, outputStream) : new OutputStreamWriter(outputStream, jsonEncoding.getJavaName());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = r0.decorate(r3, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.InputStream _decorate(java.io.InputStream r2, oOOO0O0O.o0OO0O0.Wja3o2vx62 r3) throws java.io.IOException {
        /*
            r1 = this;
            com.fasterxml.jackson.core.io.InputDecorator r0 = r1._inputDecorator
            if (r0 == 0) goto L_0x000b
            java.io.InputStream r3 = r0.decorate((oOOO0O0O.o0OO0O0.Wja3o2vx62) r3, (java.io.InputStream) r2)
            if (r3 == 0) goto L_0x000b
            return r3
        L_0x000b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonFactory._decorate(java.io.InputStream, oOOO0O0O.o0OO0O0.Wja3o2vx62):java.io.InputStream");
    }

    public C4494HISPj7KHQ7 _getBufferRecycler() {
        if (!isEnabled(Feature.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING)) {
            return new C4494HISPj7KHQ7();
        }
        ThreadLocal<SoftReference<C4494HISPj7KHQ7>> threadLocal = _recyclerRef;
        SoftReference softReference = threadLocal.get();
        C4494HISPj7KHQ7 hISPj7KHQ7 = softReference == null ? null : (C4494HISPj7KHQ7) softReference.get();
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7;
        }
        C4494HISPj7KHQ7 hISPj7KHQ72 = new C4494HISPj7KHQ7();
        threadLocal.set(new SoftReference(hISPj7KHQ72));
        return hISPj7KHQ72;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r0 = r3.getHost();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.io.InputStream _optimizedStreamFromURL(java.net.URL r3) throws java.io.IOException {
        /*
            r2 = this;
            java.lang.String r0 = r3.getProtocol()
            java.lang.String r1 = "file"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x002e
            java.lang.String r0 = r3.getHost()
            if (r0 == 0) goto L_0x0018
            int r0 = r0.length()
            if (r0 != 0) goto L_0x002e
        L_0x0018:
            java.lang.String r0 = r3.getPath()
            r1 = 37
            int r0 = r0.indexOf(r1)
            if (r0 >= 0) goto L_0x002e
            java.io.FileInputStream r0 = new java.io.FileInputStream
            java.lang.String r3 = r3.getPath()
            r0.<init>(r3)
            return r0
        L_0x002e:
            java.io.InputStream r3 = r3.openStream()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonFactory._optimizedStreamFromURL(java.net.URL):java.io.InputStream");
    }

    public boolean canHandleBinaryNatively() {
        return false;
    }

    public boolean canUseCharArrays() {
        return true;
    }

    public boolean canUseSchema(C4739Wja3o2vx62 wja3o2vx62) {
        String formatName = getFormatName();
        return formatName != null && formatName.equals(wja3o2vx62.HISPj7KHQ7());
    }

    public final JsonFactory configure(Feature feature, boolean z) {
        return z ? enable(feature) : disable(feature);
    }

    public JsonFactory copy() {
        _checkInvalidCopy(JsonFactory.class);
        return new JsonFactory(this, (C4735BsUTWEAMAI) null);
    }

    public C4741eyd3OXAZgV createGenerator(File file, JsonEncoding jsonEncoding) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(fileOutputStream, true);
        _createContext.eyd3OXAZgV = jsonEncoding;
        return jsonEncoding == JsonEncoding.UTF8 ? _createUTF8Generator(_decorate((OutputStream) fileOutputStream, _createContext), _createContext) : _createGenerator(_decorate(_createWriter(fileOutputStream, jsonEncoding, _createContext), _createContext), _createContext);
    }

    @Deprecated
    public C4741eyd3OXAZgV createJsonGenerator(OutputStream outputStream) throws IOException {
        return createGenerator(outputStream, JsonEncoding.UTF8);
    }

    @Deprecated
    public C4736DxDJysLV5r createJsonParser(File file) throws IOException, JsonParseException {
        return createParser(file);
    }

    public C4736DxDJysLV5r createParser(File file) throws IOException, JsonParseException {
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(file, true);
        return _createParser(_decorate((InputStream) new FileInputStream(file), _createContext), _createContext);
    }

    public JsonFactory disable(Feature feature) {
        this._factoryFeatures = feature.getMask() & this._factoryFeatures;
        return this;
    }

    public JsonFactory enable(Feature feature) {
        this._factoryFeatures = feature.getMask() | this._factoryFeatures;
        return this;
    }

    public CharacterEscapes getCharacterEscapes() {
        return this._characterEscapes;
    }

    public C4735BsUTWEAMAI getCodec() {
        return null;
    }

    public String getFormatName() {
        if (getClass() == JsonFactory.class) {
            return FORMAT_NAME_JSON;
        }
        return null;
    }

    public Class<Object> getFormatReadFeatureType() {
        return null;
    }

    public Class<Object> getFormatWriteFeatureType() {
        return null;
    }

    public InputDecorator getInputDecorator() {
        return this._inputDecorator;
    }

    public OutputDecorator getOutputDecorator() {
        return this._outputDecorator;
    }

    public String getRootValueSeparator() {
        C4740cWbN6pumKk cwbn6pumkk = this._rootValueSeparator;
        if (cwbn6pumkk == null) {
            return null;
        }
        return cwbn6pumkk.getValue();
    }

    public MatchStrength hasFormat(oOOO0O0O.o0OO0.HISPj7KHQ7 hISPj7KHQ7) throws IOException {
        if (getClass() == JsonFactory.class) {
            return hasJSONFormat(hISPj7KHQ7);
        }
        return null;
    }

    public MatchStrength hasJSONFormat(oOOO0O0O.o0OO0.HISPj7KHQ7 hISPj7KHQ7) throws IOException {
        String str;
        if (hISPj7KHQ7.HISPj7KHQ7()) {
            byte nextByte = hISPj7KHQ7.nextByte();
            if (nextByte == -17) {
                if (hISPj7KHQ7.HISPj7KHQ7()) {
                    if (hISPj7KHQ7.nextByte() == -69) {
                        if (hISPj7KHQ7.HISPj7KHQ7()) {
                            if (hISPj7KHQ7.nextByte() == -65) {
                                if (hISPj7KHQ7.HISPj7KHQ7()) {
                                    nextByte = hISPj7KHQ7.nextByte();
                                }
                            }
                        }
                    }
                    return MatchStrength.NO_MATCH;
                }
            }
            byte b2 = nextByte & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b2 == 32 || b2 == 13 || b2 == 10 || b2 == 9) {
                throw null;
            } else if (b2 >= 0) {
                if (b2 == 123) {
                    throw null;
                } else if (b2 != 91) {
                    MatchStrength matchStrength = MatchStrength.WEAK_MATCH;
                    if (b2 != 34 && (b2 > 57 || b2 < 48)) {
                        if (b2 != 45) {
                            if (b2 == 110) {
                                str = "ull";
                            } else if (b2 == 116) {
                                str = "rue";
                            } else if (b2 != 102) {
                                return MatchStrength.NO_MATCH;
                            } else {
                                str = "alse";
                            }
                            int length = str.length();
                            for (int i = 0; i < length; i++) {
                                if (!hISPj7KHQ7.HISPj7KHQ7()) {
                                    return MatchStrength.INCONCLUSIVE;
                                }
                                if (hISPj7KHQ7.nextByte() != str.charAt(i)) {
                                    return MatchStrength.NO_MATCH;
                                }
                            }
                        } else {
                            throw null;
                        }
                    }
                    return matchStrength;
                } else {
                    throw null;
                }
            }
        }
        return MatchStrength.INCONCLUSIVE;
    }

    public final boolean isEnabled(Feature feature) {
        return (feature.getMask() & this._factoryFeatures) != 0;
    }

    public Object readResolve() {
        return new JsonFactory(this, (C4735BsUTWEAMAI) null);
    }

    public boolean requiresCustomCodec() {
        return false;
    }

    public boolean requiresPropertyOrdering() {
        return false;
    }

    public JsonFactory setCharacterEscapes(CharacterEscapes characterEscapes) {
        this._characterEscapes = characterEscapes;
        return this;
    }

    public JsonFactory setCodec(C4735BsUTWEAMAI bsUTWEAMAI) {
        return this;
    }

    public JsonFactory setInputDecorator(InputDecorator inputDecorator) {
        this._inputDecorator = inputDecorator;
        return this;
    }

    public JsonFactory setOutputDecorator(OutputDecorator outputDecorator) {
        this._outputDecorator = outputDecorator;
        return this;
    }

    public JsonFactory setRootValueSeparator(String str) {
        this._rootValueSeparator = str == null ? null : new SerializedString(str);
        return this;
    }

    public Version version() {
        return BsUTWEAMAI.HISPj7KHQ7;
    }

    public JsonFactory(JsonFactory jsonFactory, C4735BsUTWEAMAI bsUTWEAMAI) {
        this._rootCharSymbols = DxDJysLV5r.eyd3OXAZgV();
        long currentTimeMillis = System.currentTimeMillis();
        this._byteSymbolCanonicalizer = new Wja3o2vx62((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
        this._factoryFeatures = DEFAULT_FACTORY_FEATURE_FLAGS;
        this._parserFeatures = DEFAULT_PARSER_FEATURE_FLAGS;
        this._generatorFeatures = DEFAULT_GENERATOR_FEATURE_FLAGS;
        this._rootValueSeparator = DEFAULT_ROOT_VALUE_SEPARATOR;
        this._factoryFeatures = jsonFactory._factoryFeatures;
        this._parserFeatures = jsonFactory._parserFeatures;
        this._generatorFeatures = jsonFactory._generatorFeatures;
        this._characterEscapes = jsonFactory._characterEscapes;
        this._inputDecorator = jsonFactory._inputDecorator;
        this._outputDecorator = jsonFactory._outputDecorator;
        this._rootValueSeparator = jsonFactory._rootValueSeparator;
    }

    public C4736DxDJysLV5r _createParser(Reader reader, oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62) throws IOException {
        return new R7N8DF4OVS(wja3o2vx62, this._parserFeatures, reader, this._rootCharSymbols.cWbN6pumKk(this._factoryFeatures));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = r0.decorate(r3, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.OutputStream _decorate(java.io.OutputStream r2, oOOO0O0O.o0OO0O0.Wja3o2vx62 r3) throws java.io.IOException {
        /*
            r1 = this;
            com.fasterxml.jackson.core.io.OutputDecorator r0 = r1._outputDecorator
            if (r0 == 0) goto L_0x000b
            java.io.OutputStream r3 = r0.decorate((oOOO0O0O.o0OO0O0.Wja3o2vx62) r3, (java.io.OutputStream) r2)
            if (r3 == 0) goto L_0x000b
            return r3
        L_0x000b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonFactory._decorate(java.io.OutputStream, oOOO0O0O.o0OO0O0.Wja3o2vx62):java.io.OutputStream");
    }

    public final JsonFactory configure(JsonGenerator$Feature jsonGenerator$Feature, boolean z) {
        return z ? enable(jsonGenerator$Feature) : disable(jsonGenerator$Feature);
    }

    @Deprecated
    public C4741eyd3OXAZgV createJsonGenerator(OutputStream outputStream, JsonEncoding jsonEncoding) throws IOException {
        return createGenerator(outputStream, jsonEncoding);
    }

    @Deprecated
    public C4736DxDJysLV5r createJsonParser(InputStream inputStream) throws IOException, JsonParseException {
        return createParser(inputStream);
    }

    public C4736DxDJysLV5r createParser(InputStream inputStream) throws IOException, JsonParseException {
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(inputStream, false);
        return _createParser(_decorate(inputStream, _createContext), _createContext);
    }

    public JsonFactory disable(JsonGenerator$Feature jsonGenerator$Feature) {
        this._generatorFeatures = jsonGenerator$Feature.getMask() & this._generatorFeatures;
        return this;
    }

    public JsonFactory enable(JsonGenerator$Feature jsonGenerator$Feature) {
        this._generatorFeatures = jsonGenerator$Feature.getMask() | this._generatorFeatures;
        return this;
    }

    public final boolean isEnabled(JsonGenerator$Feature jsonGenerator$Feature) {
        return (jsonGenerator$Feature.getMask() & this._generatorFeatures) != 0;
    }

    public C4736DxDJysLV5r _createParser(byte[] bArr, int i, int i2, oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62) throws IOException {
        return new HISPj7KHQ7(wja3o2vx62, bArr, i, i2).HISPj7KHQ7(this._parserFeatures, this._byteSymbolCanonicalizer, this._rootCharSymbols, this._factoryFeatures);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = r0.decorate(r3, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.Reader _decorate(java.io.Reader r2, oOOO0O0O.o0OO0O0.Wja3o2vx62 r3) throws java.io.IOException {
        /*
            r1 = this;
            com.fasterxml.jackson.core.io.InputDecorator r0 = r1._inputDecorator
            if (r0 == 0) goto L_0x000b
            java.io.Reader r3 = r0.decorate((oOOO0O0O.o0OO0O0.Wja3o2vx62) r3, (java.io.Reader) r2)
            if (r3 == 0) goto L_0x000b
            return r3
        L_0x000b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonFactory._decorate(java.io.Reader, oOOO0O0O.o0OO0O0.Wja3o2vx62):java.io.Reader");
    }

    public final JsonFactory configure(JsonParser$Feature jsonParser$Feature, boolean z) {
        return z ? enable(jsonParser$Feature) : disable(jsonParser$Feature);
    }

    public C4741eyd3OXAZgV createGenerator(OutputStream outputStream) throws IOException {
        return createGenerator(outputStream, JsonEncoding.UTF8);
    }

    @Deprecated
    public C4741eyd3OXAZgV createJsonGenerator(Writer writer) throws IOException {
        return createGenerator(writer);
    }

    @Deprecated
    public C4736DxDJysLV5r createJsonParser(Reader reader) throws IOException, JsonParseException {
        return createParser(reader);
    }

    public C4736DxDJysLV5r createParser(Reader reader) throws IOException, JsonParseException {
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(reader, false);
        return _createParser(_decorate(reader, _createContext), _createContext);
    }

    public JsonFactory disable(JsonParser$Feature jsonParser$Feature) {
        this._parserFeatures = jsonParser$Feature.getMask() & this._parserFeatures;
        return this;
    }

    public JsonFactory enable(JsonParser$Feature jsonParser$Feature) {
        this._parserFeatures = jsonParser$Feature.getMask() | this._parserFeatures;
        return this;
    }

    public final boolean isEnabled(JsonParser$Feature jsonParser$Feature) {
        return (jsonParser$Feature.getMask() & this._parserFeatures) != 0;
    }

    public C4736DxDJysLV5r _createParser(char[] cArr, int i, int i2, oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62, boolean z) throws IOException {
        return new R7N8DF4OVS(wja3o2vx62, this._parserFeatures, this._rootCharSymbols.cWbN6pumKk(this._factoryFeatures), cArr, i, i + i2, z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = r0.decorate(r3, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.Writer _decorate(java.io.Writer r2, oOOO0O0O.o0OO0O0.Wja3o2vx62 r3) throws java.io.IOException {
        /*
            r1 = this;
            com.fasterxml.jackson.core.io.OutputDecorator r0 = r1._outputDecorator
            if (r0 == 0) goto L_0x000b
            java.io.Writer r3 = r0.decorate((oOOO0O0O.o0OO0O0.Wja3o2vx62) r3, (java.io.Writer) r2)
            if (r3 == 0) goto L_0x000b
            return r3
        L_0x000b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonFactory._decorate(java.io.Writer, oOOO0O0O.o0OO0O0.Wja3o2vx62):java.io.Writer");
    }

    public C4741eyd3OXAZgV createGenerator(OutputStream outputStream, JsonEncoding jsonEncoding) throws IOException {
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(outputStream, false);
        _createContext.eyd3OXAZgV = jsonEncoding;
        return jsonEncoding == JsonEncoding.UTF8 ? _createUTF8Generator(_decorate(outputStream, _createContext), _createContext) : _createGenerator(_decorate(_createWriter(outputStream, jsonEncoding, _createContext), _createContext), _createContext);
    }

    @Deprecated
    public C4736DxDJysLV5r createJsonParser(String str) throws IOException, JsonParseException {
        return createParser(str);
    }

    public C4736DxDJysLV5r createParser(String str) throws IOException, JsonParseException {
        int length = str.length();
        if (this._inputDecorator != null || length > 32768 || !canUseCharArrays()) {
            return createParser((Reader) new StringReader(str));
        }
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(str, true);
        if (_createContext.cWbN6pumKk == null) {
            char[] Wja3o2vx62 = _createContext.HISPj7KHQ7.Wja3o2vx62(0, length);
            _createContext.cWbN6pumKk = Wja3o2vx62;
            str.getChars(0, length, Wja3o2vx62, 0);
            return _createParser(Wja3o2vx62, 0, length, _createContext, true);
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }

    public JsonFactory(C4735BsUTWEAMAI bsUTWEAMAI) {
        this._rootCharSymbols = DxDJysLV5r.eyd3OXAZgV();
        long currentTimeMillis = System.currentTimeMillis();
        this._byteSymbolCanonicalizer = new Wja3o2vx62((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
        this._factoryFeatures = DEFAULT_FACTORY_FEATURE_FLAGS;
        this._parserFeatures = DEFAULT_PARSER_FEATURE_FLAGS;
        this._generatorFeatures = DEFAULT_GENERATOR_FEATURE_FLAGS;
        this._rootValueSeparator = DEFAULT_ROOT_VALUE_SEPARATOR;
    }

    @Deprecated
    public C4736DxDJysLV5r createJsonParser(URL url) throws IOException, JsonParseException {
        return createParser(url);
    }

    public C4741eyd3OXAZgV createGenerator(Writer writer) throws IOException {
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(writer, false);
        return _createGenerator(_decorate(writer, _createContext), _createContext);
    }

    @Deprecated
    public C4736DxDJysLV5r createJsonParser(byte[] bArr) throws IOException, JsonParseException {
        return createParser(bArr);
    }

    @Deprecated
    public C4736DxDJysLV5r createJsonParser(byte[] bArr, int i, int i2) throws IOException, JsonParseException {
        return createParser(bArr, i, i2);
    }

    public C4736DxDJysLV5r createParser(URL url) throws IOException, JsonParseException {
        oOOO0O0O.o0OO0O0.Wja3o2vx62 _createContext = _createContext(url, true);
        return _createParser(_decorate(_optimizedStreamFromURL(url), _createContext), _createContext);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r1 = r1.decorate(r0, r5, 0, r5.length);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0OoOoO.C4736DxDJysLV5r createParser(byte[] r5) throws java.io.IOException, com.fasterxml.jackson.core.JsonParseException {
        /*
            r4 = this;
            r0 = 1
            oOOO0O0O.o0OO0O0.Wja3o2vx62 r0 = r4._createContext(r5, r0)
            com.fasterxml.jackson.core.io.InputDecorator r1 = r4._inputDecorator
            r2 = 0
            if (r1 == 0) goto L_0x0016
            int r3 = r5.length
            java.io.InputStream r1 = r1.decorate(r0, r5, r2, r3)
            if (r1 == 0) goto L_0x0016
            oOOO0O0O.o0OoOoO.DxDJysLV5r r5 = r4._createParser((java.io.InputStream) r1, (oOOO0O0O.o0OO0O0.Wja3o2vx62) r0)
            return r5
        L_0x0016:
            int r1 = r5.length
            oOOO0O0O.o0OoOoO.DxDJysLV5r r5 = r4._createParser(r5, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonFactory.createParser(byte[]):oOOO0O0O.o0OoOoO.DxDJysLV5r");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r1 = r1.decorate(r0, r3, r4, r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0OoOoO.C4736DxDJysLV5r createParser(byte[] r3, int r4, int r5) throws java.io.IOException, com.fasterxml.jackson.core.JsonParseException {
        /*
            r2 = this;
            r0 = 1
            oOOO0O0O.o0OO0O0.Wja3o2vx62 r0 = r2._createContext(r3, r0)
            com.fasterxml.jackson.core.io.InputDecorator r1 = r2._inputDecorator
            if (r1 == 0) goto L_0x0014
            java.io.InputStream r1 = r1.decorate(r0, r3, r4, r5)
            if (r1 == 0) goto L_0x0014
            oOOO0O0O.o0OoOoO.DxDJysLV5r r3 = r2._createParser((java.io.InputStream) r1, (oOOO0O0O.o0OO0O0.Wja3o2vx62) r0)
            return r3
        L_0x0014:
            oOOO0O0O.o0OoOoO.DxDJysLV5r r3 = r2._createParser(r3, r4, r5, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonFactory.createParser(byte[], int, int):oOOO0O0O.o0OoOoO.DxDJysLV5r");
    }

    public C4736DxDJysLV5r createParser(char[] cArr) throws IOException {
        return createParser(cArr, 0, cArr.length);
    }

    public C4736DxDJysLV5r createParser(char[] cArr, int i, int i2) throws IOException {
        if (this._inputDecorator != null) {
            return createParser((Reader) new CharArrayReader(cArr, i, i2));
        }
        return _createParser(cArr, i, i2, _createContext(cArr, true), false);
    }
}
