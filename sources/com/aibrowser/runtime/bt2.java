package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface bt2 extends s21 {
    gj1 L(boolean z, boolean z2, m8 m8Var);

    uo0 X(kt2 kt2Var);

    void a(CancellationException cancellationException);

    boolean b();

    boolean isCancelled();

    gj1 j(k82 k82Var);

    Object m(h11 h11Var);

    boolean start();

    CancellationException t();
}
