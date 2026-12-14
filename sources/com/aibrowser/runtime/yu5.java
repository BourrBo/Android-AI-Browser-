package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yu5 {
    public final String a;
    public final su5 b;

    public yu5(String str, su5 su5Var) {
        this.a = str;
        this.b = su5Var;
    }

    public final su5 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yu5.class != obj.getClass()) {
            return false;
        }
        yu5 yu5Var = (yu5) obj;
        return qp2.o(this.a, yu5Var.a) && this.b == yu5Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + gt2.f(this.a.hashCode() * 961, 31, false);
    }
}
