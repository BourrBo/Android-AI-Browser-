package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wz3 extends n0 implements bt2 {
    public static final wz3 l = new wz3(lr0.G);

    @Override // com.aibrowser.runtime.bt2
    public final gj1 L(boolean z, boolean z2, m8 m8Var) {
        return yz3.k;
    }

    @Override // com.aibrowser.runtime.bt2
    public final uo0 X(kt2 kt2Var) {
        return yz3.k;
    }

    @Override // com.aibrowser.runtime.bt2
    public final boolean b() {
        return true;
    }

    @Override // com.aibrowser.runtime.bt2
    public final boolean isCancelled() {
        return false;
    }

    @Override // com.aibrowser.runtime.bt2
    public final gj1 j(k82 k82Var) {
        return yz3.k;
    }

    @Override // com.aibrowser.runtime.bt2
    public final Object m(h11 h11Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // com.aibrowser.runtime.bt2
    public final boolean start() {
        return false;
    }

    @Override // com.aibrowser.runtime.bt2
    public final CancellationException t() {
        throw new IllegalStateException("This job is always active");
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // com.aibrowser.runtime.bt2, com.aibrowser.runtime.en0
    public final void a(CancellationException cancellationException) {
    }
}
