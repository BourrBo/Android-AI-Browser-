package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rb4 extends x94 {
    public final ColorSpace k;

    public rb4(ColorSpace colorSpace) {
        this.k = colorSpace;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        throw new UnsupportedOperationException("JPX color spaces don't have COS objects");
    }

    @Override // com.aibrowser.runtime.x94
    public final float[] d() {
        ColorSpace colorSpace = this.k;
        int componentCount = colorSpace.getComponentCount();
        float[] fArr = new float[componentCount * 2];
        for (int i = 0; i < componentCount; i++) {
            int i2 = i * 2;
            fArr[i2] = colorSpace.getMinValue(i);
            fArr[i2 + 1] = colorSpace.getMaxValue(i);
        }
        return fArr;
    }

    @Override // com.aibrowser.runtime.x94
    public final String f() {
        return "JPX";
    }

    @Override // com.aibrowser.runtime.x94
    public final int g() {
        return this.k.getComponentCount();
    }

    @Override // com.aibrowser.runtime.x94
    public final float[] h(float[] fArr) {
        throw new UnsupportedOperationException("JPX color spaces don't support drawing");
    }

    @Override // com.aibrowser.runtime.x94
    public final Bitmap i(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.RGB_565, false, this.k);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }
}
