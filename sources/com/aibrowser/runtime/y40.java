package com.aibrowser.runtime;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y40 implements yx1 {
    public final Bitmap a;

    public y40(Bitmap bitmap) {
        this.a = bitmap;
    }

    @Override // com.aibrowser.runtime.yx1
    public final Object a(ss1 ss1Var) {
        return new pi2(new z40(this.a), false, j51.l);
    }
}
