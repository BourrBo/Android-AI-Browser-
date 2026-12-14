package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class eb3 implements ba3 {
    public final /* synthetic */ nb3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ se4 c;
    public final /* synthetic */ z72 d;
    public final /* synthetic */ qw e;
    public final /* synthetic */ ow f;
    public final /* synthetic */ d31 g;
    public final /* synthetic */ wz7 h;
    public final /* synthetic */ ab i;
    public final /* synthetic */ w30 j;

    public eb3(nb3 nb3Var, boolean z, se4 se4Var, vz2 vz2Var, qw qwVar, ow owVar, d31 d31Var, rc2 rc2Var, wz7 wz7Var, ab abVar, w30 w30Var) {
        this.a = nb3Var;
        this.b = z;
        this.c = se4Var;
        this.d = vz2Var;
        this.e = qwVar;
        this.f = owVar;
        this.g = d31Var;
        this.h = wz7Var;
        this.i = abVar;
        this.j = w30Var;
    }

    /* JADX WARN: Code duplicated, block: B:303:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:317:0x0723  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.ba3
    public final bm3 a(ca3 ca3Var, long j) {
        float fB;
        nb3 nb3Var;
        int i;
        long j2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f;
        int i9;
        float f2;
        float f3;
        ArrayList arrayList;
        int i10;
        int i11;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i12;
        int i13;
        int i14;
        int i15;
        Integer numValueOf;
        fb3 fb3Var;
        f16 f16Var;
        int i16;
        boolean z;
        boolean zA = eo2.a(0L, 0L);
        f16 f16Var2 = ca3Var.l;
        nb3 nb3Var2 = this.a;
        nb3Var2.t.getValue();
        int i17 = 1;
        boolean z2 = nb3Var2.b || f16Var2.i0();
        c74 c74Var = c74.l;
        c74 c74Var2 = c74.k;
        boolean z3 = this.b;
        ds3.E(j, z3 ? c74Var2 : c74Var);
        se4 se4Var = this.c;
        int iB0 = z3 ? f16Var2.B0(se4Var.d(f16Var2.getLayoutDirection())) : f16Var2.B0(ds3.D(se4Var, f16Var2.getLayoutDirection()));
        int iB1 = z3 ? f16Var2.B0(se4Var.b(f16Var2.getLayoutDirection())) : f16Var2.B0(ds3.C(se4Var, f16Var2.getLayoutDirection()));
        int iB2 = f16Var2.B0(se4Var.c());
        int iB3 = f16Var2.B0(se4Var.a()) + iB2;
        int i18 = iB0 + iB1;
        int i19 = z3 ? iB3 : i18;
        int i20 = z3 ? iB2 : !z3 ? iB0 : iB1;
        int i21 = i19 - i20;
        long jI = uz0.i(j, -i18, -iB3);
        ab3 ab3Var = (ab3) this.d.a();
        h83 h83Var = ab3Var.c;
        int iH = tz0.h(jI);
        int iG = tz0.g(jI);
        h83Var.a.h(iH);
        h83Var.b.h(iG);
        Integer numValueOf2 = null;
        ow owVar = this.f;
        qw qwVar = this.e;
        if (z3) {
            if (qwVar == null) {
                ul2.b("null verticalArrangement when isVertical == true");
                lw.m();
                return null;
            }
            fB = qwVar.b();
        } else {
            if (owVar == null) {
                ul2.b("null horizontalAlignment when isVertical == false");
                lw.m();
                return null;
            }
            fB = owVar.b();
        }
        int iB4 = f16Var2.B0(fB);
        int iA = ab3Var.a();
        long j3 = (((long) iB0) << 32) | (((long) iB2) & 4294967295L);
        int iG2 = z3 ? tz0.g(j) - iB3 : tz0.h(j) - i18;
        int i22 = i20;
        db3 db3Var = new db3(jI, this.b, ab3Var, ca3Var, iA, iB4, this.i, this.j, i22, i21, j3, this.a);
        ab3 ab3Var2 = db3Var.b;
        ht3 ht3Var = ab3Var2.d;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            int iH2 = nb3Var2.h();
            wo0 wo0Var = nb3Var2.e;
            int iH3 = vp2.h(iH2, ab3Var, wo0Var.d);
            if (iH2 != iH3) {
                ((ei4) wo0Var.b).h(iH3);
                ((ea3) wo0Var.e).a(iH2);
            }
            int i23 = nb3Var2.i();
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            dt3 dt3VarK = ao2.k(ab3Var, nb3Var2.s, nb3Var2.p);
            float fFloatValue = (f16Var2.i0() || !z2) ? nb3Var2.h : ((Number) ((om) nb3Var2.x.l).l.getValue()).floatValue();
            v93 v93Var = nb3Var2.o;
            boolean zI0 = f16Var2.i0();
            ku3 ku3Var = nb3Var2.w;
            boolean z4 = nb3Var2.i;
            if (i22 < 0) {
                ul2.a("invalid beforeContentPadding");
            }
            if (i21 < 0) {
                ul2.a("invalid afterContentPadding");
            }
            mq1 mq1Var = mq1.k;
            boolean z5 = this.b;
            d31 d31Var = this.g;
            lq1 lq1Var = lq1.k;
            if (iA <= 0) {
                int iJ = tz0.j(jI);
                int i24 = tz0.i(jI);
                v93Var.c(iJ, i24, new ArrayList(), ht3Var, db3Var, z5, zI0, 1, z2, 0, 0);
                if (zI0) {
                    z = false;
                } else {
                    v93Var.b();
                    if (zA) {
                        z = false;
                    } else {
                        z = false;
                        iJ = uz0.g(jI, 0);
                        i24 = uz0.f(jI, 0);
                    }
                }
                f16Var = f16Var2;
                nb3Var = nb3Var2;
                fb3Var = new fb3(null, 0, false, 0.0f, f16Var2.Z(uz0.g(j, iJ + i18), uz0.f(j, i24 + iB3), mq1Var, new hn2((byte) 10)), 0.0f, false, d31Var, ca3Var, db3Var.d, 0, lq1Var, -i22, iG2 + i21, 0, z5 ? c74Var2 : c74Var, i21, iB4);
            } else {
                nb3Var = nb3Var2;
                int i25 = i23;
                db3 db3Var2 = db3Var;
                if (iH3 >= iA) {
                    iH3 = iA - 1;
                    i25 = 0;
                }
                int iRound = Math.round(fFloatValue);
                int i26 = i25 - iRound;
                if (iH3 != 0 || i26 >= 0) {
                    i = i26;
                } else {
                    iRound += i26;
                    i = 0;
                }
                uw uwVar = new uw();
                int i27 = -i22;
                int i28 = i27 + (iB4 < 0 ? iB4 : 0);
                float f4 = fFloatValue;
                int iK = i + i28;
                int i29 = iH3;
                mq1 mq1Var2 = mq1Var;
                int iMax = 0;
                while (true) {
                    j2 = db3Var2.d;
                    if (iK >= 0 || i29 <= 0) {
                        break;
                    }
                    mq1 mq1Var3 = mq1Var2;
                    int i30 = i29 - 1;
                    gb3 gb3VarW = db3Var2.w(j2, i30);
                    uwVar.add(0, gb3VarW);
                    iMax = Math.max(iMax, gb3VarW.r);
                    iK += gb3VarW.k();
                    i29 = i30;
                    mq1Var2 = mq1Var3;
                }
                mq1 mq1Var4 = mq1Var2;
                if (iK < i28) {
                    iRound -= i28 - iK;
                    iK = i28;
                }
                int i31 = iRound;
                int i32 = iK - i28;
                int i33 = iG2 + i21;
                int i34 = i33 >= 0 ? i33 : 0;
                int i35 = iMax;
                int iK2 = -i32;
                int iK3 = i32;
                int i36 = i29;
                int i37 = 0;
                boolean z6 = false;
                while (i37 < uwVar.m) {
                    if (iK2 >= i34) {
                        uwVar.b(i37);
                        z6 = true;
                    } else {
                        i36++;
                        int iK4 = ((gb3) uwVar.get(i37)).k() + iK2;
                        i37++;
                        iK2 = iK4;
                    }
                }
                int iMax2 = i35;
                boolean z7 = z6;
                int i38 = i36;
                while (i38 < iA && (iK2 < i34 || iK2 <= 0 || uwVar.isEmpty())) {
                    int i39 = i34;
                    gb3 gb3VarW2 = db3Var2.w(j2, i38);
                    iK2 = gb3VarW2.k() + iK2;
                    if (iK2 <= i28) {
                        i16 = i28;
                        if (i38 != iA - 1) {
                            iK3 -= gb3VarW2.k();
                            i29 = i38 + 1;
                            z7 = true;
                        }
                        i38++;
                        i34 = i39;
                        i28 = i16;
                    } else {
                        i16 = i28;
                    }
                    int iMax3 = Math.max(iMax2, gb3VarW2.r);
                    uwVar.addLast(gb3VarW2);
                    iMax2 = iMax3;
                    i38++;
                    i34 = i39;
                    i28 = i16;
                }
                if (iK2 < iG2) {
                    int i40 = iG2 - iK2;
                    int i41 = iK2 + i40;
                    int iK5 = iK3 - i40;
                    while (iK5 < i22 && i29 > 0) {
                        int i42 = i40;
                        int i43 = i29 - 1;
                        int i44 = i41;
                        gb3 gb3VarW3 = db3Var2.w(j2, i43);
                        i29 = i43;
                        uwVar.add(0, gb3VarW3);
                        iMax2 = Math.max(iMax2, gb3VarW3.r);
                        iK5 += gb3VarW3.k();
                        i40 = i42;
                        i41 = i44;
                    }
                    int i45 = i40;
                    int i46 = i41;
                    i2 = i31;
                    int i47 = i2 + i45;
                    if (iK5 < 0) {
                        int i48 = i47 + iK5;
                        i3 = i46 + iK5;
                        i4 = iMax2;
                        i5 = i29;
                        i7 = i48;
                        i6 = 0;
                    } else {
                        i4 = iMax2;
                        i6 = iK5;
                        i5 = i29;
                        i3 = i46;
                        i7 = i47;
                    }
                } else {
                    i2 = i31;
                    i3 = iK2;
                    i4 = iMax2;
                    i5 = i29;
                    i6 = iK3;
                    i7 = i2;
                }
                if (Integer.signum(Math.round(f4)) != Integer.signum(i7) || Math.abs(Math.round(f4)) < Math.abs(i7)) {
                    i8 = i7;
                    f = f4;
                } else {
                    i8 = i7;
                    f = i8;
                }
                float f5 = f4 - f;
                float f6 = 0.0f;
                if (zI0 && i8 > i2 && f5 <= 0.0f) {
                    f6 = (i8 - i2) + f5;
                }
                float f7 = f6;
                if (i6 < 0) {
                    ul2.a("negative currentFirstItemScrollOffset");
                }
                int i49 = -i6;
                gb3 gb3Var = (gb3) uwVar.first();
                if (i22 > 0 || iB4 < 0) {
                    i9 = i49;
                    int iA2 = uwVar.a();
                    f2 = f7;
                    int i50 = 0;
                    while (i50 < iA2) {
                        int i51 = iA2;
                        int iK6 = ((gb3) uwVar.get(i50)).k();
                        if (i6 == 0 || iK6 > i6 || i50 == uwVar.a() - 1) {
                            break;
                        }
                        i6 -= iK6;
                        i50++;
                        gb3Var = (gb3) uwVar.get(i50);
                        iA2 = i51;
                    }
                } else {
                    i9 = i49;
                    f2 = f7;
                }
                gb3 gb3Var2 = gb3Var;
                int i52 = i6;
                int iMax4 = Math.max(0, i5);
                int i53 = i5 - 1;
                if (iMax4 <= i53) {
                    arrayList = null;
                    while (true) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        f3 = f;
                        arrayList.add(db3Var2.w(j2, i53));
                        if (i53 == iMax4) {
                            break;
                        }
                        i53--;
                        f = f3;
                    }
                } else {
                    f3 = f;
                    arrayList = null;
                }
                int[] iArr = dt3VarK.a;
                int i54 = dt3VarK.b - 1;
                ArrayList arrayList5 = arrayList;
                while (-1 < i54) {
                    int i55 = iArr[i54];
                    if (i55 < iMax4) {
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        ArrayList arrayList6 = arrayList5;
                        arrayList6.add(db3Var2.w(j2, i55));
                        arrayList5 = arrayList6;
                    }
                    i54--;
                    iArr = iArr;
                }
                List list = arrayList5 == null ? lq1Var : arrayList5;
                int iMax5 = i4;
                int i56 = 0;
                for (int size = list.size(); i56 < size; size = size) {
                    iMax5 = Math.max(iMax5, ((gb3) list.get(i56)).r);
                    i56++;
                }
                int iMin = Math.min(((gb3) is0.N0(uwVar)).a, iA - 1);
                int i57 = ((gb3) is0.N0(uwVar)).a + 1;
                if (i57 <= iMin) {
                    ArrayList arrayList7 = null;
                    while (true) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        i10 = iMax5;
                        i11 = i38;
                        arrayList2 = arrayList7;
                        arrayList2.add(db3Var2.w(j2, i57));
                        if (i57 == iMin) {
                            break;
                        }
                        i57++;
                        arrayList7 = arrayList2;
                        iMax5 = i10;
                        i38 = i11;
                    }
                } else {
                    i10 = iMax5;
                    i11 = i38;
                    arrayList2 = null;
                }
                if (arrayList2 != null && ((gb3) is0.N0(arrayList2)).a > iMin) {
                    iMin = ((gb3) is0.N0(arrayList2)).a;
                }
                int[] iArr2 = dt3VarK.a;
                int i58 = dt3VarK.b;
                List arrayList8 = arrayList2;
                int i59 = 0;
                while (i59 < i58) {
                    int i60 = i58;
                    int i61 = iArr2[i59];
                    if (i61 > iMin) {
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList();
                        }
                        arrayList8.add(db3Var2.w(j2, i61));
                    }
                    i59++;
                    i58 = i60;
                }
                if (arrayList8 == null) {
                    arrayList8 = lq1Var;
                }
                int size2 = arrayList8.size();
                int iMax6 = i10;
                for (int i62 = 0; i62 < size2; i62++) {
                    iMax6 = Math.max(iMax6, ((gb3) arrayList8.get(i62)).r);
                }
                boolean z8 = qp2.o(gb3Var2, uwVar.first()) && list.isEmpty() && arrayList8.isEmpty();
                int iG3 = uz0.g(jI, z5 ? iMax6 : i3);
                if (z5) {
                    iMax6 = i3;
                }
                int iF = uz0.f(jI, iMax6);
                long j4 = jI;
                int i63 = z5 ? iF : iG3;
                boolean z9 = i3 < Math.min(i63, iG2);
                if (z9 && i9 != 0) {
                    ul2.c("non-zero itemsScrollOffset");
                }
                gb3 gb3Var3 = gb3Var2;
                ArrayList arrayList9 = new ArrayList(arrayList8.size() + list.size() + uwVar.a());
                if (z9) {
                    if (!list.isEmpty() || !arrayList8.isEmpty()) {
                        ul2.a("no extra items");
                    }
                    int iA3 = uwVar.a();
                    int[] iArr3 = new int[iA3];
                    for (int i64 = 0; i64 < iA3; i64++) {
                        iArr3[i64] = ((gb3) uwVar.get(i64)).m;
                    }
                    int[] iArr4 = new int[iA3];
                    if (z5) {
                        if (qwVar == null) {
                            ul2.b("null verticalArrangement when isVertical == true");
                            lw.m();
                            return null;
                        }
                        qwVar.g(i63, ca3Var, iArr3, iArr4);
                    } else {
                        if (owVar == null) {
                            ul2.b("null horizontalArrangement when isVertical == false");
                            lw.m();
                            return null;
                        }
                        owVar.c0(ca3Var, i63, iArr3, p53.k, iArr4);
                    }
                    yn2 yn2VarL0 = ix.L0(iArr4);
                    int i65 = yn2VarL0.k;
                    int i66 = yn2VarL0.l;
                    int i67 = yn2VarL0.m;
                    if ((i67 > 0 && i65 <= i66) || (i67 < 0 && i66 <= i65)) {
                        while (true) {
                            int i68 = iArr4[i65];
                            gb3 gb3Var4 = (gb3) uwVar.get(i65);
                            gb3Var4.m(i68, iG3, iF);
                            arrayList9.add(gb3Var4);
                            if (i65 == i66) {
                                break;
                            }
                            i65 += i67;
                        }
                    }
                    arrayList3 = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x060a: MOVE (r1v66 'arrayList3' java.util.ArrayList) = (r2v28 java.util.ArrayList) in method: com.aibrowser.runtime.eb3.a(com.aibrowser.runtime.ca3, long):com.aibrowser.runtime.bm3, file: classes.dex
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
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v28 java.util.ArrayList
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 2020
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.eb3.a(com.aibrowser.runtime.ca3, long):com.aibrowser.runtime.bm3");
                }
            }
