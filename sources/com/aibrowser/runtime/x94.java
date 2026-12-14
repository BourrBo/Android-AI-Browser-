package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x94 implements hi0 {
    /* JADX WARN: Code duplicated, block: B:26:0x0050 A[PHI: r6
  0x0050: PHI (r6v9 com.aibrowser.runtime.ci0) = (r6v6 com.aibrowser.runtime.ci0), (r6v7 com.aibrowser.runtime.ci0), (r6v10 com.aibrowser.runtime.ci0) binds: [B:35:0x0071, B:30:0x0060, B:25:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    public static x94 c(th0 th0Var, wc4 wc4Var, boolean z) {
        ci0 ci0Var;
        lc lcVar;
        lc lcVar2;
        x94 x94VarU;
        if (th0Var instanceof fi0) {
            fi0 fi0Var = (fi0) th0Var;
            if (wc4Var != null && (lcVar2 = wc4Var.l) != null && (x94VarU = lcVar2.u(fi0Var)) != null) {
                return x94VarU;
            }
            x94 x94VarC = c(fi0Var.k, wc4Var, false);
            if (wc4Var != null && (lcVar = wc4Var.l) != null && x94VarC != null) {
                ((HashMap) lcVar.l).put(fi0Var, new SoftReference(x94VarC));
            }
            return x94VarC;
        }
        ci0 ci0Var2 = null;
        if (th0Var instanceof ci0) {
            ci0 ci0Var3 = (ci0) th0Var;
            String str = ci0Var3.k;
            if (wc4Var != null) {
                if (ci0Var3.equals(ci0.g1)) {
                    ci0Var = ci0.Z0;
                    if (wc4Var.l(ci0Var)) {
                        ci0Var2 = ci0Var;
                    } else if (ci0Var3.equals(ci0.j1)) {
                        ci0Var = ci0.c1;
                        if (wc4Var.l(ci0Var)) {
                            ci0Var2 = ci0Var;
                        } else if (ci0Var3.equals(ci0.h1)) {
                            ci0Var = ci0.b1;
                            if (wc4Var.l(ci0Var)) {
                                ci0Var2 = ci0Var;
                            }
                        }
                    } else if (ci0Var3.equals(ci0.h1)) {
                        ci0Var = ci0.b1;
                        if (wc4Var.l(ci0Var)) {
                            ci0Var2 = ci0Var;
                        }
                    }
                } else if (ci0Var3.equals(ci0.j1)) {
                    ci0Var = ci0.c1;
                    if (wc4Var.l(ci0Var)) {
                        ci0Var2 = ci0Var;
                    } else if (ci0Var3.equals(ci0.h1)) {
                        ci0Var = ci0.b1;
                        if (wc4Var.l(ci0Var)) {
                            ci0Var2 = ci0Var;
                        }
                    }
                } else if (ci0Var3.equals(ci0.h1)) {
                    ci0Var = ci0.b1;
                    if (wc4Var.l(ci0Var)) {
                        ci0Var2 = ci0Var;
                    }
                }
                if (wc4Var.l(ci0Var2) && !z) {
                    return wc4Var.e(ci0Var2, true);
                }
            }
            if (ci0Var3 == ci0.g1) {
                Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var3 + ". Will try DeviceRGB instead");
                return ea4.l;
            }
            if (ci0Var3 == ci0.j1) {
                return ea4.l;
            }
            if (ci0Var3 == ci0.h1) {
                return da4.l;
            }
            if (ci0Var3 == ci0.T3) {
                Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var3 + ". Will try DeviceRGB instead");
                return ea4.l;
            }
            if (wc4Var == null) {
                throw new hp3(ps4.k("Unknown color space: ", str));
            }
            if (wc4Var.l(ci0Var3)) {
                return wc4Var.e(ci0Var3, false);
            }
            throw new hp3(ps4.k("Missing color space: ", str));
        }
        if (!(th0Var instanceof rh0)) {
            if (th0Var instanceof vh0) {
                vh0 vh0Var = (vh0) th0Var;
                ci0 ci0Var4 = ci0.H0;
                if (vh0Var.k.containsKey(ci0Var4)) {
                    th0 th0VarL0 = vh0Var.l0(ci0Var4);
                    if (th0VarL0 != th0Var) {
                        return c(th0VarL0, wc4Var, z);
                    }
                    throw new IOException("Recursion in colorspace: " + vh0Var.s0(ci0Var4) + " points to itself");
                }
            }
            zu3.w("Expected a name or array but got: ", th0Var);
            return null;
        }
        rh0 rh0Var = (rh0) th0Var;
        if (rh0Var.k.size() == 0) {
            lw.u("Colorspace array is empty");
            return null;
        }
        th0 th0VarJ0 = rh0Var.j0(0);
        if (!(th0VarJ0 instanceof ci0)) {
            lw.u("First element in colorspace array must be a name");
            return null;
        }
        ci0 ci0Var5 = (ci0) th0VarJ0;
        if (ci0Var5 == ci0.l0) {
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.m0) {
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.i1) {
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.v2) {
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.x4) {
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.l2) {
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.H2) {
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.T3) {
            rh0Var.size();
            Log.e("PdfBox-Android", "Unsupported color space kind: " + ci0Var5 + ". Will try DeviceRGB instead");
            return ea4.l;
        }
        if (ci0Var5 == ci0.g1 || ci0Var5 == ci0.j1 || ci0Var5 == ci0.h1) {
            return c(ci0Var5, wc4Var, z);
        }
        zu3.w("Invalid color space kind: ", ci0Var5);
        return null;
    }

    public float[] d() {
        return new float[]{0.0f, 1.0f};
    }

    public w94 e() {
        throw new UnsupportedOperationException("JPX color spaces don't support drawing");
    }

    public String f() {
        return ci0.h1.k;
    }

    public int g() {
        return 1;
    }

    public float[] h(float[] fArr) {
        float f = fArr[0];
        return new float[]{f, f, f};
    }

    public Bitmap i(Bitmap bitmap) {
        if (bitmap.getConfig() != Bitmap.Config.ALPHA_8) {
            Log.e("PdfBox-Android", "Raster in PDDevicGrey was not ALPHA_8");
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width];
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        int[] iArr2 = new int[width];
        int i = 0;
        while (i < height) {
            bitmap.getPixels(iArr, 0, width, 0, i, width, 1);
            int[] iArr3 = iArr;
            for (int i2 = 0; i2 < width; i2++) {
                int iAlpha = Color.alpha(iArr3[i2]);
                iArr2[i2] = Color.argb(255, iAlpha, iAlpha, iAlpha);
            }
            bitmapCreateBitmap.setPixels(iArr2, 0, width, 0, i, width, 1);
            i++;
            iArr = iArr3;
        }
        return bitmapCreateBitmap;
    }
}
