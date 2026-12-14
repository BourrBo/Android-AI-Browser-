package com.aibrowser.runtime;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fm2 {
    public volatile Bitmap a;
    public final int b;
    public final int c;

    public fm2(Bitmap bitmap) {
        ip2.i(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
    }
}
