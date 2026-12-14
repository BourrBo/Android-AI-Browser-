package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jz5 implements ImageDecoder.OnHeaderDecodedListener {
    public final /* synthetic */ x40 a;
    public final /* synthetic */ i15 b;

    public jz5(x40 x40Var, i15 i15Var) {
        this.a = x40Var;
        this.b = i15Var;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size = imageInfo.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        final x40 x40Var = this.a;
        a74 a74Var = x40Var.b;
        jt5 jt5Var = a74Var.b;
        dd5 dd5Var = a74Var.c;
        k3 k3Var = aj2.b;
        long jA = bf8.a(width, height, jt5Var, dd5Var, (jt5) ji8.b(a74Var, k3Var));
        int i = (int) (jA >> 32);
        int i2 = (int) (jA & 4294967295L);
        if (width > 0 && height > 0 && (width != i || height != i2)) {
            double dB = bf8.b(width, height, i, i2, a74Var.c, (jt5) ji8.b(a74Var, k3Var));
            boolean z = dB < 1.0d;
            this.b.k = z;
            if (z || a74Var.d == rr4.k) {
                imageDecoder.setTargetSize(rl3.T(((double) width) * dB), rl3.T(dB * ((double) height)));
            }
        }
        imageDecoder.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener() { // from class: com.aibrowser.runtime.gz5
            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return ((Boolean) ji8.b(x40Var.b, bj2.f)).booleanValue();
            }
        });
        imageDecoder.setAllocator(bj2.a(a74Var) == Bitmap.Config.HARDWARE ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!((Boolean) ji8.b(a74Var, bj2.h)).booleanValue() ? 1 : 0);
        k3 k3Var2 = bj2.c;
        if (((ColorSpace) ji8.b(a74Var, k3Var2)) != null) {
            imageDecoder.setTargetColorSpace((ColorSpace) ji8.b(a74Var, k3Var2));
        }
        imageDecoder.setUnpremultipliedRequired(!((Boolean) ji8.b(a74Var, bj2.d)).booleanValue());
    }
}
