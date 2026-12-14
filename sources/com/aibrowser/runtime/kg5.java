package com.aibrowser.runtime;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.kg5[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.kg5[]) from 0x0080: CONSTRUCTOR (r0v1 com.aibrowser.runtime.kg5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:129) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kg5 {
    o("ai_browser", "", "q"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("google", "https://www.google.com/search?q=", "q"),
    p("duckduckgo", "https://duckduckgo.com/?q=", "q"),
    q("bing", "https://www.bing.com/search?q=", "q"),
    r("brave", "https://search.brave.com/search?q=", "q"),
    /* JADX INFO: Fake field, exist only in values array */
    EF89("startpage", "https://www.startpage.com/sp/search?query=", "query"),
    /* JADX INFO: Fake field, exist only in values array */
    EF103("kagi", "https://kagi.com/search?q=", "q"),
    /* JADX INFO: Fake field, exist only in values array */
    EF117("wikipedia", "https://en.wikipedia.org/w/index.php?search=", "search");

    public static final wz7 n = new wz7(18);
    public static final /* synthetic */ wt1 t;
    public final String k;
    public final String l;
    public final String m;

    static {
        t = new wt1(new kg5[]{r0, r1, r2, r3, r4, new kg5("startpage", "https://www.startpage.com/sp/search?query=", "query"), new kg5("kagi", "https://kagi.com/search?q=", "q"), new kg5("wikipedia", "https://en.wikipedia.org/w/index.php?search=", "search")});
    }

    public kg5(String str, String str2, String str3) {
        super(str, i);
        this.k = str;
        this.l = str2;
        this.m = str3;
    }

    public static kg5 valueOf(String str) {
        return (kg5) Enum.valueOf(kg5.class, str);
    }

    public static kg5[] values() {
        return (kg5[]) s.clone();
    }

    public final String a(String str, String str2) throws UnsupportedEncodingException {
        String str3;
        str.getClass();
        if (this == o) {
            n.getClass();
            String strH = wz7.h(str2);
            if (strH == null) {
                lw.n("AI Browser Search requires a valid HTTPS server URL.");
                return null;
            }
            str3 = ((Object) strH) + "/search?q=";
        } else {
            str3 = this.l;
        }
        String strEncode = URLEncoder.encode(str, StandardCharsets.UTF_8.name());
        strEncode.getClass();
        return str3.concat(q06.a0(strEncode, "+", "%20"));
    }
}
