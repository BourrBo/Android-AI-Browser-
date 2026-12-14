package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nb5 implements rs8, cg6 {
    public final /* synthetic */ byte k;

    public /* synthetic */ nb5(byte b) {
        this.k = b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ge6 b(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return ge6.o;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return ge6.n;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return ge6.m;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return ge6.p;
            }
        } else if (str.equals("SSLv3")) {
            return ge6.q;
        }
        lw.n("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static ob5 c(String str) {
        Object next;
        wt1 wt1Var = ob5.o;
        wt1Var.getClass();
        x0 x0Var = new x0(wt1Var, (byte) 0);
        do {
            if (!x0Var.hasNext()) {
                next = null;
                break;
            }
            next = x0Var.next();
        } while (!qp2.o(((ob5) next).name(), str));
        ob5 ob5Var = (ob5) next;
        return ob5Var == null ? ob5.m : ob5Var;
    }

    public static ex5 e(String str, String str2, String str3, String str4) {
        return new ex5(str, cv3.e(str2), str3, str4);
    }

    public ek6 a(zi6 zi6Var, List list) {
        zi6Var.getClass();
        list.getClass();
        List listG = zi6Var.g();
        listG.getClass();
        tj6 tj6Var = (tj6) is0.O0(listG);
        if (tj6Var != null) {
            byte b = 1;
            if (tj6Var.X()) {
                List listG2 = zi6Var.g();
                listG2.getClass();
                ArrayList arrayList = new ArrayList(js0.p0(listG2, 10));
                Iterator it = listG2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((tj6) it.next()).m());
                }
                return new ky5(il3.X(is0.p1(arrayList, list)), b);
            }
        }
        return new ik2((tj6[]) listG.toArray(new tj6[0]), (zj6[]) list.toArray(new zj6[0]), false);
    }

    @Override // com.aibrowser.runtime.cg6
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // com.aibrowser.runtime.rs8
    public Object d(Object obj) {
        switch (this.k) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                nt8 nt8Var = (nt8) obj;
                return new x56(nt8Var.k, nt8Var.l, nt8Var.m, "", null);
            default:
                String str = (String) ((z56) obj).a;
                return str == null ? "" : str;
        }
    }

    public String toString() {
        switch (this.k) {
            case 4:
                return "NULL_VALUE";
            default:
                return super.toString();
        }
    }
}
