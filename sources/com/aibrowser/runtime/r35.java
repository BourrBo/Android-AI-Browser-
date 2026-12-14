package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r35 extends ew7 {
    public final ew7 a;
    public final int b;

    public r35(ew7 ew7Var, int i) {
        this.a = ew7Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r35)) {
            return false;
        }
        r35 r35Var = (r35) obj;
        return r35Var.a.equals(this.a) && r35Var.b == this.b;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b * 31);
    }
}
