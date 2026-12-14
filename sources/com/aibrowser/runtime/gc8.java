package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gc8 {
    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = pj4.l;
        pj4 pj4VarF0 = zs8.F0("/");
        gh4[] gh4VarArr = {new gh4(pj4VarF0, new dz6(pj4VarF0, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(il3.T(1));
        il3.W(linkedHashMap, gh4VarArr);
        for (dz6 dz6Var : is0.d1(arrayList, new j31((byte) 27))) {
            if (((dz6) linkedHashMap.put(dz6Var.a, dz6Var)) == null) {
                while (true) {
                    pj4 pj4Var = dz6Var.a;
                    pj4 pj4VarC = pj4Var.c();
                    if (pj4VarC == null) {
                        break;
                    }
                    dz6 dz6Var2 = (dz6) linkedHashMap.get(pj4VarC);
                    if (dz6Var2 != null) {
                        dz6Var2.q.add(pj4Var);
                        break;
                    }
                    dz6 dz6Var3 = new dz6(pj4VarC, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMap.put(pj4VarC, dz6Var3);
                    dz6Var3.q.add(pj4Var);
                    dz6Var = dz6Var3;
                }
            }
        }
        return linkedHashMap;
    }

    public static final String c(int i) {
        rl3.u(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return "0x".concat(string);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b6 A[Catch: all -> 0x014a, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9 A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    public static final ez6 d(pj4 pj4Var, ty1 ty1Var, k82 k82Var) {
        oz4 oz4Var;
        Throwable th;
        Throwable th2;
        Throwable th3;
        ty1Var.getClass();
        lw2 lw2VarH = ty1Var.H(pj4Var);
        try {
            long size = lw2VarH.size();
            long j = size - 22;
            long j2 = 0;
            if (j < 0) {
                throw new IOException("not a zip: size=" + lw2VarH.size());
            }
            long jMax = Math.max(size - 65558, 0L);
            do {
                oz4 oz4Var2 = new oz4(lw2VarH.a(j));
                try {
                    if (oz4Var2.t() == 101010256) {
                        int iD = oz4Var2.D() & 65535;
                        int iD2 = oz4Var2.D() & 65535;
                        long jD = oz4Var2.D() & 65535;
                        if (jD != (oz4Var2.D() & 65535) || iD != 0 || iD2 != 0) {
                            throw new IOException("unsupported zip: spanned");
                        }
                        oz4Var2.L(4L);
                        long jT = ((long) oz4Var2.t()) & 4294967295L;
                        int iD3 = oz4Var2.D() & 65535;
                        cu1 cu1Var = new cu1(iD3, jD, jT);
                        oz4Var2.G(iD3);
                        oz4Var2.close();
                        long j3 = j - 20;
                        if (j3 > 0) {
                            oz4 oz4Var3 = new oz4(lw2VarH.a(j3));
                            try {
                                if (oz4Var3.t() == 117853008) {
                                    int iT = oz4Var3.t();
                                    long jW = oz4Var3.w();
                                    if (oz4Var3.t() != 1 || iT != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    oz4 oz4Var4 = new oz4(lw2VarH.a(jW));
                                    try {
                                        int iT2 = oz4Var4.t();
                                        if (iT2 != 101075792) {
                                            throw new IOException("bad zip: expected " + c(101075792) + " but was " + c(iT2));
                                        }
                                        oz4Var4.L(12L);
                                        int iT3 = oz4Var4.t();
                                        int iT4 = oz4Var4.t();
                                        long jW2 = oz4Var4.w();
                                        if (jW2 != oz4Var4.w() || iT3 != 0 || iT4 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        oz4Var4.L(8L);
                                        cu1 cu1Var2 = new cu1(iD3, jW2, oz4Var4.w());
                                        try {
                                            oz4Var4.close();
                                            th3 = null;
                                        } catch (Throwable th4) {
                                            th3 = th4;
                                        }
                                        cu1Var = cu1Var2;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            oz4Var4.close();
                                        } catch (Throwable th6) {
                                            oh8.a(th5, th6);
                                        }
                                        th3 = th5;
                                    }
                                }
                                try {
                                    oz4Var3.close();
                                    th2 = null;
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                    oz4Var3.close();
                                } catch (Throwable th9) {
                                    oh8.a(th8, th9);
                                }
                                th2 = th8;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        oz4 oz4Var5 = new oz4(lw2VarH.a(cu1Var.b));
                        try {
                            long j4 = cu1Var.a;
                            while (j2 < j4) {
                                dz6 dz6VarE = e(oz4Var5);
                                oz4Var = oz4Var5;
                                try {
                                    if (dz6VarE.h >= cu1Var.b) {
                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                    }
                                    if (((Boolean) k82Var.A(dz6VarE)).booleanValue()) {
                                        arrayList.add(dz6VarE);
                                    }
                                    j2++;
                                    oz4Var5 = oz4Var;
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    try {
                                        oz4Var.close();
                                    } catch (Throwable th11) {
                                        oh8.a(th, th11);
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    ez6 ez6Var = new ez6(pj4Var, ty1Var, a(arrayList));
                                    try {
                                        lw2VarH.close();
                                    } catch (Throwable unused) {
                                    }
                                    return ez6Var;
                                }
                            }
                            try {
                                oz4Var5.close();
                                th = null;
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            oz4Var = oz4Var5;
                        }
                        if (th == null) {
                            throw th;
                        }
                        ez6 ez6Var2 = new ez6(pj4Var, ty1Var, a(arrayList));
                        lw2VarH.close();
                        return ez6Var2;
                    }
                    oz4Var2.close();
                    j--;
                } catch (Throwable th14) {
                    oz4Var2.close();
                    throw th14;
                }
            } while (j >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th15) {
            if (lw2VarH == null) {
                throw th15;
            }
            try {
                lw2VarH.close();
                throw th15;
            } catch (Throwable th16) {
                oh8.a(th15, th16);
                throw th15;
            }
        }
    }

    public static final dz6 e(final oz4 oz4Var) throws IOException {
        int iT = oz4Var.t();
        if (iT != 33639248) {
            b35.h("bad zip: expected ", c(33639248), " but was ", c(iT));
            return null;
        }
        oz4Var.L(4L);
        short sD = oz4Var.D();
        int i = sD & 65535;
        if ((sD & 1) != 0) {
            lw.u("unsupported zip: general purpose bit flag=".concat(c(i)));
            return null;
        }
        int iD = oz4Var.D() & 65535;
        int iD2 = oz4Var.D() & 65535;
        int iD3 = oz4Var.D() & 65535;
        long jT = ((long) oz4Var.t()) & 4294967295L;
        final l15 l15Var = new l15();
        l15Var.k = ((long) oz4Var.t()) & 4294967295L;
        final l15 l15Var2 = new l15();
        l15Var2.k = ((long) oz4Var.t()) & 4294967295L;
        int iD4 = oz4Var.D() & 65535;
        int iD5 = oz4Var.D() & 65535;
        int iD6 = oz4Var.D() & 65535;
        oz4Var.L(8L);
        final l15 l15Var3 = new l15();
        l15Var3.k = ((long) oz4Var.t()) & 4294967295L;
        String strG = oz4Var.G(iD4);
        if (j06.g0(strG, (char) 0)) {
            lw.u("bad zip: filename contains 0x00");
            return null;
        }
        long j = l15Var2.k == 4294967295L ? 8L : 0L;
        if (l15Var.k == 4294967295L) {
            j += 8;
        }
        if (l15Var3.k == 4294967295L) {
            j += 8;
        }
        final long j2 = j;
        final m15 m15Var = new m15();
        final m15 m15Var2 = new m15();
        final m15 m15Var3 = new m15();
        final i15 i15Var = new i15();
        f(oz4Var, iD5, new o82() { // from class: com.aibrowser.runtime.gz6
            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) throws IOException {
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                oz4 oz4Var2 = oz4Var;
                if (iIntValue == 1) {
                    i15 i15Var2 = i15Var;
                    if (i15Var2.k) {
                        lw.u("bad zip: zip64 extra repeated");
                        return null;
                    }
                    i15Var2.k = true;
                    if (jLongValue < j2) {
                        lw.u("bad zip: zip64 extra too short");
                        return null;
                    }
                    l15 l15Var4 = l15Var2;
                    long jW = l15Var4.k;
                    if (jW == 4294967295L) {
                        jW = oz4Var2.w();
                    }
                    l15Var4.k = jW;
                    l15 l15Var5 = l15Var;
                    l15Var5.k = l15Var5.k == 4294967295L ? oz4Var2.w() : 0L;
                    l15 l15Var6 = l15Var3;
                    l15Var6.k = l15Var6.k == 4294967295L ? oz4Var2.w() : 0L;
                } else if (iIntValue == 10) {
                    if (jLongValue < 4) {
                        lw.u("bad zip: NTFS extra too short");
                        return null;
                    }
                    oz4Var2.L(4L);
                    gc8.f(oz4Var2, (int) (jLongValue - 4), new fz6(m15Var, oz4Var2, m15Var2, m15Var3));
                }
                return nm6.a;
            }
        });
        if (j2 > 0 && !i15Var.k) {
            lw.u("bad zip: zip64 extra required but absent");
            return null;
        }
        String strG2 = oz4Var.G(iD6);
        String str = pj4.l;
        return new dz6(zs8.F0("/").e(strG), q06.U(strG, "/", false), strG2, jT, l15Var.k, l15Var2.k, iD, l15Var3.k, iD3, iD2, (Long) m15Var.k, (Long) m15Var2.k, (Long) m15Var3.k, 57344);
    }

    public static final void f(oz4 oz4Var, int i, o82 o82Var) throws IOException {
        id0 id0Var = oz4Var.l;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                lw.u("bad zip: truncated header in extra field");
                return;
            }
            int iD = oz4Var.D() & 65535;
            long jD = ((long) oz4Var.D()) & 65535;
            long j2 = j - 4;
            if (j2 < jD) {
                lw.u("bad zip: truncated value in extra field");
                return;
            }
            oz4Var.J(jD);
            long j3 = id0Var.l;
            o82Var.invoke(Integer.valueOf(iD), Long.valueOf(jD));
            long j4 = (id0Var.l + jD) - j3;
            if (j4 < 0) {
                lw.u(ps4.h(iD, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    id0Var.g0(j4);
                }
                j = j2 - jD;
            }
        }
    }

    public static final dz6 g(oz4 oz4Var, dz6 dz6Var) throws IOException {
        int iT = oz4Var.t();
        if (iT != 67324752) {
            b35.h("bad zip: expected ", c(67324752), " but was ", c(iT));
            return null;
        }
        oz4Var.L(2L);
        short sD = oz4Var.D();
        int i = sD & 65535;
        if ((sD & 1) != 0) {
            lw.u("unsupported zip: general purpose bit flag=".concat(c(i)));
            return null;
        }
        oz4Var.L(18L);
        long jD = ((long) oz4Var.D()) & 65535;
        int iD = oz4Var.D() & 65535;
        oz4Var.L(jD);
        if (dz6Var == null) {
            oz4Var.L(iD);
            return null;
        }
        m15 m15Var = new m15();
        m15 m15Var2 = new m15();
        m15 m15Var3 = new m15();
        f(oz4Var, iD, new fz6(oz4Var, m15Var, m15Var2, m15Var3));
        return new dz6(dz6Var.a, dz6Var.b, dz6Var.c, dz6Var.d, dz6Var.e, dz6Var.f, dz6Var.g, dz6Var.h, dz6Var.i, dz6Var.j, dz6Var.k, dz6Var.l, dz6Var.m, (Integer) m15Var.k, (Integer) m15Var2.k, (Integer) m15Var3.k);
    }

    public abstract List b(String str, List list);
}
