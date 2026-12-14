package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ml6 extends dt4 {
    public int[] a;
    public int b;

    @Override // com.aibrowser.runtime.dt4
    public final Object a() {
        return new ll6(Arrays.copyOf(this.a, this.b));
    }

    @Override // com.aibrowser.runtime.dt4
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // com.aibrowser.runtime.dt4
    public final int d() {
        return this.b;
    }
}
