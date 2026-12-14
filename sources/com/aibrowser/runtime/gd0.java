package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gd0 implements db6 {
    public final wp5 a;
    public final float b;

    public gd0(wp5 wp5Var, float f) {
        this.a = wp5Var;
        this.b = f;
    }

    @Override // com.aibrowser.runtime.db6
    public final long a() {
        int i = ps0.h;
        return ps0.g;
    }

    @Override // com.aibrowser.runtime.db6
    public final ed0 b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.db6
    public final float c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd0)) {
            return false;
        }
        gd0 gd0Var = (gd0) obj;
        return this.a.equals(gd0Var.a) && Float.compare(this.b, gd0Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.a + ", alpha=" + this.b + ")";
    }
}
