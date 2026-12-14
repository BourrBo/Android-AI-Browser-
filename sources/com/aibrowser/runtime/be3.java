package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class be3 implements jv6 {
    public final jv6 a;
    public final int b;

    public be3(jv6 jv6Var, int i) {
        this.a = jv6Var;
        this.b = i;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int a(wc1 wc1Var) {
        if ((this.b & 32) != 0) {
            return this.a.a(wc1Var);
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int b(wc1 wc1Var, p53 p53Var) {
        if (((p53Var == p53.k ? 8 : 2) & this.b) != 0) {
            return this.a.b(wc1Var, p53Var);
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int c(wc1 wc1Var) {
        if ((this.b & 16) != 0) {
            return this.a.c(wc1Var);
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int d(wc1 wc1Var, p53 p53Var) {
        if (((p53Var == p53.k ? 4 : 1) & this.b) != 0) {
            return this.a.d(wc1Var, p53Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be3)) {
            return false;
        }
        be3 be3Var = (be3) obj;
        return qp2.o(this.a, be3Var.a) && this.b == be3Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.b;
        int i2 = xb8.a;
        if ((i & i2) == i2) {
            xb8.c(sb, "Start");
        }
        int i3 = xb8.c;
        if ((i & i3) == i3) {
            xb8.c(sb, "Left");
        }
        if ((i & 16) == 16) {
            xb8.c(sb, "Top");
        }
        int i4 = xb8.b;
        if ((i & i4) == i4) {
            xb8.c(sb, "End");
        }
        int i5 = xb8.d;
        if ((i & i5) == i5) {
            xb8.c(sb, "Right");
        }
        if ((i & 32) == 32) {
            xb8.c(sb, "Bottom");
        }
        return "(" + this.a + " only " + ps4.l("WindowInsetsSides(", sb.toString(), ")") + ")";
    }
}
