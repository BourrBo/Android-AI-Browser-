package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hk1 {
    public static final byte[] a = {77, 90};
    public static final byte[] b = {127, 69, 76, 70};
    public static final byte[] c = q06.T("dex\n");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Collection] */
    public static dk1 a(String str, byte[] bArr) {
        ?? arrayList;
        if (bArr.length == 0) {
            return new dk1(false, "The downloaded file is empty.");
        }
        if (b(bArr, a) || b(bArr, b) || b(bArr, c)) {
            return new dk1(false, "Executable content was blocked.");
        }
        String lowerCase = j06.K0(j06.G0(str, ';')).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (q06.c0(lowerCase, "audio/", false) || q06.c0(lowerCase, "video/", false)) {
            if (256 >= bArr.length) {
                arrayList = ix.Y0(bArr);
            } else {
                arrayList = new ArrayList(256);
                int i = 0;
                for (byte b2 : bArr) {
                    arrayList.add(Byte.valueOf(b2));
                    i++;
                    if (i == 256) {
                        break;
                    }
                }
            }
            byte[] bArr2 = new byte[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                bArr2[i2] = ((Number) it.next()).byteValue();
                i2++;
            }
            String lowerCase2 = j06.M0(q06.S(bArr2)).toString().toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (q06.c0(lowerCase2, "<!doctype html", false) || q06.c0(lowerCase2, "<html", false) || q06.c0(lowerCase2, "<script", false)) {
                return new dk1(false, "Media content did not match its declared type.");
            }
        }
        return new dk1(true, null);
    }

    public static boolean b(byte[] bArr, byte[] bArr2) {
        if (bArr.length >= bArr2.length) {
            Iterable yn2Var = new yn2(0, bArr2.length - 1, 1);
            if (!(yn2Var instanceof Collection) || !((Collection) yn2Var).isEmpty()) {
                Iterator it = yn2Var.iterator();
                while (((xn2) it).m) {
                    int iNextInt = ((rn2) it).nextInt();
                    if (bArr[iNextInt] == bArr2[iNextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
