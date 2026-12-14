package com.aibrowser.runtime;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wv {
    public static final p64 d = p64.a("BMC");
    public static final p64 e = p64.a("EMC");
    public static final float[] f = {0.6f, 0.75686276f, 0.84313726f};
    public final de4 a;
    public aa4 b;
    public String c;

    public wv(de4 de4Var) throws IOException {
        wc4 wc4VarF;
        this.a = de4Var;
        v84 v84Var = de4Var.k;
        if (v84Var.h() != null) {
            wc4 wc4VarH = v84Var.h();
            Iterator it = de4Var.f().iterator();
            while (it.hasNext()) {
                l94 l94VarI = ((i94) it.next()).i();
                if (l94VarI != null && (wc4VarF = l94VarI.f()) != null) {
                    vh0 vh0Var = wc4VarF.k;
                    ci0 ci0Var = ci0.M1;
                    vh0 vh0VarI0 = vh0Var.i0(ci0Var);
                    vh0 vh0VarI1 = wc4VarH.k.i0(ci0Var);
                    for (ci0 ci0Var2 : wc4VarF.i(ci0Var)) {
                        try {
                            if (wc4VarH.g(ci0Var2) == null) {
                                Log.d("PdfBox-Android", "Adding font resource " + ci0Var2 + " from widget to AcroForm");
                                vh0VarI1.z0(ci0Var2, vh0VarI0.s0(ci0Var2));
                            }
                        } catch (IOException unused) {
                            Log.w("PdfBox-Android", "Unable to match field level font with AcroForm font");
                        }
                    }
                }
            }
        }
        try {
            th0 th0VarD = de4Var.d(ci0.T0);
            this.b = new aa4(th0VarD instanceof li0 ? (li0) th0VarD : null, v84Var.h());
        } catch (IOException e2) {
            StringBuilder sb = new StringBuilder("Could not process default appearance string '");
            th0 th0VarD2 = de4Var.d(ci0.T0);
            sb.append(th0VarD2 instanceof li0 ? ((li0) th0VarD2).f0() : null);
            sb.append("' for field '");
            sb.append(de4Var.c());
            sb.append("'");
            throw new IOException(sb.toString(), e2);
        }
    }

    public static vc4 a(vc4 vc4Var, float f2) {
        float fE = vc4Var.e() + f2;
        float f3 = vc4Var.f() + f2;
        float f4 = f2 * 2.0f;
        return new vc4(fE, f3, vc4Var.i() - f4, vc4Var.d() - f4);
    }

    public static vc4 b(i94 i94Var, l94 l94Var) {
        vc4 vc4VarD = l94Var.d();
        if (vc4VarD != null) {
            return vc4VarD;
        }
        vc4 vc4VarK = i94Var.k();
        vc4VarK.getClass();
        vc4 vc4Var = new vc4();
        vc4Var.n(vc4VarK.i());
        vc4Var.o(vc4VarK.d());
        return vc4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static float c(ya4 ya4Var, int i) {
        Path pathH = null;
        if (ya4Var instanceof zd4) {
            zd4 zd4Var = (zd4) ya4Var;
            v84 v84VarM = zd4Var.M(i);
            if (v84VarM != null) {
                y60 y60VarE = zd4Var.e();
                vc4 vc4VarK = v84VarM.k();
                if (vc4VarK != null) {
                    vc4VarK.k(Math.max(y60VarE.a, vc4VarK.e()));
                    vc4VarK.l(Math.max(y60VarE.b, vc4VarK.f()));
                    vc4VarK.n(Math.min(y60VarE.c, vc4VarK.g()));
                    vc4VarK.o(Math.min(y60VarE.d, vc4VarK.h()));
                    pathH = vc4VarK.p();
                }
            }
        } else if (ya4Var instanceof ee4) {
            pathH = ((ee4) ya4Var).g(i);
        } else if (ya4Var instanceof dd4) {
            dd4 dd4Var = (dd4) ya4Var;
            pathH = dd4Var.H(dd4Var.t.f(i));
        } else {
            Log.w("PdfBox-Android", "Unknown font class: " + ya4Var.getClass());
        }
        if (pathH == null) {
            return -1.0f;
        }
        RectF rectF = new RectF();
        pathH.computeBounds(rectF, true);
        return rectF.height();
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0365  */
    /* JADX WARN: Code duplicated, block: B:168:0x036e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0376  */
    /* JADX WARN: Code duplicated, block: B:174:0x0388  */
    /* JADX WARN: Code duplicated, block: B:175:0x038c  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:180:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:185:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:188:0x03de  */
    /* JADX WARN: Code duplicated, block: B:194:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:196:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:198:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:203:0x042c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0430  */
    /* JADX WARN: Code duplicated, block: B:207:0x0443 A[LOOP:19: B:206:0x0441->B:207:0x0443, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:209:0x0453  */
    /* JADX WARN: Code duplicated, block: B:212:0x045c  */
    /* JADX WARN: Code duplicated, block: B:214:0x0466  */
    /* JADX WARN: Code duplicated, block: B:215:0x046b  */
    /* JADX WARN: Code duplicated, block: B:221:0x0477  */
    /* JADX WARN: Code duplicated, block: B:224:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:227:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:231:0x04da  */
    /* JADX WARN: Code duplicated, block: B:234:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:236:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:241:0x0525 A[LOOP:1: B:239:0x051d->B:241:0x0525, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:244:0x0538  */
    /* JADX WARN: Code duplicated, block: B:247:0x0542 A[LOOP:2: B:245:0x053c->B:247:0x0542, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:251:0x0554 A[LOOP:3: B:249:0x0551->B:251:0x0554, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0567  */
    /* JADX WARN: Code duplicated, block: B:256:0x0579 A[LOOP:18: B:254:0x0573->B:256:0x0579, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x0594  */
    /* JADX WARN: Code duplicated, block: B:261:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:264:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:267:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:270:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:271:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:274:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:275:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:278:0x0615  */
    /* JADX WARN: Code duplicated, block: B:280:0x0625  */
    /* JADX WARN: Code duplicated, block: B:282:0x0631  */
    /* JADX WARN: Code duplicated, block: B:285:0x06a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:320:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:323:0x0804  */
    /* JADX WARN: Code duplicated, block: B:325:0x0813  */
    /* JADX WARN: Code duplicated, block: B:328:0x0829  */
    /* JADX WARN: Code duplicated, block: B:330:0x0831  */
    /* JADX WARN: Code duplicated, block: B:331:0x083c  */
    /* JADX WARN: Code duplicated, block: B:334:0x0856  */
    /* JADX WARN: Code duplicated, block: B:337:0x0874  */
    /* JADX WARN: Code duplicated, block: B:344:0x0893 A[LOOP:7: B:342:0x088d->B:344:0x0893, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:348:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:350:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:362:0x096a  */
    /* JADX WARN: Code duplicated, block: B:365:0x097a  */
    /* JADX WARN: Code duplicated, block: B:367:0x098c  */
    /* JADX WARN: Code duplicated, block: B:370:0x0995  */
    /* JADX WARN: Code duplicated, block: B:371:0x0999  */
    /* JADX WARN: Code duplicated, block: B:374:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:377:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:380:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:382:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:384:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:386:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a60  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a67  */
    /* JADX WARN: Code duplicated, block: B:393:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:396:0x0a9f  */
    /* JADX WARN: Code duplicated, block: B:398:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:417:0x0b32 A[LOOP:9: B:416:0x0b30->B:417:0x0b32, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:419:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:421:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:423:0x0b69  */
    /* JADX WARN: Code duplicated, block: B:425:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:427:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:434:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:436:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:440:0x0bdd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:441:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:442:0x0be4  */
    /* JADX WARN: Code duplicated, block: B:444:0x0bec  */
    /* JADX WARN: Code duplicated, block: B:447:0x0c06  */
    /* JADX WARN: Code duplicated, block: B:449:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:455:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:457:0x0c24  */
    /* JADX WARN: Code duplicated, block: B:458:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:460:0x0c4b  */
    /* JADX WARN: Code duplicated, block: B:462:0x0c53  */
    /* JADX WARN: Code duplicated, block: B:467:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:470:0x0c83 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:474:0x0c90  */
    /* JADX WARN: Code duplicated, block: B:476:0x0c9a  */
    /* JADX WARN: Code duplicated, block: B:479:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:482:0x0cb3 A[LOOP:12: B:478:0x0ca6->B:482:0x0cb3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:486:0x0cc0  */
    /* JADX WARN: Code duplicated, block: B:489:0x0ccd  */
    /* JADX WARN: Code duplicated, block: B:491:0x0cd5  */
    /* JADX WARN: Code duplicated, block: B:494:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:496:0x0cff  */
    /* JADX WARN: Code duplicated, block: B:498:0x0d04  */
    /* JADX WARN: Code duplicated, block: B:500:0x0d07  */
    /* JADX WARN: Code duplicated, block: B:501:0x0d0a  */
    /* JADX WARN: Code duplicated, block: B:503:0x0d16  */
    /* JADX WARN: Code duplicated, block: B:504:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:506:0x0d2e  */
    /* JADX WARN: Code duplicated, block: B:509:0x0d3f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:511:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:515:0x0d58  */
    /* JADX WARN: Code duplicated, block: B:517:0x0d85  */
    /* JADX WARN: Code duplicated, block: B:518:0x0d92  */
    /* JADX WARN: Code duplicated, block: B:522:0x0db5  */
    /* JADX WARN: Code duplicated, block: B:524:0x0dcc  */
    /* JADX WARN: Code duplicated, block: B:526:0x0dd3  */
    /* JADX WARN: Code duplicated, block: B:529:0x0dd8  */
    /* JADX WARN: Code duplicated, block: B:530:0x0ddb  */
    /* JADX WARN: Code duplicated, block: B:531:0x0de1  */
    /* JADX WARN: Code duplicated, block: B:536:0x0dfb  */
    /* JADX WARN: Code duplicated, block: B:538:0x0e07  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:541:0x0e10  */
    /* JADX WARN: Code duplicated, block: B:544:0x0e19  */
    /* JADX WARN: Code duplicated, block: B:547:0x0e2f  */
    /* JADX WARN: Code duplicated, block: B:548:0x0e49  */
    /* JADX WARN: Code duplicated, block: B:551:0x0e5d A[LOOP:10: B:549:0x0e57->B:551:0x0e5d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:564:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x04ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x0e9f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x0e99 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x0942 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x0e93 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x0c18 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0c11 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x0e8f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x0529 A[EDGE_INSN: B:580:0x0529->B:242:0x0529 BREAK  A[LOOP:1: B:239:0x051d->B:241:0x0525], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0c15 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0cba A[EDGE_INSN: B:596:0x0cba->B:484:0x0cba BREAK  A[LOOP:12: B:478:0x0ca6->B:482:0x0cb3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x0cb8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x0c55 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:282:0x0631, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:382:0x0a02, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:458:0x0c33, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v79 */
    public final void d(String str) {
        float f2;
        vc4 vc4VarD;
        l94 l94VarC;
        id4 id4Var;
        th0 th0VarL0;
        int i;
        j94 j94Var;
        float f3;
        float f4;
        ByteArrayOutputStream byteArrayOutputStream;
        lc4 lc4Var;
        String str2;
        w94 w94VarD;
        w94 w94VarD2;
        float fK;
        j94 j94VarO;
        float f5;
        x94 x94Var;
        Stack stack;
        ci0 ci0VarF0;
        int i2;
        aa4 aa4Var;
        wc4 wc4VarF;
        ByteArrayOutputStream byteArrayOutputStream2;
        u95 u95Var;
        ByteArrayOutputStream byteArrayOutputStream3;
        oa4 oa4Var;
        Object objW;
        ArrayList arrayList;
        p64 p64Var;
        int iIndexOf;
        Iterator it;
        lc4 lc4Var2;
        float fK2;
        v84 v84Var;
        vc4 vc4VarA;
        vc4 vc4VarA2;
        Stack stack2;
        Stack stack3;
        Stack stack4;
        l94 l94Var;
        ya4 ya4Var;
        float f6;
        String str3;
        ByteArrayOutputStream byteArrayOutputStream4;
        String str4;
        Stack stack5;
        float fMin;
        boolean z;
        String str5;
        vh0 vh0Var;
        float f7;
        ya4 ya4Var2;
        w94 w94Var;
        float f8;
        float fA;
        float fC;
        float fC2;
        float f9;
        String str6;
        float f10;
        float f11;
        float fE;
        float f12;
        String str7;
        String[] strArrSplit;
        ArrayList arrayList2;
        int i3;
        ArrayList arrayList3;
        float fA2;
        float fI;
        boolean z2;
        ei0 ei0Var;
        int iH0;
        de4 de4Var;
        int iR0;
        int[] iArrY;
        int length;
        int i4;
        int i5;
        Iterator it2;
        float f13;
        boolean z3;
        bn4 bn4Var;
        float f14;
        float f15;
        boolean z4;
        float fU;
        float f16;
        int iX;
        ArrayList<zm4> arrayListA;
        float f17;
        float f18;
        float size;
        float f19;
        int iX2;
        float f20;
        float f21;
        ArrayList<fn4> arrayList4;
        int i6;
        float f22;
        float fFloatValue;
        float f23;
        int[] iArr;
        ei0 ei0Var2;
        int iH1;
        float fI2;
        int i7;
        List listA;
        int size2;
        float fH;
        int iR1;
        float fQ0;
        float fA3;
        int i8;
        p64 p64Var2;
        ArrayList arrayList5;
        int iIndexOf2;
        u95 u95Var2;
        Iterator it3;
        vh0 vh0Var2;
        ci0 ci0Var;
        int i9;
        float f24;
        int i10;
        th0 th0VarL1;
        ?? arrayList6;
        List listG;
        List listA2;
        int iR2;
        Iterator it4;
        float f25;
        float f26;
        float f27;
        Iterator it5;
        rh0 rh0Var;
        ArrayList arrayList7;
        int i11;
        th0 th0VarG0;
        ArrayList arrayList8;
        Iterator it6;
        Object[] objArr;
        int i12;
        ci0 ci0Var2;
        vh0 vh0Var3;
        vh0 vh0VarI0;
        float fH2;
        float fG;
        g6 g6VarC;
        w84 w84Var;
        de4 de4Var2 = this.a;
        v84 v84Var2 = de4Var2.k;
        vh0 vh0Var4 = (vh0) de4Var2.m.l0(ci0.p);
        j94 j94Var2 = vh0Var4 != null ? new j94(vh0Var4, (byte) 7) : null;
        String str8 = "PdfBox-Android";
        if (j94Var2 != null) {
            vh0 vh0Var5 = (vh0) j94Var2.l.l0(ci0.C1);
            if (vh0Var5 != null) {
                String strU0 = vh0Var5.u0(ci0.t4);
                if ("JavaScript".equals(strU0) || "GoTo".equals(strU0) || "Launch".equals(strU0) || "GoToR".equals(strU0) || "URI".equals(strU0) || "Named".equals(strU0) || "Sound".equals(strU0) || "Movie".equals(strU0) || "ImportData".equals(strU0) || "ResetForm".equals(strU0) || "Hide".equals(strU0) || "SubmitForm".equals(strU0) || "Thread".equals(strU0) || "GoToE".equals(strU0)) {
                    w84Var = new w84(vh0Var5);
                } else {
                    w84Var = null;
                }
            } else {
                w84Var = null;
            }
            if (w84Var != null) {
                Log.i("PdfBox-Android", "Field contains a formatting action but no ScriptingHandler has been supplied - formatted value might be incorrect");
            }
        }
        this.c = str;
        boolean z5 = de4Var2 instanceof rd4;
        String str9 = " ";
        if (z5 && !((rd4) de4Var2).m.p0(ci0.D1, 4096)) {
            this.c = this.c.replaceAll("\\u000D\\u000A|[\\u000A\\u000B\\u000C\\u000D\\u0085\\u2028\\u2029]", " ");
        }
        Iterator it7 = de4Var2.f().iterator();
        while (it7.hasNext()) {
            i94 i94Var = (i94) it7.next();
            vh0 vh0Var6 = i94Var.k;
            vh0 vh0Var7 = i94Var.k;
            if (vh0Var6.k.containsKey(ci0.f0("PMD"))) {
                Log.w(str8, "widget of field " + de4Var2.c() + " is a PaperMetaData widget, no appearance stream created");
            } else {
                aa4 aa4Var2 = this.b;
                ci0 ci0Var3 = ci0.T0;
                if (vh0Var6.l0(ci0Var3) != null) {
                    this.b = new aa4((li0) vh0Var6.l0(ci0Var3), v84Var2.h());
                }
                if (i94Var.k() == null) {
                    vh0Var6.w0(ci0.C);
                    Log.w(str8, "widget of field " + de4Var2.c() + " has no rectangle, no appearance stream created");
                } else {
                    j94 j94VarE = i94Var.e();
                    if (j94VarE == null) {
                        j94VarE = new j94((byte) 1);
                        vh0Var7.A0(ci0.C, j94VarE);
                    }
                    j94 j94VarG = j94VarE.g();
                    if (j94VarG == null) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        if ((j94VarG.l instanceof ki0) && (vc4VarD = j94VarG.c().d()) != null && Math.abs(vc4VarD.i()) > 0.0f && Math.abs(vc4VarD.d()) > 0.0f) {
                            l94VarC = j94VarG.c();
                            z5 = z5;
                        }
                        id4Var = l94VarC.k;
                        th0VarL0 = vh0Var7.l0(ci0.i3);
                        if (th0VarL0 instanceof vh0) {
                            i = 0;
                            j94Var = new j94((vh0) th0VarL0, (byte) 0);
                        } else {
                            i = 0;
                            j94Var = null;
                        }
                        if (j94Var == null) {
                            f3 = 2.0f;
                            f4 = 1.0f;
                            if (((ki0) id4Var.l).r0(ci0.M2, null, i) == 0) {
                                str2 = "Error: fill is not allowed within a text block.";
                            }
                            aa4Var = this.b;
                            aa4Var.getClass();
                            wc4VarF = l94VarC.f();
                            if (wc4VarF == null) {
                                wc4VarF = new wc4();
                                ((ki0) id4Var.l).A0(ci0.k4, wc4VarF);
                            }
                            if (wc4VarF.g(aa4Var.b) == null) {
                                ci0 ci0Var4 = aa4Var.b;
                                ya4 ya4Var3 = aa4Var.c;
                                ci0Var2 = ci0.M1;
                                vh0Var3 = wc4VarF.k;
                                vh0VarI0 = vh0Var3.i0(ci0Var2);
                                if (vh0VarI0 == null) {
                                    vh0VarI0 = new vh0();
                                    vh0Var3.z0(ci0Var2, vh0VarI0);
                                }
                                vh0VarI0.A0(ci0Var4, ya4Var3);
                            }
                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                            u95Var = new u95((Object) byteArrayOutputStream2, (byte) 1);
                            byteArrayOutputStream3 = (ByteArrayOutputStream) u95Var.l;
                            oa4Var = new oa4(l94VarC);
                            while (true) {
                                objW = oa4Var.w();
                                arrayList = oa4Var.e;
                                if (objW != null) {
                                    break;
                                } else {
                                    arrayList.add(objW);
                                }
                            }
                            p64Var = d;
                            iIndexOf = arrayList.indexOf(p64Var);
                            String str10 = "\n";
                            if (iIndexOf == -1) {
                                it6 = arrayList.iterator();
                                while (it6.hasNext()) {
                                    u95Var.a0(it6.next());
                                }
                                objArr = new Object[]{ci0.Y4, p64Var};
                                for (i12 = 0; i12 < 2; i12++) {
                                    u95Var.a0(objArr[i12]);
                                }
                                byteArrayOutputStream3.write("\n".getBytes(go0.a));
                            } else {
                                it = arrayList.subList(0, iIndexOf + 1).iterator();
                                while (it.hasNext()) {
                                    u95Var.a0(it.next());
                                }
                            }
                            lc4Var2 = new lc4((ga4) v84Var2.m, l94VarC, byteArrayOutputStream2);
                            vc4 vc4VarB = b(i94Var, l94VarC);
                            if (i94Var.o() != null) {
                                fK2 = i94Var.o().k();
                            } else {
                                fK2 = 0.0f;
                            }
                            v84Var = v84Var2;
                            float f28 = f4;
                            vc4VarA = a(vc4VarB, Math.max(f28, fK2));
                            vc4VarA2 = a(vc4VarA, Math.max(f28, fK2));
                            if (lc4Var2.n) {
                                Log.w(str8, "Saving the graphics state is not allowed within text objects.");
                            }
                            stack2 = lc4Var2.o;
                            if (!stack2.isEmpty()) {
                                stack2.push(stack2.peek());
                            }
                            stack3 = lc4Var2.q;
                            if (!stack3.isEmpty()) {
                                stack3.push(stack3.peek());
                            }
                            stack4 = lc4Var2.p;
                            if (!stack4.isEmpty()) {
                                stack4.push(stack4.peek());
                            }
                            lc4Var2.D("q");
                            l94Var = l94VarC;
                            lc4Var2.a(vc4VarA.e(), vc4VarA.f(), vc4VarA.i(), vc4VarA.d());
                            if (!lc4Var2.n) {
                                lw.r("Error: clip is not allowed within a text block.");
                                return;
                            }
                            lc4Var2.D("W");
                            lc4Var2.D("n");
                            ya4Var = this.b.c;
                            if (ya4Var != null) {
                                lw.n("font is null, check whether /DA entry is incomplete or incorrect");
                                return;
                            }
                            if (ya4Var.getName().contains("+")) {
                                Log.w(str8, "Font '" + this.b.b.k + "' of field '" + de4Var2.c() + "' contains subsetted font '" + ya4Var.getName() + "'");
                                Log.w(str8, "This may bring trouble with PDField.setValue(), PDAcroForm.flatten() or PDAcroForm.refreshAppearances()");
                                Log.w(str8, "You should replace this font with a non-subsetted font:");
                                Log.w(str8, "PDFont font = PDType0Font.load(doc, new FileInputStream(fontfile), false);");
                                StringBuilder sb = new StringBuilder("acroForm.getDefaultResources().put(COSName.getPDFName(\"");
                                sb.append(this.b.b.k);
                                sb.append("\", font);");
                                Log.w(str8, sb.toString());
                            }
                            f6 = this.b.d;
                            str3 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                            if (f6 == 0.0f || f6 != 0.0f) {
                                byteArrayOutputStream4 = byteArrayOutputStream3;
                                str4 = "\n";
                                stack5 = stack3;
                                fMin = f6;
                            } else {
                                if (de4Var2 instanceof rd4) {
                                    stack5 = stack3;
                                    byteArrayOutputStream4 = byteArrayOutputStream3;
                                    if (((rd4) de4Var2).m.p0(ci0.D1, 4096)) {
                                        String str11 = this.c;
                                        if (str11.isEmpty()) {
                                            arrayList8 = new ArrayList(1);
                                            arrayList8.add(new bn4(""));
                                        } else {
                                            String[] strArrSplit2 = str11.replace('\t', ' ').split("\\r\\n|\\n|\\r|\\u2028|\\u2029");
                                            ArrayList arrayList9 = new ArrayList(strArrSplit2.length);
                                            int length2 = strArrSplit2.length;
                                            int i13 = 0;
                                            while (i13 < length2) {
                                                String str12 = strArrSplit2[i13];
                                                String str13 = str12.length() == 0 ? str9 : str12;
                                                int i14 = length2;
                                                arrayList9.add(new bn4(str13));
                                                i13++;
                                                length2 = i14;
                                            }
                                            arrayList8 = arrayList9;
                                        }
                                        float fI3 = vc4VarA2.i() - vc4VarA2.e();
                                        ArrayList arrayList10 = arrayList8;
                                        float f29 = 4.0f;
                                        while (true) {
                                            if (f29 > 12.0f) {
                                                str4 = str10;
                                                fMin = Math.min(f29, 12.0f);
                                                break;
                                            }
                                            Iterator it8 = arrayList10.iterator();
                                            int size3 = 0;
                                            while (it8.hasNext()) {
                                                size3 += ((bn4) it8.next()).a(ya4Var, f29, fI3).size();
                                                str10 = str10;
                                            }
                                            str4 = str10;
                                            if (ya4Var.e().a() * (f29 / 1000.0f) * size3 > vc4VarA2.d()) {
                                                fMin = Math.max(f29 - 1.0f, 4.0f);
                                                break;
                                            } else {
                                                f29 += 1.0f;
                                                str10 = str4;
                                            }
                                        }
                                    }
                                } else {
                                    byteArrayOutputStream4 = byteArrayOutputStream3;
                                    stack5 = stack3;
                                }
                                str4 = "\n";
                                float f30 = ya4Var.d().k[4] * 1000.0f;
                                float fI4 = ya4Var.d().k[0] * 1000.0f * (vc4VarA2.i() / (ya4Var.u(this.c) * ya4Var.d().k[0]));
                                float fC3 = (ya4Var.p().c() + (-ya4Var.p().k.q0(ci0.e1, 0.0f))) * ya4Var.d().k[4];
                                if (fC3 <= 0.0f) {
                                    fC3 = ya4Var.e().a() * ya4Var.d().k[4];
                                }
                                fMin = Math.min((vc4VarA2.d() / fC3) * f30, fI4);
                            }
                            z = de4Var2 instanceof xb4;
                            if (z) {
                                xb4 xb4Var = (xb4) de4Var2;
                                vh0 vh0Var8 = xb4Var.m;
                                th0VarL1 = vh0Var8.l0(ci0.j2);
                                if (th0VarL1 != null) {
                                    rh0Var = (rh0) th0VarL1;
                                    arrayList7 = new ArrayList();
                                    for (i11 = 0; i11 < rh0Var.k.size(); i11++) {
                                        if (rh0Var.g0(i11) instanceof fi0) {
                                            th0VarG0 = ((fi0) rh0Var.g0(i11)).k;
                                        } else {
                                            th0VarG0 = rh0Var.g0(i11);
                                        }
                                        arrayList7.add(Integer.valueOf(((ei0) th0VarG0).h0()));
                                    }
                                    arrayList6 = new sh0(arrayList7, rh0Var);
                                } else {
                                    arrayList6 = Collections.EMPTY_LIST;
                                }
                                listG = xb4Var.g();
                                listA2 = pi8.a(0, vh0Var8.l0(ci0.H3));
                                if (!listG.isEmpty() && !listA2.isEmpty() && arrayList6.isEmpty()) {
                                    arrayList6 = new ArrayList(listG.size());
                                    it5 = listG.iterator();
                                    while (it5.hasNext()) {
                                        arrayList6.add(Integer.valueOf(listA2.indexOf((String) it5.next())));
                                    }
                                }
                                iR2 = vh0Var8.r0(ci0.P4, null, 0);
                                float fA4 = (ya4Var.e().a() * fMin) / 1000.0f;
                                vc4 vc4VarA3 = a(l94Var.d(), 1.0f);
                                it4 = arrayList6.iterator();
                                while (it4.hasNext()) {
                                    int iIntValue = ((Integer) it4.next()).intValue();
                                    float[] fArr = f;
                                    f25 = fArr[0];
                                    Iterator it9 = it4;
                                    f26 = fArr[1];
                                    int i15 = iR2;
                                    f27 = fArr[2];
                                    String str14 = str3;
                                    vh0 vh0Var9 = vh0Var6;
                                    if (!lc4.b(f25) || lc4.b(f26) || lc4.b(f27)) {
                                        lw.n("Parameters must be within 0..1, but are ".concat(String.format("(%.2f,%.2f,%.2f)", Float.valueOf(f25), Float.valueOf(f26), Float.valueOf(f27))));
                                        return;
                                    }
                                    lc4Var2.x(f25);
                                    lc4Var2.x(f26);
                                    lc4Var2.x(f27);
                                    lc4Var2.D("rg");
                                    lc4Var2.t(ea4.l);
                                    lc4Var2.a(vc4VarA3.e(), (vc4VarA3.h() - (((iIntValue - i15) + 1) * fA4)) + f3, vc4VarA3.i(), fA4);
                                    if (lc4Var2.n) {
                                        lw.r(str2);
                                        return;
                                    }
                                    lc4Var2.D("f");
                                    vh0Var6 = vh0Var9;
                                    it4 = it9;
                                    iR2 = i15;
                                    str3 = str14;
                                }
                                str5 = str3;
                                vh0Var = vh0Var6;
                                lc4Var2.m();
                            } else {
                                arrayList = arrayList;
                                u95Var = u95Var;
                                str5 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                                vh0Var = vh0Var6;
                            }
                            if (!lc4Var2.n) {
                                lw.r("Error: Nested beginText() calls are not allowed.");
                                return;
                            }
                            lc4Var2.D("BT");
                            lc4Var2.n = true;
                            aa4 aa4Var3 = this.b;
                            f7 = aa4Var3.d;
                            if (f7 == 0.0f) {
                                f7 = fMin;
                            }
                            ya4Var2 = aa4Var3.c;
                            if (stack2.isEmpty()) {
                                stack2.add(ya4Var2);
                            } else {
                                stack2.setElementAt(ya4Var2, stack2.size() - 1);
                            }
                            if (ya4Var2.F()) {
                                lc4Var2.k.n.add(ya4Var2);
                            }
                            wc4 wc4Var = lc4Var2.m;
                            wc4Var.getClass();
                            wc4Var.c(ci0.M1, "F", ya4Var2).g0(lc4Var2.l);
                            lc4Var2.l.write(32);
                            lc4Var2.x(f7);
                            lc4Var2.D("Tf");
                            w94Var = aa4Var3.e;
                            if (w94Var != null) {
                                lc4Var2.j(w94Var);
                            }
                            f8 = fMin / 1000.0f;
                            fA = ya4Var.e().a() * f8;
                            if (ya4Var.p() != null) {
                                fC2 = ya4Var.p().c() * f8;
                                fC = ya4Var.p().k.q0(ci0.e1, 0.0f);
                            } else {
                                float fC4 = c(ya4Var, hy5.n.codePointAt(0));
                                fC = c(ya4Var, "y".codePointAt(0)) - c(ya4Var, "a".codePointAt(0));
                                Log.d(str8, "missing font descriptor - resolved Cap/Descent to " + fC4 + "/" + fC);
                                fC2 = fC4 * f8;
                            }
                            f9 = fC * f8;
                            if (z5) {
                                str6 = str8;
                                if (((rd4) de4Var2).m.p0(ci0.D1, 4096)) {
                                    f10 = vc4VarA2.h() - fA;
                                }
                                fE = vc4VarA2.e();
                                if (z5) {
                                    vh0Var2 = ((rd4) de4Var2).m;
                                    ci0Var = ci0.D1;
                                    f12 = f10;
                                    if (!vh0Var2.p0(ci0Var, 16777216) && !vh0Var2.p0(ci0Var, 4096) && !vh0Var2.p0(ci0Var, 8192) && !vh0Var2.p0(ci0Var, 1048576)) {
                                        int iR3 = vh0Var2.r0(ci0.d3, null, -1);
                                        ei0 ei0Var3 = (ei0) de4Var2.d(ci0.c4);
                                        int iH2 = ei0Var3 != null ? ei0Var3.h0() : 0;
                                        int iMin = Math.min(this.c.length(), iR3);
                                        vc4 vc4VarA4 = a(l94Var.d(), 1.0f);
                                        float fI5 = l94Var.d().i() / iR3;
                                        float f31 = vc4VarA4.f() + ((l94Var.d().d() - ((ya4Var.p().k.q0(ci0.F, 0.0f) / 1000.0f) * fMin)) / f3);
                                        float f32 = fI5 / f3;
                                        if (iH2 == 2) {
                                            i9 = iR3 - iMin;
                                        } else {
                                            if (iH2 == 1) {
                                                i9 = (iR3 - iMin) / 2;
                                            }
                                            f24 = 0.0f;
                                            i10 = 0;
                                            while (i10 < iMin) {
                                                int i16 = i10 + 1;
                                                String strSubstring = this.c.substring(i10, i16);
                                                float fU2 = ((ya4Var.u(strSubstring) / 1000.0f) * fMin) / f3;
                                                lc4Var2.d(((f24 / f3) + f32) - (fU2 / f3), f31);
                                                lc4Var2.w(strSubstring);
                                                f32 = fI5;
                                                f24 = fU2;
                                                f31 = 0.0f;
                                                i10 = i16;
                                            }
                                        }
                                        f32 += i9 * fI5;
                                        f24 = 0.0f;
                                        i10 = 0;
                                        while (i10 < iMin) {
                                            int i17 = i10 + 1;
                                            String strSubstring2 = this.c.substring(i10, i17);
                                            float fU3 = ((ya4Var.u(strSubstring2) / 1000.0f) * fMin) / f3;
                                            lc4Var2.d(((f24 / f3) + f32) - (fU3 / f3), f31);
                                            lc4Var2.w(strSubstring2);
                                            f32 = fI5;
                                            f24 = fU3;
                                            f31 = 0.0f;
                                            i10 = i17;
                                        }
                                    }
                                    de4Var = de4Var2;
                                    if (lc4Var2.n) {
                                        lw.r("Error: You must call beginText() before calling endText.");
                                        return;
                                    }
                                    lc4Var2.D("ET");
                                    lc4Var2.n = false;
                                    if (!stack2.isEmpty()) {
                                        stack2.pop();
                                    }
                                    if (!stack5.isEmpty()) {
                                        stack5.pop();
                                    }
                                    if (!stack4.isEmpty()) {
                                        stack4.pop();
                                    }
                                    lc4Var2.D("Q");
                                    lc4Var2.close();
                                    p64Var2 = e;
                                    arrayList5 = arrayList;
                                    iIndexOf2 = arrayList5.indexOf(p64Var2);
                                    if (iIndexOf2 == -1) {
                                        u95Var.a0(new Object[]{p64Var2}[0]);
                                        byteArrayOutputStream4.write(str4.getBytes(go0.a));
                                    } else {
                                        u95Var2 = u95Var;
                                        it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                        while (it3.hasNext()) {
                                            u95Var2.a0(it3.next());
                                        }
                                    }
                                    byteArrayOutputStream2.close();
                                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                    ji0 ji0VarG0 = ((ki0) id4Var.l).G0(null);
                                    ji0VarG0.write(byteArray);
                                    ji0VarG0.close();
                                    this.b = aa4Var2;
                                    de4Var2 = de4Var;
                                    z5 = z5;
                                    str9 = str9;
                                    it7 = it7;
                                    str8 = str6;
                                    v84Var2 = v84Var;
                                } else {
                                    f12 = f10;
                                }
                                if (z) {
                                    lc4Var2.m();
                                    ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                                    if (ei0Var2 != null) {
                                        iH1 = ei0Var2.h0();
                                    } else {
                                        iH1 = 0;
                                    }
                                    if (iH1 != 1 || iH1 == 2) {
                                        fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                        i7 = 1;
                                        if (iH1 == 1) {
                                            fI2 /= f3;
                                        }
                                        lc4Var2.d(fI2, 0.0f);
                                    } else {
                                        if (iH1 != 0) {
                                            lw.u(ps4.h(iH1, "Error: Unknown justification value:"));
                                            return;
                                        }
                                        i7 = 1;
                                    }
                                    vh0 vh0Var10 = ((xb4) de4Var2).m;
                                    listA = pi8.a(i7, vh0Var10.l0(ci0.H3));
                                    size2 = listA.size();
                                    fH = vc4VarA2.h();
                                    iR1 = vh0Var10.r0(ci0.P4, null, 0);
                                    fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                                    fA3 = ya4Var.e().a();
                                    for (i8 = iR1; i8 < size2; i8++) {
                                        if (i8 == iR1) {
                                            fH -= (fQ0 / 1000.0f) * fMin;
                                        } else {
                                            fH -= (fA3 / 1000.0f) * fMin;
                                            if (!lc4Var2.n) {
                                                lw.r("Error: Nested beginText() calls are not allowed.");
                                                return;
                                            } else {
                                                lc4Var2.D("BT");
                                                lc4Var2.n = true;
                                            }
                                        }
                                        lc4Var2.d(vc4VarA2.e(), fH);
                                        lc4Var2.w((String) listA.get(i8));
                                        if (i8 == size2 - 1) {
                                            if (lc4Var2.n) {
                                                lw.r("Error: You must call beginText() before calling endText.");
                                                return;
                                            } else {
                                                lc4Var2.D("ET");
                                                lc4Var2.n = false;
                                            }
                                        }
                                    }
                                    de4Var = de4Var2;
                                } else {
                                    str7 = this.c;
                                    if (str7.isEmpty()) {
                                        arrayList3 = new ArrayList(1);
                                        arrayList3.add(new bn4(""));
                                    } else {
                                        strArrSplit = str7.replace('\t', ' ').split(str5);
                                        arrayList2 = new ArrayList(strArrSplit.length);
                                        for (String str15 : strArrSplit) {
                                            if (str15.length() == 0) {
                                                str15 = str9;
                                            }
                                            arrayList2.add(new bn4(str15));
                                        }
                                        arrayList3 = arrayList2;
                                    }
                                    fA2 = ya4Var.e().a() * f8;
                                    fI = vc4VarA2.i();
                                    z2 = !(de4Var2 instanceof rd4) && ((rd4) de4Var2).m.p0(ci0.D1, 4096);
                                    ci0 ci0Var5 = ci0.c4;
                                    ei0Var = (ei0) de4Var2.d(ci0Var5);
                                    if (ei0Var != null) {
                                        iH0 = ei0Var.h0();
                                    } else {
                                        iH0 = 0;
                                    }
                                    de4Var = de4Var2;
                                    iR0 = vh0Var.r0(ci0Var5, null, iH0);
                                    iArrY = ps4.y(4);
                                    length = iArrY.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length) {
                                            i5 = 1;
                                            break;
                                        }
                                        i5 = iArrY[i4];
                                        iArr = iArrY;
                                        if (gt2.a(i5) == iR0) {
                                            break;
                                        }
                                        i4++;
                                        iArrY = iArr;
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        it2 = arrayList3.iterator();
                                        f13 = f12;
                                        z3 = true;
                                        while (it2.hasNext()) {
                                            bn4Var = (bn4) it2.next();
                                            if (z2) {
                                                arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                                f17 = 0.0f;
                                                f18 = 0.0f;
                                                size = 0.0f;
                                                for (zm4 zm4Var : arrayListA) {
                                                    f19 = fI;
                                                    float f33 = fMin;
                                                    iX2 = ps4.x(i5);
                                                    boolean z6 = z3;
                                                    if (iX2 != 1) {
                                                        if (iX2 != 2) {
                                                            f20 = f19 - zm4Var.b;
                                                        } else if (iX2 != 3) {
                                                            f18 = 0.0f;
                                                        } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                            size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                                        }
                                                        f21 = (-f17) + f18 + fE;
                                                        if (arrayListA.indexOf(zm4Var) == 0 || !z6) {
                                                            f13 -= fA2;
                                                            lc4Var2.d(f21, -fA2);
                                                        } else {
                                                            lc4Var2.d(f21, f13);
                                                        }
                                                        f17 += f21;
                                                        arrayList4 = zm4Var.a;
                                                        i6 = 0;
                                                        for (fn4 fn4Var : arrayList4) {
                                                            f22 = f17;
                                                            float f34 = f13;
                                                            lc4Var2.w(fn4Var.b);
                                                            fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                            if (i6 != arrayList4.size() - 1) {
                                                                lc4Var2.d(fFloatValue + size, 0.0f);
                                                                f23 = f22 + fFloatValue + size;
                                                            } else {
                                                                f23 = f22;
                                                            }
                                                            i6++;
                                                            f17 = f23;
                                                            f13 = f34;
                                                        }
                                                        fMin = f33;
                                                        fI = f19;
                                                        z3 = z6;
                                                    } else {
                                                        f20 = (f19 - zm4Var.b) / f3;
                                                    }
                                                    f18 = f20;
                                                    f21 = (-f17) + f18 + fE;
                                                    if (arrayListA.indexOf(zm4Var) == 0) {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    } else {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    }
                                                    f17 += f21;
                                                    arrayList4 = zm4Var.a;
                                                    i6 = 0;
                                                    while (r6.hasNext()) {
                                                        f22 = f17;
                                                        float f35 = f13;
                                                        lc4Var2.w(fn4Var.b);
                                                        fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                        if (i6 != arrayList4.size() - 1) {
                                                            lc4Var2.d(fFloatValue + size, 0.0f);
                                                            f23 = f22 + fFloatValue + size;
                                                        } else {
                                                            f23 = f22;
                                                        }
                                                        i6++;
                                                        f17 = f23;
                                                        f13 = f35;
                                                    }
                                                    fMin = f33;
                                                    fI = f19;
                                                    z3 = z6;
                                                }
                                                f14 = fI;
                                                f15 = fMin;
                                                fE -= f17;
                                                z4 = false;
                                            } else {
                                                f14 = fI;
                                                f15 = fMin;
                                                z4 = z3;
                                                fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                                if (fU >= f14) {
                                                    iX = ps4.x(i5);
                                                    if (iX != 1) {
                                                        f16 = (f14 - fU) / f3;
                                                    } else if (iX != 2) {
                                                        f16 = f14 - fU;
                                                    }
                                                    lc4Var2.d(f16 + fE, f13);
                                                    lc4Var2.w(bn4Var.a);
                                                }
                                                f16 = 0.0f;
                                                lc4Var2.d(f16 + fE, f13);
                                                lc4Var2.w(bn4Var.a);
                                            }
                                            it2 = it2;
                                            fMin = f15;
                                            fI = f14;
                                            z3 = z4;
                                        }
                                    }
                                }
                                if (lc4Var2.n) {
                                    lw.r("Error: You must call beginText() before calling endText.");
                                    return;
                                }
                                lc4Var2.D("ET");
                                lc4Var2.n = false;
                                if (!stack2.isEmpty()) {
                                    stack2.pop();
                                }
                                if (!stack5.isEmpty()) {
                                    stack5.pop();
                                }
                                if (!stack4.isEmpty()) {
                                    stack4.pop();
                                }
                                lc4Var2.D("Q");
                                lc4Var2.close();
                                p64Var2 = e;
                                arrayList5 = arrayList;
                                iIndexOf2 = arrayList5.indexOf(p64Var2);
                                if (iIndexOf2 == -1) {
                                    u95Var.a0(new Object[]{p64Var2}[0]);
                                    byteArrayOutputStream4.write(str4.getBytes(go0.a));
                                } else {
                                    u95Var2 = u95Var;
                                    it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                    while (it3.hasNext()) {
                                        u95Var2.a0(it3.next());
                                    }
                                }
                                byteArrayOutputStream2.close();
                                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                ji0 ji0VarG1 = ((ki0) id4Var.l).G0(null);
                                ji0VarG1.write(byteArray2);
                                ji0VarG1.close();
                                this.b = aa4Var2;
                                de4Var2 = de4Var;
                                z5 = z5;
                                str9 = str9;
                                it7 = it7;
                                str8 = str6;
                                v84Var2 = v84Var;
                            } else {
                                str6 = str8;
                            }
                            if (fC2 > vc4VarA.d()) {
                                f10 = vc4VarA.f() + (-f9);
                            } else {
                                f10 = vc4VarA.f() + ((vc4VarA.d() - fC2) / f3);
                                f11 = -f9;
                                if (f10 - vc4VarA.f() < f11) {
                                    f10 = Math.min(vc4VarA2.f() + f11, Math.max(f10, (vc4VarA2.d() - vc4VarA2.f()) - fC2));
                                }
                            }
                            fE = vc4VarA2.e();
                            if (z5) {
                                vh0Var2 = ((rd4) de4Var2).m;
                                ci0Var = ci0.D1;
                                f12 = f10;
                                if (!vh0Var2.p0(ci0Var, 16777216)) {
                                }
                                if (lc4Var2.n) {
                                    lw.r("Error: You must call beginText() before calling endText.");
                                    return;
                                }
                                lc4Var2.D("ET");
                                lc4Var2.n = false;
                                if (!stack2.isEmpty()) {
                                    stack2.pop();
                                }
                                if (!stack5.isEmpty()) {
                                    stack5.pop();
                                }
                                if (!stack4.isEmpty()) {
                                    stack4.pop();
                                }
                                lc4Var2.D("Q");
                                lc4Var2.close();
                                p64Var2 = e;
                                arrayList5 = arrayList;
                                iIndexOf2 = arrayList5.indexOf(p64Var2);
                                if (iIndexOf2 == -1) {
                                    u95Var.a0(new Object[]{p64Var2}[0]);
                                    byteArrayOutputStream4.write(str4.getBytes(go0.a));
                                } else {
                                    u95Var2 = u95Var;
                                    it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                    while (it3.hasNext()) {
                                        u95Var2.a0(it3.next());
                                    }
                                }
                                byteArrayOutputStream2.close();
                                byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
                                ji0 ji0VarG2 = ((ki0) id4Var.l).G0(null);
                                ji0VarG2.write(byteArray3);
                                ji0VarG2.close();
                                this.b = aa4Var2;
                                de4Var2 = de4Var;
                                z5 = z5;
                                str9 = str9;
                                it7 = it7;
                                str8 = str6;
                                v84Var2 = v84Var;
                            } else {
                                f12 = f10;
                            }
                            if (z) {
                                lc4Var2.m();
                                ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                                if (ei0Var2 != null) {
                                    iH1 = ei0Var2.h0();
                                } else {
                                    iH1 = 0;
                                }
                                if (iH1 != 1) {
                                    fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                    i7 = 1;
                                    if (iH1 == 1) {
                                        fI2 /= f3;
                                    }
                                    lc4Var2.d(fI2, 0.0f);
                                } else {
                                    fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                    i7 = 1;
                                    if (iH1 == 1) {
                                        fI2 /= f3;
                                    }
                                    lc4Var2.d(fI2, 0.0f);
                                }
                                vh0 vh0Var11 = ((xb4) de4Var2).m;
                                listA = pi8.a(i7, vh0Var11.l0(ci0.H3));
                                size2 = listA.size();
                                fH = vc4VarA2.h();
                                iR1 = vh0Var11.r0(ci0.P4, null, 0);
                                fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                                fA3 = ya4Var.e().a();
                                while (i8 < size2) {
                                    if (i8 == iR1) {
                                        fH -= (fQ0 / 1000.0f) * fMin;
                                    } else {
                                        fH -= (fA3 / 1000.0f) * fMin;
                                        if (!lc4Var2.n) {
                                            lw.r("Error: Nested beginText() calls are not allowed.");
                                            return;
                                        } else {
                                            lc4Var2.D("BT");
                                            lc4Var2.n = true;
                                        }
                                    }
                                    lc4Var2.d(vc4VarA2.e(), fH);
                                    lc4Var2.w((String) listA.get(i8));
                                    if (i8 == size2 - 1) {
                                        if (lc4Var2.n) {
                                            lw.r("Error: You must call beginText() before calling endText.");
                                            return;
                                        } else {
                                            lc4Var2.D("ET");
                                            lc4Var2.n = false;
                                        }
                                    }
                                }
                                de4Var = de4Var2;
                            } else {
                                str7 = this.c;
                                if (str7.isEmpty()) {
                                    arrayList3 = new ArrayList(1);
                                    arrayList3.add(new bn4(""));
                                } else {
                                    strArrSplit = str7.replace('\t', ' ').split(str5);
                                    arrayList2 = new ArrayList(strArrSplit.length);
                                    while (i3 < r5) {
                                        if (str15.length() == 0) {
                                            str15 = str9;
                                        }
                                        arrayList2.add(new bn4(str15));
                                    }
                                    arrayList3 = arrayList2;
                                }
                                fA2 = ya4Var.e().a() * f8;
                                fI = vc4VarA2.i();
                                if (de4Var2 instanceof rd4) {
                                }
                                ci0 ci0Var6 = ci0.c4;
                                ei0Var = (ei0) de4Var2.d(ci0Var6);
                                if (ei0Var != null) {
                                    iH0 = ei0Var.h0();
                                } else {
                                    iH0 = 0;
                                }
                                de4Var = de4Var2;
                                iR0 = vh0Var.r0(ci0Var6, null, iH0);
                                iArrY = ps4.y(4);
                                length = iArrY.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        i5 = 1;
                                        break;
                                    }
                                    i5 = iArrY[i4];
                                    iArr = iArrY;
                                    if (gt2.a(i5) == iR0) {
                                        break;
                                        break;
                                    } else {
                                        i4++;
                                        iArrY = iArr;
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    it2 = arrayList3.iterator();
                                    f13 = f12;
                                    z3 = true;
                                    while (it2.hasNext()) {
                                        bn4Var = (bn4) it2.next();
                                        if (z2) {
                                            arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                            f17 = 0.0f;
                                            f18 = 0.0f;
                                            size = 0.0f;
                                            while (r12.hasNext()) {
                                                f19 = fI;
                                                float f36 = fMin;
                                                iX2 = ps4.x(i5);
                                                boolean z7 = z3;
                                                if (iX2 != 1) {
                                                    if (iX2 != 2) {
                                                        f20 = f19 - zm4Var.b;
                                                    } else if (iX2 != 3) {
                                                        f18 = 0.0f;
                                                    } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                        size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                                    }
                                                    f21 = (-f17) + f18 + fE;
                                                    if (arrayListA.indexOf(zm4Var) == 0) {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    } else {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    }
                                                    f17 += f21;
                                                    arrayList4 = zm4Var.a;
                                                    i6 = 0;
                                                    while (r6.hasNext()) {
                                                        f22 = f17;
                                                        float f37 = f13;
                                                        lc4Var2.w(fn4Var.b);
                                                        fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                        if (i6 != arrayList4.size() - 1) {
                                                            lc4Var2.d(fFloatValue + size, 0.0f);
                                                            f23 = f22 + fFloatValue + size;
                                                        } else {
                                                            f23 = f22;
                                                        }
                                                        i6++;
                                                        f17 = f23;
                                                        f13 = f37;
                                                    }
                                                    fMin = f36;
                                                    fI = f19;
                                                    z3 = z7;
                                                } else {
                                                    f20 = (f19 - zm4Var.b) / f3;
                                                }
                                                f18 = f20;
                                                f21 = (-f17) + f18 + fE;
                                                if (arrayListA.indexOf(zm4Var) == 0) {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                } else {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                }
                                                f17 += f21;
                                                arrayList4 = zm4Var.a;
                                                i6 = 0;
                                                while (r6.hasNext()) {
                                                    f22 = f17;
                                                    float f38 = f13;
                                                    lc4Var2.w(fn4Var.b);
                                                    fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                    if (i6 != arrayList4.size() - 1) {
                                                        lc4Var2.d(fFloatValue + size, 0.0f);
                                                        f23 = f22 + fFloatValue + size;
                                                    } else {
                                                        f23 = f22;
                                                    }
                                                    i6++;
                                                    f17 = f23;
                                                    f13 = f38;
                                                }
                                                fMin = f36;
                                                fI = f19;
                                                z3 = z7;
                                            }
                                            f14 = fI;
                                            f15 = fMin;
                                            fE -= f17;
                                            z4 = false;
                                        } else {
                                            f14 = fI;
                                            f15 = fMin;
                                            z4 = z3;
                                            fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                            if (fU >= f14) {
                                                iX = ps4.x(i5);
                                                if (iX != 1) {
                                                    f16 = (f14 - fU) / f3;
                                                } else if (iX != 2) {
                                                    f16 = f14 - fU;
                                                }
                                                lc4Var2.d(f16 + fE, f13);
                                                lc4Var2.w(bn4Var.a);
                                            }
                                            f16 = 0.0f;
                                            lc4Var2.d(f16 + fE, f13);
                                            lc4Var2.w(bn4Var.a);
                                        }
                                        it2 = it2;
                                        fMin = f15;
                                        fI = f14;
                                        z3 = z4;
                                    }
                                }
                            }
                            if (lc4Var2.n) {
                                lw.r("Error: You must call beginText() before calling endText.");
                                return;
                            }
                            lc4Var2.D("ET");
                            lc4Var2.n = false;
                            if (!stack2.isEmpty()) {
                                stack2.pop();
                            }
                            if (!stack5.isEmpty()) {
                                stack5.pop();
                            }
                            if (!stack4.isEmpty()) {
                                stack4.pop();
                            }
                            lc4Var2.D("Q");
                            lc4Var2.close();
                            p64Var2 = e;
                            arrayList5 = arrayList;
                            iIndexOf2 = arrayList5.indexOf(p64Var2);
                            if (iIndexOf2 == -1) {
                                u95Var.a0(new Object[]{p64Var2}[0]);
                                byteArrayOutputStream4.write(str4.getBytes(go0.a));
                            } else {
                                u95Var2 = u95Var;
                                it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                while (it3.hasNext()) {
                                    u95Var2.a0(it3.next());
                                }
                            }
                            byteArrayOutputStream2.close();
                            byte[] byteArray4 = byteArrayOutputStream2.toByteArray();
                            ji0 ji0VarG3 = ((ki0) id4Var.l).G0(null);
                            ji0VarG3.write(byteArray4);
                            ji0VarG3.close();
                            this.b = aa4Var2;
                            de4Var2 = de4Var;
                            z5 = z5;
                            str9 = str9;
                            it7 = it7;
                            str8 = str6;
                            v84Var2 = v84Var;
                        } else {
                            f3 = 2.0f;
                            f4 = 1.0f;
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        lc4Var = new lc4((ga4) v84Var2.m, l94VarC, byteArrayOutputStream);
                        if (j94Var != null) {
                            w94VarD = j94Var.d(ci0.U);
                            if (w94VarD != null) {
                                lc4Var.j(w94VarD);
                                vc4 vc4VarB2 = b(i94Var, l94VarC);
                                str2 = "Error: fill is not allowed within a text block.";
                                lc4Var.a(vc4VarB2.e(), vc4VarB2.f(), vc4VarB2.i(), vc4VarB2.d());
                                if (!lc4Var.n) {
                                    lw.r(str2);
                                    return;
                                }
                                lc4Var.D("f");
                            } else {
                                str2 = "Error: fill is not allowed within a text block.";
                            }
                            w94VarD2 = j94Var.d(ci0.S);
                            if (w94VarD2 != null) {
                                x94Var = w94VarD2.c;
                                stack = lc4Var.q;
                                if (stack.isEmpty() && stack.peek() == x94Var) {
                                    w94VarD2 = w94VarD2;
                                } else {
                                    if ((x94Var instanceof da4) && !(x94Var instanceof ea4)) {
                                        wc4 wc4Var2 = lc4Var.m;
                                        wc4Var2.getClass();
                                        ci0VarF0 = wc4Var2.c(ci0.H0, "cs", x94Var);
                                    }
                                    ci0VarF0.g0(lc4Var.l);
                                    lc4Var.l.write(32);
                                    lc4Var.D("CS");
                                    if (stack.isEmpty()) {
                                        stack.add(x94Var);
                                    } else {
                                        stack.setElementAt(x94Var, stack.size() - 1);
                                    }
                                }
                                for (float f39 : w94VarD2.a()) {
                                    lc4Var.x(f39);
                                }
                                lc4Var.D("SC");
                                fK = f4;
                            } else {
                                w94VarD2 = w94VarD2;
                                fK = 0.0f;
                            }
                            j94VarO = i94Var.o();
                            if (j94VarO != null) {
                                f5 = 0.0f;
                                if (j94VarO.k() > 0.0f) {
                                    fK = j94VarO.k();
                                }
                            } else {
                                f5 = 0.0f;
                            }
                            if (fK > f5 && w94VarD2 != null) {
                                if (fK != f4) {
                                    lc4Var.x(fK);
                                    lc4Var.D("w");
                                }
                                vc4 vc4VarA5 = a(b(i94Var, l94VarC), Math.max(0.5f, fK / f3));
                                lc4Var.a(vc4VarA5.e(), vc4VarA5.f(), vc4VarA5.i(), vc4VarA5.d());
                                if (!lc4Var.n) {
                                    lw.r("Error: closeAndStroke is not allowed within a text block.");
                                    return;
                                }
                                lc4Var.D("s");
                            }
                        } else {
                            str2 = "Error: fill is not allowed within a text block.";
                            byteArrayOutputStream = byteArrayOutputStream;
                        }
                        lc4Var.close();
                        byteArrayOutputStream.close();
                        byte[] byteArray5 = byteArrayOutputStream.toByteArray();
                        ji0 ji0VarG4 = ((ki0) id4Var.l).G0(null);
                        ji0VarG4.write(byteArray5);
                        ji0VarG4.close();
                        aa4Var = this.b;
                        aa4Var.getClass();
                        wc4VarF = l94VarC.f();
                        if (wc4VarF == null) {
                            wc4VarF = new wc4();
                            ((ki0) id4Var.l).A0(ci0.k4, wc4VarF);
                        }
                        if (wc4VarF.g(aa4Var.b) == null) {
                            ci0 ci0Var7 = aa4Var.b;
                            ya4 ya4Var4 = aa4Var.c;
                            ci0Var2 = ci0.M1;
                            vh0Var3 = wc4VarF.k;
                            vh0VarI0 = vh0Var3.i0(ci0Var2);
                            if (vh0VarI0 == null) {
                                vh0VarI0 = new vh0();
                                vh0Var3.z0(ci0Var2, vh0VarI0);
                            }
                            vh0VarI0.A0(ci0Var7, ya4Var4);
                        }
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        u95Var = new u95((Object) byteArrayOutputStream2, (byte) 1);
                        byteArrayOutputStream3 = (ByteArrayOutputStream) u95Var.l;
                        oa4Var = new oa4(l94VarC);
                        while (true) {
                            objW = oa4Var.w();
                            arrayList = oa4Var.e;
                            if (objW != null) {
                                break;
                                break;
                            }
                            arrayList.add(objW);
                        }
                        p64Var = d;
                        iIndexOf = arrayList.indexOf(p64Var);
                        String str16 = "\n";
                        if (iIndexOf == -1) {
                            it6 = arrayList.iterator();
                            while (it6.hasNext()) {
                                u95Var.a0(it6.next());
                            }
                            objArr = new Object[]{ci0.Y4, p64Var};
                            while (i12 < 2) {
                                u95Var.a0(objArr[i12]);
                            }
                            byteArrayOutputStream3.write("\n".getBytes(go0.a));
                        } else {
                            it = arrayList.subList(0, iIndexOf + 1).iterator();
                            while (it.hasNext()) {
                                u95Var.a0(it.next());
                            }
                        }
                        lc4Var2 = new lc4((ga4) v84Var2.m, l94VarC, byteArrayOutputStream2);
                        vc4 vc4VarB3 = b(i94Var, l94VarC);
                        if (i94Var.o() != null) {
                            fK2 = i94Var.o().k();
                        } else {
                            fK2 = 0.0f;
                        }
                        v84Var = v84Var2;
                        float f210 = f4;
                        vc4VarA = a(vc4VarB3, Math.max(f210, fK2));
                        vc4VarA2 = a(vc4VarA, Math.max(f210, fK2));
                        if (lc4Var2.n) {
                            Log.w(str8, "Saving the graphics state is not allowed within text objects.");
                        }
                        stack2 = lc4Var2.o;
                        if (!stack2.isEmpty()) {
                            stack2.push(stack2.peek());
                        }
                        stack3 = lc4Var2.q;
                        if (!stack3.isEmpty()) {
                            stack3.push(stack3.peek());
                        }
                        stack4 = lc4Var2.p;
                        if (!stack4.isEmpty()) {
                            stack4.push(stack4.peek());
                        }
                        lc4Var2.D("q");
                        l94Var = l94VarC;
                        lc4Var2.a(vc4VarA.e(), vc4VarA.f(), vc4VarA.i(), vc4VarA.d());
                        if (!lc4Var2.n) {
                            lw.r("Error: clip is not allowed within a text block.");
                            return;
                        }
                        lc4Var2.D("W");
                        lc4Var2.D("n");
                        ya4Var = this.b.c;
                        if (ya4Var != null) {
                            lw.n("font is null, check whether /DA entry is incomplete or incorrect");
                            return;
                        }
                        if (ya4Var.getName().contains("+")) {
                            Log.w(str8, "Font '" + this.b.b.k + "' of field '" + de4Var2.c() + "' contains subsetted font '" + ya4Var.getName() + "'");
                            Log.w(str8, "This may bring trouble with PDField.setValue(), PDAcroForm.flatten() or PDAcroForm.refreshAppearances()");
                            Log.w(str8, "You should replace this font with a non-subsetted font:");
                            Log.w(str8, "PDFont font = PDType0Font.load(doc, new FileInputStream(fontfile), false);");
                            StringBuilder sb2 = new StringBuilder("acroForm.getDefaultResources().put(COSName.getPDFName(\"");
                            sb2.append(this.b.b.k);
                            sb2.append("\", font);");
                            Log.w(str8, sb2.toString());
                        }
                        f6 = this.b.d;
                        str3 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                        if (f6 == 0.0f) {
                            byteArrayOutputStream4 = byteArrayOutputStream3;
                            str4 = "\n";
                            stack5 = stack3;
                            fMin = f6;
                        } else {
                            byteArrayOutputStream4 = byteArrayOutputStream3;
                            str4 = "\n";
                            stack5 = stack3;
                            fMin = f6;
                        }
                        z = de4Var2 instanceof xb4;
                        if (z) {
                            xb4 xb4Var2 = (xb4) de4Var2;
                            vh0 vh0Var12 = xb4Var2.m;
                            th0VarL1 = vh0Var12.l0(ci0.j2);
                            if (th0VarL1 != null) {
                                rh0Var = (rh0) th0VarL1;
                                arrayList7 = new ArrayList();
                                while (i11 < rh0Var.k.size()) {
                                    if (rh0Var.g0(i11) instanceof fi0) {
                                        th0VarG0 = ((fi0) rh0Var.g0(i11)).k;
                                    } else {
                                        th0VarG0 = rh0Var.g0(i11);
                                    }
                                    arrayList7.add(Integer.valueOf(((ei0) th0VarG0).h0()));
                                }
                                arrayList6 = new sh0(arrayList7, rh0Var);
                            } else {
                                arrayList6 = Collections.EMPTY_LIST;
                            }
                            listG = xb4Var2.g();
                            listA2 = pi8.a(0, vh0Var12.l0(ci0.H3));
                            if (!listG.isEmpty()) {
                                arrayList6 = new ArrayList(listG.size());
                                it5 = listG.iterator();
                                while (it5.hasNext()) {
                                    arrayList6.add(Integer.valueOf(listA2.indexOf((String) it5.next())));
                                }
                            }
                            iR2 = vh0Var12.r0(ci0.P4, null, 0);
                            float fA5 = (ya4Var.e().a() * fMin) / 1000.0f;
                            vc4 vc4VarA6 = a(l94Var.d(), 1.0f);
                            it4 = arrayList6.iterator();
                            while (it4.hasNext()) {
                                int iIntValue2 = ((Integer) it4.next()).intValue();
                                float[] fArr2 = f;
                                f25 = fArr2[0];
                                Iterator it10 = it4;
                                f26 = fArr2[1];
                                int i18 = iR2;
                                f27 = fArr2[2];
                                String str17 = str3;
                                vh0 vh0Var13 = vh0Var6;
                                if (lc4.b(f25)) {
                                }
                                lw.n("Parameters must be within 0..1, but are ".concat(String.format("(%.2f,%.2f,%.2f)", Float.valueOf(f25), Float.valueOf(f26), Float.valueOf(f27))));
                                return;
                            }
                            str5 = str3;
                            vh0Var = vh0Var6;
                            lc4Var2.m();
                        } else {
                            arrayList = arrayList;
                            u95Var = u95Var;
                            str5 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                            vh0Var = vh0Var6;
                        }
                        if (!lc4Var2.n) {
                            lw.r("Error: Nested beginText() calls are not allowed.");
                            return;
                        }
                        lc4Var2.D("BT");
                        lc4Var2.n = true;
                        aa4 aa4Var4 = this.b;
                        f7 = aa4Var4.d;
                        if (f7 == 0.0f) {
                            f7 = fMin;
                        }
                        ya4Var2 = aa4Var4.c;
                        if (stack2.isEmpty()) {
                            stack2.add(ya4Var2);
                        } else {
                            stack2.setElementAt(ya4Var2, stack2.size() - 1);
                        }
                        if (ya4Var2.F()) {
                            lc4Var2.k.n.add(ya4Var2);
                        }
                        wc4 wc4Var3 = lc4Var2.m;
                        wc4Var3.getClass();
                        wc4Var3.c(ci0.M1, "F", ya4Var2).g0(lc4Var2.l);
                        lc4Var2.l.write(32);
                        lc4Var2.x(f7);
                        lc4Var2.D("Tf");
                        w94Var = aa4Var4.e;
                        if (w94Var != null) {
                            lc4Var2.j(w94Var);
                        }
                        f8 = fMin / 1000.0f;
                        fA = ya4Var.e().a() * f8;
                        if (ya4Var.p() != null) {
                            fC2 = ya4Var.p().c() * f8;
                            fC = ya4Var.p().k.q0(ci0.e1, 0.0f);
                        } else {
                            float fC5 = c(ya4Var, hy5.n.codePointAt(0));
                            fC = c(ya4Var, "y".codePointAt(0)) - c(ya4Var, "a".codePointAt(0));
                            Log.d(str8, "missing font descriptor - resolved Cap/Descent to " + fC5 + "/" + fC);
                            fC2 = fC5 * f8;
                        }
                        f9 = fC * f8;
                        if (z5) {
                            str6 = str8;
                            if (((rd4) de4Var2).m.p0(ci0.D1, 4096)) {
                                f10 = vc4VarA2.h() - fA;
                            }
                            fE = vc4VarA2.e();
                            if (z5) {
                                vh0Var2 = ((rd4) de4Var2).m;
                                ci0Var = ci0.D1;
                                f12 = f10;
                                if (!vh0Var2.p0(ci0Var, 16777216)) {
                                }
                                if (lc4Var2.n) {
                                    lw.r("Error: You must call beginText() before calling endText.");
                                    return;
                                }
                                lc4Var2.D("ET");
                                lc4Var2.n = false;
                                if (!stack2.isEmpty()) {
                                    stack2.pop();
                                }
                                if (!stack5.isEmpty()) {
                                    stack5.pop();
                                }
                                if (!stack4.isEmpty()) {
                                    stack4.pop();
                                }
                                lc4Var2.D("Q");
                                lc4Var2.close();
                                p64Var2 = e;
                                arrayList5 = arrayList;
                                iIndexOf2 = arrayList5.indexOf(p64Var2);
                                if (iIndexOf2 == -1) {
                                    u95Var.a0(new Object[]{p64Var2}[0]);
                                    byteArrayOutputStream4.write(str4.getBytes(go0.a));
                                } else {
                                    u95Var2 = u95Var;
                                    it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                    while (it3.hasNext()) {
                                        u95Var2.a0(it3.next());
                                    }
                                }
                                byteArrayOutputStream2.close();
                                byte[] byteArray6 = byteArrayOutputStream2.toByteArray();
                                ji0 ji0VarG5 = ((ki0) id4Var.l).G0(null);
                                ji0VarG5.write(byteArray6);
                                ji0VarG5.close();
                                this.b = aa4Var2;
                                de4Var2 = de4Var;
                                z5 = z5;
                                str9 = str9;
                                it7 = it7;
                                str8 = str6;
                                v84Var2 = v84Var;
                            } else {
                                f12 = f10;
                            }
                            if (z) {
                                lc4Var2.m();
                                ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                                if (ei0Var2 != null) {
                                    iH1 = ei0Var2.h0();
                                } else {
                                    iH1 = 0;
                                }
                                if (iH1 != 1) {
                                    fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                    i7 = 1;
                                    if (iH1 == 1) {
                                        fI2 /= f3;
                                    }
                                    lc4Var2.d(fI2, 0.0f);
                                } else {
                                    fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                    i7 = 1;
                                    if (iH1 == 1) {
                                        fI2 /= f3;
                                    }
                                    lc4Var2.d(fI2, 0.0f);
                                }
                                vh0 vh0Var14 = ((xb4) de4Var2).m;
                                listA = pi8.a(i7, vh0Var14.l0(ci0.H3));
                                size2 = listA.size();
                                fH = vc4VarA2.h();
                                iR1 = vh0Var14.r0(ci0.P4, null, 0);
                                fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                                fA3 = ya4Var.e().a();
                                while (i8 < size2) {
                                    if (i8 == iR1) {
                                        fH -= (fQ0 / 1000.0f) * fMin;
                                    } else {
                                        fH -= (fA3 / 1000.0f) * fMin;
                                        if (!lc4Var2.n) {
                                            lw.r("Error: Nested beginText() calls are not allowed.");
                                            return;
                                        } else {
                                            lc4Var2.D("BT");
                                            lc4Var2.n = true;
                                        }
                                    }
                                    lc4Var2.d(vc4VarA2.e(), fH);
                                    lc4Var2.w((String) listA.get(i8));
                                    if (i8 == size2 - 1) {
                                        if (lc4Var2.n) {
                                            lw.r("Error: You must call beginText() before calling endText.");
                                            return;
                                        } else {
                                            lc4Var2.D("ET");
                                            lc4Var2.n = false;
                                        }
                                    }
                                }
                                de4Var = de4Var2;
                            } else {
                                str7 = this.c;
                                if (str7.isEmpty()) {
                                    arrayList3 = new ArrayList(1);
                                    arrayList3.add(new bn4(""));
                                } else {
                                    strArrSplit = str7.replace('\t', ' ').split(str5);
                                    arrayList2 = new ArrayList(strArrSplit.length);
                                    while (i3 < r5) {
                                        if (str15.length() == 0) {
                                            str15 = str9;
                                        }
                                        arrayList2.add(new bn4(str15));
                                    }
                                    arrayList3 = arrayList2;
                                }
                                fA2 = ya4Var.e().a() * f8;
                                fI = vc4VarA2.i();
                                if (de4Var2 instanceof rd4) {
                                }
                                ci0 ci0Var8 = ci0.c4;
                                ei0Var = (ei0) de4Var2.d(ci0Var8);
                                if (ei0Var != null) {
                                    iH0 = ei0Var.h0();
                                } else {
                                    iH0 = 0;
                                }
                                de4Var = de4Var2;
                                iR0 = vh0Var.r0(ci0Var8, null, iH0);
                                iArrY = ps4.y(4);
                                length = iArrY.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        i5 = 1;
                                        break;
                                    }
                                    i5 = iArrY[i4];
                                    iArr = iArrY;
                                    if (gt2.a(i5) == iR0) {
                                        break;
                                        break;
                                    } else {
                                        i4++;
                                        iArrY = iArr;
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    it2 = arrayList3.iterator();
                                    f13 = f12;
                                    z3 = true;
                                    while (it2.hasNext()) {
                                        bn4Var = (bn4) it2.next();
                                        if (z2) {
                                            arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                            f17 = 0.0f;
                                            f18 = 0.0f;
                                            size = 0.0f;
                                            while (r12.hasNext()) {
                                                f19 = fI;
                                                float f310 = fMin;
                                                iX2 = ps4.x(i5);
                                                boolean z8 = z3;
                                                if (iX2 != 1) {
                                                    if (iX2 != 2) {
                                                        f20 = f19 - zm4Var.b;
                                                    } else if (iX2 != 3) {
                                                        f18 = 0.0f;
                                                    } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                        size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                                    }
                                                    f21 = (-f17) + f18 + fE;
                                                    if (arrayListA.indexOf(zm4Var) == 0) {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    } else {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    }
                                                    f17 += f21;
                                                    arrayList4 = zm4Var.a;
                                                    i6 = 0;
                                                    while (r6.hasNext()) {
                                                        f22 = f17;
                                                        float f311 = f13;
                                                        lc4Var2.w(fn4Var.b);
                                                        fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                        if (i6 != arrayList4.size() - 1) {
                                                            lc4Var2.d(fFloatValue + size, 0.0f);
                                                            f23 = f22 + fFloatValue + size;
                                                        } else {
                                                            f23 = f22;
                                                        }
                                                        i6++;
                                                        f17 = f23;
                                                        f13 = f311;
                                                    }
                                                    fMin = f310;
                                                    fI = f19;
                                                    z3 = z8;
                                                } else {
                                                    f20 = (f19 - zm4Var.b) / f3;
                                                }
                                                f18 = f20;
                                                f21 = (-f17) + f18 + fE;
                                                if (arrayListA.indexOf(zm4Var) == 0) {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                } else {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                }
                                                f17 += f21;
                                                arrayList4 = zm4Var.a;
                                                i6 = 0;
                                                while (r6.hasNext()) {
                                                    f22 = f17;
                                                    float f312 = f13;
                                                    lc4Var2.w(fn4Var.b);
                                                    fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                    if (i6 != arrayList4.size() - 1) {
                                                        lc4Var2.d(fFloatValue + size, 0.0f);
                                                        f23 = f22 + fFloatValue + size;
                                                    } else {
                                                        f23 = f22;
                                                    }
                                                    i6++;
                                                    f17 = f23;
                                                    f13 = f312;
                                                }
                                                fMin = f310;
                                                fI = f19;
                                                z3 = z8;
                                            }
                                            f14 = fI;
                                            f15 = fMin;
                                            fE -= f17;
                                            z4 = false;
                                        } else {
                                            f14 = fI;
                                            f15 = fMin;
                                            z4 = z3;
                                            fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                            if (fU >= f14) {
                                                iX = ps4.x(i5);
                                                if (iX != 1) {
                                                    f16 = (f14 - fU) / f3;
                                                } else if (iX != 2) {
                                                    f16 = f14 - fU;
                                                }
                                                lc4Var2.d(f16 + fE, f13);
                                                lc4Var2.w(bn4Var.a);
                                            }
                                            f16 = 0.0f;
                                            lc4Var2.d(f16 + fE, f13);
                                            lc4Var2.w(bn4Var.a);
                                        }
                                        it2 = it2;
                                        fMin = f15;
                                        fI = f14;
                                        z3 = z4;
                                    }
                                }
                            }
                            if (lc4Var2.n) {
                                lw.r("Error: You must call beginText() before calling endText.");
                                return;
                            }
                            lc4Var2.D("ET");
                            lc4Var2.n = false;
                            if (!stack2.isEmpty()) {
                                stack2.pop();
                            }
                            if (!stack5.isEmpty()) {
                                stack5.pop();
                            }
                            if (!stack4.isEmpty()) {
                                stack4.pop();
                            }
                            lc4Var2.D("Q");
                            lc4Var2.close();
                            p64Var2 = e;
                            arrayList5 = arrayList;
                            iIndexOf2 = arrayList5.indexOf(p64Var2);
                            if (iIndexOf2 == -1) {
                                u95Var.a0(new Object[]{p64Var2}[0]);
                                byteArrayOutputStream4.write(str4.getBytes(go0.a));
                            } else {
                                u95Var2 = u95Var;
                                it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                while (it3.hasNext()) {
                                    u95Var2.a0(it3.next());
                                }
                            }
                            byteArrayOutputStream2.close();
                            byte[] byteArray7 = byteArrayOutputStream2.toByteArray();
                            ji0 ji0VarG6 = ((ki0) id4Var.l).G0(null);
                            ji0VarG6.write(byteArray7);
                            ji0VarG6.close();
                            this.b = aa4Var2;
                            de4Var2 = de4Var;
                            z5 = z5;
                            str9 = str9;
                            it7 = it7;
                            str8 = str6;
                            v84Var2 = v84Var;
                        } else {
                            str6 = str8;
                        }
                        if (fC2 > vc4VarA.d()) {
                            f10 = vc4VarA.f() + (-f9);
                        } else {
                            f10 = vc4VarA.f() + ((vc4VarA.d() - fC2) / f3);
                            f11 = -f9;
                            if (f10 - vc4VarA.f() < f11) {
                                f10 = Math.min(vc4VarA2.f() + f11, Math.max(f10, (vc4VarA2.d() - vc4VarA2.f()) - fC2));
                            }
                        }
                        fE = vc4VarA2.e();
                        if (z5) {
                            vh0Var2 = ((rd4) de4Var2).m;
                            ci0Var = ci0.D1;
                            f12 = f10;
                            if (!vh0Var2.p0(ci0Var, 16777216)) {
                            }
                            if (lc4Var2.n) {
                                lw.r("Error: You must call beginText() before calling endText.");
                                return;
                            }
                            lc4Var2.D("ET");
                            lc4Var2.n = false;
                            if (!stack2.isEmpty()) {
                                stack2.pop();
                            }
                            if (!stack5.isEmpty()) {
                                stack5.pop();
                            }
                            if (!stack4.isEmpty()) {
                                stack4.pop();
                            }
                            lc4Var2.D("Q");
                            lc4Var2.close();
                            p64Var2 = e;
                            arrayList5 = arrayList;
                            iIndexOf2 = arrayList5.indexOf(p64Var2);
                            if (iIndexOf2 == -1) {
                                u95Var.a0(new Object[]{p64Var2}[0]);
                                byteArrayOutputStream4.write(str4.getBytes(go0.a));
                            } else {
                                u95Var2 = u95Var;
                                it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                while (it3.hasNext()) {
                                    u95Var2.a0(it3.next());
                                }
                            }
                            byteArrayOutputStream2.close();
                            byte[] byteArray8 = byteArrayOutputStream2.toByteArray();
                            ji0 ji0VarG7 = ((ki0) id4Var.l).G0(null);
                            ji0VarG7.write(byteArray8);
                            ji0VarG7.close();
                            this.b = aa4Var2;
                            de4Var2 = de4Var;
                            z5 = z5;
                            str9 = str9;
                            it7 = it7;
                            str8 = str6;
                            v84Var2 = v84Var;
                        } else {
                            f12 = f10;
                        }
                        if (z) {
                            lc4Var2.m();
                            ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                            if (ei0Var2 != null) {
                                iH1 = ei0Var2.h0();
                            } else {
                                iH1 = 0;
                            }
                            if (iH1 != 1) {
                                fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                i7 = 1;
                                if (iH1 == 1) {
                                    fI2 /= f3;
                                }
                                lc4Var2.d(fI2, 0.0f);
                            } else {
                                fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                i7 = 1;
                                if (iH1 == 1) {
                                    fI2 /= f3;
                                }
                                lc4Var2.d(fI2, 0.0f);
                            }
                            vh0 vh0Var15 = ((xb4) de4Var2).m;
                            listA = pi8.a(i7, vh0Var15.l0(ci0.H3));
                            size2 = listA.size();
                            fH = vc4VarA2.h();
                            iR1 = vh0Var15.r0(ci0.P4, null, 0);
                            fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                            fA3 = ya4Var.e().a();
                            while (i8 < size2) {
                                if (i8 == iR1) {
                                    fH -= (fQ0 / 1000.0f) * fMin;
                                } else {
                                    fH -= (fA3 / 1000.0f) * fMin;
                                    if (!lc4Var2.n) {
                                        lw.r("Error: Nested beginText() calls are not allowed.");
                                        return;
                                    } else {
                                        lc4Var2.D("BT");
                                        lc4Var2.n = true;
                                    }
                                }
                                lc4Var2.d(vc4VarA2.e(), fH);
                                lc4Var2.w((String) listA.get(i8));
                                if (i8 == size2 - 1) {
                                    if (lc4Var2.n) {
                                        lw.r("Error: You must call beginText() before calling endText.");
                                        return;
                                    } else {
                                        lc4Var2.D("ET");
                                        lc4Var2.n = false;
                                    }
                                }
                            }
                            de4Var = de4Var2;
                        } else {
                            str7 = this.c;
                            if (str7.isEmpty()) {
                                arrayList3 = new ArrayList(1);
                                arrayList3.add(new bn4(""));
                            } else {
                                strArrSplit = str7.replace('\t', ' ').split(str5);
                                arrayList2 = new ArrayList(strArrSplit.length);
                                while (i3 < r5) {
                                    if (str15.length() == 0) {
                                        str15 = str9;
                                    }
                                    arrayList2.add(new bn4(str15));
                                }
                                arrayList3 = arrayList2;
                            }
                            fA2 = ya4Var.e().a() * f8;
                            fI = vc4VarA2.i();
                            if (de4Var2 instanceof rd4) {
                            }
                            ci0 ci0Var9 = ci0.c4;
                            ei0Var = (ei0) de4Var2.d(ci0Var9);
                            if (ei0Var != null) {
                                iH0 = ei0Var.h0();
                            } else {
                                iH0 = 0;
                            }
                            de4Var = de4Var2;
                            iR0 = vh0Var.r0(ci0Var9, null, iH0);
                            iArrY = ps4.y(4);
                            length = iArrY.length;
                            i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    i5 = 1;
                                    break;
                                }
                                i5 = iArrY[i4];
                                iArr = iArrY;
                                if (gt2.a(i5) == iR0) {
                                    break;
                                    break;
                                } else {
                                    i4++;
                                    iArrY = iArr;
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                it2 = arrayList3.iterator();
                                f13 = f12;
                                z3 = true;
                                while (it2.hasNext()) {
                                    bn4Var = (bn4) it2.next();
                                    if (z2) {
                                        arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                        f17 = 0.0f;
                                        f18 = 0.0f;
                                        size = 0.0f;
                                        while (r12.hasNext()) {
                                            f19 = fI;
                                            float f313 = fMin;
                                            iX2 = ps4.x(i5);
                                            boolean z9 = z3;
                                            if (iX2 != 1) {
                                                if (iX2 != 2) {
                                                    f20 = f19 - zm4Var.b;
                                                } else if (iX2 != 3) {
                                                    f18 = 0.0f;
                                                } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                    size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                                }
                                                f21 = (-f17) + f18 + fE;
                                                if (arrayListA.indexOf(zm4Var) == 0) {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                } else {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                }
                                                f17 += f21;
                                                arrayList4 = zm4Var.a;
                                                i6 = 0;
                                                while (r6.hasNext()) {
                                                    f22 = f17;
                                                    float f314 = f13;
                                                    lc4Var2.w(fn4Var.b);
                                                    fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                    if (i6 != arrayList4.size() - 1) {
                                                        lc4Var2.d(fFloatValue + size, 0.0f);
                                                        f23 = f22 + fFloatValue + size;
                                                    } else {
                                                        f23 = f22;
                                                    }
                                                    i6++;
                                                    f17 = f23;
                                                    f13 = f314;
                                                }
                                                fMin = f313;
                                                fI = f19;
                                                z3 = z9;
                                            } else {
                                                f20 = (f19 - zm4Var.b) / f3;
                                            }
                                            f18 = f20;
                                            f21 = (-f17) + f18 + fE;
                                            if (arrayListA.indexOf(zm4Var) == 0) {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            } else {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            }
                                            f17 += f21;
                                            arrayList4 = zm4Var.a;
                                            i6 = 0;
                                            while (r6.hasNext()) {
                                                f22 = f17;
                                                float f315 = f13;
                                                lc4Var2.w(fn4Var.b);
                                                fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                if (i6 != arrayList4.size() - 1) {
                                                    lc4Var2.d(fFloatValue + size, 0.0f);
                                                    f23 = f22 + fFloatValue + size;
                                                } else {
                                                    f23 = f22;
                                                }
                                                i6++;
                                                f17 = f23;
                                                f13 = f315;
                                            }
                                            fMin = f313;
                                            fI = f19;
                                            z3 = z9;
                                        }
                                        f14 = fI;
                                        f15 = fMin;
                                        fE -= f17;
                                        z4 = false;
                                    } else {
                                        f14 = fI;
                                        f15 = fMin;
                                        z4 = z3;
                                        fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                        if (fU >= f14) {
                                            iX = ps4.x(i5);
                                            if (iX != 1) {
                                                f16 = (f14 - fU) / f3;
                                            } else if (iX != 2) {
                                                f16 = f14 - fU;
                                            }
                                            lc4Var2.d(f16 + fE, f13);
                                            lc4Var2.w(bn4Var.a);
                                        }
                                        f16 = 0.0f;
                                        lc4Var2.d(f16 + fE, f13);
                                        lc4Var2.w(bn4Var.a);
                                    }
                                    it2 = it2;
                                    fMin = f15;
                                    fI = f14;
                                    z3 = z4;
                                }
                            }
                        }
                        if (lc4Var2.n) {
                            lw.r("Error: You must call beginText() before calling endText.");
                            return;
                        }
                        lc4Var2.D("ET");
                        lc4Var2.n = false;
                        if (!stack2.isEmpty()) {
                            stack2.pop();
                        }
                        if (!stack5.isEmpty()) {
                            stack5.pop();
                        }
                        if (!stack4.isEmpty()) {
                            stack4.pop();
                        }
                        lc4Var2.D("Q");
                        lc4Var2.close();
                        p64Var2 = e;
                        arrayList5 = arrayList;
                        iIndexOf2 = arrayList5.indexOf(p64Var2);
                        if (iIndexOf2 == -1) {
                            u95Var.a0(new Object[]{p64Var2}[0]);
                            byteArrayOutputStream4.write(str4.getBytes(go0.a));
                        } else {
                            u95Var2 = u95Var;
                            it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                            while (it3.hasNext()) {
                                u95Var2.a0(it3.next());
                            }
                        }
                        byteArrayOutputStream2.close();
                        byte[] byteArray9 = byteArrayOutputStream2.toByteArray();
                        ji0 ji0VarG8 = ((ki0) id4Var.l).G0(null);
                        ji0VarG8.write(byteArray9);
                        ji0VarG8.close();
                        this.b = aa4Var2;
                        de4Var2 = de4Var;
                        z5 = z5;
                        str9 = str9;
                        it7 = it7;
                        str8 = str6;
                        v84Var2 = v84Var;
                    }
                    l94 l94Var2 = new l94((ga4) v84Var2.m);
                    th0 th0VarL2 = vh0Var7.l0(ci0.i3);
                    j94 j94Var3 = th0VarL2 instanceof vh0 ? new j94((vh0) th0VarL2, (byte) 0) : null;
                    int iR4 = j94Var3 != null ? j94Var3.l.r0(ci0.e4, null, 0) : 0;
                    vc4 vc4VarK = i94Var.k();
                    double d2 = iR4;
                    float f40 = f2;
                    PointF pointFQ = sl3.e(Math.toRadians(d2), f40, f40).q(vc4VarK.i(), vc4VarK.d());
                    vc4 vc4Var = new vc4(Math.abs(pointFQ.x), Math.abs(pointFQ.y));
                    l94Var2.h(vc4Var);
                    if (iR4 == 0) {
                        g6VarC = new g6();
                    } else {
                        if (iR4 != 90) {
                            if (iR4 == 180) {
                                fH2 = vc4Var.h();
                                fG = vc4Var.g();
                            } else if (iR4 != 270) {
                                fH2 = 0.0f;
                            } else {
                                fG = vc4Var.g();
                                fH2 = 0.0f;
                            }
                            g6VarC = sl3.e(Math.toRadians(d2), fH2, fG).c();
                        } else {
                            fH2 = vc4Var.h();
                        }
                        fG = 0.0f;
                        g6VarC = sl3.e(Math.toRadians(d2), fH2, fG).c();
                    }
                    int i19 = g6VarC.q;
                    if (i19 == -1) {
                        double d3 = g6VarC.k;
                        double d4 = g6VarC.m;
                        double d5 = d3 * d4;
                        double d6 = g6VarC.l;
                        double d7 = g6VarC.n;
                        if ((d6 * d7) + d5 != 0.0d) {
                            i19 = 32;
                        } else {
                            if (g6VarC.o != 0.0d || g6VarC.p != 0.0d) {
                                i19 = 1;
                            } else if (d3 == 1.0d && d7 == 1.0d && d4 == 0.0d && d6 == 0.0d) {
                                i19 = 0;
                            } else {
                                i19 = 0;
                            }
                            if ((d3 * d7) - (d4 * d6) < 0.0d) {
                                i19 |= 64;
                            }
                            double d8 = (d6 * d6) + (d3 * d3);
                            if (d8 != (d7 * d7) + (d4 * d4)) {
                                i19 |= 4;
                            } else if (d8 != 1.0d) {
                                i19 |= 2;
                            }
                            if ((d3 == 0.0d && d7 == 0.0d) || (d6 == 0.0d && d4 == 0.0d && (d3 < 0.0d || d7 < 0.0d))) {
                                i19 |= 8;
                            } else if (d4 != 0.0d || d6 != 0.0d) {
                                i19 |= 16;
                            }
                        }
                    }
                    if (i19 != 0) {
                        l94Var2.i(g6VarC);
                    }
                    id4 id4Var2 = l94Var2.k;
                    ((ki0) id4Var2.l).y0(ci0.X1, 1);
                    new HashMap();
                    vh0 vh0Var16 = new vh0();
                    ki0 ki0Var = (ki0) id4Var2.l;
                    ci0 ci0Var10 = ci0.k4;
                    ki0Var.getClass();
                    ki0Var.z0(ci0Var10, vh0Var16);
                    j94VarE.l.A0(ci0.n3, l94Var2);
                    l94VarC = l94Var2;
                    id4Var = l94VarC.k;
                    th0VarL0 = vh0Var7.l0(ci0.i3);
                    if (th0VarL0 instanceof vh0) {
                        i = 0;
                        j94Var = new j94((vh0) th0VarL0, (byte) 0);
                    } else {
                        i = 0;
                        j94Var = null;
                    }
                    if (j94Var == null) {
                        f3 = 2.0f;
                        f4 = 1.0f;
                        if (((ki0) id4Var.l).r0(ci0.M2, null, i) == 0) {
                            str2 = "Error: fill is not allowed within a text block.";
                        }
                        aa4Var = this.b;
                        aa4Var.getClass();
                        wc4VarF = l94VarC.f();
                        if (wc4VarF == null) {
                            wc4VarF = new wc4();
                            ((ki0) id4Var.l).A0(ci0.k4, wc4VarF);
                        }
                        if (wc4VarF.g(aa4Var.b) == null) {
                            ci0 ci0Var11 = aa4Var.b;
                            ya4 ya4Var5 = aa4Var.c;
                            ci0Var2 = ci0.M1;
                            vh0Var3 = wc4VarF.k;
                            vh0VarI0 = vh0Var3.i0(ci0Var2);
                            if (vh0VarI0 == null) {
                                vh0VarI0 = new vh0();
                                vh0Var3.z0(ci0Var2, vh0VarI0);
                            }
                            vh0VarI0.A0(ci0Var11, ya4Var5);
                        }
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        u95Var = new u95((Object) byteArrayOutputStream2, (byte) 1);
                        byteArrayOutputStream3 = (ByteArrayOutputStream) u95Var.l;
                        oa4Var = new oa4(l94VarC);
                        while (true) {
                            objW = oa4Var.w();
                            arrayList = oa4Var.e;
                            if (objW != null) {
                                break;
                                break;
                            }
                            arrayList.add(objW);
                        }
                        p64Var = d;
                        iIndexOf = arrayList.indexOf(p64Var);
                        String str18 = "\n";
                        if (iIndexOf == -1) {
                            it6 = arrayList.iterator();
                            while (it6.hasNext()) {
                                u95Var.a0(it6.next());
                            }
                            objArr = new Object[]{ci0.Y4, p64Var};
                            while (i12 < 2) {
                                u95Var.a0(objArr[i12]);
                            }
                            byteArrayOutputStream3.write("\n".getBytes(go0.a));
                        } else {
                            it = arrayList.subList(0, iIndexOf + 1).iterator();
                            while (it.hasNext()) {
                                u95Var.a0(it.next());
                            }
                        }
                        lc4Var2 = new lc4((ga4) v84Var2.m, l94VarC, byteArrayOutputStream2);
                        vc4 vc4VarB4 = b(i94Var, l94VarC);
                        if (i94Var.o() != null) {
                            fK2 = i94Var.o().k();
                        } else {
                            fK2 = 0.0f;
                        }
                        v84Var = v84Var2;
                        float f211 = f4;
                        vc4VarA = a(vc4VarB4, Math.max(f211, fK2));
                        vc4VarA2 = a(vc4VarA, Math.max(f211, fK2));
                        if (lc4Var2.n) {
                            Log.w(str8, "Saving the graphics state is not allowed within text objects.");
                        }
                        stack2 = lc4Var2.o;
                        if (!stack2.isEmpty()) {
                            stack2.push(stack2.peek());
                        }
                        stack3 = lc4Var2.q;
                        if (!stack3.isEmpty()) {
                            stack3.push(stack3.peek());
                        }
                        stack4 = lc4Var2.p;
                        if (!stack4.isEmpty()) {
                            stack4.push(stack4.peek());
                        }
                        lc4Var2.D("q");
                        l94Var = l94VarC;
                        lc4Var2.a(vc4VarA.e(), vc4VarA.f(), vc4VarA.i(), vc4VarA.d());
                        if (!lc4Var2.n) {
                            lw.r("Error: clip is not allowed within a text block.");
                            return;
                        }
                        lc4Var2.D("W");
                        lc4Var2.D("n");
                        ya4Var = this.b.c;
                        if (ya4Var != null) {
                            lw.n("font is null, check whether /DA entry is incomplete or incorrect");
                            return;
                        }
                        if (ya4Var.getName().contains("+")) {
                            Log.w(str8, "Font '" + this.b.b.k + "' of field '" + de4Var2.c() + "' contains subsetted font '" + ya4Var.getName() + "'");
                            Log.w(str8, "This may bring trouble with PDField.setValue(), PDAcroForm.flatten() or PDAcroForm.refreshAppearances()");
                            Log.w(str8, "You should replace this font with a non-subsetted font:");
                            Log.w(str8, "PDFont font = PDType0Font.load(doc, new FileInputStream(fontfile), false);");
                            StringBuilder sb3 = new StringBuilder("acroForm.getDefaultResources().put(COSName.getPDFName(\"");
                            sb3.append(this.b.b.k);
                            sb3.append("\", font);");
                            Log.w(str8, sb3.toString());
                        }
                        f6 = this.b.d;
                        str3 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                        if (f6 == 0.0f) {
                            byteArrayOutputStream4 = byteArrayOutputStream3;
                            str4 = "\n";
                            stack5 = stack3;
                            fMin = f6;
                        } else {
                            byteArrayOutputStream4 = byteArrayOutputStream3;
                            str4 = "\n";
                            stack5 = stack3;
                            fMin = f6;
                        }
                        z = de4Var2 instanceof xb4;
                        if (z) {
                            xb4 xb4Var3 = (xb4) de4Var2;
                            vh0 vh0Var17 = xb4Var3.m;
                            th0VarL1 = vh0Var17.l0(ci0.j2);
                            if (th0VarL1 != null) {
                                rh0Var = (rh0) th0VarL1;
                                arrayList7 = new ArrayList();
                                while (i11 < rh0Var.k.size()) {
                                    if (rh0Var.g0(i11) instanceof fi0) {
                                        th0VarG0 = ((fi0) rh0Var.g0(i11)).k;
                                    } else {
                                        th0VarG0 = rh0Var.g0(i11);
                                    }
                                    arrayList7.add(Integer.valueOf(((ei0) th0VarG0).h0()));
                                }
                                arrayList6 = new sh0(arrayList7, rh0Var);
                            } else {
                                arrayList6 = Collections.EMPTY_LIST;
                            }
                            listG = xb4Var3.g();
                            listA2 = pi8.a(0, vh0Var17.l0(ci0.H3));
                            if (!listG.isEmpty()) {
                                arrayList6 = new ArrayList(listG.size());
                                it5 = listG.iterator();
                                while (it5.hasNext()) {
                                    arrayList6.add(Integer.valueOf(listA2.indexOf((String) it5.next())));
                                }
                            }
                            iR2 = vh0Var17.r0(ci0.P4, null, 0);
                            float fA6 = (ya4Var.e().a() * fMin) / 1000.0f;
                            vc4 vc4VarA7 = a(l94Var.d(), 1.0f);
                            it4 = arrayList6.iterator();
                            while (it4.hasNext()) {
                                int iIntValue3 = ((Integer) it4.next()).intValue();
                                float[] fArr3 = f;
                                f25 = fArr3[0];
                                Iterator it11 = it4;
                                f26 = fArr3[1];
                                int i110 = iR2;
                                f27 = fArr3[2];
                                String str19 = str3;
                                vh0 vh0Var18 = vh0Var6;
                                if (lc4.b(f25)) {
                                }
                                lw.n("Parameters must be within 0..1, but are ".concat(String.format("(%.2f,%.2f,%.2f)", Float.valueOf(f25), Float.valueOf(f26), Float.valueOf(f27))));
                                return;
                            }
                            str5 = str3;
                            vh0Var = vh0Var6;
                            lc4Var2.m();
                        } else {
                            arrayList = arrayList;
                            u95Var = u95Var;
                            str5 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                            vh0Var = vh0Var6;
                        }
                        if (!lc4Var2.n) {
                            lw.r("Error: Nested beginText() calls are not allowed.");
                            return;
                        }
                        lc4Var2.D("BT");
                        lc4Var2.n = true;
                        aa4 aa4Var5 = this.b;
                        f7 = aa4Var5.d;
                        if (f7 == 0.0f) {
                            f7 = fMin;
                        }
                        ya4Var2 = aa4Var5.c;
                        if (stack2.isEmpty()) {
                            stack2.add(ya4Var2);
                        } else {
                            stack2.setElementAt(ya4Var2, stack2.size() - 1);
                        }
                        if (ya4Var2.F()) {
                            lc4Var2.k.n.add(ya4Var2);
                        }
                        wc4 wc4Var4 = lc4Var2.m;
                        wc4Var4.getClass();
                        wc4Var4.c(ci0.M1, "F", ya4Var2).g0(lc4Var2.l);
                        lc4Var2.l.write(32);
                        lc4Var2.x(f7);
                        lc4Var2.D("Tf");
                        w94Var = aa4Var5.e;
                        if (w94Var != null) {
                            lc4Var2.j(w94Var);
                        }
                        f8 = fMin / 1000.0f;
                        fA = ya4Var.e().a() * f8;
                        if (ya4Var.p() != null) {
                            fC2 = ya4Var.p().c() * f8;
                            fC = ya4Var.p().k.q0(ci0.e1, 0.0f);
                        } else {
                            float fC6 = c(ya4Var, hy5.n.codePointAt(0));
                            fC = c(ya4Var, "y".codePointAt(0)) - c(ya4Var, "a".codePointAt(0));
                            Log.d(str8, "missing font descriptor - resolved Cap/Descent to " + fC6 + "/" + fC);
                            fC2 = fC6 * f8;
                        }
                        f9 = fC * f8;
                        if (z5) {
                            str6 = str8;
                            if (((rd4) de4Var2).m.p0(ci0.D1, 4096)) {
                                f10 = vc4VarA2.h() - fA;
                            }
                            fE = vc4VarA2.e();
                            if (z5) {
                                vh0Var2 = ((rd4) de4Var2).m;
                                ci0Var = ci0.D1;
                                f12 = f10;
                                if (!vh0Var2.p0(ci0Var, 16777216)) {
                                }
                                if (lc4Var2.n) {
                                    lw.r("Error: You must call beginText() before calling endText.");
                                    return;
                                }
                                lc4Var2.D("ET");
                                lc4Var2.n = false;
                                if (!stack2.isEmpty()) {
                                    stack2.pop();
                                }
                                if (!stack5.isEmpty()) {
                                    stack5.pop();
                                }
                                if (!stack4.isEmpty()) {
                                    stack4.pop();
                                }
                                lc4Var2.D("Q");
                                lc4Var2.close();
                                p64Var2 = e;
                                arrayList5 = arrayList;
                                iIndexOf2 = arrayList5.indexOf(p64Var2);
                                if (iIndexOf2 == -1) {
                                    u95Var.a0(new Object[]{p64Var2}[0]);
                                    byteArrayOutputStream4.write(str4.getBytes(go0.a));
                                } else {
                                    u95Var2 = u95Var;
                                    it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                    while (it3.hasNext()) {
                                        u95Var2.a0(it3.next());
                                    }
                                }
                                byteArrayOutputStream2.close();
                                byte[] byteArray10 = byteArrayOutputStream2.toByteArray();
                                ji0 ji0VarG9 = ((ki0) id4Var.l).G0(null);
                                ji0VarG9.write(byteArray10);
                                ji0VarG9.close();
                                this.b = aa4Var2;
                                de4Var2 = de4Var;
                                z5 = z5;
                                str9 = str9;
                                it7 = it7;
                                str8 = str6;
                                v84Var2 = v84Var;
                            } else {
                                f12 = f10;
                            }
                            if (z) {
                                lc4Var2.m();
                                ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                                if (ei0Var2 != null) {
                                    iH1 = ei0Var2.h0();
                                } else {
                                    iH1 = 0;
                                }
                                if (iH1 != 1) {
                                    fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                    i7 = 1;
                                    if (iH1 == 1) {
                                        fI2 /= f3;
                                    }
                                    lc4Var2.d(fI2, 0.0f);
                                } else {
                                    fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                    i7 = 1;
                                    if (iH1 == 1) {
                                        fI2 /= f3;
                                    }
                                    lc4Var2.d(fI2, 0.0f);
                                }
                                vh0 vh0Var19 = ((xb4) de4Var2).m;
                                listA = pi8.a(i7, vh0Var19.l0(ci0.H3));
                                size2 = listA.size();
                                fH = vc4VarA2.h();
                                iR1 = vh0Var19.r0(ci0.P4, null, 0);
                                fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                                fA3 = ya4Var.e().a();
                                while (i8 < size2) {
                                    if (i8 == iR1) {
                                        fH -= (fQ0 / 1000.0f) * fMin;
                                    } else {
                                        fH -= (fA3 / 1000.0f) * fMin;
                                        if (!lc4Var2.n) {
                                            lw.r("Error: Nested beginText() calls are not allowed.");
                                            return;
                                        } else {
                                            lc4Var2.D("BT");
                                            lc4Var2.n = true;
                                        }
                                    }
                                    lc4Var2.d(vc4VarA2.e(), fH);
                                    lc4Var2.w((String) listA.get(i8));
                                    if (i8 == size2 - 1) {
                                        if (lc4Var2.n) {
                                            lw.r("Error: You must call beginText() before calling endText.");
                                            return;
                                        } else {
                                            lc4Var2.D("ET");
                                            lc4Var2.n = false;
                                        }
                                    }
                                }
                                de4Var = de4Var2;
                            } else {
                                str7 = this.c;
                                if (str7.isEmpty()) {
                                    arrayList3 = new ArrayList(1);
                                    arrayList3.add(new bn4(""));
                                } else {
                                    strArrSplit = str7.replace('\t', ' ').split(str5);
                                    arrayList2 = new ArrayList(strArrSplit.length);
                                    while (i3 < r5) {
                                        if (str15.length() == 0) {
                                            str15 = str9;
                                        }
                                        arrayList2.add(new bn4(str15));
                                    }
                                    arrayList3 = arrayList2;
                                }
                                fA2 = ya4Var.e().a() * f8;
                                fI = vc4VarA2.i();
                                if (de4Var2 instanceof rd4) {
                                }
                                ci0 ci0Var12 = ci0.c4;
                                ei0Var = (ei0) de4Var2.d(ci0Var12);
                                if (ei0Var != null) {
                                    iH0 = ei0Var.h0();
                                } else {
                                    iH0 = 0;
                                }
                                de4Var = de4Var2;
                                iR0 = vh0Var.r0(ci0Var12, null, iH0);
                                iArrY = ps4.y(4);
                                length = iArrY.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        i5 = 1;
                                        break;
                                    }
                                    i5 = iArrY[i4];
                                    iArr = iArrY;
                                    if (gt2.a(i5) == iR0) {
                                        break;
                                        break;
                                    } else {
                                        i4++;
                                        iArrY = iArr;
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    it2 = arrayList3.iterator();
                                    f13 = f12;
                                    z3 = true;
                                    while (it2.hasNext()) {
                                        bn4Var = (bn4) it2.next();
                                        if (z2) {
                                            arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                            f17 = 0.0f;
                                            f18 = 0.0f;
                                            size = 0.0f;
                                            while (r12.hasNext()) {
                                                f19 = fI;
                                                float f316 = fMin;
                                                iX2 = ps4.x(i5);
                                                boolean z10 = z3;
                                                if (iX2 != 1) {
                                                    if (iX2 != 2) {
                                                        f20 = f19 - zm4Var.b;
                                                    } else if (iX2 != 3) {
                                                        f18 = 0.0f;
                                                    } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                        size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                                    }
                                                    f21 = (-f17) + f18 + fE;
                                                    if (arrayListA.indexOf(zm4Var) == 0) {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    } else {
                                                        f13 -= fA2;
                                                        lc4Var2.d(f21, -fA2);
                                                    }
                                                    f17 += f21;
                                                    arrayList4 = zm4Var.a;
                                                    i6 = 0;
                                                    while (r6.hasNext()) {
                                                        f22 = f17;
                                                        float f317 = f13;
                                                        lc4Var2.w(fn4Var.b);
                                                        fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                        if (i6 != arrayList4.size() - 1) {
                                                            lc4Var2.d(fFloatValue + size, 0.0f);
                                                            f23 = f22 + fFloatValue + size;
                                                        } else {
                                                            f23 = f22;
                                                        }
                                                        i6++;
                                                        f17 = f23;
                                                        f13 = f317;
                                                    }
                                                    fMin = f316;
                                                    fI = f19;
                                                    z3 = z10;
                                                } else {
                                                    f20 = (f19 - zm4Var.b) / f3;
                                                }
                                                f18 = f20;
                                                f21 = (-f17) + f18 + fE;
                                                if (arrayListA.indexOf(zm4Var) == 0) {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                } else {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                }
                                                f17 += f21;
                                                arrayList4 = zm4Var.a;
                                                i6 = 0;
                                                while (r6.hasNext()) {
                                                    f22 = f17;
                                                    float f318 = f13;
                                                    lc4Var2.w(fn4Var.b);
                                                    fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                    if (i6 != arrayList4.size() - 1) {
                                                        lc4Var2.d(fFloatValue + size, 0.0f);
                                                        f23 = f22 + fFloatValue + size;
                                                    } else {
                                                        f23 = f22;
                                                    }
                                                    i6++;
                                                    f17 = f23;
                                                    f13 = f318;
                                                }
                                                fMin = f316;
                                                fI = f19;
                                                z3 = z10;
                                            }
                                            f14 = fI;
                                            f15 = fMin;
                                            fE -= f17;
                                            z4 = false;
                                        } else {
                                            f14 = fI;
                                            f15 = fMin;
                                            z4 = z3;
                                            fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                            if (fU >= f14) {
                                                iX = ps4.x(i5);
                                                if (iX != 1) {
                                                    f16 = (f14 - fU) / f3;
                                                } else if (iX != 2) {
                                                    f16 = f14 - fU;
                                                }
                                                lc4Var2.d(f16 + fE, f13);
                                                lc4Var2.w(bn4Var.a);
                                            }
                                            f16 = 0.0f;
                                            lc4Var2.d(f16 + fE, f13);
                                            lc4Var2.w(bn4Var.a);
                                        }
                                        it2 = it2;
                                        fMin = f15;
                                        fI = f14;
                                        z3 = z4;
                                    }
                                }
                            }
                            if (lc4Var2.n) {
                                lw.r("Error: You must call beginText() before calling endText.");
                                return;
                            }
                            lc4Var2.D("ET");
                            lc4Var2.n = false;
                            if (!stack2.isEmpty()) {
                                stack2.pop();
                            }
                            if (!stack5.isEmpty()) {
                                stack5.pop();
                            }
                            if (!stack4.isEmpty()) {
                                stack4.pop();
                            }
                            lc4Var2.D("Q");
                            lc4Var2.close();
                            p64Var2 = e;
                            arrayList5 = arrayList;
                            iIndexOf2 = arrayList5.indexOf(p64Var2);
                            if (iIndexOf2 == -1) {
                                u95Var.a0(new Object[]{p64Var2}[0]);
                                byteArrayOutputStream4.write(str4.getBytes(go0.a));
                            } else {
                                u95Var2 = u95Var;
                                it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                while (it3.hasNext()) {
                                    u95Var2.a0(it3.next());
                                }
                            }
                            byteArrayOutputStream2.close();
                            byte[] byteArray11 = byteArrayOutputStream2.toByteArray();
                            ji0 ji0VarG10 = ((ki0) id4Var.l).G0(null);
                            ji0VarG10.write(byteArray11);
                            ji0VarG10.close();
                            this.b = aa4Var2;
                            de4Var2 = de4Var;
                            z5 = z5;
                            str9 = str9;
                            it7 = it7;
                            str8 = str6;
                            v84Var2 = v84Var;
                        } else {
                            str6 = str8;
                        }
                        if (fC2 > vc4VarA.d()) {
                            f10 = vc4VarA.f() + (-f9);
                        } else {
                            f10 = vc4VarA.f() + ((vc4VarA.d() - fC2) / f3);
                            f11 = -f9;
                            if (f10 - vc4VarA.f() < f11) {
                                f10 = Math.min(vc4VarA2.f() + f11, Math.max(f10, (vc4VarA2.d() - vc4VarA2.f()) - fC2));
                            }
                        }
                        fE = vc4VarA2.e();
                        if (z5) {
                            vh0Var2 = ((rd4) de4Var2).m;
                            ci0Var = ci0.D1;
                            f12 = f10;
                            if (!vh0Var2.p0(ci0Var, 16777216)) {
                            }
                            if (lc4Var2.n) {
                                lw.r("Error: You must call beginText() before calling endText.");
                                return;
                            }
                            lc4Var2.D("ET");
                            lc4Var2.n = false;
                            if (!stack2.isEmpty()) {
                                stack2.pop();
                            }
                            if (!stack5.isEmpty()) {
                                stack5.pop();
                            }
                            if (!stack4.isEmpty()) {
                                stack4.pop();
                            }
                            lc4Var2.D("Q");
                            lc4Var2.close();
                            p64Var2 = e;
                            arrayList5 = arrayList;
                            iIndexOf2 = arrayList5.indexOf(p64Var2);
                            if (iIndexOf2 == -1) {
                                u95Var.a0(new Object[]{p64Var2}[0]);
                                byteArrayOutputStream4.write(str4.getBytes(go0.a));
                            } else {
                                u95Var2 = u95Var;
                                it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                while (it3.hasNext()) {
                                    u95Var2.a0(it3.next());
                                }
                            }
                            byteArrayOutputStream2.close();
                            byte[] byteArray12 = byteArrayOutputStream2.toByteArray();
                            ji0 ji0VarG11 = ((ki0) id4Var.l).G0(null);
                            ji0VarG11.write(byteArray12);
                            ji0VarG11.close();
                            this.b = aa4Var2;
                            de4Var2 = de4Var;
                            z5 = z5;
                            str9 = str9;
                            it7 = it7;
                            str8 = str6;
                            v84Var2 = v84Var;
                        } else {
                            f12 = f10;
                        }
                        if (z) {
                            lc4Var2.m();
                            ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                            if (ei0Var2 != null) {
                                iH1 = ei0Var2.h0();
                            } else {
                                iH1 = 0;
                            }
                            if (iH1 != 1) {
                                fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                i7 = 1;
                                if (iH1 == 1) {
                                    fI2 /= f3;
                                }
                                lc4Var2.d(fI2, 0.0f);
                            } else {
                                fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                i7 = 1;
                                if (iH1 == 1) {
                                    fI2 /= f3;
                                }
                                lc4Var2.d(fI2, 0.0f);
                            }
                            vh0 vh0Var110 = ((xb4) de4Var2).m;
                            listA = pi8.a(i7, vh0Var110.l0(ci0.H3));
                            size2 = listA.size();
                            fH = vc4VarA2.h();
                            iR1 = vh0Var110.r0(ci0.P4, null, 0);
                            fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                            fA3 = ya4Var.e().a();
                            while (i8 < size2) {
                                if (i8 == iR1) {
                                    fH -= (fQ0 / 1000.0f) * fMin;
                                } else {
                                    fH -= (fA3 / 1000.0f) * fMin;
                                    if (!lc4Var2.n) {
                                        lw.r("Error: Nested beginText() calls are not allowed.");
                                        return;
                                    } else {
                                        lc4Var2.D("BT");
                                        lc4Var2.n = true;
                                    }
                                }
                                lc4Var2.d(vc4VarA2.e(), fH);
                                lc4Var2.w((String) listA.get(i8));
                                if (i8 == size2 - 1) {
                                    if (lc4Var2.n) {
                                        lw.r("Error: You must call beginText() before calling endText.");
                                        return;
                                    } else {
                                        lc4Var2.D("ET");
                                        lc4Var2.n = false;
                                    }
                                }
                            }
                            de4Var = de4Var2;
                        } else {
                            str7 = this.c;
                            if (str7.isEmpty()) {
                                arrayList3 = new ArrayList(1);
                                arrayList3.add(new bn4(""));
                            } else {
                                strArrSplit = str7.replace('\t', ' ').split(str5);
                                arrayList2 = new ArrayList(strArrSplit.length);
                                while (i3 < r5) {
                                    if (str15.length() == 0) {
                                        str15 = str9;
                                    }
                                    arrayList2.add(new bn4(str15));
                                }
                                arrayList3 = arrayList2;
                            }
                            fA2 = ya4Var.e().a() * f8;
                            fI = vc4VarA2.i();
                            if (de4Var2 instanceof rd4) {
                            }
                            ci0 ci0Var13 = ci0.c4;
                            ei0Var = (ei0) de4Var2.d(ci0Var13);
                            if (ei0Var != null) {
                                iH0 = ei0Var.h0();
                            } else {
                                iH0 = 0;
                            }
                            de4Var = de4Var2;
                            iR0 = vh0Var.r0(ci0Var13, null, iH0);
                            iArrY = ps4.y(4);
                            length = iArrY.length;
                            i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    i5 = 1;
                                    break;
                                }
                                i5 = iArrY[i4];
                                iArr = iArrY;
                                if (gt2.a(i5) == iR0) {
                                    break;
                                    break;
                                } else {
                                    i4++;
                                    iArrY = iArr;
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                it2 = arrayList3.iterator();
                                f13 = f12;
                                z3 = true;
                                while (it2.hasNext()) {
                                    bn4Var = (bn4) it2.next();
                                    if (z2) {
                                        arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                        f17 = 0.0f;
                                        f18 = 0.0f;
                                        size = 0.0f;
                                        while (r12.hasNext()) {
                                            f19 = fI;
                                            float f319 = fMin;
                                            iX2 = ps4.x(i5);
                                            boolean z11 = z3;
                                            if (iX2 != 1) {
                                                if (iX2 != 2) {
                                                    f20 = f19 - zm4Var.b;
                                                } else if (iX2 != 3) {
                                                    f18 = 0.0f;
                                                } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                    size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                                }
                                                f21 = (-f17) + f18 + fE;
                                                if (arrayListA.indexOf(zm4Var) == 0) {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                } else {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                }
                                                f17 += f21;
                                                arrayList4 = zm4Var.a;
                                                i6 = 0;
                                                while (r6.hasNext()) {
                                                    f22 = f17;
                                                    float f3110 = f13;
                                                    lc4Var2.w(fn4Var.b);
                                                    fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                    if (i6 != arrayList4.size() - 1) {
                                                        lc4Var2.d(fFloatValue + size, 0.0f);
                                                        f23 = f22 + fFloatValue + size;
                                                    } else {
                                                        f23 = f22;
                                                    }
                                                    i6++;
                                                    f17 = f23;
                                                    f13 = f3110;
                                                }
                                                fMin = f319;
                                                fI = f19;
                                                z3 = z11;
                                            } else {
                                                f20 = (f19 - zm4Var.b) / f3;
                                            }
                                            f18 = f20;
                                            f21 = (-f17) + f18 + fE;
                                            if (arrayListA.indexOf(zm4Var) == 0) {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            } else {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            }
                                            f17 += f21;
                                            arrayList4 = zm4Var.a;
                                            i6 = 0;
                                            while (r6.hasNext()) {
                                                f22 = f17;
                                                float f3111 = f13;
                                                lc4Var2.w(fn4Var.b);
                                                fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                if (i6 != arrayList4.size() - 1) {
                                                    lc4Var2.d(fFloatValue + size, 0.0f);
                                                    f23 = f22 + fFloatValue + size;
                                                } else {
                                                    f23 = f22;
                                                }
                                                i6++;
                                                f17 = f23;
                                                f13 = f3111;
                                            }
                                            fMin = f319;
                                            fI = f19;
                                            z3 = z11;
                                        }
                                        f14 = fI;
                                        f15 = fMin;
                                        fE -= f17;
                                        z4 = false;
                                    } else {
                                        f14 = fI;
                                        f15 = fMin;
                                        z4 = z3;
                                        fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                        if (fU >= f14) {
                                            iX = ps4.x(i5);
                                            if (iX != 1) {
                                                f16 = (f14 - fU) / f3;
                                            } else if (iX != 2) {
                                                f16 = f14 - fU;
                                            }
                                            lc4Var2.d(f16 + fE, f13);
                                            lc4Var2.w(bn4Var.a);
                                        }
                                        f16 = 0.0f;
                                        lc4Var2.d(f16 + fE, f13);
                                        lc4Var2.w(bn4Var.a);
                                    }
                                    it2 = it2;
                                    fMin = f15;
                                    fI = f14;
                                    z3 = z4;
                                }
                            }
                        }
                        if (lc4Var2.n) {
                            lw.r("Error: You must call beginText() before calling endText.");
                            return;
                        }
                        lc4Var2.D("ET");
                        lc4Var2.n = false;
                        if (!stack2.isEmpty()) {
                            stack2.pop();
                        }
                        if (!stack5.isEmpty()) {
                            stack5.pop();
                        }
                        if (!stack4.isEmpty()) {
                            stack4.pop();
                        }
                        lc4Var2.D("Q");
                        lc4Var2.close();
                        p64Var2 = e;
                        arrayList5 = arrayList;
                        iIndexOf2 = arrayList5.indexOf(p64Var2);
                        if (iIndexOf2 == -1) {
                            u95Var.a0(new Object[]{p64Var2}[0]);
                            byteArrayOutputStream4.write(str4.getBytes(go0.a));
                        } else {
                            u95Var2 = u95Var;
                            it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                            while (it3.hasNext()) {
                                u95Var2.a0(it3.next());
                            }
                        }
                        byteArrayOutputStream2.close();
                        byte[] byteArray13 = byteArrayOutputStream2.toByteArray();
                        ji0 ji0VarG12 = ((ki0) id4Var.l).G0(null);
                        ji0VarG12.write(byteArray13);
                        ji0VarG12.close();
                        this.b = aa4Var2;
                        de4Var2 = de4Var;
                        z5 = z5;
                        str9 = str9;
                        it7 = it7;
                        str8 = str6;
                        v84Var2 = v84Var;
                    } else {
                        f3 = 2.0f;
                        f4 = 1.0f;
                    }
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    lc4Var = new lc4((ga4) v84Var2.m, l94VarC, byteArrayOutputStream);
                    if (j94Var != null) {
                        w94VarD = j94Var.d(ci0.U);
                        if (w94VarD != null) {
                            lc4Var.j(w94VarD);
                            vc4 vc4VarB5 = b(i94Var, l94VarC);
                            str2 = "Error: fill is not allowed within a text block.";
                            lc4Var.a(vc4VarB5.e(), vc4VarB5.f(), vc4VarB5.i(), vc4VarB5.d());
                            if (!lc4Var.n) {
                                lw.r(str2);
                                return;
                            }
                            lc4Var.D("f");
                        } else {
                            str2 = "Error: fill is not allowed within a text block.";
                        }
                        w94VarD2 = j94Var.d(ci0.S);
                        if (w94VarD2 != null) {
                            x94Var = w94VarD2.c;
                            stack = lc4Var.q;
                            if (stack.isEmpty()) {
                                ci0VarF0 = x94Var instanceof da4 ? ci0.f0(x94Var.f()) : ci0.f0(x94Var.f());
                                ci0VarF0.g0(lc4Var.l);
                                lc4Var.l.write(32);
                                lc4Var.D("CS");
                                if (stack.isEmpty()) {
                                    stack.add(x94Var);
                                } else {
                                    stack.setElementAt(x94Var, stack.size() - 1);
                                }
                            } else {
                                if (x94Var instanceof da4) {
                                }
                                ci0VarF0.g0(lc4Var.l);
                                lc4Var.l.write(32);
                                lc4Var.D("CS");
                                if (stack.isEmpty()) {
                                    stack.add(x94Var);
                                } else {
                                    stack.setElementAt(x94Var, stack.size() - 1);
                                }
                            }
                            while (i2 < r7) {
                                lc4Var.x(f39);
                            }
                            lc4Var.D("SC");
                            fK = f4;
                        } else {
                            w94VarD2 = w94VarD2;
                            fK = 0.0f;
                        }
                        j94VarO = i94Var.o();
                        if (j94VarO != null) {
                            f5 = 0.0f;
                            if (j94VarO.k() > 0.0f) {
                                fK = j94VarO.k();
                            }
                        } else {
                            f5 = 0.0f;
                        }
                        if (fK > f5) {
                            if (fK != f4) {
                                lc4Var.x(fK);
                                lc4Var.D("w");
                            }
                            vc4 vc4VarA8 = a(b(i94Var, l94VarC), Math.max(0.5f, fK / f3));
                            lc4Var.a(vc4VarA8.e(), vc4VarA8.f(), vc4VarA8.i(), vc4VarA8.d());
                            if (!lc4Var.n) {
                                lw.r("Error: closeAndStroke is not allowed within a text block.");
                                return;
                            }
                            lc4Var.D("s");
                        }
                    } else {
                        str2 = "Error: fill is not allowed within a text block.";
                        byteArrayOutputStream = byteArrayOutputStream;
                    }
                    lc4Var.close();
                    byteArrayOutputStream.close();
                    byte[] byteArray14 = byteArrayOutputStream.toByteArray();
                    ji0 ji0VarG13 = ((ki0) id4Var.l).G0(null);
                    ji0VarG13.write(byteArray14);
                    ji0VarG13.close();
                    aa4Var = this.b;
                    aa4Var.getClass();
                    wc4VarF = l94VarC.f();
                    if (wc4VarF == null) {
                        wc4VarF = new wc4();
                        ((ki0) id4Var.l).A0(ci0.k4, wc4VarF);
                    }
                    if (wc4VarF.g(aa4Var.b) == null) {
                        ci0 ci0Var14 = aa4Var.b;
                        ya4 ya4Var6 = aa4Var.c;
                        ci0Var2 = ci0.M1;
                        vh0Var3 = wc4VarF.k;
                        vh0VarI0 = vh0Var3.i0(ci0Var2);
                        if (vh0VarI0 == null) {
                            vh0VarI0 = new vh0();
                            vh0Var3.z0(ci0Var2, vh0VarI0);
                        }
                        vh0VarI0.A0(ci0Var14, ya4Var6);
                    }
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                    u95Var = new u95((Object) byteArrayOutputStream2, (byte) 1);
                    byteArrayOutputStream3 = (ByteArrayOutputStream) u95Var.l;
                    oa4Var = new oa4(l94VarC);
                    while (true) {
                        objW = oa4Var.w();
                        arrayList = oa4Var.e;
                        if (objW != null) {
                            break;
                            break;
                        }
                        arrayList.add(objW);
                    }
                    p64Var = d;
                    iIndexOf = arrayList.indexOf(p64Var);
                    String str110 = "\n";
                    if (iIndexOf == -1) {
                        it6 = arrayList.iterator();
                        while (it6.hasNext()) {
                            u95Var.a0(it6.next());
                        }
                        objArr = new Object[]{ci0.Y4, p64Var};
                        while (i12 < 2) {
                            u95Var.a0(objArr[i12]);
                        }
                        byteArrayOutputStream3.write("\n".getBytes(go0.a));
                    } else {
                        it = arrayList.subList(0, iIndexOf + 1).iterator();
                        while (it.hasNext()) {
                            u95Var.a0(it.next());
                        }
                    }
                    lc4Var2 = new lc4((ga4) v84Var2.m, l94VarC, byteArrayOutputStream2);
                    vc4 vc4VarB6 = b(i94Var, l94VarC);
                    if (i94Var.o() != null) {
                        fK2 = i94Var.o().k();
                    } else {
                        fK2 = 0.0f;
                    }
                    v84Var = v84Var2;
                    float f212 = f4;
                    vc4VarA = a(vc4VarB6, Math.max(f212, fK2));
                    vc4VarA2 = a(vc4VarA, Math.max(f212, fK2));
                    if (lc4Var2.n) {
                        Log.w(str8, "Saving the graphics state is not allowed within text objects.");
                    }
                    stack2 = lc4Var2.o;
                    if (!stack2.isEmpty()) {
                        stack2.push(stack2.peek());
                    }
                    stack3 = lc4Var2.q;
                    if (!stack3.isEmpty()) {
                        stack3.push(stack3.peek());
                    }
                    stack4 = lc4Var2.p;
                    if (!stack4.isEmpty()) {
                        stack4.push(stack4.peek());
                    }
                    lc4Var2.D("q");
                    l94Var = l94VarC;
                    lc4Var2.a(vc4VarA.e(), vc4VarA.f(), vc4VarA.i(), vc4VarA.d());
                    if (!lc4Var2.n) {
                        lw.r("Error: clip is not allowed within a text block.");
                        return;
                    }
                    lc4Var2.D("W");
                    lc4Var2.D("n");
                    ya4Var = this.b.c;
                    if (ya4Var != null) {
                        lw.n("font is null, check whether /DA entry is incomplete or incorrect");
                        return;
                    }
                    if (ya4Var.getName().contains("+")) {
                        Log.w(str8, "Font '" + this.b.b.k + "' of field '" + de4Var2.c() + "' contains subsetted font '" + ya4Var.getName() + "'");
                        Log.w(str8, "This may bring trouble with PDField.setValue(), PDAcroForm.flatten() or PDAcroForm.refreshAppearances()");
                        Log.w(str8, "You should replace this font with a non-subsetted font:");
                        Log.w(str8, "PDFont font = PDType0Font.load(doc, new FileInputStream(fontfile), false);");
                        StringBuilder sb4 = new StringBuilder("acroForm.getDefaultResources().put(COSName.getPDFName(\"");
                        sb4.append(this.b.b.k);
                        sb4.append("\", font);");
                        Log.w(str8, sb4.toString());
                    }
                    f6 = this.b.d;
                    str3 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                    if (f6 == 0.0f) {
                        byteArrayOutputStream4 = byteArrayOutputStream3;
                        str4 = "\n";
                        stack5 = stack3;
                        fMin = f6;
                    } else {
                        byteArrayOutputStream4 = byteArrayOutputStream3;
                        str4 = "\n";
                        stack5 = stack3;
                        fMin = f6;
                    }
                    z = de4Var2 instanceof xb4;
                    if (z) {
                        xb4 xb4Var4 = (xb4) de4Var2;
                        vh0 vh0Var111 = xb4Var4.m;
                        th0VarL1 = vh0Var111.l0(ci0.j2);
                        if (th0VarL1 != null) {
                            rh0Var = (rh0) th0VarL1;
                            arrayList7 = new ArrayList();
                            while (i11 < rh0Var.k.size()) {
                                if (rh0Var.g0(i11) instanceof fi0) {
                                    th0VarG0 = ((fi0) rh0Var.g0(i11)).k;
                                } else {
                                    th0VarG0 = rh0Var.g0(i11);
                                }
                                arrayList7.add(Integer.valueOf(((ei0) th0VarG0).h0()));
                            }
                            arrayList6 = new sh0(arrayList7, rh0Var);
                        } else {
                            arrayList6 = Collections.EMPTY_LIST;
                        }
                        listG = xb4Var4.g();
                        listA2 = pi8.a(0, vh0Var111.l0(ci0.H3));
                        if (!listG.isEmpty()) {
                            arrayList6 = new ArrayList(listG.size());
                            it5 = listG.iterator();
                            while (it5.hasNext()) {
                                arrayList6.add(Integer.valueOf(listA2.indexOf((String) it5.next())));
                            }
                        }
                        iR2 = vh0Var111.r0(ci0.P4, null, 0);
                        float fA7 = (ya4Var.e().a() * fMin) / 1000.0f;
                        vc4 vc4VarA9 = a(l94Var.d(), 1.0f);
                        it4 = arrayList6.iterator();
                        while (it4.hasNext()) {
                            int iIntValue4 = ((Integer) it4.next()).intValue();
                            float[] fArr4 = f;
                            f25 = fArr4[0];
                            Iterator it12 = it4;
                            f26 = fArr4[1];
                            int i111 = iR2;
                            f27 = fArr4[2];
                            String str111 = str3;
                            vh0 vh0Var112 = vh0Var6;
                            if (lc4.b(f25)) {
                            }
                            lw.n("Parameters must be within 0..1, but are ".concat(String.format("(%.2f,%.2f,%.2f)", Float.valueOf(f25), Float.valueOf(f26), Float.valueOf(f27))));
                            return;
                        }
                        str5 = str3;
                        vh0Var = vh0Var6;
                        lc4Var2.m();
                    } else {
                        arrayList = arrayList;
                        u95Var = u95Var;
                        str5 = "\\r\\n|\\n|\\r|\\u2028|\\u2029";
                        vh0Var = vh0Var6;
                    }
                    if (!lc4Var2.n) {
                        lw.r("Error: Nested beginText() calls are not allowed.");
                        return;
                    }
                    lc4Var2.D("BT");
                    lc4Var2.n = true;
                    aa4 aa4Var6 = this.b;
                    f7 = aa4Var6.d;
                    if (f7 == 0.0f) {
                        f7 = fMin;
                    }
                    ya4Var2 = aa4Var6.c;
                    if (stack2.isEmpty()) {
                        stack2.add(ya4Var2);
                    } else {
                        stack2.setElementAt(ya4Var2, stack2.size() - 1);
                    }
                    if (ya4Var2.F()) {
                        lc4Var2.k.n.add(ya4Var2);
                    }
                    wc4 wc4Var5 = lc4Var2.m;
                    wc4Var5.getClass();
                    wc4Var5.c(ci0.M1, "F", ya4Var2).g0(lc4Var2.l);
                    lc4Var2.l.write(32);
                    lc4Var2.x(f7);
                    lc4Var2.D("Tf");
                    w94Var = aa4Var6.e;
                    if (w94Var != null) {
                        lc4Var2.j(w94Var);
                    }
                    f8 = fMin / 1000.0f;
                    fA = ya4Var.e().a() * f8;
                    if (ya4Var.p() != null) {
                        fC2 = ya4Var.p().c() * f8;
                        fC = ya4Var.p().k.q0(ci0.e1, 0.0f);
                    } else {
                        float fC7 = c(ya4Var, hy5.n.codePointAt(0));
                        fC = c(ya4Var, "y".codePointAt(0)) - c(ya4Var, "a".codePointAt(0));
                        Log.d(str8, "missing font descriptor - resolved Cap/Descent to " + fC7 + "/" + fC);
                        fC2 = fC7 * f8;
                    }
                    f9 = fC * f8;
                    if (z5) {
                        str6 = str8;
                        if (((rd4) de4Var2).m.p0(ci0.D1, 4096)) {
                            f10 = vc4VarA2.h() - fA;
                        }
                        fE = vc4VarA2.e();
                        if (z5) {
                            vh0Var2 = ((rd4) de4Var2).m;
                            ci0Var = ci0.D1;
                            f12 = f10;
                            if (!vh0Var2.p0(ci0Var, 16777216)) {
                            }
                            if (lc4Var2.n) {
                                lw.r("Error: You must call beginText() before calling endText.");
                                return;
                            }
                            lc4Var2.D("ET");
                            lc4Var2.n = false;
                            if (!stack2.isEmpty()) {
                                stack2.pop();
                            }
                            if (!stack5.isEmpty()) {
                                stack5.pop();
                            }
                            if (!stack4.isEmpty()) {
                                stack4.pop();
                            }
                            lc4Var2.D("Q");
                            lc4Var2.close();
                            p64Var2 = e;
                            arrayList5 = arrayList;
                            iIndexOf2 = arrayList5.indexOf(p64Var2);
                            if (iIndexOf2 == -1) {
                                u95Var.a0(new Object[]{p64Var2}[0]);
                                byteArrayOutputStream4.write(str4.getBytes(go0.a));
                            } else {
                                u95Var2 = u95Var;
                                it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                                while (it3.hasNext()) {
                                    u95Var2.a0(it3.next());
                                }
                            }
                            byteArrayOutputStream2.close();
                            byte[] byteArray15 = byteArrayOutputStream2.toByteArray();
                            ji0 ji0VarG14 = ((ki0) id4Var.l).G0(null);
                            ji0VarG14.write(byteArray15);
                            ji0VarG14.close();
                            this.b = aa4Var2;
                            de4Var2 = de4Var;
                            z5 = z5;
                            str9 = str9;
                            it7 = it7;
                            str8 = str6;
                            v84Var2 = v84Var;
                        } else {
                            f12 = f10;
                        }
                        if (z) {
                            lc4Var2.m();
                            ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                            if (ei0Var2 != null) {
                                iH1 = ei0Var2.h0();
                            } else {
                                iH1 = 0;
                            }
                            if (iH1 != 1) {
                                fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                i7 = 1;
                                if (iH1 == 1) {
                                    fI2 /= f3;
                                }
                                lc4Var2.d(fI2, 0.0f);
                            } else {
                                fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                                i7 = 1;
                                if (iH1 == 1) {
                                    fI2 /= f3;
                                }
                                lc4Var2.d(fI2, 0.0f);
                            }
                            vh0 vh0Var113 = ((xb4) de4Var2).m;
                            listA = pi8.a(i7, vh0Var113.l0(ci0.H3));
                            size2 = listA.size();
                            fH = vc4VarA2.h();
                            iR1 = vh0Var113.r0(ci0.P4, null, 0);
                            fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                            fA3 = ya4Var.e().a();
                            while (i8 < size2) {
                                if (i8 == iR1) {
                                    fH -= (fQ0 / 1000.0f) * fMin;
                                } else {
                                    fH -= (fA3 / 1000.0f) * fMin;
                                    if (!lc4Var2.n) {
                                        lw.r("Error: Nested beginText() calls are not allowed.");
                                        return;
                                    } else {
                                        lc4Var2.D("BT");
                                        lc4Var2.n = true;
                                    }
                                }
                                lc4Var2.d(vc4VarA2.e(), fH);
                                lc4Var2.w((String) listA.get(i8));
                                if (i8 == size2 - 1) {
                                    if (lc4Var2.n) {
                                        lw.r("Error: You must call beginText() before calling endText.");
                                        return;
                                    } else {
                                        lc4Var2.D("ET");
                                        lc4Var2.n = false;
                                    }
                                }
                            }
                            de4Var = de4Var2;
                        } else {
                            str7 = this.c;
                            if (str7.isEmpty()) {
                                arrayList3 = new ArrayList(1);
                                arrayList3.add(new bn4(""));
                            } else {
                                strArrSplit = str7.replace('\t', ' ').split(str5);
                                arrayList2 = new ArrayList(strArrSplit.length);
                                while (i3 < r5) {
                                    if (str15.length() == 0) {
                                        str15 = str9;
                                    }
                                    arrayList2.add(new bn4(str15));
                                }
                                arrayList3 = arrayList2;
                            }
                            fA2 = ya4Var.e().a() * f8;
                            fI = vc4VarA2.i();
                            if (de4Var2 instanceof rd4) {
                            }
                            ci0 ci0Var15 = ci0.c4;
                            ei0Var = (ei0) de4Var2.d(ci0Var15);
                            if (ei0Var != null) {
                                iH0 = ei0Var.h0();
                            } else {
                                iH0 = 0;
                            }
                            de4Var = de4Var2;
                            iR0 = vh0Var.r0(ci0Var15, null, iH0);
                            iArrY = ps4.y(4);
                            length = iArrY.length;
                            i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    i5 = 1;
                                    break;
                                }
                                i5 = iArrY[i4];
                                iArr = iArrY;
                                if (gt2.a(i5) == iR0) {
                                    break;
                                    break;
                                } else {
                                    i4++;
                                    iArrY = iArr;
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                it2 = arrayList3.iterator();
                                f13 = f12;
                                z3 = true;
                                while (it2.hasNext()) {
                                    bn4Var = (bn4) it2.next();
                                    if (z2) {
                                        arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                        f17 = 0.0f;
                                        f18 = 0.0f;
                                        size = 0.0f;
                                        while (r12.hasNext()) {
                                            f19 = fI;
                                            float f3112 = fMin;
                                            iX2 = ps4.x(i5);
                                            boolean z12 = z3;
                                            if (iX2 != 1) {
                                                if (iX2 != 2) {
                                                    f20 = f19 - zm4Var.b;
                                                } else if (iX2 != 3) {
                                                    f18 = 0.0f;
                                                } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                    size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                                }
                                                f21 = (-f17) + f18 + fE;
                                                if (arrayListA.indexOf(zm4Var) == 0) {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                } else {
                                                    f13 -= fA2;
                                                    lc4Var2.d(f21, -fA2);
                                                }
                                                f17 += f21;
                                                arrayList4 = zm4Var.a;
                                                i6 = 0;
                                                while (r6.hasNext()) {
                                                    f22 = f17;
                                                    float f3113 = f13;
                                                    lc4Var2.w(fn4Var.b);
                                                    fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                    if (i6 != arrayList4.size() - 1) {
                                                        lc4Var2.d(fFloatValue + size, 0.0f);
                                                        f23 = f22 + fFloatValue + size;
                                                    } else {
                                                        f23 = f22;
                                                    }
                                                    i6++;
                                                    f17 = f23;
                                                    f13 = f3113;
                                                }
                                                fMin = f3112;
                                                fI = f19;
                                                z3 = z12;
                                            } else {
                                                f20 = (f19 - zm4Var.b) / f3;
                                            }
                                            f18 = f20;
                                            f21 = (-f17) + f18 + fE;
                                            if (arrayListA.indexOf(zm4Var) == 0) {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            } else {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            }
                                            f17 += f21;
                                            arrayList4 = zm4Var.a;
                                            i6 = 0;
                                            while (r6.hasNext()) {
                                                f22 = f17;
                                                float f3114 = f13;
                                                lc4Var2.w(fn4Var.b);
                                                fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                if (i6 != arrayList4.size() - 1) {
                                                    lc4Var2.d(fFloatValue + size, 0.0f);
                                                    f23 = f22 + fFloatValue + size;
                                                } else {
                                                    f23 = f22;
                                                }
                                                i6++;
                                                f17 = f23;
                                                f13 = f3114;
                                            }
                                            fMin = f3112;
                                            fI = f19;
                                            z3 = z12;
                                        }
                                        f14 = fI;
                                        f15 = fMin;
                                        fE -= f17;
                                        z4 = false;
                                    } else {
                                        f14 = fI;
                                        f15 = fMin;
                                        z4 = z3;
                                        fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                        if (fU >= f14) {
                                            iX = ps4.x(i5);
                                            if (iX != 1) {
                                                f16 = (f14 - fU) / f3;
                                            } else if (iX != 2) {
                                                f16 = f14 - fU;
                                            }
                                            lc4Var2.d(f16 + fE, f13);
                                            lc4Var2.w(bn4Var.a);
                                        }
                                        f16 = 0.0f;
                                        lc4Var2.d(f16 + fE, f13);
                                        lc4Var2.w(bn4Var.a);
                                    }
                                    it2 = it2;
                                    fMin = f15;
                                    fI = f14;
                                    z3 = z4;
                                }
                            }
                        }
                        if (lc4Var2.n) {
                            lw.r("Error: You must call beginText() before calling endText.");
                            return;
                        }
                        lc4Var2.D("ET");
                        lc4Var2.n = false;
                        if (!stack2.isEmpty()) {
                            stack2.pop();
                        }
                        if (!stack5.isEmpty()) {
                            stack5.pop();
                        }
                        if (!stack4.isEmpty()) {
                            stack4.pop();
                        }
                        lc4Var2.D("Q");
                        lc4Var2.close();
                        p64Var2 = e;
                        arrayList5 = arrayList;
                        iIndexOf2 = arrayList5.indexOf(p64Var2);
                        if (iIndexOf2 == -1) {
                            u95Var.a0(new Object[]{p64Var2}[0]);
                            byteArrayOutputStream4.write(str4.getBytes(go0.a));
                        } else {
                            u95Var2 = u95Var;
                            it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                            while (it3.hasNext()) {
                                u95Var2.a0(it3.next());
                            }
                        }
                        byteArrayOutputStream2.close();
                        byte[] byteArray16 = byteArrayOutputStream2.toByteArray();
                        ji0 ji0VarG15 = ((ki0) id4Var.l).G0(null);
                        ji0VarG15.write(byteArray16);
                        ji0VarG15.close();
                        this.b = aa4Var2;
                        de4Var2 = de4Var;
                        z5 = z5;
                        str9 = str9;
                        it7 = it7;
                        str8 = str6;
                        v84Var2 = v84Var;
                    } else {
                        str6 = str8;
                    }
                    if (fC2 > vc4VarA.d()) {
                        f10 = vc4VarA.f() + (-f9);
                    } else {
                        f10 = vc4VarA.f() + ((vc4VarA.d() - fC2) / f3);
                        f11 = -f9;
                        if (f10 - vc4VarA.f() < f11) {
                            f10 = Math.min(vc4VarA2.f() + f11, Math.max(f10, (vc4VarA2.d() - vc4VarA2.f()) - fC2));
                        }
                    }
                    fE = vc4VarA2.e();
                    if (z5) {
                        vh0Var2 = ((rd4) de4Var2).m;
                        ci0Var = ci0.D1;
                        f12 = f10;
                        if (!vh0Var2.p0(ci0Var, 16777216)) {
                        }
                        if (lc4Var2.n) {
                            lw.r("Error: You must call beginText() before calling endText.");
                            return;
                        }
                        lc4Var2.D("ET");
                        lc4Var2.n = false;
                        if (!stack2.isEmpty()) {
                            stack2.pop();
                        }
                        if (!stack5.isEmpty()) {
                            stack5.pop();
                        }
                        if (!stack4.isEmpty()) {
                            stack4.pop();
                        }
                        lc4Var2.D("Q");
                        lc4Var2.close();
                        p64Var2 = e;
                        arrayList5 = arrayList;
                        iIndexOf2 = arrayList5.indexOf(p64Var2);
                        if (iIndexOf2 == -1) {
                            u95Var.a0(new Object[]{p64Var2}[0]);
                            byteArrayOutputStream4.write(str4.getBytes(go0.a));
                        } else {
                            u95Var2 = u95Var;
                            it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                            while (it3.hasNext()) {
                                u95Var2.a0(it3.next());
                            }
                        }
                        byteArrayOutputStream2.close();
                        byte[] byteArray17 = byteArrayOutputStream2.toByteArray();
                        ji0 ji0VarG16 = ((ki0) id4Var.l).G0(null);
                        ji0VarG16.write(byteArray17);
                        ji0VarG16.close();
                        this.b = aa4Var2;
                        de4Var2 = de4Var;
                        z5 = z5;
                        str9 = str9;
                        it7 = it7;
                        str8 = str6;
                        v84Var2 = v84Var;
                    } else {
                        f12 = f10;
                    }
                    if (z) {
                        lc4Var2.m();
                        ei0Var2 = (ei0) de4Var2.d(ci0.c4);
                        if (ei0Var2 != null) {
                            iH1 = ei0Var2.h0();
                        } else {
                            iH1 = 0;
                        }
                        if (iH1 != 1) {
                            fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                            i7 = 1;
                            if (iH1 == 1) {
                                fI2 /= f3;
                            }
                            lc4Var2.d(fI2, 0.0f);
                        } else {
                            fI2 = (l94Var.d().i() - ((ya4Var.u(this.c) / 1000.0f) * fMin)) - 4.0f;
                            i7 = 1;
                            if (iH1 == 1) {
                                fI2 /= f3;
                            }
                            lc4Var2.d(fI2, 0.0f);
                        }
                        vh0 vh0Var114 = ((xb4) de4Var2).m;
                        listA = pi8.a(i7, vh0Var114.l0(ci0.H3));
                        size2 = listA.size();
                        fH = vc4VarA2.h();
                        iR1 = vh0Var114.r0(ci0.P4, null, 0);
                        fQ0 = ya4Var.p().k.q0(ci0.F, 0.0f);
                        fA3 = ya4Var.e().a();
                        while (i8 < size2) {
                            if (i8 == iR1) {
                                fH -= (fQ0 / 1000.0f) * fMin;
                            } else {
                                fH -= (fA3 / 1000.0f) * fMin;
                                if (!lc4Var2.n) {
                                    lw.r("Error: Nested beginText() calls are not allowed.");
                                    return;
                                } else {
                                    lc4Var2.D("BT");
                                    lc4Var2.n = true;
                                }
                            }
                            lc4Var2.d(vc4VarA2.e(), fH);
                            lc4Var2.w((String) listA.get(i8));
                            if (i8 == size2 - 1) {
                                if (lc4Var2.n) {
                                    lw.r("Error: You must call beginText() before calling endText.");
                                    return;
                                } else {
                                    lc4Var2.D("ET");
                                    lc4Var2.n = false;
                                }
                            }
                        }
                        de4Var = de4Var2;
                    } else {
                        str7 = this.c;
                        if (str7.isEmpty()) {
                            arrayList3 = new ArrayList(1);
                            arrayList3.add(new bn4(""));
                        } else {
                            strArrSplit = str7.replace('\t', ' ').split(str5);
                            arrayList2 = new ArrayList(strArrSplit.length);
                            while (i3 < r5) {
                                if (str15.length() == 0) {
                                    str15 = str9;
                                }
                                arrayList2.add(new bn4(str15));
                            }
                            arrayList3 = arrayList2;
                        }
                        fA2 = ya4Var.e().a() * f8;
                        fI = vc4VarA2.i();
                        if (de4Var2 instanceof rd4) {
                        }
                        ci0 ci0Var16 = ci0.c4;
                        ei0Var = (ei0) de4Var2.d(ci0Var16);
                        if (ei0Var != null) {
                            iH0 = ei0Var.h0();
                        } else {
                            iH0 = 0;
                        }
                        de4Var = de4Var2;
                        iR0 = vh0Var.r0(ci0Var16, null, iH0);
                        iArrY = ps4.y(4);
                        length = iArrY.length;
                        i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                i5 = 1;
                                break;
                            }
                            i5 = iArrY[i4];
                            iArr = iArrY;
                            if (gt2.a(i5) == iR0) {
                                break;
                                break;
                            } else {
                                i4++;
                                iArrY = iArr;
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            it2 = arrayList3.iterator();
                            f13 = f12;
                            z3 = true;
                            while (it2.hasNext()) {
                                bn4Var = (bn4) it2.next();
                                if (z2) {
                                    arrayListA = bn4Var.a(ya4Var, fMin, fI);
                                    f17 = 0.0f;
                                    f18 = 0.0f;
                                    size = 0.0f;
                                    while (r12.hasNext()) {
                                        f19 = fI;
                                        float f3115 = fMin;
                                        iX2 = ps4.x(i5);
                                        boolean z13 = z3;
                                        if (iX2 != 1) {
                                            if (iX2 != 2) {
                                                f20 = f19 - zm4Var.b;
                                            } else if (iX2 != 3) {
                                                f18 = 0.0f;
                                            } else if (arrayListA.indexOf(zm4Var) != arrayListA.size() - 1) {
                                                size = (f19 - zm4Var.b) / (zm4Var.a.size() - 1);
                                            }
                                            f21 = (-f17) + f18 + fE;
                                            if (arrayListA.indexOf(zm4Var) == 0) {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            } else {
                                                f13 -= fA2;
                                                lc4Var2.d(f21, -fA2);
                                            }
                                            f17 += f21;
                                            arrayList4 = zm4Var.a;
                                            i6 = 0;
                                            while (r6.hasNext()) {
                                                f22 = f17;
                                                float f3116 = f13;
                                                lc4Var2.w(fn4Var.b);
                                                fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                                if (i6 != arrayList4.size() - 1) {
                                                    lc4Var2.d(fFloatValue + size, 0.0f);
                                                    f23 = f22 + fFloatValue + size;
                                                } else {
                                                    f23 = f22;
                                                }
                                                i6++;
                                                f17 = f23;
                                                f13 = f3116;
                                            }
                                            fMin = f3115;
                                            fI = f19;
                                            z3 = z13;
                                        } else {
                                            f20 = (f19 - zm4Var.b) / f3;
                                        }
                                        f18 = f20;
                                        f21 = (-f17) + f18 + fE;
                                        if (arrayListA.indexOf(zm4Var) == 0) {
                                            f13 -= fA2;
                                            lc4Var2.d(f21, -fA2);
                                        } else {
                                            f13 -= fA2;
                                            lc4Var2.d(f21, -fA2);
                                        }
                                        f17 += f21;
                                        arrayList4 = zm4Var.a;
                                        i6 = 0;
                                        while (r6.hasNext()) {
                                            f22 = f17;
                                            float f3117 = f13;
                                            lc4Var2.w(fn4Var.b);
                                            fFloatValue = ((Float) fn4Var.a.getIterator().getAttribute(dn4.k)).floatValue();
                                            if (i6 != arrayList4.size() - 1) {
                                                lc4Var2.d(fFloatValue + size, 0.0f);
                                                f23 = f22 + fFloatValue + size;
                                            } else {
                                                f23 = f22;
                                            }
                                            i6++;
                                            f17 = f23;
                                            f13 = f3117;
                                        }
                                        fMin = f3115;
                                        fI = f19;
                                        z3 = z13;
                                    }
                                    f14 = fI;
                                    f15 = fMin;
                                    fE -= f17;
                                    z4 = false;
                                } else {
                                    f14 = fI;
                                    f15 = fMin;
                                    z4 = z3;
                                    fU = (ya4Var.u(bn4Var.a) * f15) / 1000.0f;
                                    if (fU >= f14) {
                                        iX = ps4.x(i5);
                                        if (iX != 1) {
                                            f16 = (f14 - fU) / f3;
                                        } else if (iX != 2) {
                                            f16 = f14 - fU;
                                        }
                                        lc4Var2.d(f16 + fE, f13);
                                        lc4Var2.w(bn4Var.a);
                                    }
                                    f16 = 0.0f;
                                    lc4Var2.d(f16 + fE, f13);
                                    lc4Var2.w(bn4Var.a);
                                }
                                it2 = it2;
                                fMin = f15;
                                fI = f14;
                                z3 = z4;
                            }
                        }
                    }
                    if (lc4Var2.n) {
                        lw.r("Error: You must call beginText() before calling endText.");
                        return;
                    }
                    lc4Var2.D("ET");
                    lc4Var2.n = false;
                    if (!stack2.isEmpty()) {
                        stack2.pop();
                    }
                    if (!stack5.isEmpty()) {
                        stack5.pop();
                    }
                    if (!stack4.isEmpty()) {
                        stack4.pop();
                    }
                    lc4Var2.D("Q");
                    lc4Var2.close();
                    p64Var2 = e;
                    arrayList5 = arrayList;
                    iIndexOf2 = arrayList5.indexOf(p64Var2);
                    if (iIndexOf2 == -1) {
                        u95Var.a0(new Object[]{p64Var2}[0]);
                        byteArrayOutputStream4.write(str4.getBytes(go0.a));
                    } else {
                        u95Var2 = u95Var;
                        it3 = arrayList5.subList(iIndexOf2, arrayList5.size()).iterator();
                        while (it3.hasNext()) {
                            u95Var2.a0(it3.next());
                        }
                    }
                    byteArrayOutputStream2.close();
                    byte[] byteArray18 = byteArrayOutputStream2.toByteArray();
                    ji0 ji0VarG17 = ((ki0) id4Var.l).G0(null);
                    ji0VarG17.write(byteArray18);
                    ji0VarG17.close();
                    this.b = aa4Var2;
                    de4Var2 = de4Var;
                    z5 = z5;
                    str9 = str9;
                    it7 = it7;
                    str8 = str6;
                    v84Var2 = v84Var;
                }
            }
        }
    }
}
