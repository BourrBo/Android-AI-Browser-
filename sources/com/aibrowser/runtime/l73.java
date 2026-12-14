package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l73 implements y93 {
    public final d83 a;
    public final k73 b;
    public final ht3 c;

    public l73(d83 d83Var, k73 k73Var, ht3 ht3Var) {
        this.a = d83Var;
        this.b = k73Var;
        this.c = ht3Var;
    }

    @Override // com.aibrowser.runtime.y93
    public final int a() {
        return this.b.t().a;
    }

    @Override // com.aibrowser.runtime.y93
    public final Object b(int i) {
        ht3 ht3Var = this.c;
        Object[] objArr = (Object[]) ht3Var.c;
        int i2 = i - ht3Var.a;
        Object obj = (i2 < 0 || i2 >= objArr.length) ? null : objArr[i2];
        return obj == null ? this.b.u(i) : obj;
    }

    @Override // com.aibrowser.runtime.y93
    public final Object c(int i) {
        return this.b.r(i);
    }

    @Override // com.aibrowser.runtime.y93
    public final int d(Object obj) {
        return this.c.c(obj);
    }

    @Override // com.aibrowser.runtime.y93
    public final void e(int i, Object obj, z92 z92Var, int i2) {
        int i3;
        Object obj2;
        z92 z92Var2;
        z92Var.X(1493551140);
        int i4 = (z92Var.d(i) ? 4 : 2) | i2 | (z92Var.h(obj) ? 32 : 16) | (z92Var.f(this) ? 256 : 128);
        if (z92Var.N(i4 & 1, (i4 & 147) != 146)) {
            i3 = i;
            obj2 = obj;
            z92Var2 = z92Var;
            et2.f(obj2, i3, this.a.q, ds3.e0(726189336, new qb0(this, i, (byte) 1), z92Var), z92Var2, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        } else {
            i3 = i;
            obj2 = obj;
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new eu(this, i3, obj2, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l73)) {
            return false;
        }
        return qp2.o(this.b, ((l73) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
