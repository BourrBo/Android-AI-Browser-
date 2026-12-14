package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gq5 {
    public final aa5 a;
    public final aa5 b;
    public final aa5 c;
    public final aa5 d;
    public final aa5 e;
    public final aa5 f;
    public final aa5 g;
    public final aa5 h;

    public gq5(aa5 aa5Var, aa5 aa5Var2, aa5 aa5Var3, aa5 aa5Var4, int i) {
        aa5 aa5Var5 = cq5.a;
        aa5Var = (i & 2) != 0 ? cq5.b : aa5Var;
        aa5Var2 = (i & 4) != 0 ? cq5.c : aa5Var2;
        aa5Var3 = (i & 8) != 0 ? cq5.d : aa5Var3;
        aa5Var4 = (i & 16) != 0 ? cq5.f : aa5Var4;
        aa5 aa5Var6 = cq5.e;
        aa5 aa5Var7 = cq5.g;
        aa5 aa5Var8 = cq5.h;
        this.a = aa5Var5;
        this.b = aa5Var;
        this.c = aa5Var2;
        this.d = aa5Var3;
        this.e = aa5Var4;
        this.f = aa5Var6;
        this.g = aa5Var7;
        this.h = aa5Var8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq5)) {
            return false;
        }
        gq5 gq5Var = (gq5) obj;
        return qp2.o(this.a, gq5Var.a) && qp2.o(this.b, gq5Var.b) && qp2.o(this.c, gq5Var.c) && qp2.o(this.d, gq5Var.d) && qp2.o(this.e, gq5Var.e) && qp2.o(this.f, gq5Var.f) && qp2.o(this.g, gq5Var.g) && qp2.o(this.h, gq5Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ')';
    }
}
