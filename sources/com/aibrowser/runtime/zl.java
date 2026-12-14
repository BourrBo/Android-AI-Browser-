package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zl implements am3 {
    public final im a;
    public boolean b;

    public zl(im imVar) {
        this.a = imVar;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iW = ((vl3) list.get(0)).w(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iW2 = ((vl3) list.get(i2)).w(i);
                if (iW2 > iW) {
                    iW = iW2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iW;
    }

    @Override // com.aibrowser.runtime.am3
    public final int c(jp2 jp2Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iQ = ((vl3) list.get(0)).q(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iQ2 = ((vl3) list.get(i2)).q(i);
                if (iQ2 > iQ) {
                    iQ = iQ2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iQ;
    }

    @Override // com.aibrowser.runtime.am3
    public final int d(jp2 jp2Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iB = ((vl3) list.get(0)).b(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iB2 = ((vl3) list.get(i2)).b(i);
                if (iB2 > iB) {
                    iB = iB2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iB;
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iV = ((vl3) list.get(0)).V(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iV2 = ((vl3) list.get(i2)).V(i);
                if (iV2 > iV) {
                    iV = iV2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iV;
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        hi4 hi4Var = this.a.a;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            um4 um4VarF = ((vl3) list.get(i)).F(j);
            iMax = Math.max(iMax, um4VarF.k);
            iMax2 = Math.max(iMax2, um4VarF.l);
            arrayList.add(um4VarF);
        }
        if (cm3Var.i0()) {
            this.b = true;
            hi4Var.setValue(new eo2((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.b) {
            hi4Var.setValue(new eo2((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return cm3Var.Z(iMax, iMax2, mq1.k, new yl(arrayList, (byte) 0));
    }
}
