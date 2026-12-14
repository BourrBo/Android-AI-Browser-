package com.aibrowser.runtime;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yw6 implements xw6 {
    public final xc1 b;

    public yw6() {
        this.b = Build.VERSION.SDK_INT >= 34 ? yc1.k : pc2.p;
        qp2.p(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
