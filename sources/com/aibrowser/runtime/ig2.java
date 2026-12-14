package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ig2 {
    public int a;
    public float b;
    public final Object c;

    public ig2(nb6 nb6Var) {
        this.c = nb6Var;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        nb6 nb6Var = (nb6) this.c;
        int i2 = 1;
        if (z) {
            int iA = ep8.a(nb6Var.f, i, z);
            int lineStart = nb6Var.f.getLineStart(iA);
            int iE = nb6Var.e(iA);
            if (i == lineStart || i == iE) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fI = z3 ? nb6Var.i(i, z) : nb6Var.j(i, z);
        if (z2) {
            this.a = i4;
            this.b = fI;
        }
        return fI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f, h11 h11Var) {
        t35 t35Var;
        if (h11Var instanceof t35) {
            t35Var = (t35) h11Var;
            int i = t35Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                t35Var.m = i - Integer.MIN_VALUE;
            } else {
                t35Var = new t35(this, h11Var);
            }
        } else {
            t35Var = new t35(this, h11Var);
        }
        Object objInvoke = t35Var.k;
        int i2 = t35Var.m;
        if (i2 == 0) {
            et2.M(objInvoke);
            rw0 rw0Var = (rw0) this.c;
            Float f2 = new Float(f);
            t35Var.m = 1;
            objInvoke = rw0Var.invoke(f2, t35Var);
            e31 e31Var = e31.k;
            if (objInvoke == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objInvoke);
        }
        this.b += ((Number) objInvoke).floatValue();
        return nm6.a;
    }

    public ig2(int i, rw0 rw0Var) {
        this.a = i;
        this.c = rw0Var;
    }
}
