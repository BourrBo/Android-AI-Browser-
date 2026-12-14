package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a34 {
    public final boolean a;
    public final l24 b;

    public a34(boolean z, l24 l24Var) {
        this.a = z;
        this.b = l24Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a34)) {
            return false;
        }
        a34 a34Var = (a34) obj;
        return this.a == a34Var.a && qp2.o(this.b, a34Var.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        l24 l24Var = this.b;
        return iHashCode + (l24Var == null ? 0 : l24Var.hashCode());
    }

    public final String toString() {
        return "OfflineViewerState(isLoading=" + this.a + ", page=" + this.b + ")";
    }

    public /* synthetic */ a34(int i) {
        this(true, null);
    }
}
