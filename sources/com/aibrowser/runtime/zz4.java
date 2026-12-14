package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zz4 {
    public static final /* synthetic */ int f = 0;
    public final wz4 a;
    public final e11 b = qp2.j(t60.L(vp2.b(), new a05(es3.m)));
    public final yh c;
    public final gv0 d;
    public volatile /* synthetic */ int e;

    static {
        AtomicIntegerFieldUpdater.newUpdater(zz4.class, "e");
    }

    public zz4(wz4 wz4Var) {
        this.a = wz4Var;
        ti tiVar = new ti();
        tiVar.b = new WeakReference(this);
        tiVar.c = new ri(tiVar, this);
        tiVar.d = new si(tiVar);
        yh yhVar = new yh(this);
        this.c = yhVar;
        rr rrVar = new rr(wz4Var.f);
        ArrayList arrayList = (ArrayList) rrVar.n;
        ArrayList arrayList2 = (ArrayList) rrVar.p;
        wi2 wi2Var = wz4Var.b;
        Object obj = wi2Var.n.a.get(an7.a);
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            ((ArrayList) rrVar.o).add(new nq4((byte) 12));
            arrayList2.add(new nq4((byte) 13));
        }
        byte b = 0;
        uj ujVar = new uj(b);
        g35 g35Var = f35.a;
        rrVar.a(ujVar, g35Var.b(Uri.class));
        byte b2 = 3;
        rrVar.a(new uj(b2), g35Var.b(Integer.class));
        arrayList.add(new gh4(new zh((byte) 0), g35Var.b(vn6.class)));
        rrVar.c(new qx(b), g35Var.b(vn6.class));
        byte b3 = 4;
        rrVar.c(new qx(b3), g35Var.b(vn6.class));
        rrVar.c(new qx((byte) 9), g35Var.b(vn6.class));
        rrVar.c(new qx((byte) 6), g35Var.b(Drawable.class));
        k3 k3Var = ti2.a;
        Object obj2 = wi2Var.n.a.get(ti2.a);
        int iIntValue = ((Number) (obj2 == null ? 4 : obj2)).intValue();
        int i = bn5.a;
        an5 an5Var = new an5(iIntValue);
        Object obj3 = wi2Var.n.a.get(ti2.c);
        boolean zBooleanValue = ((Boolean) (obj3 == null ? Boolean.TRUE : obj3)).booleanValue();
        byte b4 = 1;
        Object obj4 = ew1.a;
        if (zBooleanValue) {
            Object obj5 = wi2Var.n.a.get(ti2.b);
            if (((ew1) (obj5 == null ? obj4 : obj5)).equals(obj4)) {
                arrayList2.add(new fv0(new hz5(an5Var), b4));
            }
        }
        Object obj6 = wi2Var.n.a.get(ti2.b);
        arrayList2.add(new fv0(new v40(an5Var, (ew1) (obj6 != null ? obj6 : obj4)), b4));
        rrVar.a(new uj(b4), g35Var.b(File.class));
        rrVar.c(new qx((byte) 8), g35Var.b(vn6.class));
        rrVar.c(new qx(b2), g35Var.b(ByteBuffer.class));
        rrVar.a(new uj(b3), g35Var.b(String.class));
        byte b5 = 2;
        rrVar.a(new uj(b5), g35Var.b(pj4.class));
        arrayList.add(new gh4(new zh((byte) 1), g35Var.b(vn6.class)));
        arrayList.add(new gh4(new zh((byte) 2), g35Var.b(vn6.class)));
        rrVar.c(new qx((byte) 7), g35Var.b(vn6.class));
        rrVar.c(new qx(b5), g35Var.b(byte[].class));
        rrVar.c(new qx((byte) 5), g35Var.b(vn6.class));
        rrVar.c(new qx(b4), g35Var.b(Bitmap.class));
        ((ArrayList) rrVar.l).add(new us1(this, tiVar, yhVar));
        this.d = rrVar.d();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x017a  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b1 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0212, B:137:0x0218, B:138:0x0221, B:140:0x0225, B:143:0x0231, B:144:0x0236, B:28:0x006a, B:119:0x01aa, B:121:0x01b1, B:123:0x01bb, B:124:0x01c5, B:125:0x01c8), top: B:170:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01bb A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0212, B:137:0x0218, B:138:0x0221, B:140:0x0225, B:143:0x0231, B:144:0x0236, B:28:0x006a, B:119:0x01aa, B:121:0x01b1, B:123:0x01bb, B:124:0x01c5, B:125:0x01c8), top: B:170:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:134:0x020e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0218 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0212, B:137:0x0218, B:138:0x0221, B:140:0x0225, B:143:0x0231, B:144:0x0236, B:28:0x006a, B:119:0x01aa, B:121:0x01b1, B:123:0x01bb, B:124:0x01c5, B:125:0x01c8), top: B:170:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0221 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0212, B:137:0x0218, B:138:0x0221, B:140:0x0225, B:143:0x0231, B:144:0x0236, B:28:0x006a, B:119:0x01aa, B:121:0x01b1, B:123:0x01bb, B:124:0x01c5, B:125:0x01c8), top: B:170:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0225 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0212, B:137:0x0218, B:138:0x0221, B:140:0x0225, B:143:0x0231, B:144:0x0236, B:28:0x006a, B:119:0x01aa, B:121:0x01b1, B:123:0x01bb, B:124:0x01c5, B:125:0x01c8), top: B:170:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0231 A[Catch: all -> 0x003f, TRY_ENTER, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0212, B:137:0x0218, B:138:0x0221, B:140:0x0225, B:143:0x0231, B:144:0x0236, B:28:0x006a, B:119:0x01aa, B:121:0x01b1, B:123:0x01bb, B:124:0x01c5, B:125:0x01c8), top: B:170:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:153:0x024b A[Catch: all -> 0x0258, TRY_LEAVE, TryCatch #2 {all -> 0x0258, blocks: (B:151:0x0247, B:153:0x024b, B:158:0x025a, B:159:0x0260), top: B:165:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x025a A[Catch: all -> 0x0258, TRY_ENTER, TryCatch #2 {all -> 0x0258, blocks: (B:151:0x0247, B:153:0x024b, B:158:0x025a, B:159:0x0260), top: B:165:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a1, code lost:
    
        if (r1.c(r9) == r14) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.aibrowser.runtime.zz4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.aibrowser.runtime.yi2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.aibrowser.runtime.pc2] */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.aibrowser.runtime.pc2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [com.aibrowser.runtime.yi2] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [com.aibrowser.runtime.pc2] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.aibrowser.runtime.pc2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.aibrowser.runtime.yi2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.aibrowser.runtime.pc2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [com.aibrowser.runtime.yi2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.aibrowser.runtime.yi2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.aibrowser.runtime.yi2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aibrowser.runtime.yi2] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aibrowser.runtime.z45] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r6v13, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.aibrowser.runtime.yi2 r18, int r19, com.aibrowser.runtime.h11 r20) {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.zz4.a(com.aibrowser.runtime.yi2, int, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public final Object b(yi2 yi2Var, h11 h11Var) {
        return ((yi2Var.c instanceof bb2) || (yi2Var.o instanceof k05) || ((rd3) ji8.a(yi2Var, bj2.e)) != null) ? qp2.E(new y(this, yi2Var, null, (byte) 27), h11Var) : a(yi2Var, 1, h11Var);
    }

    public final e05 c() {
        return (e05) this.a.d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final void d(qu1 qu1Var, g56 g56Var, pc2 pc2Var) {
        yi2 yi2Var = qu1Var.b;
        ni2 ni2Var = qu1Var.a;
        if (g56Var instanceof tg6) {
            og6 og6VarA = ((jg6) ji8.a(yi2Var, bj2.a)).a((tg6) g56Var, qu1Var);
            if (og6VarA instanceof h04) {
                g56Var.onError(ni2Var);
            } else {
                pc2Var.getClass();
                og6VarA.a();
            }
        } else if (g56Var != null) {
            g56Var.onError(ni2Var);
        }
        pc2Var.getClass();
        yi2Var.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final void e(t16 t16Var, g56 g56Var, pc2 pc2Var) {
        yi2 yi2Var = t16Var.b;
        ni2 ni2Var = t16Var.a;
        if (g56Var instanceof tg6) {
            og6 og6VarA = ((jg6) ji8.a(yi2Var, bj2.a)).a((tg6) g56Var, t16Var);
            if (og6VarA instanceof h04) {
                g56Var.onSuccess(ni2Var);
            } else {
                pc2Var.getClass();
                og6VarA.a();
            }
        } else if (g56Var != null) {
            g56Var.onSuccess(ni2Var);
        }
        pc2Var.getClass();
        yi2Var.getClass();
    }
}
