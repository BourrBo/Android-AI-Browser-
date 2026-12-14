package com.aibrowser.runtime;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class hz4 extends t0 {
    public final sj3 f;
    public final char[] g;
    public int h;
    public final sw i;

    public hz4(sj3 sj3Var, char[] cArr, vt2 vt2Var) throws CharacterCodingException {
        super(vt2Var);
        this.f = sj3Var;
        this.g = cArr;
        this.h = 128;
        this.i = new sw(cArr);
        B(0);
    }

    public final void B(int i) throws CharacterCodingException {
        sw swVar = this.i;
        char[] cArr = swVar.k;
        if (i != 0) {
            int i2 = this.b;
            ix.w0(cArr, cArr, 0, i2, i2 + i);
        }
        int i3 = swVar.l;
        while (i != i3) {
            sj3 sj3Var = this.f;
            sj3Var.getClass();
            int iA = ((fo0) sj3Var.l).a(cArr, i, i3 - i);
            if (iA == -1) {
                swVar.l = Math.min(swVar.k.length, i);
                this.h = -1;
                break;
            }
            i += iA;
        }
        this.b = 0;
    }

    public final void C() {
        wn0 wn0Var = wn0.m;
        wn0Var.getClass();
        char[] cArr = this.g;
        cArr.getClass();
        if (cArr.length == 16384) {
            wn0Var.C(cArr);
            return;
        }
        throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
    }

    @Override // com.aibrowser.runtime.t0
    public final void b(int i, int i2) {
        this.e.append(this.i.k, i, i2 - i);
    }

    @Override // com.aibrowser.runtime.t0
    public boolean c() throws CharacterCodingException {
        m();
        int i = this.b;
        while (true) {
            int iW = w(i);
            if (iW == -1) {
                this.b = iW;
                return false;
            }
            char c = this.i.k[iW];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.b = iW;
                return t0.s(c);
            }
            i = iW + 1;
        }
    }

    @Override // com.aibrowser.runtime.t0
    public final String e() throws CharacterCodingException {
        h('\"');
        int i = this.b;
        sw swVar = this.i;
        int i2 = swVar.l;
        char[] cArr = swVar.k;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iW = w(i);
            int i4 = this.b;
            if (iW != -1) {
                return k(swVar, i4, iW);
            }
            int i5 = i4 > 0 ? i4 - 1 : i4;
            t0.p(this, ps4.l("Expected quotation mark '\"', but had '", (i4 == swVar.l || i5 < 0) ? "EOF" : String.valueOf(swVar.k[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return k(swVar, this.b, i6);
            }
        }
        this.b = i3 + 1;
        return q06.Q(cArr, i, Math.min(i3, swVar.l));
    }

    @Override // com.aibrowser.runtime.t0
    public byte f() throws CharacterCodingException {
        m();
        int i = this.b;
        while (true) {
            int iW = w(i);
            if (iW == -1) {
                this.b = iW;
                return (byte) 10;
            }
            int i2 = iW + 1;
            byte bQ = t60.q(this.i.k[iW]);
            if (bQ != 3) {
                this.b = i2;
                return bQ;
            }
            i = i2;
        }
    }

    @Override // com.aibrowser.runtime.t0
    public void h(char c) throws CharacterCodingException {
        m();
        int i = this.b;
        while (true) {
            int iW = w(i);
            if (iW == -1) {
                this.b = iW;
                A(c);
                throw null;
            }
            int i2 = iW + 1;
            char c2 = this.i.k[iW];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.b = i2;
                if (c2 == c) {
                    return;
                }
                A(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // com.aibrowser.runtime.t0
    public final void m() throws CharacterCodingException {
        int i = this.i.l - this.b;
        if (i > this.h) {
            return;
        }
        B(i);
    }

    @Override // com.aibrowser.runtime.t0
    public final CharSequence r() {
        return this.i;
    }

    @Override // com.aibrowser.runtime.t0
    public final int w(int i) throws CharacterCodingException {
        sw swVar = this.i;
        if (i < swVar.l) {
            return i;
        }
        this.b = i;
        m();
        return (this.b != 0 || swVar.length() == 0) ? -1 : 0;
    }

    @Override // com.aibrowser.runtime.t0
    public int x() throws CharacterCodingException {
        int iW;
        char c;
        int i = this.b;
        while (true) {
            iW = w(i);
            if (iW == -1 || !((c = this.i.k[iW]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iW + 1;
        }
        this.b = iW;
        return iW;
    }

    @Override // com.aibrowser.runtime.t0
    public final String y(int i, int i2) {
        sw swVar = this.i;
        return q06.Q(swVar.k, i, Math.min(i2, swVar.l));
    }
}
