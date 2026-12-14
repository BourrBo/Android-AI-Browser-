package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pi2 implements wx1 {
    public final ni2 a;
    public final boolean b;
    public final j51 c;

    public pi2(ni2 ni2Var, boolean z, j51 j51Var) {
        this.a = ni2Var;
        this.b = z;
        this.c = j51Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi2)) {
            return false;
        }
        pi2 pi2Var = (pi2) obj;
        return this.a.equals(pi2Var.a) && this.b == pi2Var.b && this.c == pi2Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + gt2.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ")";
    }
}
