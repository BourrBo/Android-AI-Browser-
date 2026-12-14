package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dk2 implements ry6, s11 {
    public Integer a;
    public Integer b;

    public dk2(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    @Override // com.aibrowser.runtime.s11
    public final Object a() {
        return new dk2(this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dk2)) {
            return false;
        }
        dk2 dk2Var = (dk2) obj;
        return qp2.o(this.a, dk2Var.a) && qp2.o(this.b, dk2Var.b);
    }

    @Override // com.aibrowser.runtime.ry6
    public final void h(Integer num) {
        this.b = num;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // com.aibrowser.runtime.ry6
    public final Integer m() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Object obj = this.a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append('-');
        Integer num = this.b;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.ry6
    public final void w(Integer num) {
        this.a = num;
    }

    @Override // com.aibrowser.runtime.ry6
    public final Integer z() {
        return this.b;
    }
}
