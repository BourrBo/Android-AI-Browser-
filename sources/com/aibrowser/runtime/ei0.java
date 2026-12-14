package com.aibrowser.runtime;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ei0 extends th0 {
    static {
        bi0[] bi0VarArr = bi0.m;
    }

    public static ei0 g0(String str) throws IOException {
        if (str.length() == 1) {
            char cCharAt = str.charAt(0);
            if ('0' <= cCharAt && cCharAt <= '9') {
                return bi0.j0(((long) cCharAt) - 48);
            }
            if (cCharAt == '-' || cCharAt == '.') {
                return bi0.n;
            }
            lw.u("Not a number: ".concat(str));
            return null;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == '.' || cCharAt2 == 'e') {
                yh0 yh0Var = new yh0();
                try {
                    yh0Var.l = str;
                    yh0Var.k = new BigDecimal(yh0Var.l);
                    yh0Var.j0();
                    return yh0Var;
                } catch (NumberFormatException e) {
                    if (str.startsWith("--")) {
                        yh0Var.l = str.substring(1);
                    } else {
                        if (!str.matches("^0\\.0*\\-\\d+")) {
                            throw new IOException(ps4.l("Error expected floating point number actual='", str, "'"), e);
                        }
                        yh0Var.l = "-" + yh0Var.l.replaceFirst("\\-", "");
                    }
                    try {
                        yh0Var.k = new BigDecimal(yh0Var.l);
                        yh0Var.j0();
                        return yh0Var;
                    } catch (NumberFormatException e2) {
                        throw new IOException(ps4.l("Error expected floating point number actual='", str, "'"), e2);
                    }
                }
            }
        }
        try {
            return str.charAt(0) == '+' ? bi0.j0(Long.parseLong(str.substring(1))) : bi0.j0(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            if (((str.startsWith("+") || str.startsWith("-")) ? str.substring(1) : str).matches("[0-9]*")) {
                return str.startsWith("-") ? bi0.r : bi0.q;
            }
            lw.u("Not a number: ".concat(str));
            return null;
        }
    }

    public abstract float f0();

    public abstract int h0();

    public abstract long i0();
}
