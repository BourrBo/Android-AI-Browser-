package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v03 {
    public static final v03 d = new v03(null, null, null, 63);
    public final k82 a;
    public final k82 b;
    public final k82 c;

    public v03(k82 k82Var, k82 k82Var2, k82 k82Var3, int i) {
        k82Var = (i & 2) != 0 ? null : k82Var;
        k82Var2 = (i & 16) != 0 ? null : k82Var2;
        k82Var3 = (i & 32) != 0 ? null : k82Var3;
        this.a = k82Var;
        this.b = k82Var2;
        this.c = k82Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v03)) {
            return false;
        }
        v03 v03Var = (v03) obj;
        return this.a == v03Var.a && this.b == v03Var.b && this.c == v03Var.c;
    }

    public final int hashCode() {
        k82 k82Var = this.a;
        int iHashCode = (k82Var != null ? k82Var.hashCode() : 0) * 29791;
        k82 k82Var2 = this.b;
        int iHashCode2 = (iHashCode + (k82Var2 != null ? k82Var2.hashCode() : 0)) * 31;
        k82 k82Var3 = this.c;
        return iHashCode2 + (k82Var3 != null ? k82Var3.hashCode() : 0);
    }
}
