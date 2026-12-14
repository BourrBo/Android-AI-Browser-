package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import com.gemalto.jp2.JP2Decoder;
import com.gemalto.jp2.JP2Encoder;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qq2 extends bz1 {
    public static Bitmap e(InputStream inputStream, p91 p91Var) throws fp3 {
        try {
            Class.forName("com.gemalto.jp2.JP2Decoder");
            Bitmap bitmapDecode = new JP2Decoder(inputStream).decode();
            vh0 vh0Var = p91Var.a;
            if (!vh0Var.g0(ci0.t2, null, false)) {
                vh0Var.w0(ci0.X0);
            }
            vh0Var.y0(ci0.m5, bitmapDecode.getWidth());
            vh0Var.y0(ci0.g2, bitmapDecode.getHeight());
            if (!vh0Var.k.containsKey(ci0.H0)) {
                p91Var.b = new rb4(bitmapDecode.getColorSpace());
            }
            return bitmapDecode;
        } catch (ClassNotFoundException unused) {
            throw new fp3("Cannot read JPX image: JP2Android is not installed.");
        }
    }

    @Override // com.aibrowser.runtime.bz1
    public final p91 a(InputStream inputStream, OutputStream outputStream, vh0 vh0Var, int i) {
        return b(inputStream, outputStream, vh0Var, i, o91.b);
    }

    @Override // com.aibrowser.runtime.bz1
    public final p91 b(InputStream inputStream, OutputStream outputStream, vh0 vh0Var, int i, o91 o91Var) throws IOException {
        vh0 vh0Var2 = new vh0();
        p91 p91Var = new p91(vh0Var2);
        vh0Var2.f0(vh0Var);
        Bitmap bitmapE = e(inputStream, p91Var);
        int height = bitmapE.getHeight() * bitmapE.getWidth();
        int[] iArr = new int[height];
        bitmapE.getPixels(iArr, 0, bitmapE.getWidth(), 0, 0, bitmapE.getWidth(), bitmapE.getHeight());
        byte[] bArr = new byte[3072];
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3++) {
            if (i2 + 3 >= 3072) {
                outputStream.write(bArr, 0, i2);
                i2 = 0;
            }
            int i4 = iArr[i3];
            bArr[i2] = (byte) Color.red(i4);
            bArr[i2 + 1] = (byte) Color.green(i4);
            bArr[i2 + 2] = (byte) Color.blue(i4);
            i2 += 3;
        }
        outputStream.write(bArr, 0, i2);
        return p91Var;
    }

    @Override // com.aibrowser.runtime.bz1
    public final void c(ry4 ry4Var, OutputStream outputStream, tm6 tm6Var) throws IOException {
        wk8.c(new ByteArrayInputStream(new JP2Encoder(BitmapFactory.decodeStream(ry4Var)).encode()), outputStream);
        outputStream.flush();
    }
}
