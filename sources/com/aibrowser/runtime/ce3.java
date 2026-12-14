package com.aibrowser.runtime;

import java.net.IDN;
import java.net.URI;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ce3 extends j92 implements p82 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce3(tv tvVar) {
        super(3, tvVar, tv.class, "upgradeLegacy", "upgradeLegacy([C[CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.r = (byte) 1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        Object a65Var;
        String string;
        String str;
        byte b = this.r;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                s85 s85Var = (s85) obj;
                ((Number) obj2).intValue();
                g11 g11Var = (g11) obj3;
                q50 q50Var = (q50) obj4;
                switch (q50Var.e) {
                    case 0:
                        return le8.c(g11Var, new p50(s85Var, (byte) 0), ((r50) q50Var.f).a, true, false);
                    case 1:
                        return le8.c(g11Var, new p50(s85Var, (byte) 1), ((fk1) q50Var.f).a, true, false);
                    default:
                        return le8.c(g11Var, new p50(s85Var, (byte) 2), ((xe2) q50Var.f).a, true, false);
                }
            case 1:
                return ((tv) obj4).j((char[]) obj, (char[]) obj2, (g11) obj3);
            default:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                String str4 = (String) obj3;
                str2.getClass();
                str3.getClass();
                str4.getClass();
                mj4 mj4Var = (mj4) obj4;
                mj4Var.getClass();
                if (((Boolean) mj4Var.d.getValue()).booleanValue()) {
                    try {
                        if (j06.f0(str2, "://", false)) {
                            string = j06.K0(str2).toString();
                        } else {
                            string = "https://" + j06.K0(str2).toString();
                        }
                        URI uri = new URI(string);
                        if (!q06.V(uri.getScheme(), "https", true) && !q06.V(uri.getScheme(), "http", true)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (uri.getUserInfo() != null) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        String host = uri.getHost();
                        if (host == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        String ascii = IDN.toASCII(host);
                        ascii.getClass();
                        Locale locale = Locale.ROOT;
                        String lowerCase = ascii.toLowerCase(locale);
                        lowerCase.getClass();
                        int port = uri.getPort();
                        Integer numValueOf = Integer.valueOf(port);
                        if (port > 0) {
                            String scheme = uri.getScheme();
                            scheme.getClass();
                            if (port == (scheme.equalsIgnoreCase("https") ? 443 : 80)) {
                                numValueOf = null;
                            }
                        } else {
                            numValueOf = null;
                        }
                        String scheme2 = uri.getScheme();
                        scheme2.getClass();
                        String lowerCase2 = scheme2.toLowerCase(locale);
                        lowerCase2.getClass();
                        if (numValueOf != null) {
                            str = ":" + numValueOf.intValue();
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            str = "";
                        }
                        a65Var = lowerCase2 + "://" + lowerCase + str;
                        if (a65Var instanceof a65) {
                            a65Var = null;
                        }
                        String str5 = (String) a65Var;
                        if (str5 == null || j06.o0(str3) || str4.length() == 0) {
                            xy5 xy5Var = mj4Var.e;
                            xy5Var.getClass();
                            xy5Var.j(null, "invalid_input");
                        } else {
                            qp2.U(b91.D(mj4Var), null, null, new kj4(mj4Var, str5, str4, str3, (g11) null), 3);
                        }
                    } catch (Throwable th) {
                        a65Var = new a65(th);
                    }
                }
                return nm6.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ce3(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }
}
