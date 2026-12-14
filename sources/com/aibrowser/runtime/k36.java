package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k36 {
    public final ab0 a;
    public final m8 b;
    public final v c;
    public final m8 d;
    public final m8 e;
    public final ab0 f;
    public final ab0 g;
    public final n8 h;

    public k36(ab0 ab0Var, m8 m8Var, v vVar, m8 m8Var2, m8 m8Var3, ab0 ab0Var2, ab0 ab0Var3, n8 n8Var) {
        this.a = ab0Var;
        this.b = m8Var;
        this.c = vVar;
        this.d = m8Var2;
        this.e = m8Var3;
        this.f = ab0Var2;
        this.g = ab0Var3;
        this.h = n8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k36) {
            k36 k36Var = (k36) obj;
            if (this.a == k36Var.a && this.b.equals(k36Var.b) && this.c == k36Var.c && this.d.equals(k36Var.d) && this.e.equals(k36Var.e) && this.f == k36Var.f && this.g == k36Var.g && this.h.equals(k36Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SwitcherActions(onDismiss=" + this.a + ", onSelect=" + this.b + ", onClose=" + this.c + ", onPin=" + this.d + ", onGroup=" + this.e + ", onNewStandard=" + this.f + ", onNewPrivate=" + this.g + ", onRestore=" + this.h + ")";
    }
}
