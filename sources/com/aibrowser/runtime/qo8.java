package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qo8 {
    public static final x25 a(fr2 fr2Var, aq0 aq0Var, uo3 uo3Var) {
        aq0Var.getClass();
        uo3Var.getClass();
        String strZ = q06.Z(aq0Var.b.a.a, '.', '$');
        c62 c62Var = aq0Var.a;
        if (!c62Var.a.c()) {
            strZ = c62Var + '.' + strZ;
        }
        fr2 fr2VarV = fr2Var.v(strZ);
        if (fr2VarV != null) {
            return (x25) fr2VarV.l;
        }
        return null;
    }
}
