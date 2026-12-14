package com.aibrowser.runtime;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class b60 extends hs0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b60(byte b, boolean z) {
        super(z);
        this.q = b;
    }

    public static int[] i(String str) {
        return new int[]{((Number) dx3.b.c(str)).intValue()};
    }

    public static long[] j(String str) {
        return new long[]{((Number) dx3.e.c(str)).longValue()};
    }

    public static boolean[] k(String str) {
        return new boolean[]{((Boolean) dx3.k.c(str)).booleanValue()};
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object a(String str, Bundle bundle) {
        switch (this.q) {
            case 0:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                boolean[] booleanArray = bundle.getBooleanArray(str);
                if (booleanArray != null) {
                    return booleanArray;
                }
                gs7.c(str);
                throw null;
            case 1:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                boolean[] booleanArray2 = bundle.getBooleanArray(str);
                if (booleanArray2 != null) {
                    return ix.e1(booleanArray2);
                }
                gs7.c(str);
                throw null;
            case 2:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                float[] floatArray = bundle.getFloatArray(str);
                if (floatArray != null) {
                    return floatArray;
                }
                gs7.c(str);
                throw null;
            case 3:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                float[] floatArray2 = bundle.getFloatArray(str);
                if (floatArray2 != null) {
                    return ix.a1(floatArray2);
                }
                gs7.c(str);
                throw null;
            case 4:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                int[] intArray = bundle.getIntArray(str);
                if (intArray != null) {
                    return intArray;
                }
                gs7.c(str);
                throw null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                int[] intArray2 = bundle.getIntArray(str);
                if (intArray2 != null) {
                    return ix.b1(intArray2);
                }
                gs7.c(str);
                throw null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                long[] longArray = bundle.getLongArray(str);
                if (longArray != null) {
                    return longArray;
                }
                gs7.c(str);
                throw null;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                long[] longArray2 = bundle.getLongArray(str);
                if (longArray2 != null) {
                    return ix.c1(longArray2);
                }
                gs7.c(str);
                throw null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                return et2.B(str, bundle);
            default:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                return ix.d1(et2.B(str, bundle));
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final String b() {
        switch (this.q) {
            case 0:
                return "boolean[]";
            case 1:
                return "List<Boolean>";
            case 2:
                return "float[]";
            case 3:
                return "List<Float>";
            case 4:
                return "integer[]";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "List<Int>";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "long[]";
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "List<Long>";
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return "string[]";
            default:
                return "List<String>";
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object c(String str) {
        switch (this.q) {
            case 0:
                return k(str);
            case 1:
                return qp2.V(dx3.k.c(str));
            case 2:
                return new float[]{Float.parseFloat(str)};
            case 3:
                return qp2.V(Float.valueOf(Float.parseFloat(str)));
            case 4:
                return i(str);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return qp2.V(dx3.b.c(str));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return j(str);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return qp2.V(dx3.e.c(str));
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new String[]{str};
            default:
                return qp2.V(str);
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object d(String str, Object obj) {
        switch (this.q) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return k(str);
                }
                boolean[] zArrK = k(str);
                int length = zArr.length;
                boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(zArrK, 0, zArrCopyOf, length, 1);
                return zArrCopyOf;
            case 1:
                List list = (List) obj;
                c60 c60Var = dx3.k;
                return list != null ? is0.T0(list, qp2.V(c60Var.c(str))) : qp2.V(c60Var.c(str));
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return new float[]{Float.parseFloat(str)};
                }
                float[] fArr2 = {Float.parseFloat(str)};
                int length2 = fArr.length;
                float[] fArrCopyOf = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(fArr2, 0, fArrCopyOf, length2, 1);
                return fArrCopyOf;
            case 3:
                List list2 = (List) obj;
                return list2 != null ? is0.T0(list2, qp2.V(Float.valueOf(Float.parseFloat(str)))) : qp2.V(Float.valueOf(Float.parseFloat(str)));
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return i(str);
                }
                int[] iArrI = i(str);
                int length3 = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(iArrI, 0, iArrCopyOf, length3, 1);
                return iArrCopyOf;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                List list3 = (List) obj;
                c60 c60Var2 = dx3.b;
                return list3 != null ? is0.T0(list3, qp2.V(c60Var2.c(str))) : qp2.V(c60Var2.c(str));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return j(str);
                }
                long[] jArrJ = j(str);
                int length4 = jArr.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(jArrJ, 0, jArrCopyOf, length4, 1);
                return jArrCopyOf;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = (List) obj;
                c60 c60Var3 = dx3.e;
                return list4 != null ? is0.T0(list4, qp2.V(c60Var3.c(str))) : qp2.V(c60Var3.c(str));
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                String[] strArr = (String[]) obj;
                return strArr != null ? (String[]) ix.V0(strArr, new String[]{str}) : new String[]{str};
            default:
                List list5 = (List) obj;
                return list5 != null ? is0.T0(list5, qp2.V(str)) : qp2.V(str);
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final void e(Bundle bundle, String str, Object obj) {
        int i = 0;
        switch (this.q) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                str.getClass();
                if (zArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, zArr);
                }
                break;
            case 1:
                List list = (List) obj;
                str.getClass();
                if (list == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, is0.g1(list));
                }
                break;
            case 2:
                float[] fArr = (float[]) obj;
                str.getClass();
                if (fArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putFloatArray(str, fArr);
                }
                break;
            case 3:
                List list2 = (List) obj;
                str.getClass();
                if (list2 == null) {
                    bundle.putString(str, null);
                } else {
                    float[] fArr2 = new float[list2.size()];
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        fArr2[i] = ((Number) it.next()).floatValue();
                        i++;
                    }
                    bundle.putFloatArray(str, fArr2);
                }
                break;
            case 4:
                int[] iArr = (int[]) obj;
                str.getClass();
                if (iArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putIntArray(str, iArr);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                List list3 = (List) obj;
                str.getClass();
                if (list3 != null) {
                    bundle.putIntArray(str, is0.i1(list3));
                }
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                long[] jArr = (long[]) obj;
                str.getClass();
                if (jArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putLongArray(str, jArr);
                }
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = (List) obj;
                str.getClass();
                if (list4 == null) {
                    bundle.putString(str, null);
                } else {
                    long[] jArr2 = new long[list4.size()];
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        jArr2[i] = ((Number) it2.next()).longValue();
                        i++;
                    }
                    bundle.putLongArray(str, jArr2);
                }
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                String[] strArr = (String[]) obj;
                str.getClass();
                if (strArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putStringArray(str, strArr);
                }
                break;
            default:
                List list5 = (List) obj;
                str.getClass();
                if (list5 == null) {
                    bundle.putString(str, null);
                } else {
                    String[] strArr2 = (String[]) list5.toArray(new String[0]);
                    strArr2.getClass();
                    bundle.putStringArray(str, strArr2);
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.hs0
    public final Object g() {
        byte b = this.q;
        lq1 lq1Var = lq1.k;
        switch (b) {
            case 0:
                return new boolean[0];
            case 1:
                return lq1Var;
            case 2:
                return new float[0];
            case 3:
                return lq1Var;
            case 4:
                return new int[0];
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return lq1Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new long[0];
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return lq1Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new String[0];
            default:
                return lq1Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.aibrowser.runtime.lq1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    @Override // com.aibrowser.runtime.hs0
    public final List h(Object obj) {
        byte b = this.q;
        ?? arrayList = lq1.k;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr != null) {
                    List listE1 = ix.e1(zArr);
                    arrayList = new ArrayList(js0.p0(listE1, 10));
                    Iterator it = listE1.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                if (list != null) {
                    arrayList = new ArrayList(js0.p0(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(String.valueOf(((Boolean) it2.next()).booleanValue()));
                    }
                }
                break;
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr != null) {
                    List listA1 = ix.a1(fArr);
                    arrayList = new ArrayList(js0.p0(listA1, 10));
                    Iterator it3 = listA1.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it3.next()).floatValue()));
                    }
                }
                break;
            case 3:
                List list2 = (List) obj;
                if (list2 != null) {
                    arrayList = new ArrayList(js0.p0(list2, 10));
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it4.next()).floatValue()));
                    }
                }
                break;
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr != null) {
                    List listB1 = ix.b1(iArr);
                    arrayList = new ArrayList(js0.p0(listB1, 10));
                    Iterator it5 = listB1.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it5.next()).intValue()));
                    }
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                List list3 = (List) obj;
                if (list3 != null) {
                    arrayList = new ArrayList(js0.p0(list3, 10));
                    Iterator it6 = list3.iterator();
                    while (it6.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it6.next()).intValue()));
                    }
                }
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                long[] jArr = (long[]) obj;
                if (jArr != null) {
                    List listC1 = ix.c1(jArr);
                    arrayList = new ArrayList(js0.p0(listC1, 10));
                    Iterator it7 = listC1.iterator();
                    while (it7.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it7.next()).longValue()));
                    }
                }
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = (List) obj;
                if (list4 != null) {
                    arrayList = new ArrayList(js0.p0(list4, 10));
                    Iterator it8 = list4.iterator();
                    while (it8.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it8.next()).longValue()));
                    }
                }
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                String[] strArr = (String[]) obj;
                if (strArr != null) {
                    arrayList = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        str.getClass();
                        String strEncode = Uri.encode(str, null);
                        strEncode.getClass();
                        arrayList.add(strEncode);
                    }
                }
                break;
            default:
                List<String> list5 = (List) obj;
                if (list5 != null) {
                    arrayList = new ArrayList(js0.p0(list5, 10));
                    for (String str2 : list5) {
                        str2.getClass();
                        String strEncode2 = Uri.encode(str2, null);
                        strEncode2.getClass();
                        arrayList.add(strEncode2);
                    }
                }
                break;
        }
        return arrayList;
    }
}
