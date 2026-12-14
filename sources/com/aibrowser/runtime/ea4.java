package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea4 extends ca4 {
    public static final ea4 l = new ea4();
    public final w94 k = new w94(new float[]{0.0f, 0.0f, 0.0f}, this);

    @Override // com.aibrowser.runtime.x94
    public final float[] d() {
        return new float[]{0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f};
    }

    @Override // com.aibrowser.runtime.x94
    public final w94 e() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.x94
    public final String f() {
        return ci0.j1.k;
    }

    @Override // com.aibrowser.runtime.x94
    public final int g() {
        return 3;
    }

    @Override // com.aibrowser.runtime.x94
    public final float[] h(float[] fArr) {
        return fArr.length == 3 ? fArr : this.k.a();
    }

    @Override // com.aibrowser.runtime.x94
    public final Bitmap i(Bitmap bitmap) {
        if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
            Log.e("PdfBox-Android", "Raster in PDDeviceRGB was ALPHA_8");
        }
        return bitmap;
    }
}
