package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cf1 extends v0 {
    public static final /* synthetic */ yz2[] p = {new xu4(cf1.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0), new xu4(cf1.class, "arguments", "getArguments()Ljava/util/List;", 0)};
    public final s43 l;
    public final boolean m;
    public final a35 n;
    public final a35 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf1(s43 s43Var, z72 z72Var, boolean z) {
        super(z72Var);
        s43Var.getClass();
        this.l = s43Var;
        this.m = z;
        this.n = en7.a(null, new af1(this, (byte) 0));
        this.o = en7.a(null, new h2((byte) 7, this, z72Var, false));
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean A() {
        s43 s43Var = this.l;
        if (s43Var != null) {
            cv3 cv3Var = y23.e;
            return y23.B(s43Var, dy5.b);
        }
        y23.a(138);
        throw null;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean F() {
        return this.l instanceof yy4;
    }

    @Override // com.aibrowser.runtime.a03
    public final List I() {
        yz2 yz2Var = p[1];
        Object objA = this.o.a();
        objA.getClass();
        return (List) objA;
    }

    @Override // com.aibrowser.runtime.a03
    public final vy2 J() {
        yz2 yz2Var = p[0];
        return (vy2) this.n.a();
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean K() {
        return xj8.i(this.l);
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 O() {
        pn6 pn6VarR0 = this.l.r0();
        if (pn6VarR0 instanceof k02) {
            return new cf1(((k02) pn6VarR0).l, 0);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 P(boolean z) {
        s43 s43VarI0;
        s43 s43Var = this.l;
        if (z) {
            s43VarI0 = pm8.I0(s43Var.r0(), true);
            if (s43VarI0 == null) {
                return this;
            }
        } else {
            dc1 dc1Var = s43Var instanceof dc1 ? (dc1) s43Var : null;
            if (dc1Var == null || (s43VarI0 = dc1Var.l) == null) {
                return this;
            }
        }
        return new cf1(s43VarI0, null, false);
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 S(boolean z) {
        s43 s43Var = this.l;
        s43Var.getClass();
        if (!(s43Var.r0() instanceof k02) && s43Var.p0() == z) {
            return this;
        }
        pn6 pn6VarG = lk6.g(s43Var, z);
        pn6VarG.getClass();
        return new cf1(pn6VarG, null, false);
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 T() {
        pn6 pn6VarR0 = this.l.r0();
        if (pn6VarR0 instanceof k02) {
            return new cf1(((k02) pn6VarR0).m, 0);
        }
        return null;
    }

    public final vy2 U(s43 s43Var) {
        yy2 yy2VarA;
        d03 d03VarA;
        s43 s43VarB;
        if (this.m) {
            pq0 pq0VarA = s43Var.o0().A();
            m04 m04Var = pq0VarA instanceof m04 ? (m04) pq0VarA : null;
            if (m04Var != null) {
                return new b03(tf1.g(m04Var));
            }
        }
        pq0 pq0VarA2 = s43Var.o0().A();
        if (pq0VarA2 instanceof uq3) {
            Class clsQ = uo6.q((uq3) pq0VarA2);
            if (clsQ != null) {
                if (!y23.z(s43Var)) {
                    if (lk6.e(s43Var)) {
                        return new oy2(clsQ);
                    }
                    Class cls = (Class) p15.b.get(clsQ);
                    if (cls != null) {
                        clsQ = cls;
                    }
                    return new oy2(clsQ);
                }
                zj6 zj6Var = (zj6) is0.b1(s43Var.m0());
                if (zj6Var == null || (s43VarB = zj6Var.b()) == null) {
                    return new oy2(clsQ);
                }
                vy2 vy2VarU = U(u98.i(s43VarB));
                if (vy2VarU != null) {
                    return new oy2(uo6.e(hw2.n(go8.a(vy2VarU))));
                }
                bv1.y("Cannot determine classifier for array element type: ", this);
                return null;
            }
        } else if (pq0VarA2 instanceof tj6) {
            tj6 tj6Var = (tj6) pq0VarA2;
            f91 f91VarQ = tj6Var.q();
            f91VarQ.getClass();
            if (f91VarQ instanceof uq3) {
                d03VarA = bo8.a((uq3) f91VarQ);
            } else if (f91VarQ instanceof ck0) {
                f91 f91VarQ2 = ((ck0) f91VarQ).q();
                f91VarQ2.getClass();
                if (f91VarQ2 instanceof uq3) {
                    yy2VarA = bo8.a((uq3) f91VarQ2);
                } else {
                    mg1 mg1Var = f91VarQ instanceof mg1 ? (mg1) f91VarQ : null;
                    if (mg1Var == null) {
                        bv1.y("Non-class callable descriptor must be deserialized: ", f91VarQ);
                        return null;
                    }
                    jg1 jg1VarM = mg1Var.M();
                    if (jg1VarM instanceof ax2) {
                        x25 x25Var = ((ax2) jg1VarM).m;
                        x25 x25Var2 = x25Var != null ? x25Var : null;
                        if (x25Var2 == null) {
                            bv1.s("Container of top-level deserialized member is not resolved: ", mg1Var, " (", x25Var);
                            return null;
                        }
                        wy2 wy2VarC = f35.a.c(x25Var2.a);
                        wy2VarC.getClass();
                        yy2VarA = (pz2) wy2VarC;
                    } else if (jg1VarM instanceof ah3) {
                        yy2VarA = ((ah3) jg1VarM).k;
                    } else {
                        if (!(jg1VarM instanceof d35)) {
                            bv1.y("Container of deserialized member is not resolved: ", mg1Var);
                            return null;
                        }
                        yy2VarA = hq1.l;
                    }
                }
                Object objW = f91VarQ.w(new eh0(yy2VarA), nm6.a);
                objW.getClass();
                d03VarA = (d03) objW;
            } else {
                bv1.y("Unknown type parameter container: ", f91VarQ);
            }
            return new c03(d03VarA, tj6Var);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.v0
    public final a03 a() {
        s43 s43Var = this.l;
        s43Var.getClass();
        pn6 pn6VarR0 = s43Var.r0();
        g gVar = pn6VarR0 instanceof g ? (g) pn6VarR0 : null;
        zr5 zr5Var = gVar != null ? gVar.m : null;
        if (zr5Var != null) {
            return new cf1(zr5Var, this.k, true);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean equals(Object obj) {
        if (!v36.a) {
            return super.equals(obj);
        }
        if (!(obj instanceof cf1)) {
            return false;
        }
        cf1 cf1Var = (cf1) obj;
        return qp2.o(this.l, cf1Var.l) && qp2.o(J(), cf1Var.J()) && I().equals(cf1Var.I());
    }

    @Override // com.aibrowser.runtime.v0
    public final gy2 f() {
        pq0 pq0VarA = this.l.o0().A();
        uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
        if (uq3Var != null) {
            String str = os2.a;
            if (os2.j.containsKey(rf1.f(uq3Var))) {
                if (v36.a) {
                    vy2 vy2VarJ = J();
                    vy2VarJ.getClass();
                    return new zs3((gy2) vy2VarJ, tf1.g(uq3Var).a.a, new bf1(uq3Var, (byte) 0), new bf1(uq3Var, (byte) 1));
                }
                c62 c62VarG = tf1.g(uq3Var);
                vy2 vy2VarJ2 = J();
                vy2VarJ2.getClass();
                return kr8.a(c62VarG, (gy2) vy2VarJ2);
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return uo6.d(this.l);
    }

    @Override // com.aibrowser.runtime.v0
    public final int hashCode() {
        if (!v36.a) {
            return super.hashCode();
        }
        int iHashCode = this.l.hashCode() * 31;
        vy2 vy2VarJ = J();
        return I().hashCode() + ((iHashCode + (vy2VarJ != null ? vy2VarJ.hashCode() : 0)) * 31);
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean w() {
        s43 s43Var = this.l;
        s43Var.getClass();
        return s43Var.r0() instanceof dc1;
    }

    @Override // com.aibrowser.runtime.a03
    public final boolean z() {
        return this.l.p0();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cf1(s43 s43Var, int i) {
        this(s43Var, null, false);
        s43Var.getClass();
    }
}
