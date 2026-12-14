package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xn1 implements zz2 {
    public static final xn1 a = new xn1();
    public static final kt4 b = new kt4("com.aibrowser.runtime.un1", ht4.b);

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        long j = ((un1) obj).k;
        zs8 zs8Var = un1.l;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long j2 = j < 0 ? un1.j(j) : j;
        long jI = un1.i(j2, yn1.HOURS);
        boolean z = false;
        int i = un1.f(j2) ? 0 : (int) (un1.i(j2, yn1.MINUTES) % 60);
        int i2 = un1.f(j2) ? 0 : (int) (un1.i(j2, yn1.SECONDS) % 60);
        int iE = un1.e(j2);
        if (un1.f(j)) {
            jI = 9999999999999L;
        }
        boolean z2 = jI != 0;
        boolean z3 = (i2 == 0 && iE == 0) ? false : true;
        if (i != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jI);
            sb.append('H');
        }
        if (z) {
            sb.append(i);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            un1.b(sb, i2, iE, 9, o94.l, true);
        }
        heVar.S(sb.toString());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        zs8 zs8Var = un1.l;
        String strM = t91Var.m();
        strM.getClass();
        try {
            long jC = mg8.c(strM);
            if (jC == un1.o) {
                throw new IllegalStateException("invariant failed");
            }
            return new un1(jC);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ps4.l("Invalid ISO duration string format: '", strM, "'."), e);
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
