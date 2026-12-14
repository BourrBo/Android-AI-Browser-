package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ob4 extends fe4 implements nb4 {
    public SoftReference l;
    public x94 m;
    public int n;
    public final wc4 o;

    public ob4(id4 id4Var, wc4 wc4Var) throws Throwable {
        ai0 ai0VarG;
        super(id4Var, ci0.s2);
        ki0 ki0Var = (ki0) id4Var.l;
        this.n = Integer.MAX_VALUE;
        this.o = wc4Var;
        List listH = id4Var.h();
        if (listH == null || listH.isEmpty() || !ci0.C2.equals(listH.get(listH.size() - 1))) {
            return;
        }
        Iterator it = Arrays.asList(ci0.m5, ci0.g2, ci0.H0).iterator();
        while (it.hasNext()) {
            if (!ki0Var.k.containsKey((ci0) it.next())) {
                try {
                    ai0VarG = id4Var.g();
                    try {
                        List list = ai0VarG.k;
                        p91 p91Var = list.isEmpty() ? p91.c : (p91) list.get(list.size() - 1);
                        ki0Var.f0(p91Var.a);
                        this.m = p91Var.b;
                        wk8.b(ai0VarG);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        wk8.b(ai0VarG);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ai0VarG = null;
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.nb4
    public final InputStream D(o91 o91Var) {
        return ((ki0) this.k.l).F0(o91Var);
    }

    @Override // com.aibrowser.runtime.nb4
    public final int S() {
        if (m()) {
            return 1;
        }
        return ((ki0) this.k.l).r0(ci0.V, ci0.d0, -1);
    }

    @Override // com.aibrowser.runtime.nb4
    public final rh0 X() {
        th0 th0VarL0 = ((ki0) this.k.l).l0(ci0.X0);
        if (th0VarL0 instanceof rh0) {
            return (rh0) th0VarL0;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.nb4
    public final int a() {
        return ((ki0) this.k.l).r0(ci0.g2, null, -1);
    }

    @Override // com.aibrowser.runtime.nb4
    public final int b() {
        return ((ki0) this.k.l).r0(ci0.m5, null, -1);
    }

    @Override // com.aibrowser.runtime.nb4
    public final InputStream b0() {
        return this.k.g();
    }

    @Override // com.aibrowser.runtime.nb4
    public final String c0() {
        List listH = this.k.h();
        if (listH == null) {
            return "png";
        }
        if (listH.contains(ci0.V0)) {
            return "jpg";
        }
        if (listH.contains(ci0.C2)) {
            return "jpx";
        }
        if (listH.contains(ci0.q0)) {
            return "tiff";
        }
        if (listH.contains(ci0.K1) || listH.contains(ci0.W2) || listH.contains(ci0.r4)) {
            return "png";
        }
        if (listH.contains(ci0.B2)) {
            return "jb2";
        }
        Log.w("PdfBox-Android", "getSuffix() returns null, filters: " + listH);
        return null;
    }

    public final Bitmap h(Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, float[] fArr) {
        Bitmap bitmapCreateScaledBitmap = bitmap;
        Bitmap bitmapCreateScaledBitmap2 = bitmap2;
        if (bitmapCreateScaledBitmap2 == null) {
            return bitmapCreateScaledBitmap;
        }
        int iMax = Math.max(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap2.getWidth());
        int iMax2 = Math.max(bitmapCreateScaledBitmap.getHeight(), bitmapCreateScaledBitmap2.getHeight());
        if (bitmapCreateScaledBitmap2.getWidth() < iMax || bitmapCreateScaledBitmap2.getHeight() < iMax2) {
            bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap2, iMax, iMax2, !z);
        }
        Bitmap.Config config = bitmapCreateScaledBitmap2.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
        if (config != config2 || !bitmapCreateScaledBitmap.isMutable()) {
            bitmapCreateScaledBitmap2 = bitmapCreateScaledBitmap2.copy(config2, true);
        }
        if (bitmapCreateScaledBitmap.getWidth() < iMax || bitmapCreateScaledBitmap.getHeight() < iMax2) {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, iMax, iMax2, !t());
        }
        Bitmap.Config config3 = bitmapCreateScaledBitmap.getConfig();
        Bitmap.Config config4 = Bitmap.Config.ARGB_8888;
        if (config3 != config4 || !bitmapCreateScaledBitmap.isMutable()) {
            bitmapCreateScaledBitmap = bitmapCreateScaledBitmap.copy(config4, true);
        }
        Bitmap bitmap3 = bitmapCreateScaledBitmap;
        int[] iArr = new int[iMax];
        int[] iArr2 = new int[iMax];
        if (!z2 && bitmap3.getByteCount() == bitmapCreateScaledBitmap2.getByteCount()) {
            for (int i = 0; i < iMax2; i++) {
                bitmap3.getPixels(iArr, 0, iMax, 0, i, iMax, 1);
                Bitmap bitmap4 = bitmap3;
                int[] iArr3 = iArr;
                bitmapCreateScaledBitmap2.getPixels(iArr2, 0, iMax, 0, i, iMax, 1);
                int i2 = 0;
                for (int i3 = iMax; i3 > 0; i3--) {
                    iArr3[i2] = (iArr3[i2] & 16777215) | ((~iArr2[i2]) & (-16777216));
                    i2++;
                }
                bitmap3 = bitmap4;
                iArr = iArr3;
                bitmap3.setPixels(iArr, 0, iMax, 0, i, iMax, 1);
            }
        } else if (fArr == null) {
            for (int i4 = 0; i4 < iMax2; i4++) {
                bitmap3.getPixels(iArr, 0, iMax, 0, i4, iMax, 1);
                Bitmap bitmap5 = bitmap3;
                int[] iArr4 = iArr;
                bitmapCreateScaledBitmap2.getPixels(iArr2, 0, iMax, 0, i4, iMax, 1);
                for (int i5 = 0; i5 < iMax; i5++) {
                    if (!z2) {
                        iArr2[i5] = ~iArr2[i5];
                    }
                    iArr4[i5] = (iArr4[i5] & 16777215) | (iArr2[i5] & (-16777216));
                }
                bitmap3 = bitmap5;
                iArr = iArr4;
                bitmap3.setPixels(iArr, 0, iMax, 0, i4, iMax, 1);
            }
        } else {
            int iRound = Math.round(fArr[0] * 8355840.0f) * 255;
            int iRound2 = Math.round(fArr[1] * 8355840.0f) * 255;
            int iRound3 = Math.round(fArr[2] * 8355840.0f) * 255;
            int i6 = (iRound / 255) + 16384;
            int i7 = (iRound3 / 255) + 16384;
            int i8 = (iRound2 / 255) + 16384;
            int i9 = 0;
            while (i9 < iMax2) {
                int i10 = i6;
                int i11 = i8;
                int i12 = iRound3;
                int i13 = i7;
                bitmap3.getPixels(iArr, 0, iMax, 0, i9, iMax, 1);
                Bitmap bitmap6 = bitmap3;
                int[] iArr5 = iArr;
                bitmapCreateScaledBitmap2.getPixels(iArr2, 0, iMax, 0, i9, iMax, 1);
                for (int i14 = 0; i14 < iMax; i14++) {
                    int iAlpha = Color.alpha(iArr2[i14]);
                    if (iAlpha == 0) {
                        iArr5[i14] = iArr5[i14] & 16777215;
                    } else {
                        int i15 = iArr5[i14];
                        int iRed = Color.red(i15);
                        int iGreen = Color.green(i15);
                        int iBlue = Color.blue(i15);
                        int i16 = ((((iRed * 8355840) - iRound) / iAlpha) + i10) >> 15;
                        if (i16 < 0) {
                            i16 = 0;
                        } else if (i16 > 255) {
                            i16 = 255;
                        }
                        int i17 = ((((iGreen * 8355840) - iRound2) / iAlpha) + i11) >> 15;
                        if (i17 < 0) {
                            i17 = 0;
                        } else if (i17 > 255) {
                            i17 = 255;
                        }
                        int i18 = ((((iBlue * 8355840) - i12) / iAlpha) + i13) >> 15;
                        if (i18 < 0) {
                            i18 = 0;
                        } else if (i18 > 255) {
                            i18 = 255;
                        }
                        iArr5[i14] = Color.argb(iAlpha, i16, i17, i18);
                    }
                }
                bitmap3 = bitmap6;
                iArr = iArr5;
                bitmap3.setPixels(iArr, 0, iMax, 0, i9, iMax, 1);
                i9++;
                i6 = i10;
                i8 = i11;
                iRound3 = i12;
                i7 = i13;
            }
        }
        return bitmap3;
    }

    public final rh0 i() {
        th0 th0VarL0 = ((ki0) this.k.l).l0(ci0.a3);
        if (th0VarL0 instanceof rh0) {
            return (rh0) th0VarL0;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.nb4
    public final boolean isEmpty() {
        ki0 ki0Var = (ki0) this.k.l;
        if (!ki0Var.n) {
            return ((long) ki0Var.r0(ci0.M2, null, 0)) == 0;
        }
        lw.r("There is an open OutputStream associated with this COSStream. It must be closed before querying the length of this COSStream.");
        return false;
    }

    @Override // com.aibrowser.runtime.nb4
    public final Bitmap j() {
        ki0 ki0VarK0;
        ob4 ob4Var;
        Bitmap bitmapE;
        Bitmap bitmap;
        SoftReference softReference;
        ki0 ki0Var = (ki0) this.k.l;
        if (1 != this.n || (softReference = this.l) == null || (bitmap = (Bitmap) softReference.get()) == null) {
            ki0 ki0VarK1 = ki0Var.k0(ci0.D4);
            float[] fArrH = null;
            ob4 ob4Var2 = ki0VarK1 != null ? new ob4(new id4(ki0VarK1), null) : null;
            ci0 ci0Var = ci0.a3;
            ob4 ob4Var3 = ((ki0Var.l0(ci0Var) instanceof rh0) || (ki0VarK0 = ki0Var.k0(ci0Var)) == null) ? null : new ob4(new id4(ki0VarK0), null);
            if (ob4Var2 != null) {
                Bitmap bitmapE2 = as7.e(this, 1, i());
                Bitmap bitmapE3 = as7.e(ob4Var2, 1, null);
                boolean zT = ob4Var2.t();
                th0 th0VarS0 = ((ki0) ob4Var2.k.l).s0(ci0.c3);
                if (th0VarS0 instanceof rh0) {
                    float[] fArrN0 = ((rh0) th0VarS0).n0();
                    if (fArrN0.length < w().g()) {
                        Log.e("PdfBox-Android", "Image /Matte entry not long enough for colorspace, skipped");
                    } else {
                        fArrH = w().h(fArrN0);
                    }
                }
                ob4Var = this;
                bitmapE = ob4Var.h(bitmapE2, bitmapE3, zT, true, fArrH);
            } else {
                ob4Var = this;
                if (ob4Var3 == null || !ob4Var3.m()) {
                    bitmapE = as7.e(ob4Var, 1, ob4Var.i());
                } else {
                    bitmapE = ob4Var.h(as7.e(ob4Var, 1, ob4Var.i()), as7.e(ob4Var3, 1, null), ob4Var3.t(), false, null);
                    ob4Var = ob4Var;
                }
            }
            bitmap = bitmapE;
            if (1 <= ob4Var.n) {
                ob4Var.n = 1;
                ob4Var.l = new SoftReference(bitmap);
            }
        }
        return bitmap;
    }

    @Override // com.aibrowser.runtime.nb4
    public final boolean m() {
        return ((ki0) this.k.l).g0(ci0.t2, null, false);
    }

    @Override // com.aibrowser.runtime.nb4
    public final boolean t() {
        return ((ki0) this.k.l).g0(ci0.y2, null, false);
    }

    @Override // com.aibrowser.runtime.nb4
    public final x94 w() throws IOException {
        lc lcVar;
        if (this.m == null) {
            ki0 ki0Var = (ki0) this.k.l;
            ci0 ci0Var = ci0.H0;
            ci0 ci0Var2 = ci0.R0;
            th0 th0VarS0 = ki0Var.s0(ci0Var);
            if (th0VarS0 == null && ci0Var2 != null) {
                th0VarS0 = ki0Var.s0(ci0Var2);
            }
            fi0 fi0Var = null;
            if (th0VarS0 == null) {
                if (m()) {
                    return da4.l;
                }
                lw.u("could not determine color space");
                return null;
            }
            boolean z = th0VarS0 instanceof fi0;
            wc4 wc4Var = this.o;
            if (z && wc4Var != null && (lcVar = wc4Var.l) != null) {
                fi0Var = (fi0) th0VarS0;
                x94 x94VarU = lcVar.u(fi0Var);
                this.m = x94VarU;
                if (x94VarU != null) {
                    return x94VarU;
                }
            }
            x94 x94VarC = x94.c(th0VarS0, wc4Var, false);
            this.m = x94VarC;
            if (fi0Var != null) {
                ((HashMap) wc4Var.l.l).put(fi0Var, new SoftReference(x94VarC));
            }
        }
        return this.m;
    }
}
