package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bi extends kq3 implements ux0, ym1, m53 {
    public final float A;
    public final oc1 B;
    public final nc1 C;
    public ti D;
    public float E;
    public boolean G;
    public g75 I;
    public h75 J;
    public final gt3 y;
    public final boolean z;
    public long F = 0;
    public final tt3 H = new tt3();

    public bi(gt3 gt3Var, boolean z, float f, oc1 oc1Var, nc1 nc1Var) {
        this.y = gt3Var;
        this.z = z;
        this.A = f;
        this.B = oc1Var;
        this.C = nc1Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        qp2.U(S0(), null, null, new gn0((byte) 6, null, this), 3);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        g75 g75Var = this.I;
        if (g75Var != null) {
            this.J = null;
            t60.D(this);
            gm2 gm2Var = g75Var.n;
            h75 h75Var = (h75) ((LinkedHashMap) gm2Var.k).get(this);
            if (h75Var != null) {
                h75Var.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) gm2Var.k;
                h75 h75Var2 = (h75) linkedHashMap.get(this);
                if (h75Var2 != null) {
                }
                linkedHashMap.remove(this);
                g75Var.m.add(h75Var);
            }
        }
    }

    @Override // com.aibrowser.runtime.m53, com.aibrowser.runtime.dm3
    public final void b(long j) {
        float fM0;
        this.G = true;
        wc1 wc1Var = t60.Q(this).I;
        this.F = fo2.D(j);
        float f = this.A;
        if (Float.isNaN(f)) {
            long j2 = this.F;
            float fD = kt5.d(j2);
            fM0 = c34.c((((long) Float.floatToRawIntBits(kt5.b(j2))) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32)) / 2.0f;
            if (this.z) {
                fM0 += wc1Var.m0(10.0f);
            }
        } else {
            fM0 = wc1Var.m0(f);
        }
        this.E = fM0;
        tt3 tt3Var = this.H;
        Object[] objArr = tt3Var.a;
        int i = tt3Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            e1((ct4) objArr[i2]);
        }
        tt3Var.d();
    }

    public final void e1(ct4 ct4Var) {
        h75 h75Var;
        if (!(ct4Var instanceof at4)) {
            if (ct4Var instanceof bt4) {
                h75 h75Var2 = this.J;
                if (h75Var2 != null) {
                    h75Var2.d();
                    return;
                }
                return;
            }
            if (!(ct4Var instanceof zs4) || (h75Var = this.J) == null) {
                return;
            }
            h75Var.d();
            return;
        }
        at4 at4Var = (at4) ct4Var;
        long j = this.F;
        float f = this.E;
        g75 g75Var = this.I;
        if (g75Var == null) {
            Object obj = (View) t60.s(this, ie.f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    zu3.h("Couldn't find a valid parent for ", obj, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    g75 g75Var2 = new g75(viewGroup.getContext());
                    viewGroup.addView(g75Var2);
                    g75Var = g75Var2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof g75) {
                        g75Var = (g75) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.I = g75Var;
        }
        ArrayList arrayList = g75Var.l;
        gm2 gm2Var = g75Var.n;
        LinkedHashMap linkedHashMap = (LinkedHashMap) gm2Var.k;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) gm2Var.k;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) gm2Var.l;
        h75 h75Var3 = (h75) linkedHashMap.get(this);
        if (h75Var3 == null) {
            ArrayList arrayList2 = g75Var.m;
            arrayList2.getClass();
            h75Var3 = (h75) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (h75Var3 == null) {
                if (g75Var.o > qp2.Q(arrayList)) {
                    h75Var3 = new h75(g75Var.getContext());
                    g75Var.addView(h75Var3);
                    arrayList.add(h75Var3);
                } else {
                    h75Var3 = (h75) arrayList.get(g75Var.o);
                    bi biVar = (bi) linkedHashMap3.get(h75Var3);
                    if (biVar != null) {
                        biVar.J = null;
                        t60.D(biVar);
                        h75 h75Var4 = (h75) linkedHashMap2.get(biVar);
                        if (h75Var4 != null) {
                        }
                        linkedHashMap2.remove(biVar);
                        h75Var3.c();
                    }
                }
                int i2 = g75Var.o;
                if (i2 < g75Var.k - 1) {
                    g75Var.o = i2 + 1;
                } else {
                    g75Var.o = 0;
                }
            }
            linkedHashMap2.put(this, h75Var3);
            linkedHashMap3.put(h75Var3, this);
        }
        int iU = rl3.U(f);
        long jA = this.B.a();
        this.C.a();
        h75 h75Var5 = h75Var3;
        h75Var5.b(at4Var, this.z, j, iU, jA, new ai(this, (byte) 0));
        this.J = h75Var5;
        t60.D(this);
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        k63Var.b();
        ti tiVar = this.D;
        if (tiVar != null) {
            tiVar.c(k63Var, this.E, this.B.a());
        }
        pl0 pl0VarV = k63Var.k.l.v();
        h75 h75Var = this.J;
        if (h75Var != null) {
            long j = this.F;
            int iU = rl3.U(this.E);
            long jA = this.B.a();
            this.C.a();
            h75Var.e(iU, j, jA);
            h75Var.draw(vc.a(pl0VarV));
        }
    }
}
