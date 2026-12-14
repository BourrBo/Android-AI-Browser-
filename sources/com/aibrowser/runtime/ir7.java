package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import android.database.SQLException;
import android.os.Build;
import com.google.ai.edge.litertlm.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ir7 {
    public static final void a(final String str, final String str2, final String str3, final k82 k82Var, final k82 k82Var2, final k82 k82Var3, final z72 z72Var, z92 z92Var, final int i) {
        z92Var.X(556201251);
        int i2 = i | (z92Var.f(str) ? 4 : 2) | (z92Var.f(str2) ? 32 : 16) | (z92Var.f(str3) ? 256 : 128) | (z92Var.h(z72Var) ? 1048576 : 524288);
        if (z92Var.N(i2 & 1, (i2 & 599187) != 599186)) {
            zy1 zy1Var = qt5.a;
            ao2.d(str, k82Var, zy1Var, false, null, vl7.g, null, null, null, null, false, null, null, null, true, 0, 0, null, null, z92Var, (i2 & 14) | 1573296, 12582912, 8257464);
            ao2.d(str2, k82Var2, zy1Var, false, null, vl7.h, null, null, null, null, false, null, null, null, true, 0, 0, null, null, z92Var, ((i2 >> 3) & 14) | 1573296, 12582912, 8257464);
            ao2.d(str3, k82Var3, zy1Var, false, null, vl7.i, null, null, null, null, false, new nj4(), null, null, true, 0, 0, null, null, z92Var, ((i2 >> 6) & 14) | 1573296, 12582912, 8241080);
            y75.a(z72Var, ds3.Y(iq3.k, 0.0f, 8.0f, 1), false, null, null, null, null, null, vl7.j, z92Var, ((i2 >> 18) & 14) | 805306416, 508);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(str, str2, str3, k82Var, k82Var2, k82Var3, z72Var, i) { // from class: com.aibrowser.runtime.fj4
                public final /* synthetic */ String k;
                public final /* synthetic */ String l;
                public final /* synthetic */ String m;
                public final /* synthetic */ k82 n;
                public final /* synthetic */ k82 o;
                public final /* synthetic */ k82 p;
                public final /* synthetic */ z72 q;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(224257);
                    ir7.a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final List list, final k82 k82Var, z92 z92Var, final int i) {
        int i2;
        final List list2;
        final byte b;
        z92Var.X(-602775507);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? z92Var.f(list) : z92Var.h(list) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(k82Var) ? 32 : 16;
        }
        if (!z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            list2 = list;
            b = 0;
            z92Var.Q();
        } else {
            if (list.isEmpty()) {
                z92Var.W(-26747899);
                mb6.b(ao2.B(R.string.password_empty, z92Var), ds3.W(iq3.k, 24.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262140);
                z92Var.p(false);
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    final byte b2 = 1;
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ej4
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = b2;
                            nm6 nm6Var = nm6.a;
                            int i3 = i;
                            k82 k82Var2 = k82Var;
                            List list3 = list;
                            z92 z92Var2 = (z92) obj;
                            ((Integer) obj2).intValue();
                            switch (b3) {
                                case 0:
                                    ir7.b(list3, k82Var2, z92Var2, hw2.z(i3 | 1));
                                    break;
                                default:
                                    ir7.b(list3, k82Var2, z92Var2, hw2.z(i3 | 1));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    return;
                }
                return;
            }
            list2 = list;
            boolean z = true;
            b = 0;
            z92Var.W(-26640267);
            z92Var.p(false);
            boolean z2 = (i2 & 14) == 4 || ((i2 & 8) != 0 && z92Var.h(list2));
            if ((i2 & 112) != 32) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objK = z92Var.K();
            if (z3 || objK == dx0.a) {
                objK = new gl1(list2, k82Var, (byte) 19);
                z92Var.g0(objK);
            }
            qu2.b(null, null, null, null, null, null, false, null, (k82) objK, z92Var, 0, 511);
        }
        s05 s05VarR2 = z92Var.r();
        if (s05VarR2 != null) {
            s05VarR2.d = new o82() { // from class: com.aibrowser.runtime.ej4
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b;
                    nm6 nm6Var = nm6.a;
                    int i3 = i;
                    k82 k82Var2 = k82Var;
                    List list3 = list2;
                    z92 z92Var2 = (z92) obj;
                    ((Integer) obj2).intValue();
                    switch (b3) {
                        case 0:
                            ir7.b(list3, k82Var2, z92Var2, hw2.z(i3 | 1));
                            break;
                        default:
                            ir7.b(list3, k82Var2, z92Var2, hw2.z(i3 | 1));
                            break;
                    }
                    return nm6Var;
                }
            };
        }
    }

    public static final void c(int i, z92 z92Var) {
        z92 z92Var2;
        z92Var.X(-1387641238);
        if (z92Var.N(i & 1, i != 0)) {
            Context context = (Context) z92Var.j(ie.b);
            g84 g84VarC = h84.c(z92Var);
            boolean zH = z92Var.h(g84VarC) | z92Var.h(context);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new m73(g84VarC, context, (byte) 8);
                z92Var.g0(objK);
            }
            z92Var2 = z92Var;
            y75.l((z72) objK, null, false, null, null, null, vl7.f, z92Var2, 805306368, 510);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new xv0(i);
        }
    }

    public static final void d(mj4 mj4Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(10990684);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(mj4Var) : z92Var.h(mj4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            rd3 rd3VarM = ((od3) z92Var.j(ch3.a)).m();
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && z92Var.h(mj4Var))) {
                z = true;
            }
            boolean zH = z92Var.h(rd3VarM) | z;
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new gl1(rd3VarM, mj4Var, (byte) 20);
                z92Var.g0(objK);
            }
            rl3.g(rd3VarM, mj4Var, (k82) objK, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new qb0(mj4Var, i, (byte) 2);
        }
    }

    public static final void e(z72 z72Var, final z72 z72Var2, z92 z92Var, int i) {
        int i2;
        o62 o62Var;
        ku3 ku3Var;
        boolean z;
        z92 z92Var2 = z92Var;
        z92Var2.X(-535006777);
        if ((i & 6) == 0) {
            i2 = i | (z92Var2.h(z72Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var2.h(z72Var2) ? 32 : 16;
        }
        int i3 = i2;
        if (z92Var2.N(i3 & 1, (i3 & 19) != 18)) {
            Context baseContext = (Context) z92Var2.j(ie.b);
            boolean zF = z92Var2.f(baseContext);
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (zF || objK == wz7Var) {
                while (true) {
                    if (!(baseContext instanceof o62)) {
                        if (!(baseContext instanceof ContextWrapper)) {
                            o62Var = null;
                            break;
                        } else {
                            baseContext = ((ContextWrapper) baseContext).getBaseContext();
                            baseContext.getClass();
                        }
                    } else {
                        o62Var = (o62) baseContext;
                        break;
                    }
                }
                objK = o62Var;
                z92Var2.g0(objK);
            }
            final o62 o62Var2 = (o62) objK;
            final j84 j84VarA = h84.a(z92Var2);
            Object objK2 = z92Var2.K();
            if (objK2 == wz7Var) {
                objK2 = ip2.A(Boolean.FALSE);
                z92Var2.g0(objK2);
            }
            final ku3 ku3Var2 = (ku3) objK2;
            Object objK3 = z92Var2.K();
            if (objK3 == wz7Var) {
                objK3 = ip2.A(Boolean.FALSE);
                z92Var2.g0(objK3);
            }
            final ku3 ku3Var3 = (ku3) objK3;
            final String strB = ao2.B(R.string.password_title, z92Var2);
            final String strB2 = ao2.B(R.string.password_biometric_subtitle, z92Var2);
            int i4 = Build.VERSION.SDK_INT >= 30 ? 32783 : 15;
            lq3 lq3VarW = ds3.W(qt5.c, 24.0f);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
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
            final int i5 = i4;
            y75.l(z72Var, null, false, null, null, null, vl7.c, z92Var2, (i3 & 14) | 805306368, 510);
            mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).e, z92Var2, 0, 0, 131070);
            mb6.b(ao2.B(R.string.password_locked, z92Var2), ds3.Y(iq3.k, 0.0f, 24.0f, 1), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 48, 0, 262140);
            boolean z2 = !((Boolean) ku3Var2.getValue()).booleanValue();
            boolean zF2 = z92Var2.f(strB) | z92Var2.f(strB2) | z92Var2.d(i5) | z92Var2.h(o62Var2) | z92Var2.h(j84VarA) | ((i3 & 112) == 32);
            Object objK4 = z92Var2.K();
            if (zF2 || objK4 == wz7Var) {
                z72 z72Var3 = new z72() { // from class: com.aibrowser.runtime.gj4
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        Object a65Var;
                        j84 j84Var = j84VarA;
                        z72 z72Var4 = z72Var2;
                        ku3 ku3Var4 = ku3Var2;
                        boolean zBooleanValue = ((Boolean) ku3Var4.getValue()).booleanValue();
                        nm6 nm6Var = nm6.a;
                        if (!zBooleanValue) {
                            m40 m40Var = new m40();
                            m40Var.b = strB;
                            m40Var.c = strB2;
                            m40Var.a = i5;
                            m40 m40VarD = m40Var.d();
                            o62 o62Var3 = o62Var2;
                            ku3 ku3Var5 = ku3Var3;
                            if (o62Var3 == null) {
                                ku3Var5.setValue(Boolean.TRUE);
                                return nm6Var;
                            }
                            ku3Var4.setValue(Boolean.TRUE);
                            try {
                                rm1 rm1Var = new rm1(o62Var3, (byte) 21);
                                f30 f30Var = new f30(z72Var4, ku3Var4, ku3Var5);
                                nk1 nk1Var = new nk1(ku3Var4, ku3Var5, (byte) 1);
                                j84Var.getClass();
                                j84Var.b(new wb0(rm1Var, f30Var, nk1Var, m40VarD, (byte) 13));
                                a65Var = nm6Var;
                            } catch (Throwable th) {
                                a65Var = new a65(th);
                            }
                            if (b65.a(a65Var) != null) {
                                ku3Var4.setValue(Boolean.FALSE);
                                ku3Var5.setValue(Boolean.TRUE);
                            }
                        }
                        return nm6Var;
                    }
                };
                ku3Var = ku3Var3;
                z92Var2.g0(z72Var3);
                objK4 = z72Var3;
            } else {
                ku3Var = ku3Var3;
            }
            y75.a((z72) objK4, null, z2, null, null, null, null, null, vl7.d, z92Var, 805306368, 506);
            z92Var2 = z92Var;
            if (((Boolean) ku3Var.getValue()).booleanValue()) {
                z92Var2.W(-81983922);
                mb6.b(ao2.B(R.string.password_unlock_error, z92Var2), null, ((us0) z92Var2.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262138);
                z92Var2 = z92Var;
                z = false;
            } else {
                z = 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0236: MOVE (r3v11 'z' boolean) = (r3v8 boolean) (LINE:567) in method: com.aibrowser.runtime.ir7.e(com.aibrowser.runtime.z72, com.aibrowser.runtime.z72, com.aibrowser.runtime.z92, int):void, file: classes2.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v8 boolean
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 602
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ir7.e(com.aibrowser.runtime.z72, com.aibrowser.runtime.z72, com.aibrowser.runtime.z92, int):void");
            }

            public static final void f(z72 z72Var, mj4 mj4Var, z92 z92Var, int i) {
                mj4 mj4Var2;
                int i2;
                z72Var.getClass();
                z92Var.X(434681712);
                int i3 = (z92Var.h(z72Var) ? 4 : 2) | i | 16;
                byte b = 3;
                if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
                    z92Var.S();
                    if ((i & 1) == 0 || z92Var.x()) {
                        ns6 ns6VarA = oh3.a(z92Var);
                        if (ns6VarA == null) {
                            lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        } else {
                            i2 = i3 & (-113);
                            mj4Var2 = (mj4) vp2.B(f35.a.b(mj4.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                        }
                    } else {
                        z92Var.Q();
                        i2 = i3 & (-113);
                        mj4Var2 = mj4Var;
                    }
                    z92Var.q();
                    ku3 ku3VarY = qp2.y(mj4Var2.f, z92Var);
                    d(mj4Var2, z92Var, 8);
                    boolean z = ((jj4) ku3VarY.getValue()).a;
                    wz7 wz7Var = dx0.a;
                    if (z) {
                        z92Var.W(276705474);
                        jj4 jj4Var = (jj4) ku3VarY.getValue();
                        boolean zH = z92Var.h(mj4Var2);
                        Object objK = z92Var.K();
                        if (zH || objK == wz7Var) {
                            ce3 ce3Var = new ce3(3, mj4Var2, mj4.class, "save", "save(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 2);
                            z92Var.g0(ce3Var);
                            objK = ce3Var;
                        }
                        p82 p82Var = (p82) ((zy2) objK);
                        boolean zH2 = z92Var.h(mj4Var2);
                        Object objK2 = z92Var.K();
                        if (zH2 || objK2 == wz7Var) {
                            m8 m8Var = new m8(1, mj4Var2, mj4.class, "delete", "delete(J)V", 0, (byte) 27);
                            z92Var.g0(m8Var);
                            objK2 = m8Var;
                        }
                        g(jj4Var, z72Var, p82Var, (k82) ((zy2) objK2), z92Var, 8 | ((i2 << 3) & 112));
                        z92Var.p(false);
                    } else {
                        z92Var.W(276789980);
                        boolean zH3 = z92Var.h(mj4Var2);
                        Object objK3 = z92Var.K();
                        if (zH3 || objK3 == wz7Var) {
                            lf4 lf4Var = new lf4(0, mj4Var2, mj4.class, "unlock", "unlock()V", 0, (byte) 1);
                            z92Var.g0(lf4Var);
                            objK3 = lf4Var;
                        }
                        e(z72Var, (z72) ((zy2) objK3), z92Var, i2 & 14);
                        z92Var.p(false);
                    }
                } else {
                    z92Var.Q();
                    mj4Var2 = mj4Var;
                }
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new ow3(b, i, z72Var, mj4Var2);
                }
            }

            public static final void g(jj4 jj4Var, z72 z72Var, p82 p82Var, k82 k82Var, z92 z92Var, int i) {
                int i2;
                ku3 ku3Var;
                ku3 ku3Var2;
                ku3 ku3Var3;
                k82 k82Var2 = k82Var;
                z92 z92Var2 = z92Var;
                z92Var2.X(1307761298);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? z92Var2.f(jj4Var) : z92Var2.h(jj4Var) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= z92Var2.h(z72Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= z92Var2.h(p82Var) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= z92Var2.h(k82Var2) ? 2048 : 1024;
                }
                if (z92Var2.N(i2 & 1, (i2 & 1171) != 1170)) {
                    Object objK = z92Var2.K();
                    wz7 wz7Var = dx0.a;
                    if (objK == wz7Var) {
                        objK = ip2.A("");
                        z92Var2.g0(objK);
                    }
                    ku3 ku3Var4 = (ku3) objK;
                    Object objK2 = z92Var2.K();
                    if (objK2 == wz7Var) {
                        objK2 = ip2.A("");
                        z92Var2.g0(objK2);
                    }
                    ku3 ku3Var5 = (ku3) objK2;
                    Object objK3 = z92Var2.K();
                    if (objK3 == wz7Var) {
                        objK3 = ip2.A("");
                        z92Var2.g0(objK3);
                    }
                    ku3 ku3Var6 = (ku3) objK3;
                    lq3 lq3VarW = ds3.W(qt5.c, 16.0f);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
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
                    qu2.M(tv0Var, z92Var2, gt0VarA);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var2, zl4VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var2, numValueOf);
                    qu2.F(z92Var2);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var2, lq3VarD0);
                    zy1 zy1Var = qt5.a;
                    la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var2, 0);
                    int iHashCode2 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL2 = z92Var2.l();
                    lq3 lq3VarD1 = he.d0(z92Var2, zy1Var);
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
                    y75.l(z72Var, null, false, null, null, null, vl7.e, z92Var2, ((i2 >> 3) & 14) | 805306368, 510);
                    mb6.b(ao2.B(R.string.password_title, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).f, z92Var, 0, 0, 131070);
                    z92Var2 = z92Var;
                    z92Var2.p(true);
                    String str = (String) ku3Var4.getValue();
                    String str2 = (String) ku3Var5.getValue();
                    String str3 = (String) ku3Var6.getValue();
                    Object objK4 = z92Var2.K();
                    if (objK4 == wz7Var) {
                        ku3Var = ku3Var4;
                        objK4 = new e8(ku3Var, (byte) 13);
                        z92Var2.g0(objK4);
                    } else {
                        ku3Var = ku3Var4;
                    }
                    k82 k82Var3 = (k82) objK4;
                    Object objK5 = z92Var2.K();
                    if (objK5 == wz7Var) {
                        ku3Var2 = ku3Var5;
                        objK5 = new e8(ku3Var2, (byte) 14);
                        z92Var2.g0(objK5);
                    } else {
                        ku3Var2 = ku3Var5;
                    }
                    k82 k82Var4 = (k82) objK5;
                    Object objK6 = z92Var2.K();
                    if (objK6 == wz7Var) {
                        ku3Var3 = ku3Var6;
                        objK6 = new e8(ku3Var3, (byte) 15);
                        z92Var2.g0(objK6);
                    } else {
                        ku3Var3 = ku3Var6;
                    }
                    k82 k82Var5 = (k82) objK6;
                    boolean z2 = (i2 & 896) == 256;
                    Object objK7 = z92Var2.K();
                    if (z2 || objK7 == wz7Var) {
                        objK7 = new ye(p82Var, ku3Var, ku3Var2, ku3Var3, (byte) 5);
                        z92Var2.g0(objK7);
                    }
                    a(str, str2, str3, k82Var3, k82Var4, k82Var5, (z72) objK7, z92Var2, 224256);
                    c(0, z92Var2);
                    if (jj4Var.c != null) {
                        z92Var2.W(-1762274826);
                        mb6.b(ao2.B(R.string.password_invalid, z92Var2), null, ((us0) z92Var2.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262138);
                        z92Var2 = z92Var;
                        z92Var2.p(false);
                    } else {
                        z92Var2.W(-1762167194);
                        z92Var2.p(false);
                    }
                    k82Var2 = k82Var;
                    b(jj4Var.b, k82Var2, z92Var2, (i2 >> 6) & 112);
                    z92Var2.p(true);
                } else {
                    z92Var2.Q();
                }
                s05 s05VarR = z92Var2.r();
                if (s05VarR != null) {
                    s05VarR.d = new e30(jj4Var, z72Var, p82Var, k82Var2, i, (byte) 4);
                }
            }

            public static final void h(va5 va5Var, String str) {
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0(str);
                try {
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

            public static final void i(int i, String str) {
                throw new SQLException(ps4.h(i, "Error code: ").concat(", message: ".concat(str)));
            }
        }
