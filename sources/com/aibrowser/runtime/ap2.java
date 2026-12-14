package com.aibrowser.runtime;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ap2 extends hs0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap2(byte b, boolean z) {
        super(z);
        this.q = b;
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object a(String str, Bundle bundle) {
        byte b = this.q;
        c60 c60Var = dx3.n;
        ArrayList arrayList = null;
        switch (b) {
            case 0:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                double[] doubleArray = bundle.getDoubleArray(str);
                if (doubleArray != null) {
                    return doubleArray;
                }
                gs7.c(str);
                throw null;
            case 1:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                double[] doubleArray2 = bundle.getDoubleArray(str);
                if (doubleArray2 != null) {
                    return ix.Z0(doubleArray2);
                }
                gs7.c(str);
                throw null;
            case 2:
                if (!l8.x(str, str, bundle) || et2.G(str, bundle)) {
                    return null;
                }
                String[] strArrB = et2.B(str, bundle);
                ArrayList arrayList2 = new ArrayList(strArrB.length);
                for (String str2 : strArrB) {
                    arrayList2.add((String) c60Var.c(str2));
                }
                return (String[]) arrayList2.toArray(new String[0]);
            default:
                if (l8.x(str, str, bundle) && !et2.G(str, bundle)) {
                    List listD1 = ix.d1(et2.B(str, bundle));
                    arrayList = new ArrayList(js0.p0(listD1, 10));
                    Iterator it = listD1.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) c60Var.c((String) it.next()));
                    }
                }
                return arrayList;
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final String b() {
        switch (this.q) {
            case 0:
                return "double[]";
            case 1:
                return "List<Double>";
            case 2:
                return "string_nullable[]";
            default:
                return "List<String?>";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.dx3
    public final Object c(String str) {
        byte b = this.q;
        c60 c60Var = dx3.n;
        switch (b) {
            case 0:
                return new double[]{Double.parseDouble(str)};
            case 1:
                return qp2.V(Double.valueOf(Double.parseDouble(str)));
            case 2:
                return new String[]{c60Var.c(str)};
            default:
                return qp2.V(c60Var.c(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.dx3
    public final Object d(String str, Object obj) {
        byte b = this.q;
        c60 c60Var = dx3.n;
        switch (b) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr == null) {
                    return new double[]{Double.parseDouble(str)};
                }
                double[] dArr2 = {Double.parseDouble(str)};
                int length = dArr.length;
                double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
                System.arraycopy(dArr2, 0, dArrCopyOf, length, 1);
                return dArrCopyOf;
            case 1:
                List list = (List) obj;
                return list != null ? is0.T0(list, qp2.V(Double.valueOf(Double.parseDouble(str)))) : qp2.V(Double.valueOf(Double.parseDouble(str)));
            case 2:
                String[] strArr = (String[]) obj;
                return strArr != null ? (String[]) ix.V0(strArr, new String[]{c60Var.c(str)}) : new String[]{c60Var.c(str)};
            default:
                List list2 = (List) obj;
                return list2 != null ? is0.T0(list2, qp2.V(c60Var.c(str))) : qp2.V(c60Var.c(str));
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final void e(Bundle bundle, String str, Object obj) {
        int i = 0;
        switch (this.q) {
            case 0:
                double[] dArr = (double[]) obj;
                str.getClass();
                if (dArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putDoubleArray(str, dArr);
                }
                break;
            case 1:
                List list = (List) obj;
                str.getClass();
                if (list == null) {
                    bundle.putString(str, null);
                } else {
                    double[] dArr2 = new double[list.size()];
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        dArr2[i] = ((Number) it.next()).doubleValue();
                        i++;
                    }
                    bundle.putDoubleArray(str, dArr2);
                }
                break;
            case 2:
                String[] strArr = (String[]) obj;
                str.getClass();
                if (strArr == null) {
                    bundle.putString(str, null);
                } else {
                    ArrayList arrayList = new ArrayList(strArr.length);
                    for (String str2 : strArr) {
                        if (str2 == null) {
                            str2 = "null";
                        }
                        arrayList.add(str2);
                    }
                    String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                    strArr2.getClass();
                    bundle.putStringArray(str, strArr2);
                }
                break;
            default:
                List<String> list2 = (List) obj;
                str.getClass();
                if (list2 == null) {
                    bundle.putString(str, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(js0.p0(list2, 10));
                    for (String str3 : list2) {
                        if (str3 == null) {
                            str3 = "null";
                        }
                        arrayList2.add(str3);
                    }
                    String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
                    strArr3.getClass();
                    bundle.putStringArray(str, strArr3);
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
                return new double[0];
            case 1:
                return lq1Var;
            case 2:
                return new String[0];
            default:
                return lq1Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aibrowser.runtime.lq1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    @Override // com.aibrowser.runtime.hs0
    public final List h(Object obj) {
        String strEncode;
        String strEncode2;
        byte b = this.q;
        ?? arrayList = lq1.k;
        switch (b) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr != null) {
                    List listZ0 = ix.Z0(dArr);
                    arrayList = new ArrayList(js0.p0(listZ0, 10));
                    Iterator it = listZ0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                if (list != null) {
                    arrayList = new ArrayList(js0.p0(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it2.next()).doubleValue()));
                    }
                }
                break;
            case 2:
                String[] strArr = (String[]) obj;
                if (strArr != null) {
                    arrayList = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        if (str != null) {
                            strEncode = Uri.encode(str, null);
                            strEncode.getClass();
                        } else {
                            strEncode = "null";
                        }
                        arrayList.add(strEncode);
                    }
                }
                break;
            default:
                List<String> list2 = (List) obj;
                if (list2 != null) {
                    arrayList = new ArrayList(js0.p0(list2, 10));
                    for (String str2 : list2) {
                        if (str2 != null) {
                            strEncode2 = Uri.encode(str2, null);
                            strEncode2.getClass();
                        } else {
                            strEncode2 = "null";
                        }
                        arrayList.add(strEncode2);
                    }
                }
                break;
        }
        return arrayList;
    }
}
