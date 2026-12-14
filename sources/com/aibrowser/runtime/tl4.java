package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tl4 implements r21 {
    public final float a;

    public tl4(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            ul2.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // com.aibrowser.runtime.r21
    public final float a(long j, wc1 wc1Var) {
        return (this.a / 100.0f) * kt5.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tl4) && Float.compare(this.a, ((tl4) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
