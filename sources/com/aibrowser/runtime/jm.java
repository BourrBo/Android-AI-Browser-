package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface jm {
    boolean a();

    long b();

    ji6 c();

    tm d(long j);

    default boolean e(long j) {
        return j >= b();
    }

    Object f(long j);

    Object g();
}
