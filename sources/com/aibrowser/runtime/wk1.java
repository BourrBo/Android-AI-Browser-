package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wk1 implements r21 {
    public final float a;

    public wk1(float f) {
        this.a = f;
    }

    @Override // com.aibrowser.runtime.r21
    public final float a(long j, wc1 wc1Var) {
        return wc1Var.m0(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wk1) && vk1.b(this.a, ((wk1) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
