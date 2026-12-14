package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.google.ai.edge.litertlm.R;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw2 {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object A(h11 h11Var) {
        Object obj;
        u21 context = h11Var.getContext();
        et2.s(context);
        g11 g11VarN = vp2.n(h11Var);
        oi1 oi1Var = g11VarN instanceof oi1 ? (oi1) g11VarN : null;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        if (oi1Var == null) {
            obj = nm6Var;
        } else {
            w21 w21Var = oi1Var.n;
            if (he.i0(w21Var, context)) {
                oi1Var.p = nm6Var;
                oi1Var.m = 1;
                w21Var.f0(context, oi1Var);
            } else {
                zy6 zy6Var = new zy6(zy6.m);
                u21 u21VarT = context.T(zy6Var);
                oi1Var.p = nm6Var;
                oi1Var.m = 1;
                w21Var.f0(u21VarT, oi1Var);
                if (zy6Var.l) {
                    dv1 dv1VarA = zc6.a();
                    uw uwVar = dv1VarA.o;
                    if (!(uwVar != null ? uwVar.isEmpty() : true)) {
                        if (dv1VarA.m >= 4294967296L) {
                            oi1Var.p = nm6Var;
                            oi1Var.m = 1;
                            dv1VarA.j0(oi1Var);
                        } else {
                            dv1VarA.k0(true);
                            try {
                                oi1Var.run();
                                do {
                                } while (dv1VarA.m0());
                            } catch (Throwable th) {
                                try {
                                    oi1Var.f(th);
                                } catch (Throwable th2) {
                                    dv1VarA.i0(true);
                                    throw th2;
                                }
                            }
                            dv1VarA.i0(true);
                        }
                    }
                    obj = nm6Var;
                }
            }
            obj = e31Var;
        }
        return obj == e31Var ? obj : nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x013d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0145  */
    /* JADX WARN: Code duplicated, block: B:113:0x014a  */
    /* JADX WARN: Code duplicated, block: B:120:0x015f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0168  */
    /* JADX WARN: Code duplicated, block: B:130:0x0187  */
    /* JADX WARN: Code duplicated, block: B:132:0x018b  */
    /* JADX WARN: Code duplicated, block: B:134:0x018f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0193  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x019a  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x01db  */
    /* JADX WARN: Code duplicated, block: B:157:0x0233  */
    /* JADX WARN: Code duplicated, block: B:159:0x0239  */
    /* JADX WARN: Code duplicated, block: B:165:0x024a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0250  */
    /* JADX WARN: Code duplicated, block: B:173:0x025e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0260  */
    /* JADX WARN: Code duplicated, block: B:177:0x0270  */
    /* JADX WARN: Code duplicated, block: B:180:0x0291  */
    /* JADX WARN: Code duplicated, block: B:183:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:185:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:191:0x02db  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:207:0x030a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0310  */
    /* JADX WARN: Code duplicated, block: B:215:0x0326  */
    /* JADX WARN: Code duplicated, block: B:217:0x032c  */
    /* JADX WARN: Code duplicated, block: B:223:0x033c  */
    /* JADX WARN: Code duplicated, block: B:225:0x0342  */
    /* JADX WARN: Code duplicated, block: B:231:0x0352  */
    /* JADX WARN: Code duplicated, block: B:233:0x0358  */
    /* JADX WARN: Code duplicated, block: B:239:0x0368  */
    /* JADX WARN: Code duplicated, block: B:241:0x036e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0386 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x0388  */
    /* JADX WARN: Code duplicated, block: B:253:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:254:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:256:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:258:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:260:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:267:0x03e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:271:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:273:0x0408  */
    /* JADX WARN: Code duplicated, block: B:276:0x040f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:277:0x0411  */
    /* JADX WARN: Code duplicated, block: B:279:0x0461  */
    /* JADX WARN: Code duplicated, block: B:282:0x0471  */
    /* JADX WARN: Code duplicated, block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x0168, please report this as an issue */
    public static final void a(lq3 lq3Var, nb3 nb3Var, final se4 se4Var, final boolean z, final la1 la1Var, final boolean z2, final mf mfVar, ab abVar, qw qwVar, w30 w30Var, ow owVar, final k82 k82Var, z92 z92Var, final int i, final int i2, final int i3) {
        int i4;
        ab abVar2;
        final qw qwVar2;
        int i5;
        boolean z3;
        lq3 lq3Var2;
        nb3 nb3Var2;
        final w30 w30Var2;
        final ow owVar2;
        s05 s05VarR;
        int i6;
        w30 w30Var3;
        w30 w30Var4;
        qw qwVar3;
        int i7;
        ku3 ku3VarE;
        boolean z4;
        Object objK;
        Object obj;
        vz2 vz2Var;
        boolean z5;
        Object objK2;
        Object objK3;
        d31 d31Var;
        rc2 rc2Var;
        wz7 wz7Var;
        int i8;
        boolean zD;
        Object objK4;
        nb3 nb3Var3;
        int i9;
        vz2 vz2Var2;
        c74 c74Var;
        boolean z6;
        lq3 lq3VarB0;
        Object objK5;
        boolean zD2;
        Object objK6;
        z92Var.X(924924659);
        if ((i & 6) == 0) {
            i4 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= z92Var.f(nb3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= z92Var.f(se4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= z92Var.g(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= z92Var.g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= z92Var.f(la1Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= z92Var.g(z2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= z92Var.f(mfVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= 33554432;
        }
        int i10 = i3 & 512;
        if (i10 != 0) {
            i4 |= 805306368;
            abVar2 = abVar;
        } else {
            abVar2 = abVar;
            if ((i & 805306368) == 0) {
                i4 |= z92Var.f(abVar2) ? 536870912 : 268435456;
            }
        }
        int i11 = i3 & 1024;
        if (i11 != 0) {
            qwVar2 = qwVar;
            i5 = i2 | 6;
        } else {
            qwVar2 = qwVar;
            if ((i2 & 6) == 0) {
                i5 = i2 | (z92Var.f(qwVar2) ? 4 : 2);
            } else {
                i5 = i2;
            }
        }
        int i12 = i4;
        int i13 = i3 & 2048;
        if (i13 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= z92Var.f(w30Var) ? 32 : 16;
        }
        int i14 = i5;
        int i15 = i3 & 4096;
        if (i15 == 0) {
            if ((i2 & 384) == 0) {
                i14 |= z92Var.f(owVar) ? 256 : 128;
            }
            if ((i2 & 3072) != 0) {
                i14 |= z92Var.h(k82Var) ? 2048 : 1024;
            }
            if ((i12 & 306783379) == 306783378 || (i14 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z92Var.N(i12 & 1, z3)) {
                z92Var.S();
                if ((i & 1) != 0 || z92Var.x()) {
                    i6 = i12 & (-234881025);
                    if (i10 != 0) {
                        abVar2 = null;
                    }
                    if (i11 != 0) {
                        qwVar2 = null;
                    }
                    if (i13 != 0) {
                        w30Var3 = null;
                    } else {
                        w30Var3 = w30Var;
                    }
                    if (i15 != 0) {
                        w30Var4 = w30Var3;
                        qwVar3 = qwVar2;
                        owVar = null;
                    } else {
                        w30Var4 = w30Var3;
                    }
                    z92Var.q();
                    i7 = i6 >> 3;
                    int i16 = i7 & 14;
                    int i17 = i16 | ((i14 >> 6) & 112);
                    ku3VarE = ip2.E(k82Var, z92Var);
                    int i18 = i6;
                    int i19 = i14;
                    z4 = (((i17 & 14) ^ 6) <= 4 && z92Var.f(nb3Var)) || (i17 & 6) == 4;
                    objK = z92Var.K();
                    obj = dx0.a;
                    if (z4 || objK == obj) {
                        h83 h83Var = new h83();
                        h83Var.a = new ei4(Integer.MAX_VALUE);
                        h83Var.b = new ei4(Integer.MAX_VALUE);
                        es3 es3Var = es3.q;
                        f21 f21Var = new f21(ku3VarE, (byte) 2);
                        kr krVar = zv5.a;
                        objK = new bb3(new pd1(new q00(new pd1(f21Var, es3Var), nb3Var, h83Var, (byte) 1), es3Var), uy5.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 0);
                        z92Var.g0(objK);
                    }
                    vz2Var = (vz2) objK;
                    int i20 = i18 >> 9;
                    int i21 = i16 | (i20 & 112);
                    z5 = ((((i21 & 112) ^ 48) <= 32 && z92Var.g(z)) || (i21 & 48) == 32) | ((((i21 & 14) ^ 6) <= 4 && z92Var.f(nb3Var)) || (i21 & 6) == 4);
                    objK2 = z92Var.K();
                    if (z5 || objK2 == obj) {
                        objK2 = new qa3(nb3Var, z);
                        z92Var.g0(objK2);
                    }
                    oa3 oa3Var = (oa3) objK2;
                    objK3 = z92Var.K();
                    if (objK3 == obj) {
                        objK3 = rl3.A(z92Var);
                        z92Var.g0(objK3);
                    }
                    d31Var = (d31) objK3;
                    rc2Var = (rc2) z92Var.j(ay0.g);
                    wz7Var = ((Boolean) z92Var.j(ay0.x)).booleanValue() ? null : rz5.a;
                    i8 = i18 & 112;
                    int i22 = i19 << 18;
                    int i23 = (i18 & 65520) | (i20 & 3670016) | (i22 & 29360128) | (i22 & 234881024) | ((i19 << 27) & 1879048192);
                    zD = ((((i23 & 896) ^ 384) <= 256 && z92Var.f(se4Var)) || (i23 & 384) == 256) | ((((i23 & 112) ^ 48) <= 32 && z92Var.f(nb3Var)) || (i23 & 48) == 32) | ((((i23 & 7168) ^ 3072) <= 2048 && z92Var.g(false)) || (i23 & 3072) == 2048) | ((((57344 & i23) ^ 24576) <= 16384 && z92Var.g(z)) || (i23 & 24576) == 16384) | z92Var.d(0) | ((((i23 & 3670016) ^ 1572864) <= 1048576 && z92Var.f(abVar2)) || (i23 & 1572864) == 1048576) | ((((i23 & 29360128) ^ 12582912) <= 8388608 && z92Var.f(w30Var4)) || (i23 & 12582912) == 8388608) | ((((i23 & 234881024) ^ 100663296) <= 67108864 && z92Var.f(owVar)) || (i23 & 100663296) == 67108864) | ((((i23 & 1879048192) ^ 805306368) <= 536870912 && z92Var.f(qwVar3)) || (i23 & 805306368) == 536870912) | z92Var.f(rc2Var) | z92Var.f(wz7Var);
                    objK4 = z92Var.K();
                    if (!zD || objK4 == obj) {
                        nb3Var3 = nb3Var;
                        i9 = 4;
                        Object eb3Var = new eb3(nb3Var3, z, se4Var, vz2Var, qwVar3, owVar, d31Var, rc2Var, wz7Var, abVar2, w30Var4);
                        vz2Var2 = vz2Var;
                        z92Var.g0(eb3Var);
                        objK4 = eb3Var;
                    } else {
                        nb3Var3 = nb3Var;
                        i9 = 4;
                        vz2Var2 = vz2Var;
                    }
                    ba3 ba3Var = (ba3) objK4;
                    if (
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1171
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.hw2.a(com.aibrowser.runtime.lq3, com.aibrowser.runtime.nb3, com.aibrowser.runtime.se4, boolean, com.aibrowser.runtime.la1, boolean, com.aibrowser.runtime.mf, com.aibrowser.runtime.ab, com.aibrowser.runtime.qw, com.aibrowser.runtime.w30, com.aibrowser.runtime.ow, com.aibrowser.runtime.k82, com.aibrowser.runtime.z92, int, int, int):void");
                }

                /* JADX WARN: Code duplicated, block: B:15:0x002d  */
                /* JADX WARN: Code duplicated, block: B:17:0x0032  */
                /* JADX WARN: Code duplicated, block: B:19:0x0036  */
                /* JADX WARN: Code duplicated, block: B:21:0x003e  */
                /* JADX WARN: Code duplicated, block: B:22:0x0041  */
                /* JADX WARN: Code duplicated, block: B:26:0x0052  */
                /* JADX WARN: Code duplicated, block: B:27:0x0054  */
                /* JADX WARN: Code duplicated, block: B:30:0x005c  */
                /* JADX WARN: Code duplicated, block: B:32:0x0063  */
                /* JADX WARN: Code duplicated, block: B:36:0x007d A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:37:0x007f  */
                /* JADX WARN: Code duplicated, block: B:38:0x0082  */
                /* JADX WARN: Code duplicated, block: B:41:0x0087  */
                /* JADX WARN: Code duplicated, block: B:45:0x00c0 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
                /* JADX WARN: Code duplicated, block: B:49:0x00de A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
                /* JADX WARN: Code duplicated, block: B:52:0x0130  */
                /* JADX WARN: Code duplicated, block: B:55:0x0148  */
                /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
                public static final void b(lq3 lq3Var, o82 o82Var, o82 o82Var2, o82 o82Var3, o82 o82Var4, int i, long j, long j2, jv6 jv6Var, final mv0 mv0Var, z92 z92Var, final int i2, final int i3) {
                    final o82 o82Var5;
                    int i4;
                    int i5;
                    o82 o82Var6;
                    int i6;
                    int i7;
                    boolean z;
                    final lq3 lq3Var2;
                    final o82 o82Var7;
                    final o82 o82Var8;
                    final int i8;
                    final long j3;
                    final long j4;
                    final jv6 jv6Var2;
                    final o82 o82Var9;
                    s05 s05VarR;
                    o82 o82Var10;
                    o82 o82Var11;
                    o82 o82Var12;
                    long j5;
                    long jB;
                    int i9;
                    lq3 lq3Var3;
                    jv6 jv6Var3;
                    boolean zF;
                    Object objK;
                    pu3 pu3Var;
                    boolean zF2;
                    Object objK2;
                    z92Var.X(-1211482744);
                    int i10 = i2 | 6;
                    int i11 = i3 & 2;
                    if (i11 == 0) {
                        if ((i2 & 48) == 0) {
                            o82Var5 = o82Var;
                            i10 |= z92Var.h(o82Var5) ? 32 : 16;
                        }
                        i4 = i10 | 384;
                        i5 = i3 & 8;
                        if (i5 != 0) {
                            if ((i2 & 3072) == 0) {
                                o82Var6 = o82Var3;
                                if (z92Var.h(o82Var6)) {
                                    i6 = 2048;
                                } else {
                                    i6 = 1024;
                                }
                                i4 |= i6;
                            }
                            i7 = i4 | 38494208;
                            if ((306783379 & i7) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z92Var.N(i7 & 1, z)) {
                                z92Var.S();
                                if ((i2 & 1) != 0 || z92Var.x()) {
                                    if (i11 != 0) {
                                        o82Var10 = aw0.a;
                                    } else {
                                        o82Var10 = o82Var5;
                                    }
                                    o82Var11 = aw0.b;
                                    if (i5 != 0) {
                                        o82Var6 = aw0.c;
                                    }
                                    o82Var12 = aw0.d;
                                    j5 = ((us0) z92Var.j(ws0.a)).n;
                                    jB = ws0.b(j5, z92Var);
                                    WeakHashMap weakHashMap = qw6.w;
                                    km6 km6Var = new km6(hq2.n(z92Var).g, hq2.n(z92Var).b);
                                    i9 = 2;
                                    lq3Var3 = iq3.k;
                                    jv6Var3 = km6Var;
                                } else {
                                    z92Var.Q();
                                    lq3Var3 = lq3Var;
                                    o82Var12 = o82Var4;
                                    i9 = i;
                                    j5 = j;
                                    jB = j2;
                                    jv6Var3 = jv6Var;
                                    o82Var10 = o82Var5;
                                    o82Var11 = o82Var2;
                                }
                                z92Var.q();
                                zF = z92Var.f(jv6Var3);
                                objK = z92Var.K();
                                Object obj = dx0.a;
                                if (zF || objK == obj) {
                                    objK = new pu3(jv6Var3);
                                    z92Var.g0(objK);
                                }
                                pu3Var = (pu3) objK;
                                zF2 = z92Var.f(pu3Var) | z92Var.f(jv6Var3);
                                o82 o82Var13 = o82Var6;
                                objK2 = z92Var.K();
                                if (zF2 || objK2 == obj) {
                                    objK2 = new i50(pu3Var, jv6Var3, (byte) 10);
                                    z92Var.g0(objK2);
                                }
                                o82 o82Var14 = o82Var10;
                                o82 o82Var15 = o82Var11;
                                o82 o82Var16 = o82Var12;
                                int i12 = i9;
                                long j6 = j5;
                                long j7 = jB;
                                q26.a(ds3.U(lq3Var3, (k82) objK2), null, j6, j7, 0.0f, 0.0f, ds3.e0(848889571, new zc5(i12, o82Var14, mv0Var, o82Var13, o82Var16, pu3Var, o82Var15), z92Var), z92Var, 12582912, 114);
                                j3 = j6;
                                j4 = j7;
                                lq3Var2 = lq3Var3;
                                jv6Var2 = jv6Var3;
                                o82Var5 = o82Var14;
                                o82Var7 = o82Var15;
                                o82Var9 = o82Var13;
                                o82Var8 = o82Var16;
                                i8 = i12;
                            } else {
                                z92Var.Q();
                                lq3Var2 = lq3Var;
                                o82Var7 = o82Var2;
                                o82Var8 = o82Var4;
                                i8 = i;
                                j3 = j;
                                j4 = j2;
                                jv6Var2 = jv6Var;
                                o82Var9 = o82Var6;
                            }
                            s05VarR = z92Var.r();
                            if (s05VarR != null) {
                                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.vc5
                                    @Override // com.aibrowser.runtime.o82
                                    public final Object invoke(Object obj2, Object obj3) {
                                        ((Integer) obj3).getClass();
                                        int iZ = hw2.z(i2 | 1);
                                        hw2.b(lq3Var2, o82Var5, o82Var7, o82Var9, o82Var8, i8, j3, j4, jv6Var2, mv0Var, (z92) obj2, iZ, i3);
                                        return nm6.a;
                                    }
                                };
                            }
                        }
                        i4 = i10 | 3456;
                        o82Var6 = o82Var3;
                        i7 = i4 | 38494208;
                        if ((306783379 & i7) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z92Var.N(i7 & 1, z)) {
                            z92Var.S();
                            if ((i2 & 1) != 0) {
                                if (i11 != 0) {
                                    o82Var10 = aw0.a;
                                } else {
                                    o82Var10 = o82Var5;
                                }
                                o82Var11 = aw0.b;
                                if (i5 != 0) {
                                    o82Var6 = aw0.c;
                                }
                                o82Var12 = aw0.d;
                                j5 = ((us0) z92Var.j(ws0.a)).n;
                                jB = ws0.b(j5, z92Var);
                                WeakHashMap weakHashMap2 = qw6.w;
                                km6 km6Var2 = new km6(hq2.n(z92Var).g, hq2.n(z92Var).b);
                                i9 = 2;
                                lq3Var3 = iq3.k;
                                jv6Var3 = km6Var2;
                            } else {
                                if (i11 != 0) {
                                    o82Var10 = aw0.a;
                                } else {
                                    o82Var10 = o82Var5;
                                }
                                o82Var11 = aw0.b;
                                if (i5 != 0) {
                                    o82Var6 = aw0.c;
                                }
                                o82Var12 = aw0.d;
                                j5 = ((us0) z92Var.j(ws0.a)).n;
                                jB = ws0.b(j5, z92Var);
                                WeakHashMap weakHashMap3 = qw6.w;
                                km6 km6Var3 = new km6(hq2.n(z92Var).g, hq2.n(z92Var).b);
                                i9 = 2;
                                lq3Var3 = iq3.k;
                                jv6Var3 = km6Var3;
                            }
                            z92Var.q();
                            zF = z92Var.f(jv6Var3);
                            objK = z92Var.K();
                            Object obj2 = dx0.a;
                            if (zF) {
                                objK = new pu3(jv6Var3);
                                z92Var.g0(objK);
                            } else {
                                objK = new pu3(jv6Var3);
                                z92Var.g0(objK);
                            }
                            pu3Var = (pu3) objK;
                            zF2 = z92Var.f(pu3Var) | z92Var.f(jv6Var3);
                            o82 o82Var17 = o82Var6;
                            objK2 = z92Var.K();
                            if (zF2) {
                                objK2 = new i50(pu3Var, jv6Var3, (byte) 10);
                                z92Var.g0(objK2);
                            } else {
                                objK2 = new i50(pu3Var, jv6Var3, (byte) 10);
                                z92Var.g0(objK2);
                            }
                            o82 o82Var18 = o82Var10;
                            o82 o82Var19 = o82Var11;
                            o82 o82Var110 = o82Var12;
                            int i13 = i9;
                            long j8 = j5;
                            long j9 = jB;
                            q26.a(ds3.U(lq3Var3, (k82) objK2), null, j8, j9, 0.0f, 0.0f, ds3.e0(848889571, new zc5(i13, o82Var18, mv0Var, o82Var17, o82Var110, pu3Var, o82Var19), z92Var), z92Var, 12582912, 114);
                            j3 = j8;
                            j4 = j9;
                            lq3Var2 = lq3Var3;
                            jv6Var2 = jv6Var3;
                            o82Var5 = o82Var18;
                            o82Var7 = o82Var19;
                            o82Var9 = o82Var17;
                            o82Var8 = o82Var110;
                            i8 = i13;
                        } else {
                            z92Var.Q();
                            lq3Var2 = lq3Var;
                            o82Var7 = o82Var2;
                            o82Var8 = o82Var4;
                            i8 = i;
                            j3 = j;
                            j4 = j2;
                            jv6Var2 = jv6Var;
                            o82Var9 = o82Var6;
                        }
                        s05VarR = z92Var.r();
                        if (s05VarR != null) {
                            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.vc5
                                @Override // com.aibrowser.runtime.o82
                                public final Object invoke(Object obj3, Object obj4) {
                                    ((Integer) obj4).getClass();
                                    int iZ = hw2.z(i2 | 1);
                                    hw2.b(lq3Var2, o82Var5, o82Var7, o82Var9, o82Var8, i8, j3, j4, jv6Var2, mv0Var, (z92) obj3, iZ, i3);
                                    return nm6.a;
                                }
                            };
                        }
                    }
                    i10 = i2 | 54;
                    o82Var5 = o82Var;
                    i4 = i10 | 384;
                    i5 = i3 & 8;
                    if (i5 != 0) {
                        if ((i2 & 3072) == 0) {
                            o82Var6 = o82Var3;
                            if (z92Var.h(o82Var6)) {
                                i6 = 2048;
                            } else {
                                i6 = 1024;
                            }
                            i4 |= i6;
                        }
                        i7 = i4 | 38494208;
                        if ((306783379 & i7) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z92Var.N(i7 & 1, z)) {
                            z92Var.S();
                            if ((i2 & 1) != 0) {
                                if (i11 != 0) {
                                    o82Var10 = aw0.a;
                                } else {
                                    o82Var10 = o82Var5;
                                }
                                o82Var11 = aw0.b;
                                if (i5 != 0) {
                                    o82Var6 = aw0.c;
                                }
                                o82Var12 = aw0.d;
                                j5 = ((us0) z92Var.j(ws0.a)).n;
                                jB = ws0.b(j5, z92Var);
                                WeakHashMap weakHashMap4 = qw6.w;
                                km6 km6Var4 = new km6(hq2.n(z92Var).g, hq2.n(z92Var).b);
                                i9 = 2;
                                lq3Var3 = iq3.k;
                                jv6Var3 = km6Var4;
                            } else {
                                if (i11 != 0) {
                                    o82Var10 = aw0.a;
                                } else {
                                    o82Var10 = o82Var5;
                                }
                                o82Var11 = aw0.b;
                                if (i5 != 0) {
                                    o82Var6 = aw0.c;
                                }
                                o82Var12 = aw0.d;
                                j5 = ((us0) z92Var.j(ws0.a)).n;
                                jB = ws0.b(j5, z92Var);
                                WeakHashMap weakHashMap5 = qw6.w;
                                km6 km6Var5 = new km6(hq2.n(z92Var).g, hq2.n(z92Var).b);
                                i9 = 2;
                                lq3Var3 = iq3.k;
                                jv6Var3 = km6Var5;
                            }
                            z92Var.q();
                            zF = z92Var.f(jv6Var3);
                            objK = z92Var.K();
                            Object obj3 = dx0.a;
                            if (zF) {
                                objK = new pu3(jv6Var3);
                                z92Var.g0(objK);
                            } else {
                                objK = new pu3(jv6Var3);
                                z92Var.g0(objK);
                            }
                            pu3Var = (pu3) objK;
                            zF2 = z92Var.f(pu3Var) | z92Var.f(jv6Var3);
                            o82 o82Var111 = o82Var6;
                            objK2 = z92Var.K();
                            if (zF2) {
                                objK2 = new i50(pu3Var, jv6Var3, (byte) 10);
                                z92Var.g0(objK2);
                            } else {
                                objK2 = new i50(pu3Var, jv6Var3, (byte) 10);
                                z92Var.g0(objK2);
                            }
                            o82 o82Var112 = o82Var10;
                            o82 o82Var113 = o82Var11;
                            o82 o82Var114 = o82Var12;
                            int i14 = i9;
                            long j10 = j5;
                            long j11 = jB;
                            q26.a(ds3.U(lq3Var3, (k82) objK2), null, j10, j11, 0.0f, 0.0f, ds3.e0(848889571, new zc5(i14, o82Var112, mv0Var, o82Var111, o82Var114, pu3Var, o82Var113), z92Var), z92Var, 12582912, 114);
                            j3 = j10;
                            j4 = j11;
                            lq3Var2 = lq3Var3;
                            jv6Var2 = jv6Var3;
                            o82Var5 = o82Var112;
                            o82Var7 = o82Var113;
                            o82Var9 = o82Var111;
                            o82Var8 = o82Var114;
                            i8 = i14;
                        } else {
                            z92Var.Q();
                            lq3Var2 = lq3Var;
                            o82Var7 = o82Var2;
                            o82Var8 = o82Var4;
                            i8 = i;
                            j3 = j;
                            j4 = j2;
                            jv6Var2 = jv6Var;
                            o82Var9 = o82Var6;
                        }
                        s05VarR = z92Var.r();
                        if (s05VarR != null) {
                            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.vc5
                                @Override // com.aibrowser.runtime.o82
                                public final Object invoke(Object obj4, Object obj5) {
                                    ((Integer) obj5).getClass();
                                    int iZ = hw2.z(i2 | 1);
                                    hw2.b(lq3Var2, o82Var5, o82Var7, o82Var9, o82Var8, i8, j3, j4, jv6Var2, mv0Var, (z92) obj4, iZ, i3);
                                    return nm6.a;
                                }
                            };
                        }
                    }
                    i4 = i10 | 3456;
                    o82Var6 = o82Var3;
                    i7 = i4 | 38494208;
                    if ((306783379 & i7) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z92Var.N(i7 & 1, z)) {
                        z92Var.S();
                        if ((i2 & 1) != 0) {
                            if (i11 != 0) {
                                o82Var10 = aw0.a;
                            } else {
                                o82Var10 = o82Var5;
                            }
                            o82Var11 = aw0.b;
                            if (i5 != 0) {
                                o82Var6 = aw0.c;
                            }
                            o82Var12 = aw0.d;
                            j5 = ((us0) z92Var.j(ws0.a)).n;
                            jB = ws0.b(j5, z92Var);
                            WeakHashMap weakHashMap6 = qw6.w;
                            km6 km6Var6 = new km6(hq2.n(z92Var).g, hq2.n(z92Var).b);
                            i9 = 2;
                            lq3Var3 = iq3.k;
                            jv6Var3 = km6Var6;
                        } else {
                            if (i11 != 0) {
                                o82Var10 = aw0.a;
                            } else {
                                o82Var10 = o82Var5;
                            }
                            o82Var11 = aw0.b;
                            if (i5 != 0) {
                                o82Var6 = aw0.c;
                            }
                            o82Var12 = aw0.d;
                            j5 = ((us0) z92Var.j(ws0.a)).n;
                            jB = ws0.b(j5, z92Var);
                            WeakHashMap weakHashMap7 = qw6.w;
                            km6 km6Var7 = new km6(hq2.n(z92Var).g, hq2.n(z92Var).b);
                            i9 = 2;
                            lq3Var3 = iq3.k;
                            jv6Var3 = km6Var7;
                        }
                        z92Var.q();
                        zF = z92Var.f(jv6Var3);
                        objK = z92Var.K();
                        Object obj4 = dx0.a;
                        if (zF) {
                            objK = new pu3(jv6Var3);
                            z92Var.g0(objK);
                        } else {
                            objK = new pu3(jv6Var3);
                            z92Var.g0(objK);
                        }
                        pu3Var = (pu3) objK;
                        zF2 = z92Var.f(pu3Var) | z92Var.f(jv6Var3);
                        o82 o82Var115 = o82Var6;
                        objK2 = z92Var.K();
                        if (zF2) {
                            objK2 = new i50(pu3Var, jv6Var3, (byte) 10);
                            z92Var.g0(objK2);
                        } else {
                            objK2 = new i50(pu3Var, jv6Var3, (byte) 10);
                            z92Var.g0(objK2);
                        }
                        o82 o82Var116 = o82Var10;
                        o82 o82Var117 = o82Var11;
                        o82 o82Var118 = o82Var12;
                        int i15 = i9;
                        long j12 = j5;
                        long j13 = jB;
                        q26.a(ds3.U(lq3Var3, (k82) objK2), null, j12, j13, 0.0f, 0.0f, ds3.e0(848889571, new zc5(i15, o82Var116, mv0Var, o82Var115, o82Var118, pu3Var, o82Var117), z92Var), z92Var, 12582912, 114);
                        j3 = j12;
                        j4 = j13;
                        lq3Var2 = lq3Var3;
                        jv6Var2 = jv6Var3;
                        o82Var5 = o82Var116;
                        o82Var7 = o82Var117;
                        o82Var9 = o82Var115;
                        o82Var8 = o82Var118;
                        i8 = i15;
                    } else {
                        z92Var.Q();
                        lq3Var2 = lq3Var;
                        o82Var7 = o82Var2;
                        o82Var8 = o82Var4;
                        i8 = i;
                        j3 = j;
                        j4 = j2;
                        jv6Var2 = jv6Var;
                        o82Var9 = o82Var6;
                    }
                    s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new o82() { // from class: com.aibrowser.runtime.vc5
                            @Override // com.aibrowser.runtime.o82
                            public final Object invoke(Object obj5, Object obj6) {
                                ((Integer) obj6).getClass();
                                int iZ = hw2.z(i2 | 1);
                                hw2.b(lq3Var2, o82Var5, o82Var7, o82Var9, o82Var8, i8, j3, j4, jv6Var2, mv0Var, (z92) obj5, iZ, i3);
                                return nm6.a;
                            }
                        };
                    }
                }

                public static final void c(final int i, final o82 o82Var, final mv0 mv0Var, final o82 o82Var2, final o82 o82Var3, final jv6 jv6Var, final o82 o82Var4, z92 z92Var, final int i2) {
                    int i3;
                    int i4;
                    z92Var.X(-280287501);
                    int i5 = i2 | (z92Var.d(i) ? 4 : 2) | (z92Var.h(o82Var) ? 32 : 16) | (z92Var.h(mv0Var) ? 256 : 128) | (z92Var.h(o82Var2) ? 2048 : 1024) | (z92Var.h(o82Var3) ? 16384 : 8192) | (z92Var.f(jv6Var) ? 131072 : 65536) | (z92Var.h(o82Var4) ? 1048576 : 524288);
                    byte b2 = 1;
                    if (z92Var.N(i5 & 1, (599187 & i5) != 599186)) {
                        Object objK = z92Var.K();
                        Object obj = dx0.a;
                        if (objK == obj) {
                            objK = new bd5();
                            z92Var.g0(objK);
                        }
                        final bd5 bd5Var = (bd5) objK;
                        boolean z = (i5 & 112) == 32;
                        Object objK2 = z92Var.K();
                        if (z || objK2 == obj) {
                            objK2 = new mv0(605195056, true, new ad5(o82Var, (byte) 3));
                            z92Var.g0(objK2);
                        }
                        final o82 o82Var5 = (o82) objK2;
                        boolean z2 = (i5 & 7168) == 2048;
                        Object objK3 = z92Var.K();
                        if (z2 || objK3 == obj) {
                            objK3 = new mv0(418899191, true, new ad5(o82Var2, (byte) 2));
                            z92Var.g0(objK3);
                        }
                        final o82 o82Var6 = (o82) objK3;
                        boolean z3 = (57344 & i5) == 16384;
                        Object objK4 = z92Var.K();
                        if (z3 || objK4 == obj) {
                            objK4 = new mv0(338600263, true, new ad5(o82Var3, b2));
                            z92Var.g0(objK4);
                        }
                        final o82 o82Var7 = (o82) objK4;
                        boolean z4 = (i5 & 896) == 256;
                        Object objK5 = z92Var.K();
                        if (z4 || objK5 == obj) {
                            objK5 = new mv0(-1776388365, true, new hf0(mv0Var, bd5Var, (byte) 2));
                            z92Var.g0(objK5);
                        }
                        final o82 o82Var8 = (o82) objK5;
                        boolean z5 = (i5 & 3670016) == 1048576;
                        Object objK6 = z92Var.K();
                        if (z5 || objK6 == obj) {
                            objK6 = new mv0(-1731662488, true, new ad5(o82Var4, (byte) 0));
                            z92Var.g0(objK6);
                        }
                        final o82 o82Var9 = (o82) objK6;
                        boolean zF = ((i5 & 458752) == 131072) | z92Var.f(o82Var5) | z92Var.f(o82Var6) | z92Var.f(o82Var7) | ((i5 & 14) == 4) | z92Var.f(o82Var9) | z92Var.f(o82Var8);
                        Object objK7 = z92Var.K();
                        if (zF || objK7 == obj) {
                            i3 = 1;
                            i4 = 0;
                            Object obj2 = new o82() { // from class: com.aibrowser.runtime.wc5
                                @Override // com.aibrowser.runtime.o82
                                public final Object invoke(Object obj3, Object obj4) {
                                    int i6;
                                    int iB0;
                                    int iB1;
                                    ch0 ch0Var;
                                    Integer numValueOf;
                                    int iIntValue;
                                    int iB2;
                                    final f16 f16Var = (f16) obj3;
                                    tz0 tz0Var = (tz0) obj4;
                                    final int iH = tz0.h(tz0Var.a);
                                    final int iG = tz0.g(tz0Var.a);
                                    long jA = tz0.a(tz0Var.a, 0, 0, 0, 0, 10);
                                    p53 layoutDirection = f16Var.getLayoutDirection();
                                    final jv6 jv6Var2 = jv6Var;
                                    int iB = jv6Var2.b(f16Var, layoutDirection);
                                    int iD = jv6Var2.d(f16Var, f16Var.getLayoutDirection());
                                    int iA = jv6Var2.a(f16Var);
                                    final um4 um4VarF = ((vl3) is0.D0(f16Var.O(o82Var5, cd5.k))).F(jA);
                                    int i7 = (-iB) - iD;
                                    int i8 = -iA;
                                    final um4 um4VarF2 = ((vl3) is0.D0(f16Var.O(o82Var6, cd5.m))).F(uz0.i(jA, i7, i8));
                                    final um4 um4VarF3 = ((vl3) is0.D0(f16Var.O(o82Var7, cd5.n))).F(uz0.i(jA, i7, i8));
                                    int i9 = um4VarF3.k;
                                    byte b3 = i;
                                    if (i9 == 0 && um4VarF3.l == 0) {
                                        ch0Var = null;
                                    } else {
                                        int i10 = um4VarF3.l;
                                        p53 p53Var = p53.k;
                                        if (b3 == 0) {
                                            i6 = iB;
                                            if (f16Var.getLayoutDirection() == p53Var) {
                                                iB0 = f16Var.B0(16.0f);
                                                iB1 = iB0 + i6;
                                            } else {
                                                iB1 = ((iH - f16Var.B0(16.0f)) - i9) - iD;
                                            }
                                        } else {
                                            i6 = iB;
                                            if (b3 != 2 && b3 != 3) {
                                                iB1 = (((iH - i9) + i6) - iD) / 2;
                                            } else if (f16Var.getLayoutDirection() == p53Var) {
                                                iB1 = ((iH - f16Var.B0(16.0f)) - i9) - iD;
                                            } else {
                                                iB0 = f16Var.B0(16.0f);
                                                iB1 = iB0 + i6;
                                            }
                                        }
                                        ch0Var = new ch0(iB1, i10);
                                    }
                                    final um4 um4VarF4 = ((vl3) is0.D0(f16Var.O(o82Var9, cd5.o))).F(jA);
                                    int i11 = 0;
                                    boolean z6 = um4VarF4.k == 0 && um4VarF4.l == 0;
                                    if (ch0Var != null) {
                                        if (z6 || b3 == 3) {
                                            iB2 = f16Var.B0(16.0f) + ch0Var.a() + jv6Var2.a(f16Var);
                                        } else {
                                            iB2 = f16Var.B0(16.0f) + ch0Var.a() + um4VarF4.l;
                                        }
                                        numValueOf = Integer.valueOf(iB2);
                                    } else {
                                        numValueOf = null;
                                    }
                                    int i12 = um4VarF2.l;
                                    if (i12 != 0) {
                                        if (numValueOf != null) {
                                            iIntValue = numValueOf.intValue();
                                        } else {
                                            Integer numValueOf2 = Integer.valueOf(um4VarF4.l);
                                            if (z6) {
                                                numValueOf2 = null;
                                            }
                                            iIntValue = numValueOf2 != null ? numValueOf2.intValue() : jv6Var2.a(f16Var);
                                        }
                                        i11 = iIntValue + i12;
                                    }
                                    ym2 ym2Var = new ym2(jv6Var2, f16Var);
                                    final ch0 ch0Var2 = ch0Var;
                                    bd5Var.a.setValue(new ue4(ds3.D(ym2Var, f16Var.getLayoutDirection()), (um4VarF.k == 0 && um4VarF.l == 0) ? ym2Var.c() : f16Var.S(um4VarF.l), ds3.C(ym2Var, f16Var.getLayoutDirection()), z6 ? ym2Var.a() : f16Var.S(um4VarF4.l)));
                                    final um4 um4VarF5 = ((vl3) is0.D0(f16Var.O(o82Var8, cd5.l))).F(jA);
                                    final Integer num = numValueOf;
                                    final int i13 = i11;
                                    return f16Var.Z(iH, iG, mq1.k, new k82() { // from class: com.aibrowser.runtime.yc5
                                        @Override // com.aibrowser.runtime.k82
                                        public final Object A(Object obj5) {
                                            tm4 tm4Var = (tm4) obj5;
                                            tm4.f(tm4Var, um4VarF5, 0, 0);
                                            tm4.f(tm4Var, um4VarF, 0, 0);
                                            um4 um4Var = um4VarF2;
                                            int i14 = iH - um4Var.k;
                                            f16 f16Var2 = f16Var;
                                            p53 layoutDirection2 = f16Var2.getLayoutDirection();
                                            jv6 jv6Var3 = jv6Var2;
                                            int iB3 = ((jv6Var3.b(f16Var2, layoutDirection2) + i14) - jv6Var3.d(f16Var2, f16Var2.getLayoutDirection())) / 2;
                                            int i15 = iG;
                                            tm4.f(tm4Var, um4Var, iB3, i15 - i13);
                                            um4 um4Var2 = um4VarF4;
                                            tm4.f(tm4Var, um4Var2, 0, i15 - um4Var2.l);
                                            ch0 ch0Var3 = ch0Var2;
                                            if (ch0Var3 != null) {
                                                int iB4 = ch0Var3.b();
                                                Integer num2 = num;
                                                num2.getClass();
                                                tm4.f(tm4Var, um4VarF3, iB4, i15 - num2.intValue());
                                            }
                                            return nm6.a;
                                        }
                                    });
                                }
                            };
                            z92Var.g0(obj2);
                            objK7 = obj2;
                        } else {
                            i3 = 1;
                            i4 = 0;
                        }
                        y75.j(null, (o82) objK7, z92Var, i4, i3);
                    } else {
                        z92Var.Q();
                    }
                    s05 s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new o82(i, o82Var, mv0Var, o82Var2, o82Var3, jv6Var, o82Var4, i2) { // from class: com.aibrowser.runtime.xc5
                            public final /* synthetic */ byte k;
                            public final /* synthetic */ o82 l;
                            public final /* synthetic */ mv0 m;
                            public final /* synthetic */ o82 n;
                            public final /* synthetic */ o82 o;
                            public final /* synthetic */ jv6 p;
                            public final /* synthetic */ o82 q;

                            @Override // com.aibrowser.runtime.o82
                            public final Object invoke(Object obj3, Object obj4) {
                                ((Integer) obj4).getClass();
                                int iZ = hw2.z(1);
                                hw2.c(this.k, this.l, this.m, this.n, this.o, this.p, this.q, (z92) obj3, iZ);
                                return nm6.a;
                            }
                        };
                    }
                }

                public static final c06 d(nt2 nt2Var, String str) {
                    nt2Var.getClass();
                    str.getClass();
                    return new c06(str, nt2Var.a);
                }

                public static void f(zm1 zm1Var, qu2 qu2Var, long j) {
                    if (qu2Var instanceof g74) {
                        c15 c15Var = ((g74) qu2Var).b;
                        zm1Var.K0(j, (((long) Float.floatToRawIntBits(c15Var.a)) << 32) | (((long) Float.floatToRawIntBits(c15Var.b)) & 4294967295L), x(c15Var), 1.0f, 3);
                        return;
                    }
                    boolean z = qu2Var instanceof h74;
                    yy1 yy1Var = yy1.a;
                    if (!z) {
                        if (qu2Var instanceof f74) {
                            zm1Var.v0(((f74) qu2Var).b, j, yy1Var);
                            return;
                        } else {
                            lw.q();
                            return;
                        }
                    }
                    h74 h74Var = (h74) qu2Var;
                    gh ghVar = h74Var.c;
                    if (ghVar != null) {
                        zm1Var.v0(ghVar, j, yy1Var);
                        return;
                    }
                    y95 y95Var = h74Var.b;
                    float f = y95Var.b;
                    float f2 = y95Var.a;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (y95Var.h >> 32));
                    zm1Var.n(j, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), (((long) Float.floatToRawIntBits(y95Var.c - f2)) << 32) | (((long) Float.floatToRawIntBits(y95Var.d - f)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), yy1Var);
                }

                public static final Object g(k51 k51Var, o82 o82Var, h11 h11Var) {
                    return k51Var.a(new ds4(o82Var, null, (byte) 1), h11Var);
                }

                public static final c15 h(kq3 kq3Var, boolean z, boolean z2) {
                    if (!kq3Var.k.x) {
                        return c15.e;
                    }
                    if (z) {
                        return t60.O(kq3Var, 8).v1();
                    }
                    qz3 qz3VarO = t60.O(kq3Var, 8);
                    return fo2.n(qz3VarO).g(qz3VarO, z2);
                }

                public static final jc5 i(View view) {
                    view.getClass();
                    while (view != null) {
                        Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
                        jc5 jc5Var = tag instanceof jc5 ? (jc5) tag : null;
                        if (jc5Var != null) {
                            return jc5Var;
                        }
                        Object objX = et2.x(view);
                        view = objX instanceof View ? (View) objX : null;
                    }
                    return null;
                }

                public static final gy2 j(Annotation annotation) {
                    annotation.getClass();
                    Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                    clsAnnotationType.getClass();
                    return f35.a.b(clsAnnotationType);
                }

                public static String k(cw cwVar, int i) {
                    cwVar.getClass();
                    if (i <= 16777215) {
                        return String.valueOf(i);
                    }
                    try {
                        Context context = cwVar.a;
                        context.getClass();
                        String resourceName = context.getResources().getResourceName(i);
                        resourceName.getClass();
                        return resourceName;
                    } catch (Resources.NotFoundException unused) {
                        return String.valueOf(i);
                    }
                }

                public static fn5 l(bw3 bw3Var) {
                    bw3Var.getClass();
                    return hn5.L(bw3Var, new tc3((byte) 5));
                }

                public static final Class m(gy2 gy2Var) {
                    gy2Var.getClass();
                    Class clsA = ((pp0) gy2Var).a();
                    clsA.getClass();
                    return clsA;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                public static final Class n(gy2 gy2Var) {
                    gy2Var.getClass();
                    Class clsA = ((pp0) gy2Var).a();
                    if (clsA.isPrimitive()) {
                        String name = clsA.getName();
                        switch (name.hashCode()) {
                            case -1325958191:
                                if (name.equals("double")) {
                                    return Double.class;
                                }
                                break;
                            case 104431:
                                if (name.equals("int")) {
                                    return Integer.class;
                                }
                                break;
                            case 3039496:
                                if (name.equals("byte")) {
                                    return Byte.class;
                                }
                                break;
                            case 3052374:
                                if (name.equals("char")) {
                                    return Character.class;
                                }
                                break;
                            case 3327612:
                                if (name.equals("long")) {
                                    return Long.class;
                                }
                                break;
                            case 3625364:
                                if (name.equals("void")) {
                                    return Void.class;
                                }
                                break;
                            case 64711720:
                                if (name.equals("boolean")) {
                                    return Boolean.class;
                                }
                                break;
                            case 97526364:
                                if (name.equals("float")) {
                                    return Float.class;
                                }
                                break;
                            case 109413500:
                                if (name.equals("short")) {
                                    return Short.class;
                                }
                                break;
                        }
                    }
                    return clsA;
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                public static final Class o(gy2 gy2Var) {
                    gy2Var.getClass();
                    Class clsA = ((pp0) gy2Var).a();
                    if (clsA.isPrimitive()) {
                        return clsA;
                    }
                    String name = clsA.getName();
                    switch (name.hashCode()) {
                        case -2056817302:
                            if (name.equals("java.lang.Integer")) {
                                return Integer.TYPE;
                            }
                            return null;
                        case -527879800:
                            if (name.equals("java.lang.Float")) {
                                return Float.TYPE;
                            }
                            return null;
                        case -515992664:
                            if (name.equals("java.lang.Short")) {
                                return Short.TYPE;
                            }
                            return null;
                        case 155276373:
                            if (name.equals("java.lang.Character")) {
                                return Character.TYPE;
                            }
                            return null;
                        case 344809556:
                            if (name.equals("java.lang.Boolean")) {
                                return Boolean.TYPE;
                            }
                            return null;
                        case 398507100:
                            if (name.equals("java.lang.Byte")) {
                                return Byte.TYPE;
                            }
                            return null;
                        case 398795216:
                            if (name.equals("java.lang.Long")) {
                                return Long.TYPE;
                            }
                            return null;
                        case 399092968:
                            if (name.equals("java.lang.Void")) {
                                return Void.TYPE;
                            }
                            return null;
                        case 761287205:
                            if (name.equals("java.lang.Double")) {
                                return Double.TYPE;
                            }
                            return null;
                        default:
                            return null;
                    }
                }

                public static final float p(pb6 pb6Var, int i) {
                    if (i < 0) {
                        return 0.0f;
                    }
                    ob6 ob6Var = pb6Var.a;
                    hs3 hs3Var = pb6Var.b;
                    if (ob6Var.a.l.length() == 0) {
                        return 0.0f;
                    }
                    int iMin = Math.min(hs3Var.d(i), Math.min(hs3Var.b - 1, hs3Var.f - 1));
                    if (i > hs3Var.c(iMin, false)) {
                        return 0.0f;
                    }
                    hs3Var.l(iMin);
                    ArrayList arrayList = hs3Var.h;
                    ih4 ih4Var = (ih4) arrayList.get(hq2.r(iMin, arrayList));
                    return ih4Var.a.d.g(iMin - ih4Var.d);
                }

                public static final void q(km5 km5Var) {
                    t60.Q(km5Var).G();
                }

                public static final boolean r(float[] fArr) {
                    return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
                }

                public static boolean s(byte b2) {
                    return b2 > -65;
                }

                public static b73 t(fc3 fc3Var, z72 z72Var) {
                    es3 es3Var = es3.r;
                    int iOrdinal = fc3Var.ordinal();
                    if (iOrdinal == 0) {
                        return new o36(z72Var);
                    }
                    if (iOrdinal == 1) {
                        mb5 mb5Var = new mb5();
                        mb5Var.k = z72Var;
                        mb5Var.l = es3Var;
                        return mb5Var;
                    }
                    if (iOrdinal != 2) {
                        lw.q();
                        return null;
                    }
                    bn6 bn6Var = new bn6();
                    bn6Var.k = z72Var;
                    bn6Var.l = es3Var;
                    return bn6Var;
                }

                public static final kq3 u(hc1 hc1Var, int i) {
                    kq3 kq3Var = ((kq3) hc1Var).k.p;
                    if (kq3Var == null || (kq3Var.n & i) == 0) {
                        return null;
                    }
                    while (kq3Var != null) {
                        int i2 = kq3Var.m;
                        if ((i2 & 2) != 0) {
                            return null;
                        }
                        if ((i2 & i) != 0) {
                            return kq3Var;
                        }
                        kq3Var = kq3Var.p;
                    }
                    return null;
                }

                public static lq3 v(lq3 lq3Var) {
                    return lq3Var.y0(new wo4());
                }

                public static Set w(Object obj) {
                    Set setSingleton = Collections.singleton(obj);
                    setSingleton.getClass();
                    return setSingleton;
                }

                public static final long x(c15 c15Var) {
                    float f = c15Var.c - c15Var.a;
                    return (((long) Float.floatToRawIntBits(c15Var.d - c15Var.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
                }

                public static final void y(x75 x75Var) {
                    if (((AtomicBoolean) x75Var.g.n).get()) {
                        lw.r("Database is closed");
                    }
                }

                public static final int z(int i) {
                    int i2 = 306783378 & i;
                    int i3 = 613566756 & i;
                    return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
                }

                public void e() {
                }
            }
