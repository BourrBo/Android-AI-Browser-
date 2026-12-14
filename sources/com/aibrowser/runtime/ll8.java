package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ll8 {
    public static final boolean a(s43 s43Var) {
        pq0 pq0VarA = s43Var.o0().A();
        if (pq0VarA != null) {
            if (wl2.a(pq0VarA) && wl2.b(pq0VarA) && !tf1.g((uq3) pq0VarA).equals(ey5.h)) {
                return true;
            }
            pq0 pq0VarA2 = s43Var.o0().A();
            if (pq0VarA2 != null && (pq0VarA2 instanceof uq3) && (((uq3) pq0VarA2).u0() instanceof cs3) && !lk6.e(s43Var)) {
                return true;
            }
        }
        pq0 pq0VarA3 = s43Var.o0().A();
        tj6 tj6Var = pq0VarA3 instanceof tj6 ? (tj6) pq0VarA3 : null;
        return tj6Var != null && a(u98.f(tj6Var));
    }
}
