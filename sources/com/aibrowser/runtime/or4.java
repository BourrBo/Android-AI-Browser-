package com.aibrowser.runtime;

import android.util.Log;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class or4 extends b46 {
    public float f;
    public float g;
    public long h;
    public String[] i;

    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) throws EOFException {
        String[] strArr;
        this.f = y36Var.m();
        this.g = y36Var.m();
        y36Var.x();
        y36Var.x();
        this.h = y36Var.H();
        y36Var.H();
        y36Var.H();
        y36Var.H();
        y36Var.H();
        float f = this.f;
        int i = 0;
        if (f == 1.0f) {
            String[] strArr2 = new String[258];
            this.i = strArr2;
            System.arraycopy(tt6.a, 0, strArr2, 0, 258);
        } else if (f == 2.0f) {
            int iJ = y36Var.J();
            int[] iArr = new int[iJ];
            this.i = new String[iJ];
            int iMax = Integer.MIN_VALUE;
            for (int i2 = 0; i2 < iJ; i2++) {
                int iJ2 = y36Var.J();
                iArr[i2] = iJ2;
                if (iJ2 <= 32767) {
                    iMax = Math.max(iMax, iJ2);
                }
            }
            if (iMax >= 258) {
                int i3 = iMax - 257;
                strArr = new String[i3];
                int i4 = 0;
                while (i4 < i3) {
                    try {
                        strArr[i4] = y36Var.D(y36Var.G(), io0.a);
                        i4++;
                    } catch (IOException e) {
                        Log.w("PdfBox-Android", ps4.j("Error reading names in PostScript table at entry ", i4, " of ", i3, ", setting remaining entries to .notdef"), e);
                        while (i4 < i3) {
                            strArr[i4] = ".notdef";
                            i4++;
                        }
                    }
                }
            } else {
                strArr = null;
            }
            while (i < iJ) {
                int i5 = iArr[i];
                if (i5 >= 0 && i5 < 258) {
                    this.i[i] = tt6.a[i5];
                } else if (i5 < 258 || i5 > 32767) {
                    this.i[i] = ".undefined";
                } else {
                    this.i[i] = strArr[i5 - 258];
                }
                i++;
            }
        } else if (f == 2.5f) {
            int iX = ci6Var.x();
            int[] iArr2 = new int[iX];
            int i6 = 0;
            while (i6 < iX) {
                int i7 = y36Var.read();
                if (i7 > 127) {
                    i7 -= 256;
                }
                int i8 = i6 + 1;
                iArr2[i6] = i7 + i8;
                i6 = i8;
            }
            this.i = new String[iX];
            while (true) {
                String[] strArr3 = this.i;
                if (i >= strArr3.length) {
                    break;
                }
                int i9 = iArr2[i];
                if (i9 < 0 || i9 >= 258) {
                    Log.d("PdfBox-Android", "incorrect glyph name index " + i9 + ", valid numbers 0..258");
                } else {
                    String str = tt6.a[i9];
                    if (str != null) {
                        strArr3[i] = str;
                    }
                }
                i++;
            }
        } else if (f == 3.0f) {
            Log.d("PdfBox-Android", "No PostScript name information is provided for the font " + this.e.getName());
        }
        this.d = true;
    }
}
