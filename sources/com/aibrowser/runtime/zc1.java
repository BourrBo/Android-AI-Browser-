package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zc1 implements wc1 {
    public final float k;
    public final float l;

    public zc1(float f, float f2) {
        this.k = f;
        this.l = f2;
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
        if (!(obj instanceof zc1)) {
            return false;
        }
        zc1 zc1Var = (zc1) obj;
        return Float.compare(this.k, zc1Var.k) == 0 && Float.compare(this.l, zc1Var.l) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.l) + (Float.hashCode(this.k) * 31);
    }

    public final String toString() {
        return "DensityImpl(density=" + this.k + ", fontScale=" + this.l + ")";
    }
}
