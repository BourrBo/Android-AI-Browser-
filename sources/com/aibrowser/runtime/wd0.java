package com.aibrowser.runtime;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface wd0 extends ow5, ReadableByteChannel {
    String C(Charset charset);

    boolean I(long j);

    String O();

    int R(z64 z64Var);

    InputStream e0();

    id0 q();

    long z(vd0 vd0Var);
}
