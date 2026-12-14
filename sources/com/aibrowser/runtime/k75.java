package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class k75 implements pk2 {
    public final boolean a;
    public final float b;
    public final long c;

    public k75(boolean z, float f, long j) {
        this.a = z;
        this.b = f;
        this.c = j;
    }

    @Override // com.aibrowser.runtime.pk2
    public final hc1 a(gt3 gt3Var) {
        return new pc1(gt3Var, this.a, this.b, new oc1(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k75)) {
            return false;
        }
        k75 k75Var = (k75) obj;
        if (this.a != k75Var.a || !vk1.b(this.b, k75Var.b)) {
            return false;
        }
        long j = k75Var.c;
        int i = ps0.h;
        return pl6.a(this.c, j);
    }

    @Override // com.aibrowser.runtime.pk2
    public final int hashCode() {
        int iB = l8.b(this.b, Boolean.hashCode(this.a) * 31, 961);
        int i = ps0.h;
        return Long.hashCode(this.c) + iB;
    }
}
