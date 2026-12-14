package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ec2 extends b46 {
    public LinkedHashMap f;
    public yb2[] g;
    public u92[] h;
    public final HashMap i;
    public final HashMap j;
    public String k;

    public ec2(ci6 ci6Var) {
        super(ci6Var);
        this.i = new HashMap();
        this.j = new HashMap();
    }

    public static xb2 b(y36 y36Var, long j) throws IOException {
        y36Var.seek(j);
        int iJ = y36Var.J();
        int i = 0;
        if (iJ == 1) {
            xb2 xb2Var = new xb2((byte) 0);
            xb2Var.a = iJ;
            int iJ2 = y36Var.J();
            xb2Var.c = new int[iJ2];
            while (i < iJ2) {
                ((int[]) xb2Var.c)[i] = y36Var.J();
                i++;
            }
            return xb2Var;
        }
        if (iJ != 2) {
            lw.u(ps4.h(iJ, "Unknown coverage format: "));
            return null;
        }
        xb2 xb2Var2 = new xb2((byte) 1);
        xb2Var2.a = iJ;
        int iJ3 = y36Var.J();
        xb2Var2.c = new do1[iJ3];
        while (i < iJ3) {
            do1[] do1VarArr = (do1[]) xb2Var2.c;
            do1 do1Var = new do1((byte) 1);
            do1Var.b = y36Var.J();
            do1Var.c = y36Var.J();
            do1Var.d = y36Var.J();
            do1VarArr[i] = do1Var;
            i++;
        }
        return xb2Var2;
    }

    public static zb2 c(y36 y36Var, long j) {
        y36Var.seek(j);
        zb2 zb2Var = new zb2();
        y36Var.J();
        zb2Var.a = y36Var.J();
        int iJ = y36Var.J();
        zb2Var.b = new int[iJ];
        for (int i = 0; i < iJ; i++) {
            zb2Var.b[i] = y36Var.J();
        }
        return zb2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.aibrowser.runtime.ac2[]] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.aibrowser.runtime.ac2, com.aibrowser.runtime.bc2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.aibrowser.runtime.ac2, com.aibrowser.runtime.cc2, java.lang.Object] */
    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) throws IOException {
        int i;
        ?? bc2Var;
        long jA = y36Var.a();
        y36Var.J();
        int iJ = y36Var.J();
        int iJ2 = y36Var.J();
        int iJ3 = y36Var.J();
        int iJ4 = y36Var.J();
        if (iJ == 1) {
            y36Var.H();
        }
        long j = ((long) iJ2) + jA;
        y36Var.seek(j);
        int iJ5 = y36Var.J();
        ba1[] ba1VarArr = new ba1[iJ5];
        int[] iArr = new int[iJ5];
        for (int i2 = 0; i2 < iJ5; i2++) {
            ba1 ba1Var = new ba1((byte) 21);
            ba1Var.l = y36Var.D(4, io0.a);
            iArr[i2] = y36Var.J();
            ba1VarArr[i2] = ba1Var;
        }
        int i3 = 0;
        while (i3 < iJ5) {
            ba1 ba1Var2 = ba1VarArr[i3];
            long j2 = ((long) iArr[i3]) + j;
            y36Var.seek(j2);
            dc2 dc2Var = new dc2();
            long j3 = jA;
            int iJ6 = y36Var.J();
            int iJ7 = y36Var.J();
            long j4 = j;
            ba1[] ba1VarArr2 = new ba1[iJ7];
            int[] iArr2 = new int[iJ7];
            String str = "";
            int i4 = 0;
            while (i4 < iJ7) {
                int i5 = i4;
                ba1[] ba1VarArr3 = ba1VarArr;
                ba1 ba1Var3 = new ba1((byte) 20);
                int[] iArr3 = iArr;
                String strD = y36Var.D(4, io0.a);
                ba1Var3.l = strD;
                if (i5 > 0 && strD.compareTo(str) <= 0) {
                    b35.h("LangSysRecords not alphabetically sorted by LangSys tag: ", (String) ba1Var3.l, " <= ", str);
                    return;
                }
                iArr2[i5] = y36Var.J();
                ba1VarArr2[i5] = ba1Var3;
                str = (String) ba1Var3.l;
                i4 = i5 + 1;
                ba1VarArr = ba1VarArr3;
                iArr = iArr3;
            }
            ba1[] ba1VarArr4 = ba1VarArr;
            int[] iArr4 = iArr;
            if (iJ6 != 0) {
                dc2Var.a = c(y36Var, ((long) iJ6) + j2);
            }
            for (int i6 = 0; i6 < iJ7; i6++) {
                ba1VarArr2[i6].m = c(y36Var, ((long) iArr2[i6]) + j2);
            }
            dc2Var.b = new LinkedHashMap(iJ7);
            for (int i7 = 0; i7 < iJ7; i7++) {
                ba1 ba1Var4 = ba1VarArr2[i7];
                dc2Var.b.put((String) ba1Var4.l, (zb2) ba1Var4.m);
            }
            ba1Var2.m = dc2Var;
            i3++;
            jA = j3;
            j = j4;
            ba1VarArr = ba1VarArr4;
            iArr = iArr4;
        }
        long j5 = jA;
        ba1[] ba1VarArr5 = ba1VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ5);
        for (int i8 = 0; i8 < iJ5; i8++) {
            ba1 ba1Var5 = ba1VarArr5[i8];
            linkedHashMap.put((String) ba1Var5.l, (dc2) ba1Var5.m);
        }
        this.f = linkedHashMap;
        long j6 = j5 + ((long) iJ3);
        y36Var.seek(j6);
        int iJ8 = y36Var.J();
        yb2[] yb2VarArr = new yb2[iJ8];
        int[] iArr5 = new int[iJ8];
        String str2 = "";
        int i9 = 0;
        while (true) {
            if (i9 >= iJ8) {
                for (int i10 = 0; i10 < iJ8; i10++) {
                    yb2 yb2Var = yb2VarArr[i10];
                    y36Var.seek(((long) iArr5[i10]) + j6);
                    sj3 sj3Var = new sj3((byte) 24, false);
                    y36Var.J();
                    int iJ9 = y36Var.J();
                    sj3Var.l = new int[iJ9];
                    for (int i11 = 0; i11 < iJ9; i11++) {
                        ((int[]) sj3Var.l)[i11] = y36Var.J();
                    }
                    yb2Var.b = sj3Var;
                }
                i = 0;
                break;
            }
            yb2 yb2Var2 = new yb2();
            String strD2 = y36Var.D(4, io0.a);
            yb2Var2.a = strD2;
            if (i9 > 0 && strD2.compareTo(str2) < 0) {
                if (!yb2Var2.a.matches("\\w{4}") || !str2.matches("\\w{4}")) {
                    Log.w("PdfBox-Android", "FeatureRecord array not alphabetically sorted by FeatureTag: " + yb2Var2.a + " < " + str2);
                    yb2VarArr = new yb2[0];
                    i = 0;
                    break;
                }
                Log.d("PdfBox-Android", "FeatureRecord array not alphabetically sorted by FeatureTag: " + yb2Var2.a + " < " + str2);
            }
            iArr5[i9] = y36Var.J();
            yb2VarArr[i9] = yb2Var2;
            str2 = yb2Var2.a;
            i9++;
        }
        this.g = yb2VarArr;
        long j7 = j5 + ((long) iJ4);
        y36Var.seek(j7);
        int iJ10 = y36Var.J();
        int[] iArr6 = new int[iJ10];
        for (int i12 = i; i12 < iJ10; i12++) {
            iArr6[i12] = y36Var.J();
        }
        u92[] u92VarArr = new u92[iJ10];
        int i13 = i;
        while (i13 < iJ10) {
            long j8 = ((long) iArr6[i13]) + j7;
            y36Var.seek(j8);
            u92 u92Var = new u92((byte) 2);
            u92Var.b = y36Var.J();
            u92Var.d = y36Var.J();
            int iJ11 = y36Var.J();
            int[] iArr7 = new int[iJ11];
            while (i < iJ11) {
                iArr7[i] = y36Var.J();
                i++;
            }
            if ((u92Var.d & 16) != 0) {
                u92Var.e = y36Var.J();
            }
            u92Var.c = new ac2[iJ11];
            if (u92Var.b != 1) {
                Log.d("PdfBox-Android", "Type " + u92Var.b + " GSUB lookup table is not supported and will be ignored");
            } else {
                int i14 = 0;
                while (i14 < iJ11) {
                    ?? r12 = (ac2[]) u92Var.c;
                    long j9 = j7;
                    long j10 = ((long) iArr7[i14]) + j8;
                    y36Var.seek(j10);
                    int iJ12 = y36Var.J();
                    if (iJ12 == 1) {
                        bc2Var = new bc2();
                        bc2Var.a = iJ12;
                        int iJ13 = y36Var.J();
                        bc2Var.c = y36Var.x();
                        bc2Var.b = b(y36Var, j10 + ((long) iJ13));
                    } else {
                        if (iJ12 != 2) {
                            lw.u(ps4.h(iJ12, "Unknown substFormat: "));
                            return;
                        }
                        bc2Var = new cc2();
                        bc2Var.a = iJ12;
                        int iJ14 = y36Var.J();
                        int iJ15 = y36Var.J();
                        bc2Var.c = new int[iJ15];
                        int i15 = 0;
                        while (i15 < iJ15) {
                            bc2Var.c[i15] = y36Var.J();
                            i15++;
                            iJ15 = iJ15;
                        }
                        bc2Var.b = b(y36Var, j10 + ((long) iJ14));
                    }
                    r12[i14] = bc2Var;
                    i14++;
                    j7 = j9;
                    iJ10 = iJ10;
                    iArr6 = iArr6;
                }
            }
            long j11 = j7;
            int i16 = iJ10;
            int[] iArr8 = iArr6;
            u92VarArr[i13] = u92Var;
            i13++;
            j7 = j11;
            iJ10 = i16;
            iArr6 = iArr8;
            i = 0;
        }
        this.h = u92VarArr;
    }
}
