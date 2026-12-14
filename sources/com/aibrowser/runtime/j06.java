package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j06 extends q06 {
    public static List A0(CharSequence charSequence, char[] cArr, int i) {
        byte b = 2;
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (cArr.length == 1) {
            return z0(charSequence, String.valueOf(cArr[0]), i2);
        }
        y0(i2);
        kx<yn2> kxVar = new kx(new uc1(charSequence, i2, new aq4(cArr, (byte) 17)), b);
        ArrayList arrayList = new ArrayList(js0.p0(kxVar, 10));
        for (yn2 yn2Var : kxVar) {
            yn2Var.getClass();
            arrayList.add(charSequence.subSequence(yn2Var.k, yn2Var.l + 1).toString());
        }
        return arrayList;
    }

    public static List B0(CharSequence charSequence, String[] strArr, int i) {
        byte b = 2;
        int i2 = (i & 4) != 0 ? 0 : 2;
        byte b2 = 1;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return z0(charSequence, str, i2);
            }
        }
        y0(i2);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        kx<yn2> kxVar = new kx(new uc1(charSequence, i2, new v53(listAsList, b2)), b);
        ArrayList arrayList = new ArrayList(js0.p0(kxVar, 10));
        for (yn2 yn2Var : kxVar) {
            yn2Var.getClass();
            arrayList.add(charSequence.subSequence(yn2Var.k, yn2Var.l + 1).toString());
        }
        return arrayList;
    }

    public static boolean C0(String str, char c) {
        str.getClass();
        return str.length() > 0 && rl3.E(str.charAt(0), c, false);
    }

    public static String D0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iM0 = m0(str, str2, 0, false, 6);
        return iM0 == -1 ? str3 : str.substring(str2.length() + iM0, str.length());
    }

    public static String E0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iQ0 = q0(str, c, 0, 6);
        return iQ0 == -1 ? str2 : str.substring(iQ0 + 1, str.length());
    }

    public static String F0(String str) {
        str.getClass();
        str.getClass();
        int iR0 = r0(str, ".", 0, 6);
        return iR0 == -1 ? str : str.substring(1 + iR0, str.length());
    }

    public static String G0(String str, char c) {
        str.getClass();
        str.getClass();
        int iL0 = l0(str, c, 0, 6);
        return iL0 == -1 ? str : str.substring(0, iL0);
    }

    public static String H0(String str, char c) {
        int iQ0 = q0(str, c, 0, 6);
        return iQ0 == -1 ? str : str.substring(0, iQ0);
    }

    public static CharSequence I0(int i, CharSequence charSequence) {
        charSequence.getClass();
        if (i < 0) {
            lw.e(ps4.i("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static String J0(int i, String str) {
        str.getClass();
        if (i < 0) {
            lw.e(ps4.i("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence K0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zP = rl3.P(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zP) {
                    break;
                }
                length--;
            } else if (zP) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String L0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence M0(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!rl3.P(str.charAt(i))) {
                return str.subSequence(i, str.length());
            }
        }
        return "";
    }

    public static boolean f0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (m0(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (k0(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean g0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return l0(charSequence, c, 0, 2) >= 0;
    }

    public static boolean h0(CharSequence charSequence, char c) {
        return charSequence.length() > 0 && rl3.E(charSequence.charAt(charSequence.length() - 1), c, false);
    }

    public static boolean i0(CharSequence charSequence, String str) {
        return charSequence instanceof String ? q06.U((String) charSequence, str, false) : v0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static final int j0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? k0(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int k0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        wn2 wn2Var;
        CharSequence charSequence3 = charSequence;
        CharSequence charSequence4 = charSequence2;
        int i3 = i;
        int i4 = i2;
        if (z2) {
            charSequence3.getClass();
            int length = charSequence3.length() - 1;
            if (i3 > length) {
                i3 = length;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            wn2Var = new wn2(i3, i4, -1);
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            int length2 = charSequence3.length();
            if (i4 > length2) {
                i4 = length2;
            }
            wn2Var = new yn2(i3, i4, 1);
        }
        boolean z3 = charSequence3 instanceof String;
        int i5 = wn2Var.m;
        int i6 = wn2Var.l;
        int i7 = wn2Var.k;
        if (z3 && (charSequence4 instanceof String)) {
            if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
                int i8 = i7;
                while (true) {
                    String str = (String) charSequence4;
                    if (q06.X(str, 0, (String) charSequence3, i8, str.length(), z)) {
                        return i8;
                    }
                    if (i8 != i6) {
                        i8 += i5;
                    }
                }
            }
        } else if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
            while (!v0(charSequence4, 0, charSequence3, i7, charSequence4.length(), z)) {
                if (i7 != i6) {
                    i7 += i5;
                    charSequence3 = charSequence;
                    charSequence4 = charSequence2;
                }
            }
            return i7;
        }
        return -1;
    }

    public static int l0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? n0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int m0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return j0(charSequence, str, i, z);
    }

    public static final int n0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ix.W0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (rl3.E(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static boolean o0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!rl3.P(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char p0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        zu3.n("Char sequence is empty.");
        return (char) 0;
    }

    public static int q0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = charSequence.length() - 1;
        }
        return !(charSequence instanceof String) ? s0(charSequence, new char[]{c}, i) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static int r0(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            charSequence.getClass();
            i = charSequence.length() - 1;
        }
        int i3 = i;
        charSequence.getClass();
        str.getClass();
        return !(charSequence instanceof String) ? k0(charSequence, str, i3, 0, false, true) : ((String) charSequence).lastIndexOf(str, i3);
    }

    public static final int s0(CharSequence charSequence, char[] cArr, int i) {
        if (cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ix.W0(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (rl3.E(c, cCharAt, false)) {
                    return i;
                }
            }
            i--;
        }
        return -1;
    }

    public static List t0(CharSequence charSequence) {
        re3 re3Var = new re3(charSequence);
        if (!re3Var.hasNext()) {
            return lq1.k;
        }
        Object next = re3Var.next();
        if (!re3Var.hasNext()) {
            return qp2.V(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (re3Var.hasNext()) {
            arrayList.add(re3Var.next());
        }
        return arrayList;
    }

    public static String u0(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            lw.n(ps4.i("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean v0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!rl3.E(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String w0(CharSequence charSequence, String str) {
        CharSequence charSequence2;
        String str2;
        boolean zV0;
        str.getClass();
        if (charSequence instanceof String) {
            zV0 = q06.c0(str, (String) charSequence, false);
            charSequence2 = charSequence;
            str2 = str;
        } else {
            charSequence2 = charSequence;
            str2 = str;
            zV0 = v0(str2, 0, charSequence2, 0, charSequence.length(), false);
        }
        return zV0 ? str2.substring(charSequence2.length()) : str2;
    }

    public static String x0(String str, String str2) {
        str.getClass();
        return i0(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static final void y0(int i) {
        if (i >= 0) {
            return;
        }
        lw.e(ps4.h(i, "Limit must be non-negative, but was "));
    }

    public static final List z0(CharSequence charSequence, String str, int i) {
        y0(i);
        int iJ0 = j0(charSequence, str, 0, false);
        if (iJ0 == -1 || i == 1) {
            return qp2.V(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iJ0).toString());
            length = str.length() + iJ0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iJ0 = j0(charSequence, str, length, false);
        } while (iJ0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }
}
