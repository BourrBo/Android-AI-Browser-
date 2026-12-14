package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa {
    public final o9 a;
    public final String b;
    public final boolean c;
    public final String d;

    public fa(o9 o9Var, String str, boolean z, String str2) {
        this.a = o9Var;
        this.b = str;
        this.c = z;
        this.d = str2;
    }

    public static fa a(fa faVar, o9 o9Var, String str, boolean z, String str2, int i) {
        if ((i & 1) != 0) {
            o9Var = faVar.a;
        }
        if ((i & 2) != 0) {
            str = faVar.b;
        }
        if ((i & 4) != 0) {
            z = faVar.c;
        }
        if ((i & 8) != 0) {
            str2 = faVar.d;
        }
        faVar.getClass();
        return new fa(o9Var, str, z, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fa)) {
            return false;
        }
        fa faVar = (fa) obj;
        return qp2.o(this.a, faVar.a) && this.b.equals(faVar.b) && this.c == faVar.c && qp2.o(this.d, faVar.d);
    }

    public final int hashCode() {
        o9 o9Var = this.a;
        int iF = gt2.f(ps4.c((o9Var == null ? 0 : o9Var.hashCode()) * 31, this.b, 31), 31, this.c);
        String str = this.d;
        return iF + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AiSummaryUiState(context=" + this.a + ", summary=" + this.b + ", isStreaming=" + this.c + ", error=" + this.d + ")";
    }
}
