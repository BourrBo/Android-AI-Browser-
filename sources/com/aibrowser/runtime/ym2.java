package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ym2 implements se4 {
    public final jv6 a;
    public final f16 b;

    public ym2(jv6 jv6Var, f16 f16Var) {
        this.a = jv6Var;
        this.b = f16Var;
    }

    @Override // com.aibrowser.runtime.se4
    public final float a() {
        jv6 jv6Var = this.a;
        f16 f16Var = this.b;
        return f16Var.S(jv6Var.a(f16Var));
    }

    @Override // com.aibrowser.runtime.se4
    public final float b(p53 p53Var) {
        jv6 jv6Var = this.a;
        f16 f16Var = this.b;
        return f16Var.S(jv6Var.d(f16Var, p53Var));
    }

    @Override // com.aibrowser.runtime.se4
    public final float c() {
        jv6 jv6Var = this.a;
        f16 f16Var = this.b;
        return f16Var.S(jv6Var.c(f16Var));
    }

    @Override // com.aibrowser.runtime.se4
    public final float d(p53 p53Var) {
        jv6 jv6Var = this.a;
        f16 f16Var = this.b;
        return f16Var.S(jv6Var.b(f16Var, p53Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym2)) {
            return false;
        }
        ym2 ym2Var = (ym2) obj;
        return qp2.o(this.a, ym2Var.a) && this.b.equals(ym2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ")";
    }
}
