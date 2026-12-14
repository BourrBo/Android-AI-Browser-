package com.aibrowser.runtime;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kk7 {
    public transient ij7 k;
    public transient nj7 l;

    public final Map a() {
        nj7 nj7Var = this.l;
        if (nj7Var != null) {
            return nj7Var;
        }
        nk7 nk7Var = (nk7) this;
        nj7 nj7Var2 = new nj7(nk7Var, nk7Var.m);
        this.l = nj7Var2;
        return nj7Var2;
    }

    public final Set b() {
        ij7 ij7Var = this.k;
        if (ij7Var != null) {
            return ij7Var;
        }
        nk7 nk7Var = (nk7) this;
        ij7 ij7Var2 = new ij7(nk7Var, nk7Var.m);
        this.k = ij7Var2;
        return ij7Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kk7) {
            return a().equals(((kk7) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((nj7) a()).m.hashCode();
    }

    public final String toString() {
        return ((nj7) a()).m.toString();
    }
}
