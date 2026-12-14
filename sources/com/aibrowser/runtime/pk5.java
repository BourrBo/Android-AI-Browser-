package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pk5 {
    public final i55 a;
    public final int b;
    public final long c;

    public pk5(i55 i55Var, int i, long j) {
        this.a = i55Var;
        this.b = i;
        this.c = j;
    }

    public final int a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk5)) {
            return false;
        }
        pk5 pk5Var = (pk5) obj;
        return this.a == pk5Var.a && this.b == pk5Var.b && this.c == pk5Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ps4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.a + ", offset=" + this.b + ", selectableId=" + this.c + ")";
    }
}
