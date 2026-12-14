package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface dw {
    Object i();

    void j(int i, Object obj);

    void l(Object obj);

    void m();

    void n(int i, int i2, int i3);

    void o(int i, int i2);

    default void p(o82 o82Var, Object obj) {
        o82Var.invoke(i(), obj);
    }

    void q();

    void r(int i, Object obj);

    default void s() {
    }
}
