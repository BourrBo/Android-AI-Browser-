package com.aibrowser.runtime;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class y75 {
    public static p65 F;
    public static final /* synthetic */ int T = 0;
    public static final /* synthetic */ int U = 0;
    public static final /* synthetic */ int V = 0;
    public static final /* synthetic */ int W = 0;
    public static final /* synthetic */ int X = 0;
    public static final mv0 k = new mv0(-1999017728, false, new sv0(0));
    public static final mv0 l = new mv0(81709889, false, new sv0(3));
    public static final mv0 m = new mv0(1182310574, false, new tv0((byte) 4));
    public static final mv0 n = new mv0(-227121819, false, new tv0((byte) 5));
    public static final mv0 o = new mv0(-20255232, false, new tv0((byte) 6));
    public static final mv0 p = new mv0(-1962433697, false, new tv0((byte) 7));
    public static final mv0 q = new mv0(-259980867, false, new sv0(4));
    public static final mv0 r = new mv0(-1154525468, false, new tv0((byte) 0));
    public static final mv0 s = new mv0(1929240667, false, new tv0((byte) 1));
    public static final mv0 t = new mv0(-2102029604, false, new tv0((byte) 2));
    public static final mv0 u = new mv0(-883679647, false, new sv0(1));
    public static final mv0 v = new mv0(-1649612147, false, new sv0(2));
    public static final mv0 w = new mv0(-1216448107, false, new tv0((byte) 3));
    public static final po4 x = new po4(null, new xn4());
    public static final vs0 y = vs0.v;
    public static final vs0 z = vs0.r;
    public static final float A = 0.1f;
    public static final vs0 B = vs0.s;
    public static final float C = 0.38f;
    public static final float D = 1.0f;
    public static final vs0 E = vs0.o;
    public static final vh G = new vh((byte) 3);
    public static final Object H = new Object();
    public static final StackTraceElement[] I = new StackTraceElement[0];
    public static final lr0 J = new lr0((byte) 18);
    public static final hq3 K = new hq3((byte) 18);
    public static final es3 L = new es3((byte) 18, false);
    public static final nv5 M = new nv5("NO_VALUE", (byte) 6);
    public static final lr0 N = new lr0((byte) 20);
    public static final Object O = new Object();
    public static final nv5 P = new nv5("NO_THREAD_ELEMENTS", (byte) 6);
    public static final qc5 Q = new qc5((byte) 19);
    public static final qc5 R = new qc5((byte) 20);
    public static final qc5 S = new qc5((byte) 21);

    public static long A(Context context, int i) {
        return rl3.c(context.getResources().getColor(i, context.getTheme()));
    }

    public static final int B(z92 z92Var) {
        z92Var.getClass();
        return Long.hashCode(z92Var.T);
    }

    public static final fc5 D(ns6 ns6Var) {
        dc5 dc5Var = new dc5();
        o31 o31VarY = hq2.y(ns6Var);
        o31VarY.getClass();
        ms6 ms6VarF = ns6Var.f();
        ms6VarF.getClass();
        return (fc5) new u51(ms6VarF, dc5Var, o31VarY).t(f35.a.b(fc5.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final lq3 E(lq3 lq3Var, k82 k82Var) {
        return lq3Var.y0(new h50(k82Var));
    }

    public static lq3 F(lq3 lq3Var, float f, float f2, float f3, float f4, long j, bq5 bq5Var, boolean z2, long j2, long j3, int i) {
        float f5 = (i & 1) != 0 ? 1.0f : f;
        float f6 = (i & 2) != 0 ? 1.0f : f2;
        float f7 = (i & 4) != 0 ? 1.0f : f3;
        float f8 = (i & 32) != 0 ? 0.0f : f4;
        long j4 = (i & 1024) != 0 ? wf6.b : j;
        bq5 bq5Var2 = (i & 2048) != 0 ? rl3.L : bq5Var;
        long j5 = (i & 16384) != 0 ? wc2.a : j2;
        long j6 = (i & 32768) != 0 ? wc2.a : j3;
        k53 k53Var = k53.a;
        return lq3Var.y0(new uc2(f5, f6, f7, 0.0f, 0.0f, f8, 0.0f, 0.0f, 0.0f, 8.0f, j4, bq5Var2, z2, j5, j6, 0, 3, null, dp8.a()));
    }

    public static lq3 G(lq3 lq3Var, float f, float f2, float f3, float f4, bq5 bq5Var, int i) {
        float f5 = (i & 1) != 0 ? 1.0f : f;
        float f6 = (i & 2) != 0 ? 1.0f : f2;
        float f7 = (i & 4) != 0 ? 1.0f : f3;
        float f8 = (i & 32) != 0 ? 0.0f : f4;
        long j = wf6.b;
        bq5 bq5Var2 = (i & 2048) != 0 ? rl3.L : bq5Var;
        long j2 = wc2.a;
        return F(lq3Var, f5, f6, f7, f8, j, bq5Var2, false, j2, j2, 524288);
    }

    public static final x92 J(z92 z92Var) {
        z92 z92Var2;
        z92Var.T(206, ix0.e);
        if (z92Var.S) {
            eu5.y(z92Var.I);
        }
        Object objC = z92Var.C();
        ea2 o65Var = objC instanceof ea2 ? (ea2) objC : null;
        if (o65Var == null) {
            z92Var2 = z92Var;
            o65Var = new o65(new w92(new x92(z92Var2, z92Var.T, z92Var.q, z92Var.C, z92Var.h.D)), -1);
            z92Var2.h0(o65Var);
        } else {
            z92Var2 = z92Var;
        }
        x92 x92Var = ((w92) o65Var.a).k;
        x92Var.f.setValue(z92Var2.l());
        z92Var2.p(false);
        return x92Var;
    }

    public static final void K(u21 u21Var, Object obj) {
        if (obj == P) {
            return;
        }
        if (obj instanceof dd6) {
            ((dd6) obj).b(u21Var);
            return;
        }
        Object objS = u21Var.S(R, null);
        objS.getClass();
        ((xc6) objS).P(obj);
    }

    public static final void L(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static final void M(Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }

    public static final Object P(u21 u21Var) {
        Object objS = u21Var.S(Q, 0);
        objS.getClass();
        return objS;
    }

    public static final Object Q(u21 u21Var, Object obj) {
        if (obj == null) {
            obj = P(u21Var);
        }
        if (obj == 0) {
            return P;
        }
        if (!(obj instanceof Integer)) {
            return ((xc6) obj).D();
        }
        return u21Var.S(S, new dd6(((Number) obj).intValue(), u21Var));
    }

    public static final Object R(g11 g11Var, k82 k82Var, x75 x75Var) {
        return S(g11Var, new n41((byte) 1, null, k82Var, x75Var), x75Var);
    }

    public static final Object S(g11 g11Var, k82 k82Var, x75 x75Var) {
        l41 l41Var = new l41(null, k82Var);
        rf6 rf6Var = (rf6) g11Var.getContext().b0(rf6.l);
        w21 w21VarC = rf6Var != null ? rf6Var.c() : null;
        if (w21VarC != null) {
            return qp2.o0(w21VarC, l41Var, g11Var);
        }
        jl0 jl0Var = new jl0(1, vp2.n(g11Var));
        jl0Var.t();
        try {
            sf6 sf6Var = x75Var.d;
            if (sf6Var != null) {
                sf6Var.execute(new ya1(jl0Var, x75Var, l41Var, (byte) 3));
                return jl0Var.p();
            }
            qp2.m0("internalTransactionExecutor");
            throw null;
        } catch (RejectedExecutionException e) {
            jl0Var.q(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0110  */
    /* JADX WARN: Code duplicated, block: B:104:0x0123  */
    /* JADX WARN: Code duplicated, block: B:105:0x0126  */
    /* JADX WARN: Code duplicated, block: B:108:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:124:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0160  */
    /* JADX WARN: Code duplicated, block: B:127:0x0165  */
    /* JADX WARN: Code duplicated, block: B:130:0x016b  */
    /* JADX WARN: Code duplicated, block: B:133:0x017a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:145:0x01da  */
    /* JADX WARN: Code duplicated, block: B:146:0x01de  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:152:0x0202  */
    /* JADX WARN: Code duplicated, block: B:153:0x0205  */
    /* JADX WARN: Code duplicated, block: B:156:0x020b  */
    /* JADX WARN: Code duplicated, block: B:157:0x020e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0214  */
    /* JADX WARN: Code duplicated, block: B:161:0x022d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0242  */
    /* JADX WARN: Code duplicated, block: B:166:0x0258 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0260  */
    /* JADX WARN: Code duplicated, block: B:172:0x027b  */
    /* JADX WARN: Code duplicated, block: B:173:0x027e  */
    /* JADX WARN: Code duplicated, block: B:181:0x028f  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:187:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:193:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:204:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:207:0x0323  */
    /* JADX WARN: Code duplicated, block: B:210:0x0335  */
    /* JADX WARN: Code duplicated, block: B:212:0x0381  */
    /* JADX WARN: Code duplicated, block: B:215:0x0392  */
    /* JADX WARN: Code duplicated, block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0107  */
    /* JADX WARN: Code duplicated, block: B:99:0x010d  */
    public static final void a(z72 z72Var, lq3 lq3Var, boolean z2, bq5 bq5Var, ye0 ye0Var, df0 df0Var, n60 n60Var, se4 se4Var, p82 p82Var, z92 z92Var, int i, int i2) {
        int i3;
        lq3 lq3Var2;
        int i4;
        boolean z3;
        int i5;
        bq5 bq5VarA;
        ye0 ye0Var2;
        df0 df0Var2;
        int i6;
        n60 n60Var2;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z4;
        boolean z5;
        lq3 lq3Var3;
        n60 n60Var3;
        boolean z6;
        bq5 bq5Var2;
        ye0 ye0Var3;
        df0 df0Var3;
        se4 se4Var2;
        s05 s05VarR;
        int i11;
        ye0 ye0Var4;
        se4 se4Var3;
        us0 us0Var;
        bq5 bq5Var3;
        boolean z7;
        Object objK;
        Object obj;
        gt3 gt3Var;
        long j;
        long j2;
        int i12;
        Object objK2;
        cw5 cw5Var;
        boolean zF;
        Object objK3;
        mo2 mo2Var;
        float f;
        Object objK4;
        al alVar;
        boolean zH;
        Object objK5;
        df0 df0Var4;
        om omVar;
        Object objK6;
        int i13;
        z92Var.X(-1310015664);
        if ((i & 6) == 0) {
            i3 = (z92Var.h(z72Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i14 = i2 & 2;
        if (i14 == 0) {
            if ((i & 48) == 0) {
                lq3Var2 = lq3Var;
                i3 |= z92Var.f(lq3Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z3 = z2;
                    if (z92Var.g(z3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        bq5VarA = bq5Var;
                        int i15 = z92Var.f(bq5VarA) ? 2048 : 1024;
                        i3 |= i15;
                    } else {
                        bq5VarA = bq5Var;
                    }
                    i3 |= i15;
                } else {
                    bq5VarA = bq5Var;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        ye0Var2 = ye0Var;
                        int i16 = z92Var.f(ye0Var2) ? 16384 : 8192;
                        i3 |= i16;
                    } else {
                        ye0Var2 = ye0Var;
                    }
                    i3 |= i16;
                } else {
                    ye0Var2 = ye0Var;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        df0Var2 = df0Var;
                        int i17 = z92Var.f(df0Var2) ? 131072 : 65536;
                        i3 |= i17;
                    } else {
                        df0Var2 = df0Var;
                    }
                    i3 |= i17;
                } else {
                    df0Var2 = df0Var;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 1572864;
                    n60Var2 = n60Var;
                } else {
                    n60Var2 = n60Var;
                    if ((i & 1572864) == 0) {
                        if (z92Var.f(n60Var2)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (z92Var.f(se4Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i2 & 256) != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (z92Var.f(null)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i3 |= i10;
                }
                if ((i & 805306368) == 0) {
                    if (z92Var.h(p82Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                z4 = true;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z92Var.N(i3 & 1, z5)) {
                    z92Var.S();
                    i11 = -458753;
                    if ((i & 1) != 0 || z92Var.x()) {
                        if (i14 != 0) {
                            lq3Var2 = iq3.k;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 8) != 0) {
                            ue4 ue4Var = ze0.a;
                            i3 &= -7169;
                            bq5VarA = hq5.a(t60.s, z92Var);
                        }
                        if ((i2 & 16) != 0) {
                            ue4 ue4Var2 = ze0.a;
                            us0Var = (us0) z92Var.j(ws0.a);
                            ye0Var4 = us0Var.W;
                            if (ye0Var4 == null) {
                                ye0 ye0Var5 = new ye0(ws0.d(us0Var, y), ws0.d(us0Var, E), ps0.b(A, ws0.d(us0Var, z)), ps0.b(C, ws0.d(us0Var, B)));
                                us0Var.W = ye0Var5;
                                ye0Var4 = ye0Var5;
                            }
                            i3 &= -57345;
                        } else {
                            i11 = -458753;
                            ye0Var4 = ye0Var2;
                        }
                        if ((i2 & 32) != 0) {
                            ue4 ue4Var3 = ze0.a;
                            df0Var2 = new df0(D);
                            i3 &= i11;
                        }
                        if (i6 != 0) {
                            n60Var2 = null;
                        }
                        if (i8 != 0) {
                            se4Var3 = ze0.a;
                        } else {
                            se4Var3 = se4Var;
                        }
                    } else {
                        z92Var.Q();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        se4Var3 = se4Var;
                        ye0Var4 = ye0Var2;
                    }
                    bq5Var3 = bq5VarA;
                    z7 = z3;
                    z92Var.q();
                    z92Var.W(1691738187);
                    objK = z92Var.K();
                    obj = dx0.a;
                    if (objK == obj) {
                        objK = new gt3();
                        z92Var.g0(objK);
                    }
                    gt3Var = (gt3) objK;
                    z92Var.p(false);
                    if (z7) {
                        j = ye0Var4.a;
                    } else {
                        j = ye0Var4.c;
                    }
                    long j3 = j;
                    if (z7) {
                        j2 = ye0Var4.b;
                    } else {
                        j2 = ye0Var4.d;
                    }
                    if (df0Var2 == null) {
                        z92Var.W(1691921830);
                        z92Var.p(false);
                        se4Var3 = se4Var3;
                        gt3Var = gt3Var;
                        i3 = i3;
                        n60Var2 = n60Var2;
                        bq5Var3 = bq5Var3;
                        df0Var4 = df0Var2;
                        omVar = null;
                    } else {
                        z92Var.W(-499611205);
                        i12 = ((i3 >> 9) & 896) | ((i3 >> 6) & 14);
                        objK2 = z92Var.K();
                        if (objK2 == obj) {
                            objK2 = new cw5();
                            z92Var.g0(objK2);
                        }
                        cw5Var = (cw5) objK2;
                        zF = z92Var.f(gt3Var);
                        objK3 = z92Var.K();
                        if (zF || objK3 == obj) {
                            objK3 = new bf0(gt3Var, cw5Var, null, (byte) 0);
                            z92Var.g0(objK3);
                        }
                        rl3.i((o82) objK3, z92Var, gt3Var);
                        mo2Var = (mo2) is0.O0(cw5Var);
                        if (z7 || (mo2Var instanceof at4) || !(mo2Var instanceof rg2)) {
                            f = 0.0f;
                        } else {
                            f = df0Var2.a;
                        }
                        objK4 = z92Var.K();
                        if (objK4 == obj) {
                            objK4 = new al(new vk1(f), t60.O, null, 12);
                            z92Var.g0(objK4);
                        }
                        alVar = (al) objK4;
                        vk1 vk1Var = new vk1(f);
                        boolean zH2 = z92Var.h(alVar) | z92Var.c(f) | ((((i12 & 14) ^ 6) <= 4 && z92Var.g(z7)) || (i12 & 6) == 4);
                        if ((((i12 & 896) ^ 384) > 256 || !z92Var.f(df0Var2)) && (i12 & 384) != 256) {
                        }
                        zH = zH2 | z4 | z92Var.h(mo2Var);
                        objK5 = z92Var.K();
                        if (!zH || objK5 == obj) {
                            df0 df0Var5 = df0Var2;
                            objK5 = new cf0(alVar, f, z7, df0Var5, mo2Var, (g11) null);
                            df0Var4 = df0Var5;
                            z92Var.g0(objK5);
                        } else {
                            df0Var4 = df0Var2;
                        }
                        rl3.i((o82) objK5, z92Var, vk1Var);
                        omVar = alVar.c;
                        z92Var.p(false);
                    }
                    float f2 = omVar != null ? ((vk1) omVar.l.getValue()).k : 0.0f;
                    objK6 = z92Var.K();
                    if (objK6 == obj) {
                        objK6 = new t4((byte) 12);
                        z92Var.g0(objK6);
                    }
                    se4 se4Var4 = se4Var3;
                    int i18 = i3;
                    q26.b(z72Var, jm5.a(lq3Var2, false, (k82) objK6), z7, bq5Var3, j3, j2, f2, n60Var2, gt3Var, ds3.e0(-535639973, new if0(j2, se4Var4, p82Var), z92Var), z92Var, (i18 & 8078) | ((i18 << 6) & 234881024), 64);
                    lq3 lq3Var4 = lq3Var2;
                    df0Var3 = df0Var4;
                    lq3Var3 = lq3Var4;
                    se4Var2 = se4Var4;
                    z6 = z7;
                    n60Var3 = n60Var2;
                    ye0Var3 = ye0Var4;
                    bq5Var2 = bq5Var3;
                } else {
                    z92Var.Q();
                    lq3Var3 = lq3Var2;
                    n60Var3 = n60Var2;
                    z6 = z3;
                    bq5Var2 = bq5VarA;
                    ye0Var3 = ye0Var2;
                    df0Var3 = df0Var2;
                    se4Var2 = se4Var;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new ff0(z72Var, lq3Var3, z6, bq5Var2, ye0Var3, df0Var3, n60Var3, se4Var2, p82Var, i, i2);
                }
            }
            i3 |= 384;
            z3 = z2;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    bq5VarA = bq5Var;
                    if (z92Var.f(bq5VarA)) {
                    }
                    i3 |= i15;
                } else {
                    bq5VarA = bq5Var;
                }
                i3 |= i15;
            } else {
                bq5VarA = bq5Var;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    ye0Var2 = ye0Var;
                    if (z92Var.f(ye0Var2)) {
                    }
                    i3 |= i16;
                } else {
                    ye0Var2 = ye0Var;
                }
                i3 |= i16;
            } else {
                ye0Var2 = ye0Var;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    df0Var2 = df0Var;
                    if (z92Var.f(df0Var2)) {
                    }
                    i3 |= i17;
                } else {
                    df0Var2 = df0Var;
                }
                i3 |= i17;
            } else {
                df0Var2 = df0Var;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                n60Var2 = n60Var;
            } else {
                n60Var2 = n60Var;
                if ((i & 1572864) == 0) {
                    if (z92Var.f(n60Var2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (z92Var.f(se4Var)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (z92Var.f(null)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i3 |= i10;
            }
            if ((i & 805306368) == 0) {
                if (z92Var.h(p82Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            z4 = true;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z92Var.N(i3 & 1, z5)) {
                z92Var.S();
                i11 = -458753;
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var4 = ze0.a;
                        i3 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    if ((i2 & 16) != 0) {
                        ue4 ue4Var5 = ze0.a;
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var4 = us0Var.W;
                        if (ye0Var4 == null) {
                            ye0 ye0Var6 = new ye0(ws0.d(us0Var, y), ws0.d(us0Var, E), ps0.b(A, ws0.d(us0Var, z)), ps0.b(C, ws0.d(us0Var, B)));
                            us0Var.W = ye0Var6;
                            ye0Var4 = ye0Var6;
                        }
                        i3 &= -57345;
                    } else {
                        i11 = -458753;
                        ye0Var4 = ye0Var2;
                    }
                    if ((i2 & 32) != 0) {
                        ue4 ue4Var6 = ze0.a;
                        df0Var2 = new df0(D);
                        i3 &= i11;
                    }
                    if (i6 != 0) {
                        n60Var2 = null;
                    }
                    if (i8 != 0) {
                        se4Var3 = ze0.a;
                    } else {
                        se4Var3 = se4Var;
                    }
                } else {
                    if (i14 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var7 = ze0.a;
                        i3 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    if ((i2 & 16) != 0) {
                        ue4 ue4Var8 = ze0.a;
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var4 = us0Var.W;
                        if (ye0Var4 == null) {
                            ye0 ye0Var7 = new ye0(ws0.d(us0Var, y), ws0.d(us0Var, E), ps0.b(A, ws0.d(us0Var, z)), ps0.b(C, ws0.d(us0Var, B)));
                            us0Var.W = ye0Var7;
                            ye0Var4 = ye0Var7;
                        }
                        i3 &= -57345;
                    } else {
                        i11 = -458753;
                        ye0Var4 = ye0Var2;
                    }
                    if ((i2 & 32) != 0) {
                        ue4 ue4Var9 = ze0.a;
                        df0Var2 = new df0(D);
                        i3 &= i11;
                    }
                    if (i6 != 0) {
                        n60Var2 = null;
                    }
                    if (i8 != 0) {
                        se4Var3 = ze0.a;
                    } else {
                        se4Var3 = se4Var;
                    }
                }
                bq5Var3 = bq5VarA;
                z7 = z3;
                z92Var.q();
                z92Var.W(1691738187);
                objK = z92Var.K();
                obj = dx0.a;
                if (objK == obj) {
                    objK = new gt3();
                    z92Var.g0(objK);
                }
                gt3Var = (gt3) objK;
                z92Var.p(false);
                if (z7) {
                    j = ye0Var4.a;
                } else {
                    j = ye0Var4.c;
                }
                long j4 = j;
                if (z7) {
                    j2 = ye0Var4.b;
                } else {
                    j2 = ye0Var4.d;
                }
                if (df0Var2 == null) {
                    z92Var.W(1691921830);
                    z92Var.p(false);
                    se4Var3 = se4Var3;
                    gt3Var = gt3Var;
                    i3 = i3;
                    n60Var2 = n60Var2;
                    bq5Var3 = bq5Var3;
                    df0Var4 = df0Var2;
                    omVar = null;
                } else {
                    z92Var.W(-499611205);
                    i12 = ((i3 >> 9) & 896) | ((i3 >> 6) & 14);
                    objK2 = z92Var.K();
                    if (objK2 == obj) {
                        objK2 = new cw5();
                        z92Var.g0(objK2);
                    }
                    cw5Var = (cw5) objK2;
                    zF = z92Var.f(gt3Var);
                    objK3 = z92Var.K();
                    if (zF) {
                        objK3 = new bf0(gt3Var, cw5Var, null, (byte) 0);
                        z92Var.g0(objK3);
                    } else {
                        objK3 = new bf0(gt3Var, cw5Var, null, (byte) 0);
                        z92Var.g0(objK3);
                    }
                    rl3.i((o82) objK3, z92Var, gt3Var);
                    mo2Var = (mo2) is0.O0(cw5Var);
                    if (z7) {
                        f = 0.0f;
                    } else {
                        f = df0Var2.a;
                    }
                    objK4 = z92Var.K();
                    if (objK4 == obj) {
                        objK4 = new al(new vk1(f), t60.O, null, 12);
                        z92Var.g0(objK4);
                    }
                    alVar = (al) objK4;
                    vk1 vk1Var2 = new vk1(f);
                    boolean zH3 = z92Var.h(alVar) | z92Var.c(f) | ((((i12 & 14) ^ 6) <= 4 && z92Var.g(z7)) || (i12 & 6) == 4);
                    z4 = ((i12 & 896) ^ 384) > 256 ? false : false;
                    zH = zH3 | z4 | z92Var.h(mo2Var);
                    objK5 = z92Var.K();
                    if (zH) {
                        df0 df0Var6 = df0Var2;
                        objK5 = new cf0(alVar, f, z7, df0Var6, mo2Var, (g11) null);
                        df0Var4 = df0Var6;
                        z92Var.g0(objK5);
                    } else {
                        df0 df0Var7 = df0Var2;
                        objK5 = new cf0(alVar, f, z7, df0Var7, mo2Var, (g11) null);
                        df0Var4 = df0Var7;
                        z92Var.g0(objK5);
                    }
                    rl3.i((o82) objK5, z92Var, vk1Var2);
                    omVar = alVar.c;
                    z92Var.p(false);
                }
                if (omVar != null) {
                }
                objK6 = z92Var.K();
                if (objK6 == obj) {
                    objK6 = new t4((byte) 12);
                    z92Var.g0(objK6);
                }
                se4 se4Var5 = se4Var3;
                int i19 = i3;
                q26.b(z72Var, jm5.a(lq3Var2, false, (k82) objK6), z7, bq5Var3, j4, j2, f2, n60Var2, gt3Var, ds3.e0(-535639973, new if0(j2, se4Var5, p82Var), z92Var), z92Var, (i19 & 8078) | ((i19 << 6) & 234881024), 64);
                lq3 lq3Var5 = lq3Var2;
                df0Var3 = df0Var4;
                lq3Var3 = lq3Var5;
                se4Var2 = se4Var5;
                z6 = z7;
                n60Var3 = n60Var2;
                ye0Var3 = ye0Var4;
                bq5Var2 = bq5Var3;
            } else {
                z92Var.Q();
                lq3Var3 = lq3Var2;
                n60Var3 = n60Var2;
                z6 = z3;
                bq5Var2 = bq5VarA;
                ye0Var3 = ye0Var2;
                df0Var3 = df0Var2;
                se4Var2 = se4Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ff0(z72Var, lq3Var3, z6, bq5Var2, ye0Var3, df0Var3, n60Var3, se4Var2, p82Var, i, i2);
            }
        }
        i3 |= 48;
        lq3Var2 = lq3Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z3 = z2;
                if (z92Var.g(z3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    bq5VarA = bq5Var;
                    if (z92Var.f(bq5VarA)) {
                    }
                    i3 |= i15;
                } else {
                    bq5VarA = bq5Var;
                }
                i3 |= i15;
            } else {
                bq5VarA = bq5Var;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    ye0Var2 = ye0Var;
                    if (z92Var.f(ye0Var2)) {
                    }
                    i3 |= i16;
                } else {
                    ye0Var2 = ye0Var;
                }
                i3 |= i16;
            } else {
                ye0Var2 = ye0Var;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    df0Var2 = df0Var;
                    if (z92Var.f(df0Var2)) {
                    }
                    i3 |= i17;
                } else {
                    df0Var2 = df0Var;
                }
                i3 |= i17;
            } else {
                df0Var2 = df0Var;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                n60Var2 = n60Var;
            } else {
                n60Var2 = n60Var;
                if ((i & 1572864) == 0) {
                    if (z92Var.f(n60Var2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (z92Var.f(se4Var)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (z92Var.f(null)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i3 |= i10;
            }
            if ((i & 805306368) == 0) {
                if (z92Var.h(p82Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            z4 = true;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z92Var.N(i3 & 1, z5)) {
                z92Var.S();
                i11 = -458753;
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var10 = ze0.a;
                        i3 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    if ((i2 & 16) != 0) {
                        ue4 ue4Var11 = ze0.a;
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var4 = us0Var.W;
                        if (ye0Var4 == null) {
                            ye0 ye0Var8 = new ye0(ws0.d(us0Var, y), ws0.d(us0Var, E), ps0.b(A, ws0.d(us0Var, z)), ps0.b(C, ws0.d(us0Var, B)));
                            us0Var.W = ye0Var8;
                            ye0Var4 = ye0Var8;
                        }
                        i3 &= -57345;
                    } else {
                        i11 = -458753;
                        ye0Var4 = ye0Var2;
                    }
                    if ((i2 & 32) != 0) {
                        ue4 ue4Var12 = ze0.a;
                        df0Var2 = new df0(D);
                        i3 &= i11;
                    }
                    if (i6 != 0) {
                        n60Var2 = null;
                    }
                    if (i8 != 0) {
                        se4Var3 = ze0.a;
                    } else {
                        se4Var3 = se4Var;
                    }
                } else {
                    if (i14 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var13 = ze0.a;
                        i3 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    if ((i2 & 16) != 0) {
                        ue4 ue4Var14 = ze0.a;
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var4 = us0Var.W;
                        if (ye0Var4 == null) {
                            ye0 ye0Var9 = new ye0(ws0.d(us0Var, y), ws0.d(us0Var, E), ps0.b(A, ws0.d(us0Var, z)), ps0.b(C, ws0.d(us0Var, B)));
                            us0Var.W = ye0Var9;
                            ye0Var4 = ye0Var9;
                        }
                        i3 &= -57345;
                    } else {
                        i11 = -458753;
                        ye0Var4 = ye0Var2;
                    }
                    if ((i2 & 32) != 0) {
                        ue4 ue4Var15 = ze0.a;
                        df0Var2 = new df0(D);
                        i3 &= i11;
                    }
                    if (i6 != 0) {
                        n60Var2 = null;
                    }
                    if (i8 != 0) {
                        se4Var3 = ze0.a;
                    } else {
                        se4Var3 = se4Var;
                    }
                }
                bq5Var3 = bq5VarA;
                z7 = z3;
                z92Var.q();
                z92Var.W(1691738187);
                objK = z92Var.K();
                obj = dx0.a;
                if (objK == obj) {
                    objK = new gt3();
                    z92Var.g0(objK);
                }
                gt3Var = (gt3) objK;
                z92Var.p(false);
                if (z7) {
                    j = ye0Var4.a;
                } else {
                    j = ye0Var4.c;
                }
                long j5 = j;
                if (z7) {
                    j2 = ye0Var4.b;
                } else {
                    j2 = ye0Var4.d;
                }
                if (df0Var2 == null) {
                    z92Var.W(1691921830);
                    z92Var.p(false);
                    se4Var3 = se4Var3;
                    gt3Var = gt3Var;
                    i3 = i3;
                    n60Var2 = n60Var2;
                    bq5Var3 = bq5Var3;
                    df0Var4 = df0Var2;
                    omVar = null;
                } else {
                    z92Var.W(-499611205);
                    i12 = ((i3 >> 9) & 896) | ((i3 >> 6) & 14);
                    objK2 = z92Var.K();
                    if (objK2 == obj) {
                        objK2 = new cw5();
                        z92Var.g0(objK2);
                    }
                    cw5Var = (cw5) objK2;
                    zF = z92Var.f(gt3Var);
                    objK3 = z92Var.K();
                    if (zF) {
                        objK3 = new bf0(gt3Var, cw5Var, null, (byte) 0);
                        z92Var.g0(objK3);
                    } else {
                        objK3 = new bf0(gt3Var, cw5Var, null, (byte) 0);
                        z92Var.g0(objK3);
                    }
                    rl3.i((o82) objK3, z92Var, gt3Var);
                    mo2Var = (mo2) is0.O0(cw5Var);
                    if (z7) {
                        f = 0.0f;
                    } else {
                        f = df0Var2.a;
                    }
                    objK4 = z92Var.K();
                    if (objK4 == obj) {
                        objK4 = new al(new vk1(f), t60.O, null, 12);
                        z92Var.g0(objK4);
                    }
                    alVar = (al) objK4;
                    vk1 vk1Var3 = new vk1(f);
                    boolean zH4 = z92Var.h(alVar) | z92Var.c(f) | ((((i12 & 14) ^ 6) <= 4 && z92Var.g(z7)) || (i12 & 6) == 4);
                    if (((i12 & 896) ^ 384) > 256) {
                    }
                    zH = zH4 | z4 | z92Var.h(mo2Var);
                    objK5 = z92Var.K();
                    if (zH) {
                        df0 df0Var8 = df0Var2;
                        objK5 = new cf0(alVar, f, z7, df0Var8, mo2Var, (g11) null);
                        df0Var4 = df0Var8;
                        z92Var.g0(objK5);
                    } else {
                        df0 df0Var9 = df0Var2;
                        objK5 = new cf0(alVar, f, z7, df0Var9, mo2Var, (g11) null);
                        df0Var4 = df0Var9;
                        z92Var.g0(objK5);
                    }
                    rl3.i((o82) objK5, z92Var, vk1Var3);
                    omVar = alVar.c;
                    z92Var.p(false);
                }
                if (omVar != null) {
                }
                objK6 = z92Var.K();
                if (objK6 == obj) {
                    objK6 = new t4((byte) 12);
                    z92Var.g0(objK6);
                }
                se4 se4Var6 = se4Var3;
                int i110 = i3;
                q26.b(z72Var, jm5.a(lq3Var2, false, (k82) objK6), z7, bq5Var3, j5, j2, f2, n60Var2, gt3Var, ds3.e0(-535639973, new if0(j2, se4Var6, p82Var), z92Var), z92Var, (i110 & 8078) | ((i110 << 6) & 234881024), 64);
                lq3 lq3Var6 = lq3Var2;
                df0Var3 = df0Var4;
                lq3Var3 = lq3Var6;
                se4Var2 = se4Var6;
                z6 = z7;
                n60Var3 = n60Var2;
                ye0Var3 = ye0Var4;
                bq5Var2 = bq5Var3;
            } else {
                z92Var.Q();
                lq3Var3 = lq3Var2;
                n60Var3 = n60Var2;
                z6 = z3;
                bq5Var2 = bq5VarA;
                ye0Var3 = ye0Var2;
                df0Var3 = df0Var2;
                se4Var2 = se4Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ff0(z72Var, lq3Var3, z6, bq5Var2, ye0Var3, df0Var3, n60Var3, se4Var2, p82Var, i, i2);
            }
        }
        i3 |= 384;
        z3 = z2;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bq5VarA = bq5Var;
                if (z92Var.f(bq5VarA)) {
                }
                i3 |= i15;
            } else {
                bq5VarA = bq5Var;
            }
            i3 |= i15;
        } else {
            bq5VarA = bq5Var;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                ye0Var2 = ye0Var;
                if (z92Var.f(ye0Var2)) {
                }
                i3 |= i16;
            } else {
                ye0Var2 = ye0Var;
            }
            i3 |= i16;
        } else {
            ye0Var2 = ye0Var;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                df0Var2 = df0Var;
                if (z92Var.f(df0Var2)) {
                }
                i3 |= i17;
            } else {
                df0Var2 = df0Var;
            }
            i3 |= i17;
        } else {
            df0Var2 = df0Var;
        }
        i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
            n60Var2 = n60Var;
        } else {
            n60Var2 = n60Var;
            if ((i & 1572864) == 0) {
                if (z92Var.f(n60Var2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (z92Var.f(se4Var)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        if ((i2 & 256) != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (z92Var.f(null)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i3 |= i10;
        }
        if ((i & 805306368) == 0) {
            if (z92Var.h(p82Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i3 |= i13;
        }
        z4 = true;
        if ((i3 & 306783379) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z92Var.N(i3 & 1, z5)) {
            z92Var.S();
            i11 = -458753;
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    lq3Var2 = iq3.k;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    ue4 ue4Var16 = ze0.a;
                    i3 &= -7169;
                    bq5VarA = hq5.a(t60.s, z92Var);
                }
                if ((i2 & 16) != 0) {
                    ue4 ue4Var17 = ze0.a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var4 = us0Var.W;
                    if (ye0Var4 == null) {
                        ye0 ye0Var10 = new ye0(ws0.d(us0Var, y), ws0.d(us0Var, E), ps0.b(A, ws0.d(us0Var, z)), ps0.b(C, ws0.d(us0Var, B)));
                        us0Var.W = ye0Var10;
                        ye0Var4 = ye0Var10;
                    }
                    i3 &= -57345;
                } else {
                    i11 = -458753;
                    ye0Var4 = ye0Var2;
                }
                if ((i2 & 32) != 0) {
                    ue4 ue4Var18 = ze0.a;
                    df0Var2 = new df0(D);
                    i3 &= i11;
                }
                if (i6 != 0) {
                    n60Var2 = null;
                }
                if (i8 != 0) {
                    se4Var3 = ze0.a;
                } else {
                    se4Var3 = se4Var;
                }
            } else {
                if (i14 != 0) {
                    lq3Var2 = iq3.k;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    ue4 ue4Var19 = ze0.a;
                    i3 &= -7169;
                    bq5VarA = hq5.a(t60.s, z92Var);
                }
                if ((i2 & 16) != 0) {
                    ue4 ue4Var110 = ze0.a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var4 = us0Var.W;
                    if (ye0Var4 == null) {
                        ye0 ye0Var11 = new ye0(ws0.d(us0Var, y), ws0.d(us0Var, E), ps0.b(A, ws0.d(us0Var, z)), ps0.b(C, ws0.d(us0Var, B)));
                        us0Var.W = ye0Var11;
                        ye0Var4 = ye0Var11;
                    }
                    i3 &= -57345;
                } else {
                    i11 = -458753;
                    ye0Var4 = ye0Var2;
                }
                if ((i2 & 32) != 0) {
                    ue4 ue4Var111 = ze0.a;
                    df0Var2 = new df0(D);
                    i3 &= i11;
                }
                if (i6 != 0) {
                    n60Var2 = null;
                }
                if (i8 != 0) {
                    se4Var3 = ze0.a;
                } else {
                    se4Var3 = se4Var;
                }
            }
            bq5Var3 = bq5VarA;
            z7 = z3;
            z92Var.q();
            z92Var.W(1691738187);
            objK = z92Var.K();
            obj = dx0.a;
            if (objK == obj) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            gt3Var = (gt3) objK;
            z92Var.p(false);
            if (z7) {
                j = ye0Var4.a;
            } else {
                j = ye0Var4.c;
            }
            long j6 = j;
            if (z7) {
                j2 = ye0Var4.b;
            } else {
                j2 = ye0Var4.d;
            }
            if (df0Var2 == null) {
                z92Var.W(1691921830);
                z92Var.p(false);
                se4Var3 = se4Var3;
                gt3Var = gt3Var;
                i3 = i3;
                n60Var2 = n60Var2;
                bq5Var3 = bq5Var3;
                df0Var4 = df0Var2;
                omVar = null;
            } else {
                z92Var.W(-499611205);
                i12 = ((i3 >> 9) & 896) | ((i3 >> 6) & 14);
                objK2 = z92Var.K();
                if (objK2 == obj) {
                    objK2 = new cw5();
                    z92Var.g0(objK2);
                }
                cw5Var = (cw5) objK2;
                zF = z92Var.f(gt3Var);
                objK3 = z92Var.K();
                if (zF) {
                    objK3 = new bf0(gt3Var, cw5Var, null, (byte) 0);
                    z92Var.g0(objK3);
                } else {
                    objK3 = new bf0(gt3Var, cw5Var, null, (byte) 0);
                    z92Var.g0(objK3);
                }
                rl3.i((o82) objK3, z92Var, gt3Var);
                mo2Var = (mo2) is0.O0(cw5Var);
                if (z7) {
                    f = 0.0f;
                } else {
                    f = df0Var2.a;
                }
                objK4 = z92Var.K();
                if (objK4 == obj) {
                    objK4 = new al(new vk1(f), t60.O, null, 12);
                    z92Var.g0(objK4);
                }
                alVar = (al) objK4;
                vk1 vk1Var4 = new vk1(f);
                boolean zH5 = z92Var.h(alVar) | z92Var.c(f) | ((((i12 & 14) ^ 6) <= 4 && z92Var.g(z7)) || (i12 & 6) == 4);
                if (((i12 & 896) ^ 384) > 256) {
                }
                zH = zH5 | z4 | z92Var.h(mo2Var);
                objK5 = z92Var.K();
                if (zH) {
                    df0 df0Var10 = df0Var2;
                    objK5 = new cf0(alVar, f, z7, df0Var10, mo2Var, (g11) null);
                    df0Var4 = df0Var10;
                    z92Var.g0(objK5);
                } else {
                    df0 df0Var11 = df0Var2;
                    objK5 = new cf0(alVar, f, z7, df0Var11, mo2Var, (g11) null);
                    df0Var4 = df0Var11;
                    z92Var.g0(objK5);
                }
                rl3.i((o82) objK5, z92Var, vk1Var4);
                omVar = alVar.c;
                z92Var.p(false);
            }
            if (omVar != null) {
            }
            objK6 = z92Var.K();
            if (objK6 == obj) {
                objK6 = new t4((byte) 12);
                z92Var.g0(objK6);
            }
            se4 se4Var7 = se4Var3;
            int i111 = i3;
            q26.b(z72Var, jm5.a(lq3Var2, false, (k82) objK6), z7, bq5Var3, j6, j2, f2, n60Var2, gt3Var, ds3.e0(-535639973, new if0(j2, se4Var7, p82Var), z92Var), z92Var, (i111 & 8078) | ((i111 << 6) & 234881024), 64);
            lq3 lq3Var7 = lq3Var2;
            df0Var3 = df0Var4;
            lq3Var3 = lq3Var7;
            se4Var2 = se4Var7;
            z6 = z7;
            n60Var3 = n60Var2;
            ye0Var3 = ye0Var4;
            bq5Var2 = bq5Var3;
        } else {
            z92Var.Q();
            lq3Var3 = lq3Var2;
            n60Var3 = n60Var2;
            z6 = z3;
            bq5Var2 = bq5VarA;
            ye0Var3 = ye0Var2;
            df0Var3 = df0Var2;
            se4Var2 = se4Var;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ff0(z72Var, lq3Var3, z6, bq5Var2, ye0Var3, df0Var3, n60Var3, se4Var2, p82Var, i, i2);
        }
    }

    public static final void b(z72 z72Var, lq3 lq3Var, boolean z2, bq5 bq5Var, ye0 ye0Var, df0 df0Var, se4 se4Var, mv0 mv0Var, z92 z92Var, int i) {
        boolean z3;
        bq5 bq5Var2;
        ye0 ye0Var2;
        df0 df0Var2;
        se4 se4Var2;
        int i2;
        se4 se4Var3;
        ye0 ye0Var3;
        bq5 bq5Var3;
        boolean z4;
        df0 df0Var3;
        z92Var.X(-102343472);
        int i3 = i | (z92Var.h(z72Var) ? 4 : 2) | (z92Var.f(lq3Var) ? 32 : 16) | 114894208;
        if (z92Var.N(i3 & 1, (306783379 & i3) != 306783378)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ue4 ue4Var = ze0.a;
                bq5 bq5VarA = hq5.a(t60.s, z92Var);
                us0 us0Var = (us0) z92Var.j(ws0.a);
                ye0 ye0Var4 = us0Var.X;
                if (ye0Var4 == null) {
                    ye0 ye0Var5 = new ye0(ws0.d(us0Var, rm7.a()), ws0.d(us0Var, rm7.f()), ps0.b(0.12f, ws0.d(us0Var, rm7.c())), ps0.b(0.38f, ws0.d(us0Var, rm7.d())));
                    us0Var.X = ye0Var5;
                    ye0Var4 = ye0Var5;
                }
                df0 df0Var4 = new df0(rm7.e());
                i2 = i3 & (-523265);
                ye0 ye0Var6 = ye0Var4;
                se4Var3 = ze0.a;
                ye0Var3 = ye0Var6;
                bq5Var3 = bq5VarA;
                z4 = true;
                df0Var3 = df0Var4;
            } else {
                z92Var.Q();
                i2 = i3 & (-523265);
                z4 = z2;
                bq5Var3 = bq5Var;
                ye0Var3 = ye0Var;
                df0Var3 = df0Var;
                se4Var3 = se4Var;
            }
            z92Var.q();
            a(z72Var, lq3Var, z4, bq5Var3, ye0Var3, df0Var3, null, se4Var3, mv0Var, z92Var, i2 & 2147483646, 0);
            ye0Var2 = ye0Var3;
            se4Var2 = se4Var3;
            z3 = z4;
            df0Var2 = df0Var3;
            bq5Var2 = bq5Var3;
        } else {
            z92Var.Q();
            z3 = z2;
            bq5Var2 = bq5Var;
            ye0Var2 = ye0Var;
            df0Var2 = df0Var;
            se4Var2 = se4Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new dt(z72Var, lq3Var, z3, bq5Var2, ye0Var2, df0Var2, se4Var2, mv0Var, i);
        }
    }

    public static final lq5 f(int i, int i2, kd0 kd0Var) {
        if (i < 0) {
            lw.e(ps4.h(i, "replay cannot be negative, but was "));
            return null;
        }
        if (i2 < 0) {
            lw.e(ps4.h(i2, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i <= 0 && i2 <= 0 && kd0Var != kd0.k) {
            zu3.o("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ", kd0Var);
            return null;
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new lq5(i, i3, kd0Var);
    }

    public static /* synthetic */ lq5 h(int i, kd0 kd0Var) {
        int i2 = (i & 1) != 0 ? 0 : 1;
        int i3 = (i & 2) == 0 ? 16 : 0;
        if ((i & 4) != 0) {
            kd0Var = kd0.k;
        }
        return f(i2, i3, kd0Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x011e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0125  */
    /* JADX WARN: Code duplicated, block: B:86:0x0138  */
    /* JADX WARN: Code duplicated, block: B:89:0x0173  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void i(z72 z72Var, lq3 lq3Var, boolean z2, bq5 bq5Var, ye0 ye0Var, n60 n60Var, se4 se4Var, mv0 mv0Var, z92 z92Var, int i, int i2) {
        z72 z72Var2;
        int i3;
        lq3 lq3Var2;
        int i4;
        boolean z3;
        int i5;
        bq5 bq5VarA;
        int i6;
        int i7;
        boolean z4;
        se4 se4Var2;
        lq3 lq3Var3;
        boolean z5;
        bq5 bq5Var2;
        ye0 ye0Var2;
        n60 n60VarD;
        s05 s05VarR;
        lq3 lq3Var4;
        us0 us0Var;
        ye0 ye0Var3;
        ye0 ye0Var4;
        long jB;
        int i8;
        lq3 lq3Var5;
        boolean z6;
        bq5 bq5Var3;
        ye0 ye0Var5;
        int i9;
        z92Var.X(399974542);
        if ((i & 6) == 0) {
            z72Var2 = z72Var;
            i3 = (z92Var.h(z72Var2) ? 4 : 2) | i;
        } else {
            z72Var2 = z72Var;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                lq3Var2 = lq3Var;
                i3 |= z92Var.f(lq3Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z3 = z2;
                    if (z92Var.g(z3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        bq5VarA = bq5Var;
                        int i11 = z92Var.f(bq5VarA) ? 2048 : 1024;
                        i3 |= i11;
                    } else {
                        bq5VarA = bq5Var;
                    }
                    i3 |= i11;
                } else {
                    bq5VarA = bq5Var;
                }
                if ((i & 24576) == 0) {
                    i3 |= 8192;
                }
                i6 = 196608 | i3;
                if ((1572864 & i) == 0) {
                    i6 = 720896 | i3;
                }
                i7 = 113246208 | i6;
                if ((805306368 & i) == 0) {
                    if (z92Var.h(mv0Var)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i7 |= i9;
                }
                if ((306783379 & i7) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z92Var.N(i7 & 1, z4)) {
                    z92Var.S();
                    if ((i & 1) != 0 || z92Var.x()) {
                        if (i10 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 8) != 0) {
                            ue4 ue4Var = ze0.a;
                            i7 &= -7169;
                            bq5VarA = hq5.a(t60.s, z92Var);
                        }
                        ue4 ue4Var2 = ze0.a;
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var3 = us0Var.Y;
                        if (ye0Var3 == null) {
                            long j = ps0.f;
                            ye0Var4 = new ye0(j, ws0.d(us0Var, yn7.c()), j, ps0.b(yn7.b(), ws0.d(us0Var, yn7.a())));
                            us0Var.Y = ye0Var4;
                        } else {
                            ye0Var4 = ye0Var3;
                        }
                        float f = t60.t;
                        if (z3) {
                            z92Var.W(-112346942);
                            jB = ws0.e(yn7.d(), z92Var);
                            z92Var.p(false);
                        } else {
                            z92Var.W(-112259336);
                            jB = ps0.b(0.1f, ws0.e(yn7.d(), z92Var));
                            z92Var.p(false);
                        }
                        boolean z7 = z3;
                        i8 = i7 & (-3727361);
                        lq3Var5 = lq3Var4;
                        z6 = z7;
                        bq5 bq5Var4 = bq5VarA;
                        n60VarD = t60.d(f, jB);
                        bq5Var3 = bq5Var4;
                        se4Var2 = ze0.a;
                        ye0Var5 = ye0Var4;
                    } else {
                        z92Var.Q();
                        if ((i2 & 8) != 0) {
                            i7 &= -7169;
                        }
                        ye0Var5 = ye0Var;
                        se4Var2 = se4Var;
                        z6 = z3;
                        i8 = i7 & (-3727361);
                        lq3Var5 = lq3Var2;
                        bq5Var3 = bq5VarA;
                        n60VarD = n60Var;
                    }
                    z92Var.q();
                    a(z72Var2, lq3Var5, z6, bq5Var3, ye0Var5, null, n60VarD, se4Var2, mv0Var, z92Var, 2147483646 & i8, 0);
                    ye0Var2 = ye0Var5;
                    bq5Var2 = bq5Var3;
                    z5 = z6;
                    lq3Var3 = lq3Var5;
                } else {
                    z92Var.Q();
                    se4Var2 = se4Var;
                    lq3Var3 = lq3Var2;
                    z5 = z3;
                    bq5Var2 = bq5VarA;
                    ye0Var2 = ye0Var;
                    n60VarD = n60Var;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new ef0(z72Var, lq3Var3, z5, bq5Var2, ye0Var2, n60VarD, se4Var2, mv0Var, i, i2);
                }
            }
            i3 |= 384;
            z3 = z2;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    bq5VarA = bq5Var;
                    if (z92Var.f(bq5VarA)) {
                    }
                    i3 |= i11;
                } else {
                    bq5VarA = bq5Var;
                }
                i3 |= i11;
            } else {
                bq5VarA = bq5Var;
            }
            if ((i & 24576) == 0) {
                i3 |= 8192;
            }
            i6 = 196608 | i3;
            if ((1572864 & i) == 0) {
                i6 = 720896 | i3;
            }
            i7 = 113246208 | i6;
            if ((805306368 & i) == 0) {
                if (z92Var.h(mv0Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i7 |= i9;
            }
            if ((306783379 & i7) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i7 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var3 = ze0.a;
                        i7 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    ue4 ue4Var4 = ze0.a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var3 = us0Var.Y;
                    if (ye0Var3 == null) {
                        long j2 = ps0.f;
                        ye0Var4 = new ye0(j2, ws0.d(us0Var, yn7.c()), j2, ps0.b(yn7.b(), ws0.d(us0Var, yn7.a())));
                        us0Var.Y = ye0Var4;
                    } else {
                        ye0Var4 = ye0Var3;
                    }
                    float f2 = t60.t;
                    if (z3) {
                        z92Var.W(-112346942);
                        jB = ws0.e(yn7.d(), z92Var);
                        z92Var.p(false);
                    } else {
                        z92Var.W(-112259336);
                        jB = ps0.b(0.1f, ws0.e(yn7.d(), z92Var));
                        z92Var.p(false);
                    }
                    boolean z8 = z3;
                    i8 = i7 & (-3727361);
                    lq3Var5 = lq3Var4;
                    z6 = z8;
                    bq5 bq5Var5 = bq5VarA;
                    n60VarD = t60.d(f2, jB);
                    bq5Var3 = bq5Var5;
                    se4Var2 = ze0.a;
                    ye0Var5 = ye0Var4;
                } else {
                    if (i10 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var5 = ze0.a;
                        i7 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    ue4 ue4Var6 = ze0.a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var3 = us0Var.Y;
                    if (ye0Var3 == null) {
                        long j3 = ps0.f;
                        ye0Var4 = new ye0(j3, ws0.d(us0Var, yn7.c()), j3, ps0.b(yn7.b(), ws0.d(us0Var, yn7.a())));
                        us0Var.Y = ye0Var4;
                    } else {
                        ye0Var4 = ye0Var3;
                    }
                    float f3 = t60.t;
                    if (z3) {
                        z92Var.W(-112346942);
                        jB = ws0.e(yn7.d(), z92Var);
                        z92Var.p(false);
                    } else {
                        z92Var.W(-112259336);
                        jB = ps0.b(0.1f, ws0.e(yn7.d(), z92Var));
                        z92Var.p(false);
                    }
                    boolean z9 = z3;
                    i8 = i7 & (-3727361);
                    lq3Var5 = lq3Var4;
                    z6 = z9;
                    bq5 bq5Var6 = bq5VarA;
                    n60VarD = t60.d(f3, jB);
                    bq5Var3 = bq5Var6;
                    se4Var2 = ze0.a;
                    ye0Var5 = ye0Var4;
                }
                z92Var.q();
                a(z72Var2, lq3Var5, z6, bq5Var3, ye0Var5, null, n60VarD, se4Var2, mv0Var, z92Var, 2147483646 & i8, 0);
                ye0Var2 = ye0Var5;
                bq5Var2 = bq5Var3;
                z5 = z6;
                lq3Var3 = lq3Var5;
            } else {
                z92Var.Q();
                se4Var2 = se4Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
                bq5Var2 = bq5VarA;
                ye0Var2 = ye0Var;
                n60VarD = n60Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ef0(z72Var, lq3Var3, z5, bq5Var2, ye0Var2, n60VarD, se4Var2, mv0Var, i, i2);
            }
        }
        i3 |= 48;
        lq3Var2 = lq3Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z3 = z2;
                if (z92Var.g(z3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    bq5VarA = bq5Var;
                    if (z92Var.f(bq5VarA)) {
                    }
                    i3 |= i11;
                } else {
                    bq5VarA = bq5Var;
                }
                i3 |= i11;
            } else {
                bq5VarA = bq5Var;
            }
            if ((i & 24576) == 0) {
                i3 |= 8192;
            }
            i6 = 196608 | i3;
            if ((1572864 & i) == 0) {
                i6 = 720896 | i3;
            }
            i7 = 113246208 | i6;
            if ((805306368 & i) == 0) {
                if (z92Var.h(mv0Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i7 |= i9;
            }
            if ((306783379 & i7) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i7 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var7 = ze0.a;
                        i7 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    ue4 ue4Var8 = ze0.a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var3 = us0Var.Y;
                    if (ye0Var3 == null) {
                        long j4 = ps0.f;
                        ye0Var4 = new ye0(j4, ws0.d(us0Var, yn7.c()), j4, ps0.b(yn7.b(), ws0.d(us0Var, yn7.a())));
                        us0Var.Y = ye0Var4;
                    } else {
                        ye0Var4 = ye0Var3;
                    }
                    float f4 = t60.t;
                    if (z3) {
                        z92Var.W(-112346942);
                        jB = ws0.e(yn7.d(), z92Var);
                        z92Var.p(false);
                    } else {
                        z92Var.W(-112259336);
                        jB = ps0.b(0.1f, ws0.e(yn7.d(), z92Var));
                        z92Var.p(false);
                    }
                    boolean z10 = z3;
                    i8 = i7 & (-3727361);
                    lq3Var5 = lq3Var4;
                    z6 = z10;
                    bq5 bq5Var7 = bq5VarA;
                    n60VarD = t60.d(f4, jB);
                    bq5Var3 = bq5Var7;
                    se4Var2 = ze0.a;
                    ye0Var5 = ye0Var4;
                } else {
                    if (i10 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        ue4 ue4Var9 = ze0.a;
                        i7 &= -7169;
                        bq5VarA = hq5.a(t60.s, z92Var);
                    }
                    ue4 ue4Var10 = ze0.a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var3 = us0Var.Y;
                    if (ye0Var3 == null) {
                        long j5 = ps0.f;
                        ye0Var4 = new ye0(j5, ws0.d(us0Var, yn7.c()), j5, ps0.b(yn7.b(), ws0.d(us0Var, yn7.a())));
                        us0Var.Y = ye0Var4;
                    } else {
                        ye0Var4 = ye0Var3;
                    }
                    float f5 = t60.t;
                    if (z3) {
                        z92Var.W(-112346942);
                        jB = ws0.e(yn7.d(), z92Var);
                        z92Var.p(false);
                    } else {
                        z92Var.W(-112259336);
                        jB = ps0.b(0.1f, ws0.e(yn7.d(), z92Var));
                        z92Var.p(false);
                    }
                    boolean z11 = z3;
                    i8 = i7 & (-3727361);
                    lq3Var5 = lq3Var4;
                    z6 = z11;
                    bq5 bq5Var8 = bq5VarA;
                    n60VarD = t60.d(f5, jB);
                    bq5Var3 = bq5Var8;
                    se4Var2 = ze0.a;
                    ye0Var5 = ye0Var4;
                }
                z92Var.q();
                a(z72Var2, lq3Var5, z6, bq5Var3, ye0Var5, null, n60VarD, se4Var2, mv0Var, z92Var, 2147483646 & i8, 0);
                ye0Var2 = ye0Var5;
                bq5Var2 = bq5Var3;
                z5 = z6;
                lq3Var3 = lq3Var5;
            } else {
                z92Var.Q();
                se4Var2 = se4Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
                bq5Var2 = bq5VarA;
                ye0Var2 = ye0Var;
                n60VarD = n60Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ef0(z72Var, lq3Var3, z5, bq5Var2, ye0Var2, n60VarD, se4Var2, mv0Var, i, i2);
            }
        }
        i3 |= 384;
        z3 = z2;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bq5VarA = bq5Var;
                if (z92Var.f(bq5VarA)) {
                }
                i3 |= i11;
            } else {
                bq5VarA = bq5Var;
            }
            i3 |= i11;
        } else {
            bq5VarA = bq5Var;
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        i6 = 196608 | i3;
        if ((1572864 & i) == 0) {
            i6 = 720896 | i3;
        }
        i7 = 113246208 | i6;
        if ((805306368 & i) == 0) {
            if (z92Var.h(mv0Var)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i7 |= i9;
        }
        if ((306783379 & i7) != 306783378) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z92Var.N(i7 & 1, z4)) {
            z92Var.S();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    ue4 ue4Var11 = ze0.a;
                    i7 &= -7169;
                    bq5VarA = hq5.a(t60.s, z92Var);
                }
                ue4 ue4Var12 = ze0.a;
                us0Var = (us0) z92Var.j(ws0.a);
                ye0Var3 = us0Var.Y;
                if (ye0Var3 == null) {
                    long j6 = ps0.f;
                    ye0Var4 = new ye0(j6, ws0.d(us0Var, yn7.c()), j6, ps0.b(yn7.b(), ws0.d(us0Var, yn7.a())));
                    us0Var.Y = ye0Var4;
                } else {
                    ye0Var4 = ye0Var3;
                }
                float f6 = t60.t;
                if (z3) {
                    z92Var.W(-112346942);
                    jB = ws0.e(yn7.d(), z92Var);
                    z92Var.p(false);
                } else {
                    z92Var.W(-112259336);
                    jB = ps0.b(0.1f, ws0.e(yn7.d(), z92Var));
                    z92Var.p(false);
                }
                boolean z12 = z3;
                i8 = i7 & (-3727361);
                lq3Var5 = lq3Var4;
                z6 = z12;
                bq5 bq5Var9 = bq5VarA;
                n60VarD = t60.d(f6, jB);
                bq5Var3 = bq5Var9;
                se4Var2 = ze0.a;
                ye0Var5 = ye0Var4;
            } else {
                if (i10 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    ue4 ue4Var13 = ze0.a;
                    i7 &= -7169;
                    bq5VarA = hq5.a(t60.s, z92Var);
                }
                ue4 ue4Var14 = ze0.a;
                us0Var = (us0) z92Var.j(ws0.a);
                ye0Var3 = us0Var.Y;
                if (ye0Var3 == null) {
                    long j7 = ps0.f;
                    ye0Var4 = new ye0(j7, ws0.d(us0Var, yn7.c()), j7, ps0.b(yn7.b(), ws0.d(us0Var, yn7.a())));
                    us0Var.Y = ye0Var4;
                } else {
                    ye0Var4 = ye0Var3;
                }
                float f7 = t60.t;
                if (z3) {
                    z92Var.W(-112346942);
                    jB = ws0.e(yn7.d(), z92Var);
                    z92Var.p(false);
                } else {
                    z92Var.W(-112259336);
                    jB = ps0.b(0.1f, ws0.e(yn7.d(), z92Var));
                    z92Var.p(false);
                }
                boolean z13 = z3;
                i8 = i7 & (-3727361);
                lq3Var5 = lq3Var4;
                z6 = z13;
                bq5 bq5Var10 = bq5VarA;
                n60VarD = t60.d(f7, jB);
                bq5Var3 = bq5Var10;
                se4Var2 = ze0.a;
                ye0Var5 = ye0Var4;
            }
            z92Var.q();
            a(z72Var2, lq3Var5, z6, bq5Var3, ye0Var5, null, n60VarD, se4Var2, mv0Var, z92Var, 2147483646 & i8, 0);
            ye0Var2 = ye0Var5;
            bq5Var2 = bq5Var3;
            z5 = z6;
            lq3Var3 = lq3Var5;
        } else {
            z92Var.Q();
            se4Var2 = se4Var;
            lq3Var3 = lq3Var2;
            z5 = z3;
            bq5Var2 = bq5VarA;
            ye0Var2 = ye0Var;
            n60VarD = n60Var;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ef0(z72Var, lq3Var3, z5, bq5Var2, ye0Var2, n60VarD, se4Var2, mv0Var, i, i2);
        }
    }

    public static final void j(final lq3 lq3Var, final o82 o82Var, z92 z92Var, final int i, final int i2) {
        int i3;
        z92Var.X(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.h(o82Var) ? 32 : 16;
        }
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                lq3Var = iq3.k;
            }
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new e16(hq3.p);
                z92Var.g0(objK);
            }
            k((e16) objK, lq3Var, o82Var, z92Var, (i3 << 3) & 1008);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.b16
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    y75.j(lq3Var, o82Var, (z92) obj, iZ, i2 ? 1 : 0);
                    return nm6.a;
                }
            };
        }
    }

    public static final void k(e16 e16Var, lq3 lq3Var, o82 o82Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-511989831);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(e16Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(o82Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            int iHashCode = Long.hashCode(z92Var.T);
            x92 x92VarJ = J(z92Var);
            lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
            zl4 zl4VarL = z92Var.l();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(e16Var.c, z92Var, e16Var);
            qu2.M(e16Var.d, z92Var, x92VarJ);
            qu2.M(e16Var.e, z92Var, o82Var);
            xw0.c.getClass();
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            z92Var.p(true);
            if (z92Var.z()) {
                z92Var.W(-1259187287);
                z92Var.p(false);
            } else {
                z92Var.W(-1259245908);
                boolean zH = z92Var.h(e16Var);
                Object objK = z92Var.K();
                if (zH || objK == dx0.a) {
                    objK = new ne5(e16Var, (byte) 5);
                    z92Var.g0(objK);
                }
                rl3.n((z72) objK, z92Var);
                z92Var.p(false);
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new l70(e16Var, lq3Var, o82Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x013d  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void l(final z72 z72Var, lq3 lq3Var, boolean z2, bq5 bq5Var, ye0 ye0Var, se4 se4Var, final p82 p82Var, z92 z92Var, final int i, final int i2) {
        z72 z72Var2;
        int i3;
        lq3 lq3Var2;
        int i4;
        boolean z3;
        int i5;
        ye0 ye0Var2;
        int i6;
        boolean z4;
        final bq5 bq5Var2;
        final lq3 lq3Var3;
        final boolean z5;
        final ye0 ye0Var3;
        final se4 se4Var2;
        s05 s05VarR;
        lq3 lq3Var4;
        bq5 bq5VarA;
        int i7;
        int i8;
        int i9;
        lq3 lq3Var5;
        se4 se4Var3;
        ye0 ye0Var4;
        boolean z6;
        us0 us0Var;
        ye0 ye0Var5;
        ye0 ye0Var6;
        int i10;
        z92Var.X(-1061374109);
        if ((i & 6) == 0) {
            z72Var2 = z72Var;
            i3 = (z92Var.h(z72Var2) ? 4 : 2) | i;
        } else {
            z72Var2 = z72Var;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                lq3Var2 = lq3Var;
                i3 |= z92Var.f(lq3Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z3 = z2;
                    if (z92Var.g(z3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        ye0Var2 = ye0Var;
                        int i12 = z92Var.f(ye0Var2) ? 16384 : 8192;
                        i3 |= i12;
                    } else {
                        ye0Var2 = ye0Var;
                    }
                    i3 |= i12;
                } else {
                    ye0Var2 = ye0Var;
                }
                i6 = i3 | 115015680;
                if ((805306368 & i) != 0) {
                    if (z92Var.h(p82Var)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i6 |= i10;
                }
                if ((306783379 & i6) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z92Var.N(i6 & 1, z4)) {
                    z92Var.S();
                    if ((i & 1) != 0 || z92Var.x()) {
                        if (i11 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        boolean z7 = i4 == 0 ? z3 : true;
                        ue4 ue4Var = ze0.a;
                        bq5VarA = hq5.a(t60.s, z92Var);
                        i7 = i6 & (-7169);
                        if ((i2 & 16) != 0) {
                            us0Var = (us0) z92Var.j(ws0.a);
                            ye0Var5 = us0Var.Z;
                            if (ye0Var5 == null) {
                                long j = ps0.f;
                                ye0Var6 = new ye0(j, ws0.d(us0Var, vs0.v), j, ps0.b(t60.L, ws0.d(us0Var, t60.K)));
                                us0Var.Z = ye0Var6;
                            } else {
                                ye0Var6 = ye0Var5;
                            }
                            i8 = i6 & (-64513);
                            ye0Var2 = ye0Var6;
                        } else {
                            i8 = i7;
                        }
                        i9 = i8;
                        lq3Var5 = lq3Var4;
                        se4Var3 = ze0.b;
                        ye0Var4 = ye0Var2;
                        z6 = z7;
                    } else {
                        z92Var.Q();
                        int i13 = i6 & (-7169);
                        if ((i2 & 16) != 0) {
                            i13 = i6 & (-64513);
                        }
                        boolean z8 = z3;
                        i9 = i13;
                        z6 = z8;
                        se4Var3 = se4Var;
                        lq3Var5 = lq3Var2;
                        ye0Var4 = ye0Var2;
                        bq5VarA = bq5Var;
                    }
                    z92Var.q();
                    a(z72Var2, lq3Var5, z6, bq5VarA, ye0Var4, null, null, se4Var3, p82Var, z92Var, i9 & 2147483646, 0);
                    ye0Var3 = ye0Var4;
                    se4Var2 = se4Var3;
                    bq5Var2 = bq5VarA;
                    z5 = z6;
                    lq3Var3 = lq3Var5;
                } else {
                    z92Var.Q();
                    bq5Var2 = bq5Var;
                    lq3Var3 = lq3Var2;
                    z5 = z3;
                    ye0Var3 = ye0Var2;
                    se4Var2 = se4Var;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.gf0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            y75.l(z72Var, lq3Var3, z5, bq5Var2, ye0Var3, se4Var2, p82Var, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i3 |= 384;
            z3 = z2;
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    ye0Var2 = ye0Var;
                    if (z92Var.f(ye0Var2)) {
                    }
                    i3 |= i12;
                } else {
                    ye0Var2 = ye0Var;
                }
                i3 |= i12;
            } else {
                ye0Var2 = ye0Var;
            }
            i6 = i3 | 115015680;
            if ((805306368 & i) != 0) {
                if (z92Var.h(p82Var)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i6 |= i10;
            }
            if ((306783379 & i6) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i6 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    ue4 ue4Var2 = ze0.a;
                    bq5VarA = hq5.a(t60.s, z92Var);
                    i7 = i6 & (-7169);
                    if ((i2 & 16) != 0) {
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var5 = us0Var.Z;
                        if (ye0Var5 == null) {
                            long j2 = ps0.f;
                            ye0Var6 = new ye0(j2, ws0.d(us0Var, vs0.v), j2, ps0.b(t60.L, ws0.d(us0Var, t60.K)));
                            us0Var.Z = ye0Var6;
                        } else {
                            ye0Var6 = ye0Var5;
                        }
                        i8 = i6 & (-64513);
                        ye0Var2 = ye0Var6;
                    } else {
                        i8 = i7;
                    }
                    i9 = i8;
                    lq3Var5 = lq3Var4;
                    se4Var3 = ze0.b;
                    ye0Var4 = ye0Var2;
                    z6 = z7;
                } else {
                    if (i11 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    ue4 ue4Var3 = ze0.a;
                    bq5VarA = hq5.a(t60.s, z92Var);
                    i7 = i6 & (-7169);
                    if ((i2 & 16) != 0) {
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var5 = us0Var.Z;
                        if (ye0Var5 == null) {
                            long j3 = ps0.f;
                            ye0Var6 = new ye0(j3, ws0.d(us0Var, vs0.v), j3, ps0.b(t60.L, ws0.d(us0Var, t60.K)));
                            us0Var.Z = ye0Var6;
                        } else {
                            ye0Var6 = ye0Var5;
                        }
                        i8 = i6 & (-64513);
                        ye0Var2 = ye0Var6;
                    } else {
                        i8 = i7;
                    }
                    i9 = i8;
                    lq3Var5 = lq3Var4;
                    se4Var3 = ze0.b;
                    ye0Var4 = ye0Var2;
                    z6 = z7;
                }
                z92Var.q();
                a(z72Var2, lq3Var5, z6, bq5VarA, ye0Var4, null, null, se4Var3, p82Var, z92Var, i9 & 2147483646, 0);
                ye0Var3 = ye0Var4;
                se4Var2 = se4Var3;
                bq5Var2 = bq5VarA;
                z5 = z6;
                lq3Var3 = lq3Var5;
            } else {
                z92Var.Q();
                bq5Var2 = bq5Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
                ye0Var3 = ye0Var2;
                se4Var2 = se4Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.gf0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        y75.l(z72Var, lq3Var3, z5, bq5Var2, ye0Var3, se4Var2, p82Var, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 48;
        lq3Var2 = lq3Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z3 = z2;
                if (z92Var.g(z3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    ye0Var2 = ye0Var;
                    if (z92Var.f(ye0Var2)) {
                    }
                    i3 |= i12;
                } else {
                    ye0Var2 = ye0Var;
                }
                i3 |= i12;
            } else {
                ye0Var2 = ye0Var;
            }
            i6 = i3 | 115015680;
            if ((805306368 & i) != 0) {
                if (z92Var.h(p82Var)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i6 |= i10;
            }
            if ((306783379 & i6) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i6 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    ue4 ue4Var4 = ze0.a;
                    bq5VarA = hq5.a(t60.s, z92Var);
                    i7 = i6 & (-7169);
                    if ((i2 & 16) != 0) {
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var5 = us0Var.Z;
                        if (ye0Var5 == null) {
                            long j4 = ps0.f;
                            ye0Var6 = new ye0(j4, ws0.d(us0Var, vs0.v), j4, ps0.b(t60.L, ws0.d(us0Var, t60.K)));
                            us0Var.Z = ye0Var6;
                        } else {
                            ye0Var6 = ye0Var5;
                        }
                        i8 = i6 & (-64513);
                        ye0Var2 = ye0Var6;
                    } else {
                        i8 = i7;
                    }
                    i9 = i8;
                    lq3Var5 = lq3Var4;
                    se4Var3 = ze0.b;
                    ye0Var4 = ye0Var2;
                    z6 = z7;
                } else {
                    if (i11 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    ue4 ue4Var5 = ze0.a;
                    bq5VarA = hq5.a(t60.s, z92Var);
                    i7 = i6 & (-7169);
                    if ((i2 & 16) != 0) {
                        us0Var = (us0) z92Var.j(ws0.a);
                        ye0Var5 = us0Var.Z;
                        if (ye0Var5 == null) {
                            long j5 = ps0.f;
                            ye0Var6 = new ye0(j5, ws0.d(us0Var, vs0.v), j5, ps0.b(t60.L, ws0.d(us0Var, t60.K)));
                            us0Var.Z = ye0Var6;
                        } else {
                            ye0Var6 = ye0Var5;
                        }
                        i8 = i6 & (-64513);
                        ye0Var2 = ye0Var6;
                    } else {
                        i8 = i7;
                    }
                    i9 = i8;
                    lq3Var5 = lq3Var4;
                    se4Var3 = ze0.b;
                    ye0Var4 = ye0Var2;
                    z6 = z7;
                }
                z92Var.q();
                a(z72Var2, lq3Var5, z6, bq5VarA, ye0Var4, null, null, se4Var3, p82Var, z92Var, i9 & 2147483646, 0);
                ye0Var3 = ye0Var4;
                se4Var2 = se4Var3;
                bq5Var2 = bq5VarA;
                z5 = z6;
                lq3Var3 = lq3Var5;
            } else {
                z92Var.Q();
                bq5Var2 = bq5Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
                ye0Var3 = ye0Var2;
                se4Var2 = se4Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.gf0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        y75.l(z72Var, lq3Var3, z5, bq5Var2, ye0Var3, se4Var2, p82Var, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 384;
        z3 = z2;
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                ye0Var2 = ye0Var;
                if (z92Var.f(ye0Var2)) {
                }
                i3 |= i12;
            } else {
                ye0Var2 = ye0Var;
            }
            i3 |= i12;
        } else {
            ye0Var2 = ye0Var;
        }
        i6 = i3 | 115015680;
        if ((805306368 & i) != 0) {
            if (z92Var.h(p82Var)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i6 |= i10;
        }
        if ((306783379 & i6) != 306783378) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z92Var.N(i6 & 1, z4)) {
            z92Var.S();
            if ((i & 1) != 0) {
                if (i11 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if (i4 == 0) {
                }
                ue4 ue4Var6 = ze0.a;
                bq5VarA = hq5.a(t60.s, z92Var);
                i7 = i6 & (-7169);
                if ((i2 & 16) != 0) {
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var5 = us0Var.Z;
                    if (ye0Var5 == null) {
                        long j6 = ps0.f;
                        ye0Var6 = new ye0(j6, ws0.d(us0Var, vs0.v), j6, ps0.b(t60.L, ws0.d(us0Var, t60.K)));
                        us0Var.Z = ye0Var6;
                    } else {
                        ye0Var6 = ye0Var5;
                    }
                    i8 = i6 & (-64513);
                    ye0Var2 = ye0Var6;
                } else {
                    i8 = i7;
                }
                i9 = i8;
                lq3Var5 = lq3Var4;
                se4Var3 = ze0.b;
                ye0Var4 = ye0Var2;
                z6 = z7;
            } else {
                if (i11 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if (i4 == 0) {
                }
                ue4 ue4Var7 = ze0.a;
                bq5VarA = hq5.a(t60.s, z92Var);
                i7 = i6 & (-7169);
                if ((i2 & 16) != 0) {
                    us0Var = (us0) z92Var.j(ws0.a);
                    ye0Var5 = us0Var.Z;
                    if (ye0Var5 == null) {
                        long j7 = ps0.f;
                        ye0Var6 = new ye0(j7, ws0.d(us0Var, vs0.v), j7, ps0.b(t60.L, ws0.d(us0Var, t60.K)));
                        us0Var.Z = ye0Var6;
                    } else {
                        ye0Var6 = ye0Var5;
                    }
                    i8 = i6 & (-64513);
                    ye0Var2 = ye0Var6;
                } else {
                    i8 = i7;
                }
                i9 = i8;
                lq3Var5 = lq3Var4;
                se4Var3 = ze0.b;
                ye0Var4 = ye0Var2;
                z6 = z7;
            }
            z92Var.q();
            a(z72Var2, lq3Var5, z6, bq5VarA, ye0Var4, null, null, se4Var3, p82Var, z92Var, i9 & 2147483646, 0);
            ye0Var3 = ye0Var4;
            se4Var2 = se4Var3;
            bq5Var2 = bq5VarA;
            z5 = z6;
            lq3Var3 = lq3Var5;
        } else {
            z92Var.Q();
            bq5Var2 = bq5Var;
            lq3Var3 = lq3Var2;
            z5 = z3;
            ye0Var3 = ye0Var2;
            se4Var2 = se4Var;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.gf0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y75.l(z72Var, lq3Var3, z5, bq5Var2, ye0Var3, se4Var2, p82Var, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static lq3 m(lq3 lq3Var, ed0 ed0Var, bq5 bq5Var, int i) {
        if ((i & 2) != 0) {
            bq5Var = rl3.L;
        }
        return lq3Var.y0(new i10(0L, ed0Var, bq5Var, 1));
    }

    public static final lq3 n(lq3 lq3Var, long j, bq5 bq5Var) {
        return lq3Var.y0(new i10(j, null, bq5Var, 2));
    }

    public static e12 p(e12 e12Var, int i) {
        kd0 kd0Var;
        if (i < 0 && i != -2 && i != -1) {
            lw.e(ps4.h(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            i = 0;
            kd0Var = kd0.l;
        } else {
            kd0Var = kd0.k;
        }
        int i2 = i;
        kd0 kd0Var2 = kd0Var;
        return e12Var instanceof r92 ? r92.I((r92) e12Var, null, i2, kd0Var2, 1) : new kn0(e12Var, null, i2, kd0Var2, 2);
    }

    public static lq3 q(lq3 lq3Var) {
        return lq3Var.y0(new zo0(new t4((byte) 13)));
    }

    public static final Object r(g11 g11Var, k82 k82Var, x75 x75Var) {
        if (x75Var.j() && x75Var.l() && x75Var.k()) {
            return k82Var.A(g11Var);
        }
        return g11Var.getContext().b0(c85.k) == null ? k82Var.A(g11Var) : S(g11Var, k82Var, x75Var);
    }

    public static w42 s(Context context) {
        ProviderInfo providerInfo;
        u42 u42Var;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        et2.l("Package manager required to locate emoji font provider", packageManager);
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            u42Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                u42Var = new u42(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                u42Var = null;
            }
        }
        if (u42Var == null) {
            return null;
        }
        return new w42(new v42(context, u42Var));
    }

    public static final i42 t(Context context) {
        wz7 wz7Var = new wz7((byte) 8);
        context.getApplicationContext();
        return new i42(wz7Var, new tf(Build.VERSION.SDK_INT >= 31 ? l52.a.a(context) : 0));
    }

    public static final ac5 v(o31 o31Var) {
        ac5 ac5Var;
        o31Var.getClass();
        jc5 jc5Var = (jc5) o31Var.a(J);
        Bundle bundle = null;
        if (jc5Var == null) {
            lw.n("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ns6 ns6Var = (ns6) o31Var.a(K);
        if (ns6Var == null) {
            lw.n("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) o31Var.a(L);
        String str = (String) o31Var.a(qp2.h);
        if (str == null) {
            lw.n("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        hc5 hc5VarE = jc5Var.j().E("androidx.lifecycle.internal.SavedStateHandlesProvider");
        ec5 ec5Var = hc5VarE instanceof ec5 ? (ec5) hc5VarE : null;
        if (ec5Var == null) {
            lw.r("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = D(ns6Var).b;
        ac5 ac5Var2 = (ac5) linkedHashMap.get(str);
        if (ac5Var2 != null) {
            return ac5Var2;
        }
        ec5Var.b();
        Bundle bundle3 = ec5Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                ec5Var.c = null;
            }
            bundle = bundle4;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            ac5Var = new ac5();
        } else {
            ClassLoader classLoader = ac5.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            vk3 vk3Var = new vk3(bundle2.size());
            for (String str2 : bundle2.keySet()) {
                str2.getClass();
                vk3Var.put(str2, bundle2.get(str2));
            }
            ac5Var = new ac5(vk3Var.b());
        }
        linkedHashMap.put(str, ac5Var);
        return ac5Var;
    }

    public static final void w(jc5 jc5Var) {
        cd3 cd3Var = jc5Var.m().i;
        if (cd3Var != cd3.l && cd3Var != cd3.m) {
            zu3.q("Failed to enable `SavedStateHandle` for `", jc5Var, "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `", cd3Var, "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.");
        } else if (jc5Var.j().E("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            ec5 ec5Var = new ec5(jc5Var.j(), (ns6) jc5Var);
            jc5Var.j().K("androidx.lifecycle.internal.SavedStateHandlesProvider", ec5Var);
            jc5Var.m().a(new b15(ec5Var, (byte) 2));
        }
    }

    public static final e12 x(iq5 iq5Var, u21 u21Var, int i, kd0 kd0Var) {
        return ((i == 0 || i == -3) && kd0Var == kd0.k) ? iq5Var : new kn0(i, kd0Var, u21Var, iq5Var);
    }

    public static Application z(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            if (baseContext instanceof Application) {
                return (Application) baseContext;
            }
        }
        lw.o("Could not find an Application in the given context: ", context);
        return null;
    }

    public abstract ux4 C(Class cls);

    public void H(va5 va5Var, Object obj) {
        va5Var.getClass();
        if (obj == null) {
            return;
        }
        ab5 ab5VarD0 = va5Var.d0(u());
        try {
            o(ab5VarD0, obj);
            ab5VarD0.Y();
            a98.a(ab5VarD0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }

    public void I(va5 va5Var, ArrayList arrayList) {
        ab5 ab5VarD0 = va5Var.d0(u());
        try {
            for (Object obj : arrayList) {
                if (obj != null) {
                    o(ab5VarD0, obj);
                    ab5VarD0.Y();
                    ab5VarD0.reset();
                }
            }
            a98.a(ab5VarD0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }

    public Set N(Class cls) {
        return (Set) O(cls).get();
    }

    public abstract ux4 O(Class cls);

    public void o(ab5 ab5Var, Object obj) {
        xg5 xg5Var = (xg5) obj;
        ab5Var.getClass();
        xg5Var.getClass();
        ab5Var.c(xg5Var.a(), 1);
        ab5Var.u(2, xg5Var.b());
        ab5Var.c(xg5Var.c(), 3);
    }

    public String u() {
        return "INSERT INTO `search_history` (`id`,`query`,`searchedAt`) VALUES (nullif(?, 0),?,?)";
    }

    public Object y(Class cls) {
        ux4 ux4VarC = C(cls);
        if (ux4VarC == null) {
            return null;
        }
        return ux4VarC.get();
    }
}
