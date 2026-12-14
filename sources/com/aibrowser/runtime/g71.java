package com.aibrowser.runtime;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g71 {
    public static final gs4 h = new gs4("safe_search");
    public static final gs4 i = new gs4("selected_engine");
    public static final gs4 j = new gs4("ai_browser_base_url");
    public static final gs4 k = new gs4("ai_browser_authenticated");
    public static final gs4 l = new gs4("ai_browser_certificate_pins");
    public static final gs4 m = new gs4("ai_browser_trust_paired_certificate");
    public static final gs4 n = new gs4("ai_browser_paired_certificate");
    public final k51 a;
    public final wr1 b;
    public final String c;
    public final d45 d;
    public final b71 e;
    public final b71 f;
    public final sj3 g;

    public g71(Context context, wr1 wr1Var) {
        wr1Var.getClass();
        byte b = 0;
        k51 k51Var = (k51) h71.b.a(h71.a[0], context);
        this.a = k51Var;
        this.b = wr1Var;
        kg5.n.getClass();
        this.c = wz7.h("");
        byte b2 = 1;
        this.d = new d45((Object) new v12(k51Var.getData(), new q61((byte) 2), b2), (byte) 13);
        this.e = new b71(new v12(k51Var.getData(), new v61(3, null), b2), this, b);
        this.f = new b71(new v12(k51Var.getData(), new q61(b), b2), this, b2);
        this.g = new sj3((Object) new v12(k51Var.getData(), new q61(b2), b2), (byte) 14);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
    
        if (r6.b.b("ai-browser-lan", r0) == r5) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r7, com.aibrowser.runtime.h11 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aibrowser.runtime.r61
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.r61 r0 = (com.aibrowser.runtime.r61) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.aibrowser.runtime.r61 r0 = new com.aibrowser.runtime.r61
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.k
            int r1 = r0.m
            r2 = 2
            r3 = 1
            r4 = 0
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            com.aibrowser.runtime.et2.M(r8)
            goto L74
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r4
        L31:
            com.aibrowser.runtime.et2.M(r8)
            goto L67
        L35:
            com.aibrowser.runtime.et2.M(r8)
            if (r7 == 0) goto L56
            boolean r8 = com.aibrowser.runtime.j06.o0(r7)
            if (r8 != 0) goto L41
            goto L42
        L41:
            r7 = r4
        L42:
            if (r7 == 0) goto L56
            com.aibrowser.runtime.wz7 r8 = com.aibrowser.runtime.kg5.n
            r8.getClass()
            java.lang.String r7 = com.aibrowser.runtime.wz7.h(r7)
            if (r7 == 0) goto L50
            goto L57
        L50:
            java.lang.String r6 = "AI Browser Search server must be a valid HTTPS URL."
            com.aibrowser.runtime.lw.n(r6)
            return r4
        L56:
            r7 = r4
        L57:
            com.aibrowser.runtime.q6 r8 = new com.aibrowser.runtime.q6
            r8.<init>(r7, r6, r4)
            r0.m = r3
            com.aibrowser.runtime.k51 r7 = r6.a
            java.lang.Object r7 = com.aibrowser.runtime.hw2.g(r7, r8, r0)
            if (r7 != r5) goto L67
            goto L73
        L67:
            r0.m = r2
            com.aibrowser.runtime.wr1 r6 = r6.b
            java.lang.String r7 = "ai-browser-lan"
            java.lang.Object r6 = r6.b(r7, r0)
            if (r6 != r5) goto L74
        L73:
            return r5
        L74:
            com.aibrowser.runtime.nm6 r6 = com.aibrowser.runtime.nm6.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.g71.a(java.lang.String, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, Set set, String str2, h11 h11Var) {
        s61 s61Var;
        if (h11Var instanceof s61) {
            s61Var = (s61) h11Var;
            int i2 = s61Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s61Var.m = i2 - Integer.MIN_VALUE;
            } else {
                s61Var = new s61(this, h11Var);
            }
        } else {
            s61Var = new s61(this, h11Var);
        }
        Object obj = s61Var.k;
        int i3 = s61Var.m;
        if (i3 == 0) {
            et2.M(obj);
            kg5.n.getClass();
            String strH = wz7.h(str);
            if (strH == null) {
                lw.n("Paired search server must use a valid HTTPS URL.");
                return null;
            }
            LinkedHashSet linkedHashSetN = bt7.N(bt7.M(set));
            if (linkedHashSetN == null) {
                lw.n("Required value was null.");
                return null;
            }
            g11 g11Var = null;
            LinkedHashSet linkedHashSet = !linkedHashSetN.isEmpty() ? linkedHashSetN : null;
            if (linkedHashSet == null) {
                lw.r("Paired search server requires a certificate pin.");
                return null;
            }
            l21 l21Var = new l21(strH, linkedHashSet, str2, g11Var, (byte) 1);
            s61Var.m = 1;
            Object objG = hw2.g(this.a, l21Var, s61Var);
            e31 e31Var = e31.k;
            if (objG == e31Var) {
                return e31Var;
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(kg5 kg5Var, h11 h11Var) {
        t61 t61Var;
        if (h11Var instanceof t61) {
            t61Var = (t61) h11Var;
            int i2 = t61Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t61Var.m = i2 - Integer.MIN_VALUE;
            } else {
                t61Var = new t61(this, h11Var);
            }
        } else {
            t61Var = new t61(this, h11Var);
        }
        Object obj = t61Var.k;
        int i3 = t61Var.m;
        g11 g11Var = null;
        if (i3 == 0) {
            et2.M(obj);
            q6 q6Var = new q6((Object) kg5Var, (Object) this, g11Var, (byte) 6);
            t61Var.m = 1;
            Object objG = hw2.g(this.a, q6Var, t61Var);
            e31 e31Var = e31.k;
            if (objG == e31Var) {
                return e31Var;
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ob5 ob5Var, h11 h11Var) {
        u61 u61Var;
        if (h11Var instanceof u61) {
            u61Var = (u61) h11Var;
            int i2 = u61Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u61Var.m = i2 - Integer.MIN_VALUE;
            } else {
                u61Var = new u61(this, h11Var);
            }
        } else {
            u61Var = new u61(this, h11Var);
        }
        Object obj = u61Var.k;
        int i3 = u61Var.m;
        g11 g11Var = null;
        if (i3 == 0) {
            et2.M(obj);
            tu tuVar = new tu((byte) 6, g11Var, ob5Var);
            u61Var.m = 1;
            Object objG = hw2.g(this.a, tuVar, u61Var);
            e31 e31Var = e31.k;
            if (objG == e31Var) {
                return e31Var;
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }
}
