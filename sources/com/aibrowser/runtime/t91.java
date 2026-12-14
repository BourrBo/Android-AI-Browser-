package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface t91 {
    short B();

    float C();

    double D();

    kx0 a(nn5 nn5Var);

    boolean c();

    char d();

    t91 f(nn5 nn5Var);

    int h();

    String m();

    default Object n(zz2 zz2Var) {
        zz2Var.getClass();
        return zz2Var.b(this);
    }

    long p();

    boolean q();

    int v(nn5 nn5Var);

    byte z();
}
