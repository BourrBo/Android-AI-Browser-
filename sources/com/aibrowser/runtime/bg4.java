package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bg4 {
    public final Object a;
    public final bh4 b;
    public final kg4 c;
    public final u95 d;
    public final int e;
    public final sj3 f;
    public final AtomicBoolean g;
    public final rd0 h;
    public final cg4 i;
    public final dt2 j;
    public final x12 k;

    public bg4(Object obj, bh4 bh4Var, kg4 kg4Var, u95 u95Var, int i, ch4 ch4Var, z72 z72Var) {
        bh4Var.getClass();
        this.a = obj;
        this.b = bh4Var;
        this.c = kg4Var;
        this.d = u95Var;
        this.e = i;
        this.f = new sj3((byte) 25);
        this.g = new AtomicBoolean(false);
        g11 g11Var = null;
        this.h = qp2.h(-2, 6, null);
        this.i = new cg4(kg4Var);
        dt2 dt2VarE = et2.e();
        this.j = dt2VarE;
        this.k = new x12(new im1((byte) 4, g11Var, (Object) this), yu7.e(new y(dt2VarE, new im1((byte) 3, g11Var, (Object) this), g11Var, (byte) 11)));
    }

    public static String h(ng3 ng3Var, Object obj, ah4 ah4Var) {
        if (ah4Var == null) {
            return "End " + ng3Var + " with loadkey " + obj + ". Load CANCELLED.";
        }
        return "End " + ng3Var + " with loadKey " + obj + ". Returned " + ah4Var;
    }

    public final Object a(x12 x12Var, ng3 ng3Var, x26 x26Var) {
        g11 g11Var = null;
        e12 e12VarE = yu7.e(new m12(x12Var, new of4(null, this, ng3Var), g11Var, (byte) 1));
        pf4 pf4Var = new pf4(ng3Var, null);
        e12VarE.getClass();
        Object objF0 = y75.p(new d45(new m12(e12VarE, pf4Var, g11Var, (byte) 0), (byte) 26), -1).f0(new c9(this, ng3Var, (byte) 5), x26Var);
        return objF0 == e31.k ? objF0 : nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(h11 h11Var) {
        sf4 sf4Var;
        bv3 bv3Var;
        cg4 cg4Var;
        if (h11Var instanceof sf4) {
            sf4Var = (sf4) h11Var;
            int i = sf4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                sf4Var.o = i - Integer.MIN_VALUE;
            } else {
                sf4Var = new sf4(this, h11Var);
            }
        } else {
            sf4Var = new sf4(this, h11Var);
        }
        Object obj = sf4Var.m;
        int i2 = sf4Var.o;
        if (i2 == 0) {
            et2.M(obj);
            cg4 cg4Var2 = this.i;
            bv3Var = cg4Var2.a;
            sf4Var.k = cg4Var2;
            sf4Var.l = bv3Var;
            sf4Var.o = 1;
            Object objA = bv3Var.a(sf4Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            cg4Var = cg4Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3Var = sf4Var.l;
            cg4Var = sf4Var.k;
            et2.M(obj);
        }
        try {
            return cg4Var.b.a((dt6) ((o) this.f.l).n);
        } finally {
            bv3Var.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0207  */
    /* JADX WARN: Code duplicated, block: B:109:0x0224  */
    /* JADX WARN: Code duplicated, block: B:116:0x022f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0233  */
    /* JADX WARN: Code duplicated, block: B:120:0x0237  */
    /* JADX WARN: Code duplicated, block: B:125:0x024e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa A[PHI: r3
  0x00fa: PHI (r3v9 com.aibrowser.runtime.yu3) = (r3v6 com.aibrowser.runtime.yu3), (r3v15 com.aibrowser.runtime.yu3) binds: [B:44:0x00f6, B:34:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130 A[PHI: r1
  0x0130: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v1 java.lang.Object) binds: [B:52:0x012c, B:32:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165 A[Catch: all -> 0x016b, TRY_ENTER, TryCatch #5 {all -> 0x016b, blocks: (B:60:0x014b, B:63:0x0165, B:66:0x016d, B:68:0x0174), top: B:138:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0174 A[Catch: all -> 0x016b, TRY_LEAVE, TryCatch #5 {all -> 0x016b, blocks: (B:60:0x014b, B:63:0x0165, B:66:0x016d, B:68:0x0174), top: B:138:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x017e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01de  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e6  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01bc, code lost:
    
        if (r0.i(r2, r1) == r13) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.aibrowser.runtime.bg4] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r3v32, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(com.aibrowser.runtime.h11 r17) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.bg4.c(com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:108:0x040b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0412  */
    /* JADX WARN: Code duplicated, block: B:112:0x0415  */
    /* JADX WARN: Code duplicated, block: B:113:0x041b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0421  */
    /* JADX WARN: Code duplicated, block: B:118:0x0431  */
    /* JADX WARN: Code duplicated, block: B:121:0x0450  */
    /* JADX WARN: Code duplicated, block: B:131:0x0482  */
    /* JADX WARN: Code duplicated, block: B:133:0x0486  */
    /* JADX WARN: Code duplicated, block: B:136:0x0497 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:152:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:156:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:160:0x051e A[Catch: all -> 0x052d, TryCatch #7 {all -> 0x052d, blocks: (B:157:0x04f2, B:158:0x0502, B:160:0x051e, B:162:0x0526, B:164:0x052a, B:168:0x0533, B:167:0x0531, B:169:0x0536), top: B:244:0x04f2 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x052a A[Catch: all -> 0x052d, TryCatch #7 {all -> 0x052d, blocks: (B:157:0x04f2, B:158:0x0502, B:160:0x051e, B:162:0x0526, B:164:0x052a, B:168:0x0533, B:167:0x0531, B:169:0x0536), top: B:244:0x04f2 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0531 A[Catch: all -> 0x052d, TryCatch #7 {all -> 0x052d, blocks: (B:157:0x04f2, B:158:0x0502, B:160:0x051e, B:162:0x0526, B:164:0x052a, B:168:0x0533, B:167:0x0531, B:169:0x0536), top: B:244:0x04f2 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0560  */
    /* JADX WARN: Code duplicated, block: B:175:0x056f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0578  */
    /* JADX WARN: Code duplicated, block: B:179:0x057c  */
    /* JADX WARN: Code duplicated, block: B:190:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:192:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:194:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:200:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:204:0x061c  */
    /* JADX WARN: Code duplicated, block: B:210:0x062e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0632  */
    /* JADX WARN: Code duplicated, block: B:214:0x0636  */
    /* JADX WARN: Code duplicated, block: B:219:0x064f  */
    /* JADX WARN: Code duplicated, block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:96:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:98:0x03b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.aibrowser.runtime.bg4] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v54, types: [com.aibrowser.runtime.bg4] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r12v10, types: [com.aibrowser.runtime.bg4] */
    /* JADX WARN: Type inference failed for: r12v14, types: [com.aibrowser.runtime.bg4] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.aibrowser.runtime.bg4] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r13v11, types: [com.aibrowser.runtime.oz5] */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.aibrowser.runtime.ft6] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.aibrowser.runtime.ng3, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.aibrowser.runtime.ng3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v56, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r1v66, types: [com.aibrowser.runtime.eg4] */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r1v75, types: [com.aibrowser.runtime.ng3, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.aibrowser.runtime.ng3] */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v88 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79, types: [com.aibrowser.runtime.ng3] */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82, types: [com.aibrowser.runtime.ng3, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94, types: [com.aibrowser.runtime.ng3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aibrowser.runtime.ft6] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19, types: [com.aibrowser.runtime.ng3] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v27, types: [com.aibrowser.runtime.eg4] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v42, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r8v19 */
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
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(com.aibrowser.runtime.ng3 r24, com.aibrowser.runtime.ta2 r25, com.aibrowser.runtime.g11 r26) {
        /*
            Method dump skipped, instruction units count: 1672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.bg4.d(com.aibrowser.runtime.ng3, com.aibrowser.runtime.ta2, com.aibrowser.runtime.g11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ng3 ng3Var, h11 h11Var) {
        vf4 vf4Var;
        cg4 cg4Var;
        bv3 bv3Var;
        if (h11Var instanceof vf4) {
            vf4Var = (vf4) h11Var;
            int i = vf4Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                vf4Var.p = i - Integer.MIN_VALUE;
            } else {
                vf4Var = new vf4(this, h11Var);
            }
        } else {
            vf4Var = new vf4(this, h11Var);
        }
        Object obj = vf4Var.n;
        int i2 = vf4Var.p;
        if (i2 == 0) {
            et2.M(obj);
            if (ng3Var == ng3.k) {
                lw.n("Called for REFRESH but this should only be called for either APPEND or PREPEND loads. This error indicates a bug in the Paging library. Please file a bug report in Buganizer.");
                return null;
            }
            cg4Var = this.i;
            bv3Var = cg4Var.a;
            vf4Var.k = ng3Var;
            vf4Var.l = cg4Var;
            vf4Var.m = bv3Var;
            vf4Var.p = 1;
            Object objA = bv3Var.a(vf4Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3 bv3Var2 = vf4Var.m;
            cg4Var = vf4Var.l;
            ng3 ng3Var2 = vf4Var.k;
            et2.M(obj);
            bv3Var = bv3Var2;
            ng3Var = ng3Var2;
        }
        try {
            eg4 eg4Var = cg4Var.b;
            int i3 = eg4Var.e;
            ArrayList arrayList = eg4Var.c;
            int i4 = -i3;
            int size = (arrayList.size() - eg4Var.e) - 1;
            this.f.r(ng3Var, ng3Var == ng3.m ? new dt6(size, ((zg4) is0.N0(arrayList)).k.size() - 1, eg4Var.c() - 1, 0, i4, size) : new dt6(i4, 0, 0, eg4Var.c() - 1, i4, size));
            return nm6.a;
        } finally {
            bv3Var.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(zg4 zg4Var, h11 h11Var) {
        wf4 wf4Var;
        zg4 zg4Var2;
        cg4 cg4Var;
        bv3 bv3Var;
        Object obj;
        if (h11Var instanceof wf4) {
            wf4Var = (wf4) h11Var;
            int i = wf4Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                wf4Var.p = i - Integer.MIN_VALUE;
            } else {
                wf4Var = new wf4(this, h11Var);
            }
        } else {
            wf4Var = new wf4(this, h11Var);
        }
        Object obj2 = wf4Var.n;
        int i2 = wf4Var.p;
        if (i2 == 0) {
            et2.M(obj2);
            cg4 cg4Var2 = this.i;
            bv3 bv3Var2 = cg4Var2.a;
            wf4Var.k = zg4Var;
            wf4Var.l = cg4Var2;
            wf4Var.m = bv3Var2;
            wf4Var.p = 1;
            Object objA = bv3Var2.a(wf4Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            zg4Var2 = zg4Var;
            cg4Var = cg4Var2;
            bv3Var = bv3Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3Var = wf4Var.m;
            cg4Var = wf4Var.l;
            zg4Var2 = wf4Var.k;
            et2.M(obj2);
        }
        try {
            eg4 eg4Var = cg4Var.b;
            zg4Var2.getClass();
            int iHashCode = zg4Var2.hashCode();
            LinkedHashMap linkedHashMap = eg4Var.d;
            if (linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                obj = linkedHashMap.get(Integer.valueOf(iHashCode));
            } else {
                lw.v("Load key not found for Page ", zg4Var2, ". This likely indicates an error in the library. Please file a bug in the Buganizer.");
                obj = null;
            }
            return obj;
        } finally {
            bv3Var.b(null);
        }
    }

    public final wg4 g(ng3 ng3Var, Object obj) {
        int i = ng3Var == ng3.k ? this.e : this.c.a;
        ng3Var.getClass();
        int iOrdinal = ng3Var.ordinal();
        if (iOrdinal == 0) {
            return new vg4(i, obj);
        }
        if (iOrdinal == 1) {
            if (obj != null) {
                return new ug4(i, obj);
            }
            lw.n("key cannot be null for prepend");
            return null;
        }
        if (iOrdinal != 2) {
            bv1.p();
            return null;
        }
        if (obj != null) {
            return new tg4(i, obj);
        }
        lw.n("key cannot be null for append");
        return null;
    }

    public final Object i(eg4 eg4Var, ng3 ng3Var, int i, int i2) {
        eg4Var.getClass();
        int iOrdinal = ng3Var.ordinal();
        if (iOrdinal == 0) {
            lw.n("Cannot get loadId for loadType: REFRESH");
            return null;
        }
        if (iOrdinal != 1 && iOrdinal != 2) {
            bv1.p();
            return null;
        }
        if (i != 0 || (eg4Var.k.u(ng3Var) instanceof jg3) || i2 >= this.c.b) {
            return null;
        }
        ArrayList arrayList = eg4Var.c;
        return ng3Var == ng3.l ? ((zg4) is0.D0(arrayList)).l : ((zg4) is0.N0(arrayList)).m;
    }

    public final Object j(ng3 ng3Var, ft6 ft6Var, zf4 zf4Var) throws Exception {
        int i = nf4.a[ng3Var.ordinal()];
        nm6 nm6Var = nm6.a;
        if (i == 1) {
            Object objC = c(zf4Var);
            return objC == e31.k ? objC : nm6Var;
        }
        if (ft6Var != null) {
            this.f.r(ng3Var, ft6Var);
            return nm6Var;
        }
        lw.r("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        return null;
    }

    public final Object k(eg4 eg4Var, ng3 ng3Var, jg3 jg3Var, h11 h11Var) {
        oz5 oz5Var = eg4Var.k;
        if (!oz5Var.u(ng3Var).equals(jg3Var)) {
            oz5Var.K(ng3Var, jg3Var);
            Object objI = this.h.i(h11Var, new bf4(oz5Var.M(), null));
            if (objI == e31.k) {
                return objI;
            }
        }
        return nm6.a;
    }

    public final Object l(eg4 eg4Var, ng3 ng3Var, h11 h11Var) {
        oz5 oz5Var = eg4Var.k;
        mo0 mo0VarU = oz5Var.u(ng3Var);
        kg3 kg3Var = kg3.b;
        if (!mo0VarU.equals(kg3Var)) {
            oz5Var.K(ng3Var, kg3Var);
            Object objI = this.h.i(h11Var, new bf4(oz5Var.M(), null));
            if (objI == e31.k) {
                return objI;
            }
        }
        return nm6.a;
    }

    public final void m(d31 d31Var) {
        g11 g11Var = null;
        qp2.U(d31Var, null, null, new ag4(this, g11Var, (byte) 0), 3);
        qp2.U(d31Var, null, null, new ag4(this, g11Var, (byte) 1), 3);
    }
}
