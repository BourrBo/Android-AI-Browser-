package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vg2 {
    public static final ce2[] a;
    public static final Map b;

    static {
        ce2 ce2Var = new ce2(ce2.i, "");
        xf0 xf0Var = ce2.f;
        ce2 ce2Var2 = new ce2(xf0Var, "GET");
        ce2 ce2Var3 = new ce2(xf0Var, "POST");
        xf0 xf0Var2 = ce2.g;
        ce2 ce2Var4 = new ce2(xf0Var2, "/");
        ce2 ce2Var5 = new ce2(xf0Var2, "/index.html");
        xf0 xf0Var3 = ce2.h;
        ce2 ce2Var6 = new ce2(xf0Var3, "http");
        ce2 ce2Var7 = new ce2(xf0Var3, "https");
        xf0 xf0Var4 = ce2.e;
        ce2[] ce2VarArr = {ce2Var, ce2Var2, ce2Var3, ce2Var4, ce2Var5, ce2Var6, ce2Var7, new ce2(xf0Var4, "200"), new ce2(xf0Var4, "204"), new ce2(xf0Var4, "206"), new ce2(xf0Var4, "304"), new ce2(xf0Var4, "400"), new ce2(xf0Var4, "404"), new ce2(xf0Var4, "500"), new ce2("accept-charset", ""), new ce2("accept-encoding", "gzip, deflate"), new ce2("accept-language", ""), new ce2("accept-ranges", ""), new ce2("accept", ""), new ce2("access-control-allow-origin", ""), new ce2("age", ""), new ce2("allow", ""), new ce2("authorization", ""), new ce2("cache-control", ""), new ce2("content-disposition", ""), new ce2("content-encoding", ""), new ce2("content-language", ""), new ce2("content-length", ""), new ce2("content-location", ""), new ce2("content-range", ""), new ce2("content-type", ""), new ce2("cookie", ""), new ce2("date", ""), new ce2("etag", ""), new ce2("expect", ""), new ce2("expires", ""), new ce2("from", ""), new ce2("host", ""), new ce2("if-match", ""), new ce2("if-modified-since", ""), new ce2("if-none-match", ""), new ce2("if-range", ""), new ce2("if-unmodified-since", ""), new ce2("last-modified", ""), new ce2("link", ""), new ce2("location", ""), new ce2("max-forwards", ""), new ce2("proxy-authenticate", ""), new ce2("proxy-authorization", ""), new ce2("range", ""), new ce2("referer", ""), new ce2("refresh", ""), new ce2("retry-after", ""), new ce2("server", ""), new ce2("set-cookie", ""), new ce2("strict-transport-security", ""), new ce2("transfer-encoding", ""), new ce2("user-agent", ""), new ce2("vary", ""), new ce2("via", ""), new ce2("www-authenticate", "")};
        a = ce2VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(ce2VarArr[i].a)) {
                linkedHashMap.put(ce2VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(xf0 xf0Var) throws IOException {
        xf0Var.getClass();
        int iD = xf0Var.d();
        for (int i = 0; i < iD; i++) {
            byte bI = xf0Var.i(i);
            if (65 <= bI && bI < 91) {
                lw.u("PROTOCOL_ERROR response malformed: mixed case name: ".concat(xf0Var.s()));
                return;
            }
        }
    }
}
