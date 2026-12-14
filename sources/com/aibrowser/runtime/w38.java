package com.aibrowser.runtime;

import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w38 {
    public static yf d(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zC0 = q06.c0(str, "HTTP/1.", false);
        nx4 nx4Var = nx4.HTTP_1_0;
        nx4 nx4Var2 = nx4.HTTP_1_1;
        if (zC0) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                nx4Var = nx4Var2;
            }
        } else if (q06.c0(str, "ICY ", false)) {
            i = 4;
        } else {
            if (!q06.c0(str, "SOURCETABLE ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 12;
            nx4Var = nx4Var2;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        Integer numD0 = q06.d0(str.substring(i, i2));
        if (numD0 == null) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int iIntValue = numD0.intValue();
        if (str.length() <= i2) {
            strSubstring = "";
        } else {
            if (str.charAt(i2) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            strSubstring = str.substring(i + 4);
        }
        return new yf(nx4Var, iIntValue, strSubstring);
    }

    public boolean a(s1 s1Var, o1 o1Var) {
        o1 o1Var2 = o1.b;
        synchronized (s1Var) {
            try {
                if (s1Var.l != o1Var) {
                    return false;
                }
                s1Var.l = o1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b(s1 s1Var, Object obj, Object obj2) {
        synchronized (s1Var) {
            try {
                if (s1Var.k != obj) {
                    return false;
                }
                s1Var.k = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(s1 s1Var, r1 r1Var, r1 r1Var2) {
        synchronized (s1Var) {
            try {
                if (s1Var.m != r1Var) {
                    return false;
                }
                s1Var.m = r1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(r1 r1Var, r1 r1Var2) {
        r1Var.b = r1Var2;
    }

    public void f(r1 r1Var, Thread thread) {
        r1Var.a = thread;
    }
}
