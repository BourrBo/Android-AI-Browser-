package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t75 {
    public static final void a(hv hvVar, nr nrVar, boolean z, yt ytVar, vs vsVar, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(1757773011);
        int i2 = i | (z92Var2.f(hvVar) ? 4 : 2) | (z92Var2.d(nrVar == null ? -1 : nrVar.ordinal()) ? 32 : 16) | (z92Var2.g(z) ? 256 : 128) | (z92Var2.d(ytVar.ordinal()) ? 2048 : 1024) | (z92Var2.h(vsVar) ? 16384 : 8192);
        if (!z92Var2.N(i2 & 1, (i2 & 9363) != 9362)) {
            z92Var2.Q();
        } else if (ytVar == yt.l || ytVar == yt.m) {
            z92Var2.W(1574792061);
            ou4.a(null, 0L, 0.0f, 0L, 0, 0.0f, z92Var2, 0, 63);
            mb6.b(ao2.B(R.string.lock_reset_progress, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92Var2 = z92Var;
            z92Var2.p(false);
        } else if (qp2.o(hvVar, cv.a) || qp2.o(hvVar, gv.a)) {
            z92Var2.W(1297731918);
            ou4.a(null, 0L, 0.0f, 0L, 0, 0.0f, z92Var2, 0, 63);
            z92Var2.p(false);
        } else if (qp2.o(hvVar, ev.a)) {
            z92Var2.W(1297734571);
            i(ytVar, vsVar.e, z92Var2, (i2 >> 9) & 14);
            z92Var2.p(false);
        } else if (qp2.o(hvVar, zu.a)) {
            z92Var2.W(1297737788);
            e(vsVar.e, z92Var2, 0);
            z92Var2.p(false);
        } else {
            z92Var2.W(1297739693);
            h(hvVar, nrVar, z, vsVar, z92Var2, (i2 & 1022) | ((i2 >> 3) & 7168));
            z92Var2.p(false);
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new au(hvVar, nrVar, z, ytVar, vsVar, i);
        }
    }

    public static final void b(hv hvVar, boolean z, rd3 rd3Var, cd3 cd3Var, vs vsVar, z92 z92Var, int i) {
        int i2;
        boolean z2;
        rd3 rd3Var2;
        int i3;
        z92Var.X(-2066639880);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(hvVar) : z92Var.h(hvVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= z92Var.g(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(rd3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.d(cd3Var.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(vsVar) ? 16384 : 8192;
        }
        int i4 = i2;
        if (z92Var.N(i4 & 1, (i4 & 9363) != 9362)) {
            Object[] objArr = {hvVar, Boolean.valueOf(vsVar.a()), Boolean.valueOf(z2), cd3Var, (nr) vsVar.h.getValue()};
            int i5 = i4 & 14;
            boolean zH = ((i4 & 112) == 32) | (i5 == 4 || ((i4 & 8) != 0 && z92Var.h(hvVar))) | z92Var.h(vsVar) | ((i4 & 7168) == 2048);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                i3 = i5;
                y yVar = new y(hvVar, vsVar, cd3Var, z2, (g11) null);
                z92Var.g0(yVar);
                objK = yVar;
            } else {
                i3 = i5;
            }
            rl3.l(objArr, (o82) objK, z92Var);
            Boolean boolValueOf = Boolean.valueOf(hvVar instanceof yu);
            z72 z72Var = (z72) vsVar.e.o;
            boolean zH2 = z92Var.h(rd3Var) | (i3 == 4 || ((i4 & 8) != 0 && z92Var.h(hvVar))) | z92Var.h(vsVar);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                rd3Var2 = rd3Var;
                y yVar2 = new y(hvVar, rd3Var2, vsVar, (g11) null, (byte) 7);
                z92Var.g0(yVar2);
                objK2 = yVar2;
            } else {
                rd3Var2 = rd3Var;
            }
            rl3.k(boolValueOf, rd3Var2, z72Var, (o82) objK2, z92Var);
        } else {
            rd3Var2 = rd3Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new bu(hvVar, z, rd3Var2, cd3Var, vsVar, i);
        }
    }

    public static final void c(final hv hvVar, final nr nrVar, final boolean z, final yt ytVar, final o82 o82Var, final k82 k82Var, final p82 p82Var, final z72 z72Var, final z72 z72Var2, final z72 z72Var3, final z72 z72Var4, final z72 z72Var5, z92 z92Var, final int i, final int i2) {
        int i3;
        boolean z2;
        z72 z72Var6;
        int i4;
        s05 s05Var;
        o82 o82Var2;
        int i5;
        hvVar.getClass();
        z92Var.X(1194145022);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? z92Var.f(hvVar) : z92Var.h(hvVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.d(nrVar == null ? -1 : nrVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z2 = z;
            i3 |= z92Var.g(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.d(ytVar.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? z92Var.f(o82Var) : z92Var.h(o82Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= (262144 & i) == 0 ? z92Var.f(k82Var) : z92Var.h(k82Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= (2097152 & i) == 0 ? z92Var.f(p82Var) : z92Var.h(p82Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            z72Var6 = z72Var;
            i3 |= z92Var.h(z72Var6) ? 8388608 : 4194304;
        } else {
            z72Var6 = z72Var;
        }
        if ((i & 100663296) == 0) {
            i3 |= z92Var.h(z72Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= z92Var.h(z72Var3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (z92Var.h(z72Var4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z92Var.h(z72Var5) ? 32 : 16;
        }
        if (z92Var.N(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            int i6 = i3;
            rr rrVar = new rr(o82Var, k82Var, p82Var, z72Var6, new o(z72Var2, z72Var3, z72Var4, z72Var5));
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new ct();
                z92Var.g0(objK);
            }
            ct ctVar = (ct) objK;
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new ct();
                z92Var.g0(objK2);
            }
            ct ctVar2 = (ct) objK2;
            Object objK3 = z92Var.K();
            if (objK3 == wz7Var) {
                objK3 = new o32();
                z92Var.g0(objK3);
            }
            o32 o32Var = (o32) objK3;
            Object objK4 = z92Var.K();
            if (objK4 == wz7Var) {
                objK4 = rl3.A(z92Var);
                z92Var.g0(objK4);
            }
            d31 d31Var = (d31) objK4;
            Object objK5 = z92Var.K();
            if (objK5 == wz7Var) {
                i5 = i6;
                vs vsVar = new vs(ctVar, ctVar2, o32Var, d31Var, rrVar);
                z92Var.g0(vsVar);
                objK5 = vsVar;
            } else {
                i5 = i6;
            }
            vs vsVar2 = (vs) objK5;
            vsVar2.getClass();
            vsVar2.e = rrVar;
            rd3 rd3VarM = ((od3) z92Var.j(ch3.a)).m();
            ku3 ku3VarK = fo2.k(qp2.q(rd3VarM.j), z92Var);
            c88.a(new ct[]{ctVar, ctVar2}, z92Var, 0);
            b(hvVar, z2, rd3VarM, (cd3) ku3VarK.getValue(), vsVar2, z92Var, (i5 & 14) | ((i5 >> 3) & 112));
            if (hvVar.equals(av.a) || hvVar.equals(fv.a)) {
                s05 s05VarR = z92Var.r();
                if (s05VarR == null) {
                    return;
                }
                final byte b = 0;
                o82Var2 = new o82() { // from class: com.aibrowser.runtime.iu
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = b;
                        nm6 nm6Var = nm6.a;
                        int i7 = i2;
                        int i8 = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iZ = hw2.z(i8 | 1);
                                int iZ2 = hw2.z(i7);
                                t75.c(hvVar, nrVar, z, ytVar, o82Var, k82Var, p82Var, z72Var, z72Var2, z72Var3, z72Var4, z72Var5, (z92) obj, iZ, iZ2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iZ3 = hw2.z(i8 | 1);
                                int iZ4 = hw2.z(i7);
                                t75.c(hvVar, nrVar, z, ytVar, o82Var, k82Var, p82Var, z72Var, z72Var2, z72Var3, z72Var4, z72Var5, (z92) obj, iZ3, iZ4);
                                break;
                        }
                        return nm6Var;
                    }
                };
                s05Var = s05VarR;
            } else {
                d(hvVar, nrVar, z, ytVar, vsVar2, z92Var, i5 & 8190);
            }
            s05Var.d = o82Var2;
        }
        z92Var.Q();
        s05 s05VarR2 = z92Var.r();
        if (s05VarR2 != null) {
            final byte b2 = 1;
            o82Var2 = new o82() { // from class: com.aibrowser.runtime.iu
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b2;
                    nm6 nm6Var = nm6.a;
                    int i7 = i2;
                    int i8 = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iZ = hw2.z(i8 | 1);
                            int iZ2 = hw2.z(i7);
                            t75.c(hvVar, nrVar, z, ytVar, o82Var, k82Var, p82Var, z72Var, z72Var2, z72Var3, z72Var4, z72Var5, (z92) obj, iZ, iZ2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iZ3 = hw2.z(i8 | 1);
                            int iZ4 = hw2.z(i7);
                            t75.c(hvVar, nrVar, z, ytVar, o82Var, k82Var, p82Var, z72Var, z72Var2, z72Var3, z72Var4, z72Var5, (z92) obj, iZ3, iZ4);
                            break;
                    }
                    return nm6Var;
                }
            };
            s05Var = s05VarR2;
            s05Var.d = o82Var2;
        }
    }

    public static final void d(hv hvVar, nr nrVar, boolean z, yt ytVar, vs vsVar, z92 z92Var, int i) {
        int i2;
        z92Var.X(-412755484);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(hvVar) : z92Var.h(hvVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.d(nrVar == null ? -1 : nrVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.d(ytVar.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(vsVar) ? 16384 : 8192;
        }
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            q26.a(he.n0(qt5.c, "app_lock_surface"), null, 0L, 0L, 0.0f, 0.0f, ds3.e0(-1172439041, new au(hvVar, nrVar, z, ytVar, vsVar), z92Var), z92Var, 12582918, 126);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new bu(hvVar, nrVar, z, ytVar, vsVar, i, (byte) 0);
        }
    }

    public static final void e(rr rrVar, z92 z92Var, int i) {
        o oVar = (o) rrVar.p;
        z92Var.X(-1399590959);
        int i2 = i | (z92Var.f(rrVar) ? 4 : 2);
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            mb6.b(ao2.B(R.string.lock_corrupt, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z72 z72Var = (z72) oVar.l;
            zy1 zy1Var = qt5.a;
            y75.a(z72Var, he.n0(qt5.f(zy1Var, 48.0f, 2), "lock_reset"), false, null, null, null, null, null, bl7.a, z92Var, 805306416, 508);
            y75.l((z72) oVar.o, he.n0(qt5.f(zy1Var, 48.0f, 2), "lock_exit"), false, null, null, null, bl7.b, z92Var, 805306416, 508);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(rrVar, i, (byte) 8);
        }
    }

    public static final void f(vs vsVar, hv hvVar, z92 z92Var, int i) {
        int i2;
        byte b;
        hv hvVar2 = hvVar;
        z92Var.X(2092510581);
        if ((i & 6) == 0) {
            i2 = i | (z92Var.h(vsVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? z92Var.f(hvVar2) : z92Var.h(hvVar2) ? 32 : 16;
        }
        int i3 = i2;
        boolean z = true;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            mb6.b(ao2.B(R.string.lock_password_help, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            ct ctVar = vsVar.b;
            String strB = ao2.B(R.string.lock_confirmation, z92Var);
            boolean z2 = !vsVar.a();
            boolean zH = z92Var.h(vsVar);
            if ((i3 & 112) != 32) {
                if ((i3 & 64) != 0) {
                    hvVar2 = hvVar;
                    if (!z92Var.h(hvVar2)) {
                    }
                } else {
                    hvVar2 = hvVar;
                }
                z = false;
            } else {
                hvVar2 = hvVar;
            }
            boolean z3 = zH | z;
            Object objK = z92Var.K();
            if (z3 || objK == dx0.a) {
                b = 0;
                objK = new zt(vsVar, hvVar2, (byte) 0);
                z92Var.g0(objK);
            } else {
                b = 0;
            }
            c88.c(ctVar, strB, "lock_confirmation", z2, null, (z72) objK, z92Var, 384, 16);
        } else {
            b = 0;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new eu(b, i, vsVar, hvVar2);
        }
    }

    public static final void g(final nr nrVar, z92 z92Var, final int i) {
        int i2;
        long j;
        z92Var.X(1136324713);
        int i3 = (z92Var.d(nrVar == null ? -1 : nrVar.ordinal()) ? 4 : 2) | i;
        final byte b = 0;
        if (!z92Var.N(i3 & 1, (i3 & 3) != 2)) {
            z92Var.Q();
        } else {
            if (nrVar == null) {
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82(nrVar, i, b) { // from class: com.aibrowser.runtime.hu
                        public final /* synthetic */ byte k;
                        public final /* synthetic */ nr l;

                        {
                            this.k = b;
                        }

                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = this.k;
                            nm6 nm6Var = nm6.a;
                            nr nrVar2 = this.l;
                            z92 z92Var2 = (z92) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    t75.g(nrVar2, z92Var2, hw2.z(1));
                                    break;
                                default:
                                    t75.g(nrVar2, z92Var2, hw2.z(1));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    return;
                }
                return;
            }
            int iOrdinal = nrVar.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.lock_success;
            } else if (iOrdinal == 1) {
                i2 = R.string.lock_wrong;
            } else if (iOrdinal == 2) {
                i2 = R.string.lock_password_help;
            } else if (iOrdinal == 3) {
                i2 = R.string.lock_mismatch;
            } else if (iOrdinal == 4) {
                i2 = R.string.lock_wait;
            } else if (iOrdinal != 6) {
                i2 = iOrdinal != 7 ? R.string.settings_operation_failed : R.string.lock_busy;
            } else {
                i2 = R.string.app_lock_failed;
            }
            String strB = ao2.B(i2, z92Var);
            lq3 lq3VarN0 = he.n0(iq3.k, "lock_action_status");
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new w1((byte) 23);
                z92Var.g0(objK);
            }
            lq3 lq3VarA = jm5.a(lq3VarN0, false, (k82) objK);
            if (nrVar == nr.k) {
                z92Var.W(-681854144);
                j = ((us0) z92Var.j(ws0.a)).a;
                z92Var.p(false);
            } else {
                z92Var.W(-681791710);
                j = ((us0) z92Var.j(ws0.a)).w;
                z92Var.p(false);
            }
            mb6.b(strB, lq3VarA, j, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262136);
        }
        s05 s05VarR2 = z92Var.r();
        if (s05VarR2 != null) {
            final byte b2 = 1;
            s05VarR2.d = new o82(nrVar, i, b2) { // from class: com.aibrowser.runtime.hu
                public final /* synthetic */ byte k;
                public final /* synthetic */ nr l;

                {
                    this.k = b2;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.k;
                    nm6 nm6Var = nm6.a;
                    nr nrVar2 = this.l;
                    z92 z92Var2 = (z92) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            t75.g(nrVar2, z92Var2, hw2.z(1));
                            break;
                        default:
                            t75.g(nrVar2, z92Var2, hw2.z(1));
                            break;
                    }
                    return nm6Var;
                }
            };
        }
    }

    public static final void h(final hv hvVar, final nr nrVar, final boolean z, final vs vsVar, z92 z92Var, final int i) {
        boolean z2;
        wz7 wz7Var;
        int i2;
        wz7 wz7Var2;
        z92Var.X(1864904781);
        int i3 = (z92Var.f(hvVar) ? 4 : 2) | i | (z92Var.d(nrVar == null ? -1 : nrVar.ordinal()) ? 32 : 16) | (z92Var.g(z) ? 256 : 128);
        if ((i & 3072) == 0) {
            i3 |= z92Var.h(vsVar) ? 2048 : 1024;
        }
        byte b = 0;
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zO = qp2.o(hvVar, bv.a);
            mb6.b(ao2.B(zO ? R.string.lock_legacy : R.string.lock_password_fallback, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92 z92Var2 = z92Var;
            boolean z3 = hvVar instanceof yu;
            if (z3) {
                z92Var2.W(1976711219);
                long j = (((yu) hvVar).a + 999) / 1000;
                if (j > 2147483647L) {
                    j = 2147483647L;
                }
                int i4 = (int) j;
                z2 = z3;
                mb6.b(ao2.v(R.plurals.lock_cooldown, i4, new Object[]{Integer.valueOf(i4)}, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                z92Var2 = z92Var;
                z92Var2.p(false);
            } else {
                z2 = z3;
                z92Var2.W(1976897653);
                z92Var2.p(false);
            }
            ct ctVar = vsVar.a;
            String strB = ao2.B(R.string.lock_password, z92Var2);
            boolean z4 = (vsVar.a() || z2) ? false : true;
            o32 o32Var = vsVar.c;
            int i5 = i3 & 14;
            boolean zH = z92Var2.h(vsVar) | (i5 == 4);
            Object objK = z92Var2.K();
            wz7 wz7Var3 = dx0.a;
            if (zH || objK == wz7Var3) {
                objK = new zt(vsVar, hvVar, (byte) 1);
                z92Var2.g0(objK);
            }
            c88.c(ctVar, strB, "lock_password", z4, o32Var, (z72) objK, z92Var2, 384, 0);
            if (zO) {
                z92Var2.W(1172159603);
                f(vsVar, hvVar, z92Var2, ((i3 >> 9) & 14) | ((i3 << 3) & 112));
            } else {
                z92Var2.W(1977245845);
            }
            z92Var2.p(false);
            boolean z5 = (vsVar.a() || z2) ? false : true;
            zy1 zy1Var = qt5.a;
            lq3 lq3VarN0 = he.n0(qt5.f(zy1Var, 48.0f, 2), "lock_unlock");
            boolean zH2 = z92Var2.h(vsVar) | (i5 == 4);
            Object objK2 = z92Var2.K();
            if (zH2 || objK2 == wz7Var3) {
                objK2 = new zt(vsVar, hvVar, (byte) 2);
                z92Var2.g0(objK2);
            }
            int i6 = i3;
            y75.a((z72) objK2, lq3VarN0, z5, null, null, null, null, null, ds3.e0(-1830949827, new cu(b, zO), z92Var2), z92Var, 805306416, 504);
            z92 z92Var3 = z92Var;
            if ((hvVar instanceof dv) && ((dv) hvVar).a && z) {
                z92Var3.W(1977674327);
                boolean z6 = !vsVar.a();
                lq3 lq3VarN1 = he.n0(qt5.f(zy1Var, 48.0f, 2), "lock_quick");
                boolean zH3 = z92Var3.h(vsVar) | (i5 == 4) | ((i6 & 896) == 256);
                Object objK3 = z92Var3.K();
                if (zH3) {
                    wz7Var2 = wz7Var3;
                } else {
                    wz7Var2 = wz7Var3;
                    if (objK3 == wz7Var2) {
                    }
                    wz7Var = wz7Var2;
                    y75.i((z72) objK3, lq3VarN1, z6, null, null, null, null, bl7.c, z92Var, 805306416, 504);
                    z92Var3 = z92Var;
                    i2 = 0;
                    z92Var3.p(false);
                }
                objK3 = new et(vsVar, hvVar, z);
                z92Var3.g0(objK3);
                wz7Var = wz7Var2;
                y75.i((z72) objK3, lq3VarN1, z6, null, null, null, null, bl7.c, z92Var, 805306416, 504);
                z92Var3 = z92Var;
                i2 = 0;
                z92Var3.p(false);
            } else {
                wz7Var = wz7Var3;
                i2 = 0;
                z92Var3.W(1977955125);
                z92Var3.p(false);
            }
            nr nrVar2 = (nr) vsVar.h.getValue();
            if (nrVar2 == null) {
                nrVar2 = nrVar;
            }
            g(nrVar2, z92Var3, i2);
            boolean z7 = !vsVar.a();
            lq3 lq3VarN2 = he.n0(qt5.f(zy1Var, 48.0f, 2), "lock_reset");
            boolean zH4 = z92Var3.h(vsVar);
            Object objK4 = z92Var3.K();
            if (zH4 || objK4 == wz7Var) {
                objK4 = new s6(vsVar, (byte) 4);
                z92Var3.g0(objK4);
            }
            y75.l((z72) objK4, lq3VarN2, z7, null, null, null, bl7.d, z92Var, 805306416, 504);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.du
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t75.h(hvVar, nrVar, z, vsVar, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x020a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0234  */
    /* JADX WARN: Code duplicated, block: B:77:0x023b  */
    /* JADX WARN: Code duplicated, block: B:78:0x023d  */
    public static final void i(yt ytVar, final rr rrVar, z92 z92Var, int i) {
        int i2;
        yt ytVar2;
        yt ytVar3;
        final wt wtVar;
        int i3;
        final rr rrVar2;
        boolean z;
        boolean z2;
        Object objK;
        wz7 wz7Var;
        wz7 wz7Var2;
        boolean z3;
        boolean z4;
        Object objK2;
        boolean z5;
        z92Var.X(-49093629);
        if ((i & 6) == 0) {
            i2 = i | (z92Var.d(ytVar.ordinal()) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? z92Var.f(rrVar) : z92Var.h(rrVar) ? 32 : 16;
        }
        int i4 = i2;
        final byte b = 1;
        if (z92Var.N(i4 & 1, (i4 & 19) != 18)) {
            Object objK3 = z92Var.K();
            wz7 wz7Var3 = dx0.a;
            if (objK3 == wz7Var3) {
                objK3 = new wt();
                z92Var.g0(objK3);
            }
            wt wtVar2 = (wt) objK3;
            boolean zH = z92Var.h(wtVar2);
            Object objK4 = z92Var.K();
            if (zH || objK4 == wz7Var3) {
                objK4 = new fu(wtVar2, (byte) 0);
                z92Var.g0(objK4);
            }
            rl3.f(wtVar2, (k82) objK4, z92Var);
            boolean z6 = false;
            mb6.b(ao2.B(R.string.lock_reset_warning, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92 z92Var2 = z92Var;
            yt ytVar4 = yt.n;
            if (ytVar == ytVar4) {
                z92Var2.W(2035879711);
                ytVar3 = ytVar4;
                mb6.b(ao2.B(R.string.lock_reset_failed, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                z92Var2 = z92Var;
                z92Var2.p(false);
                wtVar = wtVar2;
            } else {
                ytVar3 = ytVar4;
                if (((Boolean) wtVar2.b.getValue()).booleanValue()) {
                    z92Var2.W(2036030991);
                    wtVar = wtVar2;
                    mb6.b(ao2.B(R.string.lock_reset_second, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                    boolean z7 = !((Boolean) wtVar.c.getValue()).booleanValue();
                    lq3 lq3VarN0 = he.n0(qt5.f(qt5.a, 48.0f, 2), "lock_reset_final");
                    boolean zH2 = z92Var.h(wtVar);
                    i3 = 32;
                    if ((i4 & 112) != 32) {
                        if ((i4 & 64) != 0) {
                            rrVar2 = rrVar;
                            if (z92Var.h(rrVar2)) {
                            }
                            z2 = zH2 | z;
                            objK = z92Var.K();
                            if (z2) {
                                wz7Var = wz7Var3;
                            } else {
                                wz7Var = wz7Var3;
                                if (objK == wz7Var) {
                                }
                                rrVar = rrVar;
                                wz7Var2 = wz7Var;
                                y75.a((z72) objK, lq3VarN0, z7, null, null, null, null, null, bl7.e, z92Var, 805306416, 504);
                                z92Var2 = z92Var;
                                z6 = false;
                                z92Var2.p(false);
                            }
                            final byte b2 = 0;
                            objK = new z72() { // from class: com.aibrowser.runtime.gu
                                @Override // com.aibrowser.runtime.z72
                                public final Object a() {
                                    byte b3 = b2;
                                    nm6 nm6Var = nm6.a;
                                    rr rrVar3 = rrVar2;
                                    wt wtVar3 = wtVar;
                                    switch (b3) {
                                        case 0:
                                            hi4 hi4Var = wtVar3.c;
                                            if (((Boolean) wtVar3.b.getValue()).booleanValue() && !((Boolean) hi4Var.getValue()).booleanValue()) {
                                                hi4Var.setValue(Boolean.TRUE);
                                                ((z72) ((o) rrVar3.p).n).a();
                                            }
                                            break;
                                        default:
                                            wtVar3.a.setValue("");
                                            hi4 hi4Var2 = wtVar3.b;
                                            Boolean bool = Boolean.FALSE;
                                            hi4Var2.setValue(bool);
                                            wtVar3.c.setValue(bool);
                                            ((z72) ((o) rrVar3.p).m).a();
                                            break;
                                    }
                                    return nm6Var;
                                }
                            };
                            z92Var.g0(objK);
                            rrVar = rrVar;
                            wz7Var2 = wz7Var;
                            y75.a((z72) objK, lq3VarN0, z7, null, null, null, null, null, bl7.e, z92Var, 805306416, 504);
                            z92Var2 = z92Var;
                            z6 = false;
                            z92Var2.p(false);
                        } else {
                            rrVar2 = rrVar;
                        }
                        z = false;
                        z2 = zH2 | z;
                        objK = z92Var.K();
                        if (z2) {
                            wz7Var = wz7Var3;
                            if (objK == wz7Var) {
                            }
                            rrVar = rrVar;
                            wz7Var2 = wz7Var;
                            y75.a((z72) objK, lq3VarN0, z7, null, null, null, null, null, bl7.e, z92Var, 805306416, 504);
                            z92Var2 = z92Var;
                            z6 = false;
                            z92Var2.p(false);
                        } else {
                            wz7Var = wz7Var3;
                        }
                        final byte b3 = 0;
                        objK = new z72() { // from class: com.aibrowser.runtime.gu
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b4 = b3;
                                nm6 nm6Var = nm6.a;
                                rr rrVar3 = rrVar2;
                                wt wtVar3 = wtVar;
                                switch (b4) {
                                    case 0:
                                        hi4 hi4Var = wtVar3.c;
                                        if (((Boolean) wtVar3.b.getValue()).booleanValue() && !((Boolean) hi4Var.getValue()).booleanValue()) {
                                            hi4Var.setValue(Boolean.TRUE);
                                            ((z72) ((o) rrVar3.p).n).a();
                                        }
                                        break;
                                    default:
                                        wtVar3.a.setValue("");
                                        hi4 hi4Var2 = wtVar3.b;
                                        Boolean bool = Boolean.FALSE;
                                        hi4Var2.setValue(bool);
                                        wtVar3.c.setValue(bool);
                                        ((z72) ((o) rrVar3.p).m).a();
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK);
                        rrVar = rrVar;
                        wz7Var2 = wz7Var;
                        y75.a((z72) objK, lq3VarN0, z7, null, null, null, null, null, bl7.e, z92Var, 805306416, 504);
                        z92Var2 = z92Var;
                        z6 = false;
                        z92Var2.p(false);
                    } else {
                        rrVar2 = rrVar;
                    }
                    z = true;
                    z2 = zH2 | z;
                    objK = z92Var.K();
                    if (z2) {
                        wz7Var = wz7Var3;
                        if (objK == wz7Var) {
                        }
                        rrVar = rrVar;
                        wz7Var2 = wz7Var;
                        y75.a((z72) objK, lq3VarN0, z7, null, null, null, null, null, bl7.e, z92Var, 805306416, 504);
                        z92Var2 = z92Var;
                        z6 = false;
                        z92Var2.p(false);
                    } else {
                        wz7Var = wz7Var3;
                    }
                    final byte b4 = 0;
                    objK = new z72() { // from class: com.aibrowser.runtime.gu
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b5 = b4;
                            nm6 nm6Var = nm6.a;
                            rr rrVar3 = rrVar2;
                            wt wtVar3 = wtVar;
                            switch (b5) {
                                case 0:
                                    hi4 hi4Var = wtVar3.c;
                                    if (((Boolean) wtVar3.b.getValue()).booleanValue() && !((Boolean) hi4Var.getValue()).booleanValue()) {
                                        hi4Var.setValue(Boolean.TRUE);
                                        ((z72) ((o) rrVar3.p).n).a();
                                    }
                                    break;
                                default:
                                    wtVar3.a.setValue("");
                                    hi4 hi4Var2 = wtVar3.b;
                                    Boolean bool = Boolean.FALSE;
                                    hi4Var2.setValue(bool);
                                    wtVar3.c.setValue(bool);
                                    ((z72) ((o) rrVar3.p).m).a();
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK);
                    rrVar = rrVar;
                    wz7Var2 = wz7Var;
                    y75.a((z72) objK, lq3VarN0, z7, null, null, null, null, null, bl7.e, z92Var, 805306416, 504);
                    z92Var2 = z92Var;
                    z6 = false;
                    z92Var2.p(false);
                } else {
                    z92Var2.W(2035967503);
                    j(wtVar2, z92Var2, 48);
                    z92Var2.p(false);
                    wtVar = wtVar2;
                }
                boolean zH3 = z92Var2.h(wtVar);
                if ((i4 & 112) != i3 || ((i4 & 64) != 0 && z92Var2.h(rrVar))) {
                    z3 = true;
                } else {
                    z3 = z6;
                }
                z4 = zH3 | z3;
                objK2 = z92Var2.K();
                if (z4 || objK2 == wz7Var2) {
                    objK2 = new z72() { // from class: com.aibrowser.runtime.gu
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b5 = b;
                            nm6 nm6Var = nm6.a;
                            rr rrVar3 = rrVar;
                            wt wtVar3 = wtVar;
                            switch (b5) {
                                case 0:
                                    hi4 hi4Var = wtVar3.c;
                                    if (((Boolean) wtVar3.b.getValue()).booleanValue() && !((Boolean) hi4Var.getValue()).booleanValue()) {
                                        hi4Var.setValue(Boolean.TRUE);
                                        ((z72) ((o) rrVar3.p).n).a();
                                    }
                                    break;
                                default:
                                    wtVar3.a.setValue("");
                                    hi4 hi4Var2 = wtVar3.b;
                                    Boolean bool = Boolean.FALSE;
                                    hi4Var2.setValue(bool);
                                    wtVar3.c.setValue(bool);
                                    ((z72) ((o) rrVar3.p).m).a();
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var2.g0(objK2);
                }
                z72 z72Var = (z72) objK2;
                lq3 lq3VarN1 = he.n0(qt5.f(qt5.a, 48.0f, 2), "lock_reset_cancel");
                if (((Boolean) wtVar.c.getValue()).booleanValue()) {
                    ytVar2 = ytVar;
                    if (ytVar2 == ytVar3) {
                        z5 = z6;
                    }
                    y75.l(z72Var, lq3VarN1, z5, null, null, null, bl7.f, z92Var2, 805306416, 504);
                } else {
                    ytVar2 = ytVar;
                }
                z5 = true;
                y75.l(z72Var, lq3VarN1, z5, null, null, null, bl7.f, z92Var2, 805306416, 504);
            }
            wz7Var2 = wz7Var3;
            i3 = 32;
            boolean zH4 = z92Var2.h(wtVar);
            if ((i4 & 112) != i3) {
                z3 = true;
            } else {
                z3 = true;
            }
            z4 = zH4 | z3;
            objK2 = z92Var2.K();
            if (z4) {
                objK2 = new z72() { // from class: com.aibrowser.runtime.gu
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b5 = b;
                        nm6 nm6Var = nm6.a;
                        rr rrVar3 = rrVar;
                        wt wtVar3 = wtVar;
                        switch (b5) {
                            case 0:
                                hi4 hi4Var = wtVar3.c;
                                if (((Boolean) wtVar3.b.getValue()).booleanValue() && !((Boolean) hi4Var.getValue()).booleanValue()) {
                                    hi4Var.setValue(Boolean.TRUE);
                                    ((z72) ((o) rrVar3.p).n).a();
                                }
                                break;
                            default:
                                wtVar3.a.setValue("");
                                hi4 hi4Var2 = wtVar3.b;
                                Boolean bool = Boolean.FALSE;
                                hi4Var2.setValue(bool);
                                wtVar3.c.setValue(bool);
                                ((z72) ((o) rrVar3.p).m).a();
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK2);
            } else {
                objK2 = new z72() { // from class: com.aibrowser.runtime.gu
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b5 = b;
                        nm6 nm6Var = nm6.a;
                        rr rrVar3 = rrVar;
                        wt wtVar3 = wtVar;
                        switch (b5) {
                            case 0:
                                hi4 hi4Var = wtVar3.c;
                                if (((Boolean) wtVar3.b.getValue()).booleanValue() && !((Boolean) hi4Var.getValue()).booleanValue()) {
                                    hi4Var.setValue(Boolean.TRUE);
                                    ((z72) ((o) rrVar3.p).n).a();
                                }
                                break;
                            default:
                                wtVar3.a.setValue("");
                                hi4 hi4Var2 = wtVar3.b;
                                Boolean bool = Boolean.FALSE;
                                hi4Var2.setValue(bool);
                                wtVar3.c.setValue(bool);
                                ((z72) ((o) rrVar3.p).m).a();
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK2);
            }
            z72 z72Var2 = (z72) objK2;
            lq3 lq3VarN2 = he.n0(qt5.f(qt5.a, 48.0f, 2), "lock_reset_cancel");
            if (((Boolean) wtVar.c.getValue()).booleanValue()) {
                ytVar2 = ytVar;
                if (ytVar2 == ytVar3) {
                    z5 = z6;
                }
                y75.l(z72Var2, lq3VarN2, z5, null, null, null, bl7.f, z92Var2, 805306416, 504);
            } else {
                ytVar2 = ytVar;
            }
            z5 = true;
            y75.l(z72Var2, lq3VarN2, z5, null, null, null, bl7.f, z92Var2, 805306416, 504);
        } else {
            ytVar2 = ytVar;
            rrVar = rrVar;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new eu((byte) 1, i, ytVar2, rrVar);
        }
    }

    public static final void j(wt wtVar, z92 z92Var, int i) {
        wt wtVar2;
        boolean z;
        int i2;
        hi4 hi4Var = wtVar.a;
        z92Var.X(1258750207);
        int i3 = i | (z92Var.f(wtVar) ? 4 : 2);
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            mb6.b(ao2.C(R.string.lock_reset_type, new Object[]{"RESET BROWSER"}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            String str = (String) hi4Var.getValue();
            zy1 zy1Var = qt5.a;
            lq3 lq3VarN0 = he.n0(qt5.f(zy1Var, 48.0f, 2), "lock_reset_phrase");
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z2 || objK == wz7Var) {
                z = true;
                objK = new fu(wtVar, (byte) 1);
                z92Var.g0(objK);
            } else {
                z = true;
            }
            boolean z3 = z;
            ao2.d(str, (k82) objK, lq3VarN0, false, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, z92Var, 384, 12582912, 8257528);
            boolean z4 = i4 != 4 ? false : z3;
            Object objK2 = z92Var.K();
            if (z4 || objK2 == wz7Var) {
                i2 = 2;
                n8 n8Var = new n8(0, wtVar, wt.class, "next", "next()V", 0, (byte) 7);
                wtVar2 = wtVar;
                z92Var.g0(n8Var);
                objK2 = n8Var;
            } else {
                i2 = 2;
                wtVar2 = wtVar;
            }
            y75.a((z72) ((zy2) objK2), he.n0(qt5.f(zy1Var, 48.0f, i2), "lock_reset_next"), (((Boolean) wtVar2.b.getValue()).booleanValue() || ((Boolean) wtVar2.c.getValue()).booleanValue() || !qp2.o((String) hi4Var.getValue(), "RESET BROWSER")) ? false : z3, null, null, null, null, null, bl7.g, z92Var, 805306416, 504);
        } else {
            i = i;
            wtVar2 = wtVar;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(wtVar2, i, (byte) 9);
        }
    }

    public static za4 k(r42 r42Var) {
        boolean zEquals = r42Var.d.equals("FontSpecific");
        za4 za4Var = new za4();
        String str = r42Var.a;
        ci0 ci0VarF0 = str != null ? ci0.f0(str) : null;
        ci0 ci0Var = ci0.U1;
        vh0 vh0Var = za4Var.k;
        vh0Var.z0(ci0Var, ci0VarF0);
        String str2 = r42Var.b;
        vh0Var.z0(ci0.P1, str2 != null ? new li0(str2) : null);
        za4Var.i(32, !zEquals);
        za4Var.i(4, zEquals);
        vh0Var.z0(ci0.N1, new vc4(r42Var.c).k);
        vh0Var.x0(ci0.A2, r42Var.k);
        vh0Var.x0(ci0.F, r42Var.h);
        vh0Var.x0(ci0.e1, r42Var.i);
        float f = r42Var.f;
        vh0Var.x0(ci0.o0, f);
        za4Var.l = f;
        vh0Var.x0(ci0.q5, r42Var.g);
        vh0Var.x0(ci0.M, r42Var.a());
        String str3 = r42Var.e;
        vh0Var.z0(ci0.v0, str3 != null ? new li0(str3) : null);
        vh0Var.x0(ci0.H4, 0.0f);
        return za4Var;
    }
}
