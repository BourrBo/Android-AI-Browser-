package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ad1 implements wc1 {
    public final float k;
    public final float l;
    public final f52 m;

    public ad1(float f, float f2, f52 f52Var) {
        this.k = f;
        this.l = f2;
        this.m = f52Var;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float E(long j) {
        if (rc6.a(qc6.b(j), 4294967296L)) {
            return this.m.b(qc6.c(j));
        }
        lw.r("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad1)) {
            return false;
        }
        ad1 ad1Var = (ad1) obj;
        return Float.compare(this.k, ad1Var.k) == 0 && Float.compare(this.l, ad1Var.l) == 0 && this.m.equals(ad1Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + l8.b(this.l, Float.hashCode(this.k) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = ps4.o("DensityWithConverter(density=", this.k, ", fontScale=", this.l, ", converter=");
        sbO.append(this.m);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // com.aibrowser.runtime.wc1
    public final long u(float f) {
        return vp2.t(this.m.a(f), 4294967296L);
    }
}
