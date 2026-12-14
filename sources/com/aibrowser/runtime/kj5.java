package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kj5 {
    public final nj5 a;
    public final fs4 b;
    public final boolean c;

    public /* synthetic */ kj5(int i) {
        this(new nj5(), (i & 2) != 0 ? fs4.k : fs4.l, (i & 4) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj5)) {
            return false;
        }
        kj5 kj5Var = (kj5) obj;
        return qp2.o(this.a, kj5Var.a) && this.b == kj5Var.b && this.c == kj5Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SecurityPreferencesState(settings=" + this.a + ", integrity=" + this.b + ", isLoaded=" + this.c + ")";
    }

    public kj5(nj5 nj5Var, fs4 fs4Var, boolean z) {
        nj5Var.getClass();
        fs4Var.getClass();
        this.a = nj5Var;
        this.b = fs4Var;
        this.c = z;
    }
}
