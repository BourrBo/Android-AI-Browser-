package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class lm3 implements z72 {
    public final /* synthetic */ byte k;
    public final pm3 l;
    public final gw4 m;
    public final tg1 n;

    public /* synthetic */ lm3(pm3 pm3Var, gw4 gw4Var, tg1 tg1Var, byte b) {
        this.k = b;
        this.l = pm3Var;
        this.m = gw4Var;
        this.n = tg1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        tg1 tg1Var = this.n;
        gw4 gw4Var = this.m;
        pm3 pm3Var = this.l;
        switch (b) {
            case 0:
                ci3 ci3Var = pm3Var.a.a.a;
                lm3 lm3Var = new lm3(pm3Var, gw4Var, tg1Var, (byte) 2);
                ci3Var.getClass();
                return new zh3(ci3Var, lm3Var);
            case 1:
                ci3 ci3Var2 = pm3Var.a.a.a;
                lm3 lm3Var2 = new lm3(pm3Var, gw4Var, tg1Var, (byte) 3);
                ci3Var2.getClass();
                return new zh3(ci3Var2, lm3Var2);
            case 2:
                xf1 xf1Var = pm3Var.a;
                ix4 ix4VarA = pm3Var.a(xf1Var.c);
                ix4VarA.getClass();
                cn cnVar = xf1Var.a.e;
                s43 s43VarK = tg1Var.k();
                s43VarK.getClass();
                return (rz0) cnVar.r(ix4VarA, gw4Var, s43VarK);
            default:
                xf1 xf1Var2 = pm3Var.a;
                ix4 ix4VarA2 = pm3Var.a(xf1Var2.c);
                ix4VarA2.getClass();
                cn cnVar2 = xf1Var2.a.e;
                s43 s43VarK2 = tg1Var.k();
                s43VarK2.getClass();
                return (rz0) cnVar2.t(ix4VarA2, gw4Var, s43VarK2);
        }
    }
}
