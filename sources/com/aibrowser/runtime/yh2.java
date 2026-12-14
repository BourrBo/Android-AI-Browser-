package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yh2 {
    public String a;
    public String d;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;
    public final ArrayList f = qp2.Y("");

    public static ArrayList f(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iL0 = j06.l0(str, '&', i, 4);
            if (iL0 == -1) {
                iL0 = str.length();
            }
            int iL1 = j06.l0(str, '=', i, 4);
            if (iL1 == -1 || iL1 > iL0) {
                arrayList.add(str.substring(i, iL0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iL1));
                arrayList.add(str.substring(iL1 + 1, iL0));
            }
            i = iL0 + 1;
        }
        return arrayList;
    }

    public final void a(String str, String str2) {
        str.getClass();
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.g = arrayList;
        }
        arrayList.add(yu7.a(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 91));
        ArrayList arrayList2 = this.g;
        arrayList2.getClass();
        arrayList2.add(str2 != null ? yu7.a(str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 91) : null);
    }

    public final zh2 b() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            lw.r("scheme == null");
            return null;
        }
        String strD = yu7.d(0, 0, 7, this.b);
        String strD2 = yu7.d(0, 0, 7, this.c);
        String str2 = this.d;
        if (str2 == null) {
            lw.r("host == null");
            return null;
        }
        int iC = c();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(js0.p0(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(yu7.d(0, 0, 7, (String) it.next()));
        }
        ArrayList<String> arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(js0.p0(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? yu7.d(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new zh2(str, strD, strD2, str2, iC, arrayList3, arrayList, str4 != null ? yu7.d(0, 0, 7, str4) : null, toString());
    }

    public final int c() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0028  */
    public final void d(zh2 zh2Var, String str) {
        int i;
        int i2;
        byte b;
        int iF;
        int i3;
        int i4;
        char cCharAt;
        str.getClass();
        byte[] bArr = kz6.a;
        int i5 = 0;
        int iJ = kz6.j(0, str, str.length());
        int iK = kz6.k(iJ, str, str.length());
        byte b2 = -1;
        if (iK - iJ >= 2) {
            char cCharAt2 = str.charAt(iJ);
            if ((qp2.A(cCharAt2, 97) >= 0 && qp2.A(cCharAt2, 122) <= 0) || (qp2.A(cCharAt2, 65) >= 0 && qp2.A(cCharAt2, 90) <= 0)) {
                i = iJ + 1;
                while (true) {
                    if (i < iK) {
                        char cCharAt3 = str.charAt(i);
                        if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            if (cCharAt3 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i++;
                    }
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        int i6 = 1;
        if (i != -1) {
            if (q06.b0(iJ, str, "https:", true)) {
                this.a = "https";
                iJ += 6;
            } else {
                if (!q06.b0(iJ, str, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + '\'');
                }
                this.a = "http";
                iJ += 5;
            }
        } else {
            if (zh2Var == null) {
                lw.n("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? j06.J0(6, str).concat("...") : str));
                return;
            }
            this.a = zh2Var.a;
        }
        int i7 = iJ;
        int i8 = 0;
        while (true) {
            i2 = i6;
            b = 47;
            if (i7 >= iK || !((cCharAt = str.charAt(i7)) == '/' || cCharAt == '\\')) {
                break;
            }
            i8++;
            i7++;
            i6 = i2;
        }
        byte b3 = 35;
        if (i8 >= 2 || zh2Var == null || !qp2.o(zh2Var.a, this.a)) {
            int i9 = iJ + i8;
            int i10 = 0;
            while (true) {
                iF = kz6.f(i9, iK, str, "@/\\?#");
                byte bCharAt = iF != iK ? str.charAt(iF) : b2;
                if (bCharAt == b2 || bCharAt == b3 || bCharAt == b || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i5 == 0) {
                        int iG = kz6.g(str, ':', i9, iF);
                        String strA = yu7.a(str, i9, iG, " \"':;<=>@[]^`{}|/\\?#", 112);
                        if (i10 != 0) {
                            strA = ps4.n(new StringBuilder(this.b), "%40", strA);
                        }
                        this.b = strA;
                        if (iG != iF) {
                            this.c = yu7.a(str, iG + 1, iF, " \"':;<=>@[]^`{}|/\\?#", 112);
                            i5 = i2;
                        }
                        i10 = i2;
                    } else {
                        this.c += "%40" + yu7.a(str, i9, iF, " \"':;<=>@[]^`{}|/\\?#", 112);
                    }
                    i9 = iF + 1;
                    b3 = 35;
                    b2 = -1;
                }
                b = 47;
            }
            int i11 = i9;
            while (true) {
                if (i11 < iF) {
                    char cCharAt4 = str.charAt(i11);
                    if (cCharAt4 == ':') {
                        break;
                    }
                    if (cCharAt4 == '[') {
                        do {
                            i11++;
                            if (i11 >= iF) {
                                break;
                            }
                        } while (str.charAt(i11) != ']');
                    }
                    i11++;
                } else {
                    i11 = iF;
                    break;
                }
            }
            int i12 = i11 + 1;
            if (i12 < iF) {
                this.d = iz6.b(yu7.d(i9, i11, 4, str));
                try {
                    i4 = Integer.parseInt(yu7.a(str, i12, iF, "", 120));
                    if (i2 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i4;
                if (i4 == -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i12, iF) + '\"').toString());
                }
            } else {
                this.d = iz6.b(yu7.d(i9, i11, 4, str));
                String str2 = this.a;
                str2.getClass();
                if (str2.equals("http")) {
                    i3 = 80;
                } else {
                    i3 = str2.equals("https") ? 443 : -1;
                }
                this.e = i3;
            }
            if (this.d == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i9, i11) + '\"').toString());
            }
            iJ = iF;
        } else {
            this.b = zh2Var.e();
            this.c = zh2Var.a();
            this.d = zh2Var.d;
            this.e = zh2Var.e;
            ArrayList arrayList = this.f;
            arrayList.clear();
            arrayList.addAll(zh2Var.c());
            if (iJ == iK || str.charAt(iJ) == '#') {
                String strD = zh2Var.d();
                this.g = strD != null ? f(yu7.a(strD, 0, 0, " \"'<>#", 83)) : null;
            }
        }
        int iF2 = kz6.f(iJ, iK, str, "?#");
        e(iJ, str, iF2);
        if (iF2 < iK && str.charAt(iF2) == '?') {
            int iG2 = kz6.g(str, '#', iF2, iK);
            this.g = f(yu7.a(str, iF2 + 1, iG2, " \"'<>#", 80));
            iF2 = iG2;
        }
        if (iF2 >= iK || str.charAt(iF2) != '#') {
            return;
        }
        this.h = yu7.a(str, iF2 + 1, iK, "", 48);
    }

    public final void e(int i, String str, int i2) {
        if (i == i2) {
            return;
        }
        char cCharAt = str.charAt(i);
        ArrayList arrayList = this.f;
        if (cCharAt == '/' || cCharAt == '\\') {
            arrayList.clear();
            arrayList.add("");
            i++;
        } else {
            arrayList.set(arrayList.size() - 1, "");
        }
        while (i < i2) {
            int iF = kz6.f(i, i2, str, "/\\");
            boolean z = iF < i2;
            String strA = yu7.a(str, i, iF, " \"<>^`{}|/\\?#", 112);
            if (!strA.equals(".") && !strA.equalsIgnoreCase("%2e")) {
                if (!strA.equals("..") && !strA.equalsIgnoreCase("%2e.") && !strA.equalsIgnoreCase(".%2e") && !strA.equalsIgnoreCase("%2e%2e")) {
                    if (((CharSequence) ps4.e(1, arrayList)).length() == 0) {
                        arrayList.set(arrayList.size() - 1, strA);
                    } else {
                        arrayList.add(strA);
                    }
                    if (z) {
                        arrayList.add("");
                    }
                } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                    arrayList.add("");
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                }
            }
            i = z ? iF + 1 : iF;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (j06.g0(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int iC = c();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iC);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iC != i) {
                    sb.append(':');
                    sb.append(iC);
                }
            }
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            vk8.a(sb, arrayList2);
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
