package io.grpc.internal;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.oOo0000O.C9640Ooooo00;

enum DnsNameResolver$JdkAddressResolver implements C9640Ooooo00 {
    INSTANCE;

    public List<InetAddress> resolveAddress(String str) throws UnknownHostException {
        return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
    }
}
