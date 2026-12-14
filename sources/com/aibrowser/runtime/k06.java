package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k06 extends fo2 {
    public static String M(String str) {
        return hn5.M(new eg6(new lx(str, (byte) 4), new h30("    ", (byte) 17)), "\n", 62);
    }

    public static String N(String str) throws IOException {
        int length;
        Comparable comparable;
        List listT0 = j06.t0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT0) {
            if (!j06.o0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!rl3.P(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listT0.size();
        xn5 xn5Var = new xn5((byte) 5);
        int size = listT0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listT0) {
            int i = length + 1;
            if (length < 0) {
                qp2.l0();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == size) && j06.o0(str3)) {
                str3 = null;
            } else {
                str3.getClass();
                if (iIntValue < 0) {
                    lw.e(ps4.i("Requested character count ", iIntValue, " is less than zero."));
                    return null;
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                String str4 = (String) xn5Var.A(str3.substring(length4));
                if (str4 != null) {
                    str3 = str4;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            length = i;
        }
        StringBuilder sb = new StringBuilder(length3);
        is0.K0(arrayList3, sb, "\n", null, null, null, 124);
        return sb.toString();
    }

    public static String O(String str) throws IOException {
        String str2;
        if (j06.o0("|")) {
            lw.n("marginPrefix must be non-blank string.");
            return null;
        }
        List listT0 = j06.t0(str);
        int length = str.length();
        listT0.size();
        xn5 xn5Var = new xn5((byte) 5);
        int size = listT0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listT0) {
            int i2 = i + 1;
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            String str3 = (String) obj;
            if ((i == 0 || i == size) && j06.o0(str3)) {
                str3 = null;
            } else {
                int length2 = str3.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!rl3.P(str3.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && q06.b0(i3, str3, "|", false)) ? str3.substring("|".length() + i3) : null;
                if (strSubstring != null && (str2 = (String) xn5Var.A(strSubstring)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        is0.K0(arrayList, sb, "\n", null, null, null, 124);
        return sb.toString();
    }
}
