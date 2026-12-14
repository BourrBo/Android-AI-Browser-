package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class su2 implements zz2 {
    public static final su2 a = new su2();
    public static final kt4 b = hq2.b("com.aibrowser.runtime.ru2");

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        Double dValueOf;
        ru2 ru2Var = (ru2) obj;
        ru2Var.getClass();
        String str = ru2Var.l;
        om8.b(heVar);
        if (ru2Var.k) {
            heVar.S(str);
            return;
        }
        str.getClass();
        Long lE0 = q06.e0(10, str);
        if (lE0 != null) {
            heVar.L(lE0.longValue());
            return;
        }
        pl6 pl6VarC = aa8.c(str);
        if (pl6VarC != null) {
            heVar.H(tl6.b).L(pl6VarC.k);
            return;
        }
        Boolean bool = null;
        try {
            dValueOf = p06.P(str) ? Double.valueOf(Double.parseDouble(str)) : null;
        } catch (NumberFormatException unused) {
        }
        if (dValueOf != null) {
            heVar.D(dValueOf.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else if (str.equals("false")) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            heVar.z(bool.booleanValue());
        } else {
            heVar.S(str);
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        au2 au2VarA = om8.a(t91Var);
        eu2 eu2VarG = au2VarA.g();
        if (eu2VarG instanceof ru2) {
            return (ru2) eu2VarG;
        }
        throw new cu2(qm8.f(-1, gt2.i(f35.a, eu2VarG.getClass(), new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ")), null, null, au2VarA.w().a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null));
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
