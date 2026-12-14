package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface rd6 {
    void B(Integer num);

    Integer C();

    Integer D();

    void F(Integer num);

    jb b();

    void c(jb jbVar);

    void f(Integer num);

    void g(Integer num);

    Integer i();

    void l(Integer num);

    default e91 o() {
        Integer numP = p();
        if (numP != null) {
            return new e91(numP.intValue(), 9);
        }
        return null;
    }

    Integer p();

    default void r(e91 e91Var) {
        g(e91Var != null ? Integer.valueOf(e91Var.a(9)) : null);
    }

    Integer s();
}
