package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bp0 {
    public final float a;

    public bp0(float f) {
        this.a = f;
    }

    public final om a(boolean z, gt3 gt3Var, z92 z92Var, int i) {
        Object objK = z92Var.K();
        Object obj = dx0.a;
        Object obj2 = objK;
        if (objK == obj) {
            Object cw5Var = new cw5();
            z92Var.g0(cw5Var);
            obj2 = cw5Var;
        }
        cw5 cw5Var2 = (cw5) obj2;
        Object objK2 = z92Var.K();
        g11 g11Var = null;
        Object obj3 = objK2;
        if (objK2 == obj) {
            Object objA = ip2.A(null);
            z92Var.g0(objA);
            obj3 = objA;
        }
        ku3 ku3Var = (ku3) obj3;
        byte b = 1;
        boolean z2 = (((i & 112) ^ 48) > 32 && z92Var.f(gt3Var)) || (i & 48) == 32;
        Object objK3 = z92Var.K();
        Object obj4 = objK3;
        if (z2 || objK3 == obj) {
            Object im0Var = new im0(gt3Var, cw5Var2, g11Var, b);
            z92Var.g0(im0Var);
            obj4 = im0Var;
        }
        rl3.i((o82) obj4, z92Var, gt3Var);
        mo2 mo2Var = (mo2) is0.O0(cw5Var2);
        float f = 0.0f;
        if (z && !(mo2Var instanceof at4) && !(mo2Var instanceof rg2) && !(mo2Var instanceof c32) && (mo2Var instanceof lm1)) {
            f = this.a;
        }
        Object objK4 = z92Var.K();
        Object obj5 = objK4;
        if (objK4 == obj) {
            Object alVar = new al(new vk1(f), t60.O, null, 12);
            z92Var.g0(alVar);
            obj5 = alVar;
        }
        al alVar2 = (al) obj5;
        vk1 vk1Var = new vk1(f);
        int i2 = (z92Var.h(alVar2) ? 1 : 0) | (z92Var.c(f) ? 1 : 0);
        if ((((i & 14) ^ 6) <= 4 || !z92Var.g(z)) && (i & 6) != 4) {
            b = 0;
        }
        int i3 = i2 | b | (z92Var.h(mo2Var) ? 1 : 0);
        Object objK5 = z92Var.K();
        if (i3 != 0 || objK5 == obj) {
            Object jm0Var = new jm0(alVar2, f, z, mo2Var, ku3Var, (g11) null);
            z92Var.g0(jm0Var);
            objK5 = jm0Var;
        }
        rl3.i((o82) objK5, z92Var, vk1Var);
        return alVar2.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof bp0) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + l8.b(0.0f, l8.b(0.0f, l8.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31), 31);
    }
}
