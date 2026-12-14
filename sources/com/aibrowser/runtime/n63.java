package com.aibrowser.runtime;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n63 implements f16, cm3 {
    public final /* synthetic */ q63 k;
    public final /* synthetic */ x63 l;

    public n63(x63 x63Var) {
        this.l = x63Var;
        this.k = x63Var.r;
    }

    @Override // com.aibrowser.runtime.cm3
    public final bm3 A(int i, int i2, Map map, k82 k82Var, k82 k82Var2) {
        return this.k.A(i, i2, map, k82Var, k82Var2);
    }

    @Override // com.aibrowser.runtime.wc1
    public final int B0(float f) {
        return this.k.B0(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float E(long j) {
        return this.k.E(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long G0(long j) {
        return this.k.G0(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float J0(long j) {
        return this.k.J0(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long M(float f) {
        return this.k.M(f);
    }

    @Override // com.aibrowser.runtime.f16
    public final List O(o82 o82Var, Object obj) {
        x63 x63Var = this.l;
        i63 i63Var = x63Var.k;
        du3 du3Var = x63Var.q;
        i63 i63Var2 = (i63) du3Var.g(obj);
        if (i63Var2 != null && ((mu3) i63Var.o()).k.i(i63Var2) < x63Var.n) {
            return i63Var2.m();
        }
        du3 du3Var2 = x63Var.v;
        du3 du3Var3 = x63Var.t;
        nu3 nu3Var = x63Var.w;
        if (nu3Var.m < x63Var.o) {
            rl2.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        i63 i63Var3 = (i63) du3Var.g(obj);
        int i = nu3Var.m;
        int i2 = x63Var.o;
        if (i == i2) {
            nu3Var.b(obj);
        } else {
            Object[] objArr = nu3Var.k;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        x63Var.o++;
        boolean zB = du3Var3.b(obj);
        if (zB || i63Var3 != null) {
            if (!zB && i63Var3 != null) {
                x63Var.j(((mu3) i63Var.o()).k.i(i63Var3), ((mu3) i63Var.o()).k.m);
                x63Var.y++;
                du3Var.l(obj);
                du3Var3.n(obj, i63Var3);
                du3Var2.n(obj, x63Var.e(obj));
                if (i63Var.I()) {
                    x63Var.h();
                }
            }
            i63 i63Var4 = (i63) du3Var3.g(obj);
            o63 o63Var = i63Var4 != null ? (o63) x63Var.p.g(i63Var4) : null;
            if (o63Var != null && o63Var.d) {
                x63Var.m(i63Var4, obj, false, o82Var);
            }
            if ((o63Var != null ? o63Var.f : null) != null) {
                x63Var.a(o63Var, true);
            }
        } else {
            x63Var.k(obj, o82Var, false);
            du3Var2.n(obj, x63Var.e(obj));
        }
        i63 i63Var5 = (i63) du3Var3.g(obj);
        if (i63Var5 == null) {
            return lq1.k;
        }
        List listN0 = i63Var5.Q.p.n0();
        mu3 mu3Var = (mu3) listN0;
        int i3 = mu3Var.k.m;
        for (int i4 = 0; i4 < i3; i4++) {
            ((zl3) mu3Var.get(i4)).p.b = true;
        }
        return listN0;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float S(int i) {
        return this.k.S(i);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float X(float f) {
        return f / this.k.a();
    }

    @Override // com.aibrowser.runtime.cm3
    public final bm3 Z(int i, int i2, Map map, k82 k82Var) {
        return this.k.A(i, i2, map, null, k82Var);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.k.l;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.k.m;
    }

    @Override // com.aibrowser.runtime.jp2
    public final p53 getLayoutDirection() {
        return this.k.k;
    }

    @Override // com.aibrowser.runtime.jp2
    public final boolean i0() {
        return this.k.i0();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float m0(float f) {
        return this.k.a() * f;
    }

    @Override // com.aibrowser.runtime.wc1
    public final long u(float f) {
        return this.k.u(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long v(long j) {
        return this.k.v(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final int w0(long j) {
        return this.k.w0(j);
    }
}
