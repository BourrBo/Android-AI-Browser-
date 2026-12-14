package com.aibrowser.runtime;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zd extends t2 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final dt3 X;
    public final et3 A;
    public final ax5 B;
    public final ax5 C;
    public int D;
    public Integer E;
    public final gx F;
    public final rd0 G;
    public boolean H;
    public wd I;
    public et3 J;
    public final ft3 K;
    public final ct3 L;
    public final ct3 M;
    public final String N;
    public final String O;
    public final kr P;
    public final et3 Q;
    public om5 R;
    public boolean S;
    public final ct3 T;
    public final j0 U;
    public final ArrayList V;
    public final td W;
    public final sd n;
    public int o = Integer.MIN_VALUE;
    public final td p = new td(this, 0);
    public final AccessibilityManager q;
    public long r;
    public List s;
    public final vd t;
    public int u;
    public int v;
    public l3 w;
    public l3 x;
    public boolean y;
    public final et3 z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        dt3 dt3Var = sn2.a;
        dt3 dt3Var2 = new dt3(32);
        int i = dt3Var2.b;
        if (i < 0) {
            yn7.g("");
            throw null;
        }
        int i2 = i + 32;
        dt3Var2.b(i2);
        int[] iArr2 = dt3Var2.a;
        int i3 = dt3Var2.b;
        if (i != i3) {
            ix.v0(i2, i, i3, iArr2, iArr2);
        }
        ix.z0(i, 0, 12, iArr, iArr2);
        dt3Var2.b += 32;
        X = dt3Var2;
    }

    public zd(sd sdVar) {
        this.n = sdVar;
        Object systemService = sdVar.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.q = (AccessibilityManager) systemService;
        this.r = 100L;
        new Handler(Looper.getMainLooper());
        this.t = new vd(this);
        this.u = Integer.MIN_VALUE;
        this.v = Integer.MIN_VALUE;
        this.z = new et3();
        this.A = new et3();
        this.B = new ax5(0);
        this.C = new ax5(0);
        this.D = -1;
        this.F = new gx(0);
        this.G = qp2.h(1, 6, null);
        this.H = true;
        et3 et3Var = un2.a;
        et3Var.getClass();
        this.J = et3Var;
        this.K = new ft3();
        this.L = new ct3();
        this.M = new ct3();
        this.N = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.O = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.P = new kr((byte) 17);
        this.Q = new et3();
        this.R = new om5(sdVar.getSemanticsOwner().a(), et3Var);
        int i = pn2.a;
        this.T = new ct3();
        sdVar.addOnAttachStateChangeListener(this);
        this.U = new j0(this, (byte) 2);
        this.V = new ArrayList();
        this.W = new td(this, (byte) 1);
    }

    public static Rect G(qu2 qu2Var, float f, float f2) {
        if (!(qu2Var instanceof g74) && !(qu2Var instanceof h74)) {
            return null;
        }
        c15 c15VarR = qu2Var.r();
        return new Rect((int) (c15VarR.a + f), (int) (c15VarR.b + f2), (int) (c15VarR.c + f), (int) (c15VarR.d + f2));
    }

    public static float[] I(qu2 qu2Var) {
        if (!(qu2Var instanceof h74)) {
            return null;
        }
        y95 y95Var = ((h74) qu2Var).b;
        long j = y95Var.h;
        long j2 = y95Var.g;
        long j3 = y95Var.f;
        long j4 = y95Var.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region J(qu2 qu2Var, float f, float f2) {
        if (qu2Var instanceof f74) {
            f74 f74Var = (f74) qu2Var;
            c15 c15VarJ = f74Var.r().j(f, f2);
            Region region = new Region(new Rect((int) (c15VarJ.a + 0.0f), (int) (c15VarJ.b + 0.0f), (int) (c15VarJ.c + 0.0f), (int) (c15VarJ.d + 0.0f)));
            Region region2 = new Region();
            gh ghVar = f74Var.b;
            if (ghVar instanceof gh) {
                Path pathE = ghVar.e();
                pathE.offset(f, f2);
                region2.setPath(pathE, region);
                return region2;
            }
            lw.w("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence K(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String o(nm5 nm5Var) {
        an anVar;
        if (nm5Var != null) {
            hm5 hm5Var = nm5Var.d;
            du3 du3Var = hm5Var.k;
            tm5 tm5Var = rm5.a;
            if (du3Var.c(tm5Var)) {
                return bg3.a((List) hm5Var.b(tm5Var), ",", null, 62);
            }
            tm5 tm5Var2 = rm5.G;
            if (du3Var.c(tm5Var2)) {
                Object objG = du3Var.g(tm5Var2);
                if (objG == null) {
                    objG = null;
                }
                an anVar2 = (an) objG;
                if (anVar2 != null) {
                    return anVar2.l;
                }
            } else {
                Object objG2 = du3Var.g(rm5.C);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (anVar = (an) is0.F0(list)) != null) {
                    return anVar.l;
                }
            }
        }
        return null;
    }

    public static final boolean s(vd5 vd5Var, float f) {
        z72 z72Var = vd5Var.a;
        if (f >= 0.0f || ((Number) z72Var.a()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) z72Var.a()).floatValue() < ((Number) vd5Var.b.a()).floatValue();
        }
        return true;
    }

    public static final boolean t(vd5 vd5Var) {
        z72 z72Var = vd5Var.a;
        if (((Number) z72Var.a()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) z72Var.a()).floatValue();
        ((Number) vd5Var.b.a()).floatValue();
        return false;
    }

    public static final boolean u(vd5 vd5Var) {
        z72 z72Var = vd5Var.a;
        if (((Number) z72Var.a()).floatValue() < ((Number) vd5Var.b.a()).floatValue()) {
            return true;
        }
        ((Number) z72Var.a()).floatValue();
        return false;
    }

    public static /* synthetic */ void z(zd zdVar, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        zdVar.y(i, i2, num, null);
    }

    public final void A(int i, String str, int i2) {
        AccessibilityEvent accessibilityEventJ = j(v(i), 32);
        accessibilityEventJ.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventJ.getText().add(str);
        }
        x(accessibilityEventJ);
    }

    public final void B(int i) {
        wd wdVar = this.I;
        if (wdVar != null) {
            if (i != wdVar.d().f) {
                return;
            }
            if (SystemClock.uptimeMillis() - wdVar.f() <= 1000) {
                AccessibilityEvent accessibilityEventJ = j(v(wdVar.d().f), 131072);
                accessibilityEventJ.setFromIndex(wdVar.b());
                accessibilityEventJ.setToIndex(wdVar.e());
                accessibilityEventJ.setAction(wdVar.a());
                accessibilityEventJ.setMovementGranularity(wdVar.c());
                accessibilityEventJ.getText().add(o(wdVar.d()));
                x(accessibilityEventJ);
            }
        }
        this.I = null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x027b  */
    /* JADX WARN: Code duplicated, block: B:104:0x028f  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:133:0x0302 A[LOOP:4: B:128:0x02f1->B:133:0x0302, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x0310  */
    /* JADX WARN: Code duplicated, block: B:141:0x0324 A[LOOP:5: B:136:0x030c->B:141:0x0324, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x034a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0354  */
    /* JADX WARN: Code duplicated, block: B:156:0x0359  */
    /* JADX WARN: Code duplicated, block: B:161:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:165:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:169:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:172:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:182:0x0433  */
    /* JADX WARN: Code duplicated, block: B:186:0x0444  */
    /* JADX WARN: Code duplicated, block: B:250:0x052d  */
    /* JADX WARN: Code duplicated, block: B:253:0x053c  */
    /* JADX WARN: Code duplicated, block: B:257:0x054a  */
    /* JADX WARN: Code duplicated, block: B:283:0x0625  */
    /* JADX WARN: Code duplicated, block: B:305:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x030b A[EDGE_INSN: B:306:0x030b->B:135:0x030b BREAK  A[LOOP:4: B:128:0x02f1->B:133:0x0302], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0327 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x0329 A[EDGE_INSN: B:308:0x0329->B:143:0x0329 BREAK  A[LOOP:5: B:136:0x030c->B:141:0x0324], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x011e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x0133  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x015e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0178  */
    /* JADX WARN: Code duplicated, block: B:61:0x0180  */
    /* JADX WARN: Code duplicated, block: B:62:0x0190  */
    /* JADX WARN: Code duplicated, block: B:64:0x0198  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x0206  */
    /* JADX WARN: Code duplicated, block: B:85:0x0214  */
    /* JADX WARN: Code duplicated, block: B:88:0x0227  */
    /* JADX WARN: Code duplicated, block: B:91:0x022e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0236  */
    /* JADX WARN: Code duplicated, block: B:94:0x0239  */
    /* JADX WARN: Code duplicated, block: B:96:0x023e  */
    /* JADX WARN: Code duplicated, block: B:98:0x024b  */
    public final void C(tn2 tn2Var) {
        Integer num;
        Integer num2;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        int i2;
        int i3;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num4;
        hm5 hm5Var;
        nm5 nm5Var;
        int i8;
        int i9;
        int i10;
        du3 du3Var;
        i63 i63Var;
        int i11;
        hm5 hm5Var2;
        ArrayList arrayList3;
        long j;
        int i12;
        boolean z;
        tm5 tm5Var;
        tm5 tm5Var2;
        tm5 tm5Var3;
        String str;
        tm5 tm5Var4;
        ie5 ie5VarO;
        Object objG;
        Object objG2;
        w82 w82Var;
        int i13;
        int i14;
        Object objG3;
        an anVar;
        String str2;
        Object objG4;
        an anVar2;
        Object objG5;
        CharSequence charSequence;
        CharSequence charSequenceK;
        int length;
        int length2;
        Integer num5;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean zC;
        boolean z2;
        boolean z3;
        AccessibilityEvent accessibilityEventK;
        Object objG6;
        l75 l75Var;
        Object objG7;
        i63 i63Var2;
        AccessibilityEvent accessibilityEventJ;
        Object objG8;
        String strA;
        Object objG9;
        List list;
        String strA2;
        String str3;
        boolean zC2;
        int i21;
        tn2 tn2Var2 = tn2Var;
        Integer num6 = 64;
        ArrayList arrayList4 = this.V;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = tn2Var2.b;
        long[] jArr3 = tn2Var2.a;
        int i22 = 2;
        int length3 = jArr3.length - 2;
        int i23 = 0;
        Integer num7 = 0;
        if (length3 < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j2 = jArr3[i24];
            int i25 = i22;
            int i26 = length3;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i27 = 8;
                int i28 = 8 - ((~(i24 - i26)) >>> 31);
                long j3 = j2;
                int i29 = i23;
                while (i29 < i28) {
                    if ((j3 & 255) < 128) {
                        int i30 = iArr3[(i24 << 3) + i29];
                        om5 om5Var = (om5) this.Q.b(i30);
                        if (om5Var == null) {
                            i3 = i29;
                            num3 = num6;
                            arrayList2 = arrayList5;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i4 = i27;
                            i5 = i28;
                            i6 = i23;
                            i7 = i24;
                            num4 = num7;
                        } else {
                            hm5 hm5Var3 = om5Var.a;
                            du3 du3Var2 = hm5Var3.k;
                            pm5 pm5Var = (pm5) tn2Var2.b(i30);
                            int i31 = i27;
                            nm5 nm5Var2 = pm5Var != null ? pm5Var.a : null;
                            if (nm5Var2 == null) {
                                rl2.c("no value for specified key");
                                lw.m();
                                return;
                            }
                            i63 i63Var3 = nm5Var2.c;
                            hm5 hm5Var4 = nm5Var2.d;
                            iArr2 = iArr3;
                            int i32 = nm5Var2.f;
                            jArr2 = jArr3;
                            du3 du3Var3 = hm5Var4.k;
                            i7 = i24;
                            Object[] objArr = du3Var3.b;
                            Object[] objArr2 = du3Var3.c;
                            long[] jArr4 = du3Var3.a;
                            i3 = i29;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                i63 i63Var4 = i63Var3;
                                i5 = i28;
                                int i33 = 0;
                                i9 = 0;
                                while (true) {
                                    long j4 = jArr4[i33];
                                    nm5 nm5Var3 = nm5Var2;
                                    int i34 = i33;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i35 = 8 - ((~(i34 - length4)) >>> 31);
                                        int i36 = 0;
                                        while (i36 < i35) {
                                            if ((j4 & 255) < 128) {
                                                int i37 = (i34 << 3) + i36;
                                                Object obj = objArr[i37];
                                                i12 = length4;
                                                Object obj2 = objArr2[i37];
                                                hm5Var2 = hm5Var3;
                                                tm5 tm5Var5 = (tm5) obj;
                                                j = j4;
                                                tm5 tm5Var6 = rm5.v;
                                                if (qp2.o(tm5Var5, tm5Var6) || qp2.o(tm5Var5, rm5.w)) {
                                                    ie5 ie5VarO2 = ip2.o(i30, arrayList5);
                                                    if (ie5VarO2 != null) {
                                                        z = false;
                                                    } else {
                                                        ie5VarO2 = new ie5(i30, arrayList4);
                                                        z = true;
                                                    }
                                                    arrayList4.add(ie5VarO2);
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    tm5Var = rm5.d;
                                                    if (qp2.o(tm5Var5, tm5Var)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        zC2 = du3Var2.c(tm5Var);
                                                        i21 = i31;
                                                        if (zC2) {
                                                            A(i30, str3, i21);
                                                        }
                                                    } else if (qp2.o(tm5Var5, rm5.b)) {
                                                        z(this, v(i30), 2048, num6, 8);
                                                        z(this, v(i30), 2048, num7, 8);
                                                    } else {
                                                        arrayList3 = arrayList5;
                                                        if (qp2.o(tm5Var5, rm5.L)) {
                                                            z(this, v(i30), 2048, 8192, 8);
                                                            z(this, v(i30), 2048, num7, 8);
                                                        } else if (qp2.o(tm5Var5, rm5.O)) {
                                                            z(this, v(i30), 2048, 3072, 8);
                                                        } else if (qp2.o(tm5Var5, rm5.c)) {
                                                            z(this, v(i30), 2048, num6, 8);
                                                            z(this, v(i30), 2048, num7, 8);
                                                        } else {
                                                            tm5Var2 = rm5.K;
                                                            if (qp2.o(tm5Var5, tm5Var2)) {
                                                                objG6 = du3Var3.g(rm5.z);
                                                                if (objG6 == null) {
                                                                    objG6 = null;
                                                                }
                                                                l75Var = (l75) objG6;
                                                                if (l75Var == null && l75Var.a == 4) {
                                                                    objG7 = du3Var3.g(tm5Var2);
                                                                    if (objG7 == null) {
                                                                        objG7 = null;
                                                                    }
                                                                    if (qp2.o(objG7, Boolean.TRUE)) {
                                                                        accessibilityEventJ = j(v(i30), 4);
                                                                        nm5Var3 = nm5Var3;
                                                                        i63 i63Var5 = i63Var4;
                                                                        nm5 nm5Var4 = new nm5(nm5Var3.a, true, i63Var5, hm5Var4);
                                                                        objG8 = nm5Var4.k().k.g(rm5.a);
                                                                        if (objG8 == null) {
                                                                            objG8 = null;
                                                                        }
                                                                        List list2 = (List) objG8;
                                                                        i63Var2 = i63Var5;
                                                                        strA = list2 != null ? bg3.a(list2, ",", null, 62) : null;
                                                                        objG9 = nm5Var4.k().k.g(rm5.C);
                                                                        if (objG9 == null) {
                                                                            objG9 = null;
                                                                        }
                                                                        list = (List) objG9;
                                                                        if (list != null) {
                                                                            strA2 = bg3.a(list, ",", null, 62);
                                                                        } else {
                                                                            strA2 = null;
                                                                        }
                                                                        if (strA != null) {
                                                                            accessibilityEventJ.setContentDescription(strA);
                                                                        }
                                                                        if (strA2 != null) {
                                                                            accessibilityEventJ.getText().add(strA2);
                                                                        }
                                                                        x(accessibilityEventJ);
                                                                    } else {
                                                                        i63Var2 = i63Var4;
                                                                        nm5Var3 = nm5Var3;
                                                                        z(this, v(i30), 2048, num7, 8);
                                                                    }
                                                                } else {
                                                                    i63Var2 = i63Var4;
                                                                    nm5Var3 = nm5Var3;
                                                                    z(this, v(i30), 2048, num6, 8);
                                                                    z(this, v(i30), 2048, num7, 8);
                                                                }
                                                                i63Var4 = i63Var2;
                                                            } else {
                                                                i36 = i36;
                                                                i63Var4 = i63Var4;
                                                                nm5Var3 = nm5Var3;
                                                                i35 = i35;
                                                                if (qp2.o(tm5Var5, rm5.a)) {
                                                                    int iV = v(i30);
                                                                    obj2.getClass();
                                                                    y(iV, 2048, 4, (List) obj2);
                                                                } else {
                                                                    tm5Var3 = rm5.G;
                                                                    str = "";
                                                                    if (qp2.o(tm5Var5, tm5Var3)) {
                                                                        if (du3Var3.c(gm5.k)) {
                                                                            objG4 = du3Var2.g(tm5Var3);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            anVar2 = (an) objG4;
                                                                            if (anVar2 == null) {
                                                                                anVar2 = "";
                                                                            }
                                                                            objG5 = du3Var3.g(tm5Var3);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            charSequence = (an) objG5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceK = K(charSequence);
                                                                            length = anVar2.length();
                                                                            length2 = charSequence.length();
                                                                            num5 = num7;
                                                                            if (length > length2) {
                                                                                i15 = length2;
                                                                            } else {
                                                                                i15 = length;
                                                                            }
                                                                            num6 = num6;
                                                                            i16 = 0;
                                                                            while (true) {
                                                                                i17 = i15;
                                                                                if (i16 < i15) {
                                                                                    i18 = length;
                                                                                    break;
                                                                                }
                                                                                i18 = length;
                                                                                if (anVar2.charAt(i16) != charSequence.charAt(i16)) {
                                                                                    break;
                                                                                }
                                                                                i16++;
                                                                                i15 = i17;
                                                                                length = i18;
                                                                            }
                                                                            i19 = 0;
                                                                            while (true) {
                                                                                if (i19 < i17 - i16) {
                                                                                    i20 = i19;
                                                                                    break;
                                                                                }
                                                                                i20 = i19;
                                                                                if (anVar2.charAt((i18 - 1) - i19) != charSequence.charAt((length2 - 1) - i20)) {
                                                                                    break;
                                                                                } else {
                                                                                    i19 = i20 + 1;
                                                                                }
                                                                            }
                                                                            int i38 = (i18 - i20) - i16;
                                                                            int i39 = (length2 - i20) - i16;
                                                                            tm5 tm5Var7 = rm5.N;
                                                                            boolean zC3 = du3Var2.c(tm5Var7);
                                                                            boolean zC4 = du3Var3.c(tm5Var7);
                                                                            zC = du3Var2.c(rm5.G);
                                                                            if (zC || zC3 || !zC4) {
                                                                                z2 = false;
                                                                            } else {
                                                                                z2 = true;
                                                                            }
                                                                            if (zC || !zC3 || zC4) {
                                                                                z3 = false;
                                                                            } else {
                                                                                z3 = true;
                                                                            }
                                                                            if (!z2 || z3) {
                                                                                du3 du3Var4 = du3Var2;
                                                                                int iV2 = v(i30);
                                                                                Integer numValueOf = Integer.valueOf(length2);
                                                                                i30 = i30;
                                                                                du3Var2 = du3Var4;
                                                                                num7 = num5;
                                                                                accessibilityEventK = k(iV2, num7, num5, numValueOf, charSequenceK);
                                                                            } else {
                                                                                du3 du3Var5 = du3Var2;
                                                                                accessibilityEventK = j(v(i30), 16);
                                                                                accessibilityEventK.setFromIndex(i16);
                                                                                accessibilityEventK.setRemovedCount(i38);
                                                                                accessibilityEventK.setAddedCount(i39);
                                                                                accessibilityEventK.setBeforeText(anVar2);
                                                                                accessibilityEventK.getText().add(charSequenceK);
                                                                                i30 = i30;
                                                                                num7 = num5;
                                                                                du3Var2 = du3Var5;
                                                                            }
                                                                            accessibilityEventK.setClassName("android.widget.EditText");
                                                                            if (Build.VERSION.SDK_INT >= 37) {
                                                                                ud.b(nm5Var3, accessibilityEventK);
                                                                            }
                                                                            x(accessibilityEventK);
                                                                            if (z2 || z3) {
                                                                                long j5 = ((zb6) hm5Var4.b(rm5.H)).a;
                                                                                accessibilityEventK.setFromIndex((int) (j5 >> 32));
                                                                                accessibilityEventK.setToIndex((int) (j5 & 4294967295L));
                                                                                x(accessibilityEventK);
                                                                            }
                                                                        } else {
                                                                            du3Var2 = du3Var2;
                                                                            num6 = num6;
                                                                            i30 = i30;
                                                                            z(this, v(i30), 2048, Integer.valueOf(i25), 8);
                                                                        }
                                                                        num7 = num7;
                                                                    } else {
                                                                        du3Var2 = du3Var2;
                                                                        num6 = num6;
                                                                        i30 = i30;
                                                                        tm5Var4 = rm5.H;
                                                                        if (qp2.o(tm5Var5, tm5Var4)) {
                                                                            objG3 = du3Var3.g(tm5Var3);
                                                                            if (objG3 == null) {
                                                                                objG3 = null;
                                                                            }
                                                                            anVar = (an) objG3;
                                                                            if (anVar != null && (str2 = anVar.l) != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j6 = ((zb6) hm5Var4.b(tm5Var4)).a;
                                                                            num7 = num7;
                                                                            x(k(v(i30), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                            B(i32);
                                                                        } else {
                                                                            num7 = num7;
                                                                            i12 = i12;
                                                                            if (!qp2.o(tm5Var5, tm5Var6) || qp2.o(tm5Var5, rm5.w)) {
                                                                                r(i63Var4);
                                                                                ie5VarO = ip2.o(i30, arrayList4);
                                                                                ie5VarO.getClass();
                                                                                objG = du3Var3.g(tm5Var6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                ie5VarO.b((vd5) objG);
                                                                                objG2 = du3Var3.g(rm5.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                ie5VarO.c((vd5) objG2);
                                                                                if (ie5VarO.z()) {
                                                                                    this.n.getSnapshotObserver().a.d(ie5VarO, this.W, new f8(ie5VarO, this, (byte) 3));
                                                                                }
                                                                            } else if (qp2.o(tm5Var5, rm5.l)) {
                                                                                obj2.getClass();
                                                                                if (((Boolean) obj2).booleanValue()) {
                                                                                    i14 = 8;
                                                                                    x(j(v(i32), 8));
                                                                                } else {
                                                                                    i14 = 8;
                                                                                }
                                                                                z(this, v(i32), 2048, num7, i14);
                                                                            } else {
                                                                                tm5 tm5Var8 = gm5.x;
                                                                                if (qp2.o(tm5Var5, tm5Var8)) {
                                                                                    List list3 = (List) hm5Var4.b(tm5Var8);
                                                                                    Object objG10 = du3Var2.g(tm5Var8);
                                                                                    if (objG10 == null) {
                                                                                        objG10 = null;
                                                                                    }
                                                                                    List list4 = (List) objG10;
                                                                                    if (list4 != null) {
                                                                                        eu3 eu3Var = hd5.a;
                                                                                        eu3 eu3Var2 = new eu3();
                                                                                        if (list3.size() > 0) {
                                                                                            ps4.w(list3.get(0));
                                                                                            throw null;
                                                                                        }
                                                                                        eu3 eu3Var3 = new eu3();
                                                                                        if (list4.size() > 0) {
                                                                                            ps4.w(list4.get(0));
                                                                                            throw null;
                                                                                        }
                                                                                        i13 = (i9 == 0 && eu3Var2.equals(eu3Var3)) ? 0 : 1;
                                                                                    } else {
                                                                                        i13 = (i9 == 0 && list3.isEmpty()) ? 0 : 1;
                                                                                    }
                                                                                    i9 = i13;
                                                                                } else if (i9 == 0 && (obj2 instanceof q2)) {
                                                                                    q2 q2Var = (q2) obj2;
                                                                                    Object objG11 = du3Var2.g(tm5Var5);
                                                                                    if (objG11 == null) {
                                                                                        objG11 = null;
                                                                                    }
                                                                                    if (q2Var != objG11) {
                                                                                        if (objG11 instanceof q2) {
                                                                                            String str4 = q2Var.a;
                                                                                            q2 q2Var2 = (q2) objG11;
                                                                                            w82 w82Var2 = q2Var2.b;
                                                                                            if (qp2.o(str4, q2Var2.a) && (((w82Var = q2Var.b) != null || w82Var2 == null) && (w82Var == null || w82Var2 != null))) {
                                                                                            }
                                                                                        }
                                                                                        i9 = 1;
                                                                                    }
                                                                                    i9 = 0;
                                                                                } else {
                                                                                    i9 = 1;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    i12 = i12;
                                                                }
                                                            }
                                                            i30 = i30;
                                                        }
                                                        i12 = i12;
                                                    }
                                                    arrayList3 = arrayList5;
                                                    i12 = i12;
                                                } else {
                                                    Object objG12 = du3Var2.g(tm5Var5);
                                                    if (objG12 == null) {
                                                        objG12 = null;
                                                    }
                                                    if (qp2.o(obj2, objG12)) {
                                                        arrayList3 = arrayList5;
                                                        i12 = i12;
                                                    } else {
                                                        tm5Var = rm5.d;
                                                        if (qp2.o(tm5Var5, tm5Var)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = du3Var2.c(tm5Var);
                                                            i21 = i31;
                                                            if (zC2) {
                                                                A(i30, str3, i21);
                                                            }
                                                        } else if (qp2.o(tm5Var5, rm5.b)) {
                                                            z(this, v(i30), 2048, num6, 8);
                                                            z(this, v(i30), 2048, num7, 8);
                                                        } else {
                                                            arrayList3 = arrayList5;
                                                            if (qp2.o(tm5Var5, rm5.L)) {
                                                                z(this, v(i30), 2048, 8192, 8);
                                                                z(this, v(i30), 2048, num7, 8);
                                                            } else if (qp2.o(tm5Var5, rm5.O)) {
                                                                z(this, v(i30), 2048, 3072, 8);
                                                            } else if (qp2.o(tm5Var5, rm5.c)) {
                                                                z(this, v(i30), 2048, num6, 8);
                                                                z(this, v(i30), 2048, num7, 8);
                                                            } else {
                                                                tm5Var2 = rm5.K;
                                                                if (qp2.o(tm5Var5, tm5Var2)) {
                                                                    objG6 = du3Var3.g(rm5.z);
                                                                    if (objG6 == null) {
                                                                        objG6 = null;
                                                                    }
                                                                    l75Var = (l75) objG6;
                                                                    if (l75Var == null) {
                                                                        i63Var2 = i63Var4;
                                                                        nm5Var3 = nm5Var3;
                                                                        z(this, v(i30), 2048, num6, 8);
                                                                        z(this, v(i30), 2048, num7, 8);
                                                                    } else {
                                                                        objG7 = du3Var3.g(tm5Var2);
                                                                        if (objG7 == null) {
                                                                            objG7 = null;
                                                                        }
                                                                        if (qp2.o(objG7, Boolean.TRUE)) {
                                                                            accessibilityEventJ = j(v(i30), 4);
                                                                            nm5Var3 = nm5Var3;
                                                                            i63 i63Var6 = i63Var4;
                                                                            nm5 nm5Var5 = new nm5(nm5Var3.a, true, i63Var6, hm5Var4);
                                                                            objG8 = nm5Var5.k().k.g(rm5.a);
                                                                            if (objG8 == null) {
                                                                                objG8 = null;
                                                                            }
                                                                            List list5 = (List) objG8;
                                                                            i63Var2 = i63Var6;
                                                                            if (list5 != null) {
                                                                            }
                                                                            objG9 = nm5Var5.k().k.g(rm5.C);
                                                                            if (objG9 == null) {
                                                                                objG9 = null;
                                                                            }
                                                                            list = (List) objG9;
                                                                            if (list != null) {
                                                                                strA2 = bg3.a(list, ",", null, 62);
                                                                            } else {
                                                                                strA2 = null;
                                                                            }
                                                                            if (strA != null) {
                                                                                accessibilityEventJ.setContentDescription(strA);
                                                                            }
                                                                            if (strA2 != null) {
                                                                                accessibilityEventJ.getText().add(strA2);
                                                                            }
                                                                            x(accessibilityEventJ);
                                                                        } else {
                                                                            i63Var2 = i63Var4;
                                                                            nm5Var3 = nm5Var3;
                                                                            z(this, v(i30), 2048, num7, 8);
                                                                        }
                                                                    }
                                                                    i63Var4 = i63Var2;
                                                                } else {
                                                                    i36 = i36;
                                                                    i63Var4 = i63Var4;
                                                                    nm5Var3 = nm5Var3;
                                                                    i35 = i35;
                                                                    if (qp2.o(tm5Var5, rm5.a)) {
                                                                        int iV3 = v(i30);
                                                                        obj2.getClass();
                                                                        y(iV3, 2048, 4, (List) obj2);
                                                                    } else {
                                                                        tm5Var3 = rm5.G;
                                                                        str = "";
                                                                        if (qp2.o(tm5Var5, tm5Var3)) {
                                                                            if (du3Var3.c(gm5.k)) {
                                                                                objG4 = du3Var2.g(tm5Var3);
                                                                                if (objG4 == null) {
                                                                                    objG4 = null;
                                                                                }
                                                                                anVar2 = (an) objG4;
                                                                                if (anVar2 == null) {
                                                                                    anVar2 = "";
                                                                                }
                                                                                objG5 = du3Var3.g(tm5Var3);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                charSequence = (an) objG5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceK = K(charSequence);
                                                                                length = anVar2.length();
                                                                                length2 = charSequence.length();
                                                                                num5 = num7;
                                                                                if (length > length2) {
                                                                                    i15 = length2;
                                                                                } else {
                                                                                    i15 = length;
                                                                                }
                                                                                num6 = num6;
                                                                                i16 = 0;
                                                                                while (true) {
                                                                                    i17 = i15;
                                                                                    if (i16 < i15) {
                                                                                        i18 = length;
                                                                                        break;
                                                                                    }
                                                                                    i18 = length;
                                                                                    if (anVar2.charAt(i16) != charSequence.charAt(i16)) {
                                                                                        break;
                                                                                        break;
                                                                                    } else {
                                                                                        i16++;
                                                                                        i15 = i17;
                                                                                        length = i18;
                                                                                    }
                                                                                }
                                                                                i19 = 0;
                                                                                while (true) {
                                                                                    if (i19 < i17 - i16) {
                                                                                        i20 = i19;
                                                                                        break;
                                                                                    }
                                                                                    i20 = i19;
                                                                                    if (anVar2.charAt((i18 - 1) - i19) != charSequence.charAt((length2 - 1) - i20)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i19 = i20 + 1;
                                                                                }
                                                                                int i310 = (i18 - i20) - i16;
                                                                                int i311 = (length2 - i20) - i16;
                                                                                tm5 tm5Var9 = rm5.N;
                                                                                boolean zC5 = du3Var2.c(tm5Var9);
                                                                                boolean zC6 = du3Var3.c(tm5Var9);
                                                                                zC = du3Var2.c(rm5.G);
                                                                                if (zC) {
                                                                                    z2 = false;
                                                                                } else {
                                                                                    z2 = false;
                                                                                }
                                                                                if (zC) {
                                                                                    z3 = false;
                                                                                } else {
                                                                                    z3 = false;
                                                                                }
                                                                                if (z2) {
                                                                                    du3 du3Var6 = du3Var2;
                                                                                    int iV4 = v(i30);
                                                                                    Integer numValueOf2 = Integer.valueOf(length2);
                                                                                    i30 = i30;
                                                                                    du3Var2 = du3Var6;
                                                                                    num7 = num5;
                                                                                    accessibilityEventK = k(iV4, num7, num5, numValueOf2, charSequenceK);
                                                                                } else {
                                                                                    du3 du3Var7 = du3Var2;
                                                                                    int iV5 = v(i30);
                                                                                    Integer numValueOf3 = Integer.valueOf(length2);
                                                                                    i30 = i30;
                                                                                    du3Var2 = du3Var7;
                                                                                    num7 = num5;
                                                                                    accessibilityEventK = k(iV5, num7, num5, numValueOf3, charSequenceK);
                                                                                }
                                                                                accessibilityEventK.setClassName("android.widget.EditText");
                                                                                if (Build.VERSION.SDK_INT >= 37) {
                                                                                    ud.b(nm5Var3, accessibilityEventK);
                                                                                }
                                                                                x(accessibilityEventK);
                                                                                if (z2) {
                                                                                    long j7 = ((zb6) hm5Var4.b(rm5.H)).a;
                                                                                    accessibilityEventK.setFromIndex((int) (j7 >> 32));
                                                                                    accessibilityEventK.setToIndex((int) (j7 & 4294967295L));
                                                                                    x(accessibilityEventK);
                                                                                } else {
                                                                                    long j8 = ((zb6) hm5Var4.b(rm5.H)).a;
                                                                                    accessibilityEventK.setFromIndex((int) (j8 >> 32));
                                                                                    accessibilityEventK.setToIndex((int) (j8 & 4294967295L));
                                                                                    x(accessibilityEventK);
                                                                                }
                                                                            } else {
                                                                                du3Var2 = du3Var2;
                                                                                num6 = num6;
                                                                                i30 = i30;
                                                                                z(this, v(i30), 2048, Integer.valueOf(i25), 8);
                                                                            }
                                                                            num7 = num7;
                                                                        } else {
                                                                            du3Var2 = du3Var2;
                                                                            num6 = num6;
                                                                            i30 = i30;
                                                                            tm5Var4 = rm5.H;
                                                                            if (qp2.o(tm5Var5, tm5Var4)) {
                                                                                objG3 = du3Var3.g(tm5Var3);
                                                                                if (objG3 == null) {
                                                                                    objG3 = null;
                                                                                }
                                                                                anVar = (an) objG3;
                                                                                if (anVar != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j9 = ((zb6) hm5Var4.b(tm5Var4)).a;
                                                                                num7 = num7;
                                                                                x(k(v(i30), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                                B(i32);
                                                                            } else {
                                                                                num7 = num7;
                                                                                i12 = i12;
                                                                                if (qp2.o(tm5Var5, tm5Var6)) {
                                                                                    r(i63Var4);
                                                                                    ie5VarO = ip2.o(i30, arrayList4);
                                                                                    ie5VarO.getClass();
                                                                                    objG = du3Var3.g(tm5Var6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    ie5VarO.b((vd5) objG);
                                                                                    objG2 = du3Var3.g(rm5.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    ie5VarO.c((vd5) objG2);
                                                                                    if (ie5VarO.z()) {
                                                                                        this.n.getSnapshotObserver().a.d(ie5VarO, this.W, new f8(ie5VarO, this, (byte) 3));
                                                                                    }
                                                                                } else {
                                                                                    r(i63Var4);
                                                                                    ie5VarO = ip2.o(i30, arrayList4);
                                                                                    ie5VarO.getClass();
                                                                                    objG = du3Var3.g(tm5Var6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    ie5VarO.b((vd5) objG);
                                                                                    objG2 = du3Var3.g(rm5.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    ie5VarO.c((vd5) objG2);
                                                                                    if (ie5VarO.z()) {
                                                                                        this.n.getSnapshotObserver().a.d(ie5VarO, this.W, new f8(ie5VarO, this, (byte) 3));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        i12 = i12;
                                                                    }
                                                                }
                                                                i30 = i30;
                                                            }
                                                            i12 = i12;
                                                        }
                                                        arrayList3 = arrayList5;
                                                        i12 = i12;
                                                    }
                                                }
                                                i30 = i30;
                                                du3Var2 = du3Var2;
                                                i63Var4 = i63Var4;
                                                i35 = i35;
                                                num6 = num6;
                                                i36++;
                                                length4 = i12;
                                                nm5Var3 = nm5Var3;
                                                num7 = num7;
                                                j4 = j >> 8;
                                                arrayList5 = arrayList3;
                                                i31 = 8;
                                                hm5Var3 = hm5Var2;
                                            } else {
                                                hm5Var2 = hm5Var3;
                                                num6 = num6;
                                                arrayList3 = arrayList5;
                                                j = j4;
                                                num7 = num7;
                                                i12 = length4;
                                            }
                                            du3Var2 = du3Var2;
                                            i30 = i30;
                                            du3Var2 = du3Var2;
                                            i63Var4 = i63Var4;
                                            i35 = i35;
                                            num6 = num6;
                                            i36++;
                                            length4 = i12;
                                            nm5Var3 = nm5Var3;
                                            num7 = num7;
                                            j4 = j >> 8;
                                            arrayList5 = arrayList3;
                                            i31 = 8;
                                            hm5Var3 = hm5Var2;
                                        }
                                        num4 = num7;
                                        hm5Var = hm5Var3;
                                        num3 = num6;
                                        arrayList2 = arrayList5;
                                        int i40 = i35;
                                        i63Var = i63Var4;
                                        nm5Var = nm5Var3;
                                        i11 = length4;
                                        i8 = i30;
                                        du3Var = du3Var2;
                                        i6 = 0;
                                        if (i40 != i31) {
                                            break;
                                        }
                                    } else {
                                        num4 = num7;
                                        hm5Var = hm5Var3;
                                        du3Var = du3Var2;
                                        num3 = num6;
                                        arrayList2 = arrayList5;
                                        i63Var = i63Var4;
                                        nm5Var = nm5Var3;
                                        i6 = 0;
                                        i11 = length4;
                                        i8 = i30;
                                    }
                                    if (i34 == i11) {
                                        break;
                                    }
                                    i30 = i8;
                                    du3Var2 = du3Var;
                                    i63Var4 = i63Var;
                                    hm5Var3 = hm5Var;
                                    num6 = num3;
                                    i31 = 8;
                                    i33 = i34 + 1;
                                    length4 = i11;
                                    nm5Var2 = nm5Var;
                                    num7 = num4;
                                    arrayList5 = arrayList2;
                                }
                            } else {
                                hm5Var = hm5Var3;
                                num3 = num6;
                                arrayList2 = arrayList5;
                                i5 = i28;
                                nm5Var = nm5Var2;
                                i6 = 0;
                                num4 = num7;
                                i8 = i30;
                                i9 = 0;
                            }
                            if (i9 == 0) {
                                Iterator it = hm5Var.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        i10 = i6;
                                        break;
                                    } else {
                                        if (!nm5Var.k().k.c((tm5) ((Map.Entry) it.next()).getKey())) {
                                            i10 = 1;
                                            break;
                                        }
                                    }
                                }
                                i9 = i10;
                            }
                            if (i9 != 0) {
                                i4 = 8;
                                z(this, v(i8), 2048, num4, 8);
                            } else {
                                i4 = 8;
                            }
                        }
                    } else {
                        i3 = i29;
                        num3 = num6;
                        arrayList2 = arrayList5;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i4 = i27;
                        i5 = i28;
                        i6 = i23;
                        i7 = i24;
                        num4 = num7;
                    }
                    j3 >>= i4;
                    i29 = i3 + 1;
                    tn2Var2 = tn2Var;
                    i27 = i4;
                    i23 = i6;
                    num7 = num4;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i24 = i7;
                    i28 = i5;
                    arrayList5 = arrayList2;
                    num6 = num3;
                }
                num2 = num6;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                int i41 = i27;
                int i42 = i28;
                i = i23;
                int i43 = i24;
                num = num7;
                if (i42 != i41) {
                    return;
                } else {
                    i2 = i43;
                }
            } else {
                num = num7;
                num2 = num6;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                i = i23;
                i2 = i24;
            }
            if (i2 == i26) {
                return;
            }
            i24 = i2 + 1;
            tn2Var2 = tn2Var;
            i23 = i;
            num7 = num;
            i22 = i25;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList5 = arrayList;
            num6 = num2;
            length3 = i26;
        }
    }

    public final void D(i63 i63Var, ft3 ft3Var) {
        hm5 hm5VarW;
        if (i63Var.I() && !this.n.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(i63Var)) {
            i63 i63Var2 = null;
            if (!i63Var.P.c(8)) {
                i63Var = i63Var.u();
                while (true) {
                    if (i63Var == null) {
                        i63Var = null;
                        break;
                    } else if (i63Var.P.c(8)) {
                        break;
                    } else {
                        i63Var = i63Var.u();
                    }
                }
            }
            if (i63Var == null || (hm5VarW = i63Var.w()) == null) {
                return;
            }
            if (!hm5VarW.m) {
                for (i63 i63VarU = i63Var.u(); i63VarU != null; i63VarU = i63VarU.u()) {
                    hm5 hm5VarW2 = i63VarU.w();
                    if (hm5VarW2 != null && hm5VarW2.m) {
                        i63Var2 = i63VarU;
                        break;
                    }
                }
                if (i63Var2 != null) {
                    i63Var = i63Var2;
                }
            }
            int i = i63Var.l;
            if (ft3Var.a(i)) {
                z(this, v(i), 2048, 1, 8);
            }
        }
    }

    public final void E(i63 i63Var) {
        if (i63Var.I() && !this.n.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(i63Var)) {
            int i = i63Var.l;
            vd5 vd5Var = (vd5) this.z.b(i);
            vd5 vd5Var2 = (vd5) this.A.b(i);
            if (vd5Var == null && vd5Var2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventJ = j(i, 4096);
            if (vd5Var != null) {
                accessibilityEventJ.setScrollX((int) ((Number) vd5Var.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollX((int) ((Number) vd5Var.b.a()).floatValue());
            }
            if (vd5Var2 != null) {
                accessibilityEventJ.setScrollY((int) ((Number) vd5Var2.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollY((int) ((Number) vd5Var2.b.a()).floatValue());
            }
            x(accessibilityEventJ);
        }
    }

    public final boolean F(nm5 nm5Var, int i, int i2, boolean z) {
        String strO;
        hm5 hm5Var = nm5Var.d;
        int i3 = nm5Var.f;
        tm5 tm5Var = gm5.j;
        if (hm5Var.k.c(tm5Var) && rl3.D(nm5Var)) {
            p82 p82Var = (p82) ((q2) nm5Var.d.b(tm5Var)).b;
            if (p82Var != null) {
                return ((Boolean) p82Var.f(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.D) && (strO = o(nm5Var)) != null) {
            if (i < 0 || i != i2 || i2 > strO.length()) {
                i = -1;
            }
            this.D = i;
            boolean z2 = strO.length() > 0;
            x(k(v(i3), z2 ? Integer.valueOf(this.D) : null, z2 ? Integer.valueOf(this.D) : null, z2 ? Integer.valueOf(strO.length()) : null, strO));
            B(i3);
            return true;
        }
        return false;
    }

    public final Rect H(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        sd sdVar = this.n;
        long jQ = sdVar.q(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jQ2 = sdVar.q((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jQ >> 32);
        int i2 = (int) (jQ2 >> 32);
        int i3 = (int) (jQ & 4294967295L);
        int i4 = (int) (jQ2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void L() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        om5 om5Var;
        ft3 ft3Var = new ft3();
        ft3 ft3Var2 = this.K;
        int[] iArr = ft3Var2.b;
        long[] jArr3 = ft3Var2.a;
        int length = jArr3.length - 2;
        et3 et3Var = this.Q;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            pm5 pm5Var = (pm5) n().b(i6);
                            Object obj = null;
                            nm5 nm5Var = pm5Var != null ? pm5Var.a : null;
                            if (nm5Var != null) {
                                if (!nm5Var.d.k.c(rm5.d)) {
                                    ft3Var.a(i6);
                                    om5Var = (om5) et3Var.b(i6);
                                    if (om5Var != null) {
                                        Object objG = om5Var.a.k.g(rm5.d);
                                        obj = (String) (objG != null ? objG : null);
                                    }
                                    A(i6, obj, 32);
                                }
                            } else {
                                ft3Var.a(i6);
                                om5Var = (om5) et3Var.b(i6);
                                if (om5Var != null) {
                                    Object objG2 = om5Var.a.k.g(rm5.d);
                                    obj = (String) (objG2 != null ? objG2 : null);
                                }
                                A(i6, obj, 32);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = ft3Var.b;
        long[] jArr4 = ft3Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & 127;
                            int i13 = ft3Var2.c;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = ft3Var2.a;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j9) >> 3)) & i18;
                                    int i19 = i18;
                                    if (ft3Var2.b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i18 = i19;
                                }
                                int i20 = i18;
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i20;
                                jArr4 = jArr2;
                                i13 = i20;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                ft3Var2.f(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        et3Var.c();
        tn2 tn2VarN = n();
        int[] iArr3 = tn2VarN.b;
        Object[] objArr = tn2VarN.c;
        long[] jArr6 = tn2VarN.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            nm5 nm5Var2 = ((pm5) objArr[i25]).a;
                            hm5 hm5Var = nm5Var2.d;
                            tm5 tm5Var = rm5.d;
                            if (hm5Var.k.c(tm5Var) && ft3Var2.a(i26)) {
                                A(i26, (String) nm5Var2.d.b(tm5Var), 16);
                            }
                            et3Var.h(i26, new om5(nm5Var2, n()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.R = new om5(this.n.getSemanticsOwner().a(), n());
    }

    @Override // com.aibrowser.runtime.t2
    public final d45 a(View view) {
        return this.t;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    public final void e(int i, l3 l3Var, String str, Bundle bundle) {
        nm5 nm5Var;
        RectF[] rectFArr;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfo = l3Var.a;
        pm5 pm5Var = (pm5) n().b(i);
        if (pm5Var == null || (nm5Var = pm5Var.a) == null) {
            return;
        }
        i63 i63Var = nm5Var.c;
        hm5 hm5Var = nm5Var.d;
        du3 du3Var = hm5Var.k;
        String strO = o(nm5Var);
        if (qp2.o(str, this.N)) {
            int iD = this.L.d(i);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (qp2.o(str, this.O)) {
            int iD2 = this.M.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = du3Var.c(gm5.a);
        sd sdVar = this.n;
        int i3 = 0;
        if (zC && bundle != null && qp2.o(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i5 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i5 > 0 && i4 >= 0) {
                if (i4 < (strO != null ? strO.length() : Integer.MAX_VALUE)) {
                    pb6 pb6VarT = ip2.t(hm5Var);
                    if (pb6VarT == null) {
                        rectFArr = null;
                    } else {
                        am2 am2Var = i63Var.P.c;
                        if (!am2Var.l0.x) {
                            am2Var = null;
                        }
                        if (am2Var != null) {
                            long jR = am2Var.R(0L);
                            c15 c15VarG = nm5Var.g();
                            RectF[] rectFArr2 = new RectF[i5];
                            while (i3 < i5) {
                                int i6 = i4 + i3;
                                if (i6 >= pb6VarT.a.a.l.length()) {
                                    i2 = i3;
                                } else {
                                    c15 c15VarK = pb6VarT.b(i6).k(jR);
                                    c15 c15VarG2 = c15VarK.i(c15VarG) ? c15VarK.g(c15VarG) : null;
                                    if (c15VarG2 != null) {
                                        i2 = i3;
                                        long jQ = sdVar.q((((long) Float.floatToRawIntBits(c15VarG2.a)) << 32) | (((long) Float.floatToRawIntBits(c15VarG2.b)) & 4294967295L));
                                        long jQ2 = sdVar.q((((long) Float.floatToRawIntBits(c15VarG2.d)) & 4294967295L) | (((long) Float.floatToRawIntBits(c15VarG2.c)) << 32));
                                        int i7 = (int) (jQ >> 32);
                                        int i8 = (int) (jQ2 >> 32);
                                        int i9 = (int) (jQ & 4294967295L);
                                        int i10 = (int) (jQ2 & 4294967295L);
                                        rectFArr2[i2] = new RectF(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)));
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                i3 = i2 + 1;
                                pb6VarT = pb6VarT;
                                i5 = i5;
                                c15VarG = c15VarG;
                                i4 = i4;
                            }
                            rectFArr = rectFArr2;
                        } else {
                            rectFArr = null;
                        }
                    }
                    if (rectFArr == null) {
                        return;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, rectFArr);
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        tm5 tm5Var = rm5.A;
        if (du3Var.c(tm5Var) && bundle != null && qp2.o(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = du3Var.g(tm5Var);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (qp2.o(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, nm5Var.f);
            return;
        }
        if (qp2.o(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = du3Var.g(rm5.S);
            bq5 bq5Var = (bq5) (objG2 == null ? null : objG2);
            if (bq5Var != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                c15 c15VarP = p(nm5Var, rect, bq5Var);
                float f = c15VarP.b;
                float f2 = c15VarP.a;
                qu2 qu2VarA = bq5Var.a(c15VarP.e(), i63Var.J, sdVar.getDensity());
                if (qu2VarA instanceof g74) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(qu2VarA, f2, f));
                    return;
                } else if (qu2VarA instanceof h74) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(qu2VarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", I(qu2VarA));
                    return;
                } else if (!(qu2VarA instanceof f74)) {
                    lw.q();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", J(qu2VarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (qp2.o(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = du3Var.g(rm5.S);
            bq5 bq5Var2 = (bq5) (objG3 == null ? null : objG3);
            if (bq5Var2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                c15 c15VarP2 = p(nm5Var, rect2, bq5Var2);
                Rect rectG = G(bq5Var2.a(c15VarP2.e(), i63Var.J, sdVar.getDensity()), c15VarP2.a, c15VarP2.b);
                if (rectG != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectG);
                    return;
                }
                return;
            }
            return;
        }
        if (qp2.o(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = du3Var.g(rm5.S);
            bq5 bq5Var3 = (bq5) (objG4 == null ? null : objG4);
            if (bq5Var3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrI = I(bq5Var3.a(p(nm5Var, rect3, bq5Var3).e(), i63Var.J, sdVar.getDensity()));
                if (fArrI != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrI);
                    return;
                }
                return;
            }
            return;
        }
        if (qp2.o(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objG5 = du3Var.g(rm5.S);
            bq5 bq5Var4 = (bq5) (objG5 == null ? null : objG5);
            if (bq5Var4 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                c15 c15VarP3 = p(nm5Var, rect4, bq5Var4);
                Region regionJ = J(bq5Var4.a(c15VarP3.e(), i63Var.J, sdVar.getDensity()), c15VarP3.a, c15VarP3.b);
                if (regionJ != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionJ);
                }
            }
        }
    }

    public final Rect f(pm5 pm5Var) {
        zn2 zn2Var = pm5Var.b;
        return H(zn2Var.a, zn2Var.b, zn2Var.c, zn2Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x0037, TryCatch #2 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005c, B:28:0x006e, B:30:0x0076, B:32:0x007f, B:20:0x0046, B:23:0x004d), top: B:67:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #2 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005c, B:28:0x006e, B:30:0x0076, B:32:0x007f, B:20:0x0046, B:23:0x004d), top: B:67:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x008a A[Catch: all -> 0x0099, LOOP:0: B:34:0x0088->B:35:0x008a, LOOP_END, TryCatch #3 {all -> 0x0099, blocks: (B:33:0x0084, B:35:0x008a, B:38:0x009c, B:40:0x00a4), top: B:69:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4 A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #3 {all -> 0x0099, blocks: (B:33:0x0084, B:35:0x008a, B:38:0x009c, B:40:0x00a4), top: B:69:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0107, code lost:
    
        if (com.aibrowser.runtime.he.x(r4, r2) == r7) goto L57;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0107 -> B:58:0x010a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(com.aibrowser.runtime.h11 r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.zd.g(com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    public final boolean h(int i, long j, boolean z) {
        tm5 tm5Var;
        int i2;
        if (qp2.o(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            tn2 tn2VarN = n();
            if (!c34.b(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    tm5Var = rm5.w;
                } else {
                    if (z) {
                        lw.q();
                        return false;
                    }
                    tm5Var = rm5.v;
                }
                Object[] objArr = tn2VarN.c;
                long[] jArr = tn2VarN.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j2) < 128) {
                                    pm5 pm5Var = (pm5) objArr[(i3 << 3) + i6];
                                    zn2 zn2Var = pm5Var.b;
                                    float f = zn2Var.a;
                                    i2 = i4;
                                    float f2 = zn2Var.b;
                                    float f3 = zn2Var.c;
                                    float f4 = zn2Var.d;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((fIntBitsToFloat2 < f4) & (fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) {
                                        Object objG = pm5Var.a.d.k.g(tm5Var);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        vd5 vd5Var = (vd5) objG;
                                        if (vd5Var != null) {
                                            z72 z72Var = vd5Var.a;
                                            if (i < 0) {
                                                if (((Number) z72Var.a()).floatValue() > 0.0f) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) z72Var.a()).floatValue() < ((Number) vd5Var.b.a()).floatValue()) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void i() {
        Trace.beginSection("Compose:semantics:sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (q()) {
                w(this.n.getSemanticsOwner().a(), this.R);
            }
            Trace.endSection();
            Trace.beginSection("Compose:semantics:sendSemanticsPropertyChangeEvents");
            try {
                C(n());
                Trace.endSection();
                Trace.beginSection("Compose:semantics:updateSemanticsNodesCopyAndPanes");
                try {
                    L();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent j(int i, int i2) {
        pm5 pm5Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        sd sdVar = this.n;
        accessibilityEventObtain.setPackageName(sdVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(sdVar, i);
        if (q() && (pm5Var = (pm5) n().b(i)) != null) {
            nm5 nm5Var = pm5Var.a;
            accessibilityEventObtain.setPassword(nm5Var.d.k.c(rm5.N));
            Object objG = nm5Var.d.k.g(rm5.o);
            if (objG == null) {
                objG = null;
            }
            i48.c(accessibilityEventObtain, qp2.o(objG, Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent k(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventJ = j(i, 8192);
        if (num != null) {
            accessibilityEventJ.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventJ.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventJ.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventJ.getText().add(charSequence);
        }
        return accessibilityEventJ;
    }

    public final int l(nm5 nm5Var) {
        hm5 hm5Var = nm5Var.d;
        if (!hm5Var.k.c(rm5.a)) {
            tm5 tm5Var = rm5.H;
            if (hm5Var.k.c(tm5Var)) {
                return (int) (((zb6) hm5Var.b(tm5Var)).a & 4294967295L);
            }
        }
        return this.D;
    }

    public final int m(nm5 nm5Var) {
        hm5 hm5Var = nm5Var.d;
        if (!hm5Var.k.c(rm5.a)) {
            tm5 tm5Var = rm5.H;
            if (hm5Var.k.c(tm5Var)) {
                return (int) (((zb6) hm5Var.b(tm5Var)).a >> 32);
            }
        }
        return this.D;
    }

    public final tn2 n() {
        if (this.H) {
            this.H = false;
            sd sdVar = this.n;
            this.J = b91.v(sdVar.getSemanticsOwner(), new t4((byte) 2));
            if (q()) {
                et3 et3Var = this.J;
                Resources resources = sdVar.getContext().getResources();
                ct3 ct3Var = this.L;
                ct3Var.a();
                ct3 ct3Var2 = this.M;
                ct3Var2.a();
                pm5 pm5Var = (pm5) et3Var.b(-1);
                nm5 nm5Var = pm5Var != null ? pm5Var.a : null;
                nm5Var.getClass();
                ArrayList arrayListB = wm5.b(nm5Var, new f0(et3Var, (byte) 7), new f0(resources, (byte) 8), qp2.V(nm5Var));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((nm5) arrayListB.get(i - 1)).f;
                        int i3 = ((nm5) arrayListB.get(i)).f;
                        ct3Var.f(i2, i3);
                        ct3Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.J;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.s = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.s = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.q;
        if (accessibilityManager.isEnabled()) {
            this.s = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.n.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.U);
        AccessibilityManager accessibilityManager = this.q;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:4:0x0014->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:37:0x0078 BREAK  A[LOOP:0: B:4:0x0014->B:36:0x0075], SYNTHETIC] */
    public final c15 p(nm5 nm5Var, Rect rect, bq5 bq5Var) {
        yd ydVar = new yd(bq5Var);
        i63 i63Var = nm5Var.c;
        kq3 kq3Var = i63Var.P.f;
        hc1 hc1Var = null;
        if ((kq3Var.n & 8) != 0) {
            loop0: while (kq3Var != null) {
                if ((kq3Var.m & 8) == 0) {
                    if ((kq3Var.n & 8) != 0) {
                        break;
                        break;
                    }
                    kq3Var = kq3Var.p;
                } else {
                    kq3 kq3VarM = kq3Var;
                    nu3 nu3Var = null;
                    while (kq3VarM != null) {
                        if (kq3VarM instanceof km5) {
                            ((km5) kq3VarM).Q0(ydVar);
                            if (ydVar.b()) {
                                hc1Var = kq3VarM;
                                break loop0;
                            }
                        } else if ((kq3VarM.m & 8) != 0 && (kq3VarM instanceof ic1)) {
                            int i = 0;
                            for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                if ((kq3Var2.m & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        kq3VarM = kq3Var2;
                                    } else {
                                        if (nu3Var == null) {
                                            nu3Var = new nu3(0, new kq3[16]);
                                        }
                                        if (kq3VarM != null) {
                                            nu3Var.b(kq3VarM);
                                            kq3VarM = null;
                                        }
                                        nu3Var.b(kq3Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        kq3VarM = t60.M(nu3Var);
                    }
                    if ((kq3Var.n & 8) != 0) {
                        break;
                    }
                    kq3Var = kq3Var.p;
                }
            }
        }
        hc1 hc1Var2 = (km5) hc1Var;
        if (hc1Var2 == null || !((kq3) hc1Var2).k.x) {
            return fo2.h(i63Var.P.d, false);
        }
        qz3 qz3VarP = t60.P(hc1Var2);
        c15 c15VarG = fo2.n(qz3VarP).g(qz3VarP, false);
        Rect rectH = H(c15VarG.a, c15VarG.b, c15VarG.c, c15VarG.d);
        float f = rectH.left - rect.left;
        float f2 = rectH.top - rect.top;
        return new c15(f, f2, rectH.width() + f, rectH.height() + f2);
    }

    public final boolean q() {
        AccessibilityManager accessibilityManager = this.q;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.s;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.s = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void r(i63 i63Var) {
        if (this.F.add(i63Var)) {
            this.G.l(nm6.a);
        }
    }

    public final int v(int i) {
        if (i == this.n.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    public final void w(nm5 nm5Var, om5 om5Var) {
        int[] iArr = do2.a;
        ft3 ft3Var = new ft3();
        List listI = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
        i63 i63Var = nm5Var.c;
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            nm5 nm5Var2 = (nm5) listI.get(i);
            tn2 tn2VarN = n();
            int i2 = nm5Var2.f;
            if (tn2VarN.a(i2)) {
                if (!om5Var.b.b(i2)) {
                    r(i63Var);
                    return;
                }
                ft3Var.a(i2);
            }
        }
        ft3 ft3Var2 = om5Var.b;
        int[] iArr2 = ft3Var2.b;
        long[] jArr = ft3Var2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !ft3Var.b(iArr2[(i3 << 3) + i5])) {
                            r(i63Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listI2 = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            nm5 nm5Var3 = (nm5) listI2.get(i6);
            om5 om5Var2 = (om5) this.Q.b(nm5Var3.f);
            if (om5Var2 != null && n().a(nm5Var3.f)) {
                w(nm5Var3, om5Var2);
            }
        }
    }

    public final boolean x(AccessibilityEvent accessibilityEvent) {
        if (!q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.y = true;
        }
        try {
            return ((Boolean) this.p.A(accessibilityEvent)).booleanValue();
        } finally {
            this.y = false;
        }
    }

    public final boolean y(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !q()) {
            return false;
        }
        AccessibilityEvent accessibilityEventJ = j(i, i2);
        if (num != null) {
            accessibilityEventJ.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventJ.setContentDescription(bg3.a(list, ",", null, 62));
        }
        return x(accessibilityEventJ);
    }
}
