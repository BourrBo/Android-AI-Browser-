package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class c06 extends t0 {
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c06(String str, vt2 vt2Var) {
        super(vt2Var);
        str.getClass();
        this.f = str;
    }

    @Override // com.aibrowser.runtime.t0
    public boolean c() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.f;
            if (i >= str.length()) {
                this.b = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i;
                return t0.s(cCharAt);
            }
            i++;
        }
    }

    @Override // com.aibrowser.runtime.t0
    public final String e() {
        h('\"');
        int i = this.b;
        String str = this.f;
        int iL0 = j06.l0(str, '\"', i, 4);
        if (iL0 == -1) {
            l();
            int i2 = this.b;
            t0.p(this, ps4.l("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        for (int i3 = i; i3 < iL0; i3++) {
            if (str.charAt(i3) == '\\') {
                return k(str, this.b, i3);
            }
        }
        this.b = iL0 + 1;
        return str.substring(i, iL0);
    }

    @Override // com.aibrowser.runtime.t0
    public byte f() {
        String str;
        int i = this.b;
        while (true) {
            str = this.f;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                return t60.q(cCharAt);
            }
            i = i2;
        }
        this.b = str.length();
        return (byte) 10;
    }

    @Override // com.aibrowser.runtime.t0
    public void h(char c) {
        int i = this.b;
        if (i == -1) {
            A(c);
            throw null;
        }
        while (true) {
            String str = this.f;
            if (i >= str.length()) {
                this.b = -1;
                A(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                if (cCharAt == c) {
                    return;
                }
                A(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // com.aibrowser.runtime.t0
    public final CharSequence r() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.t0
    public final String t(String str) {
        str.getClass();
        int i = this.b;
        try {
            if (f() == 6 && qp2.o(v(), str)) {
                this.d = null;
                if (f() == 5) {
                    return v();
                }
            }
            return null;
        } finally {
            this.b = i;
            this.d = null;
        }
    }

    @Override // com.aibrowser.runtime.t0
    public final int w(int i) {
        if (i < this.f.length()) {
            return i;
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.t0
    public int x() {
        char cCharAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.f;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.b = i;
        return i;
    }
}
