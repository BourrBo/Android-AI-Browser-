package com.aibrowser.runtime;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.Rational;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.content.FileProvider;
import com.google.ai.edge.litertlm.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uc0 {
    public static final Set a = ix.f1(new String[]{"http", "https", "mailto", "tel", "sms", "geo", "market"});

    public static final void A(final Context context, final String str, String str2, final r46 r46Var, z72 z72Var, z92 z92Var, int i) {
        int i2;
        String str3;
        final z72 z72Var2 = z72Var;
        z92Var.X(530584219);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(context) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str3 = str2;
            i2 |= z92Var.f(str3) ? 256 : 128;
        } else {
            str3 = str2;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? z92Var.f(r46Var) : z92Var.h(r46Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(z72Var2) ? 16384 : 8192;
        }
        int i3 = i2;
        if (z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
            final g84 g84VarB = ga8.b(z92Var);
            if (str == null) {
                z92Var.W(1155059107);
                z92Var.p(false);
            } else {
                z92Var.W(1155059108);
                boolean zH = ((i3 & 896) == 256) | z92Var.h(context) | z92Var.f(str) | z92Var.h(g84VarB) | ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && z92Var.h(r46Var))) | ((57344 & i3) == 16384);
                Object objK = z92Var.K();
                if (zH || objK == dx0.a) {
                    final String str4 = str3;
                    Object obj = new z72() { // from class: com.aibrowser.runtime.fc0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            if (!uc0.U(context, str, g84VarB)) {
                                r46.k(r46Var, str4, null, 6);
                            }
                            z72Var2.a();
                            return nm6.a;
                        }
                    };
                    z72Var2 = z72Var2;
                    z92Var.g0(obj);
                    objK = obj;
                }
                z(str, z72Var2, (z72) objK, z92Var, (i3 >> 9) & 112);
                z92Var.p(false);
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa0(context, str, str2, r46Var, z72Var2, i);
        }
    }

    public static final void B(x90 x90Var, z72 z72Var, z92 z92Var, int i) {
        z72 z72Var2 = z72Var;
        z92 z92Var2 = z92Var;
        z92Var2.X(699620278);
        int i2 = (z92Var2.h(x90Var) ? 4 : 2) | i | (z92Var2.h(z72Var2) ? 32 : 16);
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) z92Var2.j(ie.b);
            Activity activity = context instanceof Activity ? (Activity) context : null;
            f98.b(false, z72Var2, z92Var2, i2 & 112);
            String str = x90Var.a;
            boolean zH = z92Var2.h(activity) | z92Var2.h(x90Var);
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new bc0(activity, x90Var);
                z92Var2.g0(objK);
            }
            rl3.g(activity, str, (k82) objK, z92Var2);
            zy1 zy1Var = qt5.c;
            lq3 lq3VarN = y75.n(zy1Var, ps0.b, rl3.L);
            am3 am3VarC = g70.c(lr0.l, false);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarN);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, am3VarC);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            es3 es3Var = es3.l;
            boolean zH2 = z92Var2.h(x90Var) | z92Var2.h(activity);
            Object objK2 = z92Var2.K();
            if (zH2 || objK2 == wz7Var) {
                objK2 = new bc0(x90Var, activity);
                z92Var2.g0(objK2);
            }
            k82 k82Var = (k82) objK2;
            boolean zH3 = z92Var2.h(activity);
            Object objK3 = z92Var2.K();
            if (zH3 || objK3 == wz7Var) {
                objK3 = new f0(activity, (byte) 20);
                z92Var2.g0(objK3);
            }
            fn2.b(k82Var, zy1Var, (k82) objK3, z92Var2, 48, 0);
            lq3 lq3VarW = ds3.W(es3Var.m(iq3.k, lr0.n), 12.0f);
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var2, 0);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            lq3 lq3VarD1 = he.d0(z92Var2, lq3VarW);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, la5VarA);
            qu2.M(tv0Var2, z92Var2, zl4VarL2);
            ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD1);
            boolean zH4 = z92Var2.h(activity) | z92Var2.h(x90Var);
            Object objK4 = z92Var2.K();
            if (zH4 || objK4 == wz7Var) {
                objK4 = new f8(activity, x90Var, (byte) 16);
                z92Var2.g0(objK4);
            }
            ym7.a((z72) objK4, null, activity != null, null, null, fl7.a, z92Var, 1572864, 58);
            z72Var2 = z72Var;
            ym7.a(z72Var2, null, false, null, null, fl7.b, z92Var, ((i2 >> 3) & 14) | 1572864, 62);
            z92Var2 = z92Var;
            z92Var2.p(true);
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 16, i, x90Var, z72Var2);
        }
    }

    public static final void C(uk ukVar, wc0 wc0Var, cp cpVar, r46 r46Var, ms1 ms1Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-225798983);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(ukVar) : z92Var.h(ukVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(wc0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var.f(cpVar) : z92Var.h(cpVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? z92Var.f(r46Var) : z92Var.h(r46Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.f(ms1Var) ? 16384 : 8192;
        }
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            String strB = ao2.B(R.string.browser_unsafe_navigation_blocked, z92Var);
            String strB2 = ao2.B(R.string.browser_renderer_restarted, z92Var);
            String strB3 = ao2.B(R.string.browser_download_started, z92Var);
            String strB4 = ao2.B(R.string.browser_download_failed, z92Var);
            int i3 = i2;
            Object[] objArr = {ukVar, wc0Var != null ? wc0Var.a : null, strB, strB2, strB3, strB4};
            boolean zH = ((i3 & 14) == 4 || ((i3 & 8) != 0 && z92Var.h(ukVar))) | z92Var.h(wc0Var) | ((i3 & 896) == 256 || ((i3 & 512) != 0 && z92Var.h(cpVar))) | ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && z92Var.h(r46Var))) | z92Var.f(strB) | z92Var.f(strB2) | z92Var.f(strB3) | z92Var.f(strB4) | ((57344 & i3) == 16384);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                Object pc0Var = new pc0(ukVar, wc0Var, cpVar, r46Var, strB, strB2, strB3, strB4, ms1Var, null);
                z92Var.g0(pc0Var);
                objK = pc0Var;
            }
            rl3.l(objArr, (o82) objK, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa0((Object) ukVar, (Object) wc0Var, (Object) cpVar, (Object) r46Var, (Object) ms1Var, i, (byte) 1);
        }
    }

    public static final void D(fg4 fg4Var, z92 z92Var, int i) {
        z92Var.X(1329091072);
        int i2 = (z92Var.f(fg4Var) ? 4 : 2) | i;
        byte b = 0;
        byte b2 = 1;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            vg.b(ds3.e0(-1397328432, new ub0(fg4Var, b), z92Var), fg4Var.d, null, ds3.e0(974380435, new ub0(fg4Var, b2), z92Var), fg4Var.c, null, null, z92Var, 3078);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ub0(fg4Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0330  */
    /* JADX WARN: Code duplicated, block: B:103:0x0332  */
    /* JADX WARN: Code duplicated, block: B:106:0x0339 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x033b  */
    /* JADX WARN: Code duplicated, block: B:110:0x035d  */
    /* JADX WARN: Code duplicated, block: B:111:0x035f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0366 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x0368  */
    /* JADX WARN: Code duplicated, block: B:118:0x0389  */
    /* JADX WARN: Code duplicated, block: B:119:0x038b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0396 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0398  */
    /* JADX WARN: Code duplicated, block: B:126:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:127:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:130:0x03c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:135:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:138:0x03f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:142:0x0413  */
    /* JADX WARN: Code duplicated, block: B:144:0x0423  */
    /* JADX WARN: Code duplicated, block: B:146:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:150:0x06f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:156:0x071e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0720  */
    /* JADX WARN: Code duplicated, block: B:160:0x0727 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x0729  */
    /* JADX WARN: Code duplicated, block: B:164:0x0749  */
    /* JADX WARN: Code duplicated, block: B:165:0x074b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0752 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x0757  */
    /* JADX WARN: Code duplicated, block: B:174:0x0772  */
    /* JADX WARN: Code duplicated, block: B:176:0x077a  */
    /* JADX WARN: Code duplicated, block: B:178:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:179:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:182:0x0901 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:183:0x0903  */
    /* JADX WARN: Code duplicated, block: B:186:0x0923  */
    /* JADX WARN: Code duplicated, block: B:187:0x0925  */
    /* JADX WARN: Code duplicated, block: B:190:0x092c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x092e  */
    /* JADX WARN: Code duplicated, block: B:194:0x0978  */
    /* JADX WARN: Code duplicated, block: B:195:0x097e  */
    /* JADX WARN: Code duplicated, block: B:198:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:201:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:203:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:206:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x019c  */
    /* JADX WARN: Code duplicated, block: B:68:0x019e  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x01be  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01da  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0300  */
    /* JADX WARN: Code duplicated, block: B:92:0x0302  */
    /* JADX WARN: Code duplicated, block: B:95:0x0309  */
    /* JADX WARN: Code duplicated, block: B:98:0x030e  */
    public static final void E(final boolean z, final boolean z2, final boolean z3, final fx3 fx3Var, boolean z4, z92 z92Var, final int i, final int i2) {
        int i3;
        boolean z5;
        boolean z6;
        final boolean z7;
        s05 s05VarR;
        Object objK;
        wz7 wz7Var;
        ku3 ku3Var;
        Object objK2;
        final k82 k82Var;
        int i4;
        hj2 hj2Var;
        hj2 hj2VarB;
        int i5;
        boolean z8;
        Object objK3;
        int i6;
        boolean z9;
        Object objK4;
        hj2 hj2VarB2;
        boolean z10;
        Object objK5;
        wz7 wz7Var2;
        boolean z11;
        Object objK6;
        boolean z12;
        Object objK7;
        boolean z13;
        Object objK8;
        boolean z14;
        final byte b;
        boolean z15;
        Object objK9;
        boolean z16;
        Object objK10;
        hj2 hj2VarB3;
        boolean z17;
        Object objK11;
        final byte b2;
        final k82 k82Var2;
        boolean z18;
        Object objK12;
        boolean z19;
        Object objK13;
        boolean z20;
        hj2 hj2VarB4;
        boolean z21;
        Object objK14;
        boolean z22;
        Object objK15;
        Object objK16;
        Object objK17;
        z92Var.X(-478255639);
        if ((i & 6) == 0) {
            i3 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.g(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.g(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.f(fx3Var) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                z5 = z4;
                i3 |= z92Var.g(z5) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z92Var.N(i3 & 1, z6)) {
                if (i7 != 0) {
                    z5 = false;
                }
                objK = z92Var.K();
                wz7Var = dx0.a;
                if (objK == wz7Var) {
                    objK = ip2.A(Boolean.FALSE);
                    z92Var.g0(objK);
                }
                ku3Var = (ku3) objK;
                objK2 = z92Var.K();
                if (objK2 == wz7Var) {
                    objK2 = new e8(ku3Var, (byte) 7);
                    z92Var.g0(objK2);
                }
                k82Var = (k82) objK2;
                if (z2) {
                    i4 = R.string.browser_mobile;
                } else {
                    i4 = R.string.browser_desktop;
                }
                String strB = ao2.B(i4, z92Var);
                hj2Var = uf8.a;
                if (hj2Var != null) {
                    hj2VarB = hj2Var;
                } else {
                    gj2 gj2Var = new gj2("Outlined.DesktopWindows", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i8 = dq6.a;
                    lw5 lw5Var = new lw5(ps0.b);
                    zv zvVar = new zv((byte) 2);
                    zvVar.i(21.0f, 2.0f);
                    zvVar.g(3.0f, 2.0f);
                    zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    zvVar.m(12.0f);
                    zvVar.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    zvVar.f(7.0f);
                    zvVar.m(2.0f);
                    zvVar.g(8.0f, 20.0f);
                    zvVar.m(2.0f);
                    zvVar.f(8.0f);
                    zvVar.m(-2.0f);
                    zvVar.f(-2.0f);
                    zvVar.m(-2.0f);
                    zvVar.f(7.0f);
                    zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    zvVar.g(23.0f, 4.0f);
                    zvVar.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    zvVar.b();
                    zvVar.i(21.0f, 16.0f);
                    zvVar.g(3.0f, 16.0f);
                    zvVar.g(3.0f, 4.0f);
                    zvVar.f(18.0f);
                    zvVar.m(12.0f);
                    zvVar.b();
                    gj2.a(gj2Var, zvVar.a, lw5Var);
                    hj2VarB = gj2Var.b();
                    uf8.a = hj2VarB;
                }
                i5 = i3 & 7168;
                if (i5 == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objK3 = z92Var.K();
                if (z8 || objK3 == wz7Var) {
                    final byte b3 = 4;
                    objK3 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b4 = b3;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b4) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK3);
                }
                fg4 fg4Var = new fg4(strB, hj2VarB, true, (z72) objK3);
                if (z3) {
                    i6 = R.string.browser_reader_loading;
                } else {
                    i6 = R.string.browser_reader;
                }
                String strB2 = ao2.B(i6, z92Var);
                hj2 hj2VarA = u88.a();
                boolean z23 = !z3;
                if (i5 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objK4 = z92Var.K();
                if (z9 || objK4 == wz7Var) {
                    final byte b4 = 5;
                    objK4 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b5 = b4;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b5) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK4);
                }
                fg4 fg4Var2 = new fg4(strB2, hj2VarA, z23, (z72) objK4);
                String strB3 = ao2.B(R.string.browser_install_web_app, z92Var);
                hj2VarB2 = p58.a;
                if (hj2VarB2 != null) {
                    gj2 gj2Var2 = new gj2("AutoMirrored.Outlined.AddToHomeScreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                    int i9 = dq6.a;
                    lw5 lw5Var2 = new lw5(ps0.b);
                    zv zvVar2 = new zv((byte) 2);
                    zvVar2.i(18.0f, 1.01f);
                    zvVar2.g(8.0f, 1.0f);
                    zvVar2.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    zvVar2.m(3.0f);
                    zvVar2.f(2.0f);
                    zvVar2.l(5.0f);
                    zvVar2.f(10.0f);
                    zvVar2.m(14.0f);
                    zvVar2.e(8.0f);
                    zvVar2.m(-1.0f);
                    zvVar2.e(6.0f);
                    zvVar2.m(3.0f);
                    zvVar2.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    zvVar2.f(10.0f);
                    zvVar2.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    zvVar2.l(3.0f);
                    zvVar2.d(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
                    zvVar2.b();
                    zvVar2.i(10.0f, 15.0f);
                    zvVar2.f(2.0f);
                    zvVar2.l(8.0f);
                    zvVar2.e(5.0f);
                    zvVar2.m(2.0f);
                    zvVar2.f(3.59f);
                    zvVar2.g(3.0f, 15.59f);
                    zvVar2.g(4.41f, 17.0f);
                    zvVar2.g(10.0f, 11.41f);
                    zvVar2.l(15.0f);
                    zvVar2.b();
                    gj2.a(gj2Var2, zvVar2.a, lw5Var2);
                    hj2VarB2 = gj2Var2.b();
                    p58.a = hj2VarB2;
                }
                if (i5 == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objK5 = z92Var.K();
                if (z10) {
                    wz7Var2 = wz7Var;
                } else {
                    wz7Var2 = wz7Var;
                    if (objK5 == wz7Var2) {
                    }
                    fg4 fg4Var3 = new fg4(strB3, hj2VarB2, true, (z72) objK5);
                    String strB4 = ao2.B(R.string.browser_research_tabs, z92Var);
                    hj2 hj2VarA2 = ev7.a();
                    if (i5 == 2048) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objK6 = z92Var.K();
                    if (z11 || objK6 == wz7Var2) {
                        final byte b5 = 7;
                        objK6 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b6 = b5;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var;
                                switch (b6) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK6);
                    }
                    int i10 = i3;
                    fg4 fg4Var4 = new fg4(strB4, hj2VarA2, true, (z72) objK6);
                    String strB5 = ao2.B(R.string.browser_translate_page, z92Var);
                    hj2 hj2VarB5 = w88.b();
                    if (i5 == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objK7 = z92Var.K();
                    if (z12 || objK7 == wz7Var2) {
                        final byte b6 = 8;
                        objK7 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b7 = b6;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var;
                                switch (b7) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK7);
                    }
                    fg4 fg4Var5 = new fg4(strB5, hj2VarB5, true, (z72) objK7);
                    String strB6 = ao2.B(R.string.browser_read_aloud, z92Var);
                    hj2 hj2VarA3 = nb8.a();
                    if (i5 == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objK8 = z92Var.K();
                    z14 = z13;
                    b = 9;
                    if (z14 || objK8 == wz7Var2) {
                        objK8 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b7 = b;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var;
                                switch (b7) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK8);
                    }
                    fg4 fg4Var6 = new fg4(strB6, hj2VarA3, true, (z72) objK8);
                    String strB7 = ao2.B(R.string.browser_stop_reading, z92Var);
                    hj2 hj2VarA4 = z38.a();
                    if (i5 == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objK9 = z92Var.K();
                    if (z15 || objK9 == wz7Var2) {
                        final byte b7 = 10;
                        objK9 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b8 = b7;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var;
                                switch (b8) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK9);
                    }
                    fg4 fg4Var7 = new fg4(strB7, hj2VarA4, true, (z72) objK9);
                    String strB8 = ao2.B(R.string.browser_image_search, z92Var);
                    hj2 hj2VarA5 = dl8.a();
                    if (i5 == 2048) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    objK10 = z92Var.K();
                    if (z16 || objK10 == wz7Var2) {
                        final byte b8 = 11;
                        objK10 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b9 = b8;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var;
                                switch (b9) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK10);
                    }
                    fg4 fg4Var8 = new fg4(strB8, hj2VarA5, true, (z72) objK10);
                    String strB9 = ao2.B(R.string.browser_show_qr, z92Var);
                    hj2VarB3 = mm7.b;
                    if (hj2VarB3 != null) {
                        gj2 gj2Var3 = new gj2("Outlined.QrCode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11 = dq6.a;
                        long j = ps0.b;
                        lw5 lw5Var3 = new lw5(j);
                        zv zvVar3 = new zv((byte) 2);
                        zvVar3.i(3.0f, 11.0f);
                        zvVar3.f(8.0f);
                        zvVar3.l(3.0f);
                        zvVar3.e(3.0f);
                        zvVar3.l(11.0f);
                        zvVar3.b();
                        zvVar3.i(5.0f, 5.0f);
                        zvVar3.f(4.0f);
                        zvVar3.m(4.0f);
                        zvVar3.e(5.0f);
                        zvVar3.l(5.0f);
                        zvVar3.b();
                        gj2.a(gj2Var3, zvVar3.a, lw5Var3);
                        lw5 lw5Var4 = new lw5(j);
                        zv zvVar4 = new zv((byte) 2);
                        zvVar4.i(3.0f, 21.0f);
                        zvVar4.f(8.0f);
                        zvVar4.m(-8.0f);
                        zvVar4.e(3.0f);
                        zvVar4.l(21.0f);
                        zvVar4.b();
                        zvVar4.i(5.0f, 15.0f);
                        zvVar4.f(4.0f);
                        zvVar4.m(4.0f);
                        zvVar4.e(5.0f);
                        zvVar4.l(15.0f);
                        zvVar4.b();
                        gj2.a(gj2Var3, zvVar4.a, lw5Var4);
                        lw5 lw5Var5 = new lw5(j);
                        zv zvVar5 = new zv((byte) 2);
                        zvVar5.i(13.0f, 3.0f);
                        zvVar5.m(8.0f);
                        zvVar5.f(8.0f);
                        zvVar5.l(3.0f);
                        zvVar5.e(13.0f);
                        zvVar5.b();
                        zvVar5.i(19.0f, 9.0f);
                        zvVar5.f(-4.0f);
                        zvVar5.l(5.0f);
                        zvVar5.f(4.0f);
                        zvVar5.l(9.0f);
                        zvVar5.b();
                        gj2.a(gj2Var3, zvVar5.a, lw5Var5);
                        lw5 lw5Var6 = new lw5(j);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new xj4(19.0f, 19.0f));
                        arrayList.add(new dk4(2.0f));
                        arrayList.add(new jk4(2.0f));
                        arrayList.add(new dk4(-2.0f));
                        tj4 tj4Var = tj4.c;
                        arrayList.add(tj4Var);
                        gj2.a(gj2Var3, arrayList, lw5Var6);
                        lw5 lw5Var7 = new lw5(j);
                        ArrayList arrayList2 = new ArrayList(32);
                        arrayList2.add(new xj4(13.0f, 13.0f));
                        arrayList2.add(new dk4(2.0f));
                        arrayList2.add(new jk4(2.0f));
                        arrayList2.add(new dk4(-2.0f));
                        arrayList2.add(tj4Var);
                        gj2.a(gj2Var3, arrayList2, lw5Var7);
                        lw5 lw5Var8 = new lw5(j);
                        ArrayList arrayList3 = new ArrayList(32);
                        arrayList3.add(new xj4(15.0f, 15.0f));
                        arrayList3.add(new dk4(2.0f));
                        arrayList3.add(new jk4(2.0f));
                        arrayList3.add(new dk4(-2.0f));
                        arrayList3.add(tj4Var);
                        gj2.a(gj2Var3, arrayList3, lw5Var8);
                        lw5 lw5Var9 = new lw5(j);
                        ArrayList arrayList4 = new ArrayList(32);
                        arrayList4.add(new xj4(13.0f, 17.0f));
                        arrayList4.add(new dk4(2.0f));
                        arrayList4.add(new jk4(2.0f));
                        arrayList4.add(new dk4(-2.0f));
                        arrayList4.add(tj4Var);
                        gj2.a(gj2Var3, arrayList4, lw5Var9);
                        lw5 lw5Var10 = new lw5(j);
                        ArrayList arrayList5 = new ArrayList(32);
                        arrayList5.add(new xj4(15.0f, 19.0f));
                        arrayList5.add(new dk4(2.0f));
                        arrayList5.add(new jk4(2.0f));
                        arrayList5.add(new dk4(-2.0f));
                        arrayList5.add(tj4Var);
                        gj2.a(gj2Var3, arrayList5, lw5Var10);
                        lw5 lw5Var11 = new lw5(j);
                        ArrayList arrayList6 = new ArrayList(32);
                        arrayList6.add(new xj4(17.0f, 17.0f));
                        arrayList6.add(new dk4(2.0f));
                        arrayList6.add(new jk4(2.0f));
                        arrayList6.add(new dk4(-2.0f));
                        arrayList6.add(tj4Var);
                        gj2.a(gj2Var3, arrayList6, lw5Var11);
                        lw5 lw5Var12 = new lw5(j);
                        ArrayList arrayList7 = new ArrayList(32);
                        arrayList7.add(new xj4(17.0f, 13.0f));
                        arrayList7.add(new dk4(2.0f));
                        arrayList7.add(new jk4(2.0f));
                        arrayList7.add(new dk4(-2.0f));
                        arrayList7.add(tj4Var);
                        gj2.a(gj2Var3, arrayList7, lw5Var12);
                        lw5 lw5Var13 = new lw5(j);
                        ArrayList arrayList8 = new ArrayList(32);
                        arrayList8.add(new xj4(19.0f, 15.0f));
                        arrayList8.add(new dk4(2.0f));
                        arrayList8.add(new jk4(2.0f));
                        arrayList8.add(new dk4(-2.0f));
                        arrayList8.add(tj4Var);
                        gj2.a(gj2Var3, arrayList8, lw5Var13);
                        hj2VarB3 = gj2Var3.b();
                        mm7.b = hj2VarB3;
                    }
                    if (i5 == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    objK11 = z92Var.K();
                    b2 = 12;
                    if (!z17 || objK11 == wz7Var2) {
                        k82Var2 = k82Var;
                        objK11 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b9 = b2;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var2;
                                switch (b9) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK11);
                    } else {
                        k82Var2 = k82Var;
                    }
                    fg4 fg4Var9 = new fg4(strB9, hj2VarB3, true, (z72) objK11);
                    String strB10 = ao2.B(R.string.browser_share, z92Var);
                    hj2 hj2VarA6 = su7.a();
                    if (i5 == 2048) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    objK12 = z92Var.K();
                    if (z18 || objK12 == wz7Var2) {
                        final byte b9 = 0;
                        objK12 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b10 = b9;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var2;
                                switch (b10) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK12);
                    }
                    fg4 fg4Var10 = new fg4(strB10, hj2VarA6, true, (z72) objK12);
                    String strB11 = ao2.B(R.string.browser_open_external, z92Var);
                    hj2 hj2VarB6 = x60.b();
                    if (i5 == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    objK13 = z92Var.K();
                    if (!z19 || objK13 == wz7Var2) {
                        z20 = true;
                        final char c = 1 == true ? 1 : 0;
                        objK13 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b10 = c;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var2;
                                switch (b10) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK13);
                    } else {
                        z20 = true;
                    }
                    fg4 fg4Var11 = new fg4(strB11, hj2VarB6, z20, (z72) objK13);
                    String strB12 = ao2.B(R.string.browser_print, z92Var);
                    hj2VarB4 = zl7.d;
                    if (hj2VarB4 != null) {
                        gj2 gj2Var4 = new gj2("Outlined.Print", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i12 = dq6.a;
                        long j2 = ps0.b;
                        lw5 lw5Var14 = new lw5(j2);
                        zv zvVar6 = new zv((byte) 2);
                        zvVar6.i(19.0f, 8.0f);
                        zvVar6.f(-1.0f);
                        zvVar6.g(18.0f, 3.0f);
                        zvVar6.g(6.0f, 3.0f);
                        zvVar6.m(5.0f);
                        zvVar6.g(5.0f, 8.0f);
                        zvVar6.d(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                        zvVar6.m(6.0f);
                        zvVar6.f(4.0f);
                        zvVar6.m(4.0f);
                        zvVar6.f(12.0f);
                        zvVar6.m(-4.0f);
                        zvVar6.f(4.0f);
                        zvVar6.m(-6.0f);
                        zvVar6.d(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                        zvVar6.b();
                        zvVar6.i(8.0f, 5.0f);
                        zvVar6.f(8.0f);
                        zvVar6.m(3.0f);
                        zvVar6.g(8.0f, 8.0f);
                        zvVar6.g(8.0f, 5.0f);
                        zvVar6.b();
                        zvVar6.i(16.0f, 17.0f);
                        zvVar6.m(2.0f);
                        zvVar6.g(8.0f, 19.0f);
                        zvVar6.m(-4.0f);
                        zvVar6.f(8.0f);
                        zvVar6.m(2.0f);
                        zvVar6.b();
                        zvVar6.i(18.0f, 15.0f);
                        zvVar6.m(-2.0f);
                        zvVar6.g(6.0f, 13.0f);
                        zvVar6.m(2.0f);
                        zvVar6.g(4.0f, 15.0f);
                        zvVar6.m(-4.0f);
                        zvVar6.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        zvVar6.f(14.0f);
                        zvVar6.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        zvVar6.m(4.0f);
                        zvVar6.f(-2.0f);
                        zvVar6.b();
                        gj2.a(gj2Var4, zvVar6.a, lw5Var14);
                        lw5 lw5Var15 = new lw5(j2);
                        ArrayList arrayList9 = new ArrayList(32);
                        arrayList9.add(new xj4(18.0f, 11.5f));
                        arrayList9.add(new fk4(-1.0f, 0.0f));
                        arrayList9.add(new bk4(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
                        arrayList9.add(new bk4(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
                        gj2.a(gj2Var4, arrayList9, lw5Var15);
                        hj2VarB4 = gj2Var4.b();
                        zl7.d = hj2VarB4;
                    }
                    if (i5 == 2048) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    objK14 = z92Var.K();
                    if (z21 || objK14 == wz7Var2) {
                        final byte b10 = 2;
                        objK14 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b11 = b10;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var2;
                                switch (b11) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK14);
                    }
                    fg4 fg4Var12 = new fg4(strB12, hj2VarB4, true, (z72) objK14);
                    String strB13 = ao2.B(R.string.browser_save_offline, z92Var);
                    hj2 hj2VarA7 = dg8.a();
                    if (i5 == 2048) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objK15 = z92Var.K();
                    if (z22 || objK15 == wz7Var2) {
                        final byte b11 = 3;
                        objK15 = new z72() { // from class: com.aibrowser.runtime.mb0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b12 = b11;
                                nm6 nm6Var = nm6.a;
                                fx3 fx3Var2 = fx3Var;
                                k82 k82Var3 = k82Var2;
                                switch (b12) {
                                    case 0:
                                        k82Var3.A(fx3Var2.o);
                                        break;
                                    case 1:
                                        k82Var3.A(fx3Var2.p);
                                        break;
                                    case 2:
                                        k82Var3.A(fx3Var2.q);
                                        break;
                                    case 3:
                                        k82Var3.A(fx3Var2.r);
                                        break;
                                    case 4:
                                        k82Var3.A(fx3Var2.h);
                                        break;
                                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                                        k82Var3.A(fx3Var2.i);
                                        break;
                                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                        k82Var3.A(fx3Var2.k);
                                        break;
                                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                        k82Var3.A(fx3Var2.j);
                                        break;
                                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                        k82Var3.A(fx3Var2.l);
                                        break;
                                    case lo8.a /* 9 */:
                                        k82Var3.A(fx3Var2.m);
                                        break;
                                    case lo8.b /* 10 */:
                                        k82Var3.A(fx3Var2.n);
                                        break;
                                    case 11:
                                        k82Var3.A(fx3Var2.u);
                                        break;
                                    default:
                                        k82Var3.A(fx3Var2.v);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(objK15);
                    }
                    List listW = qp2.W(fg4Var, fg4Var2, fg4Var3, fg4Var4, fg4Var5, fg4Var6, fg4Var7, fg4Var8, fg4Var9, fg4Var10, fg4Var11, fg4Var12, new fg4(strB13, hj2VarA7, true, (z72) objK15));
                    am3 am3VarC = g70.c(lr0.l, false);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, iq3.k);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(i63.c0);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, am3VarC);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                    qu2.F(z92Var);
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    objK16 = z92Var.K();
                    if (objK16 == wz7Var2) {
                        objK16 = new b8(ku3Var, (byte) 12);
                        z92Var.g0(objK16);
                    }
                    boolean z24 = z5;
                    F(z, z24, (z72) objK16, z92Var, (i10 & 14) | 384 | ((i10 >> 9) & 112));
                    boolean zBooleanValue = ((Boolean) ku3Var.getValue()).booleanValue();
                    objK17 = z92Var.K();
                    if (objK17 == wz7Var2) {
                        objK17 = new b8(ku3Var, (byte) 13);
                        z92Var.g0(objK17);
                    }
                    ea8.b(zBooleanValue, (z72) objK17, ds3.e0(-1330305270, new z50(listW, b), z92Var), z92Var, 432);
                    z92Var.p(true);
                    z7 = z24;
                }
                final byte b12 = 6;
                objK5 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b13 = b12;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b13) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK5);
                fg4 fg4Var13 = new fg4(strB3, hj2VarB2, true, (z72) objK5);
                String strB14 = ao2.B(R.string.browser_research_tabs, z92Var);
                hj2 hj2VarA8 = ev7.a();
                if (i5 == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objK6 = z92Var.K();
                if (z11) {
                    final byte b13 = 7;
                    objK6 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b14 = b13;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b14) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK6);
                } else {
                    final byte b14 = 7;
                    objK6 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b15 = b14;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b15) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK6);
                }
                int i13 = i3;
                fg4 fg4Var14 = new fg4(strB14, hj2VarA8, true, (z72) objK6);
                String strB15 = ao2.B(R.string.browser_translate_page, z92Var);
                hj2 hj2VarB7 = w88.b();
                if (i5 == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objK7 = z92Var.K();
                if (z12) {
                    final byte b15 = 8;
                    objK7 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b16 = b15;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b16) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK7);
                } else {
                    final byte b16 = 8;
                    objK7 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b17 = b16;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b17) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK7);
                }
                fg4 fg4Var15 = new fg4(strB15, hj2VarB7, true, (z72) objK7);
                String strB16 = ao2.B(R.string.browser_read_aloud, z92Var);
                hj2 hj2VarA9 = nb8.a();
                if (i5 == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objK8 = z92Var.K();
                z14 = z13;
                b = 9;
                if (z14) {
                    objK8 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b17 = b;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b17) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK8);
                } else {
                    objK8 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b17 = b;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b17) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK8);
                }
                fg4 fg4Var16 = new fg4(strB16, hj2VarA9, true, (z72) objK8);
                String strB17 = ao2.B(R.string.browser_stop_reading, z92Var);
                hj2 hj2VarA10 = z38.a();
                if (i5 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objK9 = z92Var.K();
                if (z15) {
                    final byte b17 = 10;
                    objK9 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b18 = b17;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b18) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK9);
                } else {
                    final byte b18 = 10;
                    objK9 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b19 = b18;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b19) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK9);
                }
                fg4 fg4Var17 = new fg4(strB17, hj2VarA10, true, (z72) objK9);
                String strB18 = ao2.B(R.string.browser_image_search, z92Var);
                hj2 hj2VarA11 = dl8.a();
                if (i5 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objK10 = z92Var.K();
                if (z16) {
                    final byte b19 = 11;
                    objK10 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b110 = b19;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b110) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK10);
                } else {
                    final byte b110 = 11;
                    objK10 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b111 = b110;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK10);
                }
                fg4 fg4Var18 = new fg4(strB18, hj2VarA11, true, (z72) objK10);
                String strB19 = ao2.B(R.string.browser_show_qr, z92Var);
                hj2VarB3 = mm7.b;
                if (hj2VarB3 != null) {
                    gj2 gj2Var5 = new gj2("Outlined.QrCode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i14 = dq6.a;
                    long j3 = ps0.b;
                    lw5 lw5Var16 = new lw5(j3);
                    zv zvVar7 = new zv((byte) 2);
                    zvVar7.i(3.0f, 11.0f);
                    zvVar7.f(8.0f);
                    zvVar7.l(3.0f);
                    zvVar7.e(3.0f);
                    zvVar7.l(11.0f);
                    zvVar7.b();
                    zvVar7.i(5.0f, 5.0f);
                    zvVar7.f(4.0f);
                    zvVar7.m(4.0f);
                    zvVar7.e(5.0f);
                    zvVar7.l(5.0f);
                    zvVar7.b();
                    gj2.a(gj2Var5, zvVar7.a, lw5Var16);
                    lw5 lw5Var17 = new lw5(j3);
                    zv zvVar8 = new zv((byte) 2);
                    zvVar8.i(3.0f, 21.0f);
                    zvVar8.f(8.0f);
                    zvVar8.m(-8.0f);
                    zvVar8.e(3.0f);
                    zvVar8.l(21.0f);
                    zvVar8.b();
                    zvVar8.i(5.0f, 15.0f);
                    zvVar8.f(4.0f);
                    zvVar8.m(4.0f);
                    zvVar8.e(5.0f);
                    zvVar8.l(15.0f);
                    zvVar8.b();
                    gj2.a(gj2Var5, zvVar8.a, lw5Var17);
                    lw5 lw5Var18 = new lw5(j3);
                    zv zvVar9 = new zv((byte) 2);
                    zvVar9.i(13.0f, 3.0f);
                    zvVar9.m(8.0f);
                    zvVar9.f(8.0f);
                    zvVar9.l(3.0f);
                    zvVar9.e(13.0f);
                    zvVar9.b();
                    zvVar9.i(19.0f, 9.0f);
                    zvVar9.f(-4.0f);
                    zvVar9.l(5.0f);
                    zvVar9.f(4.0f);
                    zvVar9.l(9.0f);
                    zvVar9.b();
                    gj2.a(gj2Var5, zvVar9.a, lw5Var18);
                    lw5 lw5Var19 = new lw5(j3);
                    ArrayList arrayList10 = new ArrayList(32);
                    arrayList10.add(new xj4(19.0f, 19.0f));
                    arrayList10.add(new dk4(2.0f));
                    arrayList10.add(new jk4(2.0f));
                    arrayList10.add(new dk4(-2.0f));
                    tj4 tj4Var2 = tj4.c;
                    arrayList10.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList10, lw5Var19);
                    lw5 lw5Var20 = new lw5(j3);
                    ArrayList arrayList11 = new ArrayList(32);
                    arrayList11.add(new xj4(13.0f, 13.0f));
                    arrayList11.add(new dk4(2.0f));
                    arrayList11.add(new jk4(2.0f));
                    arrayList11.add(new dk4(-2.0f));
                    arrayList11.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList11, lw5Var20);
                    lw5 lw5Var21 = new lw5(j3);
                    ArrayList arrayList12 = new ArrayList(32);
                    arrayList12.add(new xj4(15.0f, 15.0f));
                    arrayList12.add(new dk4(2.0f));
                    arrayList12.add(new jk4(2.0f));
                    arrayList12.add(new dk4(-2.0f));
                    arrayList12.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList12, lw5Var21);
                    lw5 lw5Var22 = new lw5(j3);
                    ArrayList arrayList13 = new ArrayList(32);
                    arrayList13.add(new xj4(13.0f, 17.0f));
                    arrayList13.add(new dk4(2.0f));
                    arrayList13.add(new jk4(2.0f));
                    arrayList13.add(new dk4(-2.0f));
                    arrayList13.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList13, lw5Var22);
                    lw5 lw5Var110 = new lw5(j3);
                    ArrayList arrayList14 = new ArrayList(32);
                    arrayList14.add(new xj4(15.0f, 19.0f));
                    arrayList14.add(new dk4(2.0f));
                    arrayList14.add(new jk4(2.0f));
                    arrayList14.add(new dk4(-2.0f));
                    arrayList14.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList14, lw5Var110);
                    lw5 lw5Var111 = new lw5(j3);
                    ArrayList arrayList15 = new ArrayList(32);
                    arrayList15.add(new xj4(17.0f, 17.0f));
                    arrayList15.add(new dk4(2.0f));
                    arrayList15.add(new jk4(2.0f));
                    arrayList15.add(new dk4(-2.0f));
                    arrayList15.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList15, lw5Var111);
                    lw5 lw5Var112 = new lw5(j3);
                    ArrayList arrayList16 = new ArrayList(32);
                    arrayList16.add(new xj4(17.0f, 13.0f));
                    arrayList16.add(new dk4(2.0f));
                    arrayList16.add(new jk4(2.0f));
                    arrayList16.add(new dk4(-2.0f));
                    arrayList16.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList16, lw5Var112);
                    lw5 lw5Var113 = new lw5(j3);
                    ArrayList arrayList17 = new ArrayList(32);
                    arrayList17.add(new xj4(19.0f, 15.0f));
                    arrayList17.add(new dk4(2.0f));
                    arrayList17.add(new jk4(2.0f));
                    arrayList17.add(new dk4(-2.0f));
                    arrayList17.add(tj4Var2);
                    gj2.a(gj2Var5, arrayList17, lw5Var113);
                    hj2VarB3 = gj2Var5.b();
                    mm7.b = hj2VarB3;
                }
                if (i5 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                objK11 = z92Var.K();
                b2 = 12;
                if (z17) {
                    k82Var2 = k82Var;
                    objK11 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b111 = b2;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK11);
                } else {
                    k82Var2 = k82Var;
                    objK11 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b111 = b2;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK11);
                }
                fg4 fg4Var19 = new fg4(strB19, hj2VarB3, true, (z72) objK11);
                String strB110 = ao2.B(R.string.browser_share, z92Var);
                hj2 hj2VarA12 = su7.a();
                if (i5 == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objK12 = z92Var.K();
                if (z18) {
                    final byte b20 = 0;
                    objK12 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b111 = b20;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK12);
                } else {
                    final byte b21 = 0;
                    objK12 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b111 = b21;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK12);
                }
                fg4 fg4Var110 = new fg4(strB110, hj2VarA12, true, (z72) objK12);
                String strB111 = ao2.B(R.string.browser_open_external, z92Var);
                hj2 hj2VarB8 = x60.b();
                if (i5 == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                objK13 = z92Var.K();
                if (z19) {
                    z20 = true;
                    final byte c2 = 1 == true ? 1 : 0;
                    objK13 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b111 = c2;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK13);
                } else {
                    z20 = true;
                    final byte c3 = 1 == true ? 1 : 0;
                    objK13 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b111 = c3;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK13);
                }
                fg4 fg4Var111 = new fg4(strB111, hj2VarB8, z20, (z72) objK13);
                String strB112 = ao2.B(R.string.browser_print, z92Var);
                hj2VarB4 = zl7.d;
                if (hj2VarB4 != null) {
                    gj2 gj2Var6 = new gj2("Outlined.Print", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i15 = dq6.a;
                    long j4 = ps0.b;
                    lw5 lw5Var114 = new lw5(j4);
                    zv zvVar10 = new zv((byte) 2);
                    zvVar10.i(19.0f, 8.0f);
                    zvVar10.f(-1.0f);
                    zvVar10.g(18.0f, 3.0f);
                    zvVar10.g(6.0f, 3.0f);
                    zvVar10.m(5.0f);
                    zvVar10.g(5.0f, 8.0f);
                    zvVar10.d(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                    zvVar10.m(6.0f);
                    zvVar10.f(4.0f);
                    zvVar10.m(4.0f);
                    zvVar10.f(12.0f);
                    zvVar10.m(-4.0f);
                    zvVar10.f(4.0f);
                    zvVar10.m(-6.0f);
                    zvVar10.d(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                    zvVar10.b();
                    zvVar10.i(8.0f, 5.0f);
                    zvVar10.f(8.0f);
                    zvVar10.m(3.0f);
                    zvVar10.g(8.0f, 8.0f);
                    zvVar10.g(8.0f, 5.0f);
                    zvVar10.b();
                    zvVar10.i(16.0f, 17.0f);
                    zvVar10.m(2.0f);
                    zvVar10.g(8.0f, 19.0f);
                    zvVar10.m(-4.0f);
                    zvVar10.f(8.0f);
                    zvVar10.m(2.0f);
                    zvVar10.b();
                    zvVar10.i(18.0f, 15.0f);
                    zvVar10.m(-2.0f);
                    zvVar10.g(6.0f, 13.0f);
                    zvVar10.m(2.0f);
                    zvVar10.g(4.0f, 15.0f);
                    zvVar10.m(-4.0f);
                    zvVar10.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    zvVar10.f(14.0f);
                    zvVar10.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    zvVar10.m(4.0f);
                    zvVar10.f(-2.0f);
                    zvVar10.b();
                    gj2.a(gj2Var6, zvVar10.a, lw5Var114);
                    lw5 lw5Var115 = new lw5(j4);
                    ArrayList arrayList18 = new ArrayList(32);
                    arrayList18.add(new xj4(18.0f, 11.5f));
                    arrayList18.add(new fk4(-1.0f, 0.0f));
                    arrayList18.add(new bk4(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
                    arrayList18.add(new bk4(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
                    gj2.a(gj2Var6, arrayList18, lw5Var115);
                    hj2VarB4 = gj2Var6.b();
                    zl7.d = hj2VarB4;
                }
                if (i5 == 2048) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                objK14 = z92Var.K();
                if (z21) {
                    final byte b111 = 2;
                    objK14 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b112 = b111;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b112) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK14);
                } else {
                    final byte b112 = 2;
                    objK14 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b113 = b112;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK14);
                }
                fg4 fg4Var112 = new fg4(strB112, hj2VarB4, true, (z72) objK14);
                String strB113 = ao2.B(R.string.browser_save_offline, z92Var);
                hj2 hj2VarA13 = dg8.a();
                if (i5 == 2048) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objK15 = z92Var.K();
                if (z22) {
                    final byte b113 = 3;
                    objK15 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b114 = b113;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b114) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK15);
                } else {
                    final byte b114 = 3;
                    objK15 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b115 = b114;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b115) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK15);
                }
                List listW2 = qp2.W(fg4Var, fg4Var2, fg4Var13, fg4Var14, fg4Var15, fg4Var16, fg4Var17, fg4Var18, fg4Var19, fg4Var110, fg4Var111, fg4Var112, new fg4(strB113, hj2VarA13, true, (z72) objK15));
                am3 am3VarC2 = g70.c(lr0.l, false);
                int iHashCode2 = Long.hashCode(z92Var.T);
                zl4 zl4VarL2 = z92Var.l();
                lq3 lq3VarD1 = he.d0(z92Var, iq3.k);
                xw0.c.getClass();
                z92Var.Z();
                if (z92Var.S) {
                    z92Var.k(i63.c0);
                } else {
                    z92Var.j0();
                }
                qu2.M(wz7.p, z92Var, am3VarC2);
                qu2.M(wz7.o, z92Var, zl4VarL2);
                qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode2));
                qu2.F(z92Var);
                qu2.M(wz7.n, z92Var, lq3VarD1);
                objK16 = z92Var.K();
                if (objK16 == wz7Var2) {
                    objK16 = new b8(ku3Var, (byte) 12);
                    z92Var.g0(objK16);
                }
                boolean z25 = z5;
                F(z, z25, (z72) objK16, z92Var, (i13 & 14) | 384 | ((i13 >> 9) & 112));
                boolean zBooleanValue2 = ((Boolean) ku3Var.getValue()).booleanValue();
                objK17 = z92Var.K();
                if (objK17 == wz7Var2) {
                    objK17 = new b8(ku3Var, (byte) 13);
                    z92Var.g0(objK17);
                }
                ea8.b(zBooleanValue2, (z72) objK17, ds3.e0(-1330305270, new z50(listW2, b), z92Var), z92Var, 432);
                z92Var.p(true);
                z7 = z25;
            } else {
                z92Var.Q();
                z7 = z5;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ob0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        uc0.E(z, z2, z3, fx3Var, z7, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 24576;
        z5 = z4;
        if ((i3 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z92Var.N(i3 & 1, z6)) {
            if (i7 != 0) {
                z5 = false;
            }
            objK = z92Var.K();
            wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = ip2.A(Boolean.FALSE);
                z92Var.g0(objK);
            }
            ku3Var = (ku3) objK;
            objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new e8(ku3Var, (byte) 7);
                z92Var.g0(objK2);
            }
            k82Var = (k82) objK2;
            if (z2) {
                i4 = R.string.browser_mobile;
            } else {
                i4 = R.string.browser_desktop;
            }
            String strB20 = ao2.B(i4, z92Var);
            hj2Var = uf8.a;
            if (hj2Var != null) {
                hj2VarB = hj2Var;
            } else {
                gj2 gj2Var7 = new gj2("Outlined.DesktopWindows", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i16 = dq6.a;
                lw5 lw5Var23 = new lw5(ps0.b);
                zv zvVar11 = new zv((byte) 2);
                zvVar11.i(21.0f, 2.0f);
                zvVar11.g(3.0f, 2.0f);
                zvVar11.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                zvVar11.m(12.0f);
                zvVar11.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                zvVar11.f(7.0f);
                zvVar11.m(2.0f);
                zvVar11.g(8.0f, 20.0f);
                zvVar11.m(2.0f);
                zvVar11.f(8.0f);
                zvVar11.m(-2.0f);
                zvVar11.f(-2.0f);
                zvVar11.m(-2.0f);
                zvVar11.f(7.0f);
                zvVar11.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                zvVar11.g(23.0f, 4.0f);
                zvVar11.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                zvVar11.b();
                zvVar11.i(21.0f, 16.0f);
                zvVar11.g(3.0f, 16.0f);
                zvVar11.g(3.0f, 4.0f);
                zvVar11.f(18.0f);
                zvVar11.m(12.0f);
                zvVar11.b();
                gj2.a(gj2Var7, zvVar11.a, lw5Var23);
                hj2VarB = gj2Var7.b();
                uf8.a = hj2VarB;
            }
            i5 = i3 & 7168;
            if (i5 == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            objK3 = z92Var.K();
            if (z8) {
                final byte b22 = 4;
                objK3 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b115 = b22;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK3);
            } else {
                final byte b23 = 4;
                objK3 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b115 = b23;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK3);
            }
            fg4 fg4Var20 = new fg4(strB20, hj2VarB, true, (z72) objK3);
            if (z3) {
                i6 = R.string.browser_reader_loading;
            } else {
                i6 = R.string.browser_reader;
            }
            String strB21 = ao2.B(i6, z92Var);
            hj2 hj2VarA14 = u88.a();
            boolean z26 = !z3;
            if (i5 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            objK4 = z92Var.K();
            if (z9) {
                final byte b24 = 5;
                objK4 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b115 = b24;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK4);
            } else {
                final byte b25 = 5;
                objK4 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b115 = b25;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK4);
            }
            fg4 fg4Var21 = new fg4(strB21, hj2VarA14, z26, (z72) objK4);
            String strB22 = ao2.B(R.string.browser_install_web_app, z92Var);
            hj2VarB2 = p58.a;
            if (hj2VarB2 != null) {
                gj2 gj2Var8 = new gj2("AutoMirrored.Outlined.AddToHomeScreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                int i17 = dq6.a;
                lw5 lw5Var24 = new lw5(ps0.b);
                zv zvVar12 = new zv((byte) 2);
                zvVar12.i(18.0f, 1.01f);
                zvVar12.g(8.0f, 1.0f);
                zvVar12.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                zvVar12.m(3.0f);
                zvVar12.f(2.0f);
                zvVar12.l(5.0f);
                zvVar12.f(10.0f);
                zvVar12.m(14.0f);
                zvVar12.e(8.0f);
                zvVar12.m(-1.0f);
                zvVar12.e(6.0f);
                zvVar12.m(3.0f);
                zvVar12.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                zvVar12.f(10.0f);
                zvVar12.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                zvVar12.l(3.0f);
                zvVar12.d(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
                zvVar12.b();
                zvVar12.i(10.0f, 15.0f);
                zvVar12.f(2.0f);
                zvVar12.l(8.0f);
                zvVar12.e(5.0f);
                zvVar12.m(2.0f);
                zvVar12.f(3.59f);
                zvVar12.g(3.0f, 15.59f);
                zvVar12.g(4.41f, 17.0f);
                zvVar12.g(10.0f, 11.41f);
                zvVar12.l(15.0f);
                zvVar12.b();
                gj2.a(gj2Var8, zvVar12.a, lw5Var24);
                hj2VarB2 = gj2Var8.b();
                p58.a = hj2VarB2;
            }
            if (i5 == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objK5 = z92Var.K();
            if (z10) {
                wz7Var2 = wz7Var;
                if (objK5 == wz7Var2) {
                }
                fg4 fg4Var113 = new fg4(strB22, hj2VarB2, true, (z72) objK5);
                String strB114 = ao2.B(R.string.browser_research_tabs, z92Var);
                hj2 hj2VarA15 = ev7.a();
                if (i5 == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objK6 = z92Var.K();
                if (z11) {
                    final byte b115 = 7;
                    objK6 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b116 = b115;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b116) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK6);
                } else {
                    final byte b116 = 7;
                    objK6 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b117 = b116;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b117) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK6);
                }
                int i18 = i3;
                fg4 fg4Var114 = new fg4(strB114, hj2VarA15, true, (z72) objK6);
                String strB115 = ao2.B(R.string.browser_translate_page, z92Var);
                hj2 hj2VarB9 = w88.b();
                if (i5 == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objK7 = z92Var.K();
                if (z12) {
                    final byte b117 = 8;
                    objK7 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b118 = b117;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b118) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK7);
                } else {
                    final byte b118 = 8;
                    objK7 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b119 = b118;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b119) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK7);
                }
                fg4 fg4Var115 = new fg4(strB115, hj2VarB9, true, (z72) objK7);
                String strB116 = ao2.B(R.string.browser_read_aloud, z92Var);
                hj2 hj2VarA16 = nb8.a();
                if (i5 == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objK8 = z92Var.K();
                z14 = z13;
                b = 9;
                if (z14) {
                    objK8 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b119 = b;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b119) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK8);
                } else {
                    objK8 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b119 = b;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b119) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK8);
                }
                fg4 fg4Var116 = new fg4(strB116, hj2VarA16, true, (z72) objK8);
                String strB117 = ao2.B(R.string.browser_stop_reading, z92Var);
                hj2 hj2VarA17 = z38.a();
                if (i5 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objK9 = z92Var.K();
                if (z15) {
                    final byte b119 = 10;
                    objK9 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1110 = b119;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b1110) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK9);
                } else {
                    final byte b1110 = 10;
                    objK9 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1111 = b1110;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b1111) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK9);
                }
                fg4 fg4Var117 = new fg4(strB117, hj2VarA17, true, (z72) objK9);
                String strB118 = ao2.B(R.string.browser_image_search, z92Var);
                hj2 hj2VarA18 = dl8.a();
                if (i5 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objK10 = z92Var.K();
                if (z16) {
                    final byte b1111 = 11;
                    objK10 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1112 = b1111;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b1112) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK10);
                } else {
                    final byte b1112 = 11;
                    objK10 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1113 = b1112;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var;
                            switch (b1113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK10);
                }
                fg4 fg4Var118 = new fg4(strB118, hj2VarA18, true, (z72) objK10);
                String strB119 = ao2.B(R.string.browser_show_qr, z92Var);
                hj2VarB3 = mm7.b;
                if (hj2VarB3 != null) {
                    gj2 gj2Var9 = new gj2("Outlined.QrCode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i19 = dq6.a;
                    long j5 = ps0.b;
                    lw5 lw5Var116 = new lw5(j5);
                    zv zvVar13 = new zv((byte) 2);
                    zvVar13.i(3.0f, 11.0f);
                    zvVar13.f(8.0f);
                    zvVar13.l(3.0f);
                    zvVar13.e(3.0f);
                    zvVar13.l(11.0f);
                    zvVar13.b();
                    zvVar13.i(5.0f, 5.0f);
                    zvVar13.f(4.0f);
                    zvVar13.m(4.0f);
                    zvVar13.e(5.0f);
                    zvVar13.l(5.0f);
                    zvVar13.b();
                    gj2.a(gj2Var9, zvVar13.a, lw5Var116);
                    lw5 lw5Var117 = new lw5(j5);
                    zv zvVar14 = new zv((byte) 2);
                    zvVar14.i(3.0f, 21.0f);
                    zvVar14.f(8.0f);
                    zvVar14.m(-8.0f);
                    zvVar14.e(3.0f);
                    zvVar14.l(21.0f);
                    zvVar14.b();
                    zvVar14.i(5.0f, 15.0f);
                    zvVar14.f(4.0f);
                    zvVar14.m(4.0f);
                    zvVar14.e(5.0f);
                    zvVar14.l(15.0f);
                    zvVar14.b();
                    gj2.a(gj2Var9, zvVar14.a, lw5Var117);
                    lw5 lw5Var118 = new lw5(j5);
                    zv zvVar15 = new zv((byte) 2);
                    zvVar15.i(13.0f, 3.0f);
                    zvVar15.m(8.0f);
                    zvVar15.f(8.0f);
                    zvVar15.l(3.0f);
                    zvVar15.e(13.0f);
                    zvVar15.b();
                    zvVar15.i(19.0f, 9.0f);
                    zvVar15.f(-4.0f);
                    zvVar15.l(5.0f);
                    zvVar15.f(4.0f);
                    zvVar15.l(9.0f);
                    zvVar15.b();
                    gj2.a(gj2Var9, zvVar15.a, lw5Var118);
                    lw5 lw5Var119 = new lw5(j5);
                    ArrayList arrayList19 = new ArrayList(32);
                    arrayList19.add(new xj4(19.0f, 19.0f));
                    arrayList19.add(new dk4(2.0f));
                    arrayList19.add(new jk4(2.0f));
                    arrayList19.add(new dk4(-2.0f));
                    tj4 tj4Var3 = tj4.c;
                    arrayList19.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList19, lw5Var119);
                    lw5 lw5Var25 = new lw5(j5);
                    ArrayList arrayList110 = new ArrayList(32);
                    arrayList110.add(new xj4(13.0f, 13.0f));
                    arrayList110.add(new dk4(2.0f));
                    arrayList110.add(new jk4(2.0f));
                    arrayList110.add(new dk4(-2.0f));
                    arrayList110.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList110, lw5Var25);
                    lw5 lw5Var26 = new lw5(j5);
                    ArrayList arrayList111 = new ArrayList(32);
                    arrayList111.add(new xj4(15.0f, 15.0f));
                    arrayList111.add(new dk4(2.0f));
                    arrayList111.add(new jk4(2.0f));
                    arrayList111.add(new dk4(-2.0f));
                    arrayList111.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList111, lw5Var26);
                    lw5 lw5Var27 = new lw5(j5);
                    ArrayList arrayList112 = new ArrayList(32);
                    arrayList112.add(new xj4(13.0f, 17.0f));
                    arrayList112.add(new dk4(2.0f));
                    arrayList112.add(new jk4(2.0f));
                    arrayList112.add(new dk4(-2.0f));
                    arrayList112.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList112, lw5Var27);
                    lw5 lw5Var1110 = new lw5(j5);
                    ArrayList arrayList113 = new ArrayList(32);
                    arrayList113.add(new xj4(15.0f, 19.0f));
                    arrayList113.add(new dk4(2.0f));
                    arrayList113.add(new jk4(2.0f));
                    arrayList113.add(new dk4(-2.0f));
                    arrayList113.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList113, lw5Var1110);
                    lw5 lw5Var1111 = new lw5(j5);
                    ArrayList arrayList114 = new ArrayList(32);
                    arrayList114.add(new xj4(17.0f, 17.0f));
                    arrayList114.add(new dk4(2.0f));
                    arrayList114.add(new jk4(2.0f));
                    arrayList114.add(new dk4(-2.0f));
                    arrayList114.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList114, lw5Var1111);
                    lw5 lw5Var1112 = new lw5(j5);
                    ArrayList arrayList115 = new ArrayList(32);
                    arrayList115.add(new xj4(17.0f, 13.0f));
                    arrayList115.add(new dk4(2.0f));
                    arrayList115.add(new jk4(2.0f));
                    arrayList115.add(new dk4(-2.0f));
                    arrayList115.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList115, lw5Var1112);
                    lw5 lw5Var1113 = new lw5(j5);
                    ArrayList arrayList116 = new ArrayList(32);
                    arrayList116.add(new xj4(19.0f, 15.0f));
                    arrayList116.add(new dk4(2.0f));
                    arrayList116.add(new jk4(2.0f));
                    arrayList116.add(new dk4(-2.0f));
                    arrayList116.add(tj4Var3);
                    gj2.a(gj2Var9, arrayList116, lw5Var1113);
                    hj2VarB3 = gj2Var9.b();
                    mm7.b = hj2VarB3;
                }
                if (i5 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                objK11 = z92Var.K();
                b2 = 12;
                if (z17) {
                    k82Var2 = k82Var;
                    objK11 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1113 = b2;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK11);
                } else {
                    k82Var2 = k82Var;
                    objK11 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1113 = b2;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK11);
                }
                fg4 fg4Var119 = new fg4(strB119, hj2VarB3, true, (z72) objK11);
                String strB1110 = ao2.B(R.string.browser_share, z92Var);
                hj2 hj2VarA19 = su7.a();
                if (i5 == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objK12 = z92Var.K();
                if (z18) {
                    final byte b26 = 0;
                    objK12 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1113 = b26;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK12);
                } else {
                    final byte b27 = 0;
                    objK12 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1113 = b27;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK12);
                }
                fg4 fg4Var1110 = new fg4(strB1110, hj2VarA19, true, (z72) objK12);
                String strB1111 = ao2.B(R.string.browser_open_external, z92Var);
                hj2 hj2VarB10 = x60.b();
                if (i5 == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                objK13 = z92Var.K();
                if (z19) {
                    z20 = true;
                    final byte c4 = 1 == true ? 1 : 0;
                    objK13 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1113 = c4;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK13);
                } else {
                    z20 = true;
                    final byte c5 = 1 == true ? 1 : 0;
                    objK13 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1113 = c5;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1113) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK13);
                }
                fg4 fg4Var1111 = new fg4(strB1111, hj2VarB10, z20, (z72) objK13);
                String strB1112 = ao2.B(R.string.browser_print, z92Var);
                hj2VarB4 = zl7.d;
                if (hj2VarB4 != null) {
                    gj2 gj2Var10 = new gj2("Outlined.Print", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i110 = dq6.a;
                    long j6 = ps0.b;
                    lw5 lw5Var1114 = new lw5(j6);
                    zv zvVar16 = new zv((byte) 2);
                    zvVar16.i(19.0f, 8.0f);
                    zvVar16.f(-1.0f);
                    zvVar16.g(18.0f, 3.0f);
                    zvVar16.g(6.0f, 3.0f);
                    zvVar16.m(5.0f);
                    zvVar16.g(5.0f, 8.0f);
                    zvVar16.d(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                    zvVar16.m(6.0f);
                    zvVar16.f(4.0f);
                    zvVar16.m(4.0f);
                    zvVar16.f(12.0f);
                    zvVar16.m(-4.0f);
                    zvVar16.f(4.0f);
                    zvVar16.m(-6.0f);
                    zvVar16.d(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                    zvVar16.b();
                    zvVar16.i(8.0f, 5.0f);
                    zvVar16.f(8.0f);
                    zvVar16.m(3.0f);
                    zvVar16.g(8.0f, 8.0f);
                    zvVar16.g(8.0f, 5.0f);
                    zvVar16.b();
                    zvVar16.i(16.0f, 17.0f);
                    zvVar16.m(2.0f);
                    zvVar16.g(8.0f, 19.0f);
                    zvVar16.m(-4.0f);
                    zvVar16.f(8.0f);
                    zvVar16.m(2.0f);
                    zvVar16.b();
                    zvVar16.i(18.0f, 15.0f);
                    zvVar16.m(-2.0f);
                    zvVar16.g(6.0f, 13.0f);
                    zvVar16.m(2.0f);
                    zvVar16.g(4.0f, 15.0f);
                    zvVar16.m(-4.0f);
                    zvVar16.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    zvVar16.f(14.0f);
                    zvVar16.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    zvVar16.m(4.0f);
                    zvVar16.f(-2.0f);
                    zvVar16.b();
                    gj2.a(gj2Var10, zvVar16.a, lw5Var1114);
                    lw5 lw5Var1115 = new lw5(j6);
                    ArrayList arrayList117 = new ArrayList(32);
                    arrayList117.add(new xj4(18.0f, 11.5f));
                    arrayList117.add(new fk4(-1.0f, 0.0f));
                    arrayList117.add(new bk4(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
                    arrayList117.add(new bk4(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
                    gj2.a(gj2Var10, arrayList117, lw5Var1115);
                    hj2VarB4 = gj2Var10.b();
                    zl7.d = hj2VarB4;
                }
                if (i5 == 2048) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                objK14 = z92Var.K();
                if (z21) {
                    final byte b1113 = 2;
                    objK14 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1114 = b1113;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1114) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK14);
                } else {
                    final byte b1114 = 2;
                    objK14 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1115 = b1114;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1115) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK14);
                }
                fg4 fg4Var1112 = new fg4(strB1112, hj2VarB4, true, (z72) objK14);
                String strB1113 = ao2.B(R.string.browser_save_offline, z92Var);
                hj2 hj2VarA110 = dg8.a();
                if (i5 == 2048) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objK15 = z92Var.K();
                if (z22) {
                    final byte b1115 = 3;
                    objK15 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1116 = b1115;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1116) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK15);
                } else {
                    final byte b1116 = 3;
                    objK15 = new z72() { // from class: com.aibrowser.runtime.mb0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b1117 = b1116;
                            nm6 nm6Var = nm6.a;
                            fx3 fx3Var2 = fx3Var;
                            k82 k82Var3 = k82Var2;
                            switch (b1117) {
                                case 0:
                                    k82Var3.A(fx3Var2.o);
                                    break;
                                case 1:
                                    k82Var3.A(fx3Var2.p);
                                    break;
                                case 2:
                                    k82Var3.A(fx3Var2.q);
                                    break;
                                case 3:
                                    k82Var3.A(fx3Var2.r);
                                    break;
                                case 4:
                                    k82Var3.A(fx3Var2.h);
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    k82Var3.A(fx3Var2.i);
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    k82Var3.A(fx3Var2.k);
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    k82Var3.A(fx3Var2.j);
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    k82Var3.A(fx3Var2.l);
                                    break;
                                case lo8.a /* 9 */:
                                    k82Var3.A(fx3Var2.m);
                                    break;
                                case lo8.b /* 10 */:
                                    k82Var3.A(fx3Var2.n);
                                    break;
                                case 11:
                                    k82Var3.A(fx3Var2.u);
                                    break;
                                default:
                                    k82Var3.A(fx3Var2.v);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK15);
                }
                List listW3 = qp2.W(fg4Var20, fg4Var21, fg4Var113, fg4Var114, fg4Var115, fg4Var116, fg4Var117, fg4Var118, fg4Var119, fg4Var1110, fg4Var1111, fg4Var1112, new fg4(strB1113, hj2VarA110, true, (z72) objK15));
                am3 am3VarC3 = g70.c(lr0.l, false);
                int iHashCode3 = Long.hashCode(z92Var.T);
                zl4 zl4VarL3 = z92Var.l();
                lq3 lq3VarD2 = he.d0(z92Var, iq3.k);
                xw0.c.getClass();
                z92Var.Z();
                if (z92Var.S) {
                    z92Var.k(i63.c0);
                } else {
                    z92Var.j0();
                }
                qu2.M(wz7.p, z92Var, am3VarC3);
                qu2.M(wz7.o, z92Var, zl4VarL3);
                qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode3));
                qu2.F(z92Var);
                qu2.M(wz7.n, z92Var, lq3VarD2);
                objK16 = z92Var.K();
                if (objK16 == wz7Var2) {
                    objK16 = new b8(ku3Var, (byte) 12);
                    z92Var.g0(objK16);
                }
                boolean z27 = z5;
                F(z, z27, (z72) objK16, z92Var, (i18 & 14) | 384 | ((i18 >> 9) & 112));
                boolean zBooleanValue3 = ((Boolean) ku3Var.getValue()).booleanValue();
                objK17 = z92Var.K();
                if (objK17 == wz7Var2) {
                    objK17 = new b8(ku3Var, (byte) 13);
                    z92Var.g0(objK17);
                }
                ea8.b(zBooleanValue3, (z72) objK17, ds3.e0(-1330305270, new z50(listW3, b), z92Var), z92Var, 432);
                z92Var.p(true);
                z7 = z27;
            } else {
                wz7Var2 = wz7Var;
            }
            final byte b120 = 6;
            objK5 = new z72() { // from class: com.aibrowser.runtime.mb0
                @Override // com.aibrowser.runtime.z72
                public final Object a() {
                    byte b1117 = b120;
                    nm6 nm6Var = nm6.a;
                    fx3 fx3Var2 = fx3Var;
                    k82 k82Var3 = k82Var;
                    switch (b1117) {
                        case 0:
                            k82Var3.A(fx3Var2.o);
                            break;
                        case 1:
                            k82Var3.A(fx3Var2.p);
                            break;
                        case 2:
                            k82Var3.A(fx3Var2.q);
                            break;
                        case 3:
                            k82Var3.A(fx3Var2.r);
                            break;
                        case 4:
                            k82Var3.A(fx3Var2.h);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            k82Var3.A(fx3Var2.i);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            k82Var3.A(fx3Var2.k);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            k82Var3.A(fx3Var2.j);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            k82Var3.A(fx3Var2.l);
                            break;
                        case lo8.a /* 9 */:
                            k82Var3.A(fx3Var2.m);
                            break;
                        case lo8.b /* 10 */:
                            k82Var3.A(fx3Var2.n);
                            break;
                        case 11:
                            k82Var3.A(fx3Var2.u);
                            break;
                        default:
                            k82Var3.A(fx3Var2.v);
                            break;
                    }
                    return nm6Var;
                }
            };
            z92Var.g0(objK5);
            fg4 fg4Var1113 = new fg4(strB22, hj2VarB2, true, (z72) objK5);
            String strB1114 = ao2.B(R.string.browser_research_tabs, z92Var);
            hj2 hj2VarA111 = ev7.a();
            if (i5 == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            objK6 = z92Var.K();
            if (z11) {
                final byte b1117 = 7;
                objK6 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b1118 = b1117;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b1118) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK6);
            } else {
                final byte b1118 = 7;
                objK6 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b1119 = b1118;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b1119) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK6);
            }
            int i111 = i3;
            fg4 fg4Var1114 = new fg4(strB1114, hj2VarA111, true, (z72) objK6);
            String strB1115 = ao2.B(R.string.browser_translate_page, z92Var);
            hj2 hj2VarB11 = w88.b();
            if (i5 == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            objK7 = z92Var.K();
            if (z12) {
                final byte b1119 = 8;
                objK7 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11110 = b1119;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11110) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK7);
            } else {
                final byte b11110 = 8;
                objK7 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11111 = b11110;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11111) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK7);
            }
            fg4 fg4Var1115 = new fg4(strB1115, hj2VarB11, true, (z72) objK7);
            String strB1116 = ao2.B(R.string.browser_read_aloud, z92Var);
            hj2 hj2VarA112 = nb8.a();
            if (i5 == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            objK8 = z92Var.K();
            z14 = z13;
            b = 9;
            if (z14) {
                objK8 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11111 = b;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11111) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK8);
            } else {
                objK8 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11111 = b;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11111) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK8);
            }
            fg4 fg4Var1116 = new fg4(strB1116, hj2VarA112, true, (z72) objK8);
            String strB1117 = ao2.B(R.string.browser_stop_reading, z92Var);
            hj2 hj2VarA113 = z38.a();
            if (i5 == 2048) {
                z15 = true;
            } else {
                z15 = false;
            }
            objK9 = z92Var.K();
            if (z15) {
                final byte b11111 = 10;
                objK9 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11112 = b11111;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11112) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK9);
            } else {
                final byte b11112 = 10;
                objK9 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11113 = b11112;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11113) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK9);
            }
            fg4 fg4Var1117 = new fg4(strB1117, hj2VarA113, true, (z72) objK9);
            String strB1118 = ao2.B(R.string.browser_image_search, z92Var);
            hj2 hj2VarA114 = dl8.a();
            if (i5 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            objK10 = z92Var.K();
            if (z16) {
                final byte b11113 = 11;
                objK10 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11114 = b11113;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11114) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK10);
            } else {
                final byte b11114 = 11;
                objK10 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11115 = b11114;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var;
                        switch (b11115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK10);
            }
            fg4 fg4Var1118 = new fg4(strB1118, hj2VarA114, true, (z72) objK10);
            String strB1119 = ao2.B(R.string.browser_show_qr, z92Var);
            hj2VarB3 = mm7.b;
            if (hj2VarB3 != null) {
                gj2 gj2Var11 = new gj2("Outlined.QrCode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i112 = dq6.a;
                long j7 = ps0.b;
                lw5 lw5Var1116 = new lw5(j7);
                zv zvVar17 = new zv((byte) 2);
                zvVar17.i(3.0f, 11.0f);
                zvVar17.f(8.0f);
                zvVar17.l(3.0f);
                zvVar17.e(3.0f);
                zvVar17.l(11.0f);
                zvVar17.b();
                zvVar17.i(5.0f, 5.0f);
                zvVar17.f(4.0f);
                zvVar17.m(4.0f);
                zvVar17.e(5.0f);
                zvVar17.l(5.0f);
                zvVar17.b();
                gj2.a(gj2Var11, zvVar17.a, lw5Var1116);
                lw5 lw5Var1117 = new lw5(j7);
                zv zvVar18 = new zv((byte) 2);
                zvVar18.i(3.0f, 21.0f);
                zvVar18.f(8.0f);
                zvVar18.m(-8.0f);
                zvVar18.e(3.0f);
                zvVar18.l(21.0f);
                zvVar18.b();
                zvVar18.i(5.0f, 15.0f);
                zvVar18.f(4.0f);
                zvVar18.m(4.0f);
                zvVar18.e(5.0f);
                zvVar18.l(15.0f);
                zvVar18.b();
                gj2.a(gj2Var11, zvVar18.a, lw5Var1117);
                lw5 lw5Var1118 = new lw5(j7);
                zv zvVar19 = new zv((byte) 2);
                zvVar19.i(13.0f, 3.0f);
                zvVar19.m(8.0f);
                zvVar19.f(8.0f);
                zvVar19.l(3.0f);
                zvVar19.e(13.0f);
                zvVar19.b();
                zvVar19.i(19.0f, 9.0f);
                zvVar19.f(-4.0f);
                zvVar19.l(5.0f);
                zvVar19.f(4.0f);
                zvVar19.l(9.0f);
                zvVar19.b();
                gj2.a(gj2Var11, zvVar19.a, lw5Var1118);
                lw5 lw5Var1119 = new lw5(j7);
                ArrayList arrayList118 = new ArrayList(32);
                arrayList118.add(new xj4(19.0f, 19.0f));
                arrayList118.add(new dk4(2.0f));
                arrayList118.add(new jk4(2.0f));
                arrayList118.add(new dk4(-2.0f));
                tj4 tj4Var4 = tj4.c;
                arrayList118.add(tj4Var4);
                gj2.a(gj2Var11, arrayList118, lw5Var1119);
                lw5 lw5Var28 = new lw5(j7);
                ArrayList arrayList119 = new ArrayList(32);
                arrayList119.add(new xj4(13.0f, 13.0f));
                arrayList119.add(new dk4(2.0f));
                arrayList119.add(new jk4(2.0f));
                arrayList119.add(new dk4(-2.0f));
                arrayList119.add(tj4Var4);
                gj2.a(gj2Var11, arrayList119, lw5Var28);
                lw5 lw5Var29 = new lw5(j7);
                ArrayList arrayList1110 = new ArrayList(32);
                arrayList1110.add(new xj4(15.0f, 15.0f));
                arrayList1110.add(new dk4(2.0f));
                arrayList1110.add(new jk4(2.0f));
                arrayList1110.add(new dk4(-2.0f));
                arrayList1110.add(tj4Var4);
                gj2.a(gj2Var11, arrayList1110, lw5Var29);
                lw5 lw5Var210 = new lw5(j7);
                ArrayList arrayList1111 = new ArrayList(32);
                arrayList1111.add(new xj4(13.0f, 17.0f));
                arrayList1111.add(new dk4(2.0f));
                arrayList1111.add(new jk4(2.0f));
                arrayList1111.add(new dk4(-2.0f));
                arrayList1111.add(tj4Var4);
                gj2.a(gj2Var11, arrayList1111, lw5Var210);
                lw5 lw5Var11110 = new lw5(j7);
                ArrayList arrayList1112 = new ArrayList(32);
                arrayList1112.add(new xj4(15.0f, 19.0f));
                arrayList1112.add(new dk4(2.0f));
                arrayList1112.add(new jk4(2.0f));
                arrayList1112.add(new dk4(-2.0f));
                arrayList1112.add(tj4Var4);
                gj2.a(gj2Var11, arrayList1112, lw5Var11110);
                lw5 lw5Var11111 = new lw5(j7);
                ArrayList arrayList1113 = new ArrayList(32);
                arrayList1113.add(new xj4(17.0f, 17.0f));
                arrayList1113.add(new dk4(2.0f));
                arrayList1113.add(new jk4(2.0f));
                arrayList1113.add(new dk4(-2.0f));
                arrayList1113.add(tj4Var4);
                gj2.a(gj2Var11, arrayList1113, lw5Var11111);
                lw5 lw5Var11112 = new lw5(j7);
                ArrayList arrayList1114 = new ArrayList(32);
                arrayList1114.add(new xj4(17.0f, 13.0f));
                arrayList1114.add(new dk4(2.0f));
                arrayList1114.add(new jk4(2.0f));
                arrayList1114.add(new dk4(-2.0f));
                arrayList1114.add(tj4Var4);
                gj2.a(gj2Var11, arrayList1114, lw5Var11112);
                lw5 lw5Var11113 = new lw5(j7);
                ArrayList arrayList1115 = new ArrayList(32);
                arrayList1115.add(new xj4(19.0f, 15.0f));
                arrayList1115.add(new dk4(2.0f));
                arrayList1115.add(new jk4(2.0f));
                arrayList1115.add(new dk4(-2.0f));
                arrayList1115.add(tj4Var4);
                gj2.a(gj2Var11, arrayList1115, lw5Var11113);
                hj2VarB3 = gj2Var11.b();
                mm7.b = hj2VarB3;
            }
            if (i5 == 2048) {
                z17 = true;
            } else {
                z17 = false;
            }
            objK11 = z92Var.K();
            b2 = 12;
            if (z17) {
                k82Var2 = k82Var;
                objK11 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11115 = b2;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK11);
            } else {
                k82Var2 = k82Var;
                objK11 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11115 = b2;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK11);
            }
            fg4 fg4Var1119 = new fg4(strB1119, hj2VarB3, true, (z72) objK11);
            String strB11110 = ao2.B(R.string.browser_share, z92Var);
            hj2 hj2VarA115 = su7.a();
            if (i5 == 2048) {
                z18 = true;
            } else {
                z18 = false;
            }
            objK12 = z92Var.K();
            if (z18) {
                final byte b28 = 0;
                objK12 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11115 = b28;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK12);
            } else {
                final byte b29 = 0;
                objK12 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11115 = b29;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK12);
            }
            fg4 fg4Var11110 = new fg4(strB11110, hj2VarA115, true, (z72) objK12);
            String strB11111 = ao2.B(R.string.browser_open_external, z92Var);
            hj2 hj2VarB12 = x60.b();
            if (i5 == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            objK13 = z92Var.K();
            if (z19) {
                z20 = true;
                final byte c6 = 1 == true ? 1 : 0;
                objK13 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11115 = c6;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK13);
            } else {
                z20 = true;
                final byte c7 = 1 == true ? 1 : 0;
                objK13 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11115 = c7;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11115) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK13);
            }
            fg4 fg4Var11111 = new fg4(strB11111, hj2VarB12, z20, (z72) objK13);
            String strB11112 = ao2.B(R.string.browser_print, z92Var);
            hj2VarB4 = zl7.d;
            if (hj2VarB4 != null) {
                gj2 gj2Var12 = new gj2("Outlined.Print", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i113 = dq6.a;
                long j8 = ps0.b;
                lw5 lw5Var11114 = new lw5(j8);
                zv zvVar110 = new zv((byte) 2);
                zvVar110.i(19.0f, 8.0f);
                zvVar110.f(-1.0f);
                zvVar110.g(18.0f, 3.0f);
                zvVar110.g(6.0f, 3.0f);
                zvVar110.m(5.0f);
                zvVar110.g(5.0f, 8.0f);
                zvVar110.d(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                zvVar110.m(6.0f);
                zvVar110.f(4.0f);
                zvVar110.m(4.0f);
                zvVar110.f(12.0f);
                zvVar110.m(-4.0f);
                zvVar110.f(4.0f);
                zvVar110.m(-6.0f);
                zvVar110.d(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                zvVar110.b();
                zvVar110.i(8.0f, 5.0f);
                zvVar110.f(8.0f);
                zvVar110.m(3.0f);
                zvVar110.g(8.0f, 8.0f);
                zvVar110.g(8.0f, 5.0f);
                zvVar110.b();
                zvVar110.i(16.0f, 17.0f);
                zvVar110.m(2.0f);
                zvVar110.g(8.0f, 19.0f);
                zvVar110.m(-4.0f);
                zvVar110.f(8.0f);
                zvVar110.m(2.0f);
                zvVar110.b();
                zvVar110.i(18.0f, 15.0f);
                zvVar110.m(-2.0f);
                zvVar110.g(6.0f, 13.0f);
                zvVar110.m(2.0f);
                zvVar110.g(4.0f, 15.0f);
                zvVar110.m(-4.0f);
                zvVar110.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                zvVar110.f(14.0f);
                zvVar110.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                zvVar110.m(4.0f);
                zvVar110.f(-2.0f);
                zvVar110.b();
                gj2.a(gj2Var12, zvVar110.a, lw5Var11114);
                lw5 lw5Var11115 = new lw5(j8);
                ArrayList arrayList1116 = new ArrayList(32);
                arrayList1116.add(new xj4(18.0f, 11.5f));
                arrayList1116.add(new fk4(-1.0f, 0.0f));
                arrayList1116.add(new bk4(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
                arrayList1116.add(new bk4(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
                gj2.a(gj2Var12, arrayList1116, lw5Var11115);
                hj2VarB4 = gj2Var12.b();
                zl7.d = hj2VarB4;
            }
            if (i5 == 2048) {
                z21 = true;
            } else {
                z21 = false;
            }
            objK14 = z92Var.K();
            if (z21) {
                final byte b11115 = 2;
                objK14 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11116 = b11115;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11116) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK14);
            } else {
                final byte b11116 = 2;
                objK14 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11117 = b11116;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11117) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK14);
            }
            fg4 fg4Var11112 = new fg4(strB11112, hj2VarB4, true, (z72) objK14);
            String strB11113 = ao2.B(R.string.browser_save_offline, z92Var);
            hj2 hj2VarA116 = dg8.a();
            if (i5 == 2048) {
                z22 = true;
            } else {
                z22 = false;
            }
            objK15 = z92Var.K();
            if (z22) {
                final byte b11117 = 3;
                objK15 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11118 = b11117;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11118) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK15);
            } else {
                final byte b11118 = 3;
                objK15 = new z72() { // from class: com.aibrowser.runtime.mb0
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b11119 = b11118;
                        nm6 nm6Var = nm6.a;
                        fx3 fx3Var2 = fx3Var;
                        k82 k82Var3 = k82Var2;
                        switch (b11119) {
                            case 0:
                                k82Var3.A(fx3Var2.o);
                                break;
                            case 1:
                                k82Var3.A(fx3Var2.p);
                                break;
                            case 2:
                                k82Var3.A(fx3Var2.q);
                                break;
                            case 3:
                                k82Var3.A(fx3Var2.r);
                                break;
                            case 4:
                                k82Var3.A(fx3Var2.h);
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                k82Var3.A(fx3Var2.i);
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                k82Var3.A(fx3Var2.k);
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                k82Var3.A(fx3Var2.j);
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                k82Var3.A(fx3Var2.l);
                                break;
                            case lo8.a /* 9 */:
                                k82Var3.A(fx3Var2.m);
                                break;
                            case lo8.b /* 10 */:
                                k82Var3.A(fx3Var2.n);
                                break;
                            case 11:
                                k82Var3.A(fx3Var2.u);
                                break;
                            default:
                                k82Var3.A(fx3Var2.v);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK15);
            }
            List listW4 = qp2.W(fg4Var20, fg4Var21, fg4Var1113, fg4Var1114, fg4Var1115, fg4Var1116, fg4Var1117, fg4Var1118, fg4Var1119, fg4Var11110, fg4Var11111, fg4Var11112, new fg4(strB11113, hj2VarA116, true, (z72) objK15));
            am3 am3VarC4 = g70.c(lr0.l, false);
            int iHashCode4 = Long.hashCode(z92Var.T);
            zl4 zl4VarL4 = z92Var.l();
            lq3 lq3VarD3 = he.d0(z92Var, iq3.k);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC4);
            qu2.M(wz7.o, z92Var, zl4VarL4);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode4));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD3);
            objK16 = z92Var.K();
            if (objK16 == wz7Var2) {
                objK16 = new b8(ku3Var, (byte) 12);
                z92Var.g0(objK16);
            }
            boolean z28 = z5;
            F(z, z28, (z72) objK16, z92Var, (i111 & 14) | 384 | ((i111 >> 9) & 112));
            boolean zBooleanValue4 = ((Boolean) ku3Var.getValue()).booleanValue();
            objK17 = z92Var.K();
            if (objK17 == wz7Var2) {
                objK17 = new b8(ku3Var, (byte) 13);
                z92Var.g0(objK17);
            }
            ea8.b(zBooleanValue4, (z72) objK17, ds3.e0(-1330305270, new z50(listW4, b), z92Var), z92Var, 432);
            z92Var.p(true);
            z7 = z28;
        } else {
            z92Var.Q();
            z7 = z5;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ob0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uc0.E(z, z2, z3, fx3Var, z7, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void F(boolean z, boolean z2, z72 z72Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(503995794);
        if ((i & 6) == 0) {
            i2 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.g(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(z72Var) ? 256 : 128;
        }
        if (!z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            z92Var.Q();
        } else if (z2) {
            z92Var.W(-666854796);
            y75.l(z72Var, null, z, null, null, null, fl7.q, z92Var, ((i2 >> 6) & 14) | 805306368 | ((i2 << 6) & 896), 506);
            z92Var.p(false);
        } else {
            z92Var.W(-666601557);
            ym7.a(z72Var, null, z, null, null, fl7.r, z92Var, ((i2 >> 6) & 14) | 1572864 | ((i2 << 6) & 896), 58);
            z92Var.p(false);
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nu(z, z2, z72Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:102:0x01af  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:116:0x021d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0227  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x013f  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0177  */
    /* JADX WARN: Code duplicated, block: B:97:0x017a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0192  */
    public static final void G(final m46 m46Var, final q90 q90Var, final fx3 fx3Var, final z72 z72Var, final boolean z, lq3 lq3Var, boolean z2, z92 z92Var, final int i, final int i2) {
        lq3 lq3Var2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        final boolean z5;
        s05 s05VarR;
        lq3 lq3Var3;
        boolean z6;
        wc0 wc0Var;
        String str;
        g11 g11Var;
        Object obj;
        boolean zF;
        Object objK;
        wz7 wz7Var;
        ku3 ku3Var;
        Object objK2;
        ku3 ku3Var2;
        boolean z7;
        boolean z8;
        ku3 ku3Var3;
        ku3 ku3Var4;
        Object q6Var;
        boolean zF2;
        Object objK3;
        mv0 mv0Var;
        mv0 mv0VarE0;
        int i5;
        boolean z9;
        Object objK4;
        boolean zF3;
        Object objK5;
        z92Var.X(-63409975);
        int i6 = (z92Var.h(m46Var) ? 4 : 2) | i | (z92Var.h(q90Var) ? 32 : 16) | (z92Var.f(fx3Var) ? 256 : 128);
        if ((i & 3072) == 0) {
            i6 |= z92Var.h(z72Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i6 |= z92Var.g(z) ? 16384 : 8192;
        }
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 = i6 | 196608;
            lq3Var2 = lq3Var;
        } else {
            lq3Var2 = lq3Var;
            i3 = i6 | (z92Var.f(lq3Var2) ? 131072 : 65536);
        }
        int i8 = i2 & 64;
        if (i8 == 0) {
            if ((1572864 & i) == 0) {
                z3 = z2;
                i3 |= z92Var.g(z3) ? 1048576 : 524288;
            }
            i4 = i3;
            if ((599187 & i4) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i4 & 1, z4)) {
                if (i7 != 0) {
                    lq3Var3 = iq3.k;
                } else {
                    lq3Var3 = lq3Var2;
                }
                if (i8 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                wc0Var = m46Var.b;
                str = m46Var.c;
                g11Var = null;
                if (wc0Var != null) {
                    obj = wc0Var.a;
                } else {
                    obj = null;
                }
                zF = z92Var.f(obj);
                objK = z92Var.K();
                wz7Var = dx0.a;
                if (zF || objK == wz7Var) {
                    objK = ip2.A(new bb6(6, 0L, str));
                    z92Var.g0(objK);
                }
                ku3Var = (ku3) objK;
                objK2 = z92Var.K();
                if (objK2 == wz7Var) {
                    objK2 = ip2.A(Boolean.FALSE);
                    z92Var.g0(objK2);
                }
                ku3Var2 = (ku3) objK2;
                boolean zF4 = z92Var.f(ku3Var);
                if ((i4 & 14) != 4 || z92Var.h(m46Var)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | zF4;
                Object objK6 = z92Var.K();
                if (!z8 || objK6 == wz7Var) {
                    ku3Var3 = ku3Var;
                    ku3Var4 = ku3Var2;
                    q6Var = new q6(m46Var, ku3Var3, ku3Var4, g11Var, (byte) 3);
                    z92Var.g0(q6Var);
                } else {
                    ku3Var3 = ku3Var;
                    ku3Var4 = ku3Var2;
                    q6Var = objK6;
                }
                rl3.i((o82) q6Var, z92Var, str);
                bb6 bb6Var = (bb6) ku3Var3.getValue();
                lq3 lq3Var4 = lq3Var3;
                lq3 lq3VarY0 = lq3Var4.y0(qt5.a);
                zF2 = z92Var.f(ku3Var3);
                objK3 = z92Var.K();
                if (zF2 || objK3 == wz7Var) {
                    objK3 = new v(ku3Var4, ku3Var3, (byte) 19);
                    z92Var.g0(objK3);
                }
                lq3 lq3VarN0 = he.n0(b91.L(lq3VarY0, (k82) objK3), "browser_address");
                aa5 aa5VarA = ba5.a(28.0f);
                if (z) {
                    z92Var.W(-807373656);
                    mv0VarE0 = ds3.e0(918343346, new jb0(fx3Var), z92Var);
                    z92Var.p(false);
                } else {
                    if (z6) {
                        z92Var.W(-807371481);
                        mv0VarE0 = ds3.e0(-1663567767, new wa0(q90Var, fx3Var, (byte) 12), z92Var);
                        z92Var.p(false);
                    } else {
                        z92Var.W(741369396);
                        z92Var.p(false);
                        mv0Var = null;
                    }
                    x03 x03Var = new x03(2, 119);
                    i5 = i4 & 896;
                    if (i5 == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objK4 = z92Var.K();
                    if (z9 || objK4 == wz7Var) {
                        objK4 = new f0(fx3Var, (byte) 18);
                        z92Var.g0(objK4);
                    }
                    v03 v03Var = new v03((k82) objK4, null, null, 61);
                    zF3 = z92Var.f(ku3Var3) | (i5 == 256);
                    objK5 = z92Var.K();
                    if (zF3 || objK5 == wz7Var) {
                        objK5 = new v(fx3Var, ku3Var3, (byte) 20);
                        z92Var.g0(objK5);
                    }
                    ao2.c(bb6Var, (k82) objK5, lq3VarN0, false, null, fl7.l, ds3.e0(1113696625, new wa0(z72Var, q90Var, (byte) 13), z92Var), mv0Var, null, x03Var, v03Var, true, 0, 0, aa5VarA, null, z92Var, 113246208);
                    lq3Var2 = lq3Var4;
                    z5 = z6;
                }
                mv0Var = mv0VarE0;
                x03 x03Var2 = new x03(2, 119);
                i5 = i4 & 896;
                if (i5 == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objK4 = z92Var.K();
                if (z9) {
                    objK4 = new f0(fx3Var, (byte) 18);
                    z92Var.g0(objK4);
                } else {
                    objK4 = new f0(fx3Var, (byte) 18);
                    z92Var.g0(objK4);
                }
                v03 v03Var2 = new v03((k82) objK4, null, null, 61);
                zF3 = z92Var.f(ku3Var3) | (i5 == 256);
                objK5 = z92Var.K();
                if (zF3) {
                    objK5 = new v(fx3Var, ku3Var3, (byte) 20);
                    z92Var.g0(objK5);
                } else {
                    objK5 = new v(fx3Var, ku3Var3, (byte) 20);
                    z92Var.g0(objK5);
                }
                ao2.c(bb6Var, (k82) objK5, lq3VarN0, false, null, fl7.l, ds3.e0(1113696625, new wa0(z72Var, q90Var, (byte) 13), z92Var), mv0Var, null, x03Var2, v03Var2, true, 0, 0, aa5VarA, null, z92Var, 113246208);
                lq3Var2 = lq3Var4;
                z5 = z6;
            } else {
                z92Var.Q();
                z5 = z3;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                final lq3 lq3Var5 = lq3Var2;
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.kb0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        uc0.G(m46Var, q90Var, fx3Var, z72Var, z, lq3Var5, z5, (z92) obj2, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        z3 = z2;
        i4 = i3;
        if ((599187 & i4) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z92Var.N(i4 & 1, z4)) {
            if (i7 != 0) {
                lq3Var3 = iq3.k;
            } else {
                lq3Var3 = lq3Var2;
            }
            if (i8 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            wc0Var = m46Var.b;
            str = m46Var.c;
            g11Var = null;
            if (wc0Var != null) {
                obj = wc0Var.a;
            } else {
                obj = null;
            }
            zF = z92Var.f(obj);
            objK = z92Var.K();
            wz7Var = dx0.a;
            if (zF) {
                objK = ip2.A(new bb6(6, 0L, str));
                z92Var.g0(objK);
            } else {
                objK = ip2.A(new bb6(6, 0L, str));
                z92Var.g0(objK);
            }
            ku3Var = (ku3) objK;
            objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = ip2.A(Boolean.FALSE);
                z92Var.g0(objK2);
            }
            ku3Var2 = (ku3) objK2;
            boolean zF5 = z92Var.f(ku3Var);
            if ((i4 & 14) != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            z8 = z7 | zF5;
            Object objK7 = z92Var.K();
            if (z8) {
                ku3Var3 = ku3Var;
                ku3Var4 = ku3Var2;
                q6Var = new q6(m46Var, ku3Var3, ku3Var4, g11Var, (byte) 3);
                z92Var.g0(q6Var);
            } else {
                ku3Var3 = ku3Var;
                ku3Var4 = ku3Var2;
                q6Var = new q6(m46Var, ku3Var3, ku3Var4, g11Var, (byte) 3);
                z92Var.g0(q6Var);
            }
            rl3.i((o82) q6Var, z92Var, str);
            bb6 bb6Var2 = (bb6) ku3Var3.getValue();
            lq3 lq3Var6 = lq3Var3;
            lq3 lq3VarY1 = lq3Var6.y0(qt5.a);
            zF2 = z92Var.f(ku3Var3);
            objK3 = z92Var.K();
            if (zF2) {
                objK3 = new v(ku3Var4, ku3Var3, (byte) 19);
                z92Var.g0(objK3);
            } else {
                objK3 = new v(ku3Var4, ku3Var3, (byte) 19);
                z92Var.g0(objK3);
            }
            lq3 lq3VarN1 = he.n0(b91.L(lq3VarY1, (k82) objK3), "browser_address");
            aa5 aa5VarA2 = ba5.a(28.0f);
            if (z) {
                z92Var.W(-807373656);
                mv0VarE0 = ds3.e0(918343346, new jb0(fx3Var), z92Var);
                z92Var.p(false);
            } else {
                if (z6) {
                    z92Var.W(-807371481);
                    mv0VarE0 = ds3.e0(-1663567767, new wa0(q90Var, fx3Var, (byte) 12), z92Var);
                    z92Var.p(false);
                } else {
                    z92Var.W(741369396);
                    z92Var.p(false);
                    mv0Var = null;
                }
                x03 x03Var3 = new x03(2, 119);
                i5 = i4 & 896;
                if (i5 == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objK4 = z92Var.K();
                if (z9) {
                    objK4 = new f0(fx3Var, (byte) 18);
                    z92Var.g0(objK4);
                } else {
                    objK4 = new f0(fx3Var, (byte) 18);
                    z92Var.g0(objK4);
                }
                v03 v03Var3 = new v03((k82) objK4, null, null, 61);
                zF3 = z92Var.f(ku3Var3) | (i5 == 256);
                objK5 = z92Var.K();
                if (zF3) {
                    objK5 = new v(fx3Var, ku3Var3, (byte) 20);
                    z92Var.g0(objK5);
                } else {
                    objK5 = new v(fx3Var, ku3Var3, (byte) 20);
                    z92Var.g0(objK5);
                }
                ao2.c(bb6Var2, (k82) objK5, lq3VarN1, false, null, fl7.l, ds3.e0(1113696625, new wa0(z72Var, q90Var, (byte) 13), z92Var), mv0Var, null, x03Var3, v03Var3, true, 0, 0, aa5VarA2, null, z92Var, 113246208);
                lq3Var2 = lq3Var6;
                z5 = z6;
            }
            mv0Var = mv0VarE0;
            x03 x03Var4 = new x03(2, 119);
            i5 = i4 & 896;
            if (i5 == 256) {
                z9 = true;
            } else {
                z9 = false;
            }
            objK4 = z92Var.K();
            if (z9) {
                objK4 = new f0(fx3Var, (byte) 18);
                z92Var.g0(objK4);
            } else {
                objK4 = new f0(fx3Var, (byte) 18);
                z92Var.g0(objK4);
            }
            v03 v03Var4 = new v03((k82) objK4, null, null, 61);
            zF3 = z92Var.f(ku3Var3) | (i5 == 256);
            objK5 = z92Var.K();
            if (zF3) {
                objK5 = new v(fx3Var, ku3Var3, (byte) 20);
                z92Var.g0(objK5);
            } else {
                objK5 = new v(fx3Var, ku3Var3, (byte) 20);
                z92Var.g0(objK5);
            }
            ao2.c(bb6Var2, (k82) objK5, lq3VarN1, false, null, fl7.l, ds3.e0(1113696625, new wa0(z72Var, q90Var, (byte) 13), z92Var), mv0Var, null, x03Var4, v03Var4, true, 0, 0, aa5VarA2, null, z92Var, 113246208);
            lq3Var2 = lq3Var6;
            z5 = z6;
        } else {
            z92Var.Q();
            z5 = z3;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            final lq3 lq3Var7 = lq3Var2;
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.kb0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    uc0.G(m46Var, q90Var, fx3Var, z72Var, z, lq3Var7, z5, (z92) obj2, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void H(hj2 hj2Var, String str, String str2, z92 z92Var, int i) {
        z92Var.X(-988641015);
        byte b = 2;
        int i2 = i | (z92Var.f(hj2Var) ? 4 : 2) | (z92Var.f(str) ? 32 : 16) | (z92Var.f(str2) ? 256 : 128);
        byte b2 = 1;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            vp8.a(ds3.e0(798445291, new o80(str, b2), z92Var), null, ds3.e0(182215368, new o80(str2, b), z92Var), ds3.e0(1408461159, new p80(hj2Var, b2), z92Var), null, null, z92Var, 27654, 486);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 6, i, (Object) hj2Var, (Object) str, (Object) str2);
        }
    }

    public static final void I(int i, z92 z92Var, int i2) {
        z92Var.X(201028807);
        int i3 = i2 | (z92Var.d(i) ? 4 : 2);
        if (z92Var.N(i3 & 1, (i3 & 3) != 2)) {
            mb6.b(ao2.B(i, z92Var), null, ((us0) z92Var.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).l, z92Var, 0, 0, 131066);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new va0(i, i2, (byte) 0);
        }
    }

    public static final void J(final int i, final k82 k82Var, z92 z92Var, final String str, final boolean z, final boolean z2) {
        int i2;
        z92Var.X(1167749500);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(k82Var) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            vp8.a(ds3.e0(-1669781030, new o80(str, (byte) 3), z92Var), null, null, null, ds3.e0(-608561377, new o82() { // from class: com.aibrowser.runtime.xa0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    z92 z92Var2 = (z92) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (z92Var2.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                        j36.a(z, k82Var, null, z2, null, z92Var2, 0, 108);
                    } else {
                        z92Var2.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), null, z92Var, 196614, 478);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ya0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uc0.J(hw2.z(i | 1), k82Var, (z92) obj, str, z, z2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void K(z72 z72Var, z72 z72Var2, z92 z92Var, int i) {
        z92Var.X(202830046);
        int i2 = (z92Var.h(z72Var) ? 4 : 2) | i | (z92Var.h(z72Var2) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            q26.a(he.n0(qt5.a, "browser_recovery"), null, ((us0) z92Var.j(ws0.a)).H, 0L, 0.0f, 0.0f, ds3.e0(1204625699, new za0(z72Var, z72Var2), z92Var), z92Var, 12582918, 122);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new za0(z72Var, z72Var2, i);
        }
    }

    public static final void L(m46 m46Var, q90 q90Var, fx3 fx3Var, yb0 yb0Var, z72 z72Var, z72 z72Var2, z92 z92Var, int i) {
        String str;
        z92 z92Var2 = z92Var;
        z92Var2.X(299343350);
        int i2 = i | (z92Var2.h(m46Var) ? 4 : 2) | (z92Var2.h(q90Var) ? 32 : 16) | (z92Var2.f(fx3Var) ? 256 : 128) | (z92Var2.h(yb0Var) ? 2048 : 1024) | (z92Var2.h(z72Var) ? 16384 : 8192);
        byte b = 0;
        byte b2 = 1;
        if (z92Var2.N(i2 & 1, (74899 & i2) != 74898)) {
            zy1 zy1Var = qt5.a;
            la5 la5VarA = ka5.a(ds3.e, lr0.v, z92Var2, 54);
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
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            ym7.a(fx3Var.c, null, q90Var.e, null, null, fl7.o, z92Var2, 1572864, 58);
            ym7.a(fx3Var.d, null, q90Var.f, null, null, fl7.p, z92Var, 1572864, 58);
            ym7.a(q90Var.d ? fx3Var.f : fx3Var.e, null, false, null, null, ds3.e0(-1068783248, new lb0(q90Var, b), z92Var), z92Var, 1572864, 62);
            ym7.a(z72Var, null, false, null, null, ds3.e0(1143632689, new wa0(m46Var, q90Var, (byte) 14), z92Var), z92Var, ((i2 >> 12) & 14) | 1572864, 62);
            n8 n8Var = fx3Var.g;
            wc0 wc0Var = m46Var.b;
            ym7.a(n8Var, null, (wc0Var == null || wc0Var.g || qp2.o(wc0Var.b, "about:blank")) ? false : true, null, null, ds3.e0(-938918670, new cb0(m46Var, b2), z92Var), z92Var, 1572864, 58);
            y75.i(yb0Var, null, false, ba5.a, null, null, null, ds3.e0(-1309777204, new ib0(m46Var, b2), z92Var), z92Var, ((i2 >> 9) & 14) | 805306368, 502);
            wc0 wc0Var2 = m46Var.b;
            E((wc0Var2 == null || (str = wc0Var2.b) == null || !T(str)) ? false : true, q90Var.g, m46Var.h, fx3Var, false, z92Var, (i2 << 3) & 7168, 16);
            u(z72Var2, true, f88.a(), R.string.browser_menu, z92Var, 54);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new db0(m46Var, q90Var, fx3Var, yb0Var, z72Var, z72Var2, i, (byte) 2);
        }
    }

    public static final void M(zs5 zs5Var, uk ukVar, r46 r46Var, z92 z92Var, int i) {
        int i2;
        zs5 zs5Var2;
        uk ukVar2;
        r46 r46Var2;
        List listV;
        z92Var.X(-1086024434);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(zs5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? z92Var.f(ukVar) : z92Var.h(ukVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var.f(r46Var) : z92Var.h(r46Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            Set set = zs5Var.c;
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int iOrdinal = ((ys5) it.next()).ordinal();
                if (iOrdinal == 0) {
                    listV = qp2.V("android.permission.CAMERA");
                } else if (iOrdinal == 1) {
                    listV = qp2.V("android.permission.RECORD_AUDIO");
                } else {
                    if (iOrdinal != 2) {
                        bv1.p();
                        return;
                    }
                    listV = qp2.W("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
                }
                ns0.s0(arrayList, listV);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            String strB = ao2.B(R.string.browser_site_permission_camera, z92Var);
            if (!set.contains(ys5.k)) {
                strB = null;
            }
            String strB2 = ao2.B(R.string.browser_site_permission_microphone, z92Var);
            if (!set.contains(ys5.l)) {
                strB2 = null;
            }
            String strL0 = is0.L0(ix.I0(new String[]{strB, strB2, set.contains(ys5.m) ? ao2.B(R.string.browser_site_permission_location, z92Var) : null}), null, null, null, null, 63);
            int i3 = i2 & 112;
            int i4 = i2 & 896;
            boolean zH = z92Var.h(zs5Var) | (i3 == 32 || ((i2 & 64) != 0 && z92Var.h(ukVar))) | (i4 == 256 || ((i2 & 512) != 0 && z92Var.h(r46Var)));
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new p6((Object) zs5Var, (Object) ukVar, (Object) r46Var, (byte) 9);
                z92Var.g0(objK);
            }
            k82 k82Var = (k82) objK;
            k82Var.getClass();
            g84 g84VarB = h84.b(new g5((byte) 0), null, k82Var, z92Var, 0, 2);
            boolean zH2 = z92Var.h(zs5Var) | (i3 == 32 || ((i2 & 64) != 0 && z92Var.h(ukVar))) | (i4 == 256 || ((i2 & 512) != 0 && z92Var.h(r46Var)));
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                objK2 = new zb0(ukVar, zs5Var, r46Var, (byte) 0);
                z92Var.g0(objK2);
            }
            ukVar2 = ukVar;
            zs5Var2 = zs5Var;
            r46Var2 = r46Var;
            ea8.a((z72) objK2, ds3.e0(-1942051772, new k8(g84VarB, strArr, ukVar, zs5Var, r46Var), z92Var), null, ds3.e0(157686658, new g8(ukVar2, zs5Var2, r46Var2, (byte) 7), z92Var), fl7.h, ds3.e0(-2037542208, new wa0(zs5Var2, strL0, (byte) 15), z92Var), z92Var, 224304, 4);
        } else {
            zs5Var2 = zs5Var;
            ukVar2 = ukVar;
            r46Var2 = r46Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa((byte) 7, i, (Object) zs5Var2, (Object) ukVar2, (Object) r46Var2);
        }
    }

    public static final void N(h55 h55Var, boolean z, at5 at5Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(1616087106);
        int i2 = i | (z92Var2.h(h55Var) ? 4 : 2) | (z92Var2.g(z) ? 32 : 16) | (z92Var2.f(at5Var) ? 256 : 128);
        if (z92Var2.N(i2 & 1, (i2 & 147) != 146)) {
            hm7.a(ds3.Y(iq3.k, 0.0f, 8.0f, 1), 0.0f, 0L, z92Var, 6, 6);
            y75.l(at5Var.c, null, z && !h55Var.e.c(), null, null, null, fl7.t, z92Var, 805306368, 506);
            z92Var2 = z92Var;
            String strB = ao2.B(R.string.browser_protection_block_trackers, z92Var2);
            boolean z2 = h55Var.b;
            boolean z3 = h55Var.d;
            J((i2 << 3) & 896, at5Var.a, z92Var2, strB, z2, z);
            J(0, at5Var.b, z92Var2, ao2.B(R.string.browser_protection_block_third_party_cookies, z92Var2), h55Var.c, z && z3);
            if (z3) {
                z92Var2.W(-1731446112);
            } else {
                z92Var2.W(-1718423349);
                I(R.string.browser_protection_all_cookies_blocked, z92Var2, 0);
            }
            z92Var2.p(false);
            if (z) {
                z92Var2.W(-1731351872);
            } else {
                z92Var2.W(-1718420247);
                I(R.string.browser_protection_private_read_only, z92Var2, 0);
            }
            z92Var2.p(false);
            I(R.string.browser_protection_reload_notice, z92Var2, 0);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new q80(h55Var, z, at5Var, i, (byte) 1);
        }
    }

    public static final void O(q90 q90Var, h55 h55Var, boolean z, at5 at5Var, z72 z72Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(1313510616);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(q90Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(h55Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(at5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(z72Var) ? 16384 : 8192;
        }
        int i3 = i2;
        if (z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
            String host = h55Var != null ? h55Var.a : null;
            if (host == null) {
                z92Var.W(-651994125);
                host = Uri.parse(q90Var.a).getHost();
                if (host == null) {
                    host = "";
                }
                if (j06.o0(host)) {
                    host = ao2.B(R.string.browser_local_page, z92Var);
                }
            } else {
                z92Var.W(-436676173);
            }
            z92Var.p(false);
            ea8.c(z72Var, ds3.e0(-1084746101, new ic0(host, h55Var, q90Var, z, at5Var), z92Var), z92Var, ((i3 >> 12) & 14) | 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new bu(q90Var, h55Var, z, at5Var, z72Var, i, (byte) 2);
        }
    }

    public static final void P(wc0 wc0Var, String str, boolean z, k36 k36Var, z92 z92Var, int i) {
        z92Var.X(1731172608);
        int i2 = i | (z92Var.h(wc0Var) ? 4 : 2) | (z92Var.f(str) ? 32 : 16) | (z92Var.g(z) ? 256 : 128) | (z92Var.f(k36Var) ? 2048 : 1024);
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            boolean zH = z92Var.h(wc0Var) | ((i2 & 7168) == 2048);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new qa0(k36Var, wc0Var, (byte) 3);
                z92Var.g0(objK);
            }
            b91.i((z72) objK, qt5.a, false, null, null, null, ds3.e0(546760194, new kc0(str, wc0Var, z, k36Var), z92Var), z92Var, 12582960);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new h8(wc0Var, str, z, k36Var, i);
        }
    }

    public static final void Q(m46 m46Var, k36 k36Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(943834600);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(m46Var) : z92Var.h(m46Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(k36Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            ea8.c(k36Var.a, ds3.e0(-218710309, new cc0(m46Var, k36Var, b2), z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new eu(b, i, m46Var, k36Var);
        }
    }

    public static final gh4 R(Context context) {
        File file = new File(context.getCacheDir(), "camera-uploads");
        file.mkdirs();
        if (!file.isDirectory()) {
            lw.n("Camera upload directory is unavailable.");
            return null;
        }
        File file2 = new File(file, "capture-" + UUID.randomUUID() + ".jpg");
        if (!file2.createNewFile()) {
            lw.n("Could not allocate a camera upload file.");
            return null;
        }
        return new gh4(file2, FileProvider.c(context, context.getPackageName() + ".fileprovider", file2));
    }

    public static final PictureInPictureParams S(View view) {
        int width = view.getWidth();
        if (width < 1) {
            width = 1;
        }
        int height = view.getHeight();
        if (height < 1) {
            height = 1;
        }
        Rational rational = new Rational(width, height);
        float fFloatValue = rational.floatValue();
        if (fFloatValue < 0.42f) {
            rational = new Rational(1, 2);
        } else if (fFloatValue > 2.39f) {
            rational = new Rational(239, 100);
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        PictureInPictureParams.Builder aspectRatio = new PictureInPictureParams.Builder().setAspectRatio(rational);
        if (rect.isEmpty()) {
            rect = null;
        }
        PictureInPictureParams.Builder sourceRectHint = aspectRatio.setSourceRectHint(rect);
        if (Build.VERSION.SDK_INT >= 31) {
            sourceRectHint.setAutoEnterEnabled(true);
        }
        PictureInPictureParams pictureInPictureParamsBuild = sourceRectHint.build();
        pictureInPictureParamsBuild.getClass();
        return pictureInPictureParamsBuild;
    }

    public static final boolean T(String str) {
        return q06.c0(str, "http://", false) || q06.c0(str, "https://", false);
    }

    public static final boolean U(Context context, String str, g84 g84Var) {
        Object a65Var;
        String lowerCase;
        try {
            Uri uri = Uri.parse(str);
            Set set = a;
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (!is0.y0(set, lowerCase)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Intent intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE");
            intentAddCategory.getClass();
            Intent intentCreateChooser = Intent.createChooser(intentAddCategory, context.getString(R.string.browser_external_chooser));
            intentCreateChooser.getClass();
            g84Var.a(intentCreateChooser);
            a65Var = nm6.a;
            return !(a65Var instanceof a65);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
    }

    public static final String V(hg4 hg4Var) {
        int iOrdinal = hg4Var.ordinal();
        if (iOrdinal == 0) {
            return "HTTPS";
        }
        if (iOrdinal == 1) {
            return "HTTP";
        }
        if (iOrdinal == 2) {
            return "LOCAL";
        }
        if (iOrdinal == 3) {
            return "—";
        }
        bv1.p();
        return null;
    }

    public static final boolean W(Context context, String str, String str2, g84 g84Var) {
        Object a65Var;
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", str2);
            intent.putExtra("android.intent.extra.TEXT", str);
            Intent intentCreateChooser = Intent.createChooser(intent, context.getString(R.string.browser_share_chooser));
            intentCreateChooser.getClass();
            g84Var.a(intentCreateChooser);
            a65Var = nm6.a;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        return !(a65Var instanceof a65);
    }

    public static final void a(fx3 fx3Var, z92 z92Var, int i) {
        z92Var.X(183860185);
        int i2 = (z92Var.f(fx3Var) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, iq3.k);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            ym7.a(fx3Var.s, null, false, null, null, fl7.m, z92Var, 1572864, 62);
            ym7.a(fx3Var.t, null, false, null, null, fl7.n, z92Var, 1572864, 62);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new jb0(fx3Var, i);
        }
    }

    public static final void b(m46 m46Var, q90 q90Var, uk ukVar, oa0 oa0Var, av5 av5Var, boolean z, z92 z92Var, int i) {
        int i2;
        q90 q90Var2;
        oa0 oa0Var2;
        boolean z2;
        z92Var.X(1607980103);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(m46Var) : z92Var.h(m46Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 16;
        if ((i & 48) == 0) {
            q90Var2 = q90Var;
            i2 |= z92Var.h(q90Var2) ? 32 : 16;
        } else {
            q90Var2 = q90Var;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var.f(ukVar) : z92Var.h(ukVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            oa0Var2 = oa0Var;
            i2 |= z92Var.f(oa0Var2) ? 2048 : 1024;
        } else {
            oa0Var2 = oa0Var;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.f(av5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            z2 = z;
            i2 |= z92Var.g(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
            hw2.b(null, null, null, ds3.e0(-432656191, new ik3(av5Var, b), z92Var), null, 0, 0L, 0L, null, ds3.e0(-348598824, new ic0(m46Var, q90Var2, ukVar, oa0Var2, z2), z92Var), z92Var, 805309440, 503);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g30(m46Var, q90Var, ukVar, oa0Var, av5Var, z, i);
        }
    }

    public static final void c(w80 w80Var, z92 z92Var, int i) {
        z92Var.X(-322059858);
        int i2 = (z92Var.f(w80Var) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            q26.a(qt5.c(qt5.l(256.0f), 1.0f), null, ((us0) z92Var.j(ws0.a)).I, 0L, 0.0f, 0.0f, ds3.e0(95962995, new jc0(w80Var), z92Var), z92Var, 12582918, 122);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new jc0(w80Var, i);
        }
    }

    public static final void d(uk ukVar, z92 z92Var, int i) {
        z92Var.X(199424881);
        int i2 = (z92Var.f(ukVar) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            od3 od3Var = (od3) z92Var.j(ch3.a);
            boolean zH = z92Var.h(od3Var) | ((i2 & 14) == 4);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new v(ukVar, od3Var, (byte) 23);
                z92Var.g0(objK);
            }
            rl3.g(ukVar, od3Var, (k82) objK, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(ukVar, i, (byte) 15);
        }
    }

    public static final void e(String str, m46 m46Var, cp cpVar, av5 av5Var, w80 w80Var, r46 r46Var, z92 z92Var, int i) {
        int i2;
        Object obj;
        Object yVar;
        g11 g11Var;
        boolean z;
        z92Var.X(1527493450);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? z92Var.f(m46Var) : z92Var.h(m46Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var.f(cpVar) : z92Var.h(cpVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(av5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            obj = w80Var;
            i2 |= z92Var.f(obj) ? 16384 : 8192;
        } else {
            obj = w80Var;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? z92Var.f(r46Var) : z92Var.h(r46Var) ? 131072 : 65536;
        }
        int i3 = i2;
        byte b = 1;
        if (z92Var.N(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 & 458752;
            boolean z2 = (i4 == 131072 || ((i3 & 262144) != 0 && z92Var.h(r46Var))) | ((i3 & 14) == 4);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            g11 g11Var2 = null;
            if (z2 || objK == wz7Var) {
                objK = new tu(r46Var, str, g11Var2, b);
                z92Var.g0(objK);
            }
            rl3.i((o82) objK, z92Var, str);
            List list = m46Var.a.a;
            wc0 wc0Var = m46Var.b;
            String str2 = wc0Var != null ? wc0Var.a : null;
            int i5 = i3 & 112;
            boolean z3 = ((i3 & 896) == 256 || ((i3 & 512) != 0 && z92Var.h(cpVar))) | (i5 == 32 || ((i3 & 64) != 0 && z92Var.h(m46Var)));
            Object objK2 = z92Var.K();
            if (z3 || objK2 == wz7Var) {
                objK2 = new tu(cpVar, m46Var, g11Var2, (byte) 2);
                z92Var.g0(objK2);
            }
            rl3.j(list, str2, (o82) objK2, z92Var);
            String str3 = m46Var.n;
            boolean z4 = (i5 == 32 || ((i3 & 64) != 0 && z92Var.h(m46Var))) | ((i3 & 7168) == 2048) | (i4 == 131072 || ((i3 & 262144) != 0 && z92Var.h(r46Var)));
            Object objK3 = z92Var.K();
            if (z4 || objK3 == wz7Var) {
                g11Var = null;
                z = true;
                yVar = new y((Object) m46Var, (Object) av5Var, (Object) r46Var, g11Var, (byte) 10);
                z92Var.g0(yVar);
            } else {
                yVar = objK3;
                z = true;
                g11Var = null;
            }
            rl3.i((o82) yVar, z92Var, str3);
            g80 g80Var = m46Var.j;
            boolean z5 = ((57344 & i3) == 16384 ? z : false) | ((i5 == 32 || ((i3 & 64) != 0 && z92Var.h(m46Var))) ? z : false) | ((i4 == 131072 || ((i3 & 262144) != 0 && z92Var.h(r46Var))) ? z : false);
            Object objK4 = z92Var.K();
            if (z5 || objK4 == wz7Var) {
                q6 q6Var = new q6(m46Var, obj, r46Var, g11Var, (byte) 2);
                z92Var.g0(q6Var);
                objK4 = q6Var;
            }
            rl3.i((o82) objK4, z92Var, g80Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nb0(str, m46Var, cpVar, av5Var, w80Var, r46Var, i);
        }
    }

    public static final void f(m46 m46Var, q90 q90Var, uk ukVar, oa0 oa0Var, z72 z72Var, y5 y5Var, lq3 lq3Var, z92 z92Var, int i) {
        int i2;
        z72 z72Var2;
        z92 z92Var2 = z92Var;
        z92Var2.X(-880278135);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var2.f(m46Var) : z92Var2.h(m46Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var2.h(q90Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var2.f(ukVar) : z92Var2.h(ukVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var2.f(oa0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z72Var2 = z72Var;
            i2 |= z92Var2.h(z72Var2) ? 16384 : 8192;
        } else {
            z72Var2 = z72Var;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? z92Var2.f(y5Var) : z92Var2.h(y5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var2.f(lq3Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (z92Var2.N(i3 & 1, (599187 & i3) != 599186)) {
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3Var);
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
            if (m46Var.m == ue6.l) {
                z92Var2.W(1599478439);
                int i4 = i3 >> 3;
                p(m46Var, q90Var, oa0Var, z72Var2, y5Var, z92Var2, (i3 & 14) | 8 | (i3 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344));
                z92Var2.p(false);
            } else {
                z92Var2.W(1599578383);
                z92Var2.p(false);
            }
            wc0 wc0Var = 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0141: IGET (r0v3 'wc0Var' com.aibrowser.runtime.wc0) = (r0v0 ?? I:??[OBJECT, ARRAY]) A[DECLARE_VAR] (LINE:322) com.aibrowser.runtime.m46.b com.aibrowser.runtime.wc0 in method: com.aibrowser.runtime.uc0.f(com.aibrowser.runtime.m46, com.aibrowser.runtime.q90, com.aibrowser.runtime.uk, com.aibrowser.runtime.oa0, com.aibrowser.runtime.z72, com.aibrowser.runtime.y5, com.aibrowser.runtime.lq3, com.aibrowser.runtime.z92, int):void, file: classes2.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 470
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.uc0.f(com.aibrowser.runtime.m46, com.aibrowser.runtime.q90, com.aibrowser.runtime.uk, com.aibrowser.runtime.oa0, com.aibrowser.runtime.z72, com.aibrowser.runtime.y5, com.aibrowser.runtime.lq3, com.aibrowser.runtime.z92, int):void");
        }

        public static final void g(final hj2 hj2Var, final int i, z72 z72Var, z72 z72Var2, z92 z92Var, int i2) {
            z92Var.X(511270516);
            int i3 = i2 | (z92Var.f(hj2Var) ? 4 : 2) | (z92Var.d(i) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128) | (z92Var.h(z72Var2) ? 2048 : 1024);
            if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
                boolean z = ((i3 & 7168) == 2048) | ((i3 & 896) == 256);
                Object objK = z92Var.K();
                if (z || objK == dx0.a) {
                    objK = new gb0(z72Var2, z72Var, (byte) 1);
                    z92Var.g0(objK);
                }
                y75.l((z72) objK, null, false, null, null, null, ds3.e0(-1152458729, new p82() { // from class: com.aibrowser.runtime.tb0
                    @Override // com.aibrowser.runtime.p82
                    public final Object f(Object obj, Object obj2, Object obj3) {
                        z92 z92Var2 = (z92) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((ma5) obj).getClass();
                        if (z92Var2.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                            li2.a(hj2Var, null, null, 0L, z92Var2, 48, 12);
                            mb6.b(ao2.B(i, z92Var2), ds3.Z(iq3.k, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 48, 0, 262140);
                        } else {
                            z92Var2.Q();
                        }
                        return nm6.a;
                    }
                }, z92Var), z92Var, 805306368, 510);
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new sa(hj2Var, i, z72Var, z72Var2, i2);
            }
        }

        public static final void h(final w80 w80Var, final fx3 fx3Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, z72 z72Var, z92 z92Var, final int i) {
            final z72 z72Var2 = z72Var;
            z92Var.X(-605651673);
            int i2 = i | (z92Var.f(w80Var) ? 4 : 2) | (z92Var.f(fx3Var) ? 32 : 16) | (z92Var.g(z) ? 256 : 128) | (z92Var.g(z2) ? 2048 : 1024) | (z92Var.g(z3) ? 16384 : 8192) | (z92Var.g(z4) ? 131072 : 65536) | (z92Var.h(z72Var2) ? 1048576 : 524288);
            if (z92Var.N(i2 & 1, (599187 & i2) != 599186)) {
                p82 p82Var = new p82() { // from class: com.aibrowser.runtime.eb0
                    @Override // com.aibrowser.runtime.p82
                    public final Object f(Object obj, Object obj2, Object obj3) {
                        zy1 zy1Var;
                        boolean z5;
                        z92 z92Var2 = (z92) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((ht0) obj).getClass();
                        if (z92Var2.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                            zy1 zy1Var2 = qt5.a;
                            lq3 lq3VarX = ds3.X(ys7.b(zy1Var2, ys7.a(z92Var2), true), 12.0f, 8.0f);
                            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                            int iHashCode = Long.hashCode(z92Var2.T);
                            zl4 zl4VarL = z92Var2.l();
                            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarX);
                            xw0.c.getClass();
                            z92Var2.Z();
                            boolean z6 = z92Var2.S;
                            xx0 xx0Var = i63.c0;
                            if (z6) {
                                z92Var2.k(xx0Var);
                            } else {
                                z92Var2.j0();
                            }
                            tv0 tv0Var = wz7.p;
                            qu2.M(tv0Var, z92Var2, gt0VarA);
                            tv0 tv0Var2 = wz7.o;
                            qu2.M(tv0Var2, z92Var2, zl4VarL);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            tv0 tv0Var3 = wz7.q;
                            qu2.M(tv0Var3, z92Var2, numValueOf);
                            qu2.F(z92Var2);
                            tv0 tv0Var4 = wz7.n;
                            qu2.M(tv0Var4, z92Var2, lq3VarD0);
                            String strB = ao2.B(R.string.browser_menu, z92Var2);
                            iq3 iq3Var = iq3.k;
                            lq3 lq3VarX2 = ds3.X(iq3Var, 12.0f, 8.0f);
                            Object objK = z92Var2.K();
                            if (objK == dx0.a) {
                                objK = new o20((byte) 10);
                                z92Var2.g0(objK);
                            }
                            mb6.b(strB, jm5.a(lq3VarX2, false, (k82) objK), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).f, z92Var2, 0, 0, 131068);
                            z92 z92Var3 = z92Var2;
                            fx3 fx3Var2 = fx3Var;
                            z72 z72Var3 = z72Var2;
                            if (fx3Var2 == null) {
                                z92Var3.W(1712349926);
                                z92Var3.p(false);
                                zy1Var = zy1Var2;
                                z5 = true;
                            } else {
                                z92Var3.W(1712349927);
                                la5 la5VarA = ka5.a(ds3.e, lr0.u, z92Var3, 6);
                                int iHashCode2 = Long.hashCode(z92Var3.T);
                                zl4 zl4VarL2 = z92Var3.l();
                                zy1Var = zy1Var2;
                                lq3 lq3VarD1 = he.d0(z92Var3, zy1Var);
                                z92Var3.Z();
                                if (z92Var3.S) {
                                    z92Var3.k(xx0Var);
                                } else {
                                    z92Var3.j0();
                                }
                                qu2.M(tv0Var, z92Var3, la5VarA);
                                qu2.M(tv0Var2, z92Var3, zl4VarL2);
                                ps4.t(iHashCode2, z92Var3, tv0Var3, z92Var3);
                                qu2.M(tv0Var4, z92Var3, lq3VarD1);
                                uc0.g(ar8.a(), R.string.browser_voice_search, fx3Var2.s, z72Var3, z92Var3, 0);
                                uc0.g(nm7.a(), R.string.browser_scan_qr, fx3Var2.t, z72Var3, z92Var3, 0);
                                if (z) {
                                    z92Var3.W(-1092853313);
                                    uc0.E(z2, z3, z4, fx3Var2, true, z92Var3, 24576, 0);
                                    z92Var3 = z92Var3;
                                    z92Var3.p(false);
                                } else {
                                    z92Var3.W(-1092498704);
                                    z92Var3.p(false);
                                }
                                z5 = true;
                                z92Var3.p(true);
                                z92Var3.p(false);
                            }
                            z92 z92Var4 = z92Var3;
                            uc0.y(w80Var, zy1Var, z72Var3, z92Var4, 48, 0);
                            vp2.a(z92Var4, qt5.d(iq3Var, 24.0f));
                            z92Var4.p(z5);
                        } else {
                            z92Var2.Q();
                        }
                        return nm6.a;
                    }
                };
                z72Var2 = z72Var2;
                ea8.c(z72Var2, ds3.e0(-1937165868, p82Var, z92Var), z92Var, ((i2 >> 18) & 14) | 48);
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82(fx3Var, z, z2, z3, z4, z72Var2, i) { // from class: com.aibrowser.runtime.fb0
                    public final /* synthetic */ fx3 l;
                    public final /* synthetic */ boolean m;
                    public final /* synthetic */ boolean n;
                    public final /* synthetic */ boolean o;
                    public final /* synthetic */ boolean p;
                    public final /* synthetic */ z72 q;

                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = hw2.z(1);
                        uc0.h(this.k, this.l, this.m, this.n, this.o, this.p, this.q, (z92) obj, iZ);
                        return nm6.a;
                    }
                };
            }
        }

        /* JADX WARN: Type inference failed for: r4v33, types: [com.aibrowser.runtime.ab0] */
        /* JADX WARN: Type inference failed for: r5v32, types: [com.aibrowser.runtime.ab0] */
        /* JADX WARN: Type inference failed for: r5v37, types: [com.aibrowser.runtime.ab0] */
        public static final void i(m46 m46Var, uk ukVar, cp cpVar, r46 r46Var, zc0 zc0Var, ku3 ku3Var, z92 z92Var, int i) {
            int i2;
            int i3;
            int i4;
            boolean z;
            boolean z2;
            boolean z3;
            Object obj;
            final r46 r46Var2 = r46Var;
            z92Var.X(-861965609);
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? z92Var.f(m46Var) : z92Var.h(m46Var) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= (i & 64) == 0 ? z92Var.f(ukVar) : z92Var.h(ukVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= (i & 512) == 0 ? z92Var.f(cpVar) : z92Var.h(cpVar) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= (i & 4096) == 0 ? z92Var.f(r46Var2) : z92Var.h(r46Var2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= z92Var.f(zc0Var) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i2 |= z92Var.f(ku3Var) ? 131072 : 65536;
            }
            final byte b = 1;
            if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
                if (m46Var.e) {
                    z92Var.W(579747089);
                    i3 = i2;
                    z = true;
                    i4 = 2048;
                    m8 m8Var = new m8(1, r46Var2, r46.class, "selectTab", "selectTab$tabs(Lcom/aibrowser/core/browser/BrowserTab;)V", 0, (byte) 10);
                    v vVar = new v(cpVar, r46Var2, (byte) 25);
                    m8 m8Var2 = new m8(1, r46Var2, r46.class, "togglePinned", "togglePinned$tabs(Lcom/aibrowser/core/browser/BrowserTab;)V", 0, (byte) 11);
                    r46Var2 = r46Var;
                    final byte b2 = 2;
                    final byte b3 = 3;
                    Q(m46Var, new k36(new z72() { // from class: com.aibrowser.runtime.ab0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b4 = b;
                            nm6 nm6Var = nm6.a;
                            r46 r46Var3 = r46Var2;
                            switch (b4) {
                                case 0:
                                    r46Var3.h(null);
                                    break;
                                case 1:
                                    r46Var3.i(false);
                                    break;
                                case 2:
                                    r46Var3.e("about:blank", false);
                                    break;
                                default:
                                    r46Var3.e("about:blank", true);
                                    break;
                            }
                            return nm6Var;
                        }
                    }, m8Var, vVar, m8Var2, new m8(1, r46Var2, r46.class, "createGroupFor", "createGroupFor$tabs(Lcom/aibrowser/core/browser/BrowserTab;)V", 0, (byte) 12), new z72() { // from class: com.aibrowser.runtime.ab0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b4 = b2;
                            nm6 nm6Var = nm6.a;
                            r46 r46Var3 = r46Var2;
                            switch (b4) {
                                case 0:
                                    r46Var3.h(null);
                                    break;
                                case 1:
                                    r46Var3.i(false);
                                    break;
                                case 2:
                                    r46Var3.e("about:blank", false);
                                    break;
                                default:
                                    r46Var3.e("about:blank", true);
                                    break;
                            }
                            return nm6Var;
                        }
                    }, new z72() { // from class: com.aibrowser.runtime.ab0
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b4 = b3;
                            nm6 nm6Var = nm6.a;
                            r46 r46Var3 = r46Var2;
                            switch (b4) {
                                case 0:
                                    r46Var3.h(null);
                                    break;
                                case 1:
                                    r46Var3.i(false);
                                    break;
                                case 2:
                                    r46Var3.e("about:blank", false);
                                    break;
                                default:
                                    r46Var3.e("about:blank", true);
                                    break;
                            }
                            return nm6Var;
                        }
                    }, new n8(0, r46Var2, r46.class, "restoreRecentlyClosed", "restoreRecentlyClosed$tabs()V", 0, (byte) 17)), z92Var, (i3 & 14) | 8);
                    z2 = false;
                } else {
                    i3 = i2;
                    i4 = 2048;
                    z = true;
                    z2 = false;
                    z92Var.W(792346315);
                }
                z92Var.p(z2);
                gz4 gz4Var = m46Var.g;
                Object obj2 = dx0.a;
                if (gz4Var == null) {
                    z92Var.W(792371083);
                    z92Var.p(z2);
                    z3 = z2;
                } else {
                    z92Var.W(792371084);
                    boolean z4 = ((i3 & 7168) == i4 || ((i3 & 4096) != 0 && z92Var.h(r46Var2))) ? z : false;
                    Object objK = z92Var.K();
                    if (z4 || objK == obj2) {
                        z3 = false;
                        final boolean z5 = false ? 1 : 0;
                        Object obj3 = new z72() { // from class: com.aibrowser.runtime.ab0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                byte b4 = z5;
                                nm6 nm6Var = nm6.a;
                                r46 r46Var3 = r46Var2;
                                switch (b4) {
                                    case 0:
                                        r46Var3.h(null);
                                        break;
                                    case 1:
                                        r46Var3.i(false);
                                        break;
                                    case 2:
                                        r46Var3.e("about:blank", false);
                                        break;
                                    default:
                                        r46Var3.e("about:blank", true);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        z92Var.g0(obj3);
                        obj = obj3;
                    } else {
                        z3 = false;
                        obj = objK;
                    }
                    qm7.a(gz4Var, (z72) obj, z92Var, z3 ? 1 : 0);
                    z92Var.p(z3);
                }
                String str = (String) zc0Var.b.getValue();
                if (str == null) {
                    z92Var.W(792467679);
                    z92Var.p(z3);
                } else {
                    z92Var.W(792467680);
                    boolean z6 = (57344 & i3) == 16384 ? z : false;
                    Object objK2 = z92Var.K();
                    Object obj4 = objK2;
                    if (z6 || objK2 == obj2) {
                        Object s6Var = new s6(zc0Var, (byte) 12);
                        z92Var.g0(s6Var);
                        obj4 = s6Var;
                    }
                    z3 = false;
                    lm7.a(0, (z72) obj4, z92Var, str);
                    z92Var.p(false);
                }
                zs5 zs5Var = m46Var.k;
                if (zs5Var == null) {
                    z92Var.W(792607551);
                    z92Var.p(z3);
                } else {
                    z92Var.W(792607552);
                    String str2 = zs5Var.a;
                    au5 au5Var = z92Var.G;
                    int i5 = au5Var.g;
                    Object objO = ds3.O(i5 < au5Var.h ? au5Var.p(au5Var.b, i5) : null, str2, ukVar);
                    if (objO == null) {
                        objO = new lt2(str2, ukVar);
                    }
                    z92Var.U(-673781169, objO);
                    M(zs5Var, ukVar, r46Var2, z92Var, (i3 & 112) | 512 | ((i3 >> 3) & 896));
                    z3 = false;
                    z92Var.p(false);
                    z92Var.p(false);
                }
                w72 w72Var = (w72) ku3Var.getValue();
                if (w72Var == null) {
                    z92Var.W(792751577);
                    z92Var.p(z3);
                } else {
                    z92Var.W(792751578);
                    x90 x90Var = w72Var.b;
                    boolean zH = z92Var.h(w72Var) | ((458752 & i3) == 131072 ? z : false);
                    Object objK3 = z92Var.K();
                    Object obj5 = objK3;
                    if (zH || objK3 == obj2) {
                        Object f8Var = new f8(w72Var, ku3Var, (byte) 13);
                        z92Var.g0(f8Var);
                        obj5 = f8Var;
                    }
                    B(x90Var, (z72) obj5, z92Var, 0);
                    z92Var.p(false);
                }
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new nb0(m46Var, ukVar, cpVar, r46Var2, zc0Var, ku3Var, i, (byte) 0);
            }
        }

        public static final void j(ca0 ca0Var, fx3 fx3Var, lq3 lq3Var, z92 z92Var, int i) {
            int i2;
            z92Var.X(502922355);
            if ((i & 6) == 0) {
                i2 = (z92Var.h(ca0Var) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= z92Var.f(fx3Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= z92Var.f(lq3Var) ? 256 : 128;
            }
            byte b = 0;
            if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
                q26.a(he.n0(qt5.m(ds3.W(lq3Var, 24.0f), 480.0f, 1), "browser_recovery"), ((gq5) z92Var.j(hq5.a)).e, ((us0) z92Var.j(ws0.a)).H, 0L, 0.0f, 12.0f, ds3.e0(-1869011890, new wa0(ca0Var, fx3Var, b), z92Var), z92Var, 12779520, 88);
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new sa((byte) 5, i, (Object) ca0Var, (Object) fx3Var, (Object) lq3Var);
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02d6  */
        /* JADX WARN: Code duplicated, block: B:104:0x02f1  */
        /* JADX WARN: Code duplicated, block: B:105:0x02f4  */
        /* JADX WARN: Code duplicated, block: B:107:0x02f8  */
        /* JADX WARN: Code duplicated, block: B:108:0x0305  */
        /* JADX WARN: Code duplicated, block: B:110:0x0315  */
        /* JADX WARN: Code duplicated, block: B:112:0x0323  */
        /* JADX WARN: Code duplicated, block: B:115:0x0337  */
        /* JADX WARN: Code duplicated, block: B:118:0x035f  */
        /* JADX WARN: Code duplicated, block: B:122:0x038c  */
        /* JADX WARN: Code duplicated, block: B:126:0x03a8  */
        /* JADX WARN: Code duplicated, block: B:129:0x03ba  */
        /* JADX WARN: Code duplicated, block: B:133:0x040b  */
        /* JADX WARN: Code duplicated, block: B:137:0x043a  */
        /* JADX WARN: Code duplicated, block: B:143:0x046a  */
        /* JADX WARN: Code duplicated, block: B:147:0x0494  */
        /* JADX WARN: Code duplicated, block: B:150:0x04ce  */
        /* JADX WARN: Code duplicated, block: B:153:0x04e2  */
        /* JADX WARN: Code duplicated, block: B:157:0x04f9  */
        /* JADX WARN: Code duplicated, block: B:161:0x0516  */
        /* JADX WARN: Code duplicated, block: B:165:0x058f  */
        /* JADX WARN: Code duplicated, block: B:171:0x05bb  */
        /* JADX WARN: Code duplicated, block: B:173:0x0797  */
        /* JADX WARN: Code duplicated, block: B:175:0x079d  */
        /* JADX WARN: Code duplicated, block: B:177:0x07a3  */
        /* JADX WARN: Code duplicated, block: B:179:0x07a9  */
        /* JADX WARN: Code duplicated, block: B:182:0x07b8  */
        /* JADX WARN: Code duplicated, block: B:184:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:23:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x004c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0055  */
        /* JADX WARN: Code duplicated, block: B:34:0x0070 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x0072  */
        /* JADX WARN: Code duplicated, block: B:38:0x0079  */
        /* JADX WARN: Code duplicated, block: B:40:0x0099  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:49:0x0146  */
        /* JADX WARN: Code duplicated, block: B:54:0x0198  */
        /* JADX WARN: Code duplicated, block: B:55:0x019b  */
        /* JADX WARN: Code duplicated, block: B:61:0x01bc A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:62:0x01be  */
        /* JADX WARN: Code duplicated, block: B:64:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:66:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:67:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:70:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:76:0x01fc A[Catch: all -> 0x020d, TRY_LEAVE, TryCatch #0 {, blocks: (B:74:0x01f4, B:76:0x01fc, B:81:0x020f, B:82:0x0216), top: B:184:0x01f4 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x020f A[Catch: all -> 0x020d, TRY_ENTER, TryCatch #0 {, blocks: (B:74:0x01f4, B:76:0x01fc, B:81:0x020f, B:82:0x0216), top: B:184:0x01f4 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0219  */
        /* JADX WARN: Code duplicated, block: B:87:0x024c  */
        /* JADX WARN: Code duplicated, block: B:89:0x0252  */
        /* JADX WARN: Code duplicated, block: B:93:0x0268 A[LOOP:0: B:91:0x0262->B:93:0x0268, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:95:0x028b  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v33, types: [com.aibrowser.runtime.yb0, com.aibrowser.runtime.z72] */
        /* JADX WARN: Type inference failed for: r0v49, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r10v15, types: [com.aibrowser.runtime.uy5] */
        /* JADX WARN: Type inference failed for: r14v6, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r1v47, types: [com.aibrowser.runtime.g11] */
        /* JADX WARN: Type inference failed for: r1v69, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r1v71, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r2v15, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r4v47, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r4v51, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r5v55, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r5v59, types: [com.aibrowser.runtime.ac0] */
        /* JADX WARN: Type inference failed for: r6v10, types: [com.aibrowser.runtime.ac0] */
        /* JADX WARN: Type inference failed for: r7v29, types: [com.aibrowser.runtime.yb0] */
        /* JADX WARN: Type inference failed for: r80v0, types: [com.aibrowser.runtime.z92] */
        public static final void k(final String str, w80 w80Var, boolean z, r46 r46Var, nu6 nu6Var, z92 z92Var, final int i, final int i2) {
            boolean z2;
            int i3;
            boolean z3;
            w80 w80Var2;
            final nu6 nu6Var2;
            final boolean z4;
            final r46 r46Var2;
            s05 s05VarR;
            ns6 ns6VarA;
            g35 g35Var;
            r46 r46Var3;
            ns6 ns6VarA2;
            nu6 nu6Var3;
            int i4;
            boolean z5;
            Context context;
            ku3 ku3VarY;
            ns6 ns6VarA3;
            cp cpVar;
            Object objK;
            Object obj;
            av5 av5Var;
            ku3 ku3VarY2;
            String strB;
            String strB2;
            boolean zF;
            Object objK2;
            nu6 nu6Var4;
            r46 r46Var4;
            wc0 wc0Var;
            String str2;
            boolean zF2;
            Object objK3;
            mz4 mz4Var;
            LinkedHashMap linkedHashMap;
            String str3;
            Object obj2;
            Object obj3;
            eh0 eh0Var;
            Context context2;
            String str4;
            dd0 dd0Var;
            String str5;
            wj2 wj2Var;
            uk ukVar;
            ga0 ga0Var;
            Activity activity;
            rd3 rd3VarM;
            boolean zH;
            Object objK4;
            mz4 mz4Var2;
            Object objY;
            boolean z6;
            q90 q90Var;
            k82 k82Var;
            Object objK5;
            Object obj4;
            ku3 ku3Var;
            String strB3;
            boolean zH2;
            Object objK6;
            byte b;
            boolean zH3;
            Object objK7;
            k82 k82Var2;
            Object objK8;
            d31 d31Var;
            String strB4;
            String strB5;
            String strB6;
            String strB7;
            boolean zF3;
            Object objK9;
            xg xgVarA;
            boolean zH4;
            Object objK10;
            boolean zH5;
            Object objK11;
            uk ukVar2;
            xg xgVar;
            boolean zH6;
            Object objK12;
            Object objK13;
            d31 d31Var2;
            j84 j84VarA;
            Object objK14;
            ku3 ku3Var2;
            boolean zH7;
            Object objK15;
            byte b2;
            boolean zH8;
            Object objK16;
            uk ukVar3;
            boolean zH9;
            Object objK17;
            boolean zH10;
            Object objK18;
            ku3 ku3Var3;
            Object objK19;
            str.getClass();
            z92Var.X(-395872872);
            int i5 = (z92Var.f(str) ? 4 : 2) | i | (z92Var.f(w80Var) ? 32 : 16);
            int i6 = i2 & 4;
            if (i6 == 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    i5 |= z92Var.g(z2) ? 256 : 128;
                }
                i3 = i5 | 9216;
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z92Var.N(i3 & 1, z3)) {
                    z92Var.S();
                    if ((i & 1) != 0 || z92Var.x()) {
                        if (i6 != 0) {
                            z2 = false;
                        }
                        ns6VarA = oh3.a(z92Var);
                        if (ns6VarA == null) {
                            lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        }
                        ks6 ks6VarF0 = ds3.f0(hq2.z(ns6VarA), z92Var);
                        o31 o31VarY = hq2.y(ns6VarA);
                        g35Var = f35.a;
                        r46Var3 = (r46) vp2.B(g35Var.b(r46.class), ns6VarA, ks6VarF0, o31VarY, z92Var);
                        ns6VarA2 = oh3.a(z92Var);
                        if (ns6VarA2 == null) {
                            lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        } else {
                            nu6Var3 = (nu6) vp2.B(g35Var.b(nu6.class), ns6VarA2, ds3.f0(hq2.z(ns6VarA2), z92Var), hq2.y(ns6VarA2), z92Var);
                            i4 = i3 & (-64513);
                        }
                    } else {
                        z92Var.Q();
                        i4 = i3 & (-64513);
                        r46Var3 = r46Var;
                        nu6Var3 = nu6Var;
                    }
                    z5 = z2;
                    z92Var.q();
                    context = (Context) z92Var.j(ie.b);
                    ku3VarY = qp2.y(r46Var3.o, z92Var);
                    ns6VarA3 = oh3.a(z92Var);
                    if (ns6VarA3 != null) {
                        lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    final byte b3 = 1;
                    cpVar = ((p90) vp2.B(f35.a.b(p90.class), ns6VarA3, ds3.f0(hq2.z(ns6VarA3), z92Var), hq2.y(ns6VarA3), z92Var)).b;
                    ku3 ku3VarY3 = qp2.y((mz4) cpVar.f, z92Var);
                    objK = z92Var.K();
                    obj = dx0.a;
                    if (objK == obj) {
                        objK = new av5();
                        z92Var.g0(objK);
                    }
                    av5Var = (av5) objK;
                    ku3VarY2 = qp2.y(nu6Var3.e, z92Var);
                    strB = ao2.B(R.string.web_apps_installed, z92Var);
                    strB2 = ao2.B(R.string.web_apps_install_failed, z92Var);
                    hu6 hu6Var = ((mu6) ku3VarY2.getValue()).c;
                    zF = z92Var.f(ku3VarY2) | z92Var.f(strB) | z92Var.f(strB2) | z92Var.h(nu6Var3);
                    int i7 = i4;
                    objK2 = z92Var.K();
                    if (!zF || objK2 == obj) {
                        nu6 nu6Var5 = nu6Var3;
                        z6 z6Var = new z6(strB, strB2, av5Var, nu6Var5, ku3VarY2, null, (byte) 3);
                        nu6Var4 = nu6Var5;
                        z92Var.g0(z6Var);
                        objK2 = z6Var;
                    } else {
                        nu6Var4 = nu6Var3;
                    }
                    rl3.i((o82) objK2, z92Var, hu6Var);
                    int i8 = i7 << 9;
                    r46Var4 = r46Var3;
                    e(str, (m46) ku3VarY.getValue(), cpVar, av5Var, w80Var, r46Var4, z92Var, (i7 & 14) | 3648 | (i8 & 57344) | 262144);
                    wc0Var = ((m46) ku3VarY.getValue()).b;
                    if (wc0Var != null) {
                        str2 = wc0Var.a;
                    } else {
                        str2 = null;
                    }
                    zF2 = z92Var.f(str2) | z92Var.d(((Number) ku3VarY3.getValue()).intValue());
                    objK3 = z92Var.K();
                    if (!zF2 || objK3 == obj) {
                        if (wc0Var != null) {
                            linkedHashMap = (LinkedHashMap) cpVar.d;
                            str3 = wc0Var.a;
                            obj2 = linkedHashMap.get(str3);
                            if (obj2 == null) {
                                eh0Var = (eh0) cpVar.b;
                                context2 = (Context) cpVar.c;
                                context2.getClass();
                                str4 = wc0Var.a;
                                if (wc0Var.g) {
                                    dd0Var = dd0.l;
                                } else {
                                    dd0Var = dd0.k;
                                }
                                str4.getClass();
                                if (j06.o0(str4)) {
                                    lw.n("A browser engine requires a tab identifier.");
                                    return;
                                }
                                if (dd0Var == dd0.l) {
                                    wj2Var = (wj2) eh0Var.l;
                                    synchronized (wj2Var) {
                                        if (!ru6.b("MULTI_PROFILE")) {
                                            throw new IllegalStateException("The installed WebView does not support isolated profiles.");
                                        }
                                        wj2Var.a();
                                        mz4Var = null;
                                        wj2Var.b++;
                                        String str6 = wj2Var.a;
                                    }
                                    str5 = str6;
                                } else {
                                    mz4Var = null;
                                    str5 = null;
                                }
                                uk ukVar4 = new uk(context2, dd0Var, str5, (oz5) eh0Var.m, new n8(0, (wj2) eh0Var.l, wj2.class, "release", "release()V", 0, (byte) 5));
                                ukVar4.j(wc0Var.b);
                                linkedHashMap.put(str3, ukVar4);
                                obj3 = ukVar4;
                            } else {
                                mz4Var = null;
                                obj3 = obj2;
                            }
                            uk ukVar5 = (uk) obj3;
                            for (Map.Entry entry : ((LinkedHashMap) cpVar.d).entrySet()) {
                                ((uk) entry.getValue()).n(qp2.o((String) entry.getKey(), wc0Var.a));
                            }
                            cpVar.l(wc0Var.a);
                            objK3 = ukVar5;
                        } else {
                            mz4Var = null;
                            objK3 = null;
                        }
                        z92Var.g0(objK3);
                    } else {
                        mz4Var = null;
                    }
                    ukVar = (uk) objK3;
                    ga0Var = (ga0) z92Var.j(ha0.a);
                    activity = (Activity) z92Var.j(qg3.a);
                    rd3VarM = ((od3) z92Var.j(ch3.a)).m();
                    Object[] objArr = {ukVar, ga0Var, activity, rd3VarM};
                    zH = z92Var.h(ukVar) | z92Var.h(ga0Var) | z92Var.h(activity) | z92Var.h(rd3VarM);
                    objK4 = z92Var.K();
                    if (zH || objK4 == dx0.a) {
                        objK4 = new wb0((Object) ukVar, (Object) rd3VarM, (Object) activity, (Object) ga0Var, (byte) 0);
                        z92Var.g0(objK4);
                    }
                    rl3.h(objArr, (k82) objK4, z92Var);
                    if (ukVar != null) {
                        mz4Var2 = ukVar.z;
                    } else {
                        mz4Var2 = mz4Var;
                    }
                    if (mz4Var2 == null) {
                        z92Var.W(534156268);
                        z92Var.p(false);
                        objY = mz4Var;
                    } else {
                        z92Var.W(1818346165);
                        objY = qp2.y(mz4Var2, z92Var);
                        z92Var.p(false);
                    }
                    if (objY == null) {
                        z92Var.W(1818347213);
                        objK19 = z92Var.K();
                        if (objK19 == dx0.a) {
                            objK19 = ip2.A(new q90());
                            z92Var.g0(objK19);
                        }
                        objY = (ku3) objK19;
                        z6 = false;
                    } else {
                        z6 = false;
                        z92Var.W(1818345725);
                    }
                    z92Var.p(z6);
                    ?? r10 = objY;
                    String strB8 = ao2.B(R.string.browser_page_action_failed, z92Var);
                    String strB9 = ao2.B(R.string.browser_protection_update_failed, z92Var);
                    q90Var = (q90) r10.getValue();
                    k82Var = w80Var.i;
                    objK5 = z92Var.K();
                    obj4 = dx0.a;
                    if (objK5 == obj4) {
                        objK5 = ip2.A(mz4Var);
                        z92Var.g0(objK5);
                    }
                    ku3Var = (ku3) objK5;
                    strB3 = ao2.B(R.string.browser_tool_failed, z92Var);
                    zH2 = z92Var.h(r46Var4) | z92Var.h(ukVar) | z92Var.f(k82Var);
                    objK6 = z92Var.K();
                    b = 7;
                    if (zH2 || objK6 == obj4) {
                        objK6 = new p6(r46Var4, ukVar, k82Var, b);
                        z92Var.g0(objK6);
                    }
                    k82 k82Var3 = (k82) objK6;
                    zH3 = z92Var.h(r46Var4) | z92Var.f(strB3);
                    objK7 = z92Var.K();
                    if (zH3 || objK7 == obj4) {
                        objK7 = new v(r46Var4, strB3, (byte) 22);
                        z92Var.g0(objK7);
                    }
                    k82Var2 = (k82) objK7;
                    objK8 = z92Var.K();
                    if (objK8 == obj4) {
                        objK8 = rl3.A(z92Var);
                        z92Var.g0(objK8);
                    }
                    d31Var = (d31) objK8;
                    strB4 = ao2.B(R.string.browser_read_aloud_empty, z92Var);
                    strB5 = ao2.B(R.string.browser_read_aloud_unavailable, z92Var);
                    strB6 = ao2.B(R.string.browser_read_aloud_voice_required, z92Var);
                    strB7 = ao2.B(R.string.browser_read_aloud_failed, z92Var);
                    zF3 = z92Var.f(k82Var2) | z92Var.f(strB4) | z92Var.f(strB5) | z92Var.f(strB6) | z92Var.f(strB7);
                    objK9 = z92Var.K();
                    if (zF3 || objK9 == obj4) {
                        objK9 = new kg(k82Var2, strB4, strB5, strB6, strB7);
                        z92Var.g0(objK9);
                    }
                    xgVarA = hs8.a((k82) objK9, z92Var);
                    z72 z72VarE = ha8.e(k82Var3, k82Var2, z92Var, 0);
                    z72 z72VarD = ha8.d(k82Var3, k82Var2, z92Var);
                    zH4 = z92Var.h(q90Var);
                    objK10 = z92Var.K();
                    if (zH4 || objK10 == obj4) {
                        objK10 = new f8(q90Var, ku3Var, (byte) 14);
                        z92Var.g0(objK10);
                    }
                    z72 z72Var = (z72) objK10;
                    zH5 = z92Var.h(ukVar) | z92Var.f(k82Var2) | z92Var.f(strB4) | z92Var.h(d31Var) | z92Var.h(xgVarA);
                    objK11 = z92Var.K();
                    if (!zH5 || objK11 == obj4) {
                        objK11 = new ph((Object) ukVar, (Object) k82Var2, strB4, (Object) d31Var, (Object) xgVarA, (byte) 1);
                        ukVar2 = ukVar;
                        xgVar = xgVarA;
                        z92Var.g0(objK11);
                    } else {
                        xgVar = xgVarA;
                        ukVar2 = ukVar;
                    }
                    z72 z72Var2 = (z72) objK11;
                    zH6 = z92Var.h(xgVar);
                    objK12 = z92Var.K();
                    if (zH6 || objK12 == obj4) {
                        objK12 = new n8(0, xgVar, xg.class, "stop", "stop()V", 0, (byte) 16);
                        z92Var.g0(objK12);
                    }
                    z72 z72Var3 = (z72) ((zy2) objK12);
                    zc0 zc0Var = new zc0(new yc0(z72VarE, z72VarD, z72Var, z72Var2, z72Var3), ku3Var);
                    objK13 = z92Var.K();
                    if (objK13 == obj4) {
                        objK13 = rl3.A(z92Var);
                        z92Var.g0(objK13);
                    }
                    d31Var2 = (d31) objK13;
                    j84VarA = h84.a(z92Var);
                    objK14 = z92Var.K();
                    if (objK14 == obj4) {
                        objK14 = ip2.A(mz4Var);
                        z92Var.g0(objK14);
                    }
                    ku3Var2 = (ku3) objK14;
                    zH7 = z92Var.h(ukVar2);
                    objK15 = z92Var.K();
                    b2 = 3;
                    if (zH7 || objK15 == obj4) {
                        objK15 = new tu(ku3Var2, ukVar2, mz4Var, b2);
                        z92Var.g0(objK15);
                    }
                    rl3.i((o82) objK15, z92Var, ukVar2);
                    k82 k82Var4 = w80Var.o;
                    zH8 = z92Var.h(ukVar2);
                    objK16 = z92Var.K();
                    if (zH8 || objK16 == obj4) {
                        objK16 = new v(ku3Var2, ukVar2, (byte) 21);
                        z92Var.g0(objK16);
                    }
                    w80Var2 = w80Var;
                    m(context, wc0Var, ukVar2, cpVar, r46Var4, strB8, new ls1(k82Var4, (k82) objK16), z92Var, 36864);
                    ukVar3 = ukVar2;
                    d(ukVar3, z92Var, 0);
                    m46 m46Var = (m46) ku3VarY.getValue();
                    q90 q90Var2 = (q90) r10.getValue();
                    k24 k24Var = new k24(ao2.B(R.string.browser_offline_saved, z92Var), ao2.B(R.string.browser_offline_failed, z92Var));
                    g84 g84VarB = ga8.b(z92Var);
                    j84 j84VarA2 = h84.a(z92Var);
                    zH9 = z92Var.h(ukVar3) | z92Var.h(nu6Var4) | z92Var.h(j84VarA);
                    objK17 = z92Var.K();
                    if (zH9 || objK17 == obj4) {
                        objK17 = new f30(ukVar3, nu6Var4, j84VarA, (byte) 2);
                        z92Var.g0(objK17);
                    }
                    z72 z72Var4 = (z72) objK17;
                    zH10 = z92Var.h(d31Var2) | z92Var.h(r46Var4) | z92Var.h(cpVar) | z92Var.f(ku3VarY);
                    objK18 = z92Var.K();
                    if (!zH10 || objK18 == obj4) {
                        ye yeVar = new ye((Object) d31Var2, (Object) r46Var4, (Object) cpVar, (Object) ku3VarY, (byte) 2);
                        ku3Var3 = ku3VarY;
                        z92Var.g0(yeVar);
                        objK18 = yeVar;
                    } else {
                        ku3Var3 = ku3VarY;
                    }
                    z72 z72Var5 = (z72) objK18;
                    final pa0 pa0Var = new pa0(context, m46Var, q90Var2, ukVar3, r46Var4, strB8, strB9, zc0Var, k24Var, g84VarB, j84VarA2, z72Var4, z72Var5);
                    final byte b4 = 0;
                    ?? r0 = new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b5 = b4;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b5) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str9 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str9);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str10 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str10);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    k82 k82Var5 = w80Var2.i;
                    m8 m8Var = new m8(1, r46Var4, r46.class, "updateAddress", "updateAddress$tabs(Ljava/lang/String;)V", 0, (byte) 9);
                    f8 f8Var = new f8(pa0Var, k82Var5, (byte) 15);
                    final byte b5 = 4;
                    ?? r14 = new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b6 = b5;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b6) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str10 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str10);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str11 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str11);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    final byte b6 = 5;
                    ?? r1 = new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b7 = b6;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b7) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str11 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str11);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str12 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str12);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    final byte b7 = 6;
                    ?? r4 = new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b8 = b7;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b8) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str12 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str12);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str13 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str13);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    final byte b8 = 7;
                    ?? r5 = new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b9 = b8;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b9) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str13 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str13);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str14 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str14);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    n8 n8Var = new n8(0, r46Var4, r46.class, "toggleBookmark", "toggleBookmark$tabs()V", 0, (byte) 15);
                    final byte b9 = 8;
                    ?? r2 = new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b10 = b9;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b10) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str14 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str14);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str15 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str15);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    final byte b10 = 9;
                    ?? r3 = new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b11 = b10;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b11) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str15 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str15);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str16 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str16);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    Class<uc0> cls = uc0.class;
                    int i9 = 1;
                    int i10 = 0;
                    n8 n8Var2 = new n8(i10, pa0Var, cls, "shareCurrentPage", "shareCurrentPage(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i9, (byte) 11);
                    n8 n8Var3 = new n8(i10, pa0Var, cls, "openCurrentPageExternally", "openCurrentPageExternally(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i9, (byte) 12);
                    n8 n8Var4 = new n8(i10, pa0Var, cls, "printCurrentPage", "printCurrentPage(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i9, (byte) 13);
                    n8 n8Var5 = new n8(i10, pa0Var, cls, "saveCurrentPageOffline", "saveCurrentPageOffline(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i9, (byte) 14);
                    yc0 yc0Var = zc0Var.a;
                    final byte b11 = 10;
                    final byte b12 = 11;
                    fx3 fx3Var = new fx3(m8Var, f8Var, r14, r1, r4, r5, n8Var, r2, r3, z72Var5, z72Var4, r0, z72Var2, z72Var3, n8Var2, n8Var3, n8Var4, n8Var5, yc0Var.a, yc0Var.b, new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b13 = b11;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b13) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str16 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str16);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str17 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str17);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    }, yc0Var.c, new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b13 = b12;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b13) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str17 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str17);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str18 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str18);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    }, new f0(pa0Var, (byte) 19));
                    final byte b13 = 2;
                    w80 w80Var3 = new w80(w80Var2.a, w80Var2.b, w80Var2.c, w80Var2.d, w80Var2.e, w80Var2.f, w80Var2.g, w80Var2.h, w80Var2.i, w80Var2.j, new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b14 = b3;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b14) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str18 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str18);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str19 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str19);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    }, new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str7;
                            String strJ;
                            wc0 wc0Var3;
                            byte b14 = b13;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b14) {
                                case 0:
                                    uk ukVar6 = pa0Var2.d;
                                    if (ukVar6 != null) {
                                        pa0Var2.e.f(ukVar6, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        ukVar9.b();
                                        WebView webView = ukVar9.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView2 = ukVar10.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        ukVar11.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar13.b();
                                        WebView webView3 = ukVar13.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar13.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar13.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        r46 r46Var5 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var5.o.k.getValue();
                                        String str8 = ((c46) r46Var5.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str8 == null || (strJ = j06.K0(str8).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str7 = wc0Var2.b;
                                            } else {
                                                str7 = null;
                                            }
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            String str19 = (String) r46Var5.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str7, str19);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str7 = wc0Var2.b;
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str110 = (String) r46Var5.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str7, str110);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var5), null, null, new q46(r46Var5, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar14.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        ukVar15.b();
                                        ukVar15.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    }, r0, w80Var2.n, w80Var2.o);
                    final r46 r46Var5 = pa0Var.e;
                    final uk ukVar6 = pa0Var.d;
                    final String str7 = pa0Var.g;
                    final byte b14 = 0;
                    final byte b15 = 1;
                    final byte b16 = 3;
                    b((m46) ku3Var3.getValue(), (q90) r10.getValue(), ukVar3, new oa0(fx3Var, w80Var3, new at5(new k82() { // from class: com.aibrowser.runtime.ac0
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj5) {
                            byte b17 = b14;
                            nm6 nm6Var = nm6.a;
                            String str8 = str7;
                            uk ukVar7 = ukVar6;
                            r46 r46Var6 = r46Var5;
                            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                            switch (b17) {
                                case 0:
                                    r46Var6.j(new ct5(zBooleanValue), ukVar7, str8);
                                    break;
                                default:
                                    r46Var6.j(new bt5(zBooleanValue), ukVar7, str8);
                                    break;
                            }
                            return nm6Var;
                        }
                    }, new k82() { // from class: com.aibrowser.runtime.ac0
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj5) {
                            byte b17 = b15;
                            nm6 nm6Var = nm6.a;
                            String str8 = str7;
                            uk ukVar7 = ukVar6;
                            r46 r46Var6 = r46Var5;
                            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                            switch (b17) {
                                case 0:
                                    r46Var6.j(new ct5(zBooleanValue), ukVar7, str8);
                                    break;
                                default:
                                    r46Var6.j(new bt5(zBooleanValue), ukVar7, str8);
                                    break;
                            }
                            return nm6Var;
                        }
                    }, new f30(r46Var5, ukVar6, str7, (byte) 3)), new z72() { // from class: com.aibrowser.runtime.yb0
                        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                        /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            wc0 wc0Var2;
                            String str8;
                            String strJ;
                            wc0 wc0Var3;
                            byte b17 = b16;
                            g11 g11Var = null;
                            nm6 nm6Var = nm6.a;
                            pa0 pa0Var2 = pa0Var;
                            switch (b17) {
                                case 0:
                                    uk ukVar7 = pa0Var2.d;
                                    if (ukVar7 != null) {
                                        pa0Var2.e.f(ukVar7, g80.m);
                                    }
                                    break;
                                case 1:
                                    uk ukVar8 = pa0Var2.d;
                                    if (ukVar8 != null) {
                                        pa0Var2.e.f(ukVar8, g80.k);
                                    }
                                    break;
                                case 2:
                                    uk ukVar9 = pa0Var2.d;
                                    if (ukVar9 != null) {
                                        pa0Var2.e.f(ukVar9, g80.l);
                                    }
                                    break;
                                case 3:
                                    pa0Var2.e.i(true);
                                    break;
                                case 4:
                                    uk ukVar10 = pa0Var2.d;
                                    if (ukVar10 != null) {
                                        ukVar10.b();
                                        WebView webView = ukVar10.B;
                                        if (webView.canGoBack()) {
                                            webView.goBack();
                                        }
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    uk ukVar11 = pa0Var2.d;
                                    if (ukVar11 != null) {
                                        ukVar11.b();
                                        WebView webView2 = ukVar11.B;
                                        if (webView2.canGoForward()) {
                                            webView2.goForward();
                                        }
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uk ukVar12 = pa0Var2.d;
                                    if (ukVar12 != null) {
                                        ukVar12.b();
                                        ukVar12.B.reload();
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uk ukVar13 = pa0Var2.d;
                                    if (ukVar13 != null) {
                                        ukVar13.b();
                                        ukVar13.B.stopLoading();
                                    }
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    uk ukVar14 = pa0Var2.d;
                                    if (ukVar14 != null) {
                                        boolean z7 = pa0Var2.c.g;
                                        boolean z8 = !z7;
                                        ukVar14.b();
                                        WebView webView3 = ukVar14.B;
                                        webView3.getSettings().setUseWideViewPort(z8);
                                        webView3.getSettings().setLoadWithOverviewMode(z8);
                                        webView3.setInitialScale(0);
                                        WebSettings settings = webView3.getSettings();
                                        String strB10 = ukVar14.k;
                                        if (!z7) {
                                            m35 m35Var = uk.C;
                                            strB10 = m78.b(strB10);
                                        }
                                        settings.setUserAgentString(strB10);
                                        xy5 xy5Var = ukVar14.e;
                                        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                        webView3.reload();
                                    }
                                    break;
                                case lo8.a /* 9 */:
                                    pa0Var2.e.h(pa0Var2.d);
                                    break;
                                case lo8.b /* 10 */:
                                    uk ukVar15 = pa0Var2.d;
                                    if (ukVar15 != null) {
                                        r46 r46Var6 = pa0Var2.e;
                                        m46 m46Var2 = (m46) r46Var6.o.k.getValue();
                                        String str9 = ((c46) r46Var6.l.getValue()).a;
                                        wz7 wz7Var = kg5.n;
                                        if (str9 == null || (strJ = j06.K0(str9).toString()) == null) {
                                            wc0Var2 = m46Var2.b;
                                            if (wc0Var2 != null) {
                                                str8 = wc0Var2.b;
                                            } else {
                                                str8 = null;
                                            }
                                            if (str8 == null) {
                                                str8 = "";
                                            }
                                            String str110 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str8, str110);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var2.b;
                                                if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        } else {
                                            if (strJ.length() <= 0) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                wc0Var2 = m46Var2.b;
                                                if (wc0Var2 != null) {
                                                    str8 = wc0Var2.b;
                                                } else {
                                                    str8 = null;
                                                }
                                                if (str8 == null) {
                                                    str8 = "";
                                                }
                                                String str111 = (String) r46Var6.n.k.getValue();
                                                wz7Var.getClass();
                                                strJ = wz7.j(str8, str111);
                                                if (strJ == null) {
                                                    wc0Var3 = m46Var2.b;
                                                    if (wc0Var3 != null) {
                                                        strJ = null;
                                                    } else {
                                                        strJ = null;
                                                    }
                                                    if (strJ == null) {
                                                        strJ = "";
                                                    }
                                                }
                                            }
                                        }
                                        wc0 wc0Var4 = m46Var2.b;
                                        if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                            qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                        }
                                        wz7Var.getClass();
                                        ukVar15.j(wz7.f(strJ));
                                    }
                                    break;
                                default:
                                    uk ukVar16 = pa0Var2.d;
                                    if (ukVar16 != null) {
                                        ukVar16.b();
                                        ukVar16.B.reload();
                                    }
                                    break;
                            }
                            return nm6Var;
                        }
                    }, new m8(1, pa0Var.e, r46.class, "selectAdjacent", "selectAdjacent$tabs(I)V", 0, (byte) 8)), av5Var, z5, z92Var, 24584 | (i8 & 458752));
                    i((m46) ku3Var3.getValue(), ukVar3, cpVar, r46Var4, zc0Var, ku3Var2, z92Var, 201224);
                    r46Var2 = r46Var4;
                    nu6Var2 = nu6Var4;
                    z4 = z5;
                } else {
                    w80Var2 = w80Var;
                    z92Var.Q();
                    nu6Var2 = nu6Var;
                    z4 = z2;
                    r46Var2 = r46Var;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    final w80 w80Var4 = w80Var2;
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.xb0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj5, Object obj6) {
                            ((Integer) obj6).getClass();
                            uc0.k(str, w80Var4, z4, r46Var2, nu6Var2, (z92) obj5, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i5 |= 384;
            z2 = z;
            i3 = i5 | 9216;
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z92Var.N(i3 & 1, z3)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        z2 = false;
                    }
                    ns6VarA = oh3.a(z92Var);
                    if (ns6VarA == null) {
                        lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    ks6 ks6VarF1 = ds3.f0(hq2.z(ns6VarA), z92Var);
                    o31 o31VarY2 = hq2.y(ns6VarA);
                    g35Var = f35.a;
                    r46Var3 = (r46) vp2.B(g35Var.b(r46.class), ns6VarA, ks6VarF1, o31VarY2, z92Var);
                    ns6VarA2 = oh3.a(z92Var);
                    if (ns6VarA2 == null) {
                        lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        nu6Var3 = (nu6) vp2.B(g35Var.b(nu6.class), ns6VarA2, ds3.f0(hq2.z(ns6VarA2), z92Var), hq2.y(ns6VarA2), z92Var);
                        i4 = i3 & (-64513);
                    }
                } else {
                    if (i6 != 0) {
                        z2 = false;
                    }
                    ns6VarA = oh3.a(z92Var);
                    if (ns6VarA == null) {
                        lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    ks6 ks6VarF2 = ds3.f0(hq2.z(ns6VarA), z92Var);
                    o31 o31VarY3 = hq2.y(ns6VarA);
                    g35Var = f35.a;
                    r46Var3 = (r46) vp2.B(g35Var.b(r46.class), ns6VarA, ks6VarF2, o31VarY3, z92Var);
                    ns6VarA2 = oh3.a(z92Var);
                    if (ns6VarA2 == null) {
                        lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        nu6Var3 = (nu6) vp2.B(g35Var.b(nu6.class), ns6VarA2, ds3.f0(hq2.z(ns6VarA2), z92Var), hq2.y(ns6VarA2), z92Var);
                        i4 = i3 & (-64513);
                    }
                }
                z5 = z2;
                z92Var.q();
                context = (Context) z92Var.j(ie.b);
                ku3VarY = qp2.y(r46Var3.o, z92Var);
                ns6VarA3 = oh3.a(z92Var);
                if (ns6VarA3 != null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                final byte b17 = 1;
                cpVar = ((p90) vp2.B(f35.a.b(p90.class), ns6VarA3, ds3.f0(hq2.z(ns6VarA3), z92Var), hq2.y(ns6VarA3), z92Var)).b;
                ku3 ku3VarY4 = qp2.y((mz4) cpVar.f, z92Var);
                objK = z92Var.K();
                obj = dx0.a;
                if (objK == obj) {
                    objK = new av5();
                    z92Var.g0(objK);
                }
                av5Var = (av5) objK;
                ku3VarY2 = qp2.y(nu6Var3.e, z92Var);
                strB = ao2.B(R.string.web_apps_installed, z92Var);
                strB2 = ao2.B(R.string.web_apps_install_failed, z92Var);
                hu6 hu6Var2 = ((mu6) ku3VarY2.getValue()).c;
                zF = z92Var.f(ku3VarY2) | z92Var.f(strB) | z92Var.f(strB2) | z92Var.h(nu6Var3);
                int i11 = i4;
                objK2 = z92Var.K();
                if (zF) {
                    nu6 nu6Var6 = nu6Var3;
                    z6 z6Var2 = new z6(strB, strB2, av5Var, nu6Var6, ku3VarY2, null, (byte) 3);
                    nu6Var4 = nu6Var6;
                    z92Var.g0(z6Var2);
                    objK2 = z6Var2;
                } else {
                    nu6 nu6Var7 = nu6Var3;
                    z6 z6Var3 = new z6(strB, strB2, av5Var, nu6Var7, ku3VarY2, null, (byte) 3);
                    nu6Var4 = nu6Var7;
                    z92Var.g0(z6Var3);
                    objK2 = z6Var3;
                }
                rl3.i((o82) objK2, z92Var, hu6Var2);
                int i12 = i11 << 9;
                r46Var4 = r46Var3;
                e(str, (m46) ku3VarY.getValue(), cpVar, av5Var, w80Var, r46Var4, z92Var, (i11 & 14) | 3648 | (i12 & 57344) | 262144);
                wc0Var = ((m46) ku3VarY.getValue()).b;
                if (wc0Var != null) {
                    str2 = wc0Var.a;
                } else {
                    str2 = null;
                }
                zF2 = z92Var.f(str2) | z92Var.d(((Number) ku3VarY4.getValue()).intValue());
                objK3 = z92Var.K();
                if (zF2) {
                    if (wc0Var != null) {
                        linkedHashMap = (LinkedHashMap) cpVar.d;
                        str3 = wc0Var.a;
                        obj2 = linkedHashMap.get(str3);
                        if (obj2 == null) {
                            eh0Var = (eh0) cpVar.b;
                            context2 = (Context) cpVar.c;
                            context2.getClass();
                            str4 = wc0Var.a;
                            if (wc0Var.g) {
                                dd0Var = dd0.l;
                            } else {
                                dd0Var = dd0.k;
                            }
                            str4.getClass();
                            if (j06.o0(str4)) {
                                lw.n("A browser engine requires a tab identifier.");
                                return;
                            }
                            if (dd0Var == dd0.l) {
                                wj2Var = (wj2) eh0Var.l;
                                synchronized (wj2Var) {
                                    if (!ru6.b("MULTI_PROFILE")) {
                                        throw new IllegalStateException("The installed WebView does not support isolated profiles.");
                                    }
                                    wj2Var.a();
                                    mz4Var = null;
                                    wj2Var.b++;
                                    String str8 = wj2Var.a;
                                    str5 = str8;
                                }
                            } else {
                                mz4Var = null;
                                str5 = null;
                            }
                            uk ukVar7 = new uk(context2, dd0Var, str5, (oz5) eh0Var.m, new n8(0, (wj2) eh0Var.l, wj2.class, "release", "release()V", 0, (byte) 5));
                            ukVar7.j(wc0Var.b);
                            linkedHashMap.put(str3, ukVar7);
                            obj3 = ukVar7;
                        } else {
                            mz4Var = null;
                            obj3 = obj2;
                        }
                        uk ukVar8 = (uk) obj3;
                        while (r4.hasNext()) {
                            ((uk) entry.getValue()).n(qp2.o((String) entry.getKey(), wc0Var.a));
                        }
                        cpVar.l(wc0Var.a);
                        objK3 = ukVar8;
                    } else {
                        mz4Var = null;
                        objK3 = null;
                    }
                    z92Var.g0(objK3);
                } else {
                    if (wc0Var != null) {
                        linkedHashMap = (LinkedHashMap) cpVar.d;
                        str3 = wc0Var.a;
                        obj2 = linkedHashMap.get(str3);
                        if (obj2 == null) {
                            eh0Var = (eh0) cpVar.b;
                            context2 = (Context) cpVar.c;
                            context2.getClass();
                            str4 = wc0Var.a;
                            if (wc0Var.g) {
                                dd0Var = dd0.l;
                            } else {
                                dd0Var = dd0.k;
                            }
                            str4.getClass();
                            if (j06.o0(str4)) {
                                lw.n("A browser engine requires a tab identifier.");
                                return;
                            }
                            if (dd0Var == dd0.l) {
                                wj2Var = (wj2) eh0Var.l;
                                synchronized (wj2Var) {
                                    if (!ru6.b("MULTI_PROFILE")) {
                                        throw new IllegalStateException("The installed WebView does not support isolated profiles.");
                                    }
                                    wj2Var.a();
                                    mz4Var = null;
                                    wj2Var.b++;
                                    String str9 = wj2Var.a;
                                    str5 = str9;
                                }
                            } else {
                                mz4Var = null;
                                str5 = null;
                            }
                            uk ukVar9 = new uk(context2, dd0Var, str5, (oz5) eh0Var.m, new n8(0, (wj2) eh0Var.l, wj2.class, "release", "release()V", 0, (byte) 5));
                            ukVar9.j(wc0Var.b);
                            linkedHashMap.put(str3, ukVar9);
                            obj3 = ukVar9;
                        } else {
                            mz4Var = null;
                            obj3 = obj2;
                        }
                        uk ukVar10 = (uk) obj3;
                        while (r4.hasNext()) {
                            ((uk) entry.getValue()).n(qp2.o((String) entry.getKey(), wc0Var.a));
                        }
                        cpVar.l(wc0Var.a);
                        objK3 = ukVar10;
                    } else {
                        mz4Var = null;
                        objK3 = null;
                    }
                    z92Var.g0(objK3);
                }
                ukVar = (uk) objK3;
                ga0Var = (ga0) z92Var.j(ha0.a);
                activity = (Activity) z92Var.j(qg3.a);
                rd3VarM = ((od3) z92Var.j(ch3.a)).m();
                Object[] objArr2 = {ukVar, ga0Var, activity, rd3VarM};
                zH = z92Var.h(ukVar) | z92Var.h(ga0Var) | z92Var.h(activity) | z92Var.h(rd3VarM);
                objK4 = z92Var.K();
                if (zH) {
                    objK4 = new wb0((Object) ukVar, (Object) rd3VarM, (Object) activity, (Object) ga0Var, (byte) 0);
                    z92Var.g0(objK4);
                } else {
                    objK4 = new wb0((Object) ukVar, (Object) rd3VarM, (Object) activity, (Object) ga0Var, (byte) 0);
                    z92Var.g0(objK4);
                }
                rl3.h(objArr2, (k82) objK4, z92Var);
                if (ukVar != null) {
                    mz4Var2 = ukVar.z;
                } else {
                    mz4Var2 = mz4Var;
                }
                if (mz4Var2 == null) {
                    z92Var.W(534156268);
                    z92Var.p(false);
                    objY = mz4Var;
                } else {
                    z92Var.W(1818346165);
                    objY = qp2.y(mz4Var2, z92Var);
                    z92Var.p(false);
                }
                if (objY == null) {
                    z92Var.W(1818347213);
                    objK19 = z92Var.K();
                    if (objK19 == dx0.a) {
                        objK19 = ip2.A(new q90());
                        z92Var.g0(objK19);
                    }
                    objY = (ku3) objK19;
                    z6 = false;
                } else {
                    z6 = false;
                    z92Var.W(1818345725);
                }
                z92Var.p(z6);
                ?? r11 = objY;
                String strB10 = ao2.B(R.string.browser_page_action_failed, z92Var);
                String strB11 = ao2.B(R.string.browser_protection_update_failed, z92Var);
                q90Var = (q90) r11.getValue();
                k82Var = w80Var.i;
                objK5 = z92Var.K();
                obj4 = dx0.a;
                if (objK5 == obj4) {
                    objK5 = ip2.A(mz4Var);
                    z92Var.g0(objK5);
                }
                ku3Var = (ku3) objK5;
                strB3 = ao2.B(R.string.browser_tool_failed, z92Var);
                zH2 = z92Var.h(r46Var4) | z92Var.h(ukVar) | z92Var.f(k82Var);
                objK6 = z92Var.K();
                b = 7;
                if (zH2) {
                    objK6 = new p6(r46Var4, ukVar, k82Var, b);
                    z92Var.g0(objK6);
                } else {
                    objK6 = new p6(r46Var4, ukVar, k82Var, b);
                    z92Var.g0(objK6);
                }
                k82 k82Var6 = (k82) objK6;
                zH3 = z92Var.h(r46Var4) | z92Var.f(strB3);
                objK7 = z92Var.K();
                if (zH3) {
                    objK7 = new v(r46Var4, strB3, (byte) 22);
                    z92Var.g0(objK7);
                } else {
                    objK7 = new v(r46Var4, strB3, (byte) 22);
                    z92Var.g0(objK7);
                }
                k82Var2 = (k82) objK7;
                objK8 = z92Var.K();
                if (objK8 == obj4) {
                    objK8 = rl3.A(z92Var);
                    z92Var.g0(objK8);
                }
                d31Var = (d31) objK8;
                strB4 = ao2.B(R.string.browser_read_aloud_empty, z92Var);
                strB5 = ao2.B(R.string.browser_read_aloud_unavailable, z92Var);
                strB6 = ao2.B(R.string.browser_read_aloud_voice_required, z92Var);
                strB7 = ao2.B(R.string.browser_read_aloud_failed, z92Var);
                zF3 = z92Var.f(k82Var2) | z92Var.f(strB4) | z92Var.f(strB5) | z92Var.f(strB6) | z92Var.f(strB7);
                objK9 = z92Var.K();
                if (zF3) {
                    objK9 = new kg(k82Var2, strB4, strB5, strB6, strB7);
                    z92Var.g0(objK9);
                } else {
                    objK9 = new kg(k82Var2, strB4, strB5, strB6, strB7);
                    z92Var.g0(objK9);
                }
                xgVarA = hs8.a((k82) objK9, z92Var);
                z72 z72VarE2 = ha8.e(k82Var6, k82Var2, z92Var, 0);
                z72 z72VarD2 = ha8.d(k82Var6, k82Var2, z92Var);
                zH4 = z92Var.h(q90Var);
                objK10 = z92Var.K();
                if (zH4) {
                    objK10 = new f8(q90Var, ku3Var, (byte) 14);
                    z92Var.g0(objK10);
                } else {
                    objK10 = new f8(q90Var, ku3Var, (byte) 14);
                    z92Var.g0(objK10);
                }
                z72 z72Var6 = (z72) objK10;
                zH5 = z92Var.h(ukVar) | z92Var.f(k82Var2) | z92Var.f(strB4) | z92Var.h(d31Var) | z92Var.h(xgVarA);
                objK11 = z92Var.K();
                if (zH5) {
                    objK11 = new ph((Object) ukVar, (Object) k82Var2, strB4, (Object) d31Var, (Object) xgVarA, (byte) 1);
                    ukVar2 = ukVar;
                    xgVar = xgVarA;
                    z92Var.g0(objK11);
                } else {
                    objK11 = new ph((Object) ukVar, (Object) k82Var2, strB4, (Object) d31Var, (Object) xgVarA, (byte) 1);
                    ukVar2 = ukVar;
                    xgVar = xgVarA;
                    z92Var.g0(objK11);
                }
                z72 z72Var7 = (z72) objK11;
                zH6 = z92Var.h(xgVar);
                objK12 = z92Var.K();
                if (zH6) {
                    objK12 = new n8(0, xgVar, xg.class, "stop", "stop()V", 0, (byte) 16);
                    z92Var.g0(objK12);
                } else {
                    objK12 = new n8(0, xgVar, xg.class, "stop", "stop()V", 0, (byte) 16);
                    z92Var.g0(objK12);
                }
                z72 z72Var8 = (z72) ((zy2) objK12);
                zc0 zc0Var2 = new zc0(new yc0(z72VarE2, z72VarD2, z72Var6, z72Var7, z72Var8), ku3Var);
                objK13 = z92Var.K();
                if (objK13 == obj4) {
                    objK13 = rl3.A(z92Var);
                    z92Var.g0(objK13);
                }
                d31Var2 = (d31) objK13;
                j84VarA = h84.a(z92Var);
                objK14 = z92Var.K();
                if (objK14 == obj4) {
                    objK14 = ip2.A(mz4Var);
                    z92Var.g0(objK14);
                }
                ku3Var2 = (ku3) objK14;
                zH7 = z92Var.h(ukVar2);
                objK15 = z92Var.K();
                b2 = 3;
                if (zH7) {
                    objK15 = new tu(ku3Var2, ukVar2, mz4Var, b2);
                    z92Var.g0(objK15);
                } else {
                    objK15 = new tu(ku3Var2, ukVar2, mz4Var, b2);
                    z92Var.g0(objK15);
                }
                rl3.i((o82) objK15, z92Var, ukVar2);
                k82 k82Var7 = w80Var.o;
                zH8 = z92Var.h(ukVar2);
                objK16 = z92Var.K();
                if (zH8) {
                    objK16 = new v(ku3Var2, ukVar2, (byte) 21);
                    z92Var.g0(objK16);
                } else {
                    objK16 = new v(ku3Var2, ukVar2, (byte) 21);
                    z92Var.g0(objK16);
                }
                w80Var2 = w80Var;
                m(context, wc0Var, ukVar2, cpVar, r46Var4, strB10, new ls1(k82Var7, (k82) objK16), z92Var, 36864);
                ukVar3 = ukVar2;
                d(ukVar3, z92Var, 0);
                m46 m46Var2 = (m46) ku3VarY.getValue();
                q90 q90Var3 = (q90) r11.getValue();
                k24 k24Var2 = new k24(ao2.B(R.string.browser_offline_saved, z92Var), ao2.B(R.string.browser_offline_failed, z92Var));
                g84 g84VarB2 = ga8.b(z92Var);
                j84 j84VarA3 = h84.a(z92Var);
                zH9 = z92Var.h(ukVar3) | z92Var.h(nu6Var4) | z92Var.h(j84VarA);
                objK17 = z92Var.K();
                if (zH9) {
                    objK17 = new f30(ukVar3, nu6Var4, j84VarA, (byte) 2);
                    z92Var.g0(objK17);
                } else {
                    objK17 = new f30(ukVar3, nu6Var4, j84VarA, (byte) 2);
                    z92Var.g0(objK17);
                }
                z72 z72Var9 = (z72) objK17;
                zH10 = z92Var.h(d31Var2) | z92Var.h(r46Var4) | z92Var.h(cpVar) | z92Var.f(ku3VarY);
                objK18 = z92Var.K();
                if (zH10) {
                    ye yeVar2 = new ye((Object) d31Var2, (Object) r46Var4, (Object) cpVar, (Object) ku3VarY, (byte) 2);
                    ku3Var3 = ku3VarY;
                    z92Var.g0(yeVar2);
                    objK18 = yeVar2;
                } else {
                    ye yeVar3 = new ye((Object) d31Var2, (Object) r46Var4, (Object) cpVar, (Object) ku3VarY, (byte) 2);
                    ku3Var3 = ku3VarY;
                    z92Var.g0(yeVar3);
                    objK18 = yeVar3;
                }
                z72 z72Var10 = (z72) objK18;
                final pa0 pa0Var2 = new pa0(context, m46Var2, q90Var3, ukVar3, r46Var4, strB10, strB11, zc0Var2, k24Var2, g84VarB2, j84VarA3, z72Var9, z72Var10);
                final byte b18 = 0;
                ?? r6 = new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b19 = b18;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b19) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str111 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str111);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str112 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str112);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                };
                k82 k82Var8 = w80Var2.i;
                m8 m8Var2 = new m8(1, r46Var4, r46.class, "updateAddress", "updateAddress$tabs(Ljava/lang/String;)V", 0, (byte) 9);
                f8 f8Var2 = new f8(pa0Var2, k82Var8, (byte) 15);
                final byte b19 = 4;
                ?? r15 = new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b110 = b19;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b110) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str112 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str112);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str113 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str113);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                };
                final byte b20 = 5;
                ?? r7 = new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b110 = b20;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b110) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str113 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str113);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str114 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str114);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                };
                final byte b21 = 6;
                ?? r8 = new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b110 = b21;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b110) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str114 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str114);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str115 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str115);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                };
                final byte b22 = 7;
                ?? r9 = new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b110 = b22;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b110) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str115 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str115);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str116 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str116);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                };
                n8 n8Var6 = new n8(0, r46Var4, r46.class, "toggleBookmark", "toggleBookmark$tabs()V", 0, (byte) 15);
                final byte b23 = 8;
                ?? r12 = new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b110 = b23;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b110) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str116 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str116);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str117 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str117);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                };
                final byte b110 = 9;
                ?? r13 = new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b111 = b110;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b111) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str117 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str117);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str118 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str118);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                };
                Class<uc0> cls2 = uc0.class;
                int i13 = 1;
                int i14 = 0;
                n8 n8Var7 = new n8(i14, pa0Var2, cls2, "shareCurrentPage", "shareCurrentPage(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i13, (byte) 11);
                n8 n8Var8 = new n8(i14, pa0Var2, cls2, "openCurrentPageExternally", "openCurrentPageExternally(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i13, (byte) 12);
                n8 n8Var9 = new n8(i14, pa0Var2, cls2, "printCurrentPage", "printCurrentPage(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i13, (byte) 13);
                n8 n8Var10 = new n8(i14, pa0Var2, cls2, "saveCurrentPageOffline", "saveCurrentPageOffline(Lcom/aibrowser/feature/tabs/BrowserScreenEnvironment;)V", i13, (byte) 14);
                yc0 yc0Var2 = zc0Var2.a;
                final byte b111 = 10;
                final byte b112 = 11;
                fx3 fx3Var2 = new fx3(m8Var2, f8Var2, r15, r7, r8, r9, n8Var6, r12, r13, z72Var10, z72Var9, r6, z72Var7, z72Var8, n8Var7, n8Var8, n8Var9, n8Var10, yc0Var2.a, yc0Var2.b, new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b113 = b111;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b113) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str118 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str118);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str119 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str119);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                }, yc0Var2.c, new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b113 = b112;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b113) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str119 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str119);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str1110 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str1110);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                }, new f0(pa0Var2, (byte) 19));
                final byte b113 = 2;
                w80 w80Var5 = new w80(w80Var2.a, w80Var2.b, w80Var2.c, w80Var2.d, w80Var2.e, w80Var2.f, w80Var2.g, w80Var2.h, w80Var2.i, w80Var2.j, new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b114 = b17;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b114) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str1110 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str1110);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str1111 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str1111);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                }, new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str10;
                        String strJ;
                        wc0 wc0Var3;
                        byte b114 = b113;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b114) {
                            case 0:
                                uk ukVar11 = pa0Var3.d;
                                if (ukVar11 != null) {
                                    pa0Var3.e.f(ukVar11, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    ukVar14.b();
                                    WebView webView = ukVar14.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView2 = ukVar15.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    ukVar16.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar18.b();
                                    WebView webView3 = ukVar18.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar18.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar18.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    r46 r46Var6 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var6.o.k.getValue();
                                    String str11 = ((c46) r46Var6.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str11 == null || (strJ = j06.K0(str11).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str10 = wc0Var2.b;
                                        } else {
                                            str10 = null;
                                        }
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str1111 = (String) r46Var6.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str10, str1111);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str10 = wc0Var2.b;
                                            } else {
                                                str10 = null;
                                            }
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            String str1112 = (String) r46Var6.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str10, str1112);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var6), null, null, new q46(r46Var6, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar19.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    ukVar110.b();
                                    ukVar110.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                }, r6, w80Var2.n, w80Var2.o);
                final r46 r46Var6 = pa0Var2.e;
                final uk ukVar11 = pa0Var2.d;
                final String str10 = pa0Var2.g;
                final byte b114 = 0;
                final byte b115 = 1;
                final byte b116 = 3;
                b((m46) ku3Var3.getValue(), (q90) r11.getValue(), ukVar3, new oa0(fx3Var2, w80Var5, new at5(new k82() { // from class: com.aibrowser.runtime.ac0
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj5) {
                        byte b117 = b114;
                        nm6 nm6Var = nm6.a;
                        String str11 = str10;
                        uk ukVar12 = ukVar11;
                        r46 r46Var7 = r46Var6;
                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                        switch (b117) {
                            case 0:
                                r46Var7.j(new ct5(zBooleanValue), ukVar12, str11);
                                break;
                            default:
                                r46Var7.j(new bt5(zBooleanValue), ukVar12, str11);
                                break;
                        }
                        return nm6Var;
                    }
                }, new k82() { // from class: com.aibrowser.runtime.ac0
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj5) {
                        byte b117 = b115;
                        nm6 nm6Var = nm6.a;
                        String str11 = str10;
                        uk ukVar12 = ukVar11;
                        r46 r46Var7 = r46Var6;
                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                        switch (b117) {
                            case 0:
                                r46Var7.j(new ct5(zBooleanValue), ukVar12, str11);
                                break;
                            default:
                                r46Var7.j(new bt5(zBooleanValue), ukVar12, str11);
                                break;
                        }
                        return nm6Var;
                    }
                }, new f30(r46Var6, ukVar11, str10, (byte) 3)), new z72() { // from class: com.aibrowser.runtime.yb0
                    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        wc0 wc0Var2;
                        String str11;
                        String strJ;
                        wc0 wc0Var3;
                        byte b117 = b116;
                        g11 g11Var = null;
                        nm6 nm6Var = nm6.a;
                        pa0 pa0Var3 = pa0Var2;
                        switch (b117) {
                            case 0:
                                uk ukVar12 = pa0Var3.d;
                                if (ukVar12 != null) {
                                    pa0Var3.e.f(ukVar12, g80.m);
                                }
                                break;
                            case 1:
                                uk ukVar13 = pa0Var3.d;
                                if (ukVar13 != null) {
                                    pa0Var3.e.f(ukVar13, g80.k);
                                }
                                break;
                            case 2:
                                uk ukVar14 = pa0Var3.d;
                                if (ukVar14 != null) {
                                    pa0Var3.e.f(ukVar14, g80.l);
                                }
                                break;
                            case 3:
                                pa0Var3.e.i(true);
                                break;
                            case 4:
                                uk ukVar15 = pa0Var3.d;
                                if (ukVar15 != null) {
                                    ukVar15.b();
                                    WebView webView = ukVar15.B;
                                    if (webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                uk ukVar16 = pa0Var3.d;
                                if (ukVar16 != null) {
                                    ukVar16.b();
                                    WebView webView2 = ukVar16.B;
                                    if (webView2.canGoForward()) {
                                        webView2.goForward();
                                    }
                                }
                                break;
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                uk ukVar17 = pa0Var3.d;
                                if (ukVar17 != null) {
                                    ukVar17.b();
                                    ukVar17.B.reload();
                                }
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                uk ukVar18 = pa0Var3.d;
                                if (ukVar18 != null) {
                                    ukVar18.b();
                                    ukVar18.B.stopLoading();
                                }
                                break;
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                uk ukVar19 = pa0Var3.d;
                                if (ukVar19 != null) {
                                    boolean z7 = pa0Var3.c.g;
                                    boolean z8 = !z7;
                                    ukVar19.b();
                                    WebView webView3 = ukVar19.B;
                                    webView3.getSettings().setUseWideViewPort(z8);
                                    webView3.getSettings().setLoadWithOverviewMode(z8);
                                    webView3.setInitialScale(0);
                                    WebSettings settings = webView3.getSettings();
                                    String strB12 = ukVar19.k;
                                    if (!z7) {
                                        m35 m35Var = uk.C;
                                        strB12 = m78.b(strB12);
                                    }
                                    settings.setUserAgentString(strB12);
                                    xy5 xy5Var = ukVar19.e;
                                    xy5Var.j(null, q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, z8, 0, null, null, 959));
                                    webView3.reload();
                                }
                                break;
                            case lo8.a /* 9 */:
                                pa0Var3.e.h(pa0Var3.d);
                                break;
                            case lo8.b /* 10 */:
                                uk ukVar110 = pa0Var3.d;
                                if (ukVar110 != null) {
                                    r46 r46Var7 = pa0Var3.e;
                                    m46 m46Var3 = (m46) r46Var7.o.k.getValue();
                                    String str12 = ((c46) r46Var7.l.getValue()).a;
                                    wz7 wz7Var = kg5.n;
                                    if (str12 == null || (strJ = j06.K0(str12).toString()) == null) {
                                        wc0Var2 = m46Var3.b;
                                        if (wc0Var2 != null) {
                                            str11 = wc0Var2.b;
                                        } else {
                                            str11 = null;
                                        }
                                        if (str11 == null) {
                                            str11 = "";
                                        }
                                        String str1112 = (String) r46Var7.n.k.getValue();
                                        wz7Var.getClass();
                                        strJ = wz7.j(str11, str1112);
                                        if (strJ == null) {
                                            wc0Var3 = m46Var3.b;
                                            if (wc0Var3 != null || (strJ = wc0Var3.c) == null || j06.o0(strJ) || strJ.equals("New tab")) {
                                                strJ = null;
                                            }
                                            if (strJ == null) {
                                                strJ = "";
                                            }
                                        }
                                    } else {
                                        if (strJ.length() <= 0) {
                                            strJ = null;
                                        }
                                        if (strJ == null) {
                                            wc0Var2 = m46Var3.b;
                                            if (wc0Var2 != null) {
                                                str11 = wc0Var2.b;
                                            } else {
                                                str11 = null;
                                            }
                                            if (str11 == null) {
                                                str11 = "";
                                            }
                                            String str1113 = (String) r46Var7.n.k.getValue();
                                            wz7Var.getClass();
                                            strJ = wz7.j(str11, str1113);
                                            if (strJ == null) {
                                                wc0Var3 = m46Var3.b;
                                                if (wc0Var3 != null) {
                                                    strJ = null;
                                                } else {
                                                    strJ = null;
                                                }
                                                if (strJ == null) {
                                                    strJ = "";
                                                }
                                            }
                                        }
                                    }
                                    wc0 wc0Var4 = m46Var3.b;
                                    if (wc0Var4 != null && !wc0Var4.g && !j06.o0(strJ)) {
                                        qp2.U(b91.D(r46Var7), null, null, new q46(r46Var7, strJ, g11Var, (byte) 2), 3);
                                    }
                                    wz7Var.getClass();
                                    ukVar110.j(wz7.f(strJ));
                                }
                                break;
                            default:
                                uk ukVar111 = pa0Var3.d;
                                if (ukVar111 != null) {
                                    ukVar111.b();
                                    ukVar111.B.reload();
                                }
                                break;
                        }
                        return nm6Var;
                    }
                }, new m8(1, pa0Var2.e, r46.class, "selectAdjacent", "selectAdjacent$tabs(I)V", 0, (byte) 8)), av5Var, z5, z92Var, 24584 | (i12 & 458752));
                i((m46) ku3Var3.getValue(), ukVar3, cpVar, r46Var4, zc0Var2, ku3Var2, z92Var, 201224);
                r46Var2 = r46Var4;
                nu6Var2 = nu6Var4;
                z4 = z5;
            } else {
                w80Var2 = w80Var;
                z92Var.Q();
                nu6Var2 = nu6Var;
                z4 = z2;
                r46Var2 = r46Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                final w80 w80Var6 = w80Var2;
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.xb0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        uc0.k(str, w80Var6, z4, r46Var2, nu6Var2, (z92) obj5, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }

        public static final void l(final m46 m46Var, final q90 q90Var, final uk ukVar, final oa0 oa0Var, final boolean z, lq3 lq3Var, z92 z92Var, int i) {
            m46 m46Var2;
            oa0 oa0Var2;
            z92Var.X(203750975);
            int i2 = i | (z92Var.h(m46Var) ? 4 : 2) | (z92Var.h(q90Var) ? 32 : 16) | (z92Var.f(ukVar) ? 256 : 128) | (z92Var.f(oa0Var) ? 2048 : 1024) | (z92Var.g(z) ? 16384 : 8192) | (z92Var.f(lq3Var) ? 131072 : 65536);
            if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
                Object objK = z92Var.K();
                wz7 wz7Var = dx0.a;
                if (objK == wz7Var) {
                    objK = ip2.A(Boolean.FALSE);
                    z92Var.g0(objK);
                }
                final ku3 ku3Var = (ku3) objK;
                m46Var2 = m46Var;
                oa0Var2 = oa0Var;
                qp2.a(lq3Var.y0(qt5.c), ds3.e0(-1208191131, new p82() { // from class: com.aibrowser.runtime.dc0
                    @Override // com.aibrowser.runtime.p82
                    public final Object f(Object obj, Object obj2, Object obj3) {
                        y5 y5Var = (y5) obj;
                        z92 z92Var2 = (z92) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        y5Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= (iIntValue & 8) == 0 ? z92Var2.f(y5Var) : z92Var2.h(y5Var) ? 4 : 2;
                        }
                        if (z92Var2.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                            x5 x5Var = y5Var.a;
                            x5 x5Var2 = x5.m;
                            m46 m46Var3 = m46Var;
                            int i3 = iIntValue;
                            q90 q90Var2 = q90Var;
                            uk ukVar2 = ukVar;
                            oa0 oa0Var3 = oa0Var;
                            ku3 ku3Var2 = ku3Var;
                            wz7 wz7Var2 = dx0.a;
                            if (x5Var != x5Var2 || y5Var.b || z) {
                                z92Var2.W(-1395456929);
                                Object objK2 = z92Var2.K();
                                if (objK2 == wz7Var2) {
                                    objK2 = new b8(ku3Var2, (byte) 16);
                                    z92Var2.g0(objK2);
                                }
                                uc0.f(m46Var3, q90Var2, ukVar2, oa0Var3, (z72) objK2, y5Var, qt5.c, z92Var2, ((i3 << 15) & 458752) | 1597448);
                                z92Var2.p(false);
                            } else {
                                z92Var2.W(-1395964802);
                                zy1 zy1Var = qt5.c;
                                la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var2, 0);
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
                                qu2.M(wz7.p, z92Var2, la5VarA);
                                qu2.M(wz7.o, z92Var2, zl4VarL);
                                qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                                qu2.F(z92Var2);
                                qu2.M(wz7.n, z92Var2, lq3VarD0);
                                Object objK3 = z92Var2.K();
                                if (objK3 == wz7Var2) {
                                    objK3 = new b8(ku3Var2, (byte) 15);
                                    z92Var2.g0(objK3);
                                }
                                uc0.f(m46Var3, q90Var2, ukVar2, oa0Var3, (z72) objK3, y5Var, new y63(1.0f, true), z92Var2, ((i3 << 15) & 458752) | 24584);
                                uc0.c(oa0Var3.b, z92Var2, 0);
                                z92Var2.p(true);
                                z92Var2.p(false);
                            }
                        } else {
                            z92Var2.Q();
                        }
                        return nm6.a;
                    }
                }, z92Var), z92Var, 48);
                if (((Boolean) ku3Var.getValue()).booleanValue()) {
                    z92Var.W(1157792890);
                    h55 h55Var = m46Var2.l;
                    wc0 wc0Var = m46Var2.b;
                    boolean z2 = (wc0Var == null || wc0Var.g) ? false : true;
                    at5 at5Var = oa0Var2.c;
                    Object objK2 = z92Var.K();
                    if (objK2 == wz7Var) {
                        objK2 = new b8(ku3Var, (byte) 14);
                        z92Var.g0(objK2);
                    }
                    O(q90Var, h55Var, z2, at5Var, (z72) objK2, z92Var, (14 & (i2 >> 3)) | 24576);
                    z92Var.p(false);
                } else {
                    z92Var.W(1158078307);
                    z92Var.p(false);
                }
            } else {
                m46Var2 = m46Var;
                oa0Var2 = oa0Var;
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ec0(m46Var2, q90Var, ukVar, oa0Var2, z, lq3Var, i);
            }
        }

        public static final void m(Context context, wc0 wc0Var, uk ukVar, cp cpVar, r46 r46Var, String str, ls1 ls1Var, z92 z92Var, int i) {
            int i2;
            z92Var.X(-1007263743);
            if ((i & 6) == 0) {
                i2 = (z92Var.h(context) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= z92Var.h(wc0Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= (i & 512) == 0 ? z92Var.f(ukVar) : z92Var.h(ukVar) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= (i & 4096) == 0 ? z92Var.f(cpVar) : z92Var.h(cpVar) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= (i & 32768) == 0 ? z92Var.f(r46Var) : z92Var.h(r46Var) ? 16384 : 8192;
            }
            if ((i & 196608) == 0) {
                i2 |= z92Var.f(str) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i2 |= z92Var.f(ls1Var) ? 1048576 : 524288;
            }
            int i3 = i2;
            if (z92Var.N(i3 & 1, (i3 & 599187) != 599186)) {
                Object objK = z92Var.K();
                wz7 wz7Var = dx0.a;
                if (objK == wz7Var) {
                    objK = ip2.A(null);
                    z92Var.g0(objK);
                }
                ku3 ku3Var = (ku3) objK;
                Object objK2 = z92Var.K();
                if (objK2 == wz7Var) {
                    objK2 = ip2.A(null);
                    z92Var.g0(objK2);
                }
                ku3 ku3Var2 = (ku3) objK2;
                Object objK3 = z92Var.K();
                if (objK3 == wz7Var) {
                    objK3 = ip2.A(null);
                    z92Var.g0(objK3);
                }
                ku3 ku3Var3 = (ku3) objK3;
                Object objK4 = z92Var.K();
                if (objK4 == wz7Var) {
                    objK4 = ip2.A(null);
                    z92Var.g0(objK4);
                }
                ku3 ku3Var4 = (ku3) objK4;
                m15 m15Var = new m15();
                Object objK5 = z92Var.K();
                if (objK5 == wz7Var) {
                    objK5 = new e8(ku3Var3, (byte) 8);
                    z92Var.g0(objK5);
                }
                k82 k82Var = (k82) objK5;
                boolean zH = z92Var.h(context);
                Object objK6 = z92Var.K();
                if (zH || objK6 == wz7Var) {
                    objK6 = new p6((Object) ku3Var3, (Object) ku3Var4, (Object) context, (byte) 8);
                    z92Var.g0(objK6);
                }
                k82 k82Var2 = (k82) objK6;
                wb0 wb0Var = new wb0((Object) ku3Var3, (Object) context, (Object) ku3Var4, (Object) m15Var, (byte) 1);
                k82Var.getClass();
                k82Var2.getClass();
                j84 j84VarA = h84.a(z92Var);
                m15Var.k = new w90(h84.b(new a5((byte) 2), j84VarA, k82Var, z92Var, 448, 0), h84.b(new a5((byte) 5), j84VarA, k82Var2, z92Var, 64, 0), h84.b(new a5((byte) 4), j84VarA, wb0Var, z92Var, 64, 0), j84VarA);
                Object objK7 = z92Var.K();
                if (objK7 == wz7Var) {
                    objK7 = new e8(ku3Var, (byte) 9);
                    z92Var.g0(objK7);
                }
                k82 k82Var3 = (k82) objK7;
                Object objK8 = z92Var.K();
                if (objK8 == wz7Var) {
                    objK8 = new e8(ku3Var2, (byte) 10);
                    z92Var.g0(objK8);
                }
                int i4 = i3 >> 3;
                int i5 = i4 & 7168;
                C(ukVar, wc0Var, cpVar, r46Var, new ms1(k82Var3, (k82) objK8, new rk1((Object) m15Var, ku3Var3, (Object) context, (Object) ku3Var4, (byte) 3), ls1Var.a, ls1Var.b), z92Var, ((i3 >> 6) & 14) | (i3 & 112) | 512 | (i4 & 896) | 4096 | i5);
                rl3.f(ukVar, new wb0(m15Var, ku3Var3, ku3Var4, ukVar), z92Var);
                String str2 = (String) ku3Var.getValue();
                Object objK9 = z92Var.K();
                if (objK9 == wz7Var) {
                    objK9 = new b8(ku3Var, (byte) 17);
                    z92Var.g0(objK9);
                }
                int i6 = i3 & 14;
                int i7 = (i3 >> 9) & 896;
                A(context, str2, str, r46Var, (z72) objK9, z92Var, i6 | 24576 | i7 | 4096 | i5);
                s80 s80Var = (s80) ku3Var2.getValue();
                ((wj2) r46Var.c.l).getClass();
                boolean zB = ru6.b("MULTI_PROFILE");
                Object objK10 = z92Var.K();
                if (objK10 == wz7Var) {
                    objK10 = new b8(ku3Var2, (byte) 6);
                    z92Var.g0(objK10);
                }
                w(context, s80Var, str, zB, r46Var, (z72) objK10, z92Var, i6 | 196608 | i7 | 32768 | (i3 & 57344));
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ua0(context, wc0Var, ukVar, cpVar, r46Var, str, ls1Var, i, (byte) 1);
            }
        }

        public static final void n(ku3 ku3Var, ku3 ku3Var2, gh4 gh4Var) {
            if (ku3Var.getValue() != gh4Var) {
                return;
            }
            ku3Var.setValue(null);
            File file = (File) ku3Var2.getValue();
            ku3Var2.setValue(null);
            if (file != null) {
                file.delete();
            }
            if (gh4Var != null) {
                ((uk) gh4Var.k).l(((v90) gh4Var.l).a, null);
            }
        }

        public static final void o(final m46 m46Var, q90 q90Var, oa0 oa0Var, yb0 yb0Var, z72 z72Var, m8 m8Var, final y5 y5Var, z92 z92Var, int i) {
            int i2;
            q90 q90Var2;
            oa0 oa0Var2;
            yb0 yb0Var2;
            z72 z72Var2;
            m8 m8Var2;
            z92Var.X(1535179290);
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? z92Var.f(m46Var) : z92Var.h(m46Var) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                q90Var2 = q90Var;
                i2 |= z92Var.h(q90Var2) ? 32 : 16;
            } else {
                q90Var2 = q90Var;
            }
            if ((i & 384) == 0) {
                oa0Var2 = oa0Var;
                i2 |= z92Var.f(oa0Var2) ? 256 : 128;
            } else {
                oa0Var2 = oa0Var;
            }
            if ((i & 3072) == 0) {
                yb0Var2 = yb0Var;
                i2 |= z92Var.h(yb0Var2) ? 2048 : 1024;
            } else {
                yb0Var2 = yb0Var;
            }
            if ((i & 24576) == 0) {
                z72Var2 = z72Var;
                i2 |= z92Var.h(z72Var2) ? 16384 : 8192;
            } else {
                z72Var2 = z72Var;
            }
            if ((196608 & i) == 0) {
                m8Var2 = m8Var;
                i2 |= z92Var.h(m8Var2) ? 131072 : 65536;
            } else {
                m8Var2 = m8Var;
            }
            if ((1572864 & i) == 0) {
                i2 |= (2097152 & i) == 0 ? z92Var.f(y5Var) : z92Var.h(y5Var) ? 1048576 : 524288;
            }
            int i3 = i2;
            if (z92Var.N(i3 & 1, (599187 & i3) != 599186)) {
                Object objK = z92Var.K();
                if (objK == dx0.a) {
                    objK = ip2.A(Boolean.FALSE);
                    z92Var.g0(objK);
                }
                final ku3 ku3Var = (ku3) objK;
                final yb0 yb0Var3 = yb0Var2;
                final q90 q90Var3 = q90Var2;
                final m8 m8Var3 = m8Var2;
                final z72 z72Var3 = z72Var2;
                final oa0 oa0Var3 = oa0Var2;
                q26.a(qt5.a, null, ((us0) z92Var.j(ws0.a)).F, 0L, 2.0f, 1.0f, ds3.e0(1998031413, new o82() { // from class: com.aibrowser.runtime.ta0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        y5 y5Var2 = y5Var;
                        x5 x5Var = y5Var2.a;
                        fx3 fx3Var = oa0Var3.a;
                        z92 z92Var2 = (z92) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        byte b = 0;
                        if (z92Var2.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                            zy1 zy1Var = qt5.a;
                            m46 m46Var2 = m46Var;
                            List list = m46Var2.a.a;
                            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((wc0) it.next()).a);
                            }
                            lq3 lq3VarX = ds3.X(z26.a(zy1Var, arrayList, new tc0(m8Var3, b)), 4.0f, 4.0f);
                            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                            int iHashCode = Long.hashCode(z92Var2.T);
                            zl4 zl4VarL = z92Var2.l();
                            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarX);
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
                            q90 q90Var4 = q90Var3;
                            yb0 yb0Var4 = yb0Var3;
                            z72 z72Var4 = z72Var3;
                            ku3 ku3Var2 = ku3Var;
                            wz7 wz7Var = dx0.a;
                            x5 x5Var2 = x5.k;
                            if (x5Var == x5Var2) {
                                z92Var2.W(335543410);
                                Object objK2 = z92Var2.K();
                                if (objK2 == wz7Var) {
                                    objK2 = new b8(ku3Var2, (byte) 9);
                                    z92Var2.g0(objK2);
                                }
                                uc0.v(m46Var2, q90Var4, fx3Var, yb0Var4, z72Var4, (z72) objK2, z92Var2, 196616);
                                z92Var2.p(false);
                            } else if (y5Var2.b) {
                                z92Var2.W(335942597);
                                Object objK3 = z92Var2.K();
                                if (objK3 == wz7Var) {
                                    objK3 = new b8(ku3Var2, (byte) 10);
                                    z92Var2.g0(objK3);
                                }
                                uc0.t(m46Var2, q90Var4, fx3Var, yb0Var4, z72Var4, (z72) objK3, z92Var2, 1769480);
                                z92Var2.p(false);
                            } else {
                                z92Var2.W(336302941);
                                uc0.G(m46Var2, q90Var4, fx3Var, z72Var4, x5Var != x5Var2, null, false, z92Var2, 8, 96);
                                z92Var2 = z92Var2;
                                Object objK4 = z92Var2.K();
                                if (objK4 == wz7Var) {
                                    objK4 = new b8(ku3Var2, (byte) 11);
                                    z92Var2.g0(objK4);
                                }
                                uc0.L(m46Var2, q90Var4, fx3Var, yb0Var4, z72Var4, (z72) objK4, z92Var2, 196616);
                                z92Var2.p(false);
                            }
                            z92Var2.p(true);
                        } else {
                            z92Var2.Q();
                        }
                        return nm6.a;
                    }
                }, z92Var), z92Var, 12804102, 74);
                int i4 = i3 << 3;
                q(ku3Var, m46Var, q90Var, oa0Var, y5Var, z92Var, (i4 & 7168) | (i4 & 112) | 70 | (i4 & 896) | (57344 & (i3 >> 6)));
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ua0(m46Var, q90Var, oa0Var, yb0Var, z72Var, m8Var, y5Var, i, (byte) 0);
            }
        }

        public static final void p(m46 m46Var, final q90 q90Var, oa0 oa0Var, z72 z72Var, y5 y5Var, z92 z92Var, int i) {
            int i2;
            m46 m46Var2;
            final q90 q90Var2;
            boolean z;
            wz7 wz7Var;
            z92 z92Var2 = z92Var;
            z92Var2.X(-272653391);
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? z92Var2.f(m46Var) : z92Var2.h(m46Var) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= z92Var2.h(q90Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= z92Var2.f(oa0Var) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= z92Var2.h(z72Var) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= (32768 & i) == 0 ? z92Var2.f(y5Var) : z92Var2.h(y5Var) ? 16384 : 8192;
            }
            final byte b = 0;
            if (z92Var2.N(i2 & 1, (i2 & 9363) != 9362)) {
                ue6 ue6Var = m46Var.m;
                ue6 ue6Var2 = ue6.m;
                wz7 wz7Var2 = dx0.a;
                if (ue6Var == ue6Var2 && q90Var.d) {
                    z92Var2.W(-833732040);
                    boolean zH = z92Var2.h(q90Var);
                    Object objK = z92Var2.K();
                    if (zH || objK == wz7Var2) {
                        objK = new z72() { // from class: com.aibrowser.runtime.ra0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                int i3;
                                byte b2 = b;
                                q90 q90Var3 = q90Var;
                                switch (b2) {
                                    case 0:
                                        i3 = q90Var3.c;
                                        break;
                                    default:
                                        i3 = q90Var3.c;
                                        break;
                                }
                                return Float.valueOf(i3 / 100.0f);
                            }
                        };
                        z92Var2.g0(objK);
                    }
                    z = false;
                    wz7Var = wz7Var2;
                    ou4.b((z72) objK, qt5.a, 0L, 0L, 0, 0.0f, null, z92Var, 48);
                    z92Var2 = z92Var;
                    z92Var2.p(false);
                } else {
                    z = false;
                    wz7Var = wz7Var2;
                    z92Var2.W(-833585007);
                    z92Var2.p(false);
                }
                boolean z2 = z;
                o(m46Var, q90Var, oa0Var, oa0Var.d, z72Var, oa0Var.e, y5Var, z92Var2, (i2 & 14) | 8 | (i2 & 112) | (i2 & 896) | ((i2 << 3) & 57344) | ((i2 << 6) & 3670016));
                m46Var2 = m46Var;
                q90Var2 = q90Var;
                if (m46Var2.m == ue6.l && q90Var2.d) {
                    z92Var2.W(-833227112);
                    boolean zH2 = z92Var2.h(q90Var2);
                    Object objK2 = z92Var2.K();
                    if (zH2 || objK2 == wz7Var) {
                        final byte b2 = 1;
                        objK2 = new z72() { // from class: com.aibrowser.runtime.ra0
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                int i3;
                                byte b3 = b2;
                                q90 q90Var3 = q90Var2;
                                switch (b3) {
                                    case 0:
                                        i3 = q90Var3.c;
                                        break;
                                    default:
                                        i3 = q90Var3.c;
                                        break;
                                }
                                return Float.valueOf(i3 / 100.0f);
                            }
                        };
                        z92Var2.g0(objK2);
                    }
                    ou4.b((z72) objK2, qt5.a, 0L, 0L, 0, 0.0f, null, z92Var2, 48);
                    z92Var2.p(z2);
                } else {
                    z92Var2.W(-833080079);
                    z92Var2.p(z2);
                }
            } else {
                m46Var2 = m46Var;
                q90Var2 = q90Var;
                z92Var2.Q();
            }
            s05 s05VarR = z92Var2.r();
            if (s05VarR != null) {
                s05VarR.d = new sa0((Object) m46Var2, (Object) q90Var2, (Object) oa0Var, (Object) z72Var, (Object) y5Var, i, (byte) 0);
            }
        }

        public static final void q(final ku3 ku3Var, final m46 m46Var, final q90 q90Var, final oa0 oa0Var, final y5 y5Var, z92 z92Var, final int i) {
            int i2;
            ku3 ku3Var2;
            m46 m46Var2;
            q90 q90Var2;
            oa0 oa0Var2;
            y5 y5Var2;
            s05 s05VarR;
            o82 o82Var;
            String str;
            z92Var.X(-51329583);
            if ((i & 6) == 0) {
                i2 = (z92Var.f(ku3Var) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= (i & 64) == 0 ? z92Var.f(m46Var) : z92Var.h(m46Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= z92Var.h(q90Var) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= z92Var.f(oa0Var) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= (32768 & i) == 0 ? z92Var.f(y5Var) : z92Var.h(y5Var) ? 16384 : 8192;
            }
            if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
                if (((Boolean) ku3Var.getValue()).booleanValue()) {
                    ku3Var2 = ku3Var;
                    m46Var2 = m46Var;
                    q90Var2 = q90Var;
                    oa0Var2 = oa0Var;
                    y5Var2 = y5Var;
                    int i3 = i2;
                    w80 w80Var = oa0Var2.b;
                    fx3 fx3Var = oa0Var2.a;
                    boolean z = y5Var2.a == x5.k;
                    wc0 wc0Var = m46Var2.b;
                    boolean z2 = (wc0Var == null || (str = wc0Var.b) == null || !T(str)) ? false : true;
                    boolean z3 = q90Var2.g;
                    boolean z4 = m46Var2.h;
                    boolean z5 = (i3 & 14) == 4;
                    Object objK = z92Var.K();
                    if (z5 || objK == dx0.a) {
                        objK = new b8(ku3Var2, (byte) 8);
                        z92Var.g0(objK);
                    }
                    h(w80Var, fx3Var, z, z2, z3, z4, (z72) objK, z92Var, 0);
                } else {
                    s05VarR = z92Var.r();
                    if (s05VarR == null) {
                        return;
                    }
                    final byte b = 0;
                    o82Var = new o82() { // from class: com.aibrowser.runtime.bb0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = b;
                            nm6 nm6Var = nm6.a;
                            int i4 = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iZ = hw2.z(i4 | 1);
                                    uc0.q(ku3Var, m46Var, q90Var, oa0Var, y5Var, (z92) obj, iZ);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iZ2 = hw2.z(i4 | 1);
                                    uc0.q(ku3Var, m46Var, q90Var, oa0Var, y5Var, (z92) obj, iZ2);
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                }
                s05VarR.d = o82Var;
            }
            ku3Var2 = ku3Var;
            m46Var2 = m46Var;
            q90Var2 = q90Var;
            oa0Var2 = oa0Var;
            y5Var2 = y5Var;
            z92Var.Q();
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                final byte b2 = 1;
                final ku3 ku3Var3 = ku3Var2;
                final m46 m46Var3 = m46Var2;
                final q90 q90Var3 = q90Var2;
                final oa0 oa0Var3 = oa0Var2;
                final y5 y5Var3 = y5Var2;
                o82Var = new o82() { // from class: com.aibrowser.runtime.bb0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        byte b3 = b2;
                        nm6 nm6Var = nm6.a;
                        int i4 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iZ = hw2.z(i4 | 1);
                                uc0.q(ku3Var3, m46Var3, q90Var3, oa0Var3, y5Var3, (z92) obj, iZ);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iZ2 = hw2.z(i4 | 1);
                                uc0.q(ku3Var3, m46Var3, q90Var3, oa0Var3, y5Var3, (z92) obj, iZ2);
                                break;
                        }
                        return nm6Var;
                    }
                };
                s05VarR.d = o82Var;
            }
        }

        public static final void r(uk ukVar, ea0 ea0Var, fx3 fx3Var, lq3 lq3Var, z92 z92Var, int i) {
            int i2;
            boolean z;
            z92 z92Var2 = z92Var;
            x30 x30Var = lr0.p;
            z92Var2.X(-1593577299);
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? z92Var2.f(ukVar) : z92Var2.h(ukVar) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= (i & 64) == 0 ? z92Var2.f(ea0Var) : z92Var2.h(ea0Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= z92Var2.f(fx3Var) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= z92Var2.f(lq3Var) ? 2048 : 1024;
            }
            int i3 = i2;
            if (z92Var2.N(i3 & 1, (i3 & 1171) != 1170)) {
                int i4 = i3 & 14;
                int i5 = i3 & 112;
                boolean z2 = (i4 == 4 || ((i3 & 8) != 0 && z92Var2.f(ukVar))) | (i5 == 32 || ((i3 & 64) != 0 && z92Var2.f(ea0Var)));
                Object objK = z92Var2.K();
                wz7 wz7Var = dx0.a;
                if (z2 || objK == wz7Var) {
                    objK = ip2.A(Boolean.FALSE);
                    z92Var2.g0(objK);
                }
                ku3 ku3Var = (ku3) objK;
                gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                int iHashCode = Long.hashCode(z92Var2.T);
                zl4 zl4VarL = z92Var2.l();
                lq3 lq3VarD0 = he.d0(z92Var2, lq3Var);
                xw0.c.getClass();
                z92Var2.Z();
                boolean z3 = z92Var2.S;
                xx0 xx0Var = i63.c0;
                if (z3) {
                    z92Var2.k(xx0Var);
                } else {
                    z92Var2.j0();
                }
                tv0 tv0Var = wz7.p;
                qu2.M(tv0Var, z92Var2, gt0VarA);
                tv0 tv0Var2 = wz7.o;
                qu2.M(tv0Var2, z92Var2, zl4VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                tv0 tv0Var3 = wz7.q;
                qu2.M(tv0Var3, z92Var2, numValueOf);
                qu2.F(z92Var2);
                tv0 tv0Var4 = wz7.n;
                qu2.M(tv0Var4, z92Var2, lq3VarD0);
                if (!(ea0Var instanceof da0) || ((Boolean) ku3Var.getValue()).booleanValue()) {
                    z92Var2.W(2045781567);
                    z92Var2.p(false);
                } else {
                    z92Var2.W(2045582640);
                    boolean zF = z92Var2.f(ku3Var);
                    Object objK2 = z92Var2.K();
                    if (zF || objK2 == wz7Var) {
                        objK2 = new b8(ku3Var, (byte) 7);
                        z92Var2.g0(objK2);
                    }
                    z72 z72Var = (z72) objK2;
                    boolean z4 = ((i3 & 896) == 256) | (i5 == 32 || ((i3 & 64) != 0 && z92Var2.h(ea0Var)));
                    Object objK3 = z92Var2.K();
                    if (z4 || objK3 == wz7Var) {
                        objK3 = new f8(fx3Var, ea0Var, (byte) 12);
                        z92Var2.g0(objK3);
                    }
                    K(z72Var, (z72) objK3, z92Var2, 0);
                    z92Var2.p(false);
                }
                lq3 lq3VarY0 = qt5.a.y0(new y63(1.0f, true));
                am3 am3VarC = g70.c(lr0.l, false);
                int iHashCode2 = Long.hashCode(z92Var2.T);
                zl4 zl4VarL2 = z92Var2.l();
                lq3 lq3VarD1 = he.d0(z92Var2, lq3VarY0);
                z92Var2.Z();
                if (z92Var2.S) {
                    z92Var2.k(xx0Var);
                } else {
                    z92Var2.j0();
                }
                qu2.M(tv0Var, z92Var2, am3VarC);
                qu2.M(tv0Var2, z92Var2, zl4VarL2);
                ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
                qu2.M(tv0Var4, z92Var2, lq3VarD1);
                es3 es3Var = es3.l;
                iq3 iq3Var = iq3.k;
                if (ukVar == null) {
                    z92Var2.W(1212155635);
                    mb6.b(ao2.B(R.string.browser_restoring_session, z92Var2), es3Var.m(iq3Var, x30Var), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262140);
                    z92Var2 = z92Var;
                    z92Var2.p(false);
                    z = true;
                } else {
                    z = true;
                    z92Var2.W(1212369380);
                    z92Var2.U(454751056, ukVar);
                    boolean z5 = i4 == 4 || ((i3 & 8) != 0 && z92Var2.h(ukVar));
                    Object objK4 = z92Var2.K();
                    if (z5 || objK4 == wz7Var) {
                        objK4 = new f0(ukVar, (byte) 17);
                        z92Var2.g0(objK4);
                    }
                    fn2.b((k82) objK4, he.n0(qt5.c, "browser_view"), null, z92Var2, 48, 4);
                    z92Var2.p(false);
                    if (ea0Var instanceof ca0) {
                        z92Var2.W(1212791786);
                        j((ca0) ea0Var, fx3Var, es3Var.m(iq3Var, x30Var), z92Var2, (i3 >> 3) & 126);
                        z92Var2.p(false);
                    } else {
                        z92Var2.W(1212898457);
                        z92Var2.p(false);
                    }
                    z92Var2.p(false);
                }
                z92Var2.p(z);
                z92Var2.p(z);
            } else {
                z92Var2.Q();
            }
            s05 s05VarR = z92Var2.r();
            if (s05VarR != null) {
                s05VarR.d = new e30(ukVar, ea0Var, fx3Var, lq3Var, i, (byte) 1);
            }
        }

        public static final void s(boolean z, fx3 fx3Var, z92 z92Var, int i) {
            z92Var.X(1851486500);
            int i2 = (z92Var.g(z) ? 4 : 2) | i | (z92Var.f(fx3Var) ? 32 : 16);
            byte b = 0;
            if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
                ym7.a(z ? fx3Var.f : fx3Var.e, null, false, null, null, ds3.e0(-759660858, new sb0(b, z), z92Var), z92Var, 1572864, 62);
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new se(z, fx3Var, i);
            }
        }

        public static final void t(m46 m46Var, q90 q90Var, fx3 fx3Var, yb0 yb0Var, z72 z72Var, z72 z72Var2, z92 z92Var, int i) {
            m46 m46Var2;
            q90 q90Var2;
            String str;
            z92 z92Var2 = z92Var;
            z92Var2.X(945860232);
            int i2 = i | (z92Var2.h(m46Var) ? 4 : 2) | (z92Var2.h(q90Var) ? 32 : 16) | (z92Var2.f(fx3Var) ? 256 : 128) | (z92Var2.h(yb0Var) ? 2048 : 1024) | (z92Var2.h(z72Var) ? 16384 : 8192);
            byte b = 0;
            if (z92Var2.N(i2 & 1, (599187 & i2) != 599186)) {
                la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
                int iHashCode = Long.hashCode(z92Var2.T);
                zl4 zl4VarL = z92Var2.l();
                lq3 lq3VarD0 = he.d0(z92Var2, iq3.k);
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
                yb0 yb0Var2 = fx3Var.c;
                boolean z = q90Var.e;
                boolean z2 = q90Var.d;
                u(yb0Var2, z, o88.a(), R.string.browser_back, z92Var2, 0);
                G(m46Var, q90Var, fx3Var, z72Var, true, new y63(1.0f, true), false, z92Var, (i2 & 14) | 8 | (i2 & 112) | (i2 & 896) | ((i2 >> 3) & 7168), 64);
                m46Var2 = m46Var;
                u(z2 ? fx3Var.f : fx3Var.e, true, z2 ? z38.a() : gn7.a(), z2 ? R.string.browser_stop : R.string.browser_reload, z92Var, 48);
                z92Var.W(-2049535880);
                q90Var2 = q90Var;
                y75.i(yb0Var, null, false, ba5.a, null, null, null, ds3.e0(-1452110535, new ib0(m46Var2, b), z92Var), z92Var, ((i2 >> 9) & 14) | 805306368, 502);
                z92Var.p(false);
                wc0 wc0Var = m46Var2.b;
                E((wc0Var == null || (str = wc0Var.b) == null || !T(str)) ? false : true, q90Var2.g, m46Var2.h, fx3Var, false, z92Var, (i2 << 3) & 7168, 16);
                u(z72Var2, true, f88.a(), R.string.browser_menu, z92Var, 54);
                z92Var2 = z92Var;
                z92Var2.p(true);
            } else {
                m46Var2 = m46Var;
                q90Var2 = q90Var;
                z92Var2.Q();
            }
            s05 s05VarR = z92Var2.r();
            if (s05VarR != null) {
                s05VarR.d = new db0(m46Var2, q90Var2, fx3Var, yb0Var, z72Var, z72Var2, i, (byte) 1);
            }
        }

        public static final void u(final z72 z72Var, final boolean z, final hj2 hj2Var, final int i, z92 z92Var, final int i2) {
            int i3;
            z92Var.X(-1995913867);
            if ((i2 & 6) == 0) {
                i3 = (z92Var.h(z72Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= z92Var.g(z) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i3 |= z92Var.f(hj2Var) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i3 |= z92Var.d(i) ? 2048 : 1024;
            }
            byte b = 0;
            if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
                ym7.a(z72Var, null, z, null, null, ds3.e0(-1707283181, new qb0(hj2Var, i, b), z92Var), z92Var, (i3 & 14) | 1572864 | ((i3 << 3) & 896), 58);
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.rb0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        uc0.u(z72Var, z, hj2Var, i, (z92) obj, hw2.z(i2 | 1));
                        return nm6.a;
                    }
                };
            }
        }

        public static final void v(m46 m46Var, q90 q90Var, fx3 fx3Var, yb0 yb0Var, z72 z72Var, z72 z72Var2, z92 z92Var, int i) {
            z92 z92Var2 = z92Var;
            z92Var2.X(-1240274711);
            int i2 = i | (z92Var2.h(m46Var) ? 4 : 2) | (z92Var2.h(q90Var) ? 32 : 16) | (z92Var2.f(fx3Var) ? 256 : 128) | (z92Var2.h(yb0Var) ? 2048 : 1024) | (z92Var2.h(z72Var) ? 16384 : 8192);
            byte b = 0;
            if (z92Var2.N(i2 & 1, (74899 & i2) != 74898)) {
                zy1 zy1Var = qt5.a;
                la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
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
                qu2.M(wz7.p, z92Var2, la5VarA);
                qu2.M(wz7.o, z92Var2, zl4VarL);
                qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                qu2.F(z92Var2);
                qu2.M(wz7.n, z92Var2, lq3VarD0);
                u(fx3Var.c, q90Var.e, o88.a(), R.string.browser_back, z92Var2, 0);
                G(m46Var, q90Var, fx3Var, z72Var, false, new y63(1.0f, true), true, z92Var, (i2 & 14) | 1597448 | (i2 & 112) | (i2 & 896) | ((i2 >> 3) & 7168), 0);
                ym7.a(yb0Var, null, false, null, null, ds3.e0(-1546463193, new cb0(m46Var, b), z92Var), z92Var, ((i2 >> 9) & 14) | 1572864, 62);
                u(z72Var2, true, f88.a(), R.string.browser_menu, z92Var, 54);
                z92Var2 = z92Var;
                z92Var2.p(true);
            } else {
                z92Var2.Q();
            }
            s05 s05VarR = z92Var2.r();
            if (s05VarR != null) {
                s05VarR.d = new db0(m46Var, q90Var, fx3Var, yb0Var, z72Var, z72Var2, i, (byte) 0);
            }
        }

        public static final void w(final Context context, final s80 s80Var, final String str, final boolean z, final r46 r46Var, final z72 z72Var, z92 z92Var, final int i) {
            int i2;
            String str2;
            s80 s80Var2;
            boolean z2;
            Object kgVar;
            int i3;
            Object wb0Var;
            Context context2;
            final r46 r46Var2 = r46Var;
            z92Var.X(-1786234388);
            if ((i & 6) == 0) {
                i2 = (z92Var.h(context) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= z92Var.h(s80Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                str2 = str;
                i2 |= z92Var.f(str2) ? 256 : 128;
            } else {
                str2 = str;
            }
            if ((i & 3072) == 0) {
                i2 |= z92Var.g(z) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= (i & 32768) == 0 ? z92Var.f(r46Var2) : z92Var.h(r46Var2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i2 |= z92Var.h(z72Var) ? 131072 : 65536;
            }
            int i4 = i2;
            final byte b = 0;
            if (z92Var.N(i4 & 1, (74899 & i4) != 74898)) {
                g84 g84VarB = ga8.b(z92Var);
                if (s80Var == null) {
                    s05 s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        final byte b2 = 0;
                        final String str3 = str2;
                        s05VarR.d = new o82() { // from class: com.aibrowser.runtime.gc0
                            @Override // com.aibrowser.runtime.o82
                            public final Object invoke(Object obj, Object obj2) {
                                byte b3 = b2;
                                nm6 nm6Var = nm6.a;
                                int i5 = i;
                                switch (b3) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iZ = hw2.z(i5 | 1);
                                        uc0.w(context, s80Var, str3, z, r46Var2, z72Var, (z92) obj, iZ);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iZ2 = hw2.z(i5 | 1);
                                        uc0.w(context, s80Var, str3, z, r46Var2, z72Var, (z92) obj, iZ2);
                                        break;
                                }
                                return nm6Var;
                            }
                        };
                        return;
                    }
                    return;
                }
                s80Var2 = s80Var;
                Object objB = ao2.B(R.string.browser_download_started, z92Var);
                String strB = ao2.B(R.string.browser_download_failed, z92Var);
                Object objB2 = ao2.B(R.string.browser_context_copied, z92Var);
                int i5 = 57344 & i4;
                int i6 = i4 & 458752;
                boolean z3 = (i5 == 16384 || ((i4 & 32768) != 0 && z92Var.h(r46Var2))) | (i6 == 131072);
                Object objK = z92Var.K();
                Object obj = dx0.a;
                if (z3 || objK == obj) {
                    objK = new k82() { // from class: com.aibrowser.runtime.hc0
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj2) {
                            byte b3 = b;
                            nm6 nm6Var = nm6.a;
                            z72 z72Var2 = z72Var;
                            r46 r46Var3 = r46Var2;
                            String str4 = (String) obj2;
                            switch (b3) {
                                case 0:
                                    str4.getClass();
                                    r46Var3.e(str4, false);
                                    z72Var2.a();
                                    break;
                                default:
                                    str4.getClass();
                                    r46Var3.e(str4, true);
                                    z72Var2.a();
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK);
                }
                k82 k82Var = (k82) objK;
                boolean z4 = (i5 == 16384 || ((i4 & 32768) != 0 && z92Var.h(r46Var2))) | (i6 == 131072);
                Object objK2 = z92Var.K();
                if (z4 || objK2 == obj) {
                    final byte b3 = 1;
                    objK2 = new k82() { // from class: com.aibrowser.runtime.hc0
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj2) {
                            byte b4 = b3;
                            nm6 nm6Var = nm6.a;
                            z72 z72Var2 = z72Var;
                            r46 r46Var3 = r46Var2;
                            String str4 = (String) obj2;
                            switch (b4) {
                                case 0:
                                    str4.getClass();
                                    r46Var3.e(str4, false);
                                    z72Var2.a();
                                    break;
                                default:
                                    str4.getClass();
                                    r46Var3.e(str4, true);
                                    z72Var2.a();
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    z92Var.g0(objK2);
                }
                k82 k82Var2 = (k82) objK2;
                boolean zH = z92Var.h(context) | z92Var.h(g84VarB) | (i5 == 16384 || ((i4 & 32768) != 0 && z92Var.h(r46Var2)));
                int i7 = i4 & 896;
                boolean z5 = (i7 == 256) | zH | (i6 == 131072);
                Object objK3 = z92Var.K();
                if (z5 || objK3 == obj) {
                    i3 = i7;
                    kgVar = new kg(context, g84VarB, r46Var2, str, z72Var, (byte) 3);
                    z92Var.g0(kgVar);
                } else {
                    kgVar = objK3;
                    i3 = i7;
                }
                k82 k82Var3 = (k82) kgVar;
                boolean zF = (
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01c7: ARITH (r0v30 'zF' boolean) = (wrap boolean:0x01bf: ARITH (wrap boolean:0x01ba: ARITH (wrap boolean:?: TERNARY null = (((r18v5 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) == (16384(0x4000, float:2.2959E-41) ??[int, float, short, byte, char]) || ((wrap int:0x01a8: ARITH (r10v4 'i4' int) & (32768 int) A[WRAPPED] (LINE:425)) != (0 int) && (wrap boolean:0x01ac: INVOKE (r29v0 'z92Var' com.aibrowser.runtime.z92), (r3v0 'r46Var2' com.aibrowser.runtime.r46) VIRTUAL call: com.aibrowser.runtime.z92.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:429)) == true))) ? true : false) | (wrap boolean:0x01b6: INVOKE (r29v0 'z92Var' com.aibrowser.runtime.z92), (r7v2 'objB' java.lang.Object) VIRTUAL call: com.aibrowser.runtime.z92.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:439)) A[DONT_WRAP, WRAPPED] (LINE:443)) | (wrap boolean:0x01bb: INVOKE (r29v0 'z92Var' com.aibrowser.runtime.z92), (r20v0 java.lang.Object) VIRTUAL call: com.aibrowser.runtime.z92.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:444)) A[DONT_WRAP, WRAPPED] (LINE:448)) | (wrap boolean:?: TERNARY null = ((r9v2 'i6' int) == (131072 int)) ? true : false) A[DECLARE_VAR] (LINE:456) in method: com.aibrowser.runtime.uc0.w(android.content.Context, com.aibrowser.runtime.s80, java.lang.String, boolean, com.aibrowser.runtime.r46, com.aibrowser.runtime.z72, com.aibrowser.runtime.z92, int):void, file: classes2.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v5 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 684
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.uc0.w(android.content.Context, com.aibrowser.runtime.s80, java.lang.String, boolean, com.aibrowser.runtime.r46, com.aibrowser.runtime.z72, com.aibrowser.runtime.z92, int):void");
            }

            public static final void x(final hj2 hj2Var, final int i, final lq3 lq3Var, final z72 z72Var, final z72 z72Var2, z92 z92Var, final int i2) {
                int i3;
                z92Var.X(611474697);
                byte b = 2;
                byte b2 = 4;
                if ((i2 & 6) == 0) {
                    i3 = (z92Var.f(hj2Var) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= z92Var.d(i) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i3 |= z92Var.f(lq3Var) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i3 |= z92Var.h(z72Var) ? 2048 : 1024;
                }
                if ((i2 & 24576) == 0) {
                    i3 |= z92Var.h(z72Var2) ? 16384 : 8192;
                }
                if (z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
                    String strB = ao2.B(i, z92Var);
                    boolean z = ((i3 & 7168) == 2048) | ((i3 & 57344) == 16384);
                    Object objK = z92Var.K();
                    if (z || objK == dx0.a) {
                        objK = new gb0(z72Var, z72Var2, (byte) 0);
                        z92Var.g0(objK);
                    }
                    vp8.a(ds3.e0(-1095848597, new o80(strB, b2), z92Var), qp2.x(lq3Var, false, null, (z72) objK, 15), null, ds3.e0(-274627865, new p80(hj2Var, b), z92Var), null, null, z92Var, 24582, 492);
                } else {
                    z92Var.Q();
                }
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.hb0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            uc0.x(hj2Var, i, lq3Var, z72Var, z72Var2, (z92) obj, hw2.z(i2 | 1));
                            return nm6.a;
                        }
                    };
                }
            }

            public static final void y(w80 w80Var, lq3 lq3Var, z72 z72Var, z92 z92Var, int i, int i2) {
                z72 z72Var2;
                int i3;
                z72 z72Var3;
                z72 z72Var4;
                z92Var.X(899673176);
                int i4 = i | (z92Var.f(w80Var) ? 4 : 2);
                int i5 = i2 & 4;
                if (i5 != 0) {
                    i3 = i4 | 384;
                    z72Var2 = z72Var;
                } else {
                    z72Var2 = z72Var;
                    i3 = i4 | (z92Var.h(z72Var2) ? 256 : 128);
                }
                if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
                    if (i5 != 0) {
                        Object objK = z92Var.K();
                        if (objK == dx0.a) {
                            objK = new t6((byte) 17);
                            z92Var.g0(objK);
                        }
                        z72Var4 = (z72) objK;
                    } else {
                        z72Var4 = z72Var2;
                    }
                    hj2 hj2VarB = sk8.a;
                    if (hj2VarB == null) {
                        gj2 gj2Var = new gj2("Outlined.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i6 = dq6.a;
                        lw5 lw5Var = new lw5(ps0.b);
                        zv zvVar = new zv((byte) 2);
                        zvVar.i(12.0f, 5.69f);
                        zvVar.h(5.0f, 4.5f);
                        zvVar.l(18.0f);
                        zvVar.f(-2.0f);
                        zvVar.m(-6.0f);
                        zvVar.e(9.0f);
                        zvVar.m(6.0f);
                        zvVar.e(7.0f);
                        zvVar.m(-7.81f);
                        zvVar.h(5.0f, -4.5f);
                        zvVar.i(12.0f, 3.0f);
                        zvVar.g(2.0f, 12.0f);
                        zvVar.f(3.0f);
                        zvVar.m(8.0f);
                        zvVar.f(6.0f);
                        zvVar.m(-6.0f);
                        zvVar.f(2.0f);
                        zvVar.m(6.0f);
                        zvVar.f(6.0f);
                        zvVar.m(-8.0f);
                        zvVar.f(3.0f);
                        zvVar.g(12.0f, 3.0f);
                        zvVar.b();
                        gj2.a(gj2Var, zvVar.a, lw5Var);
                        hj2VarB = gj2Var.b();
                        sk8.a = hj2VarB;
                    }
                    int i7 = 384 | ((i3 << 6) & 57344);
                    x(hj2VarB, R.string.browser_home, lq3Var, w80Var.a, z72Var4, z92Var, i7);
                    x(ht7.c(), R.string.browser_search, lq3Var, w80Var.h, z72Var4, z92Var, i7);
                    hj2 hj2VarB2 = rk8.a;
                    if (hj2VarB2 == null) {
                        gj2 gj2Var2 = new gj2("Outlined.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = dq6.a;
                        lw5 lw5Var2 = new lw5(ps0.b);
                        zv zvVar2 = new zv((byte) 2);
                        zvVar2.i(13.0f, 3.0f);
                        zvVar2.d(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
                        zvVar2.g(1.0f, 12.0f);
                        zvVar2.h(3.89f, 3.89f);
                        zvVar2.h(0.07f, 0.14f);
                        zvVar2.g(9.0f, 12.0f);
                        zvVar2.g(6.0f, 12.0f);
                        zvVar2.d(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
                        zvVar2.k(7.0f, 3.13f, 7.0f, 7.0f);
                        zvVar2.k(-3.13f, 7.0f, -7.0f, 7.0f);
                        zvVar2.d(-1.93f, 0.0f, -3.68f, -0.79f, -4.94f, -2.06f);
                        zvVar2.h(-1.42f, 1.42f);
                        zvVar2.c(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
                        zvVar2.d(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
                        zvVar2.k(-4.03f, -9.0f, -9.0f, -9.0f);
                        zvVar2.b();
                        zvVar2.i(12.0f, 8.0f);
                        zvVar2.m(5.0f);
                        zvVar2.h(4.25f, 2.52f);
                        zvVar2.h(0.77f, -1.28f);
                        zvVar2.h(-3.52f, -2.09f);
                        zvVar2.g(13.5f, 8.0f);
                        zvVar2.b();
                        gj2.a(gj2Var2, zvVar2.a, lw5Var2);
                        hj2VarB2 = gj2Var2.b();
                        rk8.a = hj2VarB2;
                    }
                    x(hj2VarB2, R.string.browser_history, lq3Var, w80Var.b, z72Var4, z92Var, i7);
                    x(r98.b(), R.string.browser_bookmarks, lq3Var, w80Var.c, z72Var4, z92Var, i7);
                    x(fg8.a(), R.string.browser_downloads, lq3Var, w80Var.d, z72Var4, z92Var, i7);
                    x(dg8.a(), R.string.browser_offline_pages, lq3Var, w80Var.e, z72Var4, z92Var, i7);
                    x(f88.a(), R.string.browser_web_apps, lq3Var, w80Var.f, z72Var4, z92Var, i7);
                    hj2 hj2VarB3 = zk7.b;
                    if (hj2VarB3 == null) {
                        gj2 gj2Var3 = new gj2("Outlined.Password", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = dq6.a;
                        lw5 lw5Var3 = new lw5(ps0.b);
                        zv zvVar3 = new zv((byte) 2);
                        zvVar3.i(2.0f, 17.0f);
                        zvVar3.f(20.0f);
                        zvVar3.m(2.0f);
                        zvVar3.e(2.0f);
                        zvVar3.l(17.0f);
                        zvVar3.b();
                        zvVar3.i(3.15f, 12.95f);
                        zvVar3.g(4.0f, 11.47f);
                        zvVar3.h(0.85f, 1.48f);
                        zvVar3.h(1.3f, -0.75f);
                        zvVar3.g(5.3f, 10.72f);
                        zvVar3.e(7.0f);
                        zvVar3.m(-1.5f);
                        zvVar3.e(5.3f);
                        zvVar3.h(0.85f, -1.47f);
                        zvVar3.g(4.85f, 7.0f);
                        zvVar3.g(4.0f, 8.47f);
                        zvVar3.g(3.15f, 7.0f);
                        zvVar3.h(-1.3f, 0.75f);
                        zvVar3.g(2.7f, 9.22f);
                        zvVar3.e(1.0f);
                        zvVar3.m(1.5f);
                        zvVar3.f(1.7f);
                        zvVar3.g(1.85f, 12.2f);
                        zvVar3.g(3.15f, 12.95f);
                        zvVar3.b();
                        zvVar3.i(9.85f, 12.2f);
                        zvVar3.h(1.3f, 0.75f);
                        zvVar3.g(12.0f, 11.47f);
                        zvVar3.h(0.85f, 1.48f);
                        zvVar3.h(1.3f, -0.75f);
                        zvVar3.h(-0.85f, -1.48f);
                        zvVar3.e(15.0f);
                        zvVar3.m(-1.5f);
                        zvVar3.f(-1.7f);
                        zvVar3.h(0.85f, -1.47f);
                        zvVar3.g(12.85f, 7.0f);
                        zvVar3.g(12.0f, 8.47f);
                        zvVar3.g(11.15f, 7.0f);
                        zvVar3.h(-1.3f, 0.75f);
                        zvVar3.h(0.85f, 1.47f);
                        zvVar3.e(9.0f);
                        zvVar3.m(1.5f);
                        zvVar3.f(1.7f);
                        zvVar3.g(9.85f, 12.2f);
                        zvVar3.b();
                        zvVar3.i(23.0f, 9.22f);
                        zvVar3.f(-1.7f);
                        zvVar3.h(0.85f, -1.47f);
                        zvVar3.g(20.85f, 7.0f);
                        zvVar3.g(20.0f, 8.47f);
                        zvVar3.g(19.15f, 7.0f);
                        zvVar3.h(-1.3f, 0.75f);
                        zvVar3.h(0.85f, 1.47f);
                        zvVar3.e(17.0f);
                        zvVar3.m(1.5f);
                        zvVar3.f(1.7f);
                        zvVar3.h(-0.85f, 1.48f);
                        zvVar3.h(1.3f, 0.75f);
                        zvVar3.g(20.0f, 11.47f);
                        zvVar3.h(0.85f, 1.48f);
                        zvVar3.h(1.3f, -0.75f);
                        zvVar3.h(-0.85f, -1.48f);
                        zvVar3.e(23.0f);
                        zvVar3.l(9.22f);
                        zvVar3.b();
                        gj2.a(gj2Var3, zvVar3.a, lw5Var3);
                        hj2VarB3 = gj2Var3.b();
                        zk7.b = hj2VarB3;
                    }
                    x(hj2VarB3, R.string.browser_passwords, lq3Var, w80Var.g, z72Var4, z92Var, i7);
                    z72 z72Var5 = z72Var4;
                    iq3 iq3Var = iq3.k;
                    hm7.a(ds3.Y(iq3Var, 0.0f, 6.0f, 1), 0.0f, 0L, z92Var, 6, 6);
                    x(ev7.a(), R.string.browser_ai_chat, lq3Var, w80Var.k, z72Var5, z92Var, i7);
                    x(u88.a(), R.string.browser_ai_summary, lq3Var, w80Var.l, z72Var5, z92Var, i7);
                    x(w88.b(), R.string.browser_translate, lq3Var, w80Var.m, z72Var5, z92Var, i7);
                    x(ht7.c(), R.string.browser_ocr, lq3Var, w80Var.n, z72Var5, z92Var, i7);
                    hm7.a(ds3.Y(iq3Var, 0.0f, 6.0f, 1), 0.0f, 0L, z92Var, 6, 6);
                    x(gu7.a(), R.string.browser_settings, lq3Var, w80Var.j, z72Var5, z92Var, i7);
                    z72Var3 = z72Var5;
                } else {
                    z92Var.Q();
                    z72Var3 = z72Var2;
                }
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new hk(w80Var, lq3Var, z72Var3, i, i2, (byte) 1);
                }
            }

            public static final void z(String str, z72 z72Var, z72 z72Var2, z92 z92Var, int i) {
                int i2;
                String lowerCase;
                z92Var.X(898801781);
                byte b = 2;
                if ((i & 6) == 0) {
                    i2 = (z92Var.f(str) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= z92Var.h(z72Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= z92Var.h(z72Var2) ? 256 : 128;
                }
                if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
                    String scheme = Uri.parse(str).getScheme();
                    if (scheme != null) {
                        lowerCase = scheme.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                    boolean zY0 = is0.y0(a, lowerCase);
                    ea8.a(z72Var, ds3.e0(-903470849, new z00(zY0, z72Var2), z92Var), null, ds3.e0(1603626625, new j8(z72Var, b), z92Var), fl7.e, ds3.e0(-184243197, new q80(b, str, lowerCase, zY0), z92Var), z92Var, ((i2 >> 3) & 14) | 224304, 4);
                } else {
                    z92Var.Q();
                }
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new sa((Object) str, z72Var, (w82) z72Var2, i, (byte) 8);
                }
            }
        }
