package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class aq2 extends IOException {
    public boolean k;

    public static aq2 a() {
        return new aq2("Protocol message had invalid UTF-8.");
    }

    public static yp2 b() {
        return new yp2("Protocol message tag had invalid wire type.");
    }

    public static aq2 c() {
        return new aq2("CodedInputStream encountered a malformed varint.");
    }

    public static aq2 d() {
        return new aq2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static aq2 e() {
        return new aq2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
