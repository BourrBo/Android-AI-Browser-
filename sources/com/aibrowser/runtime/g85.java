package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g85 {
    public static final void a(hi3 hi3Var, no5 no5Var, ct ctVar, ct ctVar2, ct ctVar3, z72 z72Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(35502347);
        int i2 = i | (z92Var2.d(hi3Var.ordinal()) ? 4 : 2) | (z92Var2.f(no5Var) ? 32 : 16) | (z92Var2.f(ctVar) ? 256 : 128) | (z92Var2.f(ctVar2) ? 2048 : 1024) | (z92Var2.f(ctVar3) ? 16384 : 8192) | (z92Var2.h(z72Var) ? 131072 : 65536);
        if (z92Var2.N(i2 & 1, (74899 & i2) != 74898)) {
            if (hi3Var != hi3.k) {
                z92Var2.W(1088747817);
                c88.c(ctVar, ao2.B(R.string.lock_current, z92Var2), "lock_current", !no5Var.a, null, z72Var, z92Var2, 384 | ((i2 >> 6) & 14) | (i2 & 458752), 16);
                z92Var2.p(false);
            } else {
                z92Var2.W(1088945783);
                z92Var2.p(false);
            }
            if (hi3Var != hi3.m) {
                z92Var2.W(1089005024);
                mb6.b(ao2.B(R.string.lock_password_help, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                z92Var2 = z92Var;
                int i3 = i2 & 458752;
                c88.c(ctVar2, ao2.B(R.string.lock_password, z92Var2), "lock_new", !no5Var.a, null, z72Var, z92Var2, 384 | ((i2 >> 9) & 14) | i3, 16);
                c88.c(ctVar3, ao2.B(R.string.lock_confirmation, z92Var2), "lock_confirm", !no5Var.a, null, z72Var, z92Var2, 384 | ((i2 >> 12) & 14) | i3, 16);
                z92Var2.p(false);
            } else {
                z92Var2.W(1089457655);
                z92Var2.p(false);
            }
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new db0(hi3Var, no5Var, ctVar, ctVar2, ctVar3, z72Var, i);
        }
    }

    public static final void b(up5 up5Var, z92 z92Var, int i) {
        final up5 up5Var2;
        wz7 wz7Var;
        ku3 ku3Var;
        int i2;
        boolean z;
        ku3 ku3Var2;
        z92 z92Var2 = z92Var;
        z92Var2.X(1394681206);
        int i3 = i | (z92Var2.h(up5Var) ? 4 : 2);
        if (z92Var2.N(i3 & 1, (i3 & 3) != 2)) {
            ku3 ku3VarY = qp2.y(up5Var.i, z92Var2);
            ku3 ku3VarY2 = qp2.y(up5Var.j, z92Var2);
            ku3 ku3VarY3 = qp2.y(up5Var.l, z92Var2);
            Object objK = z92Var2.K();
            wz7 wz7Var2 = dx0.a;
            if (objK == wz7Var2) {
                objK = ip2.A(null);
                z92Var2.g0(objK);
            }
            ku3 ku3Var3 = (ku3) objK;
            qt qtVar = (qt) ku3VarY.getValue();
            int i4 = i3 & 14;
            boolean z2 = i4 == 4 || z92Var2.h(up5Var);
            Object objK2 = z92Var2.K();
            if (z2 || objK2 == wz7Var2) {
                objK2 = new sk((byte) 1, null, up5Var);
                z92Var2.g0(objK2);
            }
            rl3.i((o82) objK2, z92Var2, nm6.a);
            nr nrVar = ((no5) ku3VarY3.getValue()).b;
            boolean zF = z92Var2.f(ku3VarY3);
            Object objK3 = z92Var2.K();
            if (zF || objK3 == wz7Var2) {
                objK3 = new tu(ku3VarY3, ku3Var3, null, (byte) 0);
                z92Var2.g0(objK3);
            }
            rl3.i((o82) objK3, z92Var2, nrVar);
            zy1 zy1Var = qt5.a;
            gt0 gt0VarA = et0.a(new pw(8.0f, new lw((byte) 0)), lr0.x, z92Var2, 6);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, zy1Var);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            hm7.a(null, 0.0f, 0L, z92Var2, 0, 7);
            String strB = ao2.B(R.string.lock_card, z92Var2);
            Object objK4 = z92Var2.K();
            if (objK4 == wz7Var2) {
                objK4 = new w1((byte) 24);
                z92Var2.g0(objK4);
            }
            mb6.b(strB, jm5.a(iq3.k, false, (k82) objK4), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).g, z92Var, 0, 0, 131068);
            z92Var2 = z92Var;
            if (qtVar == null) {
                z92Var2.W(-196316785);
                ou4.a(null, 0L, 0.0f, 0L, 0, 0.0f, z92Var, 0, 63);
                z92Var2 = z92Var;
                z92Var2.p(false);
                up5Var2 = up5Var;
                z = false;
                ku3Var2 = ku3Var3;
                i2 = i4;
                wz7Var = wz7Var2;
            } else {
                z92Var2.W(-196258505);
                boolean zBooleanValue = ((Boolean) ku3VarY2.getValue()).booleanValue();
                no5 no5Var = (no5) ku3VarY3.getValue();
                Object objK5 = z92Var2.K();
                wz7Var = wz7Var2;
                if (objK5 == wz7Var) {
                    ku3Var = ku3Var3;
                    objK5 = new e8(ku3Var, (byte) 3);
                    z92Var2.g0(objK5);
                } else {
                    ku3Var = ku3Var3;
                }
                i2 = i4;
                z = false;
                ku3Var2 = ku3Var;
                e(up5Var, qtVar, zBooleanValue, no5Var, (k82) objK5, z92Var2, 24584 | i2);
                up5Var2 = up5Var;
                z92Var2.p(false);
            }
            z92Var2.p(true);
            final hi3 hi3Var = (hi3) ku3Var2.getValue();
            if (hi3Var == null) {
                z92Var2.W(-564703447);
                z92Var2.p(z);
            } else {
                z92Var2.W(-564703446);
                boolean zBooleanValue2 = ((Boolean) ku3VarY2.getValue()).booleanValue();
                no5 no5Var2 = (no5) ku3VarY3.getValue();
                boolean z3 = (i2 == 4 || z92Var2.h(up5Var2)) ? true : z;
                Object objK6 = z92Var2.K();
                if (z3 || objK6 == wz7Var) {
                    objK6 = new f8(up5Var2, ku3Var2, (byte) 6);
                    z92Var2.g0(objK6);
                }
                z72 z72Var = (z72) objK6;
                boolean zD = z92Var2.d(hi3Var.ordinal()) | ((i2 == 4 || z92Var2.h(up5Var2)) ? true : z);
                Object objK7 = z92Var2.K();
                if (zD || objK7 == wz7Var) {
                    objK7 = new r82() { // from class: com.aibrowser.runtime.pu
                        @Override // com.aibrowser.runtime.r82
                        public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                            char[] cArr = (char[]) obj;
                            char[] cArr2 = (char[]) obj2;
                            char[] cArr3 = (char[]) obj3;
                            xu xuVar = (xu) obj4;
                            boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
                            cArr.getClass();
                            cArr2.getClass();
                            cArr3.getClass();
                            xuVar.getClass();
                            up5Var2.f(new uu(hi3Var, cArr2, cArr3, xuVar, zBooleanValue3, cArr, null));
                            return nm6.a;
                        }
                    };
                    z92Var2.g0(objK7);
                }
                c(hi3Var, zBooleanValue2, no5Var2, z72Var, (r82) objK7, z92Var2, 0);
                z92Var2.p(z);
            }
        } else {
            up5Var2 = up5Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new qu(up5Var2, i);
        }
    }

    public static final void c(final hi3 hi3Var, final boolean z, final no5 no5Var, z72 z72Var, final r82 r82Var, z92 z92Var, int i) {
        boolean z2;
        final ku3 ku3Var;
        no5Var.getClass();
        z72Var.getClass();
        r82Var.getClass();
        z92Var.X(1070517174);
        int i2 = i | (z92Var.d(hi3Var.ordinal()) ? 4 : 2) | (z92Var.g(z) ? 32 : 16) | (z92Var.f(no5Var) ? 256 : 128) | (z92Var.h(z72Var) ? 2048 : 1024) | (z92Var.h(r82Var) ? 16384 : 8192);
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (objK == obj) {
                objK = new ct();
                z92Var.g0(objK);
            }
            final ct ctVar = (ct) objK;
            Object objK2 = z92Var.K();
            if (objK2 == obj) {
                objK2 = new ct();
                z92Var.g0(objK2);
            }
            final ct ctVar2 = (ct) objK2;
            Object objK3 = z92Var.K();
            if (objK3 == obj) {
                objK3 = new ct();
                z92Var.g0(objK3);
            }
            final ct ctVar3 = (ct) objK3;
            Object objK4 = z92Var.K();
            if (objK4 == obj) {
                objK4 = ip2.A(xu.n);
                z92Var.g0(objK4);
            }
            final ku3 ku3Var2 = (ku3) objK4;
            Object objK5 = z92Var.K();
            if (objK5 == obj) {
                objK5 = ip2.A(Boolean.FALSE);
                z92Var.g0(objK5);
            }
            final ku3 ku3Var3 = (ku3) objK5;
            c88.a(new ct[]{ctVar, ctVar2, ctVar3}, z92Var, 0);
            boolean zH = ((i2 & 7168) == 2048) | z92Var.h(ctVar) | z92Var.h(ctVar2) | z92Var.h(ctVar3);
            Object objK6 = z92Var.K();
            if (zH || objK6 == obj) {
                z2 = false;
                Object yeVar = new ye((Object) ctVar, (Object) ctVar2, (Object) ctVar3, z72Var, (byte) 1);
                z92Var.g0(yeVar);
                objK6 = yeVar;
            } else {
                z2 = false;
            }
            z72 z72Var2 = (z72) objK6;
            boolean zH2 = ((i2 & 896) != 256 ? z2 : true) | ((57344 & i2) == 16384 ? true : z2) | z92Var.h(ctVar) | z92Var.h(ctVar2) | z92Var.h(ctVar3) | ((i2 & 112) != 32 ? z2 : true);
            Object objK7 = z92Var.K();
            if (zH2 || objK7 == obj) {
                Object obj2 = new z72() { // from class: com.aibrowser.runtime.ku
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        if (!no5Var.a) {
                            r82Var.K(ctVar.b(), ctVar2.b(), ctVar3.b(), (xu) ku3Var2.getValue(), Boolean.valueOf(((Boolean) ku3Var3.getValue()).booleanValue() && z));
                        }
                        return nm6.a;
                    }
                };
                ku3Var = ku3Var3;
                z92Var.g0(obj2);
                objK7 = obj2;
            } else {
                ku3Var = ku3Var3;
            }
            final z72 z72Var3 = (z72) objK7;
            ea8.a(z72Var2, ds3.e0(-168181140, new lu(no5Var, z72Var3), z92Var), null, ds3.e0(2131483434, new lu(z72Var2, no5Var), z92Var), ds3.e0(-1013651575, new ik3(hi3Var, (byte) 10), z92Var), ds3.e0(136180712, new o82() { // from class: com.aibrowser.runtime.mu
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj3, Object obj4) {
                    z92 z92Var2 = (z92) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (z92Var2.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                        lq3 lq3VarB = ys7.b(qt5.m(iq3.k, 520.0f, 1), ys7.a(z92Var2), true);
                        gt0 gt0VarA = et0.a(new pw(8.0f, new lw((byte) 0)), lr0.x, z92Var2, 6);
                        int iHashCode = Long.hashCode(z92Var2.T);
                        zl4 zl4VarL = z92Var2.l();
                        lq3 lq3VarD0 = he.d0(z92Var2, lq3VarB);
                        xw0.c.getClass();
                        z92Var2.Z();
                        if (z92Var2.S) {
                            z92Var2.k(i63.c0);
                        } else {
                            z92Var2.j0();
                        }
                        qu2.M(wz7.p, z92Var2, gt0VarA);
                        qu2.M(wz7.o, z92Var2, zl4VarL);
                        qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                        qu2.F(z92Var2);
                        qu2.M(wz7.n, z92Var2, lq3VarD0);
                        hi3 hi3Var2 = hi3Var;
                        no5 no5Var2 = no5Var;
                        g85.a(hi3Var2, no5Var2, ctVar, ctVar2, ctVar3, z72Var3, z92Var2, 0);
                        ku3 ku3Var4 = ku3Var2;
                        xu xuVar = (xu) ku3Var4.getValue();
                        Object objK8 = z92Var2.K();
                        wz7 wz7Var = dx0.a;
                        if (objK8 == wz7Var) {
                            objK8 = new e8(ku3Var4, (byte) 4);
                            z92Var2.g0(objK8);
                        }
                        k82 k82Var = (k82) objK8;
                        ku3 ku3Var5 = ku3Var;
                        boolean zBooleanValue = ((Boolean) ku3Var5.getValue()).booleanValue();
                        Object objK9 = z92Var2.K();
                        if (objK9 == wz7Var) {
                            objK9 = new e8(ku3Var5, (byte) 5);
                            z92Var2.g0(objK9);
                        }
                        g85.d(hi3Var2, z, no5Var2, xuVar, k82Var, zBooleanValue, (k82) objK9, z92Var2, 1597440);
                        t75.g(no5Var2.b, z92Var2, 0);
                        z92Var2.p(true);
                    } else {
                        z92Var2.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), z92Var, 224304, 4);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ju(hi3Var, z, no5Var, z72Var, r82Var, i);
        }
    }

    public static final void d(final hi3 hi3Var, final boolean z, final no5 no5Var, final xu xuVar, k82 k82Var, final boolean z2, k82 k82Var2, z92 z92Var, final int i) {
        final k82 k82Var3;
        k82 k82Var4;
        z92Var.X(-1975422836);
        int i2 = i | (z92Var.d(hi3Var.ordinal()) ? 4 : 2) | (z92Var.g(z) ? 32 : 16) | (z92Var.f(no5Var) ? 256 : 128) | (z92Var.d(xuVar.ordinal()) ? 2048 : 1024) | (z92Var.g(z2) ? 131072 : 65536);
        if (!z92Var.N(i2 & 1, (599187 & i2) != 599186)) {
            k82Var3 = k82Var;
            k82Var4 = k82Var2;
            z92Var.Q();
        } else if (hi3Var == hi3.k) {
            z92Var.W(-179525493);
            k82Var3 = k82Var;
            g(xuVar, !no5Var.a, k82Var3, z92Var, ((i2 >> 9) & 14) | 384);
            k82Var4 = k82Var2;
            f(z2 && z, z && !no5Var.a, k82Var4, z92Var, 384);
            mb6.b(ao2.B(z ? R.string.lock_quick_available : R.string.lock_quick_unavailable, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92Var.p(false);
        } else {
            k82Var3 = k82Var;
            k82Var4 = k82Var2;
            z92Var.W(-179268906);
            z92Var.p(false);
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            final k82 k82Var5 = k82Var4;
            s05VarR.d = new o82(z, no5Var, xuVar, k82Var3, z2, k82Var5, i) { // from class: com.aibrowser.runtime.ou
                public final /* synthetic */ boolean l;
                public final /* synthetic */ no5 m;
                public final /* synthetic */ xu n;
                public final /* synthetic */ k82 o;
                public final /* synthetic */ boolean p;
                public final /* synthetic */ k82 q;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1597441);
                    g85.d(this.k, this.l, this.m, this.n, this.o, this.p, this.q, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void e(final up5 up5Var, final qt qtVar, boolean z, no5 no5Var, final k82 k82Var, z92 z92Var, int i) {
        z92 z92Var2;
        bt btVar = qtVar.a;
        z92Var.X(-2112431790);
        int i2 = i | (z92Var.h(up5Var) ? 4 : 2) | (z92Var.h(qtVar) ? 32 : 16) | (z92Var.g(z) ? 256 : 128) | (z92Var.f(no5Var) ? 2048 : 1024);
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z2 = btVar != bt.l;
            final byte b = 1;
            final byte b2 = 0;
            mb6.b(ao2.B(z2 ? R.string.lock_enabled : R.string.lock_disabled, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            mb6.b(ao2.B(z ? R.string.lock_quick_available : R.string.lock_quick_unavailable, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92Var2 = z92Var;
            wz7 wz7Var = dx0.a;
            if (!z2) {
                z92Var2.W(-1594153714);
                boolean z3 = (i2 & 14) == 4 || z92Var2.h(up5Var);
                Object objK = z92Var2.K();
                if (z3 || objK == wz7Var) {
                    objK = new z72() { // from class: com.aibrowser.runtime.ru
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b3 = b2;
                            nm6 nm6Var = nm6.a;
                            k82 k82Var2 = k82Var;
                            up5 up5Var2 = up5Var;
                            switch (b3) {
                                case 0:
                                    up5Var2.e();
                                    k82Var2.A(hi3.k);
                                    break;
                                case 1:
                                    up5Var2.e();
                                    k82Var2.A(hi3.l);
                                    break;
                                default:
                                    up5Var2.e();
                                    k82Var2.A(hi3.m);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var2.g0(objK);
                }
                y75.a((z72) objK, null, !no5Var.a, null, null, null, null, null, cl7.a, z92Var2, 805306368, 506);
                z92Var2 = z92Var2;
                z92Var2.p(false);
            } else if (btVar == bt.m) {
                z92Var2.W(-1593849883);
                xu xuVar = qtVar.b;
                boolean z4 = no5Var.a;
                boolean z5 = !z4;
                int i3 = i2 & 14;
                boolean zH = (i3 == 4 || z92Var2.h(up5Var)) | z92Var2.h(qtVar);
                Object objK2 = z92Var2.K();
                if (zH || objK2 == wz7Var) {
                    objK2 = new k82() { // from class: com.aibrowser.runtime.su
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj) {
                            byte b3 = b2;
                            nm6 nm6Var = nm6.a;
                            qt qtVar2 = qtVar;
                            up5 up5Var2 = up5Var;
                            switch (b3) {
                                case 0:
                                    xu xuVar2 = (xu) obj;
                                    xuVar2.getClass();
                                    up5Var2.f(new y(xuVar2, qtVar2, null, (byte) 8));
                                    break;
                                default:
                                    up5Var2.f(new vu(qtVar2, ((Boolean) obj).booleanValue(), null));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var2.g0(objK2);
                }
                g(xuVar, z5, (k82) objK2, z92Var2, 0);
                boolean z6 = qtVar.c;
                boolean z7 = !z4 && (z || z6);
                boolean zH2 = (i3 == 4 || z92Var2.h(up5Var)) | z92Var2.h(qtVar);
                Object objK3 = z92Var2.K();
                if (zH2 || objK3 == wz7Var) {
                    objK3 = new k82() { // from class: com.aibrowser.runtime.su
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj) {
                            byte b3 = b;
                            nm6 nm6Var = nm6.a;
                            qt qtVar2 = qtVar;
                            up5 up5Var2 = up5Var;
                            switch (b3) {
                                case 0:
                                    xu xuVar2 = (xu) obj;
                                    xuVar2.getClass();
                                    up5Var2.f(new y(xuVar2, qtVar2, null, (byte) 8));
                                    break;
                                default:
                                    up5Var2.f(new vu(qtVar2, ((Boolean) obj).booleanValue(), null));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var2.g0(objK3);
                }
                f(z6, z7, (k82) objK3, z92Var2, 0);
                mb6.b(ao2.B(R.string.lock_timeout_help, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).l, z92Var2, 0, 0, 131070);
                boolean z8 = i3 == 4 || z92Var2.h(up5Var);
                Object objK4 = z92Var2.K();
                if (z8 || objK4 == wz7Var) {
                    objK4 = new z72() { // from class: com.aibrowser.runtime.ru
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b3 = b;
                            nm6 nm6Var = nm6.a;
                            k82 k82Var2 = k82Var;
                            up5 up5Var2 = up5Var;
                            switch (b3) {
                                case 0:
                                    up5Var2.e();
                                    k82Var2.A(hi3.k);
                                    break;
                                case 1:
                                    up5Var2.e();
                                    k82Var2.A(hi3.l);
                                    break;
                                default:
                                    up5Var2.e();
                                    k82Var2.A(hi3.m);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var2.g0(objK4);
                }
                boolean z9 = !z4;
                y75.l((z72) objK4, null, z9, null, null, null, cl7.b, z92Var, 805306368, 506);
                boolean z10 = i3 == 4 || z92Var.h(up5Var);
                Object objK5 = z92Var.K();
                if (z10 || objK5 == wz7Var) {
                    final byte b3 = 2;
                    objK5 = new z72() { // from class: com.aibrowser.runtime.ru
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b4 = b3;
                            nm6 nm6Var = nm6.a;
                            k82 k82Var2 = k82Var;
                            up5 up5Var2 = up5Var;
                            switch (b4) {
                                case 0:
                                    up5Var2.e();
                                    k82Var2.A(hi3.k);
                                    break;
                                case 1:
                                    up5Var2.e();
                                    k82Var2.A(hi3.l);
                                    break;
                                default:
                                    up5Var2.e();
                                    k82Var2.A(hi3.m);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK5);
                }
                y75.l((z72) objK5, null, z9, null, null, null, cl7.c, z92Var, 805306368, 506);
                if (i3 != 4 && !z92Var.h(up5Var)) {
                    b = 0;
                }
                Object objK6 = z92Var.K();
                if (b != 0 || objK6 == wz7Var) {
                    n8 n8Var = new n8(0, up5Var, up5.class, "lockNow", "lockNow()V", 0, (byte) 8);
                    z92Var.g0(n8Var);
                    objK6 = n8Var;
                }
                b2 = 0;
                y75.a((z72) ((zy2) objK6), he.n0(iq3.k, "settings_lock_now"), false, null, null, null, null, null, cl7.d, z92Var, 805306416, 508);
                z92Var2 = z92Var;
                z92Var2.p(false);
            } else {
                z92Var2.W(-1592824496);
                z92Var2.p(false);
            }
            t75.g(no5Var.b, z92Var2, b2);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ju(up5Var, qtVar, z, no5Var, k82Var, i);
        }
    }

    public static final void f(boolean z, boolean z2, k82 k82Var, z92 z92Var, int i) {
        boolean z3;
        int i2;
        z92 z92Var2 = z92Var;
        k82Var.getClass();
        z92Var2.X(-458809493);
        if ((i & 6) == 0) {
            z3 = z;
            i2 = (z92Var2.g(z3) ? 4 : 2) | i;
        } else {
            z3 = z;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var2.g(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var2.h(k82Var) ? 256 : 128;
        }
        if (z92Var2.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarV0 = pj6.v0(he.n0(qt5.f(qt5.a, 48.0f, 2), "lock_quick_toggle"), z3, z2, new l75(1), k82Var, 8);
            Object objK = z92Var2.K();
            if (objK == dx0.a) {
                objK = new w1((byte) 25);
                z92Var2.g0(objK);
            }
            lq3 lq3VarA = jm5.a(lq3VarV0, true, (k82) objK);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarA);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            rc8.a(z, null, null, z2, null, z92Var2, (i2 & 14) | 48 | ((i2 << 6) & 7168), 52);
            mb6.b(ao2.B(R.string.lock_quick, z92Var2), ds3.Z(iq3.k, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262140);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new nu(z, z2, k82Var, i, (byte) 0);
        }
    }

    public static final void g(xu xuVar, boolean z, k82 k82Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        xuVar.getClass();
        k82Var.getClass();
        z92Var2.X(278997505);
        int i2 = (i & 6) == 0 ? (z92Var2.d(xuVar.ordinal()) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= z92Var2.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var2.h(k82Var) ? 256 : 128;
        }
        if (z92Var2.N(i2 & 1, (i2 & 147) != 146)) {
            mb6.b(ao2.B(R.string.lock_timeout, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).i, z92Var, 0, 0, 131070);
            z92Var2 = z92Var;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            iq3 iq3Var = iq3.k;
            lq3 lq3VarD0 = he.d0(z92Var2, iq3Var);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            z92Var2.W(197333177);
            xu.p.getClass();
            for (x0 x0Var = new x0(r4, (byte) 0); x0Var.hasNext(); x0Var = x0Var) {
                xu xuVar2 = (xu) x0Var.next();
                boolean z2 = xuVar == xuVar2;
                lq3 lq3VarN0 = he.n0(qt5.f(iq3Var, 48.0f, 2), "lock_timeout_" + xuVar2.name());
                boolean zD = ((i2 & 896) == 256) | z92Var2.d(xuVar2.ordinal());
                Object objK = z92Var2.K();
                if (zD || objK == dx0.a) {
                    objK = new f8(k82Var, xuVar2, (byte) 5);
                    z92Var2.g0(objK);
                }
                lp0.d(z2, (z72) objK, ds3.e0(-512981832, new ik3(xuVar2, (byte) 11), z92Var2), lq3VarN0, z, null, null, null, null, z92Var2, ((i2 << 9) & 57344) | 384, 4064);
                iq3Var = iq3Var;
            }
            z92Var2.p(false);
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new kt(xuVar, z, k82Var, i, (byte) 1);
        }
    }

    public static final boolean h(le4 le4Var, c62 c62Var) {
        le4Var.getClass();
        c62Var.getClass();
        return le4Var.a(c62Var);
    }
}
