package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mo3 implements ld5 {
    public final e1 a;
    public final rm6 b;
    public final pw1 c;

    public mo3(rm6 rm6Var, pw1 pw1Var, e1 e1Var) {
        this.b = rm6Var;
        pw1Var.getClass();
        this.c = pw1Var;
        this.a = e1Var;
    }

    public static mo3 j(rm6 rm6Var, pw1 pw1Var, e1 e1Var) {
        return new mo3(rm6Var, pw1Var, e1Var);
    }

    @Override // com.aibrowser.runtime.ld5
    public final int a(ra2 ra2Var) {
        this.b.getClass();
        return ra2Var.unknownFields.hashCode();
    }

    @Override // com.aibrowser.runtime.ld5
    public final void b(Object obj, Object obj2) {
        od5.k(this.b, obj, obj2);
    }

    @Override // com.aibrowser.runtime.ld5
    public final void c(Object obj) {
        this.b.getClass();
        qm6 qm6Var = ((ra2) obj).unknownFields;
        if (qm6Var.e) {
            qm6Var.e = false;
        }
        this.c.getClass();
        ps4.w(obj);
        throw null;
    }

    @Override // com.aibrowser.runtime.ld5
    public final boolean d(Object obj) {
        this.c.getClass();
        ps4.w(obj);
        throw null;
    }

    @Override // com.aibrowser.runtime.ld5
    public final int e(ra2 ra2Var) {
        this.b.getClass();
        qm6 qm6Var = ra2Var.unknownFields;
        int i = qm6Var.d;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < qm6Var.a; i2++) {
            int i3 = qm6Var.b[i2] >>> 3;
            iF += bs0.f(3, (uf0) qm6Var.c[i2]) + bs0.i(i3) + bs0.h(2) + (bs0.h(1) * 2);
        }
        qm6Var.d = iF;
        return iF;
    }

    @Override // com.aibrowser.runtime.ld5
    public final void f(Object obj, zr0 zr0Var, ow1 ow1Var) {
        this.b.getClass();
        rm6.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.aibrowser.runtime.ld5
    public final boolean g(ra2 ra2Var, ra2 ra2Var2) {
        this.b.getClass();
        return ra2Var.unknownFields.equals(ra2Var2.unknownFields);
    }

    @Override // com.aibrowser.runtime.ld5
    public final void h(Object obj, d45 d45Var) {
        this.c.getClass();
        ps4.w(obj);
        throw null;
    }

    @Override // com.aibrowser.runtime.ld5
    public final ra2 i() {
        e1 e1Var = this.a;
        return e1Var instanceof ra2 ? ((ra2) e1Var).i() : ((ka2) ((ra2) e1Var).c(5)).c();
    }
}
