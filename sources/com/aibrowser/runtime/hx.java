package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class hx extends rz0 {
    public final k82 b;

    public hx(List list, k82 k82Var) {
        super(list);
        this.b = k82Var;
    }

    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        pq0 pq0VarA;
        xq3Var.getClass();
        s43 s43Var = (s43) this.b.A(xq3Var);
        if (!y23.z(s43Var) && (((pq0VarA = s43Var.o0().A()) == null || y23.s(pq0VarA) == null) && !y23.C(s43Var, dy5.W.a) && !y23.C(s43Var, dy5.X.a) && !y23.C(s43Var, dy5.Y.a))) {
            y23.C(s43Var, dy5.Z.a);
        }
        return s43Var;
    }
}
