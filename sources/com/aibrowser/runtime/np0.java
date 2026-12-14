package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class np0 implements am3 {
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
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        Integer numValueOf;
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
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        Object obj;
        Object obj2;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (qp2.o(ds3.P((vl3) obj), "leadingIcon")) {
                break;
            }
            i++;
        }
        vl3 vl3Var = (vl3) obj;
        final um4 um4VarF = vl3Var != null ? vl3Var.F(tz0.a(j, 0, 0, 0, 0, 10)) : null;
        int i2 = um4VarF != null ? um4VarF.k : 0;
        final int i3 = um4VarF != null ? um4VarF.l : 0;
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (qp2.o(ds3.P((vl3) obj2), "trailingIcon")) {
                break;
            }
            i4++;
        }
        vl3 vl3Var2 = (vl3) obj2;
        final um4 um4VarF2 = vl3Var2 != null ? vl3Var2.F(tz0.a(j, 0, 0, 0, 0, 10)) : null;
        int i5 = um4VarF2 != null ? um4VarF2.k : 0;
        final int i6 = um4VarF2 != null ? um4VarF2.l : 0;
        int size3 = list.size();
        int i7 = 0;
        while (i7 < size3) {
            vl3 vl3Var3 = (vl3) list.get(i7);
            if (qp2.o(ds3.P(vl3Var3), "label")) {
                final um4 um4VarF3 = vl3Var3.F(uz0.j(j, -(i2 + i5), 0, 2));
                int i8 = um4VarF3.k + i2 + i5;
                final int iMax = Math.max(i3, Math.max(um4VarF3.l, i6));
                final int i9 = i2;
                return cm3Var.Z(i8, iMax, mq1.k, new k82() { // from class: com.aibrowser.runtime.mp0
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj3) {
                        tm4 tm4Var = (tm4) obj3;
                        um4 um4Var = um4VarF;
                        int i10 = iMax;
                        if (um4Var != null) {
                            tm4.i(tm4Var, um4Var, 0, Math.round(((i10 - i3) / 2.0f) * 1.0f));
                        }
                        um4 um4Var2 = um4VarF3;
                        int i11 = i9;
                        tm4.i(tm4Var, um4Var2, i11, 0);
                        um4 um4Var3 = um4VarF2;
                        if (um4Var3 != null) {
                            tm4.i(tm4Var, um4Var3, i11 + um4Var2.k, Math.round(((i10 - i6) / 2.0f) * 1.0f));
                        }
                        return nm6.a;
                    }
                });
            }
            i7++;
            um4VarF = um4VarF;
            i2 = i2;
        }
        bg3.b("Collection contains no element matching the predicate.");
        lw.m();
        return null;
    }
}
