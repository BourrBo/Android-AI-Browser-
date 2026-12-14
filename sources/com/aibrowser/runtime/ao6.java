package com.aibrowser.runtime;

import java.net.IDN;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ao6 {
    public static final Set a = ix.f1(new String[]{"http", "https"});
    public static final m35 b = new m35("(?:\\d{1,3}\\.){3}\\d{1,3}");
    public static final Set c = ix.f1(new Character[]{':', '.', 'a', 'b', 'c', 'd', 'e', 'f', 'A', 'B', 'C', 'D', 'E', 'F'});

    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    public static bo6 a(String str) {
        Object a65Var;
        String lowerCase;
        String strSubstring;
        String lowerCase2;
        Object zn6Var;
        Object a65Var2;
        String rawAuthority;
        String scheme;
        str.getClass();
        try {
            a65Var = new URI(j06.K0(str).toString());
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        URI uri = (URI) a65Var;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            lowerCase = null;
        } else {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (uri != null && (rawAuthority = uri.getRawAuthority()) != null) {
            if (q06.c0(rawAuthority, "[", false)) {
                int iL0 = j06.l0(rawAuthority, ']', 0, 6);
                if (iL0 > 1) {
                    strSubstring = rawAuthority.substring(1, iL0);
                    String strSubstring2 = rawAuthority.substring(iL0 + 1);
                    int i = 0;
                    while (true) {
                        if (i >= strSubstring.length()) {
                            if (!b(strSubstring2)) {
                                break;
                            }
                            break;
                        }
                        char cCharAt = strSubstring.charAt(i);
                        if (Character.isDigit(cCharAt) || c.contains(Character.valueOf(cCharAt))) {
                            i++;
                        }
                        strSubstring = null;
                        break;
                    }
                }
                strSubstring = null;
                break;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < rawAuthority.length(); i3++) {
                if (rawAuthority.charAt(i3) == ':') {
                    i2++;
                }
            }
            if (i2 > 1) {
                strSubstring = null;
                break;
            }
            int iQ0 = j06.q0(rawAuthority, ':', 0, 6);
            strSubstring = iQ0 >= 0 ? rawAuthority.substring(0, iQ0) : rawAuthority;
            String strSubstring3 = iQ0 >= 0 ? rawAuthority.substring(iQ0) : "";
            if (j06.o0(strSubstring)) {
                strSubstring = null;
            }
            if (strSubstring == null || !b(strSubstring3)) {
                strSubstring = null;
                break;
            }
        } else {
            strSubstring = null;
            break;
        }
        if (strSubstring == null) {
            lowerCase2 = null;
        } else if (j06.g0(strSubstring, ':')) {
            lowerCase2 = strSubstring.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
        } else {
            try {
                String ascii = IDN.toASCII(strSubstring, 2);
                ascii.getClass();
                a65Var2 = ascii.toLowerCase(Locale.ROOT);
                a65Var2.getClass();
            } catch (Throwable th2) {
                a65Var2 = new a65(th2);
            }
            if (a65Var2 instanceof a65) {
                a65Var2 = null;
            }
            lowerCase2 = (String) a65Var2;
        }
        if (uri == null) {
            zn6Var = new yn6("The address is malformed");
        } else if (!is0.y0(a, lowerCase)) {
            zn6Var = new yn6("Only HTTP and HTTPS addresses may be loaded");
        } else if (uri.getRawUserInfo() != null) {
            zn6Var = new yn6("Embedded URL credentials can disguise the real website");
        } else if (strSubstring == null) {
            zn6Var = new yn6("The address has no valid website host");
        } else if (lowerCase2 == null) {
            zn6Var = new yn6("The website host is not valid");
        } else if (lowerCase2.length() > 253) {
            zn6Var = new yn6("The website host is too long");
        } else {
            if (lowerCase == null) {
                lowerCase = "";
            }
            zn6Var = new zn6(lowerCase, strSubstring, lowerCase2);
        }
        if (zn6Var instanceof yn6) {
            return new bo6(co6.m, qp2.V(((yn6) zn6Var).a));
        }
        if (!(zn6Var instanceof zn6)) {
            bv1.p();
            return null;
        }
        zn6 zn6Var2 = (zn6) zn6Var;
        df3 df3VarF = qp2.F();
        if (zn6Var2.a.equals("http")) {
            df3VarF.add("Connection is not encrypted");
        }
        String str2 = zn6Var2.c;
        if (q06.c0(str2, "xn--", false) || j06.f0(str2, ".xn--", false)) {
            df3VarF.add("Internationalized hostname requires extra attention");
        }
        int[] array = zn6Var2.b.codePoints().toArray();
        array.getClass();
        ArrayList arrayList = new ArrayList(array.length);
        for (int i4 : array) {
            arrayList.add(Character.UnicodeScript.of(i4));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Character.UnicodeScript unicodeScript = (Character.UnicodeScript) obj;
            if (unicodeScript != Character.UnicodeScript.COMMON && unicodeScript != Character.UnicodeScript.INHERITED) {
                arrayList2.add(obj);
            }
        }
        if (is0.n1(arrayList2).size() > 1) {
            df3VarF.add("Hostname mixes writing systems");
        }
        if (b.d(str2) || j06.g0(str2, ':')) {
            df3VarF.add("Address uses a numeric host instead of a domain name");
        }
        List listZ0 = is0.z0(qp2.t(df3VarF));
        return new bo6(listZ0.isEmpty() ? co6.k : co6.l, listZ0);
    }

    public static boolean b(String str) {
        if (str.length() != 0) {
            if (!j06.C0(str, ':')) {
                return false;
            }
            yn2 yn2Var = new yn2(1, 65535, 1);
            Integer numD0 = q06.d0(str.substring(1));
            if (numD0 == null || !yn2Var.a(numD0.intValue())) {
                return false;
            }
        }
        return true;
    }
}
