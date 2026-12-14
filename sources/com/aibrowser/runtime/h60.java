package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h60 {
    public xf a = null;
    public uc b = null;
    public rl0 c = null;
    public gh d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        return qp2.o(this.a, h60Var.a) && qp2.o(this.b, h60Var.b) && qp2.o(this.c, h60Var.c) && qp2.o(this.d, h60Var.d);
    }

    public final gh g() {
        gh ghVar = this.d;
        if (ghVar != null) {
            return ghVar;
        }
        gh ghVarA = ih.a();
        this.d = ghVarA;
        return ghVarA;
    }

    public final int hashCode() {
        xf xfVar = this.a;
        int iHashCode = (xfVar == null ? 0 : xfVar.hashCode()) * 31;
        uc ucVar = this.b;
        int iHashCode2 = (iHashCode + (ucVar == null ? 0 : ucVar.hashCode())) * 31;
        rl0 rl0Var = this.c;
        int iHashCode3 = (iHashCode2 + (rl0Var == null ? 0 : rl0Var.hashCode())) * 31;
        gh ghVar = this.d;
        return iHashCode3 + (ghVar != null ? ghVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ")";
    }
}
