package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v30 implements ab {
    public final float a;

    public v30(float f) {
        this.a = f;
    }

    @Override // com.aibrowser.runtime.ab
    public final int a(int i, int i2, p53 p53Var) {
        float f = (i2 - i) / 2.0f;
        p53 p53Var2 = p53.k;
        float f2 = this.a;
        if (p53Var != p53Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v30) && Float.compare(this.a, ((v30) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.a + ")";
    }
}
