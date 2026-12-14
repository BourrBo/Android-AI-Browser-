package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vx {
    public final zz4 a;
    public final yi2 b;
    public final ux c;

    public vx(zz4 zz4Var, yi2 yi2Var, ux uxVar) {
        this.a = zz4Var;
        this.b = yi2Var;
        this.c = uxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vx)) {
            return false;
        }
        vx vxVar = (vx) obj;
        if (this.a != vxVar.a) {
            return false;
        }
        ux uxVar = vxVar.c;
        ux uxVar2 = this.c;
        return qp2.o(uxVar2, uxVar) && uxVar2.a(this.b, vxVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ux uxVar = this.c;
        return uxVar.b(this.b) + ((uxVar.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "Input(imageLoader=" + this.a + ", request=" + this.b + ", modelEqualityDelegate=" + this.c + ")";
    }
}
