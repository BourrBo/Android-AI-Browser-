package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tr {
    public final sr a;
    public final long b;
    public final boolean c;

    public tr(sr srVar, long j, boolean z) {
        srVar.getClass();
        this.a = srVar;
        this.b = j;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr)) {
            return false;
        }
        tr trVar = (tr) obj;
        return qp2.o(this.a, trVar.a) && this.b == trVar.b && this.c == trVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + gt2.g(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "CompletedAbsence(background=" + this.a + ", endedAt=" + this.b + ", coveredByOwner=" + this.c + ")";
    }
}
