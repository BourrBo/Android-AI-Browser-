package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class km0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public km0(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final uy5 a(boolean z, gt3 gt3Var, z92 z92Var, int i) {
        al alVar;
        z92Var.W(-1763481333);
        float f = this.a;
        Object obj = dx0.a;
        byte b = 0;
        if (gt3Var == null) {
            z92Var.W(167751211);
            Object objK = z92Var.K();
            if (objK == obj) {
                objK = ip2.A(new vk1(f));
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) objK;
            z92Var.p(false);
            z92Var.p(false);
            return ku3Var;
        }
        z92Var.W(167824247);
        z92Var.p(false);
        Object objK2 = z92Var.K();
        if (objK2 == obj) {
            objK2 = new cw5();
            z92Var.g0(objK2);
        }
        cw5 cw5Var = (cw5) objK2;
        boolean z2 = true;
        boolean z3 = (((i & 112) ^ 48) > 32 && z92Var.f(gt3Var)) || (i & 48) == 32;
        Object objK3 = z92Var.K();
        g11 g11Var = null;
        if (z3 || objK3 == obj) {
            objK3 = new im0(gt3Var, cw5Var, g11Var, b);
            z92Var.g0(objK3);
        }
        rl3.i((o82) objK3, z92Var, gt3Var);
        mo2 mo2Var = (mo2) is0.O0(cw5Var);
        if (!z) {
            f = this.f;
        } else if (mo2Var instanceof at4) {
            f = this.b;
        } else if (mo2Var instanceof rg2) {
            f = this.d;
        } else if (mo2Var instanceof c32) {
            f = this.c;
        } else if (mo2Var instanceof lm1) {
            f = this.e;
        }
        Object objK4 = z92Var.K();
        if (objK4 == obj) {
            objK4 = new al(new vk1(f), t60.O, null, 12);
            z92Var.g0(objK4);
        }
        al alVar2 = (al) objK4;
        vk1 vk1Var = new vk1(f);
        boolean zH = z92Var.h(alVar2) | z92Var.c(f) | ((((i & 14) ^ 6) > 4 && z92Var.g(z)) || (i & 6) == 4);
        if ((((i & 896) ^ 384) <= 256 || !z92Var.f(this)) && (i & 384) != 256) {
            z2 = false;
        }
        boolean zH2 = zH | z2 | z92Var.h(mo2Var);
        Object objK5 = z92Var.K();
        if (zH2 || objK5 == obj) {
            alVar = alVar2;
            Object jm0Var = new jm0(alVar, f, z, this, mo2Var, (g11) null);
            z92Var.g0(jm0Var);
            objK5 = jm0Var;
        } else {
            alVar = alVar2;
        }
        rl3.i((o82) objK5, z92Var, vk1Var);
        om omVar = alVar.c;
        z92Var.p(false);
        return omVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof km0)) {
            return false;
        }
        km0 km0Var = (km0) obj;
        return vk1.b(this.a, km0Var.a) && vk1.b(this.b, km0Var.b) && vk1.b(this.c, km0Var.c) && vk1.b(this.d, km0Var.d) && vk1.b(this.f, km0Var.f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + l8.b(this.d, l8.b(this.c, l8.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
