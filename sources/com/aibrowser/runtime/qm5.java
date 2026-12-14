package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qm5 {
    public final i63 a;
    public final qq1 b;
    public final tn2 c;
    public final tt3 d = new tt3(2);

    public qm5(i63 i63Var, qq1 qq1Var, et3 et3Var) {
        this.a = i63Var;
        this.b = qq1Var;
        this.c = et3Var;
    }

    public final nm5 a() {
        return new nm5(this.b, false, this.a, new hm5());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    public final void b(i63 i63Var, hm5 hm5Var) {
        oe oeVar;
        oe oeVar2;
        String str;
        String str2;
        ke6 ke6Var;
        ke6 ke6Var2;
        pf pfVar;
        pf pfVar2;
        tt3 tt3Var = this.d;
        Object[] objArr = tt3Var.a;
        int i = tt3Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            qc qcVar = (qc) objArr[i2];
            qcVar.getClass();
            hm5 hm5VarW = i63Var.w();
            int i3 = i63Var.l;
            gm2 gm2Var = qcVar.k;
            sd sdVar = qcVar.m;
            if (hm5Var != null) {
                Object objG = hm5Var.k.g(rm5.s);
                if (objG == null) {
                    objG = null;
                }
                oeVar = (oe) objG;
            } else {
                oeVar = null;
            }
            if (hm5VarW != null) {
                Object objG2 = hm5VarW.k.g(rm5.s);
                if (objG2 == null) {
                    objG2 = null;
                }
                oeVar2 = (oe) objG2;
            } else {
                oeVar2 = null;
            }
            oe oeVar3 = lr0.A;
            if (!qp2.o(oeVar2, oeVar3)) {
                if (qp2.o(oeVar, oeVar3) && !qp2.o(oeVar2, oeVar3)) {
                    gm2Var.F(sdVar, i3, true);
                }
                if (hm5Var != null) {
                    Object objG3 = hm5Var.k.g(rm5.F);
                    if (objG3 == null) {
                        objG3 = null;
                    }
                    an anVar = (an) objG3;
                    if (anVar != null) {
                        str = anVar.l;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (hm5VarW != null) {
                    Object objG4 = hm5VarW.k.g(rm5.F);
                    if (objG4 == null) {
                        objG4 = null;
                    }
                    an anVar2 = (an) objG4;
                    if (anVar2 != null) {
                        str2 = anVar2.l;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                if (str != str2) {
                    if (str == null) {
                        gm2Var.F(sdVar, i3, true);
                    } else if (str2 == null) {
                        gm2Var.F(sdVar, i3, false);
                    } else if (qp2.o(oeVar2, lr0.B)) {
                        gm2Var.D().notifyValueChanged(sdVar, i3, c98.h(str2));
                    }
                }
                if (hm5Var != null) {
                    Object objG5 = hm5Var.k.g(rm5.L);
                    if (objG5 == null) {
                        objG5 = null;
                    }
                    ke6Var = (ke6) objG5;
                } else {
                    ke6Var = null;
                }
                if (hm5VarW != null) {
                    Object objG6 = hm5VarW.k.g(rm5.L);
                    if (objG6 == null) {
                        objG6 = null;
                    }
                    ke6Var2 = (ke6) objG6;
                } else {
                    ke6Var2 = null;
                }
                if (ke6Var != ke6Var2) {
                    if (ke6Var == null) {
                        gm2Var.F(sdVar, i3, true);
                    } else if (ke6Var2 == null) {
                        gm2Var.F(sdVar, i3, false);
                    } else if (qp2.o(oeVar2, lr0.C)) {
                        int iOrdinal = ke6Var2.ordinal();
                        Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                        if (bool != null) {
                            gm2Var.D().notifyValueChanged(sdVar, i3, c98.i(bool.booleanValue()));
                        }
                    }
                }
                if (hm5Var != null) {
                    Object objG7 = hm5Var.k.g(rm5.t);
                    if (objG7 == null) {
                        objG7 = null;
                    }
                    pfVar = (pf) objG7;
                } else {
                    pfVar = null;
                }
                if (hm5VarW != null) {
                    Object objG8 = hm5VarW.k.g(rm5.t);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    pfVar2 = (pf) objG8;
                } else {
                    pfVar2 = null;
                }
                if (!qp2.o(pfVar, pfVar2)) {
                    if (pfVar == null) {
                        gm2Var.F(sdVar, i3, true);
                    } else if (pfVar2 == null) {
                        gm2Var.F(sdVar, i3, false);
                    } else {
                        gm2Var.D().notifyValueChanged(sdVar, i3, pfVar2.a);
                    }
                }
            } else if (!qp2.o(oeVar, oeVar3)) {
                gm2Var.F(sdVar, i3, false);
            }
            boolean z = hm5Var != null && hm5Var.k.b(rm5.r);
            boolean z2 = hm5VarW != null && hm5VarW.k.b(rm5.r);
            if (z != z2) {
                ft3 ft3Var = qcVar.r;
                if (z2) {
                    ft3Var.a(i3);
                } else {
                    ft3Var.e(i3);
                }
            }
        }
    }
}
