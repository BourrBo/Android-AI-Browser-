package com.aibrowser.runtime;

import android.graphics.Color;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vk {
    public static final Set a = ix.f1(new String[]{"standalone", "minimal-ui", "fullscreen", "browser"});

    public static final ou6 a(String str) {
        Object a65Var;
        int port;
        try {
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            if (scheme != null) {
                Locale locale = Locale.ROOT;
                String lowerCase = scheme.toLowerCase(locale);
                lowerCase.getClass();
                String host = uri.getHost();
                if (host != null) {
                    String lowerCase2 = host.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (ix.f1(new String[]{"http", "https"}).contains(lowerCase) && uri.getUserInfo() == null) {
                        if (uri.getPort() >= 0) {
                            port = uri.getPort();
                        } else {
                            port = lowerCase.equals("https") ? 443 : 80;
                        }
                        a65Var = new ou6(lowerCase, port, lowerCase2);
                        return (ou6) (a65Var instanceof a65 ? null : a65Var);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final bd0 b(gu6 gu6Var, String str) throws IOException {
        Object a65Var;
        ou6 ou6VarA;
        Object a65Var2;
        String str2 = gu6Var.b;
        String str3 = gu6Var.a;
        try {
            a65Var = gu2.g(nt2.d.c(str));
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Object objValueOf = null;
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        yu2 yu2Var = (yu2) a65Var;
        if (yu2Var != null && (ou6VarA = a(str3)) != null && ou6VarA.a.equals("https") && qp2.o(a(str2), ou6VarA)) {
            URI uri = new URI(str2);
            String strC = c(yu2Var, "start_url");
            if (!j06.o0(strC)) {
                str3 = strC;
            }
            String string = uri.resolve(str3).toString();
            string.getClass();
            String string2 = new URI(string).resolve(".").toString();
            string2.getClass();
            String strC2 = c(yu2Var, "scope");
            if (!j06.o0(strC2)) {
                string2 = strC2;
            }
            String string3 = uri.resolve(string2).toString();
            string3.getClass();
            if (qp2.o(a(string), ou6VarA) && qp2.o(a(string3), ou6VarA)) {
                String path = new URI(string).normalize().getPath();
                if (path == null) {
                    path = "";
                }
                String path2 = new URI(string3).normalize().getPath();
                String str4 = path2 != null ? path2 : "";
                int i = 0;
                if (q06.c0(path, str4, false)) {
                    String strJ0 = j06.J0(120, j06.K0(c(yu2Var, "name")).toString());
                    String strJ1 = j06.J0(40, j06.K0(c(yu2Var, "short_name")).toString());
                    String str5 = j06.o0(strJ0) ? strJ1 : strJ0;
                    if (!j06.o0(str5)) {
                        String strC3 = c(yu2Var, "display");
                        if (j06.o0(strC3)) {
                            strC3 = "standalone";
                        }
                        Locale locale = Locale.ROOT;
                        locale.getClass();
                        String lowerCase = strC3.toLowerCase(locale);
                        lowerCase.getClass();
                        String str6 = a.contains(lowerCase) ? lowerCase : null;
                        if (str6 != null) {
                            String strC4 = c(yu2Var, "theme_color");
                            if (j06.o0(strC4)) {
                                strC4 = null;
                            }
                            if (strC4 != null) {
                                String strW0 = j06.w0("#", j06.K0(strC4).toString());
                                int length = strW0.length();
                                if (length == 3) {
                                    ArrayList arrayList = new ArrayList();
                                    while (i < strW0.length()) {
                                        char cCharAt = strW0.charAt(i);
                                        ns0.s0(arrayList, qp2.W(Character.valueOf(cCharAt), Character.valueOf(cCharAt)));
                                        i++;
                                    }
                                    strW0 = "FF".concat(is0.L0(arrayList, "", null, null, null, 62));
                                } else if (length == 4) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (i < strW0.length()) {
                                        char cCharAt2 = strW0.charAt(i);
                                        ns0.s0(arrayList2, qp2.W(Character.valueOf(cCharAt2), Character.valueOf(cCharAt2)));
                                        i++;
                                    }
                                    strW0 = is0.L0(arrayList2, "", null, null, null, 62);
                                } else if (length == 6) {
                                    strW0 = "FF".concat(strW0);
                                } else if (length != 8) {
                                    try {
                                        a65Var2 = Long.valueOf(((long) Color.parseColor(strC4)) & 4294967295L);
                                    } catch (Throwable th2) {
                                        a65Var2 = new a65(th2);
                                    }
                                    objValueOf = (Long) (a65Var2 instanceof a65 ? null : a65Var2);
                                }
                                Long lE0 = q06.e0(16, strW0);
                                if (lE0 != null) {
                                    objValueOf = Long.valueOf(lE0.longValue() & 4294967295L);
                                }
                            }
                            Long l = objValueOf;
                            String str7 = gu6Var.b;
                            if (j06.o0(strJ1)) {
                                strJ1 = str5;
                            }
                            return new bd0(str7, string, string3, str5, j06.J0(40, strJ1), str6, l);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final String c(yu2 yu2Var, String str) {
        eu2 eu2Var = (eu2) yu2Var.get(str);
        String strA = null;
        if (eu2Var != null) {
            ev2 ev2VarH = gu2.h(eu2Var);
            if (!(ev2VarH instanceof uu2)) {
                strA = ev2VarH.a();
            }
        }
        return strA == null ? "" : strA;
    }
}
