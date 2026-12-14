package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface p0 extends g81 {
    @Override // com.aibrowser.runtime.g81
    default void a(String str) {
        str.getClass();
        c().a(new pz0(str));
    }

    default fj0 build() {
        return new fj0(c().a);
    }

    zv c();

    p0 o();
}
