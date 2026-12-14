package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y45 {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final zh2 b;
    public String c;
    public yh2 d;
    public final rr e = new rr((byte) 6);
    public final fe2 f;
    public im3 g;
    public final boolean h;
    public final oz5 i;
    public final r52 j;
    public w45 k;

    public y45(String str, zh2 zh2Var, String str2, he2 he2Var, im3 im3Var, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = zh2Var;
        this.c = str2;
        this.g = im3Var;
        this.h = z;
        if (he2Var != null) {
            this.f = ki6.d(he2Var);
        } else {
            this.f = new fe2();
        }
        if (z2) {
            this.j = new r52((byte) 0);
            return;
        }
        if (z3) {
            oz5 oz5Var = new oz5((byte) 18);
            this.i = oz5Var;
            im3 im3Var2 = ws3.g;
            im3Var2.getClass();
            if (im3Var2.b.equals("multipart")) {
                oz5Var.m = im3Var2;
            } else {
                zu3.o("multipart != ", im3Var2);
                throw null;
            }
        }
    }

    public final void a(String str, String str2, boolean z) {
        r52 r52Var = this.j;
        if (z) {
            r52Var.getClass();
            str.getClass();
            r52Var.a.add(yu7.b(str, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", true, false, true, false, 83));
            r52Var.b.add(yu7.b(str2, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", true, false, true, false, 83));
            return;
        }
        r52Var.getClass();
        str.getClass();
        r52Var.a.add(yu7.b(str, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
        r52Var.b.add(yu7.b(str2, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
    }

    public final void b(String str, String str2, boolean z) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                m35 m35Var = im3.d;
                this.g = oq8.a(str2);
                return;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(ps4.k("Malformed content type: ", str2), e);
            }
        }
        fe2 fe2Var = this.f;
        if (!z) {
            fe2Var.b(str, str2);
            return;
        }
        fe2Var.getClass();
        str.getClass();
        str2.getClass();
        ki6.g(str);
        ki6.a(fe2Var, str, str2);
    }

    public final void c(he2 he2Var, w45 w45Var) {
        oz5 oz5Var = this.i;
        oz5Var.getClass();
        w45Var.getClass();
        if (he2Var.a("Content-Type") != null) {
            lw.n("Unexpected header: Content-Type");
        } else if (he2Var.a("Content-Length") != null) {
            lw.n("Unexpected header: Content-Length");
        } else {
            ((ArrayList) oz5Var.n).add(new vs3(he2Var, w45Var));
        }
    }

    public final void d(String str, String str2, boolean z) {
        yh2 yh2Var;
        zh2 zh2Var = this.b;
        String str3 = this.c;
        if (str3 != null) {
            try {
                yh2Var = new yh2();
                yh2Var.d(zh2Var, str3);
            } catch (IllegalArgumentException unused) {
                yh2Var = null;
            }
            this.d = yh2Var;
            if (yh2Var == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(zh2Var);
                String str4 = this.c;
                sb.append(", Relative: ");
                sb.append(str4);
                throw new IllegalArgumentException(sb.toString());
            }
            this.c = null;
        }
        yh2 yh2Var2 = this.d;
        if (!z) {
            yh2Var2.a(str, str2);
            return;
        }
        yh2Var2.getClass();
        str.getClass();
        ArrayList arrayList = yh2Var2.g;
        if (arrayList == null) {
            arrayList = new ArrayList();
            yh2Var2.g = arrayList;
        }
        arrayList.add(yu7.a(str, 0, 0, " \"'<>#&=", 83));
        ArrayList arrayList2 = yh2Var2.g;
        arrayList2.getClass();
        arrayList2.add(str2 != null ? yu7.a(str2, 0, 0, " \"'<>#&=", 83) : null);
    }
}
