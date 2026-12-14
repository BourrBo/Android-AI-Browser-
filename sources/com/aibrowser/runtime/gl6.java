package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gl6 extends dt4 {
    public byte[] a;
    public int b;

    @Override // com.aibrowser.runtime.dt4
    public final Object a() {
        return new fl6(Arrays.copyOf(this.a, this.b));
    }

    @Override // com.aibrowser.runtime.dt4
    public final void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // com.aibrowser.runtime.dt4
    public final int d() {
        return this.b;
    }
}
