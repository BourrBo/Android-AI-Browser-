package com.aibrowser.runtime;

import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qy3 implements yx1 {
    public final String a;
    public final a74 b;
    public final o36 c;
    public final o36 d;
    public final o36 e;
    public final kl2 f;
    public final o36 g;

    public qy3(String str, a74 a74Var, o36 o36Var, o36 o36Var2, o36 o36Var3, kl2 kl2Var, o36 o36Var4) {
        this.a = str;
        this.b = a74Var;
        this.c = o36Var;
        this.d = o36Var2;
        this.e = o36Var3;
        this.f = kl2Var;
        this.g = o36Var4;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public static String d(String str, String str2) {
        String mimeTypeFromExtension;
        if (str2 == null || q06.c0(str2, "text/plain", false)) {
            if (j06.o0(str)) {
                mimeTypeFromExtension = null;
            } else {
                String strH0 = j06.H0(j06.H0(str, '#'), '?');
                String strE0 = j06.E0('.', j06.E0('/', strH0, strH0), "");
                if (j06.o0(strE0)) {
                    mimeTypeFromExtension = null;
                } else {
                    String lowerCase = strE0.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    mimeTypeFromExtension = (String) xo3.a.get(lowerCase);
                    if (mimeTypeFromExtension == null) {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                    }
                }
            }
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        if (str2 != null) {
            return j06.G0(str2, ';');
        }
        return null;
    }

    public static void f(uy3 uy3Var) {
        int i = uy3Var.a;
        if ((200 > i || i >= 300) && i != 304) {
            throw new lu0(ps4.h(i, "HTTP "));
        }
    }

    @Override // com.aibrowser.runtime.yx1
    public final Object a(ss1 ss1Var) {
        gm6 gm6Var = (gm6) this.g.getValue();
        String str = this.b.e;
        gm6Var.getClass();
        return b(ss1Var);
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170 A[Catch: Exception -> 0x0043, TryCatch #2 {Exception -> 0x0043, blocks: (B:15:0x003e, B:87:0x01b3, B:22:0x0052, B:82:0x0191, B:84:0x0195, B:58:0x011b, B:60:0x0121, B:66:0x014c, B:68:0x0152, B:71:0x0161, B:72:0x0166, B:74:0x0169, B:79:0x0175, B:78:0x0170, B:41:0x00a7, B:43:0x00ae, B:45:0x00bc, B:52:0x00ec, B:54:0x00f8, B:48:0x00d0, B:50:0x00da, B:63:0x0142, B:64:0x0149), top: B:99:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0190  */
    /* JADX WARN: Code duplicated, block: B:82:0x0191 A[Catch: Exception -> 0x0043, PHI: r0 r1
  0x0191: PHI (r0v31 java.lang.Object) = (r0v22 java.lang.Object), (r0v1 java.lang.Object) binds: [B:80:0x018e, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0191: PHI (r1v10 com.aibrowser.runtime.m15) = (r1v8 com.aibrowser.runtime.m15), (r1v16 com.aibrowser.runtime.m15) binds: [B:80:0x018e, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x0043, blocks: (B:15:0x003e, B:87:0x01b3, B:22:0x0052, B:82:0x0191, B:84:0x0195, B:58:0x011b, B:60:0x0121, B:66:0x014c, B:68:0x0152, B:71:0x0161, B:72:0x0166, B:74:0x0169, B:79:0x0175, B:78:0x0170, B:41:0x00a7, B:43:0x00ae, B:45:0x00bc, B:52:0x00ec, B:54:0x00f8, B:48:0x00d0, B:50:0x00da, B:63:0x0142, B:64:0x0149), top: B:99:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0195 A[Catch: Exception -> 0x0043, TryCatch #2 {Exception -> 0x0043, blocks: (B:15:0x003e, B:87:0x01b3, B:22:0x0052, B:82:0x0191, B:84:0x0195, B:58:0x011b, B:60:0x0121, B:66:0x014c, B:68:0x0152, B:71:0x0161, B:72:0x0166, B:74:0x0169, B:79:0x0175, B:78:0x0170, B:41:0x00a7, B:43:0x00ae, B:45:0x00bc, B:52:0x00ec, B:54:0x00f8, B:48:0x00d0, B:50:0x00da, B:63:0x0142, B:64:0x0149), top: B:99:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01b0, code lost:
    
        if (r0 == r12) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(com.aibrowser.runtime.g11 r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qy3.b(com.aibrowser.runtime.g11):java.lang.Object");
    }

    public final ty1 c() {
        ty1 ty1Var;
        vz4 vz4Var = (vz4) this.d.getValue();
        return (vz4Var == null || (ty1Var = vz4Var.a) == null) ? this.b.f : ty1Var;
    }

    public final ty3 e() {
        k3 k3Var = zi2.b;
        a74 a74Var = this.b;
        sy3 sy3Var = (sy3) ji8.b(a74Var, k3Var);
        sy3Var.getClass();
        ry3 ry3Var = new ry3(sy3Var);
        aj0 aj0Var = a74Var.h;
        boolean z = aj0Var.k;
        boolean z2 = a74Var.i.k && ((cz0) this.f.k).a();
        if (!z2 && z) {
            ry3Var.a("only-if-cached, max-stale=2147483647");
        } else if (!z2 || z) {
            if (!z2 && !z) {
                ry3Var.a("no-cache, only-if-cached");
            }
        } else if (aj0Var.l) {
            ry3Var.a("no-cache");
        } else {
            ry3Var.a("no-cache, no-store");
        }
        String str = (String) ji8.b(a74Var, zi2.a);
        sy3 sy3Var2 = new sy3(il3.Y(ry3Var.a));
        if (ji8.b(a74Var, zi2.c) == null) {
            return new ty3(this.a, str, sy3Var2, a74Var.j);
        }
        zu3.c();
        return null;
    }

    public final jy1 g(uz4 uz4Var) {
        hi1 hi1Var = uz4Var.k;
        if (hi1Var.l) {
            lw.r("snapshot is closed");
            return null;
        }
        pj4 pj4Var = (pj4) hi1Var.k.c.get(1);
        ty1 ty1VarC = c();
        String str = this.b.e;
        if (str == null) {
            str = this.a;
        }
        return fl8.a(pj4Var, ty1VarC, str, uz4Var, 16);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(vw5 vw5Var, h11 h11Var) {
        oy3 oy3Var;
        id0 id0Var;
        if (h11Var instanceof oy3) {
            oy3Var = (oy3) h11Var;
            int i = oy3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                oy3Var.n = i - Integer.MIN_VALUE;
            } else {
                oy3Var = new oy3(this, h11Var);
            }
        } else {
            oy3Var = new oy3(this, h11Var);
        }
        Object obj = oy3Var.l;
        int i2 = oy3Var.n;
        if (i2 == 0) {
            et2.M(obj);
            id0 id0Var2 = new id0();
            oy3Var.k = id0Var2;
            oy3Var.n = 1;
            vw5Var.k.z(id0Var2);
            nm6 nm6Var = nm6.a;
            e31 e31Var = e31.k;
            if (nm6Var == e31Var) {
                return e31Var;
            }
            id0Var = id0Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            id0Var = oy3Var.k;
            et2.M(obj);
        }
        return new sw5(id0Var, c(), null);
    }

    public final uy3 i(uz4 uz4Var) throws Throwable {
        Throwable th;
        uy3 uy3VarB;
        try {
            ty1 ty1VarC = c();
            hi1 hi1Var = uz4Var.k;
            if (hi1Var.l) {
                throw new IllegalStateException("snapshot is closed");
            }
            oz4 oz4VarB = ms8.b(ty1VarC.L((pj4) hi1Var.k.c.get(0)));
            try {
                uy3VarB = za8.b(oz4VarB);
                try {
                    oz4VarB.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    oz4VarB.close();
                } catch (Throwable th4) {
                    oh8.a(th3, th4);
                }
                th = th3;
                uy3VarB = null;
            }
            if (th == null) {
                return uy3VarB;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x018c A[Catch: Exception -> 0x0037, TryCatch #7 {Exception -> 0x0037, blocks: (B:14:0x0032, B:103:0x015b, B:117:0x0171, B:118:0x017b, B:120:0x0189, B:122:0x018c, B:125:0x0193, B:126:0x0194, B:119:0x017c), top: B:159:0x0032, inners: #15 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:169:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x01af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00de  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object j(uz4 uz4Var, uy3 uy3Var, ty3 ty3Var, uy3 uy3Var2, h11 h11Var) throws Exception {
        py3 py3Var;
        uz4 uz4Var2;
        Object obj;
        uy3 uy3Var3;
        fr2 fr2Var;
        uy3 uy3Var4;
        fr2 fr2Var2;
        uy3 uy3Var5;
        Exception exc;
        Throwable th;
        Throwable th2;
        ld1 ld1VarB;
        vw5 vw5Var;
        vw5 vw5Var2;
        ld1 ld1Var;
        mi1 mi1Var;
        hi1 hi1VarD;
        if (h11Var instanceof py3) {
            py3Var = (py3) h11Var;
            int i = py3Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                py3Var.q = i - Integer.MIN_VALUE;
            } else {
                py3Var = new py3(this, h11Var);
            }
        } else {
            py3Var = new py3(this, h11Var);
        }
        py3 py3Var2 = py3Var;
        Object obj2 = py3Var2.o;
        e31 e31Var = e31.k;
        int i2 = py3Var2.q;
        if (i2 == 0) {
            et2.M(obj2);
            if (this.b.h.l) {
                dj0 dj0Var = (dj0) this.e.getValue();
                a74 a74Var = this.b;
                py3Var2.k = uz4Var;
                py3Var2.l = uy3Var2;
                py3Var2.q = 1;
                Object objA = dj0Var.a(uy3Var, ty3Var, uy3Var2, a74Var, py3Var2);
                if (objA != e31Var) {
                    uz4Var2 = uz4Var;
                    obj = objA;
                    uy3Var3 = uy3Var2;
                }
                return e31Var;
            }
            if (uz4Var != null) {
                try {
                    ps4.v(uz4Var);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr2Var2 = py3Var2.n;
            uy3Var4 = py3Var2.m;
            uy3Var5 = py3Var2.l;
            try {
                et2.M(obj2);
                ld1Var = (ld1) fr2Var2.l;
                mi1Var = (mi1) ld1Var.e;
                synchronized (mi1Var.r) {
                    ld1Var.f(true);
                    hi1VarD = mi1Var.d(((fi1) ld1Var.c).a);
                }
                if (hi1VarD != null) {
                    return new uz4(hi1VarD);
                }
                return null;
            } catch (Exception e2) {
                e = e2;
                try {
                    ((ld1) fr2Var2.l).f(false);
                } catch (Exception unused2) {
                }
                vw5Var = uy3Var5.e;
                if (vw5Var != null) {
                    try {
                        ps4.v(vw5Var);
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused3) {
                    }
                }
                vw5Var2 = uy3Var4.e;
                if (vw5Var2 != null) {
                    throw e;
                }
                try {
                    ps4.v(vw5Var2);
                    throw e;
                } catch (RuntimeException e4) {
                    throw e4;
                } catch (Exception unused4) {
                    throw e;
                }
            }
        }
        uy3 uy3Var6 = py3Var2.l;
        uz4 uz4Var3 = py3Var2.k;
        et2.M(obj2);
        uy3Var3 = uy3Var6;
        uz4Var2 = uz4Var3;
        obj = obj2;
        uy3 uy3Var7 = ((cj0) obj).a;
        if (uy3Var7 != null) {
            byte b = 16;
            if (uz4Var2 != null) {
                hi1 hi1Var = uz4Var2.k;
                mi1 mi1Var2 = hi1Var.m;
                synchronized (mi1Var2.r) {
                    hi1Var.close();
                    ld1VarB = mi1Var2.b(hi1Var.k.a);
                }
                if (ld1VarB != null) {
                    fr2Var = new fr2(ld1VarB, b);
                } else {
                    fr2Var = null;
                }
            } else {
                vz4 vz4Var = (vz4) this.d.getValue();
                if (vz4Var == null) {
                    fr2Var = null;
                } else {
                    String str = this.b.e;
                    if (str == null) {
                        str = this.a;
                    }
                    mi1 mi1Var3 = vz4Var.b;
                    xf0 xf0Var = xf0.n;
                    ld1 ld1VarB2 = mi1Var3.b(pc2.h(str).c("SHA-256").e());
                    if (ld1VarB2 != null) {
                        fr2Var = new fr2(ld1VarB2, b);
                    } else {
                        fr2Var = null;
                    }
                }
            }
            if (fr2Var != null) {
                try {
                    try {
                        try {
                            nz4 nz4VarA = ms8.a(c().J(((ld1) fr2Var.l).h(0), false));
                            try {
                                za8.c(uy3Var7, nz4VarA);
                                try {
                                    nz4VarA.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                try {
                                    nz4VarA.close();
                                } catch (Throwable th5) {
                                    oh8.a(th4, th5);
                                }
                                th = th4;
                            }
                            if (th != null) {
                                throw th;
                            }
                            vw5 vw5Var3 = uy3Var7.e;
                            if (vw5Var3 != null) {
                                ty1 ty1VarC = c();
                                try {
                                    pj4 pj4VarH = ((ld1) fr2Var.l).h(1);
                                    py3Var2.k = null;
                                    py3Var2.l = uy3Var3;
                                    py3Var2.m = uy3Var7;
                                    py3Var2.n = fr2Var;
                                    py3Var2.q = 2;
                                    wd0 wd0Var = vw5Var3.k;
                                    try {
                                        nz4 nz4VarA2 = ms8.a(ty1VarC.J(pj4VarH, false));
                                        try {
                                            new Long(wd0Var.z(nz4VarA2));
                                            try {
                                                nz4VarA2.close();
                                                th2 = null;
                                            } catch (Throwable th6) {
                                                th2 = th6;
                                            }
                                        } catch (Throwable th7) {
                                            try {
                                                nz4VarA2.close();
                                            } catch (Throwable th8) {
                                                oh8.a(th7, th8);
                                            }
                                            th2 = th7;
                                        }
                                        if (th2 != null) {
                                            throw th2;
                                        }
                                        nm6 nm6Var = nm6.a;
                                        if (nm6Var != e31Var) {
                                            uy3Var4 = uy3Var7;
                                            uy3Var5 = uy3Var3;
                                            obj2 = nm6Var;
                                            fr2Var2 = fr2Var;
                                        }
                                        return e31Var;
                                    } catch (Exception e5) {
                                        exc = e5;
                                        e = exc;
                                        uy3Var4 = uy3Var7;
                                        fr2Var2 = fr2Var;
                                        uy3Var5 = uy3Var3;
                                        ((ld1) fr2Var2.l).f(false);
                                        vw5Var = uy3Var5.e;
                                        if (vw5Var != null) {
                                            ps4.v(vw5Var);
                                        }
                                        vw5Var2 = uy3Var4.e;
                                        if (vw5Var2 != null) {
                                            throw e;
                                        }
                                        ps4.v(vw5Var2);
                                        throw e;
                                    }
                                } catch (Exception e6) {
                                    exc = e6;
                                }
                            } else {
                                uy3Var4 = uy3Var7;
                                fr2Var2 = fr2Var;
                                uy3Var5 = uy3Var3;
                            }
                            ld1Var = (ld1) fr2Var2.l;
                            mi1Var = (mi1) ld1Var.e;
                            synchronized (mi1Var.r) {
                                ld1Var.f(true);
                                hi1VarD = mi1Var.d(((fi1) ld1Var.c).a);
                                if (hi1VarD != null) {
                                    return new uz4(hi1VarD);
                                }
                                return null;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            uy3Var4 = uy3Var7;
                            fr2Var2 = fr2Var;
                            uy3Var5 = uy3Var3;
                            ((ld1) fr2Var2.l).f(false);
                            vw5Var = uy3Var5.e;
                            if (vw5Var != null) {
                                ps4.v(vw5Var);
                            }
                            vw5Var2 = uy3Var4.e;
                            if (vw5Var2 != null) {
                                throw e;
                            }
                            ps4.v(vw5Var2);
                            throw e;
                        }
                    } catch (Exception e8) {
                        exc = e8;
                    }
                } catch (Exception e9) {
                    e = e9;
                    uy3Var4 = uy3Var7;
                    fr2Var2 = fr2Var;
                    uy3Var5 = uy3Var3;
                    ((ld1) fr2Var2.l).f(false);
                    vw5Var = uy3Var5.e;
                    if (vw5Var != null) {
                        ps4.v(vw5Var);
                    }
                    vw5Var2 = uy3Var4.e;
                    if (vw5Var2 != null) {
                        throw e;
                    }
                    ps4.v(vw5Var2);
                    throw e;
                }
            }
        }
        return null;
    }
}
