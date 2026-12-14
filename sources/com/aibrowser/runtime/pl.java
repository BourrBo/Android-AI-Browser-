package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pl implements am3 {
    public final xl a;
    public um4[] b;
    public um4[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final ol h = new ol(this, (byte) 1);
    public final ol i = new ol(this, (byte) 0);

    public pl(xl xlVar) {
        this.a = xlVar;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((vl3) list.get(0)).w(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((vl3) list.get(i2)).w(i));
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
    public final int c(jp2 jp2Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((vl3) list.get(0)).q(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((vl3) list.get(i2)).q(i));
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
        gh4 gh4Var;
        int size = list.size();
        um4[] um4VarArr = new um4[size];
        int size2 = list.size();
        long j2 = 0;
        for (int i = 0; i < size2; i++) {
            vl3 vl3Var = (vl3) list.get(i);
            Object objJ = vl3Var.J();
            sl slVar = objJ instanceof sl ? (sl) objJ : null;
            if (slVar != null && ((Boolean) slVar.k.getValue()).booleanValue()) {
                um4 um4VarF = vl3Var.F(j);
                long j3 = (((long) um4VarF.l) & 4294967295L) | (((long) um4VarF.k) << 32);
                um4VarArr[i] = um4VarF;
                j2 = j3;
            }
        }
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            vl3 vl3Var2 = (vl3) list.get(i2);
            if (um4VarArr[i2] == null) {
                um4VarArr[i2] = vl3Var2.F(j);
            }
        }
        if (cm3Var.i0()) {
            gh4Var = new gh4(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)));
        } else {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                um4 um4Var = um4VarArr[i5];
                if (um4Var != null) {
                    Object objJ2 = ((vl3) list.get(i5)).J();
                    sl slVar2 = objJ2 instanceof sl ? (sl) objJ2 : null;
                    if (slVar2 == null || !((Boolean) slVar2.l.getValue()).booleanValue()) {
                        int i6 = um4Var.k;
                        if (i6 > i3) {
                            i3 = i6;
                        }
                        int i7 = um4Var.l;
                        if (i7 > i4) {
                            i4 = i7;
                        }
                    }
                }
            }
            gh4Var = new gh4(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        int iIntValue = ((Number) gh4Var.k).intValue();
        int iIntValue2 = ((Number) gh4Var.l).intValue();
        boolean zI0 = cm3Var.i0();
        mq1 mq1Var = mq1.k;
        if (zI0) {
            this.b = um4VarArr;
            this.d = iIntValue;
            this.f = iIntValue2;
            return cm3Var.Z(iIntValue, iIntValue2, mq1Var, this.h);
        }
        this.a.c.setValue(new eo2((((long) iIntValue) << 32) | (((long) iIntValue2) & 4294967295L)));
        this.c = um4VarArr;
        this.e = iIntValue;
        this.g = iIntValue2;
        return cm3Var.Z(iIntValue, iIntValue2, mq1Var, this.i);
    }
}
