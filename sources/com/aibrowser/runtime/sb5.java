package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sb5 implements rb5 {
    public static final gm2 o = new gm2(new tv0(28), new tc3((byte) 27));
    public final Map k;
    public final du3 l;
    public ub5 m;
    public final b6 n;

    public sb5(Map map) {
        this.k = map;
        long[] jArr = gd5.a;
        this.l = new du3();
        this.n = new b6(this, (byte) 21);
    }

    @Override // com.aibrowser.runtime.rb5
    public final void a(Object obj) {
        if (this.l.l(obj) == null) {
            this.k.remove(obj);
        }
    }

    @Override // com.aibrowser.runtime.rb5
    public final void f(Object obj, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(533563200);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(this) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            z92Var.Y(obj);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                b6 b6Var = this.n;
                if (!((Boolean) b6Var.A(obj)).booleanValue()) {
                    zu3.h("Type of the key ", obj, " is not supported. On Android you can only use types which can be stored inside the Bundle.");
                    return;
                }
                Map map = (Map) this.k.get(obj);
                zn1 zn1Var = wb5.a;
                xb5 xb5Var = new xb5(new vb5(map, b6Var));
                z92Var.g0(xb5Var);
                objK = xb5Var;
            }
            xb5 xb5Var2 = (xb5) objK;
            b91.g(new rx4[]{wb5.a.a(xb5Var2), gh3.a.a(xb5Var2)}, mv0Var, z92Var, (i2 & 112) | 8);
            boolean zH = z92Var.h(this) | z92Var.h(obj) | z92Var.h(xb5Var2);
            Object objK2 = z92Var.K();
            if (zH || objK2 == wz7Var) {
                objK2 = new q20((Object) this, obj, (Object) xb5Var2, (byte) 5);
                z92Var.g0(objK2);
            }
            rl3.f(nm6.a, (k82) objK2, z92Var);
            if (z92Var.y && z92Var.G.i == z92Var.z) {
                z92Var.z = -1;
                z92Var.y = false;
            }
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new l70((Object) this, obj, (w82) mv0Var, i, (byte) 5);
        }
    }
}
