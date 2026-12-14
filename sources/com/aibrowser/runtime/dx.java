package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dx extends s0 {
    public int m = -1;
    public final /* synthetic */ ex n;

    public dx(ex exVar) {
        this.n = exVar;
    }

    @Override // com.aibrowser.runtime.s0
    public final void a() {
        int i;
        Object[] objArr;
        do {
            i = this.m + 1;
            this.m = i;
            objArr = this.n.k;
            if (i >= objArr.length) {
                break;
            }
        } while (objArr[i] == null);
        if (i >= objArr.length) {
            this.k = (byte) 2;
            return;
        }
        Object obj = objArr[i];
        obj.getClass();
        this.l = obj;
        this.k = (byte) 1;
    }
}
