package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class ix extends he {
    public static /* synthetic */ void A0(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        int i4 = (i3 & 2) != 0 ? 0 : 1;
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        y0(objArr, objArr2, i4, i, i2);
    }

    public static byte[] B0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        he.u(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    public static Object[] C0(Object[] objArr, int i, int i2) {
        objArr.getClass();
        he.u(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    public static List D0(int i, Object[] objArr) {
        if (i < 0) {
            lw.e(ps4.i("Requested element count ", i, " is less than zero."));
            return null;
        }
        int length = objArr.length - i;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            lw.e(ps4.i("Requested element count ", length, " is less than zero."));
            return null;
        }
        if (length == 0) {
            return lq1.k;
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return d1(objArr);
        }
        if (length == 1) {
            return qp2.V(objArr[length2 - 1]);
        }
        List listAsList = Arrays.asList(C0(objArr, length2 - length, length2));
        listAsList.getClass();
        return listAsList;
    }

    public static void E0(int i, int i2, Object obj, Object[] objArr) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, obj);
    }

    public static void G0(char[] cArr) {
        int length = cArr.length;
        cArr.getClass();
        Arrays.fill(cArr, 0, length, (char) 0);
    }

    public static void H0(long[] jArr, long j) {
        int length = jArr.length;
        jArr.getClass();
        Arrays.fill(jArr, 0, length, j);
    }

    public static ArrayList I0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object J0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[0];
        }
        zu3.n("Array is empty.");
        return null;
    }

    public static Object K0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static yn2 L0(int[] iArr) {
        return new yn2(0, iArr.length - 1, 1);
    }

    public static int M0(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }

    public static Integer N0(int[] iArr, int i) {
        if (i < 0 || i >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    public static Object O0(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static int P0(Object obj, Object[] objArr) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void Q0(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, k82 k82Var) {
        objArr.getClass();
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            fo2.e(sb, obj, k82Var);
        }
        sb.append(charSequence3);
    }

    public static String R0(byte[] bArr, String str, k82 k82Var, int i) {
        String str2 = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            k82Var = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (k82Var != null) {
                sb.append((CharSequence) k82Var.A(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String S0(Object[] objArr, String str, String str2, String str3, k82 k82Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            k82Var = null;
        }
        StringBuilder sb = new StringBuilder();
        Q0(objArr, sb, str4, str5, str6, "...", k82Var);
        return sb.toString();
    }

    public static Object T0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        zu3.n("Array is empty.");
        return null;
    }

    public static byte[] U0(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    public static Object[] V0(Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, 0, objArrCopyOf, length, length2);
        return objArrCopyOf;
    }

    public static char W0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            zu3.n("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        lw.n("Array has more than one element.");
        return (char) 0;
    }

    public static Object X0(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            zu3.n("Array is empty.");
            return null;
        }
        if (length == 1) {
            return objArr[0];
        }
        lw.n("Array has more than one element.");
        return null;
    }

    public static List Y0(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return qp2.V(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    public static List Z0(double[] dArr) {
        int length = dArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return qp2.V(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static List a1(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return qp2.V(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static List b1(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return qp2.V(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List c1(long[] jArr) {
        int length = jArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return qp2.V(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static List d1(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return qp2.V(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }

    public static List e1(boolean[] zArr) {
        int length = zArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return qp2.V(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static Set f1(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return sq1.k;
        }
        if (length == 1) {
            return hw2.w(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(il3.T(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static ArrayList g1(Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        int iMin = Math.min(objArr.length, objArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new gh4(objArr[i], objArr2[i]));
        }
        return arrayList;
    }

    public static fn5 r0(Object[] objArr) {
        return objArr.length == 0 ? rq1.a : new lx(objArr, (byte) 0);
    }

    public static boolean s0(Object obj, Object[] objArr) {
        objArr.getClass();
        return P0(obj, objArr) >= 0;
    }

    public static boolean t0(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr != null && objArr2 != null && objArr.length == objArr2.length) {
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                Object obj = objArr[i];
                Object obj2 = objArr2[i];
                if (obj != obj2) {
                    if (obj != null && obj2 != null) {
                        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                            if (!t0((Object[]) obj, (Object[]) obj2)) {
                            }
                        } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                            if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            }
                        } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                            if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            }
                        } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                            if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            }
                        } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                            if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            }
                        } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                            if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            }
                        } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                            if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            }
                        } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                            if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            }
                        } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                            if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            }
                        } else if ((obj instanceof fl6) && (obj2 instanceof fl6)) {
                            if (!y98.d(((fl6) obj).a(), ((fl6) obj2).a())) {
                            }
                        } else if ((obj instanceof wl6) && (obj2 instanceof wl6)) {
                            if (!y98.b(((wl6) obj).a(), ((wl6) obj2).a())) {
                            }
                        } else if ((obj instanceof ll6) && (obj2 instanceof ll6)) {
                            if (!y98.c(((ll6) obj).a(), ((ll6) obj2).a())) {
                            }
                        } else if ((obj instanceof ql6) && (obj2 instanceof ql6)) {
                            if (!y98.e(((ql6) obj).a(), ((ql6) obj2).a())) {
                            }
                        } else if (!obj.equals(obj2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void u0(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void v0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void w0(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        cArr.getClass();
        cArr2.getClass();
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
    }

    public static void x0(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        jArr.getClass();
        jArr2.getClass();
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
    }

    public static void y0(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static /* synthetic */ void z0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        v0(i, 0, i2, iArr, iArr2);
    }
}
