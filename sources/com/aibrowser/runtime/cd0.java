package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cd0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public cd0(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public static cd0 a(cd0 cd0Var, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = cd0Var.a;
        }
        if ((i & 2) != 0) {
            z2 = cd0Var.b;
        }
        if ((i & 4) != 0) {
            z3 = cd0Var.c;
        }
        cd0Var.getClass();
        return new cd0(z, z2, z3);
    }

    public final boolean b() {
        return this.a || this.b || this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd0)) {
            return false;
        }
        cd0 cd0Var = (cd0) obj;
        return this.a == cd0Var.a && this.b == cd0Var.b && this.c == cd0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + gt2.f(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "BrowsingDataSelection(siteDataAndCache=" + this.a + ", history=" + this.b + ", searchHistory=" + this.c + ")";
    }

    public /* synthetic */ cd0() {
        this(true, true, true);
    }
}
