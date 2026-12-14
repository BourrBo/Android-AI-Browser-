package com.aibrowser.runtime;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zr0 {
    public int a;
    public int b;
    public int c;
    public final Object d;

    public zr0(vn0 vn0Var) {
        this.c = 0;
        Charset charset = uo2.a;
        this.d = vn0Var;
        vn0Var.l = this;
    }

    public int a() {
        int iZ = this.c;
        if (iZ != 0) {
            this.a = iZ;
            this.c = 0;
        } else {
            iZ = ((vn0) this.d).z();
            this.a = iZ;
        }
        if (iZ == 0 || iZ == this.b) {
            return Integer.MAX_VALUE;
        }
        return iZ >>> 3;
    }

    public int b(int i) {
        return ((n64) this.d).d[this.b + i];
    }

    public Object c(int i) {
        return ((n64) this.d).f[this.c + i];
    }

    public void d(Object obj, ld5 ld5Var, ow1 ow1Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            ld5Var.f(obj, this, ow1Var);
            if (this.a != this.b) {
                throw new aq2("Failed to parse the message.");
            }
            this.b = i;
        } catch (Throwable th) {
            this.b = i;
            throw th;
        }
    }

    public void e(Object obj, ld5 ld5Var, ow1 ow1Var) throws aq2 {
        vn0 vn0Var = (vn0) this.d;
        int iA = vn0Var.A();
        if (vn0Var.k >= 100) {
            throw new aq2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iJ = vn0Var.j(iA);
        vn0Var.k++;
        ld5Var.f(obj, this, ow1Var);
        vn0Var.a(0);
        vn0Var.k--;
        vn0Var.i(iJ);
    }

    public void f(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Boolean.valueOf(vn0Var.k()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Boolean.valueOf(vn0Var.k()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public uf0 g() throws yp2 {
        y(2);
        return ((vn0) this.d).l();
    }

    public void h(mx4 mx4Var) throws yp2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        if ((this.a & 7) != 2) {
            throw aq2.b();
        }
        do {
            mx4Var.add(g());
            if (vn0Var.d()) {
                return;
            } else {
                iZ = vn0Var.z();
            }
        } while (iZ == this.a);
        this.c = iZ;
    }

    public void i(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                mx4Var.add(Double.valueOf(vn0Var.m()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iA = vn0Var.A();
        if ((iA & 7) != 0) {
            throw new aq2("Failed to parse the message.");
        }
        int iC = vn0Var.c() + iA;
        do {
            mx4Var.add(Double.valueOf(vn0Var.m()));
        } while (vn0Var.c() < iC);
    }

    public void j(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Integer.valueOf(vn0Var.n()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Integer.valueOf(vn0Var.n()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public Object k(sx6 sx6Var, Class cls, ow1 ow1Var) throws aq2 {
        vn0 vn0Var = (vn0) this.d;
        switch (sx6Var.ordinal()) {
            case 0:
                y(1);
                return Double.valueOf(vn0Var.m());
            case 1:
                y(5);
                return Float.valueOf(vn0Var.q());
            case 2:
                y(0);
                return Long.valueOf(vn0Var.s());
            case 3:
                y(0);
                return Long.valueOf(vn0Var.B());
            case 4:
                y(0);
                return Integer.valueOf(vn0Var.r());
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                y(1);
                return Long.valueOf(vn0Var.p());
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                y(5);
                return Integer.valueOf(vn0Var.o());
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                y(0);
                return Boolean.valueOf(vn0Var.k());
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                y(2);
                return vn0Var.y();
            case lo8.a /* 9 */:
            default:
                lw.n("unsupported field type.");
                return null;
            case lo8.b /* 10 */:
                y(2);
                ld5 ld5VarA = lx4.c.a(cls);
                ra2 ra2VarI = ld5VarA.i();
                e(ra2VarI, ld5VarA, ow1Var);
                ld5VarA.c(ra2VarI);
                return ra2VarI;
            case 11:
                return g();
            case lo8.c /* 12 */:
                y(0);
                return Integer.valueOf(vn0Var.A());
            case 13:
                y(0);
                return Integer.valueOf(vn0Var.n());
            case 14:
                y(5);
                return Integer.valueOf(vn0Var.t());
            case xb8.e /* 15 */:
                y(1);
                return Long.valueOf(vn0Var.u());
            case 16:
                y(0);
                return Integer.valueOf(vn0Var.v());
            case 17:
                y(0);
                return Long.valueOf(vn0Var.w());
        }
    }

    public void l(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iA = vn0Var.A();
            if ((iA & 3) != 0) {
                throw new aq2("Failed to parse the message.");
            }
            int iC = vn0Var.c() + iA;
            do {
                mx4Var.add(Integer.valueOf(vn0Var.o()));
            } while (vn0Var.c() < iC);
            return;
        }
        if (i != 5) {
            throw aq2.b();
        }
        do {
            mx4Var.add(Integer.valueOf(vn0Var.o()));
            if (vn0Var.d()) {
                return;
            } else {
                iZ = vn0Var.z();
            }
        } while (iZ == this.a);
        this.c = iZ;
    }

    public void m(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                mx4Var.add(Long.valueOf(vn0Var.p()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iA = vn0Var.A();
        if ((iA & 7) != 0) {
            throw new aq2("Failed to parse the message.");
        }
        int iC = vn0Var.c() + iA;
        do {
            mx4Var.add(Long.valueOf(vn0Var.p()));
        } while (vn0Var.c() < iC);
    }

    public void n(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iA = vn0Var.A();
            if ((iA & 3) != 0) {
                throw new aq2("Failed to parse the message.");
            }
            int iC = vn0Var.c() + iA;
            do {
                mx4Var.add(Float.valueOf(vn0Var.q()));
            } while (vn0Var.c() < iC);
            return;
        }
        if (i != 5) {
            throw aq2.b();
        }
        do {
            mx4Var.add(Float.valueOf(vn0Var.q()));
            if (vn0Var.d()) {
                return;
            } else {
                iZ = vn0Var.z();
            }
        } while (iZ == this.a);
        this.c = iZ;
    }

    public void o(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Integer.valueOf(vn0Var.r()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Integer.valueOf(vn0Var.r()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public void p(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Long.valueOf(vn0Var.s()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Long.valueOf(vn0Var.s()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public void q(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iA = vn0Var.A();
            if ((iA & 3) != 0) {
                throw new aq2("Failed to parse the message.");
            }
            int iC = vn0Var.c() + iA;
            do {
                mx4Var.add(Integer.valueOf(vn0Var.t()));
            } while (vn0Var.c() < iC);
            return;
        }
        if (i != 5) {
            throw aq2.b();
        }
        do {
            mx4Var.add(Integer.valueOf(vn0Var.t()));
            if (vn0Var.d()) {
                return;
            } else {
                iZ = vn0Var.z();
            }
        } while (iZ == this.a);
        this.c = iZ;
    }

    public void r(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                mx4Var.add(Long.valueOf(vn0Var.u()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iA = vn0Var.A();
        if ((iA & 7) != 0) {
            throw new aq2("Failed to parse the message.");
        }
        int iC = vn0Var.c() + iA;
        do {
            mx4Var.add(Long.valueOf(vn0Var.u()));
        } while (vn0Var.c() < iC);
    }

    public void s(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Integer.valueOf(vn0Var.v()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Integer.valueOf(vn0Var.v()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public void t(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Long.valueOf(vn0Var.w()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Long.valueOf(vn0Var.w()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public void u(mx4 mx4Var, boolean z) throws yp2 {
        String strX;
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        if ((this.a & 7) != 2) {
            throw aq2.b();
        }
        do {
            if (z) {
                y(2);
                strX = vn0Var.y();
            } else {
                y(2);
                strX = vn0Var.x();
            }
            mx4Var.add(strX);
            if (vn0Var.d()) {
                return;
            } else {
                iZ = vn0Var.z();
            }
        } while (iZ == this.a);
        this.c = iZ;
    }

    public void v(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Integer.valueOf(vn0Var.A()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Integer.valueOf(vn0Var.A()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public void w(mx4 mx4Var) throws aq2 {
        int iZ;
        vn0 vn0Var = (vn0) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                mx4Var.add(Long.valueOf(vn0Var.B()));
                if (vn0Var.d()) {
                    return;
                } else {
                    iZ = vn0Var.z();
                }
            } while (iZ == this.a);
            this.c = iZ;
            return;
        }
        if (i != 2) {
            throw aq2.b();
        }
        int iC = vn0Var.c() + vn0Var.A();
        do {
            mx4Var.add(Long.valueOf(vn0Var.B()));
        } while (vn0Var.c() < iC);
        x(iC);
    }

    public void x(int i) throws aq2 {
        if (((vn0) this.d).c() != i) {
            throw aq2.e();
        }
    }

    public void y(int i) throws yp2 {
        if ((this.a & 7) != i) {
            throw aq2.b();
        }
    }

    public boolean z() {
        int i;
        vn0 vn0Var = (vn0) this.d;
        if (vn0Var.d() || (i = this.a) == this.b) {
            return false;
        }
        return vn0Var.D(i);
    }

    public zr0(n64 n64Var) {
        this.d = n64Var;
    }
}
