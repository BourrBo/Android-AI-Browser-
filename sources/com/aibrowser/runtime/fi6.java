package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fi6 implements vn1 {
    public final int a;
    public final int b;
    public final go1 c;

    public fi6(int i, int i2, go1 go1Var) {
        this.a = i;
        this.b = i2;
        this.c = go1Var;
    }

    @Override // com.aibrowser.runtime.nm
    public final hq6 a(ji6 ji6Var) {
        return new hp6(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fi6) {
            fi6 fi6Var = (fi6) obj;
            if (fi6Var.a == this.a && fi6Var.b == this.b && qp2.o(fi6Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // com.aibrowser.runtime.vn1, com.aibrowser.runtime.nm
    public final jq6 a(ji6 ji6Var) {
        return new hp6(this.a, this.b, this.c);
    }
}
