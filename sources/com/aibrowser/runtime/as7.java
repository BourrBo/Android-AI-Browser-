package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class as7 {
    public static final zz2[] a = new zz2[0];

    /* JADX WARN: Code duplicated, block: B:15:0x006b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072 A[RETURN] */
    public static Bitmap a(InputStream inputStream, int i, int i2, int i3) throws IOException {
        byte[] bArr;
        Bitmap bitmapCreateBitmap;
        byte[] bArrE = wk8.e(inputStream);
        int length = (bArrE.length / i2) / i;
        if (i2 != 1) {
            if (i2 == 3) {
                int i4 = i * length;
                bArr = new byte[i4 * 4];
                for (int i5 = i4 - 1; i5 >= 0; i5--) {
                    int i6 = i5 * 4;
                    int i7 = i5 * 3;
                    bArr[i6 + 3] = -1;
                    bArr[i6] = bArrE[i7];
                    bArr[i6 + 1] = bArrE[i7 + 1];
                    bArr[i6 + 2] = bArrE[i7 + 2];
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(i, length, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArrE));
            if (i3 > 1) {
                return Bitmap.createScaledBitmap(bitmapCreateBitmap, i / i3, length / i3, true);
            }
            return bitmapCreateBitmap;
        }
        int i8 = i * length;
        bArr = new byte[i8 * 4];
        for (int i9 = i8 - 1; i9 >= 0; i9--) {
            int i10 = i9 * 4;
            bArr[i10 + 3] = bArrE[i9];
            bArr[i10] = bArrE[i9];
            bArr[i10 + 1] = bArrE[i9];
            bArr[i10 + 2] = bArrE[i9];
        }
        bArrE = bArr;
        bitmapCreateBitmap = Bitmap.createBitmap(i, length, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArrE));
        if (i3 > 1) {
            return Bitmap.createScaledBitmap(bitmapCreateBitmap, i / i3, length / i3, true);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap b(nb4 nb4Var, Rect rect, int i, int i2, int i3) throws Throwable {
        InputStream inputStreamD;
        int iB;
        int i4;
        int i5;
        int iHeight;
        int i6;
        x94 x94VarW = nb4Var.w();
        float[] fArrD = d(nb4Var);
        int iWidth = i2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, i3, Bitmap.Config.ALPHA_8);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCreateBitmap.getRowBytes() * i3);
        bitmapCreateBitmap.copyPixelsToBuffer(byteBufferAllocate);
        o91 o91Var = new o91();
        try {
            inputStreamD = nb4Var.D(o91Var);
            try {
                int i7 = 0;
                if (o91Var.a) {
                    iHeight = i3;
                    iB = iWidth;
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                } else {
                    iB = nb4Var.b();
                    int i8 = rect.left;
                    int i9 = rect.top;
                    i4 = i8;
                    iWidth = rect.width();
                    i5 = i9;
                    iHeight = rect.height();
                    i6 = i;
                }
                byte[] bArrArray = byteBufferAllocate.array();
                boolean z = i6 == 1;
                int i10 = (iB + 7) / 8;
                byte b = fArrD[0] < fArrD[1] ? (byte) 0 : (byte) -1;
                int i11 = iWidth + i4;
                byte[] bArr = new byte[i10];
                int i12 = 0;
                while (i7 < i5 + iHeight) {
                    int i13 = iHeight;
                    int i14 = i4;
                    int iD = (int) wk8.d(inputStreamD, bArr);
                    if (i7 >= i5 && i7 % i6 == 0) {
                        int i15 = i14 / 8;
                        int i16 = i14;
                        while (i15 < i10 && i15 < iD) {
                            int i17 = i16 & 7;
                            int i18 = (bArr[i15] ^ b) << (i17 + 24);
                            int i19 = i6;
                            byte b2 = b;
                            for (int iMin = Math.min(8 - i17, i11 - i16); iMin > 0; iMin--) {
                                if (z || i16 % i19 == 0) {
                                    if (i18 < 0) {
                                        bArrArray[i12] = -1;
                                    }
                                    i12++;
                                }
                                i18 <<= 1;
                                i16++;
                            }
                            i15++;
                            b = b2;
                            i6 = i19;
                        }
                    }
                    int i20 = i6;
                    byte b3 = b;
                    if (iD != i10) {
                        Log.w("PdfBox-Android", "premature EOF, image will be incomplete");
                        break;
                    }
                    i7++;
                    iHeight = i13;
                    i4 = i14;
                    b = b3;
                    i6 = i20;
                }
                byteBufferAllocate.rewind();
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocate);
                Bitmap bitmapI = x94VarW.i(bitmapCreateBitmap);
                inputStreamD.close();
                return bitmapI;
            } catch (Throwable th) {
                th = th;
                if (inputStreamD != null) {
                    inputStreamD.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamD = null;
        }
    }

    public static Bitmap c(nb4 nb4Var, Rect rect, int i, int i2, int i3) {
        int i4;
        int iWidth;
        int iHeight;
        int i5;
        int i6;
        int i7;
        o91 o91Var = new o91();
        InputStream inputStreamD = nb4Var.D(o91Var);
        try {
            if (o91Var.a) {
                i5 = 0;
                i4 = 0;
                i6 = i2;
                iWidth = i6;
                iHeight = i3;
                i7 = 1;
            } else {
                int iB = nb4Var.b();
                int i8 = rect.left;
                i4 = rect.top;
                iWidth = rect.width();
                iHeight = rect.height();
                i5 = i8;
                i6 = iB;
                i7 = i;
            }
            int iG = nb4Var.w().g();
            if (i5 == 0 && i4 == 0 && iWidth == i2 && iHeight == i3) {
                return a(inputStreamD, i6, iG, i7);
            }
            Bitmap bitmapA = a(inputStreamD, i6, iG, i7);
            if (i7 > 1) {
                i5 /= i7;
                i4 /= i7;
            }
            return Bitmap.createBitmap(bitmapA, i5, i4, i2, i3);
        } finally {
            wk8.b(inputStreamD);
        }
    }

    public static float[] d(nb4 nb4Var) {
        float[] fArrN0;
        rh0 rh0VarX = nb4Var.X();
        if (rh0VarX != null) {
            ArrayList arrayList = rh0VarX.k;
            if (arrayList.size() != nb4Var.w().g() * 2) {
                if (nb4Var.m() && arrayList.size() >= 2 && (rh0VarX.g0(0) instanceof ei0) && (rh0VarX.g0(1) instanceof ei0)) {
                    float fF0 = ((ei0) rh0VarX.g0(0)).f0();
                    float fF1 = ((ei0) rh0VarX.g0(1)).f0();
                    if (fF0 >= 0.0f && fF0 <= 1.0f && fF1 >= 0.0f && fF1 <= 1.0f) {
                        Log.w("PdfBox-Android", "decode array " + rh0VarX + " not compatible with color space, using the first two entries");
                        return new float[]{fF0, fF1};
                    }
                }
                Log.e("PdfBox-Android", "decode array " + rh0VarX + " not compatible with color space, using default");
                fArrN0 = null;
            } else {
                fArrN0 = rh0VarX.n0();
            }
        } else {
            fArrN0 = null;
        }
        if (fArrN0 != null) {
            return fArrN0;
        }
        x94 x94VarW = nb4Var.w();
        nb4Var.S();
        return x94VarW.d();
    }

    public static Bitmap e(nb4 nb4Var, int i, rh0 rh0Var) {
        if (nb4Var.isEmpty()) {
            lw.u("Image stream is empty");
            return null;
        }
        Rect rect = new Rect(0, 0, nb4Var.b(), nb4Var.a());
        int iG = nb4Var.w().g();
        int iCeil = (int) Math.ceil(rect.width() / i);
        int iCeil2 = (int) Math.ceil(rect.height() / i);
        int iS = nb4Var.S();
        if (iCeil <= 0 || iCeil2 <= 0 || nb4Var.b() <= 0 || nb4Var.a() <= 0) {
            lw.u("image width and height must be positive");
            return null;
        }
        try {
            if (iS == 1 && rh0Var == null && iG == 1) {
                return b(nb4Var, rect, i, iCeil, iCeil2);
            }
            float[] fArrD = nb4Var.w().d();
            float[] fArrD2 = d(nb4Var);
            if (nb4Var.c0() != null && nb4Var.c0().equals("jpg") && i == 1) {
                return BitmapFactory.decodeStream(nb4Var.b0());
            }
            if (iS == 8 && rh0Var == null && Arrays.equals(fArrD2, fArrD)) {
                return c(nb4Var, rect, i, iCeil, iCeil2);
            }
            Log.e("PdfBox-Android", "Trying to create other-bit image not supported");
            return c(nb4Var, rect, i, iCeil, iCeil2);
        } catch (NegativeArraySizeException e) {
            throw new IOException(e);
        }
    }
}
