package com.aibrowser.runtime;

import android.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends bz1 {
    public static final int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final /* synthetic */ byte a;

    public /* synthetic */ f(byte b2) {
        this.a = b2;
    }

    public static int e(int i, int i2) {
        if (i >= 2048 - i2) {
            return 12;
        }
        if (i >= 1024 - i2) {
            return 11;
        }
        return i >= 512 - i2 ? 10 : 9;
    }

    public static void f(ArrayList arrayList, long j, zm3 zm3Var) throws IOException {
        if (j < 0) {
            zm3Var.a();
            bv1.j("negative array index: ", j, " near offset ", zm3Var.l);
            return;
        }
        if (j < arrayList.size()) {
            return;
        }
        int size = arrayList.size();
        zm3Var.a();
        throw new IOException("array index overflow: " + j + " >= " + size + " near offset " + zm3Var.l);
    }

    public static ArrayList g() {
        ArrayList arrayList = new ArrayList(4096);
        for (int i = 0; i < 256; i++) {
            arrayList.add(new byte[]{(byte) (i & 255)});
        }
        arrayList.add(null);
        arrayList.add(null);
        return arrayList;
    }

    public static void h(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[2048];
        inputStream.read();
        inputStream.read();
        int i = inputStream.read(bArr);
        if (i > 0) {
            Inflater inflater = new Inflater(true);
            inflater.setInput(bArr, 0, i);
            byte[] bArr2 = new byte[1024];
            boolean z = false;
            while (true) {
                try {
                    try {
                        int iInflate = inflater.inflate(bArr2);
                        if (iInflate == 0) {
                            if (inflater.finished() || inflater.needsDictionary() || inputStream.available() == 0) {
                                break;
                                break;
                                break;
                            }
                            inflater.setInput(bArr, 0, inputStream.read(bArr));
                        } else {
                            outputStream.write(bArr2, 0, iInflate);
                            z = true;
                        }
                    } catch (DataFormatException e) {
                        if (!z) {
                            throw e;
                        }
                        Log.w("PdfBox-Android", "FlateFilter: premature end of stream due to a DataFormatException");
                    }
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            }
            inflater.end();
        }
        outputStream.flush();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e9 A[LOOP:6: B:99:0x01e7->B:100:0x01e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:165:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4 A[LOOP:7: B:79:0x019d->B:84:0x01b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e7 A[ADDED_TO_REGION, LOOP:6: B:99:0x01e7->B:100:0x01e9, LOOP_START, PHI: r8
  0x01e7: PHI (r8v8 int) = (r8v0 int), (r8v9 int) binds: [B:98:0x01e5, B:100:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.aibrowser.runtime.bz1
    public final p91 a(InputStream inputStream, OutputStream outputStream, vh0 vh0Var, int i) throws Throwable {
        int i2;
        int i3;
        InputStream inputStream2;
        long j;
        ag0 ag0Var;
        int i4;
        int i5;
        short s;
        int i6;
        int i7;
        d dVar = null;
        switch (this.a) {
            case 0:
                break;
            case 1:
                try {
                    d dVar2 = new d(inputStream);
                    try {
                        wk8.c(dVar2, outputStream);
                        outputStream.flush();
                        wk8.b(dVar2);
                        return new p91(vh0Var);
                    } catch (Throwable th) {
                        th = th;
                        dVar = dVar2;
                        wk8.b(dVar);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            case 2:
                vh0 vh0VarD = bz1.d(vh0Var, i);
                int iR0 = vh0VarD.r0(ci0.I0, null, 1728);
                int iR1 = vh0VarD.r0(ci0.q4, null, 0);
                int iR2 = vh0Var.r0(ci0.g2, ci0.e2, 0);
                if (iR1 <= 0 || iR2 <= 0) {
                    iR2 = Math.max(iR1, iR2);
                }
                int iR3 = vh0VarD.r0(ci0.D2, null, 0);
                boolean zG0 = vh0VarD.g0(ci0.w1, null, false);
                int i8 = iR2 * ((iR0 + 7) / 8);
                byte[] bArr = new byte[i8];
                if (iR3 != 0) {
                    if (iR3 > 0) {
                        j = 1;
                        inputStream2 = inputStream;
                        bArr = bArr;
                        i3 = 3;
                    } else {
                        i3 = 4;
                        inputStream2 = inputStream;
                    }
                    ag0Var = new ag0(inputStream2, iR0, i3, j, zG0);
                    i4 = 0;
                    do {
                        i5 = ag0Var.read(bArr, i4, i8 - i4);
                        if (i5 > -1) {
                            i4 += i5;
                        }
                        if (!vh0VarD.g0(ci0.Z, null, false)) {
                            for (int i9 = 0; i9 < i8; i9++) {
                                bArr[i9] = (byte) ((~bArr[i9]) & 255);
                            }
                        }
                        outputStream.write(bArr);
                        return new p91(vh0Var);
                    } while (i4 < i8);
                    if (!vh0VarD.g0(ci0.Z, null, false)) {
                        while (i9 < i8) {
                            bArr[i9] = (byte) ((~bArr[i9]) & 255);
                        }
                    }
                    outputStream.write(bArr);
                    return new p91(vh0Var);
                }
                byte[] bArr2 = new byte[20];
                int i10 = inputStream.read(bArr2);
                PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 20);
                pushbackInputStream.unread(bArr2, 0, i10);
                byte b2 = bArr2[0];
                if (b2 == 0) {
                    byte b3 = bArr2[1];
                    if ((b3 >> 4) == 1 || b3 == 1) {
                        i7 = 3;
                    } else {
                        s = (short) (((b2 << 8) + (bArr2[1] & 255)) >> 4);
                        i6 = 12;
                        while (true) {
                            if (i6 < i10 * 8) {
                                s = (short) ((s << 1) + ((bArr2[i6 / 8] >> (7 - (i6 % 8))) & 1));
                                if ((s & 4095) == 1) {
                                    i7 = 3;
                                } else {
                                    i6++;
                                }
                            } else {
                                i7 = 2;
                            }
                        }
                    }
                } else {
                    s = (short) (((b2 << 8) + (bArr2[1] & 255)) >> 4);
                    i6 = 12;
                    while (true) {
                        if (i6 < i10 * 8) {
                            s = (short) ((s << 1) + ((bArr2[i6 / 8] >> (7 - (i6 % 8))) & 1));
                            if ((s & 4095) == 1) {
                                i7 = 3;
                            } else {
                                i6++;
                            }
                        } else {
                            i7 = 2;
                        }
                    }
                }
                i3 = i7;
                inputStream2 = pushbackInputStream;
                j = 0;
                ag0Var = new ag0(inputStream2, iR0, i3, j, zG0);
                i4 = 0;
                do {
                    i5 = ag0Var.read(bArr, i4, i8 - i4);
                    if (i5 > -1) {
                        i4 += i5;
                    }
                    if (!vh0VarD.g0(ci0.Z, null, false)) {
                        while (i9 < i8) {
                            bArr[i9] = (byte) ((~bArr[i9]) & 255);
                        }
                    }
                    outputStream.write(bArr);
                    return new p91(vh0Var);
                } while (i4 < i8);
                if (!vh0VarD.g0(ci0.Z, null, false)) {
                    while (i9 < i8) {
                        bArr[i9] = (byte) ((~bArr[i9]) & 255);
                    }
                }
                outputStream.write(bArr);
                return new p91(vh0Var);
            case 3:
                ci0 ci0Var = (ci0) vh0Var.l0(ci0.o3);
                if (ci0Var != null && !ci0Var.equals(ci0.o2)) {
                    bv1.u("Unsupported crypt filter ", ci0Var.k);
                    return null;
                }
                wk8.c(inputStream, outputStream);
                outputStream.flush();
                return new p91(vh0Var);
            case 4:
                n91 n91Var = o91.b;
                wk8.c(inputStream, outputStream);
                return new p91(vh0Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                try {
                    h(inputStream, yl7.a(outputStream, bz1.d(vh0Var, i)));
                    return new p91(vh0Var);
                } catch (DataFormatException e) {
                    Log.e("PdfBox-Android", "FlateFilter: stop reading corrupt stream due to a DataFormatException");
                    throw new IOException(e);
                }
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                vh0 vh0VarD2 = bz1.d(vh0Var, i);
                int iR4 = vh0VarD2.r0(ci0.u1, null, 1);
                if (iR4 != 0 && iR4 != 1) {
                    iR4 = 1;
                }
                OutputStream outputStreamA = yl7.a(outputStream, vh0VarD2);
                ArrayList arrayList = new ArrayList();
                zm3 zm3Var = new zm3(inputStream);
                while (true) {
                    int iE = 9;
                    long j2 = -1;
                    while (true) {
                        try {
                            long jC = zm3Var.c(iE);
                            if (jC == 257) {
                                outputStreamA.flush();
                                return new p91(vh0Var);
                            }
                            if (jC == 256) {
                            }
                            if (jC < arrayList.size()) {
                                byte[] bArr3 = (byte[]) arrayList.get((int) jC);
                                byte b4 = bArr3[0];
                                outputStreamA.write(bArr3);
                                if (j2 != -1) {
                                    f(arrayList, j2, zm3Var);
                                    byte[] bArr4 = (byte[]) arrayList.get((int) j2);
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + 1);
                                    bArrCopyOf[bArr4.length] = b4;
                                    arrayList.add(bArrCopyOf);
                                }
                            } else {
                                f(arrayList, j2, zm3Var);
                                byte[] bArr5 = (byte[]) arrayList.get((int) j2);
                                byte[] bArrCopyOf2 = Arrays.copyOf(bArr5, bArr5.length + 1);
                                bArrCopyOf2[bArr5.length] = bArr5[0];
                                outputStreamA.write(bArrCopyOf2);
                                arrayList.add(bArrCopyOf2);
                            }
                            iE = e(arrayList.size(), iR4);
                            j2 = jC;
                        } catch (EOFException unused) {
                            Log.w("PdfBox-Android", "Premature EOF in LZW stream, EOD code missing");
                        }
                        break;
                    }
                    arrayList = g();
                }
                break;
            default:
                byte[] bArr6 = new byte[128];
                while (true) {
                    int i11 = inputStream.read();
                    if (i11 != -1 && i11 != 128) {
                        if (i11 <= 127) {
                            int i12 = i11 + 1;
                            while (i12 > 0) {
                                int i13 = inputStream.read(bArr6, 0, i12);
                                if (i13 == -1) {
                                }
                                outputStream.write(bArr6, 0, i13);
                                i12 -= i13;
                                break;
                            }
                        } else {
                            int i14 = inputStream.read();
                            if (i14 != -1) {
                                for (int i15 = 0; i15 < 257 - i11; i15++) {
                                    outputStream.write(i14);
                                }
                            }
                        }
                    }
                }
                return new p91(vh0Var);
        }
        while (true) {
            int i16 = inputStream.read();
            if (i16 != -1) {
                while (true) {
                    if (i16 != 0 && i16 != 9 && i16 != 10) {
                        if (i16 != 12 && i16 != 13 && i16 != 32) {
                            if (i16 != -1 && i16 != 62) {
                                int[] iArr = b;
                                if (iArr[i16] == -1) {
                                    StringBuilder sbP = ps4.p("Invalid hex, int: ", i16, " char: ");
                                    sbP.append((char) i16);
                                    Log.e("PdfBox-Android", sbP.toString());
                                }
                                i2 = iArr[i16] * 16;
                                int i17 = inputStream.read();
                                if (i17 != -1 && i17 != 62) {
                                    if (iArr[i17] == -1) {
                                        StringBuilder sbP2 = ps4.p("Invalid hex, int: ", i17, " char: ");
                                        sbP2.append((char) i17);
                                        Log.e("PdfBox-Android", sbP2.toString());
                                    }
                                    outputStream.write(i2 + iArr[i17]);
                                }
                            }
                        }
                    }
                    i16 = inputStream.read();
                }
            }
            outputStream.flush();
            return new p91(vh0Var);
        }
        outputStream.write(i2);
        outputStream.flush();
        return new p91(vh0Var);
    }

    @Override // com.aibrowser.runtime.bz1
    public p91 b(InputStream inputStream, OutputStream outputStream, vh0 vh0Var, int i, o91 o91Var) throws IOException {
        switch (this.a) {
            case 4:
                wk8.c(inputStream, outputStream);
                return new p91(vh0Var);
            default:
                return super.b(inputStream, outputStream, vh0Var, i, o91Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:69:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0079 A[SYNTHETIC] */
    @Override // com.aibrowser.runtime.bz1
    public final void c(ry4 ry4Var, OutputStream outputStream, tm6 tm6Var) throws IOException {
        int i;
        byte[] bArr;
        int iE;
        byte[] bArrCopyOf = null;
        switch (this.a) {
            case 0:
                break;
            case 1:
                e eVar = new e(outputStream);
                eVar.k = 72;
                eVar.o = (byte) 72;
                eVar.l = 0;
                eVar.m = new byte[4];
                eVar.n = new byte[5];
                eVar.p = true;
                eVar.q = '~';
                wk8.c(ry4Var, eVar);
                eVar.close();
                outputStream.flush();
                return;
            case 2:
                wk8.c(ry4Var, new bg0(outputStream, tm6Var.r0(ci0.I0, null, -1), tm6Var.r0(ci0.q4, null, -1)));
                return;
            case 3:
                ci0 ci0Var = (ci0) tm6Var.l0(ci0.o3);
                if (ci0Var != null && !ci0Var.equals(ci0.o2)) {
                    bv1.u("Unsupported crypt filter ", ci0Var.k);
                    return;
                } else {
                    wk8.c(ry4Var, outputStream);
                    outputStream.flush();
                    return;
                }
            case 4:
                throw new UnsupportedOperationException("DCTFilter encoding not implemented, use the JPEGFactory methods instead");
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                try {
                    i = Integer.parseInt(System.getProperty("com.tom_roush.pdfbox.filter.deflatelevel", "-1"));
                    break;
                } catch (NumberFormatException e) {
                    Log.w("PdfBox-Android", e.getMessage(), e);
                    i = -1;
                }
                Deflater deflater = new Deflater(Math.max(-1, Math.min(9, i)));
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(outputStream, deflater);
                wk8.c(ry4Var, deflaterOutputStream);
                deflaterOutputStream.close();
                outputStream.flush();
                deflater.end();
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ArrayList arrayListG = g();
                an3 an3Var = new an3(outputStream);
                an3Var.f(256L, 9);
                int i2 = -1;
                while (true) {
                    int i3 = ry4Var.read();
                    if (i3 == -1) {
                        if (i2 != -1) {
                            an3Var.f(i2, e(arrayListG.size() - 1, 1));
                        }
                        an3Var.f(257L, e(arrayListG.size(), 1));
                        an3Var.f(0L, 7);
                        an3Var.a();
                        an3Var.b(an3Var.l);
                        an3Var.close();
                        return;
                    }
                    byte b2 = (byte) i3;
                    if (bArrCopyOf == null) {
                        bArr = new byte[]{b2};
                    } else {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + 1);
                        bArrCopyOf[bArrCopyOf.length - 1] = b2;
                        int length = 0;
                        int i4 = -1;
                        for (int size = arrayListG.size() - 1; size >= 0; size--) {
                            if (size <= 257) {
                                if (i4 == -1) {
                                    if (bArrCopyOf.length > 1) {
                                        i4 = -1;
                                    }
                                }
                                if (i4 == -1) {
                                    iE = e(arrayListG.size() - 1, 1);
                                    an3Var.f(i2, iE);
                                    arrayListG.add(bArrCopyOf);
                                    if (arrayListG.size() == 4096) {
                                        an3Var.f(256L, iE);
                                        arrayListG = g();
                                    }
                                    bArr = new byte[]{b2};
                                } else {
                                    i2 = i4;
                                }
                            }
                            byte[] bArr2 = (byte[]) arrayListG.get(size);
                            if ((i4 != -1 || bArr2.length > length) && Arrays.equals(bArr2, bArrCopyOf)) {
                                length = bArr2.length;
                                i4 = size;
                            }
                        }
                        if (i4 == -1) {
                            iE = e(arrayListG.size() - 1, 1);
                            an3Var.f(i2, iE);
                            arrayListG.add(bArrCopyOf);
                            if (arrayListG.size() == 4096) {
                                an3Var.f(256L, iE);
                                arrayListG = g();
                            }
                            bArr = new byte[]{b2};
                        } else {
                            i2 = i4;
                        }
                    }
                    bArrCopyOf = bArr;
                    i2 = b2 & 255;
                }
                break;
            default:
                Log.w("PdfBox-Android", "RunLengthDecodeFilter.encode is not implemented yet, skipping this stream.");
                return;
        }
        while (true) {
            int i5 = ry4Var.read();
            if (i5 == -1) {
                outputStream.flush();
                return;
            }
            wm7.e((byte) i5, outputStream);
        }
    }
}
