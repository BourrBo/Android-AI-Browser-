package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ux2 {
    public static final nw1 a = zh8.a(lf1.A);

    public static uw2 a(mv4 mv4Var, ev3 ev3Var, ri1 ri1Var) {
        String strL0;
        ev3Var.getClass();
        ri1Var.getClass();
        pa2 pa2Var = tx2.a;
        pa2Var.getClass();
        lx2 lx2Var = (lx2) fm7.a(mv4Var, pa2Var);
        String string = (lx2Var == null || (lx2Var.l & 1) != 1) ? "<init>" : ev3Var.getString(lx2Var.m);
        if (lx2Var == null || (lx2Var.l & 2) != 2) {
            List<zw4> list = mv4Var.o;
            list.getClass();
            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
            for (zw4 zw4Var : list) {
                zw4Var.getClass();
                String strE = e(hm7.l(zw4Var, ri1Var), ev3Var);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strL0 = is0.L0(arrayList, "", "(", ")V", null, 56);
        } else {
            strL0 = ev3Var.getString(lx2Var.n);
        }
        return new uw2(string, strL0);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 java.lang.String, still in use, count: 2, list:
          (r4v2 java.lang.String) from 0x004a: IF  (r4v2 java.lang.String) == (null java.lang.String)  -> B:23:0x004c A[HIDDEN] (LINE:75)
          (r4v2 java.lang.String) from 0x004d: PHI (r4 I:??) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:22:0x004a, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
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
    public static com.aibrowser.runtime.tw2 b(com.aibrowser.runtime.gw4 r4, com.aibrowser.runtime.ev3 r5, com.aibrowser.runtime.ri1 r6, boolean r7) {
        /*
            r4.getClass()
            r5.getClass()
            r6.getClass()
            com.aibrowser.runtime.pa2 r0 = com.aibrowser.runtime.tx2.d
            r0.getClass()
            java.lang.Object r0 = com.aibrowser.runtime.fm7.a(r4, r0)
            com.aibrowser.runtime.nx2 r0 = (com.aibrowser.runtime.nx2) r0
            r1 = 0
            if (r0 != 0) goto L18
            goto L4c
        L18:
            int r2 = r0.l
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L21
            com.aibrowser.runtime.kx2 r0 = r0.m
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 != 0) goto L27
            if (r7 == 0) goto L27
            goto L4c
        L27:
            if (r0 == 0) goto L31
            int r7 = r0.l
            r7 = r7 & r3
            if (r7 != r3) goto L31
            int r7 = r0.m
            goto L33
        L31:
            int r7 = r4.p
        L33:
            if (r0 == 0) goto L42
            int r2 = r0.l
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L42
            int r4 = r0.n
            java.lang.String r4 = r5.getString(r4)
            goto L4d
        L42:
            com.aibrowser.runtime.rw4 r4 = com.aibrowser.runtime.hm7.j(r4, r6)
            java.lang.String r4 = e(r4, r5)
            if (r4 != 0) goto L4d
        L4c:
            return r1
        L4d:
            com.aibrowser.runtime.tw2 r6 = new com.aibrowser.runtime.tw2
            java.lang.String r5 = r5.getString(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ux2.b(com.aibrowser.runtime.gw4, com.aibrowser.runtime.ev3, com.aibrowser.runtime.ri1, boolean):com.aibrowser.runtime.tw2");
    }

    public static uw2 c(zv4 zv4Var, ev3 ev3Var, ri1 ri1Var) {
        String strConcat;
        zv4Var.getClass();
        ev3Var.getClass();
        ri1Var.getClass();
        pa2 pa2Var = tx2.b;
        pa2Var.getClass();
        lx2 lx2Var = (lx2) fm7.a(zv4Var, pa2Var);
        int i = (lx2Var == null || (lx2Var.l & 1) != 1) ? zv4Var.p : lx2Var.m;
        if (lx2Var == null || (lx2Var.l & 2) != 2) {
            List listX = qp2.X(hm7.g(zv4Var, ri1Var));
            List<zw4> list = zv4Var.z;
            list.getClass();
            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
            for (zw4 zw4Var : list) {
                zw4Var.getClass();
                arrayList.add(hm7.l(zw4Var, ri1Var));
            }
            ArrayList arrayListT0 = is0.T0(listX, arrayList);
            ArrayList arrayList2 = new ArrayList(js0.p0(arrayListT0, 10));
            Iterator it = arrayListT0.iterator();
            while (it.hasNext()) {
                String strE = e((rw4) it.next(), ev3Var);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(hm7.i(zv4Var, ri1Var), ev3Var);
            if (strE2 == null) {
                return null;
            }
            strConcat = is0.L0(arrayList2, "", "(", ")", null, 56).concat(strE2);
        } else {
            strConcat = ev3Var.getString(lx2Var.n);
        }
        return new uw2(ev3Var.getString(i), strConcat);
    }

    public static final boolean d(gw4 gw4Var) {
        a02 a02Var = mw2.a;
        Object objK = gw4Var.k(tx2.e);
        objK.getClass();
        return a02Var.d(((Number) objK).intValue()).booleanValue();
    }

    public static String e(rw4 rw4Var, ev3 ev3Var) {
        if (rw4Var.p()) {
            return eq0.b(ev3Var.a(rw4Var.s));
        }
        return null;
    }

    public static final gh4 f(String[] strArr, String[] strArr2) throws zp2 {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(s40.a(strArr));
        yw2 yw2VarH = h(byteArrayInputStream, strArr2);
        ix2 ix2Var = jv4.R;
        ix2Var.getClass();
        yr0 yr0Var = new yr0(byteArrayInputStream);
        d1 d1Var = (d1) ix2Var.b(yr0Var, a);
        try {
            yr0Var.a(0);
            if (d1Var.c()) {
                return new gh4(yw2VarH, (jv4) d1Var);
            }
            zp2 zp2Var = new zp2(new lu0((byte) 11).getMessage());
            zp2Var.k = d1Var;
            throw zp2Var;
        } catch (zp2 e) {
            e.k = d1Var;
            throw e;
        }
    }

    public static final gh4 g(String[] strArr, String[] strArr2) {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(s40.a(strArr));
        yw2 yw2VarH = h(byteArrayInputStream, strArr2);
        ix2 ix2Var = zv4.J;
        ix2Var.getClass();
        yr0 yr0Var = new yr0(byteArrayInputStream);
        d1 d1Var = (d1) ix2Var.b(yr0Var, a);
        try {
            yr0Var.a(0);
            if (d1Var.c()) {
                return new gh4(yw2VarH, (zv4) d1Var);
            }
            zp2 zp2Var = new zp2(new lu0((byte) 11).getMessage());
            zp2Var.k = d1Var;
            throw zp2Var;
        } catch (zp2 e) {
            e.k = d1Var;
            throw e;
        }
    }

    public static yw2 h(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        sx2 sx2Var = (sx2) sx2.r.a(byteArrayInputStream, a);
        sx2Var.getClass();
        return new yw2(sx2Var, strArr);
    }

    public static final gh4 i(String[] strArr, String[] strArr2) throws zp2 {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(s40.a(strArr));
        yw2 yw2VarH = h(byteArrayInputStream, strArr2);
        ix2 ix2Var = dw4.v;
        ix2Var.getClass();
        yr0 yr0Var = new yr0(byteArrayInputStream);
        d1 d1Var = (d1) ix2Var.b(yr0Var, a);
        try {
            yr0Var.a(0);
            if (d1Var.c()) {
                return new gh4(yw2VarH, (dw4) d1Var);
            }
            zp2 zp2Var = new zp2(new lu0((byte) 11).getMessage());
            zp2Var.k = d1Var;
            throw zp2Var;
        } catch (zp2 e) {
            e.k = d1Var;
            throw e;
        }
    }
}
