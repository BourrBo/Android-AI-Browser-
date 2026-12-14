package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p16 extends lq5 implements vy5 {
    @Override // com.aibrowser.runtime.vy5
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.r;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.s + ((long) ((int) ((n() + ((long) this.u)) - this.s)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void u(int i) {
        synchronized (this) {
            Object[] objArr = this.r;
            objArr.getClass();
            B(Integer.valueOf(((Number) objArr[((int) ((this.s + ((long) ((int) ((n() + ((long) this.u)) - this.s)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
