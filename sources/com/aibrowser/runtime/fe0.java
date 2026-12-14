package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fe0 extends zs8 {
    @Override // com.aibrowser.runtime.zs8
    public final List U(Executor executor) {
        return Arrays.asList(new hu0(), new da1(executor));
    }

    @Override // com.aibrowser.runtime.zs8
    public final List c0() {
        return Collections.singletonList(new ce0((byte) 1));
    }
}
