package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gs7 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(zg1[] zg1VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (zg1 zg1Var : zg1VarArr) {
            length += ((((zg1Var.g * 2) + 7) & (-8)) / 8) + (zg1Var.e * 2) + b(bArr, zg1Var.a, zg1Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + zg1Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, js7.c)) {
            int length2 = zg1VarArr.length;
            while (i < length2) {
                zg1 zg1Var2 = zg1VarArr[i];
                l(byteArrayOutputStream, zg1Var2, b(bArr, zg1Var2.a, zg1Var2.b));
                k(byteArrayOutputStream, zg1Var2);
                i++;
            }
        } else {
            for (zg1 zg1Var3 : zg1VarArr) {
                l(byteArrayOutputStream, zg1Var3, b(bArr, zg1Var3.a, zg1Var3.b));
            }
            int length3 = zg1VarArr.length;
            while (i < length3) {
                k(byteArrayOutputStream, zg1VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(byte[] bArr, String str, String str2) {
        byte[] bArr2 = js7.e;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = js7.d;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return ps4.n(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static final void c(String str) {
        str.getClass();
        throw new IllegalArgumentException(ps4.l("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    public static int[] d(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iD = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iD += (int) ah8.d(byteArrayInputStream, 2);
            iArr[i2] = iD;
        }
        return iArr;
    }

    public static zg1[] e(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, zg1[] zg1VarArr) throws IOException {
        byte[] bArr3 = js7.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, js7.g)) {
                lw.r("Unsupported meta version");
                return null;
            }
            int iD = (int) ah8.d(fileInputStream, 2);
            byte[] bArrC = ah8.c(fileInputStream, (int) ah8.d(fileInputStream, 4), (int) ah8.d(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                lw.r("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
            try {
                zg1[] zg1VarArrG = g(byteArrayInputStream, bArr2, iD, zg1VarArr);
                byteArrayInputStream.close();
                return zg1VarArrG;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(js7.a, bArr2)) {
            lw.r("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            lw.r("Unsupported meta version");
            return null;
        }
        int iD2 = (int) ah8.d(fileInputStream, 1);
        byte[] bArrC2 = ah8.c(fileInputStream, (int) ah8.d(fileInputStream, 4), (int) ah8.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            lw.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrC2);
        try {
            zg1[] zg1VarArrF = f(byteArrayInputStream2, iD2, zg1VarArr);
            byteArrayInputStream2.close();
            return zg1VarArrF;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static zg1[] f(ByteArrayInputStream byteArrayInputStream, int i, zg1[] zg1VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new zg1[0];
        }
        if (i != zg1VarArr.length) {
            lw.r("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iD = (int) ah8.d(byteArrayInputStream, 2);
            iArr[i2] = (int) ah8.d(byteArrayInputStream, 2);
            strArr[i2] = new String(ah8.b(byteArrayInputStream, iD), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            zg1 zg1Var = zg1VarArr[i3];
            if (!zg1Var.b.equals(strArr[i3])) {
                lw.r("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            zg1Var.e = i4;
            zg1Var.h = d(byteArrayInputStream, i4);
        }
        return zg1VarArr;
    }

    public static zg1[] g(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, zg1[] zg1VarArr) throws IOException {
        zg1 zg1Var;
        if (byteArrayInputStream.available() == 0) {
            return new zg1[0];
        }
        if (i != zg1VarArr.length) {
            lw.r("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            ah8.d(byteArrayInputStream, 2);
            String str = new String(ah8.b(byteArrayInputStream, (int) ah8.d(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jD = ah8.d(byteArrayInputStream, 4);
            int iD = (int) ah8.d(byteArrayInputStream, 2);
            if (zg1VarArr.length <= 0) {
                zg1Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i3 = 0;
            while (true) {
                if (i3 >= zg1VarArr.length) {
                    zg1Var = null;
                    break;
                }
                if (zg1VarArr[i3].b.equals(strSubstring)) {
                    zg1Var = zg1VarArr[i3];
                    break;
                }
                i3++;
            }
            if (zg1Var == null) {
                lw.r("Missing profile key: ".concat(str));
                return null;
            }
            zg1Var.d = jD;
            int[] iArrD = d(byteArrayInputStream, iD);
            if (Arrays.equals(bArr, js7.e)) {
                zg1Var.e = iD;
                zg1Var.h = iArrD;
            }
        }
        return zg1VarArr;
    }

    public static zg1[] h(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, js7.b)) {
            lw.r("Unsupported version");
            return null;
        }
        int iD = (int) ah8.d(fileInputStream, 1);
        byte[] bArrC = ah8.c(fileInputStream, (int) ah8.d(fileInputStream, 4), (int) ah8.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            lw.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
        try {
            zg1[] zg1VarArrI = i(byteArrayInputStream, str, iD);
            byteArrayInputStream.close();
            return zg1VarArrI;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static zg1[] i(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new zg1[0];
        }
        zg1[] zg1VarArr = new zg1[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iD = (int) ah8.d(byteArrayInputStream, 2);
            int iD2 = (int) ah8.d(byteArrayInputStream, 2);
            zg1VarArr[i3] = new zg1(str, new String(ah8.b(byteArrayInputStream, iD), StandardCharsets.UTF_8), ah8.d(byteArrayInputStream, 4), iD2, (int) ah8.d(byteArrayInputStream, 4), (int) ah8.d(byteArrayInputStream, 4), new int[iD2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            zg1 zg1Var = zg1VarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = zg1Var.f;
            int i6 = zg1Var.g;
            TreeMap treeMap = zg1Var.i;
            int i7 = iAvailable - i5;
            int iD3 = i2;
            while (byteArrayInputStream.available() > i7) {
                iD3 += (int) ah8.d(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iD3), 1);
                int iD4 = (int) ah8.d(byteArrayInputStream, 2);
                while (iD4 > 0) {
                    ah8.d(byteArrayInputStream, 2);
                    int iD5 = (int) ah8.d(byteArrayInputStream, 1);
                    if (iD5 != 6 && iD5 != 7) {
                        while (iD5 > 0) {
                            ah8.d(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iD6 = (int) ah8.d(byteArrayInputStream, 1); iD6 > 0; iD6--) {
                                ah8.d(byteArrayInputStream, 2);
                            }
                            iD5--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iD4--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                lw.r("Read too much data during profile line parse");
                return null;
            }
            zg1Var.h = d(byteArrayInputStream, zg1Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(ah8.b(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return zg1VarArr;
    }

    public static boolean j(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, zg1[] zg1VarArr) throws IOException {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = js7.a;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = js7.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(zg1VarArr, bArr3);
                ah8.e(byteArrayOutputStream, zg1VarArr.length, 1);
                ah8.e(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrA2 = ah8.a(bArrA);
                ah8.e(byteArrayOutputStream, bArrA2.length, 4);
                byteArrayOutputStream.write(bArrA2);
                return true;
            }
            byte[] bArr4 = js7.d;
            if (Arrays.equals(bArr, bArr4)) {
                ah8.e(byteArrayOutputStream, zg1VarArr.length, 1);
                for (zg1 zg1Var : zg1VarArr) {
                    int size = zg1Var.i.size() * 4;
                    String strB = b(bArr4, zg1Var.a, zg1Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    ah8.f(byteArrayOutputStream, strB.getBytes(charset).length);
                    ah8.f(byteArrayOutputStream, zg1Var.h.length);
                    ah8.e(byteArrayOutputStream, size, 4);
                    ah8.e(byteArrayOutputStream, zg1Var.c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = zg1Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        ah8.f(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        ah8.f(byteArrayOutputStream, 0);
                    }
                    for (int i3 : zg1Var.h) {
                        ah8.f(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = js7.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA3 = a(zg1VarArr, bArr5);
                ah8.e(byteArrayOutputStream, zg1VarArr.length, 1);
                ah8.e(byteArrayOutputStream, bArrA3.length, 4);
                byte[] bArrA4 = ah8.a(bArrA3);
                ah8.e(byteArrayOutputStream, bArrA4.length, 4);
                byteArrayOutputStream.write(bArrA4);
                return true;
            }
            byte[] bArr6 = js7.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            ah8.f(byteArrayOutputStream, zg1VarArr.length);
            for (zg1 zg1Var2 : zg1VarArr) {
                String str = zg1Var2.a;
                TreeMap treeMap = zg1Var2.i;
                String strB2 = b(bArr6, str, zg1Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                ah8.f(byteArrayOutputStream, strB2.getBytes(charset2).length);
                ah8.f(byteArrayOutputStream, treeMap.size());
                ah8.f(byteArrayOutputStream, zg1Var2.h.length);
                ah8.e(byteArrayOutputStream, zg1Var2.c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    ah8.f(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : zg1Var2.h) {
                    ah8.f(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            ah8.f(byteArrayOutputStream2, zg1VarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (zg1 zg1Var3 : zg1VarArr) {
                ah8.e(byteArrayOutputStream2, zg1Var3.c, 4);
                ah8.e(byteArrayOutputStream2, zg1Var3.d, 4);
                ah8.e(byteArrayOutputStream2, zg1Var3.g, 4);
                String strB3 = b(bArr2, zg1Var3.a, zg1Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                ah8.f(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            ly6 ly6Var = new ly6(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(ly6Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int i8 = 0;
            while (i7 < zg1VarArr.length) {
                try {
                    zg1 zg1Var4 = zg1VarArr[i7];
                    ah8.f(byteArrayOutputStream3, i7);
                    ah8.f(byteArrayOutputStream3, zg1Var4.e);
                    i8 = i8 + 4 + (zg1Var4.e * i5);
                    int[] iArr = zg1Var4.h;
                    int length3 = iArr.length;
                    int i9 = i2;
                    while (i2 < length3) {
                        int i10 = iArr[i2];
                        ah8.f(byteArrayOutputStream3, i10 - i9);
                        i2++;
                        i5 = i5;
                        i9 = i10;
                    }
                    i7++;
                    i2 = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            int i11 = i5;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray2.length);
            }
            ly6 ly6Var2 = new ly6(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(ly6Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < zg1VarArr.length) {
                try {
                    zg1 zg1Var5 = zg1VarArr[i12];
                    Iterator it3 = zg1Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m(byteArrayOutputStream5, iIntValue, zg1Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            n(byteArrayOutputStream6, zg1Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            ah8.f(byteArrayOutputStream4, i12);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i13 + 6;
                            ArrayList arrayList4 = arrayList3;
                            ah8.e(byteArrayOutputStream4, length4, 4);
                            ah8.f(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i13 = i14 + length4;
                            i12++;
                            arrayList3 = arrayList4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            ly6 ly6Var3 = new ly6(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList2.add(ly6Var3);
            long size2 = 12 + ((long) (arrayList2.size() * 16));
            ah8.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                ly6 ly6Var4 = (ly6) arrayList2.get(i15);
                int i16 = ly6Var4.a;
                byte[] bArr7 = ly6Var4.b;
                int i17 = i11;
                if (i16 == 1) {
                    i = 0;
                } else if (i16 == i17) {
                    i = 1;
                } else if (i16 == 3) {
                    i = i17;
                } else if (i16 == 4) {
                    i = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    i = 4;
                }
                ah8.e(byteArrayOutputStream, i, 4);
                ah8.e(byteArrayOutputStream, size2, 4);
                if (ly6Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrA5 = ah8.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrA5);
                    ah8.e(byteArrayOutputStream, bArrA5.length, 4);
                    ah8.e(byteArrayOutputStream, length5, 4);
                    length = bArrA5.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    ah8.e(byteArrayOutputStream, bArr7.length, 4);
                    ah8.e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i15++;
                arrayList5 = arrayList;
                i11 = i17;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i18));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, zg1 zg1Var) throws IOException {
        n(byteArrayOutputStream, zg1Var);
        int i = zg1Var.g;
        int[] iArr = zg1Var.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            ah8.f(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : zg1Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, zg1 zg1Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        ah8.f(byteArrayOutputStream, str.getBytes(charset).length);
        ah8.f(byteArrayOutputStream, zg1Var.e);
        ah8.e(byteArrayOutputStream, zg1Var.f, 4);
        ah8.e(byteArrayOutputStream, zg1Var.c, 4);
        ah8.e(byteArrayOutputStream, zg1Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, int i, zg1 zg1Var) throws IOException {
        int i2 = zg1Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : zg1Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, zg1 zg1Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : zg1Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ah8.f(byteArrayOutputStream, iIntValue - i);
                ah8.f(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }
}
