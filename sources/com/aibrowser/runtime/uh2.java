package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uh2 {
    static {
        xf0 xf0Var = xf0.n;
        pc2.h("\"\\");
        pc2.h("\t ,=");
    }

    public static final boolean a(t55 t55Var) {
        if (qp2.o(t55Var.k.b, "HEAD")) {
            return false;
        }
        int i = t55Var.n;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || mz6.e(t55Var) != -1) {
            return true;
        }
        String strA = t55Var.p.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        return "chunked".equalsIgnoreCase(strA);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    public static final void b(sr8 sr8Var, zh2 zh2Var, he2 he2Var) {
        List listUnmodifiableList;
        n11 n11Var;
        String strSubstring;
        sr8Var.getClass();
        zh2Var.getClass();
        he2Var.getClass();
        if (sr8Var == sr8.o) {
            return;
        }
        Pattern pattern = n11.k;
        List listB = he2Var.b("Set-Cookie");
        int size = listB.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            String str = (String) listB.get(i);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = kz6.a;
            char c = ';';
            int iG = kz6.g(str, ';', 0, str.length());
            int iG2 = kz6.g(str, '=', 0, iG);
            if (iG2 == iG) {
                n11Var = null;
                break;
            }
            int iJ = kz6.j(0, str, iG2);
            String strSubstring2 = str.substring(iJ, kz6.k(iJ, str, iG2));
            if (strSubstring2.length() == 0 || kz6.i(strSubstring2) != -1) {
                n11Var = null;
                break;
            }
            int iJ2 = kz6.j(iG2 + 1, str, iG);
            String strSubstring3 = str.substring(iJ2, kz6.k(iJ2, str, iG));
            if (kz6.i(strSubstring3) == -1) {
                int i2 = iG + 1;
                int length = str.length();
                long j = 253402300799999L;
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                long jB = 253402300799999L;
                String str2 = null;
                String strSubstring4 = null;
                long j2 = -1;
                boolean z4 = true;
                String str3 = null;
                while (true) {
                    if (i2 >= length) {
                        if (j2 == Long.MIN_VALUE) {
                            j = Long.MIN_VALUE;
                        } else if (j2 != -1) {
                            long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                            if (j3 >= jCurrentTimeMillis && j3 <= 253402300799999L) {
                                j = j3;
                            }
                        } else {
                            j = jB;
                        }
                        String str4 = zh2Var.d;
                        if (str2 == null) {
                            str2 = str4;
                        } else if (!qp2.o(str4, str2) && (!q06.U(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || iz6.a.d(str4))) {
                            break;
                        }
                        if (str4.length() == str2.length() || yx4.d.a(str2) != null) {
                            if (strSubstring4 == null || !q06.c0(strSubstring4, "/", false)) {
                                String strB = zh2Var.b();
                                int iQ0 = j06.q0(strB, '/', 0, 6);
                                strSubstring4 = iQ0 != 0 ? strB.substring(0, iQ0) : "/";
                            }
                            n11Var = new n11(strSubstring2, strSubstring3, j, str2, strSubstring4, z, z2, z3, z4, str3);
                            break;
                        }
                    } else {
                        int iG3 = kz6.g(str, c, i2, length);
                        int iG4 = kz6.g(str, '=', i2, iG3);
                        int iJ3 = kz6.j(i2, str, iG4);
                        String strSubstring5 = str.substring(iJ3, kz6.k(iJ3, str, iG4));
                        if (iG4 < iG3) {
                            int iJ4 = kz6.j(iG4 + 1, str, iG3);
                            strSubstring = str.substring(iJ4, kz6.k(iJ4, str, iG3));
                        } else {
                            strSubstring = "";
                        }
                        if (strSubstring5.equalsIgnoreCase("expires")) {
                            try {
                                jB = yd8.b(strSubstring.length(), strSubstring);
                                z3 = true;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                            }
                        } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                            try {
                                j2 = Long.parseLong(strSubstring);
                                if (j2 <= 0) {
                                    j2 = Long.MIN_VALUE;
                                }
                            } catch (NumberFormatException e) {
                                Pattern patternCompile = Pattern.compile("-?\\d+");
                                patternCompile.getClass();
                                if (!patternCompile.matcher(strSubstring).matches()) {
                                    throw e;
                                }
                                j2 = q06.c0(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                            }
                            z3 = true;
                        } else if (strSubstring5.equalsIgnoreCase("domain")) {
                            if (q06.U(strSubstring, ".", false)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String strB2 = iz6.b(j06.w0(".", strSubstring));
                            if (strB2 == null) {
                                throw new IllegalArgumentException();
                            }
                            str2 = strB2;
                            z4 = false;
                        } else if (strSubstring5.equalsIgnoreCase("path")) {
                            strSubstring4 = strSubstring;
                        } else if (strSubstring5.equalsIgnoreCase("secure")) {
                            z = true;
                        } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                            z2 = true;
                        } else if (strSubstring5.equalsIgnoreCase("samesite")) {
                            str3 = strSubstring;
                        }
                        i2 = iG3 + 1;
                        c = ';';
                    }
                }
            }
            n11Var = null;
            break;
            if (n11Var != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(n11Var);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null) {
            listUnmodifiableList = lq1.k;
        }
        listUnmodifiableList.isEmpty();
    }
}
