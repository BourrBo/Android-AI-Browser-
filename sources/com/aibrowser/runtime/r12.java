package com.aibrowser.runtime;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r12 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r12(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                r12 r12Var = new r12((byte) 0, g11Var, (ba1) obj2);
                r12Var.m = obj;
                return r12Var;
            case 1:
                r12 r12Var2 = new r12((byte) 1, g11Var, (tb3) obj2);
                r12Var2.m = obj;
                return r12Var2;
            case 2:
                return new r12((lc3) this.m, (j7) obj2, g11Var, (byte) 2);
            case 3:
                r12 r12Var3 = new r12((byte) 3, g11Var, (qy3) obj2);
                r12Var3.m = obj;
                return r12Var3;
            case 4:
                return new r12((d04) this.m, (o82) obj2, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                r12 r12Var4 = new r12((byte) 5, g11Var, (rd0) obj2);
                r12Var4.m = obj;
                return r12Var4;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new r12((z24) this.m, (String) obj2, g11Var, (byte) 6);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                r12 r12Var5 = new r12((byte) 7, g11Var, (mf4) obj2);
                r12Var5.m = obj;
                return r12Var5;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new r12((bg4) this.m, (yr5) obj2, g11Var, (byte) 8);
            case lo8.a /* 9 */:
                return new r12((bg4) this.m, (rd0) obj2, g11Var, (byte) 9);
            case lo8.b /* 10 */:
                return new r12((o82) this.m, (zi4) obj2, g11Var, (byte) 10);
            case 11:
                return new r12((nb3) this.m, (il4) obj2, g11Var, (byte) 11);
            case lo8.c /* 12 */:
                return new r12((TextClassifier) this.m, (o82) obj2, g11Var, (byte) 12);
            case 13:
                return new r12((ql1) this.m, (af5) obj2, g11Var, (byte) 13);
            case 14:
                r12 r12Var6 = new r12((byte) 14, g11Var, (bj5) obj2);
                r12Var6.m = obj;
                return r12Var6;
            case xb8.e /* 15 */:
                return new r12((bj5) this.m, (vf5) obj2, g11Var, (byte) 15);
            case 16:
                return new r12((bj5) this.m, (dj5) obj2, g11Var, (byte) 16);
            case 17:
                return new r12((bj5) this.m, (kg5) obj2, g11Var, (byte) 17);
            case 18:
                return new r12((fr0) this.m, (an) obj2, g11Var, (byte) 18);
            case 19:
                return new r12((t70) this.m, (m15) obj2, g11Var, (byte) 19);
            case 20:
                return new r12((o82) this.m, (up5) obj2, g11Var, (byte) 20);
            case 21:
                r12 r12Var7 = new r12((byte) 21, g11Var, (up5) obj2);
                r12Var7.m = obj;
                return r12Var7;
            case 22:
                return new r12((rd0) this.m, (o82) obj2, g11Var, (byte) 22);
            case 23:
                r12 r12Var8 = new r12((byte) 23, g11Var, (o82) obj2);
                r12Var8.m = obj;
                return r12Var8;
            case 24:
                return new r12((ti) this.m, (nm) obj2, g11Var, (byte) 24);
            case 25:
                r12 r12Var9 = new r12((byte) 25, g11Var, (d86) obj2);
                r12Var9.m = obj;
                return r12Var9;
            case 26:
                r12 r12Var10 = new r12((byte) 26, g11Var, (g96) obj2);
                r12Var10.m = obj;
                return r12Var10;
            case 27:
                r12 r12Var11 = new r12((byte) 27, g11Var, (yh6) obj2);
                r12Var11.m = obj;
                return r12Var11;
            case 28:
                return new r12((yh6) this.m, (z72) obj2, g11Var, (byte) 28);
            default:
                r12 r12Var12 = new r12((byte) 29, g11Var, (f12) obj2);
                r12Var12.m = obj;
                return r12Var12;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((r12) create((du4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((r12) create((lg4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case 3:
                return ((r12) create((uy3) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((r12) create((yr5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 11:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.c /* 12 */:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 13:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 14:
                return ((r12) create((String) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case xb8.e /* 15 */:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 16:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 17:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 18:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 19:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 20:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 21:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 22:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 23:
                return ((r12) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 24:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 25:
                ((r12) create((lh) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case 26:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 27:
                return ((r12) create((vi4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 28:
                return ((r12) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((r12) create(obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x032b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.aibrowser.runtime.bt2] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.aibrowser.runtime.bt2] */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v6 java.lang.Object, still in use, count: 2, list:
          (r4v6 java.lang.Object) from 0x0326: PHI (r4 I:??) = (r4v3 java.lang.Object), (r4v6 java.lang.Object) binds: [B:182:0x0325, B:366:0x0326] A[DONT_GENERATE, DONT_INLINE]
          (r4v6 java.lang.Object) from 0x031a: CHECK_CAST (com.aibrowser.runtime.xf5) (r4v6 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.r12.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r12(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
    }
}
