package com.aibrowser.runtime;

import android.view.KeyEvent;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d86 extends ic1 implements ym1, ko4, km5, ib2, ep4, s03, ux0, oq3, d24, m53, n32 {
    public bg6 A;
    public rb6 B;
    public ra6 C;
    public o D;
    public boolean E;
    public x03 F;
    public jt G;
    public boolean H;
    public gt3 I;
    public boolean J;
    public hu3 K;
    public final b42 L;
    public final f36 M;
    public bl1 N;
    public final fl1 O;
    public hv6 P;
    public vx5 Q;
    public final oz5 R;
    public final y76 S;
    public vx5 T;
    public final w76 U;
    public final hi4 V;

    public d86(bg6 bg6Var, rb6 rb6Var, ra6 ra6Var, o oVar, boolean z, x03 x03Var, jt jtVar, boolean z2, gt3 gt3Var, boolean z3, hu3 hu3Var) {
        this.A = bg6Var;
        this.B = rb6Var;
        this.C = ra6Var;
        this.D = oVar;
        this.E = z;
        this.F = x03Var;
        this.G = jtVar;
        this.H = z2;
        this.I = gt3Var;
        this.J = z3;
        this.K = hu3Var;
        byte b = 3;
        ra6Var.m = new w76(this, b);
        byte b2 = 0;
        this.L = new b42(gt3Var, new x76(this, b2), 2);
        byte b3 = 4;
        tc0 tc0Var = new tc0(this, b3);
        to4 to4Var = z26.a;
        f36 f36Var = new f36(null, null, tc0Var);
        e1(f36Var);
        this.M = f36Var;
        byte b4 = 5;
        w76 w76Var = new w76(this, b4);
        y76 y76Var = new y76(this, b2);
        byte b5 = 1;
        fl1 fl1Var = new fl1(new gl1(new cl5(w76Var, (byte) 8), new h86(new x76(this, b5), y76Var, new x76(this, (byte) 2), new x76(this, b), new x76(this, b3), new x76(this, b4)), (byte) 0), 1);
        e1(fl1Var);
        this.O = fl1Var;
        this.R = new oz5((byte) 3);
        this.S = new y76(this, b5);
        this.U = new w76(this, b3);
        this.V = ip2.A(Boolean.FALSE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:223:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:231:0x050d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0524  */
    /* JADX WARN: Code duplicated, block: B:237:0x052d  */
    /* JADX WARN: Code duplicated, block: B:239:0x0539  */
    /* JADX WARN: Code duplicated, block: B:240:0x0542  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x0102  */
    @Override // com.aibrowser.runtime.s03
    public final boolean F(KeyEvent keyEvent) {
        long j;
        boolean z;
        float fIntBitsToFloat;
        n03 n03Var;
        boolean zK1;
        boolean z2;
        n03 n03Var2;
        l76 l76Var;
        wu6 wu6Var;
        c15 c15VarG;
        Integer numA;
        bg6 bg6Var = this.A;
        rb6 rb6Var = this.B;
        ra6 ra6Var = this.C;
        iw5 iw5VarL1 = l1();
        boolean z3 = this.E;
        boolean z4 = this.H;
        oz5 oz5Var = this.R;
        oz5Var.getClass();
        j96 j96Var = (j96) oz5Var.l;
        if (ko8.b(keyEvent) == 2 && keyEvent.isFromSource(257) && (!l68.c(keyEvent) || !o68.b(keyEvent))) {
            ra6Var.x(false);
        }
        long jA = no8.a(keyEvent.getKeyCode());
        if (ko8.b(keyEvent) == 1) {
            mt3 mt3Var = (mt3) oz5Var.n;
            if (mt3Var != null && mt3Var.a(jA)) {
                mt3 mt3Var2 = (mt3) oz5Var.n;
                if (mt3Var2 != null) {
                    mt3Var2.e(jA);
                }
                return true;
            }
        } else if (ko8.b(keyEvent) != 0 || o68.b(keyEvent)) {
            if (!o68.b(keyEvent) || (numA = ((z81) oz5Var.m).a(keyEvent)) == null) {
                n03 n03VarM = rl3.f.m(keyEvent);
                if (n03VarM == null || (n03VarM.k && !z3)) {
                    j = jA;
                    z = false;
                } else {
                    pb6 pb6VarC = rb6Var.c();
                    o53 o53VarE = rb6Var.e();
                    if (o53VarE == null) {
                        fIntBitsToFloat = Float.NaN;
                    } else {
                        if (!o53VarE.s()) {
                            o53VarE = null;
                        }
                        if (o53VarE == null) {
                            fIntBitsToFloat = Float.NaN;
                        } else {
                            o53 o53VarB = rb6Var.b();
                            if (o53VarB == null) {
                                c15VarG = null;
                            } else {
                                if (!o53VarB.s()) {
                                    o53VarB = null;
                                }
                                if (o53VarB != null) {
                                    c15VarG = o53VarB.g(o53VarE, true);
                                } else {
                                    c15VarG = null;
                                }
                            }
                            if (c15VarG != null) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (c15VarG.e() & 4294967295L));
                            } else {
                                fIntBitsToFloat = Float.NaN;
                            }
                        }
                    }
                    am5 am5Var = new am5(bg6Var, pb6VarC, l68.c(keyEvent), l68.b(keyEvent), fIntBitsToFloat, j96Var);
                    hi4 hi4Var = bg6Var.e;
                    yt0 yt0Var = bg6Var.a;
                    ln3 ln3Var = (ln3) yt0Var.h;
                    int iOrdinal = n03VarM.ordinal();
                    j = jA;
                    String str = am5Var.k;
                    switch (iOrdinal) {
                        case 0:
                            n03Var = n03VarM;
                            j96Var.a = Float.NaN;
                            if (str.length() > 0) {
                                if (!zb6.d(am5Var.i)) {
                                    boolean zB = am5Var.b();
                                    long j2 = am5Var.i;
                                    if (zB) {
                                        int iG = zb6.g(j2);
                                        am5Var.i = fo2.d(iG, iG);
                                    } else {
                                        int iF = zb6.f(j2);
                                        am5Var.i = fo2.d(iF, iF);
                                    }
                                } else if (am5Var.b()) {
                                    am5Var.j();
                                } else {
                                    am5Var.g();
                                }
                            }
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2 || n03Var == n03.DOWN || n03Var == n03.LEFT_CHAR || n03Var == n03.RIGHT_CHAR) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = zK1;
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 1:
                            n03Var = n03VarM;
                            j96Var.a = Float.NaN;
                            if (str.length() > 0) {
                                if (!zb6.d(am5Var.i)) {
                                    boolean zB2 = am5Var.b();
                                    long j3 = am5Var.i;
                                    if (zB2) {
                                        int iF2 = zb6.f(j3);
                                        am5Var.i = fo2.d(iF2, iF2);
                                    } else {
                                        int iG2 = zb6.g(j3);
                                        am5Var.i = fo2.d(iG2, iG2);
                                    }
                                } else if (am5Var.b()) {
                                    am5Var.g();
                                } else {
                                    am5Var.j();
                                }
                            }
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 2:
                            n03Var = n03VarM;
                            if (am5Var.b()) {
                                am5Var.i();
                            } else {
                                am5Var.l();
                            }
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 3:
                            n03Var = n03VarM;
                            if (am5Var.b()) {
                                am5Var.l();
                            } else {
                                am5Var.i();
                            }
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 4:
                            n03Var = n03VarM;
                            am5Var.h();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            n03Var = n03VarM;
                            am5Var.k();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            n03Var = n03VarM;
                            am5Var.p();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            n03Var = n03VarM;
                            am5Var.o();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            n03Var = n03VarM;
                            if (am5Var.b()) {
                                am5Var.p();
                            } else {
                                am5Var.o();
                            }
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case lo8.a /* 9 */:
                            n03Var = n03VarM;
                            if (am5Var.b()) {
                                am5Var.o();
                            } else {
                                am5Var.p();
                            }
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case lo8.b /* 10 */:
                            n03Var = n03VarM;
                            am5Var.q();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 11:
                            n03Var = n03VarM;
                            am5Var.e();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case lo8.c /* 12 */:
                            n03Var = n03VarM;
                            ((mc1) iw5VarL1).b();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 13:
                            n03Var = n03VarM;
                            am5Var.r();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 14:
                            n03Var = n03VarM;
                            am5Var.f();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case xb8.e /* 15 */:
                            n03Var = n03VarM;
                            am5Var.n();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 16:
                            n03Var = n03VarM;
                            am5Var.m();
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 17:
                        case 18:
                        case 19:
                            n03Var = n03VarM;
                            this.S.invoke(n03Var, Boolean.valueOf(l68.b(keyEvent)));
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 20:
                            j96Var.a = Float.NaN;
                            if (str.length() > 0) {
                                long j4 = am5Var.i;
                                int i = zb6.c;
                                int i2 = (int) (j4 & 4294967295L);
                                int iOffsetByCodePoints = -1;
                                if (i2 > 0) {
                                    fp1 fp1VarC = l48.c();
                                    if (fp1VarC != null) {
                                        int iB = fp1VarC.b(i2 - 1, str);
                                        if (iB >= 0) {
                                            iOffsetByCodePoints = iB;
                                        } else if (i2 > 0) {
                                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                                        }
                                    } else if (i2 > 0) {
                                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                                    }
                                }
                                long jA2 = i78.a(iOffsetByCodePoints, i2, bg6Var);
                                int i3 = (int) (jA2 >> 32);
                                wu6 wu6VarB = ie8.b(jA2);
                                if (i3 != i2 || !zb6.d(am5Var.i)) {
                                    am5Var.i = fo2.d(i3, i3);
                                }
                                if (wu6VarB != null) {
                                    am5Var.j = wu6VarB;
                                }
                            }
                            am5Var.a();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 21:
                            am5Var.g();
                            am5Var.a();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 22:
                            am5Var.l();
                            am5Var.a();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 23:
                            am5Var.i();
                            am5Var.a();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 24:
                            am5Var.p();
                            am5Var.a();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 25:
                            am5Var.o();
                            am5Var.a();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 26:
                            j96Var.a = Float.NaN;
                            if (str.length() > 0) {
                                am5Var.i = fo2.d(0, str.length());
                            }
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 27:
                            if (am5Var.b()) {
                                am5Var.j();
                            } else {
                                am5Var.g();
                            }
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 28:
                            if (am5Var.b()) {
                                am5Var.g();
                            } else {
                                am5Var.j();
                            }
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 29:
                            am5Var.q();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 30:
                            am5Var.e();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 31:
                            am5Var.r();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 32:
                            am5Var.f();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 33:
                            am5Var.n();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 34:
                            am5Var.m();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 35:
                            if (am5Var.b()) {
                                am5Var.l();
                            } else {
                                am5Var.i();
                            }
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 36:
                            if (am5Var.b()) {
                                am5Var.i();
                            } else {
                                am5Var.l();
                            }
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 37:
                            am5Var.h();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 38:
                            am5Var.k();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 39:
                            am5Var.p();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 40:
                            am5Var.o();
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 41:
                            if (am5Var.b()) {
                                am5Var.p();
                            } else {
                                am5Var.o();
                            }
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 42:
                            if (am5Var.b()) {
                                am5Var.o();
                            } else {
                                am5Var.p();
                            }
                            am5Var.s();
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 43:
                            j96Var.a = Float.NaN;
                            if (str.length() > 0) {
                                long j5 = am5Var.i;
                                int i4 = zb6.c;
                                int i5 = (int) (j5 & 4294967295L);
                                am5Var.i = fo2.d(i5, i5);
                            }
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 44:
                            if (z4) {
                                zK1 = k1(this.F.a());
                            } else {
                                bg6.h(bg6Var, "\n", !l68.c(keyEvent), l68.b(keyEvent), 4);
                                zK1 = true;
                            }
                            n03Var = n03VarM;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 45:
                            if (z4) {
                                z2 = false;
                            } else {
                                bg6.h(bg6Var, "\t", !l68.c(keyEvent), l68.b(keyEvent), 4);
                                z2 = true;
                            }
                            zK1 = z2;
                            n03Var = n03VarM;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 46:
                            yt0 yt0Var2 = (yt0) ln3Var.l;
                            d14 d14Var = (d14) yt0Var2.b;
                            d14 d14Var2 = (d14) d14Var.l;
                            cw5 cw5Var = (cw5) d14Var2.l;
                            if (!cw5Var.isEmpty() || ((pc6) ((hi4) d14Var.m).getValue()) != null) {
                                d14Var.I0();
                                if (cw5Var.isEmpty()) {
                                    ul2.c("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
                                }
                                Object objV0 = ns0.v0(cw5Var);
                                ((cw5) d14Var2.m).add(objV0);
                                pc6 pc6Var = (pc6) objV0;
                                ((k76) yt0Var2.c).a().y();
                                k76 k76Var = (k76) yt0Var2.c;
                                int i6 = pc6Var.a;
                                k76Var.c(i6, pc6Var.b, pc6Var.c.length() + i6);
                                long j6 = pc6Var.d;
                                i68.c(k76Var, (int) (j6 >> 32), (int) (j6 & 4294967295L));
                                yt0Var2.l(yt0Var2.d(), k76.h((k76) yt0Var2.c, 0L, null, 15), true);
                            }
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 47:
                            yt0 yt0Var3 = (yt0) ln3Var.l;
                            d14 d14Var3 = (d14) yt0Var3.b;
                            d14 d14Var4 = (d14) d14Var3.l;
                            cw5 cw5Var2 = (cw5) d14Var4.m;
                            if (!cw5Var2.isEmpty() && ((pc6) ((hi4) d14Var3.m).getValue()) == null) {
                                if (cw5Var2.isEmpty()) {
                                    ul2.c("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
                                }
                                Object objV1 = ns0.v0(cw5Var2);
                                ((cw5) d14Var4.l).add(objV1);
                                pc6 pc6Var2 = (pc6) objV1;
                                ((k76) yt0Var3.c).a().y();
                                k76 k76Var2 = (k76) yt0Var3.c;
                                int i7 = pc6Var2.a;
                                k76Var2.c(i7, pc6Var2.c, pc6Var2.b.length() + i7);
                                long j7 = pc6Var2.e;
                                i68.c(k76Var2, (int) (j7 >> 32), (int) (j7 & 4294967295L));
                                yt0Var3.l(yt0Var3.d(), k76.h((k76) yt0Var3.c, 0L, null, 15), true);
                            }
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        case 48:
                            n03Var = n03VarM;
                            zK1 = true;
                            n03Var2 = n03.UP;
                            l76Var = am5Var.g;
                            if (n03Var != n03Var2) {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            } else {
                                z = !zb6.c(l76Var.n, am5Var.i);
                            }
                            if (!zb6.c(am5Var.i, l76Var.n)) {
                                bg6Var.j(am5Var.i);
                            }
                            wu6Var = am5Var.j;
                            if (wu6Var != null) {
                                if (!zb6.d(yt0Var.d().n)) {
                                    hi4Var.setValue(new fm5(am5Var.h.a, wu6Var));
                                } else {
                                    hi4Var.setValue(new fm5(wu6Var, wu6Var));
                                }
                            }
                            break;
                        default:
                            bv1.p();
                            return false;
                    }
                }
            } else {
                String string = new StringBuilder(2).appendCodePoint(numA.intValue()).toString();
                if (z3) {
                    bg6.h(bg6Var, string, !l68.c(keyEvent), l68.b(keyEvent), 4);
                    j96Var.a = Float.NaN;
                    j = jA;
                    z = true;
                } else {
                    j = jA;
                    z = false;
                }
            }
            if (z) {
                mt3 mt3Var3 = (mt3) oz5Var.n;
                if (mt3Var3 == null) {
                    mt3Var3 = new mt3(3);
                    oz5Var.n = mt3Var3;
                }
                mt3Var3.d(j);
            }
            return z;
        }
        return false;
    }

    @Override // com.aibrowser.runtime.ep4
    public final void J() {
        this.M.J();
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean L0() {
        return true;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        l76 l76VarD = this.A.a.d();
        long j = l76VarD.n;
        sm5.k(um5Var, new an(this.A.a.d().m.toString()));
        sm5.i(um5Var, new an(l76VarD.m.toString()));
        tm5 tm5Var = rm5.H;
        yz2[] yz2VarArr = sm5.a;
        yz2 yz2Var = yz2VarArr[20];
        zb6 zb6Var = new zb6(j);
        tm5Var.getClass();
        um5Var.a(tm5Var, zb6Var);
        zb6 zb6Var2 = this.A.a.d().o;
        tm5 tm5Var2 = rm5.I;
        yz2 yz2Var2 = yz2VarArr[21];
        tm5Var2.getClass();
        um5Var.a(tm5Var2, zb6Var2);
        om2 om2Var = new om2(((Boolean) ((hi4) this.A.a.f).getValue()).booleanValue(), ((Boolean) ((hi4) this.A.a.g).getValue()).booleanValue());
        tm5 tm5Var3 = rm5.M;
        yz2 yz2Var3 = yz2VarArr[27];
        tm5Var3.getClass();
        um5Var.a(tm5Var3, om2Var);
        boolean z = this.E;
        nm6 nm6Var = nm6.a;
        if (!z) {
            um5Var.a(rm5.j, nm6Var);
        }
        if (this.J) {
            um5Var.a(rm5.N, nm6Var);
        }
        final boolean z2 = this.E;
        tm5 tm5Var4 = rm5.Q;
        yz2 yz2Var4 = yz2VarArr[28];
        Boolean boolValueOf = Boolean.valueOf(z2);
        tm5Var4.getClass();
        um5Var.a(tm5Var4, boolValueOf);
        sm5.f(um5Var, lr0.B);
        sm5.j(um5Var, new pf(AutofillValue.forText(d98.c(l76VarD))));
        final byte b = 0;
        sm5.c(um5Var, new k82() { // from class: com.aibrowser.runtime.v76
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                byte b2 = b;
                boolean z3 = true;
                d86 d86Var = this;
                boolean z4 = z2;
                switch (b2) {
                    case 0:
                        pf pfVar = (pf) obj;
                        if (z4) {
                            AutofillValue autofillValue = pfVar.a;
                            g11 g11Var = null;
                            CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                            if (textValue != null) {
                                d86Var.A.g(textValue);
                            }
                            d86Var.V.setValue(Boolean.TRUE);
                            qp2.U(d86Var.S0(), null, null, new z76(d86Var, g11Var, (byte) 3), 3);
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    case 1:
                        an anVar = (an) obj;
                        if (z4) {
                            d86Var.A.g(anVar);
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    default:
                        an anVar2 = (an) obj;
                        if (z4) {
                            bg6.h(d86Var.A, anVar2, false, false, 28);
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                }
            }
        });
        int i = this.F.c;
        byte b2 = 8;
        byte b3 = 6;
        if (i == 6) {
            v01.a.getClass();
            sm5.h(um5Var, u01.c);
        } else if (i == 7 || i == 8) {
            v01.a.getClass();
            sm5.h(um5Var, u01.b);
        } else if (i == 4) {
            v01.a.getClass();
            sm5.h(um5Var, u01.d);
        }
        sm5.a(um5Var, new x76(this, b3));
        final byte b4 = 1;
        if (z2) {
            sm5.p(um5Var, new k82() { // from class: com.aibrowser.runtime.v76
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    byte b5 = b4;
                    boolean z3 = true;
                    d86 d86Var = this;
                    boolean z4 = z2;
                    switch (b5) {
                        case 0:
                            pf pfVar = (pf) obj;
                            if (z4) {
                                AutofillValue autofillValue = pfVar.a;
                                g11 g11Var = null;
                                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                                if (textValue != null) {
                                    d86Var.A.g(textValue);
                                }
                                d86Var.V.setValue(Boolean.TRUE);
                                qp2.U(d86Var.S0(), null, null, new z76(d86Var, g11Var, (byte) 3), 3);
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        case 1:
                            an anVar = (an) obj;
                            if (z4) {
                                d86Var.A.g(anVar);
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        default:
                            an anVar2 = (an) obj;
                            if (z4) {
                                bg6.h(d86Var.A, anVar2, false, false, 28);
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                    }
                }
            });
            final byte b5 = 2;
            um5Var.a(gm5.o, new q2(null, new k82() { // from class: com.aibrowser.runtime.v76
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    byte b6 = b5;
                    boolean z3 = true;
                    d86 d86Var = this;
                    boolean z4 = z2;
                    switch (b6) {
                        case 0:
                            pf pfVar = (pf) obj;
                            if (z4) {
                                AutofillValue autofillValue = pfVar.a;
                                g11 g11Var = null;
                                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                                if (textValue != null) {
                                    d86Var.A.g(textValue);
                                }
                                d86Var.V.setValue(Boolean.TRUE);
                                qp2.U(d86Var.S0(), null, null, new z76(d86Var, g11Var, (byte) 3), 3);
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        case 1:
                            an anVar = (an) obj;
                            if (z4) {
                                d86Var.A.g(anVar);
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        default:
                            an anVar2 = (an) obj;
                            if (z4) {
                                bg6.h(d86Var.A, anVar2, false, false, 28);
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                    }
                }
            }));
        }
        um5Var.a(gm5.j, new q2(null, new z50(this, (byte) 19)));
        int iA = this.F.a();
        sm5.d(um5Var, iA, new sk5(this, iA, (byte) 1));
        um5Var.a(gm5.b, new q2(null, new w76(this, b2)));
        um5Var.a(gm5.c, new q2(null, new w76(this, (byte) 9)));
        if (!zb6.d(j) && !this.J) {
            um5Var.a(gm5.q, new q2(null, new w76(this, (byte) 10)));
            if (this.E) {
                um5Var.a(gm5.r, new q2(null, new w76(this, b)));
            }
        }
        if (z2) {
            sm5.e(um5Var, new w76(this, b3));
        }
        if (this.E) {
            this.L.Q0(um5Var);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        fo2.z(this, new w76(this, (byte) 1));
        this.C.n = this.U;
        if (this.E) {
            e1(this.L);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        h1();
        this.C.n = null;
    }

    @Override // com.aibrowser.runtime.m53, com.aibrowser.runtime.dm3
    public final void b(long j) {
        this.O.B = j;
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        this.B.e.setValue(qz3Var);
        if (this.E) {
            this.L.d(qz3Var);
        }
    }

    public final void h1() {
        vx5 vx5Var = this.T;
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        this.T = null;
        hu3 hu3Var = this.K;
        if (hu3Var != null) {
            hu3Var.x();
        }
    }

    public final void i1() {
        bl1 bl1Var = this.N;
        if (bl1Var != null) {
            this.I.b(new cl1(bl1Var));
            this.N = null;
        }
    }

    @Override // com.aibrowser.runtime.m53
    public final void j0(o53 o53Var) {
        this.O.getClass();
    }

    public final boolean j1() {
        hv6 hv6Var;
        return this.L.F.j1().b() && (hv6Var = this.P) != null && ((hc3) hv6Var).a();
    }

    public final boolean k1(int i) {
        jt jtVar;
        if (i != 0 && i != 1 && (jtVar = this.G) != null) {
            boolean z = jtVar.a;
            z72 z72Var = jtVar.b;
            if (z) {
                z72Var.a();
            }
            return true;
        }
        if (i == 6) {
            ((k32) ((h32) t60.s(this, ay0.i))).g(1, true);
            return true;
        }
        if (i == 5) {
            ((k32) ((h32) t60.s(this, ay0.i))).g(2, true);
            return true;
        }
        if (i != 7) {
            return false;
        }
        ((mc1) l1()).a();
        return true;
    }

    @Override // com.aibrowser.runtime.s03
    public final boolean l(KeyEvent keyEvent) {
        bg6 bg6Var = this.A;
        ra6 ra6Var = this.C;
        l1();
        this.R.getClass();
        if (zb6.d(bg6Var.d().n) || !io8.a(keyEvent)) {
            return false;
        }
        bg6 bg6Var2 = ra6Var.a;
        if (!zb6.d(bg6Var2.d().n)) {
            yt0 yt0Var = bg6Var2.a;
            o oVar = bg6Var2.b;
            ((k76) yt0Var.c).a().y();
            k76 k76Var = (k76) yt0Var.c;
            int i = (int) (k76Var.p & 4294967295L);
            i68.c(k76Var, i, i);
            yt0Var.b(oVar, true, i86.k);
            yt0Var.i(true);
            yt0Var.h(((k76) yt0Var.c).n);
        }
        ra6Var.y(false);
        ra6Var.z(nc6.k);
        return true;
    }

    public final iw5 l1() {
        iw5 iw5Var = (iw5) t60.s(this, ay0.q);
        if (iw5Var != null) {
            return iw5Var;
        }
        lw.r("No software keyboard controller");
        return null;
    }

    public final void m1(boolean z) {
        if (!z) {
            Boolean bool = this.F.e;
            if (!(bool != null ? bool.booleanValue() : true)) {
                return;
            }
        }
        ms7.a(this);
        this.T = qp2.U(S0(), null, g31.n, new z76(this, null, (byte) 5), 1);
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        k63Var.b();
        if (((Boolean) this.V.getValue()).booleanValue()) {
            ed0 lw5Var = (ed0) t60.s(this, k00.a);
            long j = ((ps0) t60.s(this, k00.b)).a;
            long jC = rl3.c(1308617531);
            int i = ps0.h;
            if (!pl6.a(j, jC)) {
                lw5Var = new lw5(j);
            }
            zm1.u0(k63Var, lw5Var, 0L, 0L, 0.0f, null, 126);
        }
    }

    @Override // com.aibrowser.runtime.ep4
    public final void q0(to4 to4Var, uo4 uo4Var, long j) {
        this.M.q0(to4Var, uo4Var, j);
    }

    @Override // com.aibrowser.runtime.n32
    public final void r(l32 l32Var) {
        o53 o53VarB;
        ra6 ra6Var = this.C;
        rb6 rb6Var = ra6Var.b;
        pb6 pb6VarC = rb6Var.c();
        c15 c15VarD = c15.e;
        if (pb6VarC != null) {
            if (ra6Var.i) {
                l76 l76VarD = ra6Var.a.d();
                if (zb6.d(l76VarD.n)) {
                    c15VarD = ra6Var.a(pb6VarC, l76VarD);
                } else {
                    long j = l76VarD.n;
                    if (!zb6.d(j)) {
                        int i = (int) (j >> 32);
                        hs3 hs3Var = pb6VarC.b;
                        int iD = hs3Var.d(i);
                        int i2 = (int) (4294967295L & j);
                        int iD2 = hs3Var.d(i2);
                        if (iD == iD2) {
                            float fE = pb6VarC.e(i, true);
                            float fE2 = pb6VarC.e(i2, true);
                            c15VarD = new c15(Math.min(fE, fE2), hs3Var.f(iD), Math.max(fE, fE2), hs3Var.b(iD2));
                        } else {
                            c15VarD = pb6VarC.j(zb6.g(j), zb6.f(j)).d();
                        }
                    }
                }
                o53 o53VarE = rb6Var.e();
                if (o53VarE != null) {
                    if (!o53VarE.s()) {
                        o53VarE = null;
                    }
                    if (o53VarE != null && (o53VarB = rb6Var.b()) != null) {
                        o53 o53Var = o53VarB.s() ? o53VarB : null;
                        if (o53Var != null) {
                            c15VarD = c15VarD.k(o53Var.g(o53VarE, false).f());
                        }
                    }
                }
            } else {
                c15VarD = pm8.p;
            }
        }
        l32Var.c(c15VarD);
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        fo2.z(this, new w76(this, (byte) 1));
    }
}
