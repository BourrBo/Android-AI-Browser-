package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tn0 extends dt4 {
    public char[] a;
    public int b;

    @Override // com.aibrowser.runtime.dt4
    public final Object a() {
        return Arrays.copyOf(this.a, this.b);
    }

    @Override // com.aibrowser.runtime.dt4
    public final void b(int i) {
        char[] cArr = this.a;
        if (cArr.length < i) {
            int length = cArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(cArr, i);
        }
    }

    @Override // com.aibrowser.runtime.dt4
    public final int d() {
        return this.b;
    }
}
