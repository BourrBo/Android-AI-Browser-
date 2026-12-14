package com.aibrowser.runtime;

import android.graphics.Bitmap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lm7 {
    public static final vs0 a = vs0.D;
    public static final float b = 1.0f;
    public static final dq5 c = dq5.o;
    public static final vs0 d = vs0.z;
    public static final float e = 1.0f;
    public static final float f = 0.38f;
    public static final float g = 8.0f;
    public static final float h = 1.0f;
    public static final float i = 3.0f;
    public static final float j = 1.0f;

    /* JADX WARN: Code duplicated, block: B:403:0x075b  */
    /* JADX WARN: Code duplicated, block: B:406:0x0763 A[LOOP:36: B:402:0x0759->B:406:0x0763, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:412:0x0771  */
    /* JADX WARN: Code duplicated, block: B:441:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:616:0x0766 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x076b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:651:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf A[EDGE_INSN: B:66:0x00cf->B:69:0x00d6 BREAK  A[LOOP:49: B:50:0x00ab->B:63:0x00c8]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4 A[EDGE_INSN: B:68:0x00d4->B:69:0x00d6 BREAK  A[LOOP:49: B:50:0x00ab->B:63:0x00c8]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [int] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31, types: [int] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33, types: [int] */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35, types: [int] */
    /* JADX WARN: Type inference failed for: r14v58 */
    /* JADX WARN: Type inference failed for: r9v26, types: [int] */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    public static final void a(int i2, z72 z72Var, z92 z92Var, String str) throws mi2 {
        int i3;
        boolean z;
        boolean z2;
        gq3 gq3Var;
        char cCharAt;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        char c2;
        int[] iArr2;
        ab2 ab2Var;
        ab2 ab2Var2;
        ar6 ar6Var;
        char c3;
        ab2 ab2Var3;
        char c4;
        boolean z3;
        z72 z72Var2 = z72Var;
        z92 z92Var2 = z92Var;
        z72Var2.getClass();
        z92Var2.X(1061377665);
        int i13 = i2 | (z92Var.f(str) ? 4 : 2) | (z92Var2.h(z72Var2) ? 32 : 16);
        if (z92Var2.N(i13 & 1, (i13 & 19) != 18)) {
            String strJ0 = j06.J0(512, j06.K0(str).toString());
            boolean zF = z92Var2.f(strJ0);
            Object objK = z92Var2.K();
            if (zF || objK == dx0.a) {
                if (j06.o0(strJ0)) {
                    strJ0 = "about:blank";
                }
                if (strJ0.isEmpty()) {
                    lw.n("Found empty contents");
                    return;
                }
                Charset charset = zq1.b;
                Charset charset2 = h06.b;
                gq3 gq3Var2 = gq3.BYTE;
                if (charset2 == null || !charset2.equals(charset)) {
                    i3 = 0;
                    z = false;
                    z2 = false;
                    while (true) {
                        if (i3 < strJ0.length()) {
                            cCharAt = strJ0.charAt(i3);
                            if (cCharAt >= '0' || cCharAt > '9') {
                                iArr = zq1.a;
                                if (cCharAt < '`') {
                                    i4 = iArr[cCharAt];
                                } else {
                                    i4 = -1;
                                }
                                if (i4 != -1) {
                                    z = true;
                                }
                            } else {
                                z2 = true;
                            }
                            i3++;
                        } else if (z) {
                            gq3Var = gq3.ALPHANUMERIC;
                            break;
                        } else if (z2) {
                            gq3Var = gq3.NUMERIC;
                            break;
                        }
                        gq3Var = gq3Var2;
                        break;
                    }
                }
                byte[] bytes = strJ0.getBytes(h06.b);
                int length = bytes.length;
                if (length % 2 != 0) {
                    z3 = false;
                    break;
                }
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        z3 = true;
                        break;
                    }
                    int i15 = bytes[i14] & 255;
                    if ((i15 < 129 || i15 > 159) && (i15 < 224 || i15 > 235)) {
                        z3 = false;
                        break;
                    }
                    i14 += 2;
                }
                if (!z3) {
                    i3 = 0;
                    z = false;
                    z2 = false;
                    while (true) {
                        if (i3 < strJ0.length()) {
                            cCharAt = strJ0.charAt(i3);
                            if (cCharAt >= '0') {
                                iArr = zq1.a;
                                if (cCharAt < '`') {
                                    i4 = iArr[cCharAt];
                                } else {
                                    i4 = -1;
                                }
                                if (i4 != -1) {
                                    z = true;
                                }
                            } else {
                                iArr = zq1.a;
                                if (cCharAt < '`') {
                                    i4 = iArr[cCharAt];
                                } else {
                                    i4 = -1;
                                }
                                if (i4 != -1) {
                                    z = true;
                                }
                            }
                            i3++;
                        } else if (z) {
                            gq3Var = gq3.ALPHANUMERIC;
                            break;
                        } else if (z2) {
                            gq3Var = gq3.NUMERIC;
                            break;
                        }
                        gq3Var = gq3Var2;
                        break;
                    }
                }
                gq3Var = gq3.KANJI;
                r40 r40Var = new r40();
                r40Var.c(gq3Var.l, 4);
                r40 r40Var2 = new r40();
                int iOrdinal = gq3Var.ordinal();
                int i16 = 10;
                if (iOrdinal == 1) {
                    int length2 = strJ0.length();
                    int i17 = 0;
                    while (i17 < length2) {
                        int iCharAt = strJ0.charAt(i17) - '0';
                        int i18 = i17 + 2;
                        if (i18 < length2) {
                            r40Var2.c(((strJ0.charAt(i17 + 1) - '0') * 10) + (iCharAt * 100) + (strJ0.charAt(i18) - '0'), i16);
                            i17 += 3;
                        } else {
                            i17++;
                            if (i17 < length2) {
                                r40Var2.c((iCharAt * 10) + (strJ0.charAt(i17) - '0'), 7);
                                i17 = i18;
                            } else {
                                r40Var2.c(iCharAt, 4);
                            }
                        }
                        i16 = 10;
                    }
                } else if (iOrdinal == 2) {
                    int length3 = strJ0.length();
                    int i19 = 0;
                    while (i19 < length3) {
                        char cCharAt2 = strJ0.charAt(i19);
                        int[] iArr3 = zq1.a;
                        int i20 = cCharAt2 < '`' ? iArr3[cCharAt2] : -1;
                        if (i20 == -1) {
                            throw new mi2();
                        }
                        int i21 = i19 + 1;
                        if (i21 < length3) {
                            char cCharAt3 = strJ0.charAt(i21);
                            int i22 = cCharAt3 < '`' ? iArr3[cCharAt3] : -1;
                            if (i22 == -1) {
                                throw new mi2();
                            }
                            r40Var2.c((i20 * 45) + i22, 11);
                            i21 = i19 + 2;
                            c4 = 6;
                        } else {
                            c4 = 6;
                            r40Var2.c(i20, 6);
                        }
                        i19 = i21;
                    }
                } else if (iOrdinal == 4) {
                    for (byte b2 : strJ0.getBytes(charset)) {
                        r40Var2.c(b2, 8);
                    }
                } else {
                    if (iOrdinal != 6) {
                        throw new mi2("Invalid mode: " + gq3Var);
                    }
                    Charset charset3 = h06.b;
                    if (charset3 == null) {
                        throw new mi2("SJIS Charset not supported on this platform");
                    }
                    byte[] bytes2 = strJ0.getBytes(charset3);
                    if (bytes2.length % 2 != 0) {
                        throw new mi2("Kanji byte size not even");
                    }
                    int length4 = bytes2.length - 1;
                    for (int i23 = 0; i23 < length4; i23 += 2) {
                        int i24 = (bytes2[i23 + 1] & 255) | ((bytes2[i23] & 255) << 8);
                        int i25 = (i24 < 33088 || i24 > 40956) ? (i24 < 57408 || i24 > 60351) ? -1 : i24 - 49472 : i24 - 33088;
                        if (i25 == -1) {
                            throw new mi2("Invalid byte sequence");
                        }
                        r40Var2.c(((i25 >> 8) * 192) + (i25 & 255), 13);
                    }
                }
                int i26 = 1;
                int iA = gq3Var.a(ar6.a(1)) + r40Var.l + r40Var2.l;
                int i27 = 1;
                while (true) {
                    if (i27 > 40) {
                        throw new mi2("Data too big");
                    }
                    ar6 ar6VarA = ar6.a(i27);
                    if (zq1.a(iA, ar6VarA, 1)) {
                        int iA2 = gq3Var.a(ar6VarA) + r40Var.l + r40Var2.l;
                        int i28 = 1;
                        while (true) {
                            if (i28 > 40) {
                                throw new mi2("Data too big");
                            }
                            ar6 ar6VarA2 = ar6.a(i28);
                            if (zq1.a(iA2, ar6VarA2, i26)) {
                                r40 r40Var3 = new r40();
                                int i29 = r40Var.l;
                                r40Var3.d(i29);
                                for (int i30 = 0; i30 < i29; i30++) {
                                    r40Var3.a(r40Var.e(i30));
                                }
                                int iF = gq3Var == gq3Var2 ? r40Var2.f() : strJ0.length();
                                int iA3 = gq3Var.a(ar6VarA2);
                                int i31 = 1 << iA3;
                                if (iF >= i31) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(iF);
                                    sb.append(" is bigger than ");
                                    sb.append(i31 - 1);
                                    throw new mi2(sb.toString());
                                }
                                r40Var3.c(iF, iA3);
                                int i32 = r40Var2.l;
                                r40Var3.d(r40Var3.l + i32);
                                for (int i33 = 0; i33 < i32; i33++) {
                                    r40Var3.a(r40Var2.e(i33));
                                }
                                zq6 zq6Var = ar6VarA2.b[ps4.x(1)];
                                int i34 = ar6VarA2.c;
                                byte b3 = zq6Var.a;
                                yq6[] yq6VarArr = zq6Var.b;
                                int i35 = 0;
                                for (yq6 yq6Var : yq6VarArr) {
                                    i35 += yq6Var.a;
                                }
                                int i36 = i34 - (i35 * b3);
                                int i37 = i36 * 8;
                                if (r40Var3.l > i37) {
                                    throw new mi2("data bits cannot fit in the QR Code" + r40Var3.l + " > " + i37);
                                }
                                for (int i38 = 0; i38 < 4 && r40Var3.l < i37; i38++) {
                                    r40Var3.a(false);
                                }
                                boolean z4 = false;
                                int i39 = r40Var3.l & 7;
                                if (i39 > 0) {
                                    while (i39 < 8) {
                                        r40Var3.a(z4);
                                        i39++;
                                        z4 = false;
                                    }
                                }
                                int iF2 = i36 - r40Var3.f();
                                for (int i40 = 0; i40 < iF2; i40++) {
                                    r40Var3.c((i40 & 1) == 0 ? 236 : 17, 8);
                                }
                                if (r40Var3.l != i37) {
                                    throw new mi2("Bits size does not equal capacity");
                                }
                                int i41 = 0;
                                for (yq6 yq6Var2 : yq6VarArr) {
                                    i41 += yq6Var2.a;
                                }
                                if (r40Var3.f() != i36) {
                                    throw new mi2("Number of bits and data bytes does not match");
                                }
                                ArrayList arrayList = new ArrayList(i41);
                                int i42 = 0;
                                int i43 = 0;
                                int iMax = 0;
                                int iMax2 = 0;
                                while (i42 < i41) {
                                    int[] iArr4 = new int[1];
                                    int i44 = i13;
                                    int[] iArr5 = new int[1];
                                    if (i42 >= i41) {
                                        throw new mi2("Block ID too large");
                                    }
                                    int i45 = i34 % i41;
                                    int i46 = i41 - i45;
                                    int i47 = i34 / i41;
                                    int i48 = i36 / i41;
                                    int i49 = i48 + 1;
                                    int i50 = i47 - i48;
                                    int i51 = (i47 + 1) - i49;
                                    if (i50 != i51) {
                                        throw new mi2("EC bytes mismatch");
                                    }
                                    if (i41 != i46 + i45) {
                                        throw new mi2("RS blocks mismatch");
                                    }
                                    if (i34 != ((i49 + i51) * i45) + ((i48 + i50) * i46)) {
                                        throw new mi2("Total bytes mismatch");
                                    }
                                    if (i42 < i46) {
                                        c2 = 0;
                                        iArr4[0] = i48;
                                        iArr5[0] = i50;
                                    } else {
                                        c2 = 0;
                                        iArr4[0] = i49;
                                        iArr5[0] = i51;
                                    }
                                    int i52 = iArr4[c2];
                                    byte[] bArr = new byte[i52];
                                    int i53 = i43 * 8;
                                    int i54 = i42;
                                    int i55 = 0;
                                    while (i55 < i52) {
                                        int i56 = i55;
                                        int i57 = i41;
                                        int i58 = 0;
                                        for (int i59 = 0; i59 < 8; i59++) {
                                            if (r40Var3.e(i53)) {
                                                i58 = (1 << (7 - i59)) | i58;
                                            }
                                            i53++;
                                        }
                                        bArr[i56] = (byte) i58;
                                        i55 = i56 + 1;
                                        i41 = i57;
                                    }
                                    int i60 = i41;
                                    int i61 = iArr5[0];
                                    int i62 = i52 + i61;
                                    int[] iArr6 = new int[i62];
                                    int i63 = 0;
                                    while (i63 < i52) {
                                        iArr6[i63] = bArr[i63] & 255;
                                        i63++;
                                        i62 = i62;
                                    }
                                    int i64 = i62;
                                    za2 za2Var = za2.g;
                                    ArrayList arrayList2 = new ArrayList();
                                    r40 r40Var4 = r40Var3;
                                    arrayList2.add(new ab2(za2Var, new int[]{1}));
                                    if (i61 == 0) {
                                        lw.n("No error correction bytes");
                                        return;
                                    }
                                    int i65 = i64 - i61;
                                    if (i65 <= 0) {
                                        lw.n("No data bytes provided");
                                        return;
                                    }
                                    if (i61 >= arrayList2.size()) {
                                        ab2 ab2Var4 = (ab2) ps4.e(1, arrayList2);
                                        int size = arrayList2.size();
                                        while (size <= i61) {
                                            int i66 = size;
                                            int[] iArr7 = {1, za2Var.a[(size - 1) + (za2Var.f ? 1 : 0)]};
                                            if (iArr7[0] == 0) {
                                                ar6Var = ar6VarA2;
                                                int i67 = 1;
                                                while (i67 < 2 && iArr7[i67] == 0) {
                                                    i67++;
                                                }
                                                if (i67 == 2) {
                                                    c3 = 0;
                                                    iArr7 = new int[]{0};
                                                } else {
                                                    c3 = 0;
                                                    int i68 = 2 - i67;
                                                    int[] iArr8 = new int[i68];
                                                    System.arraycopy(iArr7, i67, iArr8, 0, i68);
                                                    iArr7 = iArr8;
                                                }
                                            } else {
                                                ar6Var = ar6VarA2;
                                                c3 = 0;
                                            }
                                            ab2 ab2Var5 = ab2Var4;
                                            za2 za2Var2 = ab2Var5.a;
                                            if (!za2Var2.equals(za2Var)) {
                                                lw.n("GenericGFPolys do not have same GenericGF field");
                                                return;
                                            }
                                            if (ab2Var5.c() || iArr7[c3] == 0) {
                                                ab2Var3 = za2Var2.c;
                                            } else {
                                                int[] iArr9 = ab2Var5.b;
                                                int length5 = iArr9.length;
                                                int length6 = iArr7.length;
                                                int[] iArr10 = iArr7;
                                                int[] iArr11 = new int[(length5 + length6) - 1];
                                                int i69 = 0;
                                                while (i69 < length5) {
                                                    int i70 = i69;
                                                    int i71 = iArr9[i70];
                                                    int i72 = length5;
                                                    int i73 = 0;
                                                    while (i73 < length6) {
                                                        int i74 = i70 + i73;
                                                        int i75 = i73;
                                                        iArr11[i74] = iArr11[i74] ^ za2Var2.a(i71, iArr10[i75]);
                                                        i73 = i75 + 1;
                                                    }
                                                    i69 = i70 + 1;
                                                    length5 = i72;
                                                }
                                                ab2Var3 = new ab2(za2Var2, iArr11);
                                            }
                                            arrayList2.add(ab2Var3);
                                            ab2Var4 = ab2Var3;
                                            size = i66 + 1;
                                            ar6VarA2 = ar6Var;
                                            i34 = i34;
                                            i36 = i36;
                                        }
                                    }
                                    int i76 = i34;
                                    int i77 = i36;
                                    ar6 ar6Var2 = ar6VarA2;
                                    ab2 ab2Var6 = (ab2) arrayList2.get(i61);
                                    int[] iArr12 = new int[i65];
                                    System.arraycopy(iArr6, 0, iArr12, 0, i65);
                                    if (i65 == 0) {
                                        zu3.m();
                                        return;
                                    }
                                    if (i65 > 1 && iArr12[0] == 0) {
                                        int i78 = 1;
                                        while (i78 < i65 && iArr12[i78] == 0) {
                                            i78++;
                                        }
                                        if (i78 == i65) {
                                            iArr12 = new int[]{0};
                                        } else {
                                            int i79 = i65 - i78;
                                            int[] iArr13 = new int[i79];
                                            System.arraycopy(iArr12, i78, iArr13, 0, i79);
                                            iArr12 = iArr13;
                                        }
                                    }
                                    if (i61 < 0) {
                                        zu3.m();
                                        return;
                                    }
                                    int length7 = iArr12.length;
                                    int[] iArr14 = new int[length7 + i61];
                                    int i80 = 0;
                                    while (i80 < length7) {
                                        iArr14[i80] = za2Var.a(iArr12[i80], 1);
                                        i80++;
                                        i65 = i65;
                                    }
                                    int i81 = i65;
                                    ab2 ab2Var7 = new ab2(za2Var, iArr14);
                                    za2 za2Var3 = ab2Var6.a;
                                    int[] iArr15 = ab2Var6.b;
                                    boolean zEquals = za2Var.equals(za2Var3);
                                    ab2 ab2Var8 = za2Var.c;
                                    if (!zEquals) {
                                        lw.n("GenericGFPolys do not have same GenericGF field");
                                        return;
                                    }
                                    if (ab2Var6.c()) {
                                        lw.n("Divide by 0");
                                        return;
                                    }
                                    int i82 = iArr15[(iArr15.length - 1) - ab2Var6.b()];
                                    if (i82 == 0) {
                                        throw new ArithmeticException();
                                    }
                                    int i83 = za2Var.a[(za2Var.d - za2Var.b[i82]) - 1];
                                    ab2 ab2VarA = ab2Var8;
                                    ab2 ab2VarA2 = ab2Var7;
                                    while (true) {
                                        ab2 ab2Var9 = ab2Var8;
                                        if (ab2VarA2.b() < ab2Var6.b() || ab2VarA2.c()) {
                                            break;
                                        }
                                        int iB = ab2VarA2.b() - ab2Var6.b();
                                        int iB2 = ab2VarA2.b();
                                        int[] iArr16 = ab2VarA2.b;
                                        int iA4 = za2Var.a(iArr16[(iArr16.length - 1) - iB2], i83);
                                        za2 za2Var4 = ab2Var6.a;
                                        if (iB < 0) {
                                            zu3.m();
                                            return;
                                        }
                                        if (iA4 == 0) {
                                            ab2Var = za2Var4.c;
                                            iArr2 = iArr15;
                                        } else {
                                            int length8 = iArr15.length;
                                            int[] iArr17 = new int[length8 + iB];
                                            iArr2 = iArr15;
                                            int i84 = 0;
                                            while (i84 < length8) {
                                                iArr17[i84] = za2Var4.a(iArr2[i84], iA4);
                                                i84++;
                                                length8 = length8;
                                            }
                                            ab2Var = new ab2(za2Var4, iArr17);
                                        }
                                        if (iB < 0) {
                                            zu3.m();
                                            return;
                                        }
                                        if (iA4 == 0) {
                                            ab2Var2 = ab2Var9;
                                        } else {
                                            int[] iArr18 = new int[iB + 1];
                                            iArr18[0] = iA4;
                                            ab2Var2 = new ab2(za2Var, iArr18);
                                        }
                                        ab2VarA = ab2VarA.a(ab2Var2);
                                        ab2VarA2 = ab2VarA2.a(ab2Var);
                                        ab2Var8 = ab2Var9;
                                        i83 = i83;
                                        ab2Var6 = ab2Var6;
                                        iArr15 = iArr2;
                                    }
                                    int[] iArr19 = new ab2[]{ab2VarA, ab2VarA2}[1].b;
                                    int length9 = i61 - iArr19.length;
                                    for (int i85 = 0; i85 < length9; i85++) {
                                        iArr6[i81 + i85] = 0;
                                    }
                                    System.arraycopy(iArr19, 0, iArr6, i81 + length9, iArr19.length);
                                    byte[] bArr2 = new byte[i61];
                                    for (int i86 = 0; i86 < i61; i86++) {
                                        bArr2[i86] = (byte) iArr6[i52 + i86];
                                    }
                                    arrayList.add(new k50(bArr, bArr2));
                                    iMax = Math.max(iMax, i52);
                                    iMax2 = Math.max(iMax2, i61);
                                    i43 += iArr4[0];
                                    i42 = i54 + 1;
                                    i13 = i44;
                                    r40Var3 = r40Var4;
                                    i41 = i60;
                                    ar6VarA2 = ar6Var2;
                                    i34 = i76;
                                    i36 = i77;
                                }
                                i5 = i13;
                                int i87 = i34;
                                ar6 ar6Var3 = ar6VarA2;
                                if (i36 != i43) {
                                    throw new mi2("Data bytes does not match offset");
                                }
                                r40 r40Var5 = new r40();
                                for (int i88 = 0; i88 < iMax; i88++) {
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        byte[] bArr3 = ((k50) it.next()).a;
                                        if (i88 < bArr3.length) {
                                            r40Var5.c(bArr3[i88], 8);
                                        }
                                    }
                                }
                                for (int i89 = 0; i89 < iMax2; i89++) {
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        byte[] bArr4 = ((k50) it2.next()).b;
                                        if (i89 < bArr4.length) {
                                            r40Var5.c(bArr4[i89], 8);
                                        }
                                    }
                                }
                                if (i87 != r40Var5.f()) {
                                    StringBuilder sbP = ps4.p("Interleaving error: ", i87, " and ");
                                    sbP.append(r40Var5.f());
                                    sbP.append(" differ.");
                                    throw new mi2(sbP.toString());
                                }
                                int i90 = (ar6Var3.a * 4) + 17;
                                boolean z5 = false;
                                pf0 pf0Var = new pf0(i90, i90, (byte) 0);
                                int i91 = pf0Var.m;
                                int i92 = pf0Var.l;
                                int i93 = Integer.MAX_VALUE;
                                int i94 = 0;
                                int i95 = -1;
                                while (i94 < 8) {
                                    mn7.a(r40Var5, 1, ar6Var3, i94, pf0Var);
                                    int iA5 = jq8.a(pf0Var, z5) + jq8.a(pf0Var, true);
                                    byte[][] bArr5 = (byte[][]) pf0Var.n;
                                    ?? r11 = z5;
                                    for (?? r9 = r9; r9 < i91 - 1; r9++) {
                                        byte[] bArr6 = bArr5[r9];
                                        ?? r14 = r11;
                                        ?? r12 = z5;
                                        while (r12 < i92 - 1) {
                                            byte b4 = bArr6[r12];
                                            int i96 = r12 + 1;
                                            if (b4 == bArr6[i96]) {
                                                byte[] bArr7 = bArr5[r9 + 1];
                                                if (b4 == bArr7[r12] && b4 == bArr7[i96]) {
                                                    r14++;
                                                }
                                            }
                                            r12 = i96;
                                            r14 = r14;
                                        }
                                        r11 = r14;
                                        z5 = false;
                                    }
                                    int i97 = (r11 * 3) + iA5;
                                    int i98 = 0;
                                    int i99 = 0;
                                    while (i98 < i91) {
                                        int i100 = 0;
                                        while (i100 < i92) {
                                            byte[] bArr8 = bArr5[i98];
                                            int i101 = i100 + 6;
                                            if (i101 < i92) {
                                                i6 = i99;
                                                byte b5 = 1;
                                                if (bArr8[i100] == 1 && bArr8[i100 + 1] == 0 && bArr8[i100 + 2] == 1 && bArr8[i100 + 3] == 1 && bArr8[i100 + 4] == 1 && bArr8[i100 + 5] == 0 && bArr8[i101] == 1) {
                                                    int i102 = i100 - 4;
                                                    if (i102 < 0 || bArr8.length < i100) {
                                                        i10 = i100 + 7;
                                                        i11 = i100 + 11;
                                                        if (i10 >= 0 && bArr8.length >= i11) {
                                                            while (true) {
                                                                if (i10 < i11) {
                                                                    i12 = i10;
                                                                    if (bArr8[i10] == 1) {
                                                                        i10 = i12 + 1;
                                                                    }
                                                                } else {
                                                                    i99 = i6 + 1;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        while (true) {
                                                            if (i102 < i100) {
                                                                if (bArr8[i102] == b5) {
                                                                    i10 = i100 + 7;
                                                                    i11 = i100 + 11;
                                                                    if (i10 >= 0) {
                                                                        while (true) {
                                                                            if (i10 < i11) {
                                                                                i12 = i10;
                                                                                if (bArr8[i10] == 1) {
                                                                                    i10 = i12 + 1;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    i102++;
                                                                    b5 = 1;
                                                                }
                                                            }
                                                            i99 = i6 + 1;
                                                        }
                                                    }
                                                }
                                                i7 = i98 + 6;
                                                if (i7 < i91) {
                                                    byte b6 = 1;
                                                    if (bArr5[i98][i100] != 1 && bArr5[i98 + 1][i100] == 0 && bArr5[i98 + 2][i100] == 1 && bArr5[i98 + 3][i100] == 1 && bArr5[i98 + 4][i100] == 1 && bArr5[i98 + 5][i100] == 0 && bArr5[i7][i100] == 1) {
                                                        int i103 = i98 - 4;
                                                        if (i103 < 0 || bArr5.length < i98) {
                                                            i9 = i98 + 7;
                                                            int i104 = i98 + 11;
                                                            if (i9 >= 0 || bArr5.length < i104) {
                                                                i8 = i98;
                                                            } else {
                                                                while (true) {
                                                                    if (i9 < i104) {
                                                                        i8 = i98;
                                                                        if (bArr5[i9][i100] != 1) {
                                                                            i9++;
                                                                            i98 = i8;
                                                                        }
                                                                    } else {
                                                                        i8 = i98;
                                                                        i99++;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            while (true) {
                                                                if (i103 < i98) {
                                                                    if (bArr5[i103][i100] == b6) {
                                                                        i9 = i98 + 7;
                                                                        int i105 = i98 + 11;
                                                                        if (i9 >= 0) {
                                                                            i8 = i98;
                                                                        } else {
                                                                            i8 = i98;
                                                                        }
                                                                    } else {
                                                                        i103++;
                                                                        b6 = 1;
                                                                    }
                                                                }
                                                                i8 = i98;
                                                                i99++;
                                                            }
                                                        }
                                                    } else {
                                                        i8 = i98;
                                                    }
                                                } else {
                                                    i8 = i98;
                                                }
                                                i100++;
                                                i98 = i8;
                                            } else {
                                                i6 = i99;
                                            }
                                            i99 = i6;
                                            i7 = i98 + 6;
                                            if (i7 < i91) {
                                                byte b7 = 1;
                                                if (bArr5[i98][i100] != 1) {
                                                    i8 = i98;
                                                } else {
                                                    i8 = i98;
                                                }
                                            } else {
                                                i8 = i98;
                                            }
                                            i100++;
                                            i98 = i8;
                                        }
                                        i98++;
                                    }
                                    int i106 = (i99 * 40) + i97;
                                    int i107 = 0;
                                    int i108 = 0;
                                    while (i107 < i91) {
                                        byte[] bArr9 = bArr5[i107];
                                        int i109 = i108;
                                        for (int i110 = 0; i110 < i92; i110++) {
                                            if (bArr9[i110] == 1) {
                                                i109++;
                                            }
                                        }
                                        i107++;
                                        i108 = i109;
                                    }
                                    int i111 = i91 * i92;
                                    int iAbs = (((Math.abs((i108 * 2) - i111) * 10) / i111) * 10) + i106;
                                    if (iAbs < i93) {
                                        i93 = iAbs;
                                        i95 = i94;
                                    }
                                    i94++;
                                    z5 = false;
                                }
                                mn7.a(r40Var5, 1, ar6Var3, i95, pf0Var);
                                int i112 = i92 + 8;
                                int i113 = i91 + 8;
                                int iMax3 = Math.max(768, i112);
                                int iMax4 = Math.max(768, i113);
                                int iMin = Math.min(iMax3 / i112, iMax4 / i113);
                                int i114 = (iMax3 - (i92 * iMin)) / 2;
                                int i115 = (iMax4 - (i91 * iMin)) / 2;
                                byte b8 = 1;
                                if (iMax3 >= 1 && iMax4 >= 1) {
                                    int i116 = (iMax3 + 31) / 32;
                                    int[] iArr20 = new int[i116 * iMax4];
                                    int i117 = 0;
                                    while (i117 < i91) {
                                        int i118 = i114;
                                        int i119 = 0;
                                        while (i119 < i92) {
                                            if (pf0Var.b(i119, i117) == b8) {
                                                if (i115 < 0 || i118 < 0) {
                                                    lw.n("Left and top must be nonnegative");
                                                    return;
                                                }
                                                if (iMin < b8 || iMin < b8) {
                                                    lw.n("Height and width must be at least 1");
                                                    return;
                                                }
                                                int i120 = i118 + iMin;
                                                int i121 = i115 + iMin;
                                                if (i121 > iMax4 || i120 > iMax3) {
                                                    lw.n("The region must fit inside the matrix");
                                                    return;
                                                }
                                                int i122 = i115;
                                                while (i122 < i121) {
                                                    int i123 = i122 * i116;
                                                    int i124 = iMin;
                                                    for (int i125 = i118; i125 < i120; i125++) {
                                                        int i126 = (i125 / 32) + i123;
                                                        iArr20[i126] = iArr20[i126] | (1 << (i125 & 31));
                                                    }
                                                    i122++;
                                                    iMin = i124;
                                                }
                                            }
                                            int i127 = iMin;
                                            i119++;
                                            i118 += i127;
                                            iMin = i127;
                                            b8 = 1;
                                        }
                                        i117++;
                                        i115 += iMin;
                                        b8 = 1;
                                    }
                                    int[] iArr21 = new int[589824];
                                    int i128 = 0;
                                    while (true) {
                                        if (i128 >= 768) {
                                            break;
                                        }
                                        int i129 = 0;
                                        for (int i130 = 768; i129 < i130; i130 = 768) {
                                            iArr21[(i128 * 768) + i129] = ((iArr20[(i129 / 32) + (i128 * i116)] >>> (i129 & 31)) & 1) != 0 ? -16777216 : -1;
                                            i129++;
                                        }
                                        i128++;
                                    }
                                    objK = Bitmap.createBitmap(iArr21, 768, 768, Bitmap.Config.ARGB_8888);
                                    objK.getClass();
                                    z92Var2 = z92Var;
                                    z92Var2.g0(objK);
                                    break;
                                }
                                lw.n("Both dimensions must be greater than 0");
                                return;
                            }
                            i28++;
                            i26 = 1;
                            i13 = i13;
                        }
                    } else {
                        i27++;
                        i13 = i13;
                    }
                }
            } else {
                i5 = i13;
            }
            z72Var2 = z72Var;
            ea8.a(z72Var2, ds3.e0(-79023989, new j8(z72Var2, (byte) 7), z92Var2), null, null, yl7.b, ds3.e0(-1492217201, new ik3((Bitmap) objK, (byte) 1), z92Var2), z92Var2, ((i5 >> 3) & 14) | 221232, 12);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kk3(str, z72Var2, i2, (byte) 2);
        }
    }

    public static vs0 b() {
        return a;
    }

    public static float c() {
        return b;
    }

    public static dq5 d() {
        return c;
    }

    public static vs0 e() {
        return d;
    }

    public static float f() {
        return e;
    }

    public static float g() {
        return f;
    }

    public static float h() {
        return g;
    }

    public static float i() {
        return h;
    }

    public static float j() {
        return i;
    }

    public static float k() {
        return j;
    }
}
