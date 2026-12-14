package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n9 {
    public static final m35 d = new m35("^[-*•\\d.)\\s]+");
    public static final m35 e = new m35("\\s+");
    public final LinkedHashSet a = new LinkedHashSet();
    public final StringBuilder b = new StringBuilder();
    public int c;

    public final df3 a(boolean z) {
        StringBuilder sb;
        String str;
        df3 df3VarF = qp2.F();
        while (true) {
            sb = this.b;
            if (sb.length() <= 0 || this.c >= 1500) {
                break;
            }
            int length = sb.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                char cCharAt = sb.charAt(i);
                if (cCharAt == '.' && i <= 4) {
                    String strSubstring = sb.substring(0, i);
                    strSubstring.getClass();
                    int i2 = 0;
                    while (true) {
                        if (i2 < strSubstring.length()) {
                            char cCharAt2 = strSubstring.charAt(i2);
                            if (!Character.isDigit(cCharAt2) && !rl3.P(cCharAt2)) {
                                if (cCharAt == '\n') {
                                    break;
                                }
                                break;
                            }
                            i2++;
                        } else {
                            continue;
                        }
                        i++;
                    }
                } else {
                    if (cCharAt == '\n' || cCharAt == '.' || cCharAt == '!' || cCharAt == '?') {
                        break;
                    }
                    i++;
                }
            }
            if (i >= 0 || !z) {
                int length2 = i < 0 ? sb.length() : i + 1;
                while (length2 < sb.length() && rl3.P(sb.charAt(length2))) {
                    length2++;
                }
                String strSubstring2 = sb.substring(0, length2);
                sb.delete(0, length2);
                str = strSubstring2;
            } else {
                str = null;
            }
            if (str == null) {
                break;
            }
            String strE = e.e(d.e(j06.K0(str).toString(), ""), " ");
            Locale locale = Locale.ROOT;
            locale.getClass();
            String lowerCase = strE.toLowerCase(locale);
            lowerCase.getClass();
            if (!j06.o0(lowerCase) && this.a.add(lowerCase)) {
                String strJ0 = j06.J0(1500 - this.c, str);
                this.c = strJ0.length() + this.c;
                df3VarF.add(strJ0);
            }
        }
        if (this.c >= 1500) {
            sb.setLength(0);
        }
        return qp2.t(df3VarF);
    }
}
