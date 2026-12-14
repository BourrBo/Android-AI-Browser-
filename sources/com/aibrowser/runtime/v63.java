package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v63 implements d16 {
    public final ft3 a;
    public final /* synthetic */ x63 b;
    public final /* synthetic */ Object c;

    public v63(x63 x63Var, Object obj) {
        this.b = x63Var;
        this.c = obj;
        int[] iArr = do2.a;
        this.a = new ft3();
    }

    @Override // com.aibrowser.runtime.d16
    public final void a() {
        this.b.g(this.c);
    }

    @Override // com.aibrowser.runtime.d16
    public final void b(cd cdVar) {
        jz3 jz3Var;
        i63 i63Var = (i63) this.b.t.g(this.c);
        kq3 kq3Var = (i63Var == null || (jz3Var = i63Var.P) == null) ? null : jz3Var.f;
        if (kq3Var == null || !kq3Var.x) {
            return;
        }
        fo2.G(kq3Var, "com.aibrowser.runtime.fh6", cdVar);
    }

    @Override // com.aibrowser.runtime.d16
    public final long c(int i) {
        i63 i63Var = (i63) this.b.t.g(this.c);
        if (i63Var == null || !i63Var.I()) {
            return 0L;
        }
        int i2 = ((mu3) i63Var.n()).k.m;
        if (i < 0 || i >= i2) {
            rl2.d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (!this.a.b(i)) {
            return 0L;
        }
        int i3 = ((i63) ((mu3) i63Var.n()).get(i)).Q.p.k;
        return (((long) ((i63) ((mu3) i63Var.n()).get(i)).Q.p.l) & 4294967295L) | (((long) i3) << 32);
    }

    @Override // com.aibrowser.runtime.d16
    public final int d() {
        i63 i63Var = (i63) this.b.t.g(this.c);
        if (i63Var != null) {
            return ((mu3) i63Var.n()).k.m;
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.d16
    public final void e(long j, int i) {
        x63 x63Var = this.b;
        i63 i63Var = (i63) x63Var.t.g(this.c);
        if (i63Var == null || !i63Var.I()) {
            return;
        }
        int i2 = ((mu3) i63Var.n()).k.m;
        if (i < 0 || i >= i2) {
            rl2.d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (i63Var.J()) {
            rl2.a("Pre-measure called on node that is not placed");
        }
        i63 i63Var2 = x63Var.k;
        i63Var2.A = true;
        ((sd) l63.a(i63Var)).s((i63) ((mu3) i63Var.n()).get(i), j);
        i63Var2.A = false;
        this.a.a(i);
    }
}
