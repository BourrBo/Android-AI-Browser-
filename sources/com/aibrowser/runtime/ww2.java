package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ww2 implements Comparable {
    public final int k;
    public final int l;
    public final int m;

    static {
        new ww2(uo3.g.a);
        new ww2(uo3.h.a);
    }

    public ww2(int i, int i2, int i3) {
        this.k = i;
        this.l = i2;
        this.m = i3;
        if (i < 0) {
            lw.n("Major version should be not less than 0");
            throw null;
        }
        if (i2 < 0) {
            lw.n("Minor version should be not less than 0");
            throw null;
        }
        if (i3 >= 0) {
            return;
        }
        lw.n("Patch version should be not less than 0");
        throw null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ww2 ww2Var) {
        ww2Var.getClass();
        int iA = qp2.A(this.k, ww2Var.k);
        if (iA != 0) {
            return iA;
        }
        int iA2 = qp2.A(this.l, ww2Var.l);
        return iA2 != 0 ? iA2 : qp2.A(this.m, ww2Var.m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ww2.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ww2 ww2Var = (ww2) obj;
        return this.k == ww2Var.k && this.l == ww2Var.l && this.m == ww2Var.m;
    }

    public final int hashCode() {
        return (((this.k * 31) + this.l) * 31) + this.m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.k);
        sb.append('.');
        sb.append(this.l);
        sb.append('.');
        sb.append(this.m);
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ww2(int[] iArr) {
        this(iArr[0], iArr[1], iArr[2]);
        iArr.getClass();
    }
}
