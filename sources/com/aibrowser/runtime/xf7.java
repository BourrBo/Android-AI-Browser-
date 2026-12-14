package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xf7 {
    public final Object a;
    public final int b;

    public xf7(nf7 nf7Var, int i) {
        this.a = nf7Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xf7)) {
            return false;
        }
        xf7 xf7Var = (xf7) obj;
        return this.a == xf7Var.a && this.b == xf7Var.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
