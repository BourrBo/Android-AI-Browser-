package com.aibrowser.runtime;

import android.app.DownloadManager;
import android.net.Uri;
import android.os.Environment;
import android.view.textclassifier.TextClassifier;
import android.webkit.URLUtil;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cf extends x26 implements o82 {
    public final /* synthetic */ byte k = 1;
    public boolean l;
    public /* synthetic */ Object m;
    public long n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(fo4 fo4Var, CharSequence charSequence, long j, ra6 ra6Var, g11 g11Var) {
        super(2, g11Var);
        this.m = fo4Var;
        this.o = charSequence;
        this.n = j;
        this.p = ra6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                cf cfVar = new cf((y80) obj3, (ff) obj2, g11Var);
                cfVar.m = obj;
                return cfVar;
            case 1:
                cf cfVar2 = new cf(this.n, g11Var, (fo4) obj3, (CharSequence) obj2);
                cfVar2.m = obj;
                return cfVar2;
            case 2:
                cf cfVar3 = new cf((hf5) obj3, this.n, (j15) obj2, g11Var);
                cfVar3.m = obj;
                return cfVar3;
            default:
                return new cf((fo4) this.m, (CharSequence) obj3, this.n, (ra6) obj2, g11Var);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((cf) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((cf) create((TextClassifier) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((cf) create((ff5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((cf) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        nm6 nm6Var;
        int i;
        Object a65Var;
        char c;
        long j;
        Object a65Var2;
        Object objE;
        byte b = this.k;
        nm6 nm6Var2 = nm6.a;
        e31 e31Var = e31.k;
        Object obj2 = this.p;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                ff ffVar = (ff) obj2;
                y80 y80Var = (y80) obj3;
                String str = y80Var.b;
                String str2 = y80Var.d;
                String str3 = y80Var.a;
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    Uri uri = Uri.parse(str3);
                    uri.getClass();
                    if (!qp2.o(uri.getScheme(), "https") && !qp2.o(uri.getScheme(), "http")) {
                        lw.n("Only HTTP(S) downloads are supported.");
                        return null;
                    }
                    String strGuessFileName = URLUtil.guessFileName(str3, y80Var.c, str2);
                    strGuessFileName.getClass();
                    Pattern patternCompile = Pattern.compile("[\\\\/:*?\"<>|\\p{Cc}]");
                    patternCompile.getClass();
                    String strReplaceAll = patternCompile.matcher(strGuessFileName).replaceAll("_");
                    strReplaceAll.getClass();
                    char[] cArr = {'.', ' '};
                    int length = strReplaceAll.length() - 1;
                    int i2 = 0;
                    boolean z2 = false;
                    while (true) {
                        if (i2 <= length) {
                            char cCharAt = strReplaceAll.charAt(!z2 ? i2 : length);
                            nm6Var = nm6Var2;
                            i = length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= 2) {
                                    i3 = -1;
                                } else if (cCharAt != cArr[i3]) {
                                    i3++;
                                }
                            }
                            boolean z3 = i3 >= 0;
                            if (z2) {
                                if (z3) {
                                    length = i - 1;
                                }
                            } else if (z3) {
                                i2++;
                                length = i;
                            } else {
                                length = i;
                                z2 = true;
                            }
                            nm6Var2 = nm6Var;
                        } else {
                            nm6Var = nm6Var2;
                            i = length;
                        }
                    }
                    String strJ0 = j06.J0(128, strReplaceAll.subSequence(i2, i + 1).toString());
                    if (j06.o0(strJ0)) {
                        strJ0 = "download";
                    }
                    String str4 = strJ0;
                    nj5 nj5Var = ((kj5) ffVar.d.e.k.getValue()).a;
                    if (!nj5Var.j || qp2.o(uri.getScheme(), "https")) {
                        df3 df3VarF = qp2.F();
                        bo6 bo6VarA = ao6.a(str3);
                        if (bo6VarA.a == co6.m) {
                            df3VarF.addAll(bo6VarA.b);
                        }
                        String lowerCase = j06.E0('.', str4, "").toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (kk1.a.contains(lowerCase)) {
                            df3VarF.add("Executable downloads are blocked");
                        }
                        if (lowerCase.equals("pdf") && str2 != null && !str2.equals("application/pdf")) {
                            df3VarF.add("The declared file type does not match the filename");
                        }
                        try {
                            a65Var = new URI(str3);
                        } catch (Throwable th) {
                            a65Var = new a65(th);
                        }
                        if (a65Var instanceof a65) {
                            a65Var = null;
                        }
                        URI uri2 = (URI) a65Var;
                        if ((uri2 != null ? uri2.getRawUserInfo() : null) != null) {
                            df3VarF.add("Download address contains embedded credentials");
                        }
                        List listZ0 = is0.z0(qp2.t(df3VarF));
                        boolean zIsEmpty = listZ0.isEmpty();
                        if (!nj5Var.p || zIsEmpty) {
                            DownloadManager.Request allowedOverMetered = new DownloadManager.Request(uri).setTitle(str4).setMimeType(str2).setNotificationVisibility(1).setAllowedOverMetered(true);
                            c = 0;
                            DownloadManager.Request destinationInExternalPublicDir = allowedOverMetered.setAllowedOverRoaming(false).setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str4);
                            if (!j06.o0(str)) {
                                destinationInExternalPublicDir.addRequestHeader("User-Agent", str);
                            }
                            String str5 = y80Var.f;
                            if (str5 != null) {
                                Set setF1 = ix.f1(new String[]{"http", "https"});
                                Uri uri3 = Uri.parse(str5);
                                uri3.getClass();
                                if (!is0.y0(setF1, uri3.getScheme())) {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    destinationInExternalPublicDir.addRequestHeader("Referer", str5);
                                }
                            }
                            long jEnqueue = ffVar.b.enqueue(destinationInExternalPublicDir);
                            long jMillis = ffVar.f.millis();
                            try {
                                fr2 fr2Var = ffVar.c;
                                String str6 = y80Var.d;
                                long j2 = y80Var.e;
                                long j3 = j2 < 0 ? 0L : j2;
                                this.m = null;
                                this.n = jEnqueue;
                                this.l = true;
                                fk1 fk1Var = (fk1) fr2Var.l;
                                Object objC = le8.c(this, new v(fk1Var, new gk1(jEnqueue, str3, str4, str6, "PENDING", 0L, j3, null, null, jMillis, jMillis), (byte) 29), fk1Var.a, false, true);
                                if (objC != e31Var) {
                                    objC = nm6Var;
                                }
                                if (objC != e31Var) {
                                    objC = nm6Var;
                                }
                                if (objC == e31Var) {
                                    return e31Var;
                                }
                                j = jEnqueue;
                                a65Var2 = nm6Var;
                            } catch (Throwable th2) {
                                th = th2;
                                j = jEnqueue;
                                a65Var2 = new a65(th);
                            }
                        } else {
                            String strL0 = is0.L0(listZ0, null, null, null, null, 63);
                            if (j06.o0(strL0)) {
                                strL0 = "Download security policy rejected this file.";
                            }
                            lw.e(strL0);
                        }
                        break;
                    } else {
                        lw.n("HTTPS-only mode blocked this download.");
                    }
                    return null;
                }
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.n;
                try {
                    et2.M(obj);
                    nm6Var = nm6Var2;
                    c = 0;
                    a65Var2 = nm6Var;
                } catch (Throwable th3) {
                    th = th3;
                    c = 0;
                    a65Var2 = new a65(th);
                }
                Throwable thA = b65.a(a65Var2);
                if (thA == null) {
                    return new Long(j);
                }
                DownloadManager downloadManager = ffVar.b;
                long[] jArr = new long[1];
                jArr[c] = j;
                downloadManager.remove(jArr);
                throw thA;
            case 1:
                boolean z4 = this.l;
                if (z4) {
                    if (z4) {
                        et2.M(obj);
                        return nm6Var2;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                TextClassifier textClassifier = (TextClassifier) this.m;
                CharSequence charSequence = (CharSequence) obj2;
                long j4 = this.n;
                this.l = true;
                return ((fo4) obj3).a(charSequence, j4, textClassifier, this) == e31Var ? e31Var : nm6Var2;
            case 2:
                hf5 hf5Var = (hf5) obj3;
                boolean z5 = this.l;
                if (z5) {
                    if (z5) {
                        et2.M(obj);
                        return nm6Var2;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                ff5 ff5Var = (ff5) this.m;
                float fH = hf5Var.h(this.n);
                g8 g8Var = new g8((j15) obj2, hf5Var, ff5Var, (byte) 19);
                this.l = true;
                return hq2.g(0.0f, fH, 0.0f, b91.R(0.0f, 0.0f, null, 7), g8Var, this) == e31Var ? e31Var : nm6Var2;
            default:
                long j5 = this.n;
                CharSequence charSequence2 = (CharSequence) obj3;
                ra6 ra6Var = (ra6) obj2;
                bg6 bg6Var = ra6Var.a;
                boolean z6 = this.l;
                if (!z6) {
                    et2.M(obj);
                    fo4 fo4Var = (fo4) this.m;
                    this.l = true;
                    objE = fo4Var.e(charSequence2, j5, this);
                    if (objE == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z6) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                    objE = obj;
                }
                zb6 zb6Var = (zb6) objE;
                if (ra6Var.d || zb6Var == null) {
                    return nm6Var2;
                }
                long j6 = zb6Var.a;
                if (!qp2.o(bg6Var.d().m, charSequence2) || !zb6.c(bg6Var.d().n, j5) || zb6.c(j6, bg6Var.d().n)) {
                    return nm6Var2;
                }
                bg6Var.j(j6);
                return nm6Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(y80 y80Var, ff ffVar, g11 g11Var) {
        super(2, g11Var);
        this.o = y80Var;
        this.p = ffVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(long j, g11 g11Var, fo4 fo4Var, CharSequence charSequence) {
        super(2, g11Var);
        this.o = fo4Var;
        this.p = charSequence;
        this.n = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(hf5 hf5Var, long j, j15 j15Var, g11 g11Var) {
        super(2, g11Var);
        this.o = hf5Var;
        this.n = j;
        this.p = j15Var;
    }
}
