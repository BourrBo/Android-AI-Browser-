package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vp8 {
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x0159  */
    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:77:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x0202  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void a(final mv0 mv0Var, lq3 lq3Var, o82 o82Var, o82 o82Var2, o82 o82Var3, hf3 hf3Var, z92 z92Var, final int i, final int i2) {
        final lq3 lq3Var2;
        int i3;
        final o82 o82Var4;
        int i4;
        o82 o82Var5;
        int i5;
        int i6;
        o82 o82Var6;
        int i7;
        int i8;
        byte b;
        byte b2;
        boolean z;
        final hf3 hf3Var2;
        final o82 o82Var7;
        final o82 o82Var8;
        s05 s05VarR;
        int i9;
        iq3 iq3Var;
        us0 us0Var;
        hf3 hf3Var3;
        o82 o82Var9;
        o82 o82Var10;
        o82 o82Var11;
        byte b3;
        mv0 mv0Var2;
        mv0 mv0Var3;
        mv0 mv0Var4;
        Object objK;
        z92Var.X(487133126);
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 = i | 48;
            lq3Var2 = lq3Var;
        } else {
            lq3Var2 = lq3Var;
            i3 = (z92Var.f(lq3Var2) ? 32 : 16) | i;
        }
        int i11 = i3 | 384;
        int i12 = i2 & 8;
        if (i12 == 0) {
            if ((i & 3072) == 0) {
                o82Var4 = o82Var;
                i11 |= z92Var.h(o82Var4) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    o82Var5 = o82Var2;
                    if (z92Var.h(o82Var5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i11 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        o82Var6 = o82Var3;
                        if (z92Var.h(o82Var6)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i11 |= i7;
                    }
                    i8 = i11 | 113770496;
                    b = 0;
                    b2 = 1;
                    if ((38347923 & i8) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z92Var.N(i8 & 1, z)) {
                        z92Var.S();
                        i9 = i & 1;
                        iq3Var = iq3.k;
                        if (i9 != 0 || z92Var.x()) {
                            if (i10 != 0) {
                                lq3Var2 = iq3Var;
                            }
                            if (i12 != 0) {
                                o82Var4 = null;
                            }
                            if (i4 != 0) {
                                o82Var5 = null;
                            }
                            if (i6 != 0) {
                                o82Var6 = null;
                            }
                            us0Var = (us0) z92Var.j(ws0.a);
                            hf3Var3 = us0Var.h0;
                            if (hf3Var3 == null) {
                                hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                                us0Var.h0 = hf3Var3;
                            }
                        } else {
                            z92Var.Q();
                            hf3Var3 = hf3Var;
                        }
                        lq3 lq3Var3 = lq3Var2;
                        o82Var9 = o82Var4;
                        o82Var10 = o82Var5;
                        o82Var11 = o82Var6;
                        z92Var.q();
                        b3 = 2;
                        mv0 mv0VarE0 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
                        if (o82Var9 == null) {
                            z92Var.W(-510713870);
                            z92Var.p(false);
                            mv0Var2 = null;
                        } else {
                            z92Var.W(-510713869);
                            mv0 mv0VarE1 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                            z92Var.p(false);
                            mv0Var2 = mv0VarE1;
                        }
                        z92Var.W(-510395686);
                        z92Var.p(false);
                        if (o82Var10 == null) {
                            z92Var.W(-510083888);
                            z92Var.p(false);
                            mv0Var3 = null;
                        } else {
                            z92Var.W(-510083887);
                            mv0 mv0VarE2 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                            z92Var.p(false);
                            mv0Var3 = mv0VarE2;
                        }
                        if (o82Var11 == null) {
                            z92Var.W(-509666659);
                            z92Var.p(false);
                            mv0Var4 = null;
                        } else {
                            z92Var.W(-509666658);
                            mv0 mv0VarE3 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                            z92Var.p(false);
                            mv0Var4 = mv0VarE3;
                        }
                        objK = z92Var.K();
                        if (objK == dx0.a) {
                            objK = new hn2((byte) 16);
                            z92Var.g0(objK);
                        }
                        hf3 hf3Var4 = hf3Var3;
                        q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var3), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var4.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE0, null, mv0Var2), z92Var), z92Var, 12804096, 64);
                        lq3Var2 = lq3Var3;
                        hf3Var2 = hf3Var4;
                        o82Var8 = o82Var11;
                        o82Var4 = o82Var9;
                        o82Var7 = o82Var10;
                    } else {
                        z92Var.Q();
                        hf3Var2 = hf3Var;
                        o82Var7 = o82Var5;
                        o82Var8 = o82Var6;
                    }
                    s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                            @Override // com.aibrowser.runtime.o82
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                                return nm6.a;
                            }
                        };
                    }
                }
                i11 |= 196608;
                o82Var6 = o82Var3;
                i8 = i11 | 113770496;
                b = 0;
                b2 = 1;
                if ((38347923 & i8) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (z92Var.N(i8 & 1, z)) {
                    z92Var.S();
                    i9 = i & 1;
                    iq3Var = iq3.k;
                    if (i9 != 0) {
                        if (i10 != 0) {
                            lq3Var2 = iq3Var;
                        }
                        if (i12 != 0) {
                            o82Var4 = null;
                        }
                        if (i4 != 0) {
                            o82Var5 = null;
                        }
                        if (i6 != 0) {
                            o82Var6 = null;
                        }
                        us0Var = (us0) z92Var.j(ws0.a);
                        hf3Var3 = us0Var.h0;
                        if (hf3Var3 == null) {
                            hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                            us0Var.h0 = hf3Var3;
                        }
                    } else {
                        if (i10 != 0) {
                            lq3Var2 = iq3Var;
                        }
                        if (i12 != 0) {
                            o82Var4 = null;
                        }
                        if (i4 != 0) {
                            o82Var5 = null;
                        }
                        if (i6 != 0) {
                            o82Var6 = null;
                        }
                        us0Var = (us0) z92Var.j(ws0.a);
                        hf3Var3 = us0Var.h0;
                        if (hf3Var3 == null) {
                            hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                            us0Var.h0 = hf3Var3;
                        }
                    }
                    lq3 lq3Var4 = lq3Var2;
                    o82Var9 = o82Var4;
                    o82Var10 = o82Var5;
                    o82Var11 = o82Var6;
                    z92Var.q();
                    b3 = 2;
                    mv0 mv0VarE4 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
                    if (o82Var9 == null) {
                        z92Var.W(-510713870);
                        z92Var.p(false);
                        mv0Var2 = null;
                    } else {
                        z92Var.W(-510713869);
                        mv0 mv0VarE5 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                        z92Var.p(false);
                        mv0Var2 = mv0VarE5;
                    }
                    z92Var.W(-510395686);
                    z92Var.p(false);
                    if (o82Var10 == null) {
                        z92Var.W(-510083888);
                        z92Var.p(false);
                        mv0Var3 = null;
                    } else {
                        z92Var.W(-510083887);
                        mv0 mv0VarE6 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                        z92Var.p(false);
                        mv0Var3 = mv0VarE6;
                    }
                    if (o82Var11 == null) {
                        z92Var.W(-509666659);
                        z92Var.p(false);
                        mv0Var4 = null;
                    } else {
                        z92Var.W(-509666658);
                        mv0 mv0VarE7 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                        z92Var.p(false);
                        mv0Var4 = mv0VarE7;
                    }
                    objK = z92Var.K();
                    if (objK == dx0.a) {
                        objK = new hn2((byte) 16);
                        z92Var.g0(objK);
                    }
                    hf3 hf3Var5 = hf3Var3;
                    q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var4), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var5.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE4, null, mv0Var2), z92Var), z92Var, 12804096, 64);
                    lq3Var2 = lq3Var4;
                    hf3Var2 = hf3Var5;
                    o82Var8 = o82Var11;
                    o82Var4 = o82Var9;
                    o82Var7 = o82Var10;
                } else {
                    z92Var.Q();
                    hf3Var2 = hf3Var;
                    o82Var7 = o82Var5;
                    o82Var8 = o82Var6;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i11 |= 24576;
            o82Var5 = o82Var2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    o82Var6 = o82Var3;
                    if (z92Var.h(o82Var6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i11 |= i7;
                }
                i8 = i11 | 113770496;
                b = 0;
                b2 = 1;
                if ((38347923 & i8) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (z92Var.N(i8 & 1, z)) {
                    z92Var.S();
                    i9 = i & 1;
                    iq3Var = iq3.k;
                    if (i9 != 0) {
                        if (i10 != 0) {
                            lq3Var2 = iq3Var;
                        }
                        if (i12 != 0) {
                            o82Var4 = null;
                        }
                        if (i4 != 0) {
                            o82Var5 = null;
                        }
                        if (i6 != 0) {
                            o82Var6 = null;
                        }
                        us0Var = (us0) z92Var.j(ws0.a);
                        hf3Var3 = us0Var.h0;
                        if (hf3Var3 == null) {
                            hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                            us0Var.h0 = hf3Var3;
                        }
                    } else {
                        if (i10 != 0) {
                            lq3Var2 = iq3Var;
                        }
                        if (i12 != 0) {
                            o82Var4 = null;
                        }
                        if (i4 != 0) {
                            o82Var5 = null;
                        }
                        if (i6 != 0) {
                            o82Var6 = null;
                        }
                        us0Var = (us0) z92Var.j(ws0.a);
                        hf3Var3 = us0Var.h0;
                        if (hf3Var3 == null) {
                            hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                            us0Var.h0 = hf3Var3;
                        }
                    }
                    lq3 lq3Var5 = lq3Var2;
                    o82Var9 = o82Var4;
                    o82Var10 = o82Var5;
                    o82Var11 = o82Var6;
                    z92Var.q();
                    b3 = 2;
                    mv0 mv0VarE8 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
                    if (o82Var9 == null) {
                        z92Var.W(-510713870);
                        z92Var.p(false);
                        mv0Var2 = null;
                    } else {
                        z92Var.W(-510713869);
                        mv0 mv0VarE9 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                        z92Var.p(false);
                        mv0Var2 = mv0VarE9;
                    }
                    z92Var.W(-510395686);
                    z92Var.p(false);
                    if (o82Var10 == null) {
                        z92Var.W(-510083888);
                        z92Var.p(false);
                        mv0Var3 = null;
                    } else {
                        z92Var.W(-510083887);
                        mv0 mv0VarE10 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                        z92Var.p(false);
                        mv0Var3 = mv0VarE10;
                    }
                    if (o82Var11 == null) {
                        z92Var.W(-509666659);
                        z92Var.p(false);
                        mv0Var4 = null;
                    } else {
                        z92Var.W(-509666658);
                        mv0 mv0VarE11 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                        z92Var.p(false);
                        mv0Var4 = mv0VarE11;
                    }
                    objK = z92Var.K();
                    if (objK == dx0.a) {
                        objK = new hn2((byte) 16);
                        z92Var.g0(objK);
                    }
                    hf3 hf3Var6 = hf3Var3;
                    q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var5), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var6.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE8, null, mv0Var2), z92Var), z92Var, 12804096, 64);
                    lq3Var2 = lq3Var5;
                    hf3Var2 = hf3Var6;
                    o82Var8 = o82Var11;
                    o82Var4 = o82Var9;
                    o82Var7 = o82Var10;
                } else {
                    z92Var.Q();
                    hf3Var2 = hf3Var;
                    o82Var7 = o82Var5;
                    o82Var8 = o82Var6;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i11 |= 196608;
            o82Var6 = o82Var3;
            i8 = i11 | 113770496;
            b = 0;
            b2 = 1;
            if ((38347923 & i8) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (z92Var.N(i8 & 1, z)) {
                z92Var.S();
                i9 = i & 1;
                iq3Var = iq3.k;
                if (i9 != 0) {
                    if (i10 != 0) {
                        lq3Var2 = iq3Var;
                    }
                    if (i12 != 0) {
                        o82Var4 = null;
                    }
                    if (i4 != 0) {
                        o82Var5 = null;
                    }
                    if (i6 != 0) {
                        o82Var6 = null;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    hf3Var3 = us0Var.h0;
                    if (hf3Var3 == null) {
                        hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                        us0Var.h0 = hf3Var3;
                    }
                } else {
                    if (i10 != 0) {
                        lq3Var2 = iq3Var;
                    }
                    if (i12 != 0) {
                        o82Var4 = null;
                    }
                    if (i4 != 0) {
                        o82Var5 = null;
                    }
                    if (i6 != 0) {
                        o82Var6 = null;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    hf3Var3 = us0Var.h0;
                    if (hf3Var3 == null) {
                        hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                        us0Var.h0 = hf3Var3;
                    }
                }
                lq3 lq3Var6 = lq3Var2;
                o82Var9 = o82Var4;
                o82Var10 = o82Var5;
                o82Var11 = o82Var6;
                z92Var.q();
                b3 = 2;
                mv0 mv0VarE12 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
                if (o82Var9 == null) {
                    z92Var.W(-510713870);
                    z92Var.p(false);
                    mv0Var2 = null;
                } else {
                    z92Var.W(-510713869);
                    mv0 mv0VarE13 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                    z92Var.p(false);
                    mv0Var2 = mv0VarE13;
                }
                z92Var.W(-510395686);
                z92Var.p(false);
                if (o82Var10 == null) {
                    z92Var.W(-510083888);
                    z92Var.p(false);
                    mv0Var3 = null;
                } else {
                    z92Var.W(-510083887);
                    mv0 mv0VarE14 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                    z92Var.p(false);
                    mv0Var3 = mv0VarE14;
                }
                if (o82Var11 == null) {
                    z92Var.W(-509666659);
                    z92Var.p(false);
                    mv0Var4 = null;
                } else {
                    z92Var.W(-509666658);
                    mv0 mv0VarE15 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                    z92Var.p(false);
                    mv0Var4 = mv0VarE15;
                }
                objK = z92Var.K();
                if (objK == dx0.a) {
                    objK = new hn2((byte) 16);
                    z92Var.g0(objK);
                }
                hf3 hf3Var7 = hf3Var3;
                q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var6), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var7.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE12, null, mv0Var2), z92Var), z92Var, 12804096, 64);
                lq3Var2 = lq3Var6;
                hf3Var2 = hf3Var7;
                o82Var8 = o82Var11;
                o82Var4 = o82Var9;
                o82Var7 = o82Var10;
            } else {
                z92Var.Q();
                hf3Var2 = hf3Var;
                o82Var7 = o82Var5;
                o82Var8 = o82Var6;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i11 = i3 | 3456;
        o82Var4 = o82Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                o82Var5 = o82Var2;
                if (z92Var.h(o82Var5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i11 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    o82Var6 = o82Var3;
                    if (z92Var.h(o82Var6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i11 |= i7;
                }
                i8 = i11 | 113770496;
                b = 0;
                b2 = 1;
                if ((38347923 & i8) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (z92Var.N(i8 & 1, z)) {
                    z92Var.S();
                    i9 = i & 1;
                    iq3Var = iq3.k;
                    if (i9 != 0) {
                        if (i10 != 0) {
                            lq3Var2 = iq3Var;
                        }
                        if (i12 != 0) {
                            o82Var4 = null;
                        }
                        if (i4 != 0) {
                            o82Var5 = null;
                        }
                        if (i6 != 0) {
                            o82Var6 = null;
                        }
                        us0Var = (us0) z92Var.j(ws0.a);
                        hf3Var3 = us0Var.h0;
                        if (hf3Var3 == null) {
                            hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                            us0Var.h0 = hf3Var3;
                        }
                    } else {
                        if (i10 != 0) {
                            lq3Var2 = iq3Var;
                        }
                        if (i12 != 0) {
                            o82Var4 = null;
                        }
                        if (i4 != 0) {
                            o82Var5 = null;
                        }
                        if (i6 != 0) {
                            o82Var6 = null;
                        }
                        us0Var = (us0) z92Var.j(ws0.a);
                        hf3Var3 = us0Var.h0;
                        if (hf3Var3 == null) {
                            hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                            us0Var.h0 = hf3Var3;
                        }
                    }
                    lq3 lq3Var7 = lq3Var2;
                    o82Var9 = o82Var4;
                    o82Var10 = o82Var5;
                    o82Var11 = o82Var6;
                    z92Var.q();
                    b3 = 2;
                    mv0 mv0VarE16 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
                    if (o82Var9 == null) {
                        z92Var.W(-510713870);
                        z92Var.p(false);
                        mv0Var2 = null;
                    } else {
                        z92Var.W(-510713869);
                        mv0 mv0VarE17 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                        z92Var.p(false);
                        mv0Var2 = mv0VarE17;
                    }
                    z92Var.W(-510395686);
                    z92Var.p(false);
                    if (o82Var10 == null) {
                        z92Var.W(-510083888);
                        z92Var.p(false);
                        mv0Var3 = null;
                    } else {
                        z92Var.W(-510083887);
                        mv0 mv0VarE18 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                        z92Var.p(false);
                        mv0Var3 = mv0VarE18;
                    }
                    if (o82Var11 == null) {
                        z92Var.W(-509666659);
                        z92Var.p(false);
                        mv0Var4 = null;
                    } else {
                        z92Var.W(-509666658);
                        mv0 mv0VarE19 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                        z92Var.p(false);
                        mv0Var4 = mv0VarE19;
                    }
                    objK = z92Var.K();
                    if (objK == dx0.a) {
                        objK = new hn2((byte) 16);
                        z92Var.g0(objK);
                    }
                    hf3 hf3Var8 = hf3Var3;
                    q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var7), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var8.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE16, null, mv0Var2), z92Var), z92Var, 12804096, 64);
                    lq3Var2 = lq3Var7;
                    hf3Var2 = hf3Var8;
                    o82Var8 = o82Var11;
                    o82Var4 = o82Var9;
                    o82Var7 = o82Var10;
                } else {
                    z92Var.Q();
                    hf3Var2 = hf3Var;
                    o82Var7 = o82Var5;
                    o82Var8 = o82Var6;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i11 |= 196608;
            o82Var6 = o82Var3;
            i8 = i11 | 113770496;
            b = 0;
            b2 = 1;
            if ((38347923 & i8) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (z92Var.N(i8 & 1, z)) {
                z92Var.S();
                i9 = i & 1;
                iq3Var = iq3.k;
                if (i9 != 0) {
                    if (i10 != 0) {
                        lq3Var2 = iq3Var;
                    }
                    if (i12 != 0) {
                        o82Var4 = null;
                    }
                    if (i4 != 0) {
                        o82Var5 = null;
                    }
                    if (i6 != 0) {
                        o82Var6 = null;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    hf3Var3 = us0Var.h0;
                    if (hf3Var3 == null) {
                        hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                        us0Var.h0 = hf3Var3;
                    }
                } else {
                    if (i10 != 0) {
                        lq3Var2 = iq3Var;
                    }
                    if (i12 != 0) {
                        o82Var4 = null;
                    }
                    if (i4 != 0) {
                        o82Var5 = null;
                    }
                    if (i6 != 0) {
                        o82Var6 = null;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    hf3Var3 = us0Var.h0;
                    if (hf3Var3 == null) {
                        hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                        us0Var.h0 = hf3Var3;
                    }
                }
                lq3 lq3Var8 = lq3Var2;
                o82Var9 = o82Var4;
                o82Var10 = o82Var5;
                o82Var11 = o82Var6;
                z92Var.q();
                b3 = 2;
                mv0 mv0VarE110 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
                if (o82Var9 == null) {
                    z92Var.W(-510713870);
                    z92Var.p(false);
                    mv0Var2 = null;
                } else {
                    z92Var.W(-510713869);
                    mv0 mv0VarE111 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                    z92Var.p(false);
                    mv0Var2 = mv0VarE111;
                }
                z92Var.W(-510395686);
                z92Var.p(false);
                if (o82Var10 == null) {
                    z92Var.W(-510083888);
                    z92Var.p(false);
                    mv0Var3 = null;
                } else {
                    z92Var.W(-510083887);
                    mv0 mv0VarE112 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                    z92Var.p(false);
                    mv0Var3 = mv0VarE112;
                }
                if (o82Var11 == null) {
                    z92Var.W(-509666659);
                    z92Var.p(false);
                    mv0Var4 = null;
                } else {
                    z92Var.W(-509666658);
                    mv0 mv0VarE113 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                    z92Var.p(false);
                    mv0Var4 = mv0VarE113;
                }
                objK = z92Var.K();
                if (objK == dx0.a) {
                    objK = new hn2((byte) 16);
                    z92Var.g0(objK);
                }
                hf3 hf3Var9 = hf3Var3;
                q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var8), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var9.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE110, null, mv0Var2), z92Var), z92Var, 12804096, 64);
                lq3Var2 = lq3Var8;
                hf3Var2 = hf3Var9;
                o82Var8 = o82Var11;
                o82Var4 = o82Var9;
                o82Var7 = o82Var10;
            } else {
                z92Var.Q();
                hf3Var2 = hf3Var;
                o82Var7 = o82Var5;
                o82Var8 = o82Var6;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i11 |= 24576;
        o82Var5 = o82Var2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                o82Var6 = o82Var3;
                if (z92Var.h(o82Var6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i11 |= i7;
            }
            i8 = i11 | 113770496;
            b = 0;
            b2 = 1;
            if ((38347923 & i8) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (z92Var.N(i8 & 1, z)) {
                z92Var.S();
                i9 = i & 1;
                iq3Var = iq3.k;
                if (i9 != 0) {
                    if (i10 != 0) {
                        lq3Var2 = iq3Var;
                    }
                    if (i12 != 0) {
                        o82Var4 = null;
                    }
                    if (i4 != 0) {
                        o82Var5 = null;
                    }
                    if (i6 != 0) {
                        o82Var6 = null;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    hf3Var3 = us0Var.h0;
                    if (hf3Var3 == null) {
                        hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                        us0Var.h0 = hf3Var3;
                    }
                } else {
                    if (i10 != 0) {
                        lq3Var2 = iq3Var;
                    }
                    if (i12 != 0) {
                        o82Var4 = null;
                    }
                    if (i4 != 0) {
                        o82Var5 = null;
                    }
                    if (i6 != 0) {
                        o82Var6 = null;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    hf3Var3 = us0Var.h0;
                    if (hf3Var3 == null) {
                        hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                        us0Var.h0 = hf3Var3;
                    }
                }
                lq3 lq3Var9 = lq3Var2;
                o82Var9 = o82Var4;
                o82Var10 = o82Var5;
                o82Var11 = o82Var6;
                z92Var.q();
                b3 = 2;
                mv0 mv0VarE114 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
                if (o82Var9 == null) {
                    z92Var.W(-510713870);
                    z92Var.p(false);
                    mv0Var2 = null;
                } else {
                    z92Var.W(-510713869);
                    mv0 mv0VarE115 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                    z92Var.p(false);
                    mv0Var2 = mv0VarE115;
                }
                z92Var.W(-510395686);
                z92Var.p(false);
                if (o82Var10 == null) {
                    z92Var.W(-510083888);
                    z92Var.p(false);
                    mv0Var3 = null;
                } else {
                    z92Var.W(-510083887);
                    mv0 mv0VarE116 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                    z92Var.p(false);
                    mv0Var3 = mv0VarE116;
                }
                if (o82Var11 == null) {
                    z92Var.W(-509666659);
                    z92Var.p(false);
                    mv0Var4 = null;
                } else {
                    z92Var.W(-509666658);
                    mv0 mv0VarE117 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                    z92Var.p(false);
                    mv0Var4 = mv0VarE117;
                }
                objK = z92Var.K();
                if (objK == dx0.a) {
                    objK = new hn2((byte) 16);
                    z92Var.g0(objK);
                }
                hf3 hf3Var10 = hf3Var3;
                q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var9), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var10.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE114, null, mv0Var2), z92Var), z92Var, 12804096, 64);
                lq3Var2 = lq3Var9;
                hf3Var2 = hf3Var10;
                o82Var8 = o82Var11;
                o82Var4 = o82Var9;
                o82Var7 = o82Var10;
            } else {
                z92Var.Q();
                hf3Var2 = hf3Var;
                o82Var7 = o82Var5;
                o82Var8 = o82Var6;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i11 |= 196608;
        o82Var6 = o82Var3;
        i8 = i11 | 113770496;
        b = 0;
        b2 = 1;
        if ((38347923 & i8) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (z92Var.N(i8 & 1, z)) {
            z92Var.S();
            i9 = i & 1;
            iq3Var = iq3.k;
            if (i9 != 0) {
                if (i10 != 0) {
                    lq3Var2 = iq3Var;
                }
                if (i12 != 0) {
                    o82Var4 = null;
                }
                if (i4 != 0) {
                    o82Var5 = null;
                }
                if (i6 != 0) {
                    o82Var6 = null;
                }
                us0Var = (us0) z92Var.j(ws0.a);
                hf3Var3 = us0Var.h0;
                if (hf3Var3 == null) {
                    hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                    us0Var.h0 = hf3Var3;
                }
            } else {
                if (i10 != 0) {
                    lq3Var2 = iq3Var;
                }
                if (i12 != 0) {
                    o82Var4 = null;
                }
                if (i4 != 0) {
                    o82Var5 = null;
                }
                if (i6 != 0) {
                    o82Var6 = null;
                }
                us0Var = (us0) z92Var.j(ws0.a);
                hf3Var3 = us0Var.h0;
                if (hf3Var3 == null) {
                    hf3Var3 = new hf3(ws0.d(us0Var, kn7.a), ws0.d(us0Var, kn7.i), ws0.d(us0Var, kn7.k), ws0.d(us0Var, kn7.n), ws0.d(us0Var, kn7.o), ws0.d(us0Var, kn7.r), ps0.b(kn7.d, ws0.d(us0Var, kn7.c)), ps0.b(kn7.f, ws0.d(us0Var, kn7.e)), ps0.b(kn7.h, ws0.d(us0Var, kn7.g)));
                    us0Var.h0 = hf3Var3;
                }
            }
            lq3 lq3Var10 = lq3Var2;
            o82Var9 = o82Var4;
            o82Var10 = o82Var5;
            o82Var11 = o82Var6;
            z92Var.q();
            b3 = 2;
            mv0 mv0VarE118 = ds3.e0(629852750, new i30(hf3Var3, mv0Var, (byte) 2), z92Var);
            if (o82Var9 == null) {
                z92Var.W(-510713870);
                z92Var.p(false);
                mv0Var2 = null;
            } else {
                z92Var.W(-510713869);
                mv0 mv0VarE119 = ds3.e0(-1291211644, new mf3(hf3Var3, o82Var9, b2), z92Var);
                z92Var.p(false);
                mv0Var2 = mv0VarE119;
            }
            z92Var.W(-510395686);
            z92Var.p(false);
            if (o82Var10 == null) {
                z92Var.W(-510083888);
                z92Var.p(false);
                mv0Var3 = null;
            } else {
                z92Var.W(-510083887);
                mv0 mv0VarE1110 = ds3.e0(449548451, new mf3(hf3Var3, o82Var10, b), z92Var);
                z92Var.p(false);
                mv0Var3 = mv0VarE1110;
            }
            if (o82Var11 == null) {
                z92Var.W(-509666659);
                z92Var.p(false);
                mv0Var4 = null;
            } else {
                z92Var.W(-509666658);
                mv0 mv0VarE1111 = ds3.e0(1946411067, new mf3(hf3Var3, o82Var11, b3), z92Var);
                z92Var.p(false);
                mv0Var4 = mv0VarE1111;
            }
            objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new hn2((byte) 16);
                z92Var.g0(objK);
            }
            hf3 hf3Var11 = hf3Var3;
            q26.a(jm5.a(iq3Var, true, (k82) objK).y0(lq3Var10), hq5.a(kn7.b, z92Var), hf3Var3.a, hf3Var11.b, 0.0f, 0.0f, ds3.e0(1192488737, new lf3(mv0Var3, mv0Var4, mv0VarE118, null, mv0Var2), z92Var), z92Var, 12804096, 64);
            lq3Var2 = lq3Var10;
            hf3Var2 = hf3Var11;
            o82Var8 = o82Var11;
            o82Var4 = o82Var9;
            o82Var7 = o82Var10;
        } else {
            z92Var.Q();
            hf3Var2 = hf3Var;
            o82Var7 = o82Var5;
            o82Var8 = o82Var6;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.if3
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    vp8.a(mv0Var, lq3Var2, o82Var4, o82Var7, o82Var8, hf3Var2, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(o82 o82Var, o82 o82Var2, mv0 mv0Var, o82 o82Var3, o82 o82Var4, z92 z92Var, int i) {
        z92Var.X(-61277522);
        int i2 = i | (z92Var.h(o82Var) ? 4 : 2) | (z92Var.h(o82Var2) ? 32 : 16) | (z92Var.h(o82Var3) ? 2048 : 1024) | (z92Var.h(o82Var4) ? 16384 : 8192);
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new rf3();
                z92Var.g0(objK);
            }
            rf3 rf3Var = (rf3) objK;
            mv0 mv0Var2 = new mv0(1271844412, true, new v53(qp2.W(mv0Var, o82Var3 == null ? uv0.a : o82Var3, o82Var4 == null ? uv0.b : o82Var4, o82Var == null ? uv0.c : o82Var, o82Var2 == null ? uv0.d : o82Var2), (byte) 0));
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new bs3(rf3Var);
                z92Var.g0(objK2);
            }
            am3 am3Var = (am3) objK2;
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, iq3.k);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3Var);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            mv0Var2.invoke(z92Var, 0);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new k8(o82Var, o82Var2, mv0Var, o82Var3, o82Var4, i, (byte) 3);
        }
    }

    public static final void c(long j, final al6 al6Var, o82 o82Var, z92 z92Var, final int i) {
        long j2;
        z92 z92Var2;
        final o82 o82Var2;
        z92Var.X(-285397024);
        int i2 = (z92Var.e(j) ? 4 : 2) | i | (z92Var.h(o82Var) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            j2 = j;
            z92Var2 = z92Var;
            hq2.d(j2, bl6.a(al6Var, z92Var), o82Var, z92Var2, i2 & 910);
            o82Var2 = o82Var;
        } else {
            j2 = j;
            z92Var2 = z92Var;
            o82Var2 = o82Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            final long j3 = j2;
            s05VarR.d = new o82(j3, al6Var, o82Var2, i) { // from class: com.aibrowser.runtime.jf3
                public final /* synthetic */ long k;
                public final /* synthetic */ al6 l;
                public final /* synthetic */ o82 m;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(49);
                    vp8.c(this.k, this.l, this.m, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final int d(jp2 jp2Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        float f;
        if (i6 == 1) {
            f = kn7.m;
        } else {
            f = i6 == 2 ? kn7.t : kn7.q;
        }
        int iMax = Math.max(Math.max(tz0.i(j), jp2Var.B0(f)), Math.max(i, Math.max(i3 + i4 + i5, i2)) + i7);
        int iG = tz0.g(j);
        return iMax > iG ? iG : iMax;
    }
}
