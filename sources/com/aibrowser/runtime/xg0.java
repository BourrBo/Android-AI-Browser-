package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xg0 extends mi8 {
    public int[] a;

    @Override // com.aibrowser.runtime.mi8
    public final int a(int i) {
        int[] iArr = this.a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return 0;
    }

    public final String toString() {
        return xg0.class.getName() + "[fds=" + Arrays.toString(this.a) + "]";
    }
}
