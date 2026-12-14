package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i03 implements a03 {
    public final a03 k;

    public i03(a03 a03Var) {
        a03Var.getClass();
        this.k = a03Var;
    }

    @Override // com.aibrowser.runtime.a03
    public final List I() {
        return this.k.I();
    }

    @Override // com.aibrowser.runtime.a03
    public final vy2 J() {
        return this.k.J();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        i03 i03Var = obj instanceof i03 ? (i03) obj : null;
        a03 a03Var = i03Var != null ? i03Var.k : null;
        a03 a03Var2 = this.k;
        if (!qp2.o(a03Var2, a03Var)) {
            return false;
        }
        vy2 vy2VarJ = a03Var2.J();
        if (vy2VarJ instanceof gy2) {
            a03 a03Var3 = obj instanceof a03 ? (a03) obj : null;
            vy2 vy2VarJ2 = a03Var3 != null ? a03Var3.J() : null;
            if (vy2VarJ2 != null && (vy2VarJ2 instanceof gy2)) {
                return hw2.m((gy2) vy2VarJ).equals(hw2.m((gy2) vy2VarJ2));
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return this.k.getAnnotations();
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.k;
    }

    @Override // com.aibrowser.runtime.a03
    public final boolean z() {
        return this.k.z();
    }
}
