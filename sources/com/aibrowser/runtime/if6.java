package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class if6 implements am3 {
    public final x02 a;
    public final float b;

    public if6(x02 x02Var, float f) {
        this.a = x02Var;
        this.b = f;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        int size = list.size();
        int iW = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iW += ((vl3) list.get(i2)).w(i);
        }
        return iW;
    }

    @Override // com.aibrowser.runtime.am3
    public final int c(jp2 jp2Var, List list, int i) {
        int size = list.size();
        int iQ = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iQ += ((vl3) list.get(i2)).q(i);
        }
        return iQ;
    }

    @Override // com.aibrowser.runtime.am3
    public final int d(jp2 jp2Var, List list, int i) {
        Integer numValueOf;
        int iB0 = jp2Var.B0(this.b);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((vl3) list.get(0)).b(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((vl3) list.get(i2)).b(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iB0, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        Integer numValueOf;
        int iB0 = jp2Var.B0(this.b);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((vl3) list.get(0)).V(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((vl3) list.get(i2)).V(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iB0, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(final cm3 cm3Var, List list, final long j) {
        int iH;
        int size = list.size();
        final int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            vl3 vl3Var = (vl3) list.get(i2);
            if (qp2.o(ds3.P(vl3Var), "navigationIcon")) {
                final um4 um4VarF = vl3Var.F(tz0.a(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                int i3 = 0;
                while (i3 < size2) {
                    vl3 vl3Var2 = (vl3) list.get(i3);
                    if (qp2.o(ds3.P(vl3Var2), "actionIcons")) {
                        final um4 um4VarF2 = vl3Var2.F(tz0.a(j, 0, 0, 0, 0, 14));
                        if (tz0.h(j) == Integer.MAX_VALUE) {
                            iH = tz0.h(j);
                        } else {
                            iH = (tz0.h(j) - um4VarF.k) - um4VarF2.k;
                            if (iH < 0) {
                                iH = 0;
                            }
                        }
                        int i4 = iH;
                        int size3 = list.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            vl3 vl3Var3 = (vl3) list.get(i5);
                            if (qp2.o(ds3.P(vl3Var3), "title")) {
                                final um4 um4VarF3 = vl3Var3.F(tz0.a(j, 0, i4, 0, 0, 12));
                                fg2 fg2Var = fb.b;
                                int iW = um4VarF3.W(fg2Var) != Integer.MIN_VALUE ? um4VarF3.W(fg2Var) : 0;
                                float fA = this.a.a();
                                int iU = Float.isNaN(fA) ? 0 : rl3.U(fA);
                                final int iMax = Math.max(cm3Var.B0(this.b), um4VarF3.l);
                                if (tz0.g(j) == Integer.MAX_VALUE) {
                                    i = iMax;
                                } else {
                                    int i6 = iU + iMax;
                                    if (i6 >= 0) {
                                        i = i6;
                                    }
                                }
                                final int i7 = iW;
                                return cm3Var.Z(tz0.h(j), i, mq1.k, new k82(i, um4VarF3, um4VarF2, j, cm3Var, this, i7, iMax) { // from class: com.aibrowser.runtime.hf6
                                    public final /* synthetic */ int l;
                                    public final /* synthetic */ um4 m;
                                    public final /* synthetic */ um4 n;
                                    public final /* synthetic */ long o;
                                    public final /* synthetic */ cm3 p;

                                    @Override // com.aibrowser.runtime.k82
                                    public final Object A(Object obj) {
                                        int iH2;
                                        tm4 tm4Var = (tm4) obj;
                                        um4 um4Var = this.k;
                                        int i8 = um4Var.l;
                                        int i9 = this.l;
                                        tm4.i(tm4Var, um4Var, 0, (i9 - i8) / 2);
                                        int iMax2 = Math.max(this.p.B0(xo.c), um4Var.k);
                                        um4 um4Var2 = this.n;
                                        int i10 = um4Var2.k;
                                        um4 um4Var3 = this.m;
                                        int i11 = um4Var3.k;
                                        long j2 = this.o;
                                        int iRound = Math.round((1.0f - 1.0f) * ((tz0.h(j2) - i11) / 2.0f));
                                        if (iRound >= iMax2) {
                                            if (um4Var3.k + iRound > tz0.h(j2) - i10) {
                                                iH2 = (tz0.h(j2) - i10) - (um4Var3.k + iRound);
                                            }
                                            tm4.i(tm4Var, um4Var3, iRound, (i9 - um4Var3.l) / 2);
                                            tm4.i(tm4Var, um4Var2, tz0.h(j2) - um4Var2.k, (i9 - um4Var2.l) / 2);
                                            return nm6.a;
                                        }
                                        iH2 = iMax2 - iRound;
                                        iRound += iH2;
                                        tm4.i(tm4Var, um4Var3, iRound, (i9 - um4Var3.l) / 2);
                                        tm4.i(tm4Var, um4Var2, tz0.h(j2) - um4Var2.k, (i9 - um4Var2.l) / 2);
                                        return nm6.a;
                                    }
                                });
                            }
                            i5++;
                            this = this;
                        }
                        bg3.b("Collection contains no element matching the predicate.");
                        bv1.t();
                        return null;
                    }
                    i3++;
                    this = this;
                }
                bg3.b("Collection contains no element matching the predicate.");
                bv1.t();
                return null;
            }
        }
        bg3.b("Collection contains no element matching the predicate.");
        bv1.t();
        return null;
    }
}
