package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z20 {
    public static final long a = he.c(40.0f, 40.0f);

    public static final void a(final yt0 yt0Var, final lq3 lq3Var, final boolean z, final o oVar, final jc6 jc6Var, final x03 x03Var, final jt jtVar, final d96 d96Var, final ed0 ed0Var, final cs0 cs0Var, final le5 le5Var, final boolean z2, z92 z92Var, final int i) {
        z92 z92Var2;
        cs0 cs0Var2;
        x03 x03Var2;
        final bg6 bg6Var;
        Object ra6Var;
        z92 z92Var3;
        char c;
        rb6 rb6Var;
        d31 d31Var;
        fo4 fo4Var;
        final fr0 fr0Var;
        p53 p53Var;
        ve6 ve6Var;
        final ra6 ra6Var2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        c74 c74Var;
        int i2;
        final boolean z7 = z;
        z92Var.X(965149429);
        int i3 = i | (z92Var.f(yt0Var) ? 4 : 2) | (z92Var.f(lq3Var) ? 32 : 16) | (z92Var.g(z7) ? 256 : 128) | (z92Var.g(false) ? 2048 : 1024) | (z92Var.f(oVar) ? 16384 : 8192) | (z92Var.f(jc6Var) ? 131072 : 65536) | (z92Var.f(x03Var) ? 1048576 : 524288) | (z92Var.f(jtVar) ? 8388608 : 4194304) | (z92Var.h(null) ? 536870912 : 268435456);
        int i4 = 0 | (z92Var.f(null) ? (char) 4 : (char) 2) | (z92Var.f(ed0Var) ? ' ' : (char) 16) | (z92Var.f(cs0Var) ? (char) 256 : (char) 128) | 3072 | (z92Var.f(null) ? (char) 16384 : (char) 8192) | (z92Var.f(le5Var) ? (char) 0 : (char) 0);
        if (z92Var.N(i3 & 1, ((306783379 & i3) == 306783378 && (599187 & i4) == 599186) ? false : true)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            final wc1 wc1Var = (wc1) z92Var.j(ay0.h);
            p53 p53Var2 = (p53) z92Var.j(ay0.n);
            boolean zO = qp2.o(d96Var, qe0.u);
            z92Var.W(-2038132442);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            gt3 gt3Var = (gt3) objK;
            z92Var.p(false);
            c74 c74Var2 = c74.k;
            c74 c74Var3 = zO ? c74.l : c74Var2;
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = y75.h(2, kd0.m);
                z92Var.g0(objK2);
            }
            hu3 hu3Var = (hu3) objK2;
            boolean z8 = ((i3 & 14) == 4) | ((i4 & 896) == 256);
            Object objK3 = z92Var.K();
            if (z8 || objK3 == wz7Var) {
                if (cs0Var == null) {
                    cs0Var2 = zO ? fs5.a : null;
                } else {
                    cs0Var2 = cs0Var;
                }
                objK3 = new bg6(yt0Var, oVar, cs0Var2);
                z92Var.g0(objK3);
            }
            bg6 bg6Var2 = (bg6) objK3;
            boolean zF = z92Var.f(bg6Var2);
            Object objK4 = z92Var.K();
            if (zF || objK4 == wz7Var) {
                objK4 = new rb6();
                z92Var.g0(objK4);
            }
            rb6 rb6Var2 = (rb6) objK4;
            x03 x03VarX = oVar != null ? oVar.x() : null;
            if (x03VarX == null || x03VarX.b() || x03VarX.equals(x03Var)) {
                x03Var2 = x03Var;
            } else if (x03Var.b()) {
                x03Var2 = x03VarX;
            } else {
                int i5 = x03Var.a;
                w03 w03Var = i5 == -1 ? null : new w03(i5);
                int i6 = w03Var != null ? w03Var.a : x03VarX.a;
                Boolean bool = x03Var.b;
                if (bool == null) {
                    bool = x03VarX.b;
                }
                Boolean bool2 = bool;
                int i7 = x03Var.c;
                y03 y03Var = new y03(i7);
                if (i7 == 0) {
                    y03Var = null;
                }
                int i8 = y03Var != null ? y03Var.a : x03VarX.c;
                int i9 = x03Var.d;
                lj2 lj2Var = i9 == -1 ? null : new lj2(i9);
                int i10 = lj2Var != null ? lj2Var.a : x03VarX.d;
                Boolean bool3 = x03Var.e;
                if (bool3 == null) {
                    bool3 = x03VarX.e;
                }
                Boolean bool4 = bool3;
                qh3 qh3Var = x03Var.f;
                if (qh3Var == null) {
                    qh3Var = x03VarX.f;
                }
                x03Var2 = new x03(i6, bool2, i8, i10, bool4, qh3Var);
            }
            Object objK5 = z92Var.K();
            if (objK5 == wz7Var) {
                objK5 = rl3.A(z92Var);
                z92Var.g0(objK5);
            }
            d31 d31Var2 = (d31) objK5;
            z92Var.W(-2036249936);
            qh3 qh3VarW = jc6Var.a.k;
            if (qh3VarW == null) {
                qh3 qh3Var2 = qh3.m;
                qh3VarW = vn4.a.w();
            }
            fo4 fo4VarB = ho4.b(ok5.k, qh3VarW, z92Var, 6);
            z92Var.p(false);
            Object objK6 = z92Var.K();
            if (objK6 == wz7Var) {
                objK6 = new ve6();
                z92Var.g0(objK6);
            }
            ve6 ve6Var2 = (ve6) objK6;
            fr0 fr0Var2 = (fr0) z92Var.j(ay0.f);
            boolean zF2 = z92Var.f(bg6Var2);
            Object objK7 = z92Var.K();
            if (zF2 || objK7 == wz7Var) {
                bg6Var = bg6Var2;
                z92Var3 = z92Var;
                c = 16384;
                ra6Var = new ra6(bg6Var, rb6Var2, wc1Var, z, z2, ve6Var2, d31Var2, fo4VarB, fr0Var2);
                rb6Var = rb6Var2;
                d31Var = d31Var2;
                fo4Var = fo4VarB;
                fr0Var = fr0Var2;
                p53Var = p53Var2;
                ve6Var = ve6Var2;
                z92Var3.g0(ra6Var);
            } else {
                fr0Var = fr0Var2;
                rb6Var = rb6Var2;
                p53Var = p53Var2;
                c = 16384;
                ve6Var = ve6Var2;
                ra6Var = objK7;
                z92Var3 = z92Var;
                bg6Var = bg6Var2;
                d31Var = d31Var2;
                fo4Var = fo4VarB;
            }
            ra6 ra6Var3 = (ra6) ra6Var;
            final wd2 wd2Var = (wd2) z92Var3.j(ay0.l);
            lc6 lc6Var = (lc6) z92Var3.j(ay0.r);
            boolean zF3 = z92Var3.f(d31Var) | z92Var3.f(lc6Var);
            Object objK8 = z92Var3.K();
            if (zF3 || objK8 == wz7Var) {
                objK8 = new w20(lc6Var, d31Var);
                z92Var3.g0(objK8);
            }
            final w20 w20Var = (w20) objK8;
            boolean zF4 = ((57344 & i3) == c) | z92Var3.f(bg6Var) | z92Var3.h(ra6Var3) | z92Var3.h(wd2Var) | z92Var3.h(fr0Var) | z92Var3.f(w20Var) | z92Var3.f(wc1Var) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objK9 = z92Var3.K();
            if (zF4 || objK9 == wz7Var) {
                ra6Var2 = ra6Var3;
                objK9 = new z72(oVar, ra6Var2, wd2Var, fr0Var, w20Var, wc1Var, z, z2) { // from class: com.aibrowser.runtime.s20
                    public final /* synthetic */ o l;
                    public final /* synthetic */ ra6 m;
                    public final /* synthetic */ wd2 n;
                    public final /* synthetic */ fr0 o;
                    public final /* synthetic */ wc1 p;
                    public final /* synthetic */ boolean q;
                    public final /* synthetic */ boolean r;

                    {
                        this.p = wc1Var;
                        this.q = z;
                        this.r = z2;
                    }

                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        c76 c76Var;
                        vx5 vx5Var;
                        this.k.b = this.l;
                        ra6 ra6Var4 = this.m;
                        boolean z9 = this.q;
                        if (!z9 && (c76Var = ra6Var4.e.a) != null && (vx5Var = c76Var.E) != null) {
                            vx5Var.a(null);
                            c76Var.E = null;
                        }
                        ra6Var4.k = this.n;
                        ra6Var4.h = this.o;
                        ra6Var4.c = this.p;
                        ra6Var4.j = z9;
                        ra6Var4.d = this.r;
                        return nm6.a;
                    }
                };
                z3 = z;
                z92Var3.g0(objK9);
            } else {
                z3 = z;
                ra6Var2 = ra6Var3;
            }
            rl3.n((z72) objK9, z92Var3);
            boolean zH = z92Var3.h(ra6Var2);
            Object objK10 = z92Var3.K();
            if (zH || objK10 == wz7Var) {
                z4 = false;
                objK10 = new t20(ra6Var2, (byte) 0);
                z92Var3.g0(objK10);
            } else {
                z4 = false;
            }
            rl3.f(ra6Var2, (k82) objK10, z92Var3);
            boolean z9 = (z2 || (i2 = x03Var.c) == 7 || i2 == 8) ? z4 : true;
            ga6 ga6VarL = ra6Var2.l();
            boolean zG = z92Var3.g(z9) | z92Var3.h(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x038e: ARITH (r5v31 'zG' boolean) = (wrap boolean:0x0386: INVOKE (r0v9 'z92Var3' com.aibrowser.runtime.z92), (r8v13 'z9' boolean) VIRTUAL call: com.aibrowser.runtime.z92.g(boolean):boolean A[MD:(boolean):boolean (m), WRAPPED] (LINE:101)) | (wrap boolean:0x038a: INVOKE (r0v9 'z92Var3' com.aibrowser.runtime.z92), (r16v12 java.lang.Object) VIRTUAL call: com.aibrowser.runtime.z92.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DECLARE_VAR] (LINE:101) in method: com.aibrowser.runtime.z20.a(com.aibrowser.runtime.yt0, com.aibrowser.runtime.lq3, boolean, com.aibrowser.runtime.o, com.aibrowser.runtime.jc6, com.aibrowser.runtime.x03, com.aibrowser.runtime.jt, com.aibrowser.runtime.d96, com.aibrowser.runtime.ed0, com.aibrowser.runtime.cs0, com.aibrowser.runtime.le5, boolean, com.aibrowser.runtime.z92, int):void, file: classes.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v12 java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1205
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.z20.a(com.aibrowser.runtime.yt0, com.aibrowser.runtime.lq3, boolean, com.aibrowser.runtime.o, com.aibrowser.runtime.jc6, com.aibrowser.runtime.x03, com.aibrowser.runtime.jt, com.aibrowser.runtime.d96, com.aibrowser.runtime.ed0, com.aibrowser.runtime.cs0, com.aibrowser.runtime.le5, boolean, com.aibrowser.runtime.z92, int):void");
        }

        public static final void b(final bb6 bb6Var, final k82 k82Var, final lq3 lq3Var, final boolean z, final jc6 jc6Var, final x03 x03Var, final v03 v03Var, final boolean z2, final int i, final int i2, final st6 st6Var, k82 k82Var2, final gt3 gt3Var, final lw5 lw5Var, final mv0 mv0Var, z92 z92Var, final int i3) {
            final k82 k82Var3;
            k82 k82Var4;
            z92Var.X(-971111025);
            int i4 = i;
            int i5 = i3 | (z92Var.f(bb6Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.f(lq3Var) ? 256 : 128) | (z92Var.g(z) ? 2048 : 1024) | (z92Var.g(false) ? 16384 : 8192) | (z92Var.f(jc6Var) ? 131072 : 65536) | (z92Var.f(x03Var) ? 1048576 : 524288) | (z92Var.f(v03Var) ? 8388608 : 4194304) | (z92Var.g(z2) ? 67108864 : 33554432) | (z92Var.d(i4) ? 536870912 : 268435456);
            int i6 = 196608 | (z92Var.d(i2) ? 4 : 2) | (z92Var.f(st6Var) ? 32 : 16) | 384 | (z92Var.f(gt3Var) ? 2048 : 1024) | (z92Var.f(lw5Var) ? 16384 : 8192);
            if (z92Var.N(i5 & 1, ((i5 & 306783379) == 306783378 && (74899 & i6) == 74898) ? false : true)) {
                z92Var.S();
                int i7 = i3 & 1;
                wz7 wz7Var = dx0.a;
                if (i7 == 0 || z92Var.x()) {
                    Object objK = z92Var.K();
                    if (objK == wz7Var) {
                        objK = new o20((byte) 0);
                        z92Var.g0(objK);
                    }
                    k82Var4 = (k82) objK;
                } else {
                    z92Var.Q();
                    k82Var4 = k82Var2;
                }
                z92Var.q();
                rj2 rj2VarC = x03Var.c(z2);
                boolean z3 = !z2;
                int i8 = z2 ? 1 : i2;
                if (z2) {
                    i4 = 1;
                }
                boolean z4 = ((i5 & 14) == 4) | ((i5 & 112) == 32);
                Object objK2 = z92Var.K();
                if (z4 || objK2 == wz7Var) {
                    objK2 = new v(bb6Var, k82Var, (byte) 12);
                    z92Var.g0(objK2);
                }
                int i9 = i6 << 9;
                pj6.I(bb6Var, (k82) objK2, lq3Var, jc6Var, st6Var, k82Var4, gt3Var, lw5Var, z3, i4, i8, rj2VarC, v03Var, z, mv0Var, z92Var, (i5 & 910) | ((i5 >> 6) & 7168) | (i9 & 57344) | 196608 | (i9 & 3670016) | (i9 & 29360128), (i5 & 7168) | ((i5 >> 15) & 896) | (i5 & 57344) | 196608);
                k82Var3 = k82Var4;
            } else {
                z92Var.Q();
                k82Var3 = k82Var2;
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82(k82Var, lq3Var, z, jc6Var, x03Var, v03Var, z2, i, i2, st6Var, k82Var3, gt3Var, lw5Var, mv0Var, i3) { // from class: com.aibrowser.runtime.p20
                    public final /* synthetic */ k82 l;
                    public final /* synthetic */ lq3 m;
                    public final /* synthetic */ boolean n;
                    public final /* synthetic */ jc6 o;
                    public final /* synthetic */ x03 p;
                    public final /* synthetic */ v03 q;
                    public final /* synthetic */ boolean r;
                    public final /* synthetic */ int s;
                    public final /* synthetic */ boolean t;
                    public final /* synthetic */ st6 u;
                    public final /* synthetic */ k82 v;
                    public final /* synthetic */ gt3 w;
                    public final /* synthetic */ lw5 x;
                    public final /* synthetic */ mv0 y;

                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = hw2.z(1);
                        bb6 bb6Var2 = this.k;
                        k82 k82Var5 = this.l;
                        lq3 lq3Var2 = this.m;
                        boolean z5 = this.n;
                        jc6 jc6Var2 = this.o;
                        x03 x03Var2 = this.p;
                        v03 v03Var2 = this.q;
                        boolean z6 = this.r;
                        int i10 = this.s;
                        boolean z7 = this.t;
                        st6 st6Var2 = this.u;
                        k82 k82Var6 = this.v;
                        gt3 gt3Var2 = this.w;
                        lw5 lw5Var2 = this.x;
                        mv0 mv0Var2 = this.y;
                        z20.b(bb6Var2, k82Var5, lq3Var2, z5, jc6Var2, x03Var2, v03Var2, z6, i10, z7 ? 1 : 0, st6Var2, k82Var6, gt3Var2, lw5Var2, mv0Var2, (z92) obj, iZ);
                        return nm6.a;
                    }
                };
            }
        }

        public static final void c(final String str, final k82 k82Var, final lq3 lq3Var, final boolean z, final jc6 jc6Var, final x03 x03Var, final v03 v03Var, final boolean z2, final int i, final int i2, final st6 st6Var, k82 k82Var2, final gt3 gt3Var, final lw5 lw5Var, final mv0 mv0Var, z92 z92Var, final int i3) {
            final k82 k82Var3;
            k82 k82Var4;
            z92Var.X(2026950908);
            int i4 = i3 | (z92Var.f(str) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.f(lq3Var) ? 256 : 128) | (z92Var.g(z) ? 2048 : 1024) | (z92Var.g(false) ? 16384 : 8192) | (z92Var.f(jc6Var) ? 131072 : 65536) | (z92Var.f(x03Var) ? 1048576 : 524288) | (z92Var.f(v03Var) ? 8388608 : 4194304) | (z92Var.g(z2) ? 67108864 : 33554432) | (z92Var.d(i) ? 536870912 : 268435456);
            int i5 = 196608 | (z92Var.d(i2) ? 4 : 2) | (z92Var.f(st6Var) ? 32 : 16) | 384 | (z92Var.f(gt3Var) ? 2048 : 1024) | (z92Var.f(lw5Var) ? 16384 : 8192);
            if (z92Var.N(i4 & 1, ((i4 & 306783379) == 306783378 && (74899 & i5) == 74898) ? false : true)) {
                z92Var.S();
                int i6 = i3 & 1;
                Object obj = dx0.a;
                if (i6 == 0 || z92Var.x()) {
                    Object objK = z92Var.K();
                    if (objK == obj) {
                        objK = new t4((byte) 9);
                        z92Var.g0(objK);
                    }
                    k82Var4 = (k82) objK;
                } else {
                    z92Var.Q();
                    k82Var4 = k82Var2;
                }
                z92Var.q();
                Object objK2 = z92Var.K();
                if (objK2 == obj) {
                    objK2 = ip2.A(new bb6(6, 0L, str));
                    z92Var.g0(objK2);
                }
                ku3 ku3Var = (ku3) objK2;
                bb6 bb6Var = (bb6) ku3Var.getValue();
                bb6 bb6Var2 = new bb6(new an(str), bb6Var.b, bb6Var.c);
                boolean zF = z92Var.f(bb6Var2);
                Object objK3 = z92Var.K();
                if (zF || objK3 == obj) {
                    objK3 = new bl(bb6Var2, ku3Var, (byte) 2);
                    z92Var.g0(objK3);
                }
                rl3.n((z72) objK3, z92Var);
                boolean z3 = (i4 & 14) == 4;
                Object objK4 = z92Var.K();
                if (z3 || objK4 == obj) {
                    objK4 = ip2.A(str);
                    z92Var.g0(objK4);
                }
                Object obj2 = (ku3) objK4;
                rj2 rj2VarC = x03Var.c(z2);
                boolean z4 = !z2;
                int i7 = z2 ? 1 : i2;
                int i8 = z2 ? 1 : i;
                boolean zF2 = z92Var.f(obj2) | ((i4 & 112) == 32);
                Object objK5 = z92Var.K();
                if (zF2 || objK5 == obj) {
                    objK5 = new q20(k82Var, ku3Var, obj2, (byte) 0);
                    z92Var.g0(objK5);
                }
                int i9 = i5 << 9;
                k82 k82Var5 = k82Var4;
                pj6.I(bb6Var2, (k82) objK5, lq3Var, jc6Var, st6Var, k82Var5, gt3Var, lw5Var, z4, i8, i7, rj2VarC, v03Var, z, mv0Var, z92Var, (i4 & 896) | ((i4 >> 6) & 7168) | (i9 & 57344) | 196608 | (3670016 & i9) | (i9 & 29360128), (i4 & 57344) | ((i4 >> 15) & 896) | (i4 & 7168) | 196608);
                k82Var3 = k82Var5;
            } else {
                z92Var.Q();
                k82Var3 = k82Var2;
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82(str, k82Var, lq3Var, z, jc6Var, x03Var, v03Var, z2, i, i2, st6Var, k82Var3, gt3Var, lw5Var, mv0Var, i3) { // from class: com.aibrowser.runtime.r20
                    public final /* synthetic */ String k;
                    public final /* synthetic */ k82 l;
                    public final /* synthetic */ lq3 m;
                    public final /* synthetic */ boolean n;
                    public final /* synthetic */ jc6 o;
                    public final /* synthetic */ x03 p;
                    public final /* synthetic */ v03 q;
                    public final /* synthetic */ boolean r;
                    public final /* synthetic */ int s;
                    public final /* synthetic */ byte t;
                    public final /* synthetic */ st6 u;
                    public final /* synthetic */ k82 v;
                    public final /* synthetic */ gt3 w;
                    public final /* synthetic */ lw5 x;
                    public final /* synthetic */ mv0 y;

                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int iZ = hw2.z(1);
                        z20.c(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, (z92) obj3, iZ);
                        return nm6.a;
                    }
                };
            }
        }

        public static final void d(ra6 ra6Var, z92 z92Var, int i) {
            z92 z92Var2;
            z92Var.X(1991581797);
            int i2 = (z92Var.h(ra6Var) ? 4 : 2) | i;
            if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
                boolean zF = z92Var.f(ra6Var);
                Object objK = z92Var.K();
                wz7 wz7Var = dx0.a;
                if (zF || objK == wz7Var) {
                    objK = zv5.b(new m20(ra6Var, (byte) 2));
                    z92Var.g0(objK);
                }
                if (((Boolean) ((uy5) objK).getValue()).booleanValue()) {
                    z92Var.W(535437134);
                    boolean zH = z92Var.h(ra6Var);
                    Object objK2 = z92Var.K();
                    if (zH || objK2 == wz7Var) {
                        objK2 = new x20(ra6Var, (byte) 0);
                        z92Var.g0(objK2);
                    }
                    l34 l34Var = (l34) objK2;
                    boolean zH2 = z92Var.h(ra6Var);
                    Object objK3 = z92Var.K();
                    if (zH2 || objK3 == wz7Var) {
                        objK3 = new y20(ra6Var, (byte) 0);
                        z92Var.g0(objK3);
                    }
                    z92Var2 = z92Var;
                    ve.a(l34Var, z26.a(iq3.k, ra6Var, (PointerInputEventHandler) objK3), a, z92Var2, 384, 0);
                    z92Var2.p(false);
                } else {
                    z92Var2 = z92Var;
                    z92Var2.W(535820573);
                    z92Var2.p(false);
                }
            } else {
                z92Var2 = z92Var;
                z92Var2.Q();
            }
            s05 s05VarR = z92Var2.r();
            if (s05VarR != null) {
                s05VarR.d = new n20(ra6Var, i, (byte) 1);
            }
        }

        public static final void e(ra6 ra6Var, z92 z92Var, int i) {
            wz7 wz7Var;
            iq3 iq3Var;
            z92Var.X(2025287684);
            int i2 = (z92Var.h(ra6Var) ? 4 : 2) | i;
            if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
                boolean zF = z92Var.f(ra6Var);
                Object objK = z92Var.K();
                wz7 wz7Var2 = dx0.a;
                if (zF || objK == wz7Var2) {
                    objK = zv5.b(new m20(ra6Var, (byte) 0));
                    z92Var.g0(objK);
                }
                j86 j86Var = (j86) ((uy5) objK).getValue();
                boolean zD = j86Var.d();
                iq3 iq3Var2 = iq3.k;
                if (zD) {
                    z92Var.W(-354609545);
                    boolean zH = z92Var.h(ra6Var);
                    Object objK2 = z92Var.K();
                    if (zH || objK2 == wz7Var2) {
                        objK2 = new x20(ra6Var, (byte) 1);
                        z92Var.g0(objK2);
                    }
                    l34 l34Var = (l34) objK2;
                    i55 i55VarA = j86Var.a();
                    boolean zB = j86Var.b();
                    boolean zH2 = z92Var.h(ra6Var);
                    Object objK3 = z92Var.K();
                    if (zH2 || objK3 == wz7Var2) {
                        objK3 = new y20(ra6Var, (byte) 1);
                        z92Var.g0(objK3);
                    }
                    iq3Var = iq3Var2;
                    wz7Var = wz7Var2;
                    f78.b(l34Var, true, i55VarA, zB, a, j86Var.c(), z26.a(iq3Var2, ra6Var, (PointerInputEventHandler) objK3), z92Var, 24624, 0);
                    z92Var.p(false);
                } else {
                    wz7Var = wz7Var2;
                    iq3Var = iq3Var2;
                    z92Var.W(-353981826);
                    z92Var.p(false);
                }
                boolean zF2 = z92Var.f(ra6Var);
                Object objK4 = z92Var.K();
                if (zF2 || objK4 == wz7Var) {
                    objK4 = zv5.b(new m20(ra6Var, (byte) 1));
                    z92Var.g0(objK4);
                }
                j86 j86Var2 = (j86) ((uy5) objK4).getValue();
                if (j86Var2.d()) {
                    z92Var.W(-353488678);
                    boolean zH3 = z92Var.h(ra6Var);
                    Object objK5 = z92Var.K();
                    if (zH3 || objK5 == wz7Var) {
                        objK5 = new x20(ra6Var, (byte) 2);
                        z92Var.g0(objK5);
                    }
                    l34 l34Var2 = (l34) objK5;
                    i55 i55VarA2 = j86Var2.a();
                    boolean zB2 = j86Var2.b();
                    boolean zH4 = z92Var.h(ra6Var);
                    Object objK6 = z92Var.K();
                    if (zH4 || objK6 == wz7Var) {
                        objK6 = new y20(ra6Var, (byte) 2);
                        z92Var.g0(objK6);
                    }
                    f78.b(l34Var2, false, i55VarA2, zB2, a, j86Var2.c(), z26.a(iq3Var, ra6Var, (PointerInputEventHandler) objK6), z92Var, 24624, 0);
                    z92Var.p(false);
                } else {
                    z92Var.W(-352863842);
                    z92Var.p(false);
                }
            } else {
                z92Var.Q();
            }
            s05 s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new n20(ra6Var, i, (byte) 0);
            }
        }
    }
