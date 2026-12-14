package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i5 implements z72 {
    public final /* synthetic */ byte k;

    public /* synthetic */ i5(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        Choreographer choreographer;
        switch (this.k) {
            case 0:
                j1 j1Var = my4.k;
                return Integer.valueOf(my4.k.a().nextInt(2147418112) + 65536);
            case 1:
                return new x14("com.aibrowser.core.navigation.AiChatDestination", w7.INSTANCE, new Annotation[0]);
            case 2:
                return new x14("com.aibrowser.core.navigation.AiSummaryDestination", ca.INSTANCE, new Annotation[0]);
            case 3:
                ie.a("LocalConfiguration");
                throw null;
            case 4:
                ie.a("LocalContext");
                throw null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ie.a("LocalImageVectorCache");
                throw null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ie.a("LocalResourceIdCache");
                throw null;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ie.a("LocalView");
                throw null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return "DEFAULT_TEST_TAG";
            case lo8.a /* 9 */:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    za1 za1Var = ui1.a;
                    choreographer = (Choreographer) ja8.c(mk3.a, new nj());
                }
                qj qjVar = new qj(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return t60.L(qjVar, qjVar.v);
            case lo8.b /* 10 */:
                vv[] vvVarArrValues = vv.values();
                vvVarArrValues.getClass();
                return new au1("com.aibrowser.core.security.AppThemePreference", vvVarArrValues);
            case 11:
                return new lw5(rl3.c(1308617531));
            case lo8.c /* 12 */:
                return null;
            case 13:
                return new x14("com.aibrowser.core.navigation.BookmarksDestination", t50.INSTANCE, new Annotation[0]);
            case 14:
                return ws0.f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
            case xb8.e /* 15 */:
                return Boolean.TRUE;
            case 16:
                return new i63(2);
            case 17:
            case 18:
                return null;
            case 19:
                ay0.b("LocalViewConfiguration");
                throw null;
            case 20:
                ay0.b("LocalWindowInfo");
                throw null;
            case 21:
                return new zx0();
            case 22:
                return null;
            case 23:
                return Boolean.FALSE;
            case 24:
                ay0.b("LocalAutofillTree");
                throw null;
            case 25:
                ay0.b("LocalAutofillManager");
                throw null;
            case 26:
                ay0.b("LocalClipboardManager");
                throw null;
            case 27:
                ay0.b("LocalClipboard");
                throw null;
            case 28:
                ay0.b("LocalFontFamilyResolver");
                throw null;
            default:
                ay0.b("LocalGraphicsContext");
                throw null;
        }
    }
}
