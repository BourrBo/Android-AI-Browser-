package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ax2 implements jg1 {
    public final iw2 k;
    public final iw2 l;
    public final x25 m;

    public ax2(x25 x25Var, dw4 dw4Var, yw2 yw2Var, boolean z, ig1 ig1Var) {
        x25Var.getClass();
        dw4Var.getClass();
        yw2Var.getClass();
        iw2 iw2Var = new iw2(iw2.c(p15.a(x25Var.a)));
        a33 a33Var = x25Var.b;
        iw2 iw2VarB = null;
        String str = a33Var.a != z23.MULTIFILE_CLASS_PART ? null : a33Var.f;
        if (str != null && str.length() > 0) {
            iw2VarB = iw2.b(str);
        }
        this.k = iw2Var;
        this.l = iw2VarB;
        this.m = x25Var;
        pa2 pa2Var = tx2.k;
        pa2Var.getClass();
        Integer num = (Integer) fm7.a(dw4Var, pa2Var);
        if (num != null) {
            yw2Var.getString(num.intValue());
        }
    }

    public final aq0 a() {
        c62 c62Var;
        iw2 iw2Var = this.k;
        String str = iw2Var.a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            c62Var = c62.c;
            if (c62Var == null) {
                iw2.a(9);
                throw null;
            }
        } else {
            c62Var = new c62(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String str2 = iw2Var.a;
        if (str2 != null) {
            return new aq0(c62Var, cv3.e(j06.E0('/', str2, str2)));
        }
        iw2.a(10);
        throw null;
    }

    @Override // com.aibrowser.runtime.jg1
    public final String m() {
        return l8.j(new StringBuilder("Class '"), a().a().a.a, '\'');
    }

    public final String toString() {
        return ax2.class.getSimpleName() + ": " + this.k;
    }
}
