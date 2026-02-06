package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;

public interface OooOo extends KSerializer {
    KSerializer[] childSerializers();

    KSerializer[] typeParametersSerializers();
}
