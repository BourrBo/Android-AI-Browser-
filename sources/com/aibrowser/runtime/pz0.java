package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pz0 implements xz3 {
    public final String a;

    public pz0(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // com.aibrowser.runtime.u52
    public final ey0 a() {
        this.a.getClass();
        return new ey0();
    }

    @Override // com.aibrowser.runtime.u52
    public final qi4 b() {
        List listT;
        String strSubstring;
        String strSubstring2 = this.a;
        int length = strSubstring2.length();
        lq1 lq1Var = lq1.k;
        if (length == 0) {
            listT = lq1Var;
        } else {
            df3 df3VarF = qp2.F();
            String strSubstring3 = "";
            if (ka8.a(strSubstring2.charAt(0))) {
                int length2 = strSubstring2.length();
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        strSubstring = strSubstring2;
                        break;
                    }
                    if (!ka8.a(strSubstring2.charAt(i))) {
                        strSubstring = strSubstring2.substring(0, i);
                        break;
                    }
                    i++;
                }
                df3VarF.add(new n14(qp2.V(new qz0(strSubstring))));
                int length3 = strSubstring2.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length3) {
                        strSubstring2 = "";
                        break;
                    }
                    if (!ka8.a(strSubstring2.charAt(i2))) {
                        strSubstring2 = strSubstring2.substring(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (strSubstring2.length() > 0) {
                if (ka8.a(strSubstring2.charAt(strSubstring2.length() - 1))) {
                    int length4 = strSubstring2.length();
                    while (true) {
                        length4--;
                        if (-1 >= length4) {
                            break;
                        }
                        if (!ka8.a(strSubstring2.charAt(length4))) {
                            strSubstring3 = strSubstring2.substring(0, length4 + 1);
                            break;
                        }
                    }
                    df3VarF.add(new ym4(strSubstring3));
                    for (int length5 = strSubstring2.length() - 1; -1 < length5; length5--) {
                        if (!ka8.a(strSubstring2.charAt(length5))) {
                            strSubstring2 = strSubstring2.substring(length5 + 1);
                            break;
                        }
                    }
                    df3VarF.add(new n14(qp2.V(new qz0(strSubstring2))));
                } else {
                    df3VarF.add(new ym4(strSubstring2));
                }
            }
            listT = qp2.t(df3VarF);
        }
        return new qi4(listT, lq1Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pz0) {
            return qp2.o(this.a, ((pz0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return l8.j(new StringBuilder("ConstantFormatStructure("), this.a, ')');
    }
}
