package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g06 implements pi4 {
    public final fr2 a;
    public final String b;
    public final f06 c = new f06();

    public g06(Collection collection, fr2 fr2Var, String str) {
        int i;
        this.a = fr2Var;
        this.b = str;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.length() <= 0) {
                lw.e("Found an empty string in ".concat(this.b));
                throw null;
            }
            f06 f06Var = this.c;
            int length = str2.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str2.charAt(i2);
                List list = f06Var.a;
                String strValueOf = String.valueOf(cCharAt);
                int size = list.size();
                qp2.f0(list.size(), size);
                int i3 = size - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > i3) {
                        i = -(i4 + 1);
                        break;
                    }
                    i = (i4 + i3) >>> 1;
                    int iQ = b91.q((String) ((gh4) list.get(i)).k, strValueOf);
                    if (iQ < 0) {
                        i4 = i + 1;
                    } else if (iQ <= 0) {
                        break;
                    } else {
                        i3 = i - 1;
                    }
                }
                if (i < 0) {
                    f06 f06Var2 = new f06();
                    list.add((-i) - 1, new gh4(String.valueOf(cCharAt), f06Var2));
                    f06Var = f06Var2;
                } else {
                    f06Var = (f06) ((gh4) list.get(i)).l;
                }
            }
            if (f06Var.b) {
                lw.e(ps4.l("The string '", str2, "' was passed several times"));
                throw null;
            }
            f06Var.b = true;
        }
        b(this.c);
    }

    public static final void b(f06 f06Var) {
        List<gh4> list = f06Var.a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b((f06) ((gh4) it.next()).l);
        }
        ArrayList arrayList = new ArrayList();
        for (gh4 gh4Var : list) {
            String str = (String) gh4Var.k;
            f06 f06Var2 = (f06) gh4Var.l;
            boolean z = f06Var2.b;
            List list2 = f06Var2.a;
            if (z || list2.size() != 1) {
                arrayList.add(new gh4(str, f06Var2));
            } else {
                gh4 gh4Var2 = (gh4) is0.Z0(list2);
                String str2 = (String) gh4Var2.k;
                arrayList.add(new gh4(str + str2, (f06) gh4Var2.l));
            }
        }
        list.clear();
        list.addAll(is0.d1(arrayList, new j31((byte) 24)));
    }

    @Override // com.aibrowser.runtime.pi4
    public final Object a(s11 s11Var, CharSequence charSequence, int i) {
        String str;
        f06 f06Var;
        boolean zV0;
        CharSequence charSequence2;
        charSequence.getClass();
        k15 k15Var = new k15();
        k15Var.k = i;
        f06 f06Var2 = this.c;
        Integer numValueOf = null;
        loop0: while (k15Var.k <= charSequence.length()) {
            if (f06Var2.b) {
                numValueOf = Integer.valueOf(k15Var.k);
            }
            Iterator it = f06Var2.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                gh4 gh4Var = (gh4) it.next();
                str = (String) gh4Var.k;
                f06Var = (f06) gh4Var.l;
                int i2 = k15Var.k;
                str.getClass();
                if (charSequence instanceof String) {
                    zV0 = q06.b0(i2, (String) charSequence, str, false);
                    charSequence2 = charSequence;
                } else {
                    CharSequence charSequence3 = charSequence;
                    zV0 = j06.v0(charSequence3, i2, str, 0, str.length(), false);
                    charSequence2 = charSequence3;
                }
                if (zV0) {
                    break;
                }
                charSequence = charSequence2;
            }
            k15Var.k = str.length() + k15Var.k;
            f06Var2 = f06Var;
            charSequence = charSequence2;
        }
        CharSequence charSequence4 = charSequence;
        if (numValueOf == null) {
            return new li4(i, new m14((byte) 1, i, this, charSequence4, k15Var));
        }
        String string = charSequence4.subSequence(i, numValueOf.intValue()).toString();
        fr2 fr2Var = this.a;
        Object objO = fr2Var.o(s11Var, string);
        return objO == null ? numValueOf : new li4(i, new f30(objO, string, fr2Var, (byte) 12));
    }
}
