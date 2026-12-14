package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mh6 extends kh6 {
    public final /* synthetic */ byte n;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.n) {
            case 0:
                int i = this.m;
                this.m = i + 2;
                return this.k[i];
            default:
                int i2 = this.m;
                this.m = i2 + 2;
                return this.k[i2 + 1];
        }
    }
}
