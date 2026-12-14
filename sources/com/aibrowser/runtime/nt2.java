package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nt2 {
    public static final mt2 d = new mt2(new vt2(false, false, true, "    ", "type", true, zp0.m, true), rl3.M);
    public final vt2 a;
    public final lr0 b;
    public final d45 c = new d45((byte) 16);

    public nt2(vt2 vt2Var, lr0 lr0Var) {
        this.a = vt2Var;
        this.b = lr0Var;
    }

    public final Object a(zz2 zz2Var, String str) {
        zz2Var.getClass();
        str.getClass();
        c06 c06VarD = hw2.d(this, str);
        Object objN = new vz5(this, my6.OBJ, c06VarD, zz2Var.d(), null).n(zz2Var);
        c06VarD.n();
        return objN;
    }

    public final String b(zz2 zz2Var, Object obj) {
        zz2Var.getClass();
        ho2 ho2Var = new ho2((byte) 1);
        ho2Var.c = un0.m.F(128);
        try {
            new wz5(new ex0(ho2Var), this, my6.OBJ, new wz5[my6.r.a()]).Q(zz2Var, obj);
            return ho2Var.toString();
        } finally {
            un0 un0Var = un0.m;
            char[] cArr = (char[]) ho2Var.c;
            un0Var.getClass();
            cArr.getClass();
            un0Var.C(cArr);
        }
    }

    public final eu2 c(String str) {
        str.getClass();
        return (eu2) a(iu2.a, str);
    }
}
