package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hd6 {
    public final int a;
    public final o00 b;
    public final v c;
    public hd6 d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ id6 h;

    public hd6(id6 id6Var, int i, o00 o00Var, v vVar) {
        this.h = id6Var;
        this.a = i;
        this.b = o00Var;
        this.c = vVar;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        s35 s35VarB = oz6.b(j, j2, j3, j4, this.h.f, this.b, fArr);
        if (s35VarB == null) {
            return;
        }
        this.c.A(s35VarB);
    }

    public final void b() {
        id6 id6Var = this.h;
        et3 et3Var = id6Var.a;
        int i = this.a;
        hd6 hd6Var = (hd6) et3Var.g(i);
        if (hd6Var != null) {
            if (hd6Var == this) {
                hd6 hd6Var2 = this.d;
                this.d = null;
                if (hd6Var2 != null) {
                    int iD = et3Var.d(i);
                    Object[] objArr = et3Var.c;
                    Object obj = objArr[iD];
                    et3Var.b[iD] = i;
                    objArr[iD] = hd6Var2;
                    return;
                }
                i63 i63VarQ = t60.Q(this.b.k);
                if (i63VarQ.I()) {
                    e15 rectManager = ((sd) l63.a(i63VarQ)).getRectManager();
                    rectManager.getClass();
                    if (i63VarQ.q != -4) {
                        ht3 ht3Var = rectManager.c;
                        int iD2 = rectManager.d(i63VarQ);
                        long[] jArr = (long[]) ht3Var.b;
                        int i2 = iD2 + 2;
                        jArr[i2] = jArr[i2] & 8070450532247928831L;
                        return;
                    }
                    return;
                }
                return;
            }
            int iD3 = et3Var.d(i);
            Object[] objArr2 = et3Var.c;
            Object obj2 = objArr2[iD3];
            et3Var.b[iD3] = i;
            objArr2[iD3] = hd6Var;
            while (true) {
                hd6 hd6Var3 = hd6Var.d;
                if (hd6Var3 == null) {
                    break;
                }
                if (hd6Var3 == this) {
                    hd6Var.d = this.d;
                    this.d = null;
                    return;
                }
                hd6Var = hd6Var3;
            }
        }
        hd6 hd6Var4 = id6Var.b;
        if (hd6Var4 == this) {
            id6Var.b = hd6Var4.d;
            this.d = null;
            return;
        }
        hd6 hd6Var5 = hd6Var4 != null ? hd6Var4.d : null;
        while (true) {
            hd6 hd6Var6 = hd6Var4;
            hd6Var4 = hd6Var5;
            if (hd6Var4 == null) {
                return;
            }
            if (hd6Var4 == this) {
                if (hd6Var6 != null) {
                    hd6Var6.d = hd6Var4.d;
                }
                this.d = null;
                return;
            }
            hd6Var5 = hd6Var4.d;
        }
    }
}
