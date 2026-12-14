package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oa0 {
    public final fx3 a;
    public final w80 b;
    public final at5 c;
    public final yb0 d;
    public final m8 e;

    public oa0(fx3 fx3Var, w80 w80Var, at5 at5Var, yb0 yb0Var, m8 m8Var) {
        this.a = fx3Var;
        this.b = w80Var;
        this.c = at5Var;
        this.d = yb0Var;
        this.e = m8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oa0) {
            oa0 oa0Var = (oa0) obj;
            if (this.a.equals(oa0Var.a) && this.b.equals(oa0Var.b) && this.c.equals(oa0Var.c) && this.d == oa0Var.d && this.e.equals(oa0Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BrowserScreenActions(navigation=" + this.a + ", destinations=" + this.b + ", protection=" + this.c + ", onShowTabs=" + this.d + ", onSelectAdjacent=" + this.e + ")";
    }
}
