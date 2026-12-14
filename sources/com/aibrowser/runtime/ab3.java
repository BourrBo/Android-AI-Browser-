package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ab3 implements y93 {
    public final nb3 a;
    public final ya3 b;
    public final h83 c;
    public final ht3 d;

    public ab3(nb3 nb3Var, ya3 ya3Var, h83 h83Var, ht3 ht3Var) {
        this.a = nb3Var;
        this.b = ya3Var;
        this.c = h83Var;
        this.d = ht3Var;
    }

    @Override // com.aibrowser.runtime.y93
    public final int a() {
        return this.b.t().a;
    }

    @Override // com.aibrowser.runtime.y93
    public final Object b(int i) {
        ht3 ht3Var = this.d;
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
        return this.d.c(obj);
    }

    @Override // com.aibrowser.runtime.y93
    public final void e(final int i, Object obj, z92 z92Var, int i2) {
        int i3;
        Object obj2;
        z92 z92Var2;
        z92Var.X(-462424778);
        int i4 = (z92Var.d(i) ? 4 : 2) | i2 | (z92Var.h(obj) ? 32 : 16) | (z92Var.f(this) ? 256 : 128);
        if (z92Var.N(i4 & 1, (i4 & 147) != 146)) {
            i3 = i;
            obj2 = obj;
            z92Var2 = z92Var;
            et2.f(obj2, i3, this.a.s, ds3.e0(-824725566, new o82() { // from class: com.aibrowser.runtime.za3
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj3, Object obj4) {
                    z92 z92Var3 = (z92) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (z92Var3.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ab3 ab3Var = this.k;
                        ht3 ht3Var = ab3Var.b.b;
                        int i5 = i;
                        hp2 hp2VarB = ht3Var.b(i5);
                        ((xa3) hp2VarB.c).c.F(ab3Var.c, Integer.valueOf(i5 - hp2VarB.a), z92Var3, 0);
                    } else {
                        z92Var3.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), z92Var2, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        } else {
            i3 = i;
            obj2 = obj;
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new kv0(this, i3, obj2, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab3)) {
            return false;
        }
        return qp2.o(this.b, ((ab3) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
