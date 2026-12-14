package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class os1 {
    public final ni2 a;
    public final boolean b;
    public final j51 c;
    public final String d;

    public os1(ni2 ni2Var, boolean z, j51 j51Var, String str) {
        this.a = ni2Var;
        this.b = z;
        this.c = j51Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os1)) {
            return false;
        }
        os1 os1Var = (os1) obj;
        return qp2.o(this.a, os1Var.a) && this.b == os1Var.b && this.c == os1Var.c && qp2.o(this.d, os1Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + gt2.f(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExecuteResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ", diskCacheKey=" + this.d + ")";
    }
}
