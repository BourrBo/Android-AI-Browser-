package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vr0 extends b46 {
    public ur0[] f;

    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        long j2;
        long j3;
        y36Var.J();
        int iJ = y36Var.J();
        this.f = new ur0[iJ];
        for (int i6 = 0; i6 < iJ; i6++) {
            ur0 ur0Var = new ur0();
            ur0Var.a = y36Var.J();
            ur0Var.b = y36Var.J();
            ur0Var.c = y36Var.H();
            this.f[i6] = ur0Var;
        }
        int iX = ci6Var.x();
        int i7 = 0;
        while (true) {
            int i8 = 1;
            if (i7 >= iJ) {
                this.d = true;
                return;
            }
            ur0 ur0Var2 = this.f[i7];
            ur0Var2.getClass();
            y36Var.seek(this.b + ur0Var2.c);
            int iJ2 = y36Var.J();
            if (iJ2 < 8) {
                y36Var.J();
                y36Var.J();
            } else {
                y36Var.J();
                y36Var.H();
                y36Var.H();
            }
            if (iJ2 == 0) {
                i = iJ;
                i2 = i7;
                byte[] bArrJ = y36Var.j(256);
                ur0Var2.d = ur0.d(256);
                ur0Var2.f = new HashMap(bArrJ.length);
                for (int i9 = 0; i9 < bArrJ.length; i9++) {
                    int i10 = bArrJ[i9] & 255;
                    ur0Var2.d[i10] = i9;
                    ur0Var2.f.put(Integer.valueOf(i9), Integer.valueOf(i10));
                }
            } else if (iJ2 == 2) {
                i = iJ;
                i2 = i7;
                int[] iArr = new int[256];
                int iMax = 0;
                for (int i11 = 0; i11 < 256; i11++) {
                    int iJ3 = y36Var.J();
                    iArr[i11] = iJ3;
                    iMax = Math.max(iMax, iJ3 / 8);
                }
                int i12 = iMax + 1;
                tr0[] tr0VarArr = new tr0[i12];
                for (int i13 = 0; i13 <= iMax; i13++) {
                    tr0VarArr[i13] = new tr0(y36Var.J(), y36Var.J(), y36Var.x(), (y36Var.J() - (((i12 - i13) - 1) * 8)) - 2);
                }
                long jA = y36Var.a();
                ur0Var2.d = ur0.d(iX);
                ur0Var2.f = new HashMap(iX);
                if (iX == 0) {
                    Log.w("PdfBox-Android", "subtable has no glyphs");
                } else {
                    int i14 = 0;
                    while (i14 <= iMax) {
                        tr0 tr0Var = tr0VarArr[i14];
                        int i15 = tr0Var.a;
                        int i16 = tr0Var.d;
                        short s = tr0Var.c;
                        int i17 = i14;
                        tr0[] tr0VarArr2 = tr0VarArr;
                        y36Var.seek(((long) i16) + jA);
                        int i18 = 0;
                        for (int i19 = tr0Var.b; i18 < i19; i19 = i19) {
                            int i20 = i15 + i18 + (i17 << 8);
                            int iJ4 = y36Var.J();
                            if (iJ4 > 0 && (iJ4 = (iJ4 + s) % 65536) < 0) {
                                iJ4 += 65536;
                            }
                            if (iJ4 >= iX) {
                                StringBuilder sbQ = ps4.q("glyphId ", iJ4, " for charcode ", i20, " ignored, numGlyphs is ");
                                sbQ.append(iX);
                                Log.w("PdfBox-Android", sbQ.toString());
                            } else {
                                ur0Var2.d[iJ4] = i20;
                                ur0Var2.f.put(Integer.valueOf(i20), Integer.valueOf(iJ4));
                            }
                            i18++;
                            iMax = iMax;
                        }
                        i14 = i17 + 1;
                        tr0VarArr = tr0VarArr2;
                    }
                }
            } else if (iJ2 == 4) {
                i = iJ;
                i2 = i7;
                int iJ5 = y36Var.J() / 2;
                y36Var.J();
                y36Var.J();
                y36Var.J();
                int[] iArrL = y36Var.L(iJ5);
                y36Var.J();
                int[] iArrL2 = y36Var.L(iJ5);
                int[] iArrL3 = y36Var.L(iJ5);
                long jA2 = y36Var.a();
                int[] iArrL4 = y36Var.L(iJ5);
                ur0Var2.f = new HashMap(iX);
                int i21 = 0;
                int iMax2 = 0;
                while (i21 < iJ5) {
                    int i22 = iArrL2[i21];
                    int i23 = iJ5;
                    int i24 = iArrL[i21];
                    int i25 = iArrL3[i21];
                    int[] iArr2 = iArrL;
                    int i26 = iArrL4[i21];
                    int[] iArr3 = iArrL2;
                    int[] iArr4 = iArrL3;
                    long j4 = (((long) i21) * 2) + jA2 + ((long) i26);
                    if (i22 != 65535 && i24 != 65535) {
                        int i27 = i22;
                        while (i27 <= i24) {
                            if (i26 == 0) {
                                i3 = i24;
                                int i28 = (i27 + i25) & 65535;
                                iMax2 = Math.max(i28, iMax2);
                                i4 = i27;
                                j = j4;
                                ur0Var2.f.put(Integer.valueOf(i4), Integer.valueOf(i28));
                            } else {
                                i3 = i24;
                                i4 = i27;
                                j = j4;
                                y36Var.seek((((long) (i4 - i22)) * 2) + j);
                                int iJ6 = y36Var.J();
                                if (iJ6 != 0) {
                                    int i29 = (iJ6 + i25) & 65535;
                                    int iMax3 = Math.max(i29, iMax2);
                                    ur0Var2.f.put(Integer.valueOf(i4), Integer.valueOf(i29));
                                    iMax2 = iMax3;
                                }
                            }
                            i27 = i4 + 1;
                            i24 = i3;
                            j4 = j;
                        }
                    }
                    i21++;
                    iJ5 = i23;
                    iArrL = iArr2;
                    iArrL2 = iArr3;
                    iArrL3 = iArr4;
                }
                if (ur0Var2.f.isEmpty()) {
                    Log.w("PdfBox-Android", "cmap format 4 subtable is empty");
                } else {
                    ur0Var2.c(iMax2);
                }
            } else if (iJ2 != 6) {
                char c = '\n';
                if (iJ2 != 8) {
                    if (iJ2 == 10) {
                        i = iJ;
                        i2 = i7;
                        long jH = y36Var.H();
                        long jH2 = y36Var.H();
                        if (jH2 > 2147483647L) {
                            lw.u("Invalid number of Characters");
                            return;
                        }
                        if (jH >= 0 && jH <= 1114111) {
                            long j5 = jH + jH2;
                            if (j5 > 1114111 || (j5 >= 55296 && j5 <= 57343)) {
                            }
                        }
                        lw.u("Invalid character codes, ".concat(String.format("startCode: 0x%X, numChars: %d", Long.valueOf(jH), Long.valueOf(jH2))));
                        return;
                    }
                    switch (iJ2) {
                        case lo8.c /* 12 */:
                            i = iJ;
                            i2 = i7;
                            long jH3 = y36Var.H();
                            ur0Var2.d = ur0.d(iX);
                            ur0Var2.f = new HashMap(iX);
                            if (iX == 0) {
                                Log.w("PdfBox-Android", "subtable has no glyphs");
                            } else {
                                long j6 = 0;
                                int iMax4 = 0;
                                while (j6 < jH3) {
                                    long jH4 = y36Var.H();
                                    long jH5 = y36Var.H();
                                    long jH6 = y36Var.H();
                                    if (jH4 < 0 || jH4 > 1114111 || (jH4 >= 55296 && jH4 <= 57343)) {
                                        lw.u("Invalid character code ".concat(String.format("0x%X", Long.valueOf(jH4))));
                                    } else if ((jH5 > 0 && jH5 < jH4) || jH5 > 1114111 || (jH5 >= 55296 && jH5 <= 57343)) {
                                        lw.u("Invalid character code ".concat(String.format("0x%X", Long.valueOf(jH5))));
                                    } else {
                                        long j7 = 0;
                                        while (true) {
                                            j2 = jH3;
                                            if (j7 > jH5 - jH4) {
                                                j3 = j6;
                                            }
                                            long j8 = jH6 + j7;
                                            j3 = j6;
                                            if (j8 >= iX) {
                                                Log.w("PdfBox-Android", "Format 12 cmap contains an invalid glyph index");
                                            }
                                            long j9 = jH4 + j7;
                                            if (j9 > 1114111) {
                                                Log.w("PdfBox-Android", "Format 12 cmap contains character beyond UCS-4");
                                            }
                                            int i30 = (int) j8;
                                            iMax4 = Math.max(iMax4, i30);
                                            ur0Var2.f.put(Integer.valueOf((int) j9), Integer.valueOf(i30));
                                            j7++;
                                            jH3 = j2;
                                            j6 = j3;
                                            break;
                                            break;
                                        }
                                        j6 = j3 + 1;
                                        jH3 = j2;
                                    }
                                    break;
                                }
                                ur0Var2.c(iMax4);
                            }
                            break;
                        case 13:
                            long jH7 = y36Var.H();
                            ur0Var2.d = ur0.d(iX);
                            ur0Var2.f = new HashMap(iX);
                            if (iX != 0) {
                                long j10 = 0;
                                while (true) {
                                    if (j10 < jH7) {
                                        long jH8 = y36Var.H();
                                        long jH9 = y36Var.H();
                                        long jH10 = y36Var.H();
                                        i = iJ;
                                        if (jH10 > iX) {
                                            Log.w("PdfBox-Android", "Format 13 cmap contains an invalid glyph index");
                                        } else if (jH8 < 0 || jH8 > 1114111 || (jH8 >= 55296 && jH8 <= 57343)) {
                                            lw.u("Invalid character code ".concat(String.format("0x%X", Long.valueOf(jH8))));
                                        } else if ((jH9 > 0 && jH9 < jH8) || jH9 > 1114111 || (jH9 >= 55296 && jH9 <= 57343)) {
                                            lw.u("Invalid character code ".concat(String.format("0x%X", Long.valueOf(jH9))));
                                        } else {
                                            long j11 = 0;
                                            while (j11 <= jH9 - jH8) {
                                                long j12 = j11;
                                                long j13 = jH8 + j12;
                                                if (j13 > 2147483647L) {
                                                    lw.u("Character Code greater than Integer.MAX_VALUE");
                                                } else {
                                                    if (j13 > 1114111) {
                                                        Log.w("PdfBox-Android", "Format 13 cmap contains character beyond UCS-4");
                                                    }
                                                    int i31 = i7;
                                                    int i32 = (int) jH10;
                                                    int i33 = (int) j13;
                                                    ur0Var2.d[i32] = i33;
                                                    ur0Var2.f.put(Integer.valueOf(i33), Integer.valueOf(i32));
                                                    j11 = j12 + 1;
                                                    i7 = i31;
                                                }
                                                break;
                                            }
                                            j10++;
                                            iJ = i;
                                        }
                                        break;
                                    }
                                }
                                i2 = i7;
                            } else {
                                Log.w("PdfBox-Android", "subtable has no glyphs");
                            }
                            i = iJ;
                            i2 = i7;
                            break;
                        case 14:
                            Log.w("PdfBox-Android", "Format 14 cmap table is not supported and will be ignored");
                            i = iJ;
                            i2 = i7;
                            break;
                        default:
                            lw.u(ps4.h(iJ2, "Unknown cmap format:"));
                            break;
                    }
                    return;
                }
                i = iJ;
                i2 = i7;
                int i34 = 8192;
                int[] iArr5 = new int[8192];
                for (int i35 = 0; i35 < 8192; i35++) {
                    iArr5[i35] = y36Var.read();
                }
                long jH11 = y36Var.H();
                if (jH11 > 65536) {
                    lw.u("CMap ( Subtype8 ) is invalid");
                    return;
                }
                ur0Var2.d = ur0.d(iX);
                ur0Var2.f = new HashMap(iX);
                if (iX == 0) {
                    Log.w("PdfBox-Android", "subtable has no glyphs");
                } else {
                    long j14 = 0;
                    while (j14 < jH11) {
                        long jH12 = y36Var.H();
                        long jH13 = y36Var.H();
                        long jH14 = y36Var.H();
                        if (jH12 > jH13 || 0 > jH12) {
                            lw.u("Range invalid");
                            return;
                        }
                        char c2 = c;
                        long j15 = j14;
                        long j16 = jH12;
                        while (j16 <= jH13) {
                            if (j16 > 2147483647L) {
                                lw.u(gt2.j("[Sub Format 8] Invalid character code ", j16));
                                return;
                            }
                            int i36 = (int) j16;
                            int i37 = i36 / 8;
                            if (i37 >= i34) {
                                lw.u(gt2.j("[Sub Format 8] Invalid character code ", j16));
                                return;
                            }
                            if ((iArr5[i37] & (i8 << (i36 % 8))) == 0) {
                                i5 = i36;
                            } else {
                                long j17 = ((((j16 >> c2) + 55232) << c2) + ((j16 & 1023) + 56320)) - 56613888;
                                if (j17 > 2147483647L) {
                                    lw.u(gt2.j("[Sub Format 8] Invalid character code ", j17));
                                    return;
                                }
                                i5 = (int) j17;
                            }
                            long j18 = (j16 - jH12) + jH14;
                            int i38 = i8;
                            if (j18 > iX || j18 > 2147483647L) {
                                lw.u("CMap contains an invalid glyph index");
                                return;
                            }
                            int i39 = (int) j18;
                            ur0Var2.d[i39] = i5;
                            ur0Var2.f.put(Integer.valueOf(i5), Integer.valueOf(i39));
                            j16++;
                            i8 = i38;
                            iArr5 = iArr5;
                            i34 = 8192;
                            c2 = '\n';
                        }
                        j14 = j15 + 1;
                        i34 = 8192;
                        c = '\n';
                    }
                }
            } else {
                i = iJ;
                i2 = i7;
                int iJ7 = y36Var.J();
                int iJ8 = y36Var.J();
                if (iJ8 != 0) {
                    ur0Var2.f = new HashMap(iX);
                    int[] iArrL5 = y36Var.L(iJ8);
                    int iMax5 = 0;
                    for (int i40 = 0; i40 < iJ8; i40++) {
                        iMax5 = Math.max(iMax5, iArrL5[i40]);
                        ur0Var2.f.put(Integer.valueOf(iJ7 + i40), Integer.valueOf(iArrL5[i40]));
                    }
                    ur0Var2.c(iMax5);
                }
            }
            i7 = i2 + 1;
            iJ = i;
        }
    }

    public final ur0 b(int i, int i2) {
        for (ur0 ur0Var : this.f) {
            if (ur0Var.a == i && ur0Var.b == i2) {
                return ur0Var;
            }
        }
        return null;
    }
}
