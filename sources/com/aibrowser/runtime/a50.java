package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a50 extends dh4 {
    public final xf p;
    public final long q;
    public boolean r = true;
    public final long s;
    public float t;
    public g50 u;

    public a50(xf xfVar, long j) {
        int i;
        this.p = xfVar;
        this.q = j;
        int i2 = (int) (j >> 32);
        if (i2 < 0 || (i = (int) (4294967295L & j)) < 0 || i2 > xfVar.a.getWidth() || i > xfVar.a.getHeight()) {
            lw.n("Failed requirement.");
            throw null;
        }
        this.s = j;
        this.t = 1.0f;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean a(float f) {
        this.t = f;
        return true;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean b(g50 g50Var) {
        this.u = g50Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) obj;
        return qp2.o(this.p, a50Var.p) && vn2.a(0L, 0L) && eo2.a(this.q, a50Var.q) && this.r == a50Var.r;
    }

    @Override // com.aibrowser.runtime.dh4
    public final long h() {
        return fo2.D(this.s);
    }

    public final int hashCode() {
        return Integer.hashCode(this.r ? 1 : 0) + gt2.g(this.q, gt2.g(0L, this.p.hashCode() * 31, 31), 31);
    }

    @Override // com.aibrowser.runtime.dh4
    public final void i(k63 k63Var) {
        rl0 rl0Var = k63Var.k;
        zm1.c0(k63Var, this.p, this.q, (((long) Math.round(Float.intBitsToFloat((int) (rl0Var.h() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (rl0Var.h() & 4294967295L)))) & 4294967295L), this.t, this.u, this.r ? 1 : 0, 328);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        String strD = vn2.d(0L);
        String strB = eo2.b(this.q);
        boolean z = this.r;
        if (z == 0) {
            str = "None";
        } else if (z == 1) {
            str = "Low";
        } else if (z == 2) {
            str = "Medium";
        } else {
            str = z == 3 ? "High" : "Unknown";
        }
        return "BitmapPainter(image=" + this.p + ", srcOffset=" + strD + ", srcSize=" + strB + ", filterQuality=" + str + ")";
    }
}
