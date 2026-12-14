package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jd8 {
    public static final void a(Throwable th, z72 z72Var) {
        b(th, z72Var);
    }

    public static final boolean b(Throwable th, z72 z72Var) {
        List listAsList;
        Object objInvoke;
        th.getClass();
        Integer num = oq2.a;
        ah1 ah1Var = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            suppressed.getClass();
            listAsList = Arrays.asList(suppressed);
            listAsList.getClass();
        } else {
            Method method = un4.b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                listAsList = lq1.k;
            } else {
                listAsList = Arrays.asList((Throwable[]) objInvoke);
                listAsList.getClass();
            }
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            if (((Throwable) listAsList.get(i)) instanceof ah1) {
                return false;
            }
        }
        try {
            uw0 uw0Var = (uw0) z72Var.a();
            if (uw0Var != null) {
                boolean z2 = uw0Var.b;
                List list = uw0Var.a;
                if (z2) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((ww0) list.get(i2)).getClass();
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                }
            }
            if (z) {
                uw0Var.getClass();
                ah1Var = new ah1(uw0Var);
            }
        } catch (Throwable th2) {
            ah1Var = th2;
        }
        if (ah1Var != null) {
            oh8.a(th, ah1Var);
        }
        return z;
    }

    public static int c(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iC = kd8.c(obj);
        int i2 = iC & i;
        int iD = d(i2, obj3);
        if (iD != 0) {
            int i3 = ~i;
            int i4 = iC & i3;
            int i5 = -1;
            while (true) {
                int i6 = iD - 1;
                int i7 = iArr[i6];
                int i8 = i7 & i;
                if ((i7 & i3) != i4 || !yd8.c(obj, objArr[i6]) || (objArr2 != null && !yd8.c(obj2, objArr2[i6]))) {
                    if (i8 == 0) {
                        break;
                    }
                    i5 = i6;
                    iD = i8;
                } else {
                    if (i5 == -1) {
                        f(i2, i8, obj3);
                        return i6;
                    }
                    iArr[i5] = (iArr[i5] & i3) | (i8 & i);
                    return i6;
                }
            }
        }
        return -1;
    }

    public static int d(int i, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i] : ((int[]) obj)[i];
    }

    public static Object e(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            lw.n(ps4.h(i, "must be power of 2 between 2^1 and 2^30: "));
            return null;
        }
        if (i <= 256) {
            return new byte[i];
        }
        return i <= 65536 ? new short[i] : new int[i];
    }

    public static void f(int i, int i2, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }
}
