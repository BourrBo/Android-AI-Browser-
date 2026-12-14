package com.aibrowser.runtime;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class q63 implements f16 {
    public p53 k = p53.l;
    public float l;
    public float m;
    public final /* synthetic */ x63 n;

    public q63(x63 x63Var) {
        this.n = x63Var;
    }

    @Override // com.aibrowser.runtime.cm3
    public final bm3 A(int i, int i2, Map map, k82 k82Var, k82 k82Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            rl2.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new p63(i, i2, map, k82Var, this, this.n, k82Var2);
    }

    @Override // com.aibrowser.runtime.f16
    public final List O(o82 o82Var, Object obj) {
        x63 x63Var = this.n;
        x63Var.h();
        i63 i63Var = x63Var.k;
        e63 e63Var = i63Var.Q.d;
        e63 e63Var2 = e63.m;
        e63 e63Var3 = e63.k;
        if (e63Var != e63Var3 && e63Var != e63Var2 && e63Var != e63.l && e63Var != e63.n) {
            rl2.b("subcompose can only be used inside the measure or layout blocks");
        }
        du3 du3Var = x63Var.q;
        Object objG = du3Var.g(obj);
        if (objG == null) {
            objG = (i63) x63Var.t.l(obj);
            if (objG != null) {
                if (x63Var.y <= 0) {
                    rl2.b("Check failed.");
                }
                x63Var.y--;
            } else {
                objG = x63Var.n(obj);
                if (objG == null) {
                    int i = x63Var.n;
                    i63 i63Var2 = new i63(2);
                    i63Var.A = true;
                    i63Var.C(i, i63Var2);
                    i63Var.A = false;
                    objG = i63Var2;
                }
            }
            du3Var.n(obj, objG);
        }
        i63 i63Var3 = (i63) objG;
        if (is0.G0(x63Var.n, i63Var.o()) != i63Var3) {
            int i2 = ((mu3) i63Var.o()).k.i(i63Var3);
            if (i2 < x63Var.n) {
                rl2.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i3 = x63Var.n;
            if (i3 != i2) {
                x63Var.j(i2, i3);
            }
        }
        x63Var.n++;
        x63Var.m(i63Var3, obj, false, o82Var);
        return (e63Var == e63Var3 || e63Var == e63Var2) ? i63Var3.m() : i63Var3.l();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.jp2
    public final p53 getLayoutDirection() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.jp2
    public final boolean i0() {
        e63 e63Var = this.n.k.Q.d;
        return e63Var == e63.n || e63Var == e63.l;
    }
}
