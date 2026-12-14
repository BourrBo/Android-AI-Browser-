package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z74 {
    public final long a;
    public final ue4 b;

    public z74() {
        long jD = rl3.d(4284900966L);
        ue4 ue4VarK = ds3.k(3);
        this.a = jD;
        this.b = ue4VarK;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!z74.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        z74 z74Var = (z74) obj;
        long j = z74Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && this.b.equals(z74Var.b);
    }

    public final int hashCode() {
        int i = ps0.h;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "OverscrollConfiguration(glowColor=" + ps0.h(this.a) + ", drawPadding=" + this.b + ")";
    }
}
