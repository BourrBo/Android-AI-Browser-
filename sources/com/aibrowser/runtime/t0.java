package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    public final vt2 a;
    public int b;
    public final zg c;
    public String d;
    public final StringBuilder e = new StringBuilder();

    public t0(vt2 vt2Var) {
        this.a = vt2Var;
        this.c = new zg(vt2Var);
    }

    public static /* synthetic */ void p(t0 t0Var, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = t0Var.b;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        t0Var.o(str, i, str2);
        throw null;
    }

    public static boolean s(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public final void A(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String strL = l();
                this.b = i;
                if (qp2.o(strL, "null")) {
                    o("Expected string literal but 'null' literal was found", this.b - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        String strU = t60.U(t60.q(c));
        int i2 = this.b;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        p(this, ps4.m("Expected ", strU, ", but had '", (i2 == r().length() || i3 < 0) ? "EOF" : String.valueOf(r().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public final int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            this.e.append((char) (q(i + 3, charSequence) + (q(i, charSequence) << 12) + (q(i + 1, charSequence) << 8) + (q(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        m();
        if (this.b + 4 < charSequence.length()) {
            return a(this.b, charSequence);
        }
        p(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void b(int i, int i2) {
        this.e.append(r(), i, i2);
    }

    public abstract boolean c();

    public final void d(int i, String str) {
        if (r().length() - i < str.length()) {
            p(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (r().charAt(i + i2) | ' ')) {
                p(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public abstract String e();

    public abstract byte f();

    public final byte g(byte b) {
        byte bF = f();
        if (bF == b) {
            return bF;
        }
        String strU = t60.U(b);
        int i = this.b;
        int i2 = i > 0 ? i - 1 : i;
        p(this, ps4.m("Expected ", strU, ", but had '", (i == r().length() || i2 < 0) ? "EOF" : String.valueOf(r().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public abstract void h(char c);

    public final long i() {
        boolean z;
        boolean z2;
        boolean z3;
        double dPow;
        int iW = w(x());
        if (iW >= r().length() || iW == -1) {
            p(this, "EOF", 0, null, 6);
            throw null;
        }
        if (r().charAt(iW) == '\"') {
            iW++;
            if (iW == r().length()) {
                p(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iW;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j = 0;
        long j2 = 0;
        while (true) {
            if (i == r().length()) {
                z = z;
                z2 = z5;
                z3 = z6;
                break;
            }
            char cCharAt = r().charAt(i);
            z = z;
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z5;
                if (cCharAt == '-' && z2) {
                    if (i == iW) {
                        p(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z2) {
                    z3 = z6;
                    if (cCharAt != '-') {
                        if (t60.q(cCharAt) != 0) {
                            break;
                        }
                        int i2 = i + 1;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            p(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                            throw null;
                        }
                        if (z2) {
                            j = (j * 10) + ((long) i3);
                        } else {
                            j2 = (j2 * 10) - ((long) i3);
                            if (j2 > 0) {
                                p(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i = i2;
                        z5 = z2;
                        z6 = z3;
                    } else {
                        if (i != iW) {
                            p(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z5 = z2;
                        z6 = true;
                    }
                } else {
                    if (i == iW) {
                        p(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = true;
                }
            } else {
                if (i == iW) {
                    p(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                    throw null;
                }
                i++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i != iW;
        if (iW == i || (z3 && iW == i - 1)) {
            p(this, "Expected numeric literal", i, null, 4);
            throw null;
        }
        if (z) {
            if (!z7) {
                p(this, "EOF", 0, null, 6);
                throw null;
            }
            if (r().charAt(i) != '\"') {
                p(this, "Expected closing quotation mark", i, null, 4);
                throw null;
            }
            i++;
        }
        this.b = i;
        if (z2) {
            double d = j2;
            if (!z4) {
                dPow = Math.pow(10.0d, -j);
            } else {
                if (!z4) {
                    lw.q();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                p(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                p(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d2;
        }
        if (z3) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        p(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public final String j() {
        String str = this.d;
        if (str == null) {
            return e();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public final String k(CharSequence charSequence, int i, int i2) {
        String string;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (true) {
            StringBuilder sb = this.e;
            if (cCharAt == '\"') {
                if (z) {
                    b(i, i2);
                    string = sb.toString();
                    sb.setLength(0);
                } else {
                    string = y(i, i2);
                }
                this.b = i2 + 1;
                return string;
            }
            if (cCharAt == '\\') {
                b(i, i2);
                int iW = w(i2 + 1);
                if (iW == -1) {
                    p(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iA = iW + 1;
                char cCharAt2 = r().charAt(iW);
                if (cCharAt2 == 'u') {
                    iA = a(iA, r());
                } else {
                    char c = cCharAt2 < 'u' ? yn0.a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        p(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = w(iA);
                if (i == -1) {
                    p(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    b(i, i2);
                    i = w(i2);
                    if (i == -1) {
                        p(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
    }

    public final String l() {
        String string;
        String str = this.d;
        if (str != null) {
            str.getClass();
            this.d = null;
            return str;
        }
        int iX = x();
        if (iX >= r().length() || iX == -1) {
            p(this, "EOF", iX, null, 4);
            throw null;
        }
        byte bQ = t60.q(r().charAt(iX));
        if (bQ == 1) {
            return j();
        }
        if (bQ != 0) {
            p(this, "Expected beginning of the string, but got " + r().charAt(iX), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (true) {
            byte bQ2 = t60.q(r().charAt(iX));
            StringBuilder sb = this.e;
            if (bQ2 != 0) {
                int i = this.b;
                if (z) {
                    b(i, iX);
                    string = sb.toString();
                    sb.setLength(0);
                } else {
                    string = y(i, iX);
                }
                this.b = iX;
                return string;
            }
            iX++;
            if (iX >= r().length()) {
                b(this.b, iX);
                int iW = w(iX);
                if (iW == -1) {
                    this.b = iX;
                    b(0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iX = iW;
                z = true;
            }
        }
    }

    public final void n() {
        if (f() == 10) {
            return;
        }
        p(this, "Expected EOF after parsing, but had " + r().charAt(this.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final void o(String str, int i, String str2) {
        throw qm8.d(this, str, i, this.c.a(), str2, r());
    }

    public final int q(int i, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        p(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence r();

    public String t(String str) {
        str.getClass();
        return null;
    }

    public final String toString() {
        return "JsonReader(source='" + ((Object) r()) + "', currentPosition=" + this.b + ')';
    }

    public byte u() {
        CharSequence charSequenceR = r();
        int i = this.b;
        while (true) {
            int iW = w(i);
            if (iW == -1) {
                this.b = iW;
                return (byte) 10;
            }
            char cCharAt = charSequenceR.charAt(iW);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.b = iW;
                return t60.q(cCharAt);
            }
            i = iW + 1;
        }
    }

    public final String v() {
        if (u() != 1) {
            return null;
        }
        String strJ = j();
        this.d = strJ;
        return strJ;
    }

    public abstract int w(int i);

    public abstract int x();

    public String y(int i, int i2) {
        return r().subSequence(i, i2).toString();
    }

    public final boolean z() {
        int iX = x();
        CharSequence charSequenceR = r();
        if (iX >= charSequenceR.length() || iX == -1 || charSequenceR.charAt(iX) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public void m() {
    }
}
