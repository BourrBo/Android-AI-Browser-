package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kz6 {
    public static final byte[] a = new byte[0];
    public static final z64 b;

    static {
        xf0 xf0Var = xf0.n;
        xf0[] xf0VarArr = {pc2.f("efbbbf"), pc2.f("feff"), pc2.f("fffe0000"), pc2.f("fffe"), pc2.f("0000feff")};
        ArrayList arrayList = new ArrayList(new rw(xf0VarArr, false));
        ms0.q0(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(-1);
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5) {
            arrayList2.set(qp2.s(arrayList, xf0VarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((xf0) arrayList.get(0)).d() <= 0) {
            lw.n("the empty byte string is not a supported option");
            return;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            xf0 xf0Var2 = (xf0) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                xf0 xf0Var3 = (xf0) arrayList.get(i6);
                xf0Var3.getClass();
                xf0Var2.getClass();
                if (!xf0Var3.m(0, xf0Var2, xf0Var2.d())) {
                    break;
                }
                if (xf0Var3.d() == xf0Var2.d()) {
                    zu3.o("duplicate option: ", xf0Var3);
                    return;
                } else if (((Number) arrayList2.get(i6)).intValue() > ((Number) arrayList2.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    ((Number) arrayList2.remove(i6)).intValue();
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        id0 id0Var = new id0();
        xl0.b(0L, id0Var, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i7 = (int) (id0Var.l / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = id0Var.X();
        }
        b = new z64((xf0[]) Arrays.copyOf(xf0VarArr, 5), iArr);
    }

    public static final void a(ArrayList arrayList, o56 o56Var) {
        if (arrayList.contains(o56Var)) {
            return;
        }
        arrayList.add(o56Var);
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("length=" + j + ", offset=" + j2 + ", count=" + j2);
        }
    }

    public static final void c(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final void d(ty1 ty1Var, pj4 pj4Var) throws IOException {
        ty1Var.getClass();
        try {
            IOException iOException = null;
            for (pj4 pj4Var2 : ty1Var.x(pj4Var)) {
                try {
                    if (ty1Var.D(pj4Var2).b) {
                        d(ty1Var, pj4Var2);
                    }
                    ty1Var.m(pj4Var2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void e(ji1 ji1Var, pj4 pj4Var) {
        ji1Var.getClass();
        pj4Var.getClass();
        try {
            ji1Var.m.m(pj4Var);
        } catch (FileNotFoundException unused) {
        }
    }

    public static final int f(int i, int i2, String str, String str2) {
        str.getClass();
        while (i < i2) {
            if (j06.g0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, char c, int i, int i2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final boolean h(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final int i(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (qp2.A(cCharAt, 31) <= 0 || qp2.A(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int j(int i, String str, int i2) {
        str.getClass();
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int k(int i, String str, int i2) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] l(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean m(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int n(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    public static final int o(oz4 oz4Var) {
        return (oz4Var.d() & 255) | ((oz4Var.d() & 255) << 16) | ((oz4Var.d() & 255) << 8);
    }

    public static final int p(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
