package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tt1 extends so4 {
    public final sn5 l;
    public final o36 m;

    public tt1(final int i, final String str) {
        super(str, null, i);
        this.l = sn5.b;
        this.m = new o36(new z72() { // from class: com.aibrowser.runtime.st1
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                int i2 = i;
                nn5[] nn5VarArr = new nn5[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    nn5VarArr[i3] = hq2.l(str + '.' + this.e[i3], s06.e, new nn5[0]);
                }
                return nn5VarArr;
            }
        });
    }

    @Override // com.aibrowser.runtime.so4
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof nn5)) {
            return false;
        }
        nn5 nn5Var = (nn5) obj;
        return nn5Var.h() == sn5.b && this.a.equals(nn5Var.a()) && qp2.o(he.m(this), he.m(nn5Var));
    }

    @Override // com.aibrowser.runtime.so4, com.aibrowser.runtime.nn5
    public final et2 h() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.so4
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        Iterator it = du7.a(this).iterator();
        int iHashCode2 = 1;
        while (true) {
            qn5 qn5Var = (qn5) it;
            if (!qn5Var.hasNext()) {
                return (iHashCode * 31) + iHashCode2;
            }
            int i = iHashCode2 * 31;
            String str = (String) qn5Var.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
    }

    @Override // com.aibrowser.runtime.so4, com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        return ((nn5[]) this.m.getValue())[i];
    }

    @Override // com.aibrowser.runtime.so4
    public final String toString() {
        return is0.L0(du7.a(this), ", ", this.a.concat("("), ")", null, 56);
    }
}
