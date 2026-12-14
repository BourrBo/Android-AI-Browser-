package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class ar4 {
    public static final zq4 Companion = new zq4();
    public final String a;
    public final long b;

    public /* synthetic */ ar4(int i, long j, String str) {
        if (3 != (i & 3)) {
            ll7.a(i, 3, yq4.a.d());
            throw null;
        }
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar4)) {
            return false;
        }
        ar4 ar4Var = (ar4) obj;
        return qp2.o(this.a, ar4Var.a) && this.b == ar4Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PortableSearchTerm(query=" + this.a + ", searchedAt=" + this.b + ")";
    }

    public ar4(String str, long j) {
        str.getClass();
        this.a = str;
        this.b = j;
    }
}
