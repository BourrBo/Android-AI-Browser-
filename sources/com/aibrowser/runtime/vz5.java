package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vz5 extends pj6 implements au2 {
    public final nt2 o0;
    public final my6 p0;
    public final t0 q0;
    public final lr0 r0;
    public int s0;
    public wq3 t0;
    public final hu2 u0;

    public vz5(nt2 nt2Var, my6 my6Var, t0 t0Var, nn5 nn5Var, wq3 wq3Var) {
        nn5Var.getClass();
        this.o0 = nt2Var;
        this.p0 = my6Var;
        this.q0 = t0Var;
        this.r0 = nt2Var.b;
        this.s0 = -1;
        this.t0 = wq3Var;
        this.u0 = nt2Var.a.c ? null : new hu2(nn5Var);
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final short B() {
        t0 t0Var = this.q0;
        long jI = t0Var.i();
        short s = (short) jI;
        if (jI == s) {
            return s;
        }
        t0.p(t0Var, "Failed to parse short for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final float C() {
        t0 t0Var = this.q0;
        String strL = t0Var.l();
        try {
            float f = Float.parseFloat(strL);
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            qm8.l(t0Var, Float.valueOf(f));
            throw null;
        } catch (IllegalArgumentException unused) {
            t0.p(t0Var, ps4.f('\'', "Failed to parse type 'float' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final double D() {
        t0 t0Var = this.q0;
        String strL = t0Var.l();
        try {
            double d = Double.parseDouble(strL);
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            qm8.l(t0Var, Double.valueOf(d));
            throw null;
        } catch (IllegalArgumentException unused) {
            t0.p(t0Var, ps4.f('\'', "Failed to parse type 'double' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final kx0 a(nn5 nn5Var) {
        nn5Var.getClass();
        nt2 nt2Var = this.o0;
        my6 my6VarN = qu2.N(nt2Var, nn5Var);
        t0 t0Var = this.q0;
        zg zgVar = t0Var.c;
        int i = zgVar.b + 1;
        zgVar.b = i;
        if (i == ((Object[]) zgVar.d).length) {
            zgVar.d();
        }
        ((Object[]) zgVar.d)[i] = nn5Var;
        t0Var.h(my6VarN.k);
        if (t0Var.u() == 4) {
            t0.p(t0Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = my6VarN.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new vz5(nt2Var, my6VarN, t0Var, nn5Var, this.t0);
        }
        return (this.p0 == my6VarN && nt2Var.a.c) ? this : new vz5(nt2Var, my6VarN, t0Var, nn5Var, this.t0);
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final boolean c() {
        boolean z;
        boolean z2;
        t0 t0Var = this.q0;
        int iX = t0Var.x();
        if (iX == t0Var.r().length()) {
            t0.p(t0Var, "EOF", 0, null, 6);
            throw null;
        }
        if (t0Var.r().charAt(iX) == '\"') {
            iX++;
            z = true;
        } else {
            z = false;
        }
        int iW = t0Var.w(iX);
        if (iW >= t0Var.r().length() || iW == -1) {
            t0.p(t0Var, "EOF", 0, null, 6);
            throw null;
        }
        int i = iW + 1;
        int iCharAt = t0Var.r().charAt(iW) | ' ';
        if (iCharAt == 102) {
            t0Var.d(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                t0.p(t0Var, "Expected valid boolean literal prefix, but had '" + t0Var.l() + '\'', 0, null, 6);
                throw null;
            }
            t0Var.d(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (t0Var.b == t0Var.r().length()) {
            t0.p(t0Var, "EOF", 0, null, 6);
            throw null;
        }
        if (t0Var.r().charAt(t0Var.b) == '\"') {
            t0Var.b++;
            return z2;
        }
        t0.p(t0Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final char d() {
        t0 t0Var = this.q0;
        String strL = t0Var.l();
        if (strL.length() == 1) {
            return strL.charAt(0);
        }
        t0.p(t0Var, ps4.f('\'', "Expected single char, but got '", strL), 0, null, 6);
        throw null;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final t91 f(nn5 nn5Var) {
        nn5Var.getClass();
        return xz5.b(nn5Var) ? new bu2(this.q0, this.o0) : this;
    }

    @Override // com.aibrowser.runtime.au2
    public final eu2 g() {
        return new oa(this.o0.a, this.q0).h();
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final int h() {
        t0 t0Var = this.q0;
        long jI = t0Var.i();
        int i = (int) jI;
        if (jI == i) {
            return i;
        }
        t0.p(t0Var, "Failed to parse int for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // com.aibrowser.runtime.kx0
    public final lr0 i() {
        return this.r0;
    }

    @Override // com.aibrowser.runtime.kx0
    public final int l(nn5 nn5Var) {
        t0 t0Var = this.q0;
        zg zgVar = t0Var.c;
        nn5Var.getClass();
        my6 my6Var = this.p0;
        int iOrdinal = my6Var.ordinal();
        boolean z = false;
        int iC = -1;
        if (iOrdinal == 0) {
            boolean z2 = t0Var.z();
            while (true) {
                boolean zC = t0Var.c();
                hu2 hu2Var = this.u0;
                if (!zC) {
                    if (!z2) {
                        if (hu2Var == null) {
                            break;
                        }
                        iC = hu2Var.c();
                        break;
                    }
                    qm8.h(t0Var);
                    throw null;
                }
                String strE = t0Var.e();
                t0Var.h(':');
                nt2 nt2Var = this.o0;
                int iB = b91.B(nn5Var, nt2Var, strE);
                if (iB != -3) {
                    if (hu2Var != null) {
                        hu2Var.b(iB);
                    }
                    iC = iB;
                    break;
                }
                if (!b91.E(nt2Var, nn5Var)) {
                    wq3 wq3Var = this.t0;
                    if (wq3Var == null || !qp2.o(wq3Var.b, strE)) {
                        int i = zgVar.b;
                        int[] iArr = (int[]) zgVar.e;
                        if (iArr[i] == -2) {
                            iArr[i] = -1;
                            i--;
                            zgVar.b = i;
                        }
                        if (i != -1) {
                            zgVar.b = i - 1;
                        }
                        t0Var.o(ps4.f('\'', "Encountered an unknown key '", strE), j06.r0(t0Var.y(0, t0Var.b), strE, 0, 6), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                        throw null;
                    }
                    wq3Var.b = null;
                }
                ArrayList arrayList = new ArrayList();
                byte bU = t0Var.u();
                if (bU == 8 || bU == 6) {
                    while (true) {
                        byte bU2 = t0Var.u();
                        if (bU2 == 1) {
                            t0Var.e();
                        } else {
                            if (bU2 == 8 || bU2 == 6) {
                                arrayList.add(Byte.valueOf(bU2));
                            } else if (bU2 == 9) {
                                if (((Number) is0.N0(arrayList)).byteValue() != 8) {
                                    t0.p(t0Var, "found ] instead of }", 0, null, 6);
                                    throw null;
                                }
                                ns0.v0(arrayList);
                            } else if (bU2 == 7) {
                                if (((Number) is0.N0(arrayList)).byteValue() != 6) {
                                    t0.p(t0Var, "found } instead of ]", 0, null, 6);
                                    throw null;
                                }
                                ns0.v0(arrayList);
                            } else if (bU2 == 10) {
                                t0.p(t0Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                throw null;
                            }
                            t0Var.f();
                            if (arrayList.size() == 0) {
                                break;
                            }
                        }
                    }
                } else {
                    t0Var.l();
                }
                z2 = t0Var.z();
            }
        } else if (iOrdinal != 2) {
            boolean z3 = t0Var.z();
            if (t0Var.c()) {
                int i2 = this.s0;
                if (i2 != -1 && !z3) {
                    t0.p(t0Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                iC = i2 + 1;
                this.s0 = iC;
            } else if (z3) {
                qm8.g(t0Var, "array");
                throw null;
            }
        } else {
            int i3 = this.s0;
            boolean z4 = i3 % 2 != 0;
            if (!z4) {
                t0Var.h(':');
            } else if (i3 != -1) {
                z = t0Var.z();
            }
            if (t0Var.c()) {
                if (z4) {
                    int i4 = this.s0;
                    int i5 = t0Var.b;
                    if (i4 == -1) {
                        if (z) {
                            t0.p(t0Var, "Unexpected leading comma", i5, null, 4);
                            throw null;
                        }
                    } else if (!z) {
                        t0.p(t0Var, "Expected comma after the key-value pair", i5, null, 4);
                        throw null;
                    }
                }
                iC = this.s0 + 1;
                this.s0 = iC;
            } else if (z) {
                qm8.h(t0Var);
                throw null;
            }
        }
        if (my6Var != my6.MAP) {
            ((int[]) zgVar.e)[zgVar.b] = iC;
        }
        return iC;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final String m() {
        return this.q0.j();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0138  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0139, please report this as an issue */
    @Override // com.aibrowser.runtime.t91
    public final Object n(zz2 zz2Var) {
        String message;
        nt2 nt2Var = this.o0;
        t0 t0Var = this.q0;
        zg zgVar = t0Var.c;
        zz2Var.getClass();
        try {
            if (!(zz2Var instanceof k1)) {
                return zz2Var.b(this);
            }
            String strC = ql7.c(nt2Var, ((k1) zz2Var).d());
            String strT = t0Var.t(strC);
            if (strT != null) {
                try {
                    zz2 zz2VarB = vl7.b((k1) zz2Var, this, strT);
                    this.t0 = new wq3(strC, (byte) 1);
                    return zz2VarB.b(this);
                } catch (un5 e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strX0 = j06.x0(j06.G0(message2, '\n'), ".");
                    String message3 = e.getMessage();
                    message3.getClass();
                    String strSubstring = "";
                    int iL0 = j06.l0(message3, '\n', 0, 6);
                    if (iL0 != -1) {
                        strSubstring = message3.substring(iL0 + 1, message3.length());
                    }
                    t0.p(t0Var, strX0, 0, strSubstring, 2);
                    throw null;
                }
            }
            String strC2 = ql7.c(nt2Var, ((k1) zz2Var).d());
            eu2 eu2VarG = g();
            String strA = ((k1) zz2Var).d().a();
            if (eu2VarG instanceof yu2) {
                yu2 yu2Var = (yu2) eu2VarG;
                eu2 eu2Var = (eu2) yu2Var.get(strC2);
                try {
                    return z88.d(nt2Var, strC2, yu2Var, vl7.b((k1) zz2Var, this, eu2Var != null ? gu2.d(gu2.h(eu2Var)) : null));
                } catch (un5 e2) {
                    String message4 = e2.getMessage();
                    message4.getClass();
                    throw new cu2(qm8.f(-1, message4, null, null, nt2Var.a.h ? qm8.i(-1, yu2Var.toString()).toString() : null), message4);
                }
            }
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(yu2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarG.getClass()).C());
            sb.append(" as the serialized body of ");
            sb.append(strA);
            String string = sb.toString();
            throw new cu2(qm8.f(-1, string, zgVar.a(), null, nt2Var.a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null), string);
            message = e.getMessage();
            message.getClass();
            if (j06.f0(message, "at path", false)) {
                throw e;
            }
            throw rm8.a(e, e.getMessage() + " at path: " + zgVar.a());
        } catch (ep3 e3) {
            message = e3.getMessage();
            message.getClass();
            if (j06.f0(message, "at path", false)) {
                throw e3;
            }
            throw rm8.a(e3, e3.getMessage() + " at path: " + zgVar.a());
        }
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.kx0
    public final Object o(nn5 nn5Var, int i, zz2 zz2Var, Object obj) {
        zg zgVar = this.q0.c;
        nn5Var.getClass();
        zz2Var.getClass();
        boolean z = this.p0 == my6.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) zgVar.e;
            int i2 = zgVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) zgVar.d)[i2] = pm8.q;
            }
        }
        Object objN = n(zz2Var);
        if (z) {
            int[] iArr2 = (int[]) zgVar.e;
            int i3 = zgVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                zgVar.b = i4;
                if (i4 == ((Object[]) zgVar.d).length) {
                    zgVar.d();
                }
            }
            Object[] objArr = (Object[]) zgVar.d;
            int i5 = zgVar.b;
            objArr[i5] = ((vt2) zgVar.c).h ? objN : vj8.s;
            ((int[]) zgVar.e)[i5] = -2;
        }
        return objN;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final long p() {
        return this.q0.i();
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final boolean q() {
        boolean z;
        hu2 hu2Var = this.u0;
        if (!(hu2Var != null ? hu2Var.a() : false)) {
            t0 t0Var = this.q0;
            int iW = t0Var.w(t0Var.x());
            int length = t0Var.r().length() - iW;
            if (length >= 4 && iW != -1) {
                int i = 0;
                while (true) {
                    if (i >= 4) {
                        if (length <= 4 || t60.q(t0Var.r().charAt(iW + 4)) != 0) {
                            t0Var.b = iW + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i) == t0Var.r().charAt(iW + i)) {
                        i++;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.kx0
    public final void r(nn5 nn5Var) {
        nn5Var.getClass();
        if (nn5Var.e() == 0 && b91.E(this.o0, nn5Var)) {
            while (l(nn5Var) != -1) {
            }
        }
        t0 t0Var = this.q0;
        if (t0Var.z()) {
            qm8.g(t0Var, "");
            throw null;
        }
        t0Var.h(this.p0.l);
        zg zgVar = t0Var.c;
        int i = zgVar.b;
        int[] iArr = (int[]) zgVar.e;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            zgVar.b = i;
        }
        if (i != -1) {
            zgVar.b = i - 1;
        }
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final int v(nn5 nn5Var) {
        nn5Var.getClass();
        t0 t0Var = this.q0;
        return b91.C(nn5Var, this.o0, t0Var.j(), " at path ".concat(t0Var.c.a()));
    }

    @Override // com.aibrowser.runtime.au2
    public final nt2 w() {
        return this.o0;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final byte z() {
        t0 t0Var = this.q0;
        long jI = t0Var.i();
        byte b = (byte) jI;
        if (jI == b) {
            return b;
        }
        t0.p(t0Var, "Failed to parse byte for input '" + jI + '\'', 0, null, 6);
        throw null;
    }
}
