package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kb implements ao3 {
    public final v30 a;
    public final v30 b;
    public final int c;

    public kb(v30 v30Var, v30 v30Var2, int i) {
        this.a = v30Var;
        this.b = v30Var2;
        this.c = i;
    }

    @Override // com.aibrowser.runtime.ao3
    public final int a(zn2 zn2Var, long j, int i, p53 p53Var) {
        int iA = this.b.a(0, zn2Var.c(), p53Var);
        int i2 = -this.a.a(0, i, p53Var);
        p53 p53Var2 = p53.k;
        int i3 = this.c;
        if (p53Var != p53Var2) {
            i3 = -i3;
        }
        return zn2Var.a + iA + i2 + i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb)) {
            return false;
        }
        kb kbVar = (kb) obj;
        return this.a.equals(kbVar.a) && this.b.equals(kbVar.b) && this.c == kbVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l8.b(this.b.a, Float.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "Horizontal(menuAlignment=" + this.a + ", anchorAlignment=" + this.b + ", offset=" + this.c + ')';
    }
}
