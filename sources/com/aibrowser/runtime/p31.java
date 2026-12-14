package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p31 {
    public final ab a;

    public p31(v30 v30Var) {
        this.a = v30Var;
    }

    public final int a(int i, int i2, p53 p53Var) {
        return this.a.a(i2, i, p53Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p31) && qp2.o(this.a, ((p31) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.a + ")";
    }
}
