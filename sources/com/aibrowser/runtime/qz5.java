package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qz5 implements a80 {
    public final z72 b;
    public final p53 c;
    public final boolean d;
    public final a80 e;

    public qz5(z72 z72Var, p53 p53Var, boolean z, a80 a80Var) {
        this.b = z72Var;
        this.c = p53Var;
        this.d = z;
        this.e = a80Var;
    }

    @Override // com.aibrowser.runtime.a80
    public final float a(float f, float f2, float f3) {
        float fIntValue = ((Number) this.b.a()).intValue();
        boolean z = this.c == p53.l;
        if (this.d || !z) {
            f -= fIntValue;
        }
        return this.e.a(f, f2, f3 - fIntValue);
    }
}
