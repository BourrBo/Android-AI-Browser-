package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c20 implements xz3 {
    public final cy1 a;

    public c20(cy1 cy1Var) {
        this.a = cy1Var;
    }

    @Override // com.aibrowser.runtime.u52
    public final ey0 a() {
        return this.a.a();
    }

    @Override // com.aibrowser.runtime.u52
    public final qi4 b() {
        return this.a.b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c20) {
            return this.a.equals(((c20) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BasicFormatStructure(" + this.a + ')';
    }
}
