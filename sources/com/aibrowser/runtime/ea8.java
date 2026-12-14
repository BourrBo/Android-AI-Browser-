package com.aibrowser.runtime;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ea8 {
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x012f  */
    /* JADX WARN: Code duplicated, block: B:71:0x013b  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void a(final z72 z72Var, final mv0 mv0Var, lq3 lq3Var, o82 o82Var, final o82 o82Var2, final o82 o82Var3, z92 z92Var, final int i, final int i2) {
        int i3;
        o82 o82Var4;
        o82 o82Var5;
        o82 o82Var6;
        boolean z;
        final lq3 lq3Var2;
        final o82 o82Var7;
        s05 s05VarR;
        final o82 o82Var8;
        ga0 ga0Var;
        boolean zH;
        Object objK;
        s05 s05VarR2;
        int i4;
        int i5;
        z72Var.getClass();
        z92Var.X(-265051556);
        byte b = 2;
        if ((i & 6) == 0) {
            i3 = (z92Var.h(z72Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        int i6 = i3 | 384;
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                o82Var4 = o82Var;
                i6 |= z92Var.h(o82Var4) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                o82Var5 = o82Var2;
                if (z92Var.h(o82Var5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i6 |= i5;
            } else {
                o82Var5 = o82Var2;
            }
            if ((196608 & i) == 0) {
                o82Var6 = o82Var3;
                if (z92Var.h(o82Var6)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i6 |= i4;
            } else {
                o82Var6 = o82Var3;
            }
            if ((74899 & i6) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (z92Var.N(i6 & 1, z)) {
                if (i7 != 0) {
                    o82Var4 = null;
                }
                o82Var8 = o82Var4;
                ga0Var = (ga0) z92Var.j(ha0.a);
                if (!ga0Var.a()) {
                    s05VarR2 = z92Var.r();
                    if (s05VarR2 != null) {
                        final o82 o82Var9 = o82Var5;
                        final o82 o82Var10 = o82Var6;
                        s05VarR2.d = new o82() { // from class: com.aibrowser.runtime.ma0
                            @Override // com.aibrowser.runtime.o82
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                ea8.a(z72Var, mv0Var, iq3.k, o82Var8, o82Var9, o82Var10, (z92) obj, hw2.z(i | 1), i2);
                                return nm6.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                z92Var.U(-1311462672, Integer.valueOf(ga0Var.b.g()));
                zH = z92Var.h(ga0Var) | ((i6 & 14) == 4);
                objK = z92Var.K();
                if (zH || objK == dx0.a) {
                    objK = new ka0(ga0Var, z72Var, (byte) 2);
                    z92Var.g0(objK);
                }
                int i8 = (i6 & 896) | 48 | (i6 & 7168);
                int i9 = i6 << 3;
                z58.a((z72) objK, ds3.e0(-2061194281, new ta(mv0Var, b), z92Var), o82Var8, o82Var2, o82Var3, null, 0L, 0L, 0L, 0L, new nh1(gj5.l, 251), z92Var, i8 | (458752 & i9) | (i9 & 3670016));
                z92Var.p(false);
                o82Var7 = o82Var8;
                lq3Var2 = iq3.k;
            } else {
                z92Var.Q();
                lq3Var2 = lq3Var;
                o82Var7 = o82Var4;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.na0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ea8.a(z72Var, mv0Var, lq3Var2, o82Var7, o82Var2, o82Var3, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i6 = i3 | 3456;
        o82Var4 = o82Var;
        if ((i & 24576) == 0) {
            o82Var5 = o82Var2;
            if (z92Var.h(o82Var5)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 |= i5;
        } else {
            o82Var5 = o82Var2;
        }
        if ((196608 & i) == 0) {
            o82Var6 = o82Var3;
            if (z92Var.h(o82Var6)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i6 |= i4;
        } else {
            o82Var6 = o82Var3;
        }
        if ((74899 & i6) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (z92Var.N(i6 & 1, z)) {
            if (i7 != 0) {
                o82Var4 = null;
            }
            o82Var8 = o82Var4;
            ga0Var = (ga0) z92Var.j(ha0.a);
            if (!ga0Var.a()) {
                s05VarR2 = z92Var.r();
                if (s05VarR2 != null) {
                    final o82 o82Var11 = o82Var5;
                    final o82 o82Var12 = o82Var6;
                    s05VarR2.d = new o82() { // from class: com.aibrowser.runtime.ma0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ea8.a(z72Var, mv0Var, iq3.k, o82Var8, o82Var11, o82Var12, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                    return;
                }
                return;
            }
            z92Var.U(-1311462672, Integer.valueOf(ga0Var.b.g()));
            zH = z92Var.h(ga0Var) | ((i6 & 14) == 4);
            objK = z92Var.K();
            if (zH) {
                objK = new ka0(ga0Var, z72Var, (byte) 2);
                z92Var.g0(objK);
            } else {
                objK = new ka0(ga0Var, z72Var, (byte) 2);
                z92Var.g0(objK);
            }
            int i10 = (i6 & 896) | 48 | (i6 & 7168);
            int i11 = i6 << 3;
            z58.a((z72) objK, ds3.e0(-2061194281, new ta(mv0Var, b), z92Var), o82Var8, o82Var2, o82Var3, null, 0L, 0L, 0L, 0L, new nh1(gj5.l, 251), z92Var, i10 | (458752 & i11) | (i11 & 3670016));
            z92Var.p(false);
            o82Var7 = o82Var8;
            lq3Var2 = iq3.k;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            o82Var7 = o82Var4;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.na0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ea8.a(z72Var, mv0Var, lq3Var2, o82Var7, o82Var2, o82Var3, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final boolean z, final z72 z72Var, final mv0 mv0Var, z92 z92Var, final int i) {
        z72 z72Var2;
        s05 s05VarR;
        o82 o82Var;
        z72Var.getClass();
        z92Var.X(194012715);
        int i2 = i | (z92Var.g(z) ? 4 : 2);
        byte b = 0;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            ga0 ga0Var = (ga0) z92Var.j(ha0.a);
            if (ga0Var.a()) {
                z92Var.U(1762632739, Integer.valueOf(ga0Var.b.g()));
                boolean zH = z92Var.h(ga0Var);
                Object objK = z92Var.K();
                if (zH || objK == dx0.a) {
                    z72Var2 = z72Var;
                    objK = new ka0(ga0Var, z72Var2, (byte) 0);
                    z92Var.g0(objK);
                } else {
                    z72Var2 = z72Var;
                }
                vg.a(z, (z72) objK, null, 0L, null, new fq4(54, 0), null, 0L, 0.0f, ds3.e0(1327741145, new la0(mv0Var, b), z92Var), z92Var, (i2 & 14) | 196608);
                z92Var.p(false);
            } else {
                s05VarR = z92Var.r();
                if (s05VarR == null) {
                    return;
                }
                final byte b2 = 0;
                o82Var = new o82(z, z72Var, mv0Var, i, b2) { // from class: com.aibrowser.runtime.ja0
                    public final /* synthetic */ byte k;
                    public final /* synthetic */ boolean l;
                    public final /* synthetic */ z72 m;
                    public final /* synthetic */ mv0 n;

                    {
                        this.k = b2;
                    }

                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        byte b3 = this.k;
                        nm6 nm6Var = nm6.a;
                        mv0 mv0Var2 = this.n;
                        z72 z72Var3 = this.m;
                        boolean z2 = this.l;
                        z92 z92Var2 = (z92) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                ea8.b(z2, z72Var3, mv0Var2, z92Var2, hw2.z(433));
                                break;
                            default:
                                ea8.b(z2, z72Var3, mv0Var2, z92Var2, hw2.z(433));
                                break;
                        }
                        return nm6Var;
                    }
                };
            }
            s05VarR.d = o82Var;
        }
        z72Var2 = z72Var;
        z92Var.Q();
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            final byte b3 = 1;
            final z72 z72Var3 = z72Var2;
            o82Var = new o82(z, z72Var3, mv0Var, i, b3) { // from class: com.aibrowser.runtime.ja0
                public final /* synthetic */ byte k;
                public final /* synthetic */ boolean l;
                public final /* synthetic */ z72 m;
                public final /* synthetic */ mv0 n;

                {
                    this.k = b3;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.k;
                    nm6 nm6Var = nm6.a;
                    mv0 mv0Var2 = this.n;
                    z72 z72Var4 = this.m;
                    boolean z2 = this.l;
                    z92 z92Var2 = (z92) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            ea8.b(z2, z72Var4, mv0Var2, z92Var2, hw2.z(433));
                            break;
                        default:
                            ea8.b(z2, z72Var4, mv0Var2, z92Var2, hw2.z(433));
                            break;
                    }
                    return nm6Var;
                }
            };
            s05VarR.d = o82Var;
        }
    }

    public static final void c(final z72 z72Var, final mv0 mv0Var, z92 z92Var, final int i) {
        int i2;
        z92 z92Var2 = z92Var;
        z72Var.getClass();
        z92Var2.X(-1530001914);
        if ((i & 6) == 0) {
            i2 = (z92Var2.h(z72Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var2.h(mv0Var) ? 32 : 16;
        }
        final byte b = 0;
        byte b2 = 1;
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            ga0 ga0Var = (ga0) z92Var2.j(ha0.a);
            if (!ga0Var.a()) {
                s05 s05VarR = z92Var2.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ia0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = b;
                            nm6 nm6Var = nm6.a;
                            int i3 = i;
                            mv0 mv0Var2 = mv0Var;
                            z72 z72Var2 = z72Var;
                            z92 z92Var3 = (z92) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    ea8.c(z72Var2, mv0Var2, z92Var3, hw2.z(i3 | 1));
                                    break;
                                default:
                                    ea8.c(z72Var2, mv0Var2, z92Var3, hw2.z(i3 | 1));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    return;
                }
                return;
            }
            z92Var2.U(-1453017734, Integer.valueOf(ga0Var.b.g()));
            boolean zH = ((i2 & 14) == 4) | z92Var2.h(ga0Var);
            Object objK = z92Var2.K();
            if (zH || objK == dx0.a) {
                objK = new ka0(ga0Var, z72Var, (byte) 1);
                z92Var2.g0(objK);
            }
            aq3.a((z72) objK, null, null, 0.0f, false, null, 0L, 0L, 0L, null, null, new bq3(0), ds3.e0(-216896357, new la0(mv0Var, b2), z92Var2), z92Var, 0);
            z92Var2 = z92Var;
            z92Var2.p(false);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR2 = z92Var2.r();
        if (s05VarR2 != null) {
            final byte b3 = 1;
            s05VarR2.d = new o82() { // from class: com.aibrowser.runtime.ia0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    nm6 nm6Var = nm6.a;
                    int i3 = i;
                    mv0 mv0Var2 = mv0Var;
                    z72 z72Var2 = z72Var;
                    z92 z92Var3 = (z92) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            ea8.c(z72Var2, mv0Var2, z92Var3, hw2.z(i3 | 1));
                            break;
                        default:
                            ea8.c(z72Var2, mv0Var2, z92Var3, hw2.z(i3 | 1));
                            break;
                    }
                    return nm6Var;
                }
            };
        }
    }

    public static final void d(int i, z92 z92Var) {
        z92Var.X(-1148707884);
        if (z92Var.N(i & 1, i != 0)) {
            ga0 ga0Var = (ga0) z92Var.j(ha0.a);
            View view = (View) z92Var.j(ie.f);
            boolean zH = z92Var.h(view) | z92Var.h(ga0Var);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new v(view, ga0Var, (byte) 18);
                z92Var.g0(objK);
            }
            rl3.g(ga0Var, view, (k82) objK, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new gk(i);
        }
    }

    public static vn6 e(String str) {
        String str2 = pj4.l;
        StringBuilder sb = new StringBuilder();
        sb.append("file:");
        if (str != null) {
            sb.append(str);
        }
        return new vn6(sb.toString(), str2, "file", null, str);
    }

    public static final String f(vn6 vn6Var) {
        List listG = g(vn6Var);
        String str = vn6Var.b;
        if (listG.isEmpty()) {
            return null;
        }
        String str2 = vn6Var.e;
        str2.getClass();
        if (!q06.c0(str2, str, false)) {
            str = "";
        }
        return is0.L0(listG, vn6Var.b, str, null, null, 60);
    }

    public static final List g(vn6 vn6Var) {
        String str = vn6Var.e;
        if (str == null) {
            return lq1.k;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        while (i < str.length()) {
            int i2 = i + 1;
            int iL0 = j06.l0(str, '/', i2, 4);
            if (iL0 == -1) {
                iL0 = str.length();
            }
            String strSubstring = str.substring(i2, iL0);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
            i = iL0;
        }
        return arrayList;
    }

    public static final String h(String str, byte[] bArr) {
        int length = str.length();
        int iMax = Math.max(0, length - 2);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= iMax) {
                if (i == i2) {
                    return str;
                }
                if (i >= length) {
                    b91.o(0, i2, bArr.length);
                    return new String(bArr, 0, i2, ho0.a);
                }
            } else if (str.charAt(i) == '%') {
                int i3 = i + 3;
                try {
                    String strSubstring = str.substring(i + 1, i3);
                    rl3.u(16);
                    bArr[i2] = (byte) Integer.parseInt(strSubstring, 16);
                    i2++;
                    i = i3;
                } catch (NumberFormatException unused) {
                    bArr[i2] = (byte) str.charAt(i);
                    i2++;
                    i++;
                }
            }
            bArr[i2] = (byte) str.charAt(i);
            i2++;
            i++;
        }
    }

    public static vn6 i(String str) {
        String strSubstring;
        String strSubstring2;
        String str2 = pj4.l;
        String strA0 = !qp2.o(str2, "/") ? q06.a0(str, str2, "/") : str;
        int i = 0;
        boolean z = true;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (i < strA0.length()) {
            char cCharAt = strA0.charAt(i);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i4 == -1 && i2 == -1) {
                            i4 = i + 1;
                        }
                    } else if (z && i4 == -1 && i2 == -1) {
                        int i7 = i + 2;
                        if (i7 < str.length() && str.charAt(i + 1) == '/' && str.charAt(i7) == '/' && i3 == -1) {
                            i5 = i + 3;
                            z = false;
                            i6 = i;
                            i = i7;
                        } else if (strA0.equals(str)) {
                            i3 = i + 1;
                            i6 = i;
                            i = i3;
                            i5 = i;
                        }
                    }
                } else if (i3 == -1 && i4 == -1 && i2 == -1) {
                    i3 = i5 == -1 ? 0 : i;
                    z = false;
                }
            } else if (i2 == -1) {
                i2 = i + 1;
            }
            i++;
        }
        int iMin = Math.min(i2 == -1 ? Integer.MAX_VALUE : i2 - 1, strA0.length());
        int iMin2 = Math.min(i4 == -1 ? Integer.MAX_VALUE : i4 - 1, iMin);
        if (i5 != -1) {
            strSubstring2 = strA0.substring(0, i6);
            strSubstring = strA0.substring(i5, Math.min(i3 != -1 ? i3 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i3 != -1 ? strA0.substring(i3, iMin2) : null;
        String strSubstring4 = i4 != -1 ? strA0.substring(i4, iMin) : null;
        String strSubstring5 = i2 != -1 ? strA0.substring(i2, strA0.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(strSubstring2 != null ? strSubstring2.length() : 0, Math.max(strSubstring != null ? strSubstring.length() : 0, Math.max(strSubstring3 != null ? strSubstring3.length() : 0, Math.max(strSubstring4 != null ? strSubstring4.length() : 0, strSubstring5 != null ? strSubstring5.length() : 0)))) - 2)];
        String strH = strSubstring2 != null ? h(strSubstring2, bArr) : null;
        String strH2 = strSubstring != null ? h(strSubstring, bArr) : null;
        String strH3 = strSubstring3 != null ? h(strSubstring3, bArr) : null;
        if (strSubstring4 != null) {
            h(strSubstring4, bArr);
        }
        if (strSubstring5 != null) {
            h(strSubstring5, bArr);
        }
        return new vn6(strA0, str2, strH, strH2, strH3);
    }
}
