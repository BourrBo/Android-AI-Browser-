package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fc2 extends b46 {
    public ub2[] f;
    public y36 g;
    public gk2 h;
    public int i;
    public int j;
    public hg2 k;

    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) {
        this.h = (gk2) ci6Var.D("loca");
        int iX = ci6Var.x();
        this.i = iX;
        if (iX < 5000) {
            this.f = new ub2[iX];
        }
        this.g = y36Var;
        this.k = (hg2) this.e.D("hmtx");
        this.d = true;
    }

    public final ub2 b(int i) {
        ub2 ub2VarC;
        int i2;
        ub2 ub2Var;
        if (i < 0 || i >= this.i) {
            return null;
        }
        ub2[] ub2VarArr = this.f;
        if (ub2VarArr != null && (ub2Var = ub2VarArr[i]) != null) {
            return ub2Var;
        }
        synchronized (this.g) {
            try {
                long[] jArr = this.h.f;
                if (jArr[i] == jArr[i + 1]) {
                    ub2VarC = new ub2();
                    ub2VarC.c = new sb2();
                } else {
                    long jA = this.g.a();
                    this.g.seek(this.b + jArr[i]);
                    ub2VarC = c(i);
                    this.g.seek(jA);
                }
                ub2[] ub2VarArr2 = this.f;
                if (ub2VarArr2 != null && ub2VarArr2[i] == null && (i2 = this.j) < 100) {
                    ub2VarArr2[i] = ub2VarC;
                    this.j = i2 + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ub2VarC;
    }

    public final ub2 c(int i) {
        rb2 qb2Var;
        ub2 ub2Var = new ub2();
        hg2 hg2Var = this.k;
        short s = 0;
        if (hg2Var != null) {
            short[] sArr = hg2Var.g;
            if (sArr.length != 0) {
                int i2 = hg2Var.i;
                s = i < i2 ? sArr[i] : hg2Var.h[i - i2];
            }
        }
        y36 y36Var = this.g;
        ub2Var.b = y36Var.x();
        ub2Var.a = y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        short s2 = ub2Var.a;
        short s3 = ub2Var.b;
        if (s3 >= 0) {
            qb2Var = new sb2(s3, y36Var, (short) (s - s2));
            ub2Var.c = qb2Var;
        } else {
            qb2Var = new qb2(y36Var, this);
            ub2Var.c = qb2Var;
        }
        if (qb2Var.g()) {
            ub2Var.c.h();
        }
        return ub2Var;
    }
}
