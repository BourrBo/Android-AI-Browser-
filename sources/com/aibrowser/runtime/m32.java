package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m32 implements l32 {
    public boolean a = true;
    public final o32 b;
    public final o32 c;
    public final o32 d;
    public final o32 e;
    public final o32 f;
    public final o32 g;
    public final o32 h;
    public final o32 i;
    public k82 j;
    public k82 k;
    public c15 l;

    public m32() {
        o32 o32Var = o32.b;
        o32 o32Var2 = o32.b;
        this.b = o32Var2;
        this.c = o32Var2;
        this.d = o32Var2;
        this.e = o32Var2;
        this.f = o32Var2;
        this.g = o32Var2;
        this.h = o32Var2;
        this.i = o32Var2;
        this.j = new vm0((byte) 18);
        this.k = new vm0((byte) 19);
        this.l = pm8.p;
    }

    @Override // com.aibrowser.runtime.l32
    public final void a(a32 a32Var) {
        this.k = a32Var;
    }

    @Override // com.aibrowser.runtime.l32
    public final boolean b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.l32
    public final void c(c15 c15Var) {
        this.l = c15Var;
    }

    @Override // com.aibrowser.runtime.l32
    public final void d(boolean z) {
        this.a = z;
    }

    @Override // com.aibrowser.runtime.l32
    public final void e(a32 a32Var) {
        this.j = a32Var;
    }

    public final c15 f() {
        return this.l;
    }
}
