package com.aibrowser.runtime;

import android.app.Application;
import android.graphics.Typeface;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wz7 implements t21, ow, qw, tf0, k34, n31, dv0 {
    public static final /* synthetic */ wz7 l = new wz7(1);
    public static final i5 m = new i5(16);
    public static final tv0 n = new tv0(14);
    public static final tv0 o = new tv0(15);
    public static final tv0 p = new tv0(16);
    public static final tv0 q = new tv0(17);
    public static final t4 r = new t4(16);
    public static final wz7 s = new wz7(2);
    public static final /* synthetic */ wz7 t = new wz7(3);
    public static final wz7 u = new wz7(4);
    public static final wz7 v = new wz7(5);
    public static final wz7 w = new wz7(6);
    public static final wz7 x = new wz7(7);
    public final /* synthetic */ byte k;

    public /* synthetic */ wz7(byte b) {
        this.k = b;
    }

    public static Typeface c(String str, k52 k52Var, int i) {
        if (i == 0 && qp2.o(k52Var, k52.m) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        if (i == 0 && qp2.o(k52Var, k52.p) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), k52Var.k, i == 1);
    }

    public static kg5 d(String str) {
        Object next;
        wt1 wt1Var = kg5.t;
        wt1Var.getClass();
        x0 x0Var = new x0(wt1Var, (byte) 0);
        do {
            if (!x0Var.hasNext()) {
                next = null;
                break;
            }
            next = x0Var.next();
        } while (!((kg5) next).k.equals(str));
        kg5 kg5Var = (kg5) next;
        return kg5Var == null ? kg5.r : kg5Var;
    }

    public static String f(String str) throws UnsupportedEncodingException {
        str.getClass();
        String strEncode = URLEncoder.encode(str, StandardCharsets.UTF_8.name());
        strEncode.getClass();
        return "https://search.brave.com/images?q=".concat(q06.a0(strEncode, "+", "%20"));
    }

    public static String h(String str) {
        Object a65Var;
        try {
            String string = str != null ? j06.K0(str).toString() : null;
            if (string == null) {
                string = "";
            }
            URI uri = new URI(string);
            if (!q06.V(uri.getScheme(), "https", true)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String host = uri.getHost();
            if (host == null || j06.o0(host)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String string2 = uri.toString();
            string2.getClass();
            a65Var = j06.L0(string2, '/');
            return (String) (a65Var instanceof a65 ? null : a65Var);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
    }

    public static String j(String str, String str2) {
        Object a65Var;
        Object next;
        Object next2;
        String str3;
        String strDecode;
        try {
            URI uri = new URI(str);
            String strH = h(str2);
            URI uri2 = strH != null ? new URI(strH.concat("/search")) : null;
            byte b = 0;
            kg5 kg5Var = kg5.o;
            if (uri2 == null || !q06.V(uri.getHost(), uri2.getHost(), true) || !qp2.o(uri.getPath(), uri2.getPath())) {
                wt1 wt1Var = kg5.t;
                ArrayList arrayList = new ArrayList();
                wt1Var.getClass();
                x0 x0Var = new x0(wt1Var, b);
                while (x0Var.hasNext()) {
                    Object next3 = x0Var.next();
                    if (((kg5) next3) != kg5Var) {
                        arrayList.add(next3);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    URI uri3 = new URI(((kg5) next).l);
                    if (q06.V(uri.getHost(), uri3.getHost(), true) && qp2.o(uri.getPath(), uri3.getPath())) {
                        break;
                    }
                }
                kg5Var = (kg5) next;
            }
            if (kg5Var == null) {
                return null;
            }
            String rawQuery = uri.getRawQuery();
            if (rawQuery == null) {
                rawQuery = "";
            }
            Iterator it2 = hn5.O(new os0(j06.A0(rawQuery, new char[]{'&'}, 6), (byte) 0), new uc5((byte) 7)).iterator();
            do {
                ez1 ez1Var = (ez1) it2;
                if (!ez1Var.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = ez1Var.next();
            } while (!qp2.o((String) ((List) next2).get(0), kg5Var.m));
            List list = (List) next2;
            if (list == null || (str3 = (String) list.get(1)) == null || (strDecode = URLDecoder.decode(str3, StandardCharsets.UTF_8.name())) == null || j06.o0(strDecode)) {
                a65Var = strDecode;
                a65Var = null;
            }
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        a65Var = strDecode;
        return (String) (a65Var instanceof a65 ? null : a65Var);
    }

    @Override // com.aibrowser.runtime.tf0
    public byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // com.aibrowser.runtime.ow, com.aibrowser.runtime.qw
    public float b() {
        return 0.0f;
    }

    @Override // com.aibrowser.runtime.ow
    public void c0(wc1 wc1Var, int i, int[] iArr, p53 p53Var, int[] iArr2) {
        if (p53Var == p53.k) {
            ds3.a0(i, iArr, iArr2, false);
        } else {
            ds3.a0(i, iArr, iArr2, true);
        }
    }

    @Override // com.aibrowser.runtime.qw
    public void g(int i, cm3 cm3Var, int[] iArr, int[] iArr2) {
        ds3.a0(i, iArr, iArr2, false);
    }

    @Override // com.aibrowser.runtime.dv0
    public Object k(x55 x55Var) {
        switch (this.k) {
            case 22:
                return new lp3();
            case 23:
                return new lr0((byte) 0);
            default:
                return new tn8((ip3) x55Var.y(ip3.class));
        }
    }

    public String toString() {
        switch (this.k) {
            case lo8.a /* 9 */:
                return "Arrangement#Center";
            case 11:
                return "Empty";
            case 21:
                int iHashCode = hashCode();
                rl3.u(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return ps4.m("CreationExtras.Key@", string, "<", f35.a.b(Application.class).C(), ">");
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.k34
    public int e(int i) {
        return i;
    }

    @Override // com.aibrowser.runtime.k34
    public int i(int i) {
        return i;
    }
}
