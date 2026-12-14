package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f26 implements va5 {
    public final o72 k;

    public f26(o72 o72Var) {
        o72Var.getClass();
        this.k = o72Var;
    }

    @Override // com.aibrowser.runtime.va5
    public final boolean M() {
        return this.k.M();
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.aibrowser.runtime.va5
    public final ab5 d0(String str) {
        i26 i26Var;
        int i;
        str.getClass();
        o72 o72Var = this.k;
        vj8 vj8Var = null;
        if (!o72Var.isOpen()) {
            ir7.i(21, "connection is closed");
            throw null;
        }
        String upperCase = j06.K0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iL0 = 0;
            loop0: while (iL0 < length) {
                char cCharAt = upperCase.charAt(iL0);
                if (qp2.A(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iL1 = iL0 + 1;
                            if (upperCase.charAt(iL1) == '*') {
                                do {
                                    iL1 = j06.l0(upperCase, '*', iL1 + 1, 4);
                                    if (iL1 < 0) {
                                        break loop0;
                                    }
                                    i = iL1 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iL0 = iL1 + 2;
                            }
                        }
                        i2 = iL0;
                        break;
                    }
                    if (upperCase.charAt(iL0 + 1) != '-') {
                        i2 = iL0;
                        break;
                    }
                    iL0 = j06.l0(upperCase, '\n', iL0 + 2, 4);
                    if (iL0 < 0) {
                        break;
                    }
                }
                iL0++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new j26(o72Var, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    i26Var = null;
                } else if (!j06.f0(upperCase, "EXCLUSIVE", false)) {
                    i26Var = !j06.f0(upperCase, "IMMEDIATE", false) ? i26.o : i26.n;
                } else {
                    i26Var = i26.m;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    i26Var = null;
                } else {
                    i26Var = i26.k;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    i26Var = null;
                } else {
                    i26Var = i26.k;
                }
                break;
            case 81327:
                i26Var = (!strSubstring.equals("ROL") || j06.f0(upperCase, " TO ", false)) ? null : i26.l;
                break;
            default:
                i26Var = null;
                break;
        }
        if (i26Var != null) {
            return new j26(o72Var, str, i26Var);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (j06.f0(j06.D0(lowerCase, "journal_mode", ""), "=", false)) {
                vj8Var = vj8.x;
            }
        }
        if (vj8Var != null) {
            return new j26(o72Var, str, new k26(o72Var, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new j26(o72Var, str) : new k26(o72Var, str);
    }
}
