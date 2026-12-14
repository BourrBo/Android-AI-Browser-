package com.aibrowser.runtime;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xx0 implements z72 {
    public final /* synthetic */ byte k;

    public /* synthetic */ xx0(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ay0.b("LocalDensity");
                throw null;
            case 1:
                ay0.b("LocalFocusManager");
                throw null;
            case 2:
                ay0.b("LocalFontLoader");
                throw null;
            case 3:
                ay0.b("LocalHapticFeedback");
                throw null;
            case 4:
                ay0.b("LocalInputManager");
                throw null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ay0.b("LocalLayoutDirection");
                throw null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ay0.b("LocalProvidableLocaleList");
                throw null;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return null;
            case lo8.a /* 9 */:
                ay0.b("LocalTextToolbar");
                throw null;
            case lo8.b /* 10 */:
                ay0.b("LocalUriHandler");
                throw null;
            case 11:
                ix0.b("Unexpected call to default provider");
                throw new lu0((char) 0);
            case lo8.c /* 12 */:
                p11[] p11VarArrValues = p11.values();
                p11VarArrValues.getClass();
                return new au1("com.aibrowser.core.security.CookiePolicy", p11VarArrValues);
            case 13:
                return new x14("com.aibrowser.core.navigation.DownloadsDestination", mk1.INSTANCE, new Annotation[0]);
            case 14:
                return Boolean.TRUE;
            case xb8.e /* 15 */:
                return new x14("com.aibrowser.core.navigation.HistoryDestination", ye2.INSTANCE, new Annotation[0]);
            case 16:
                return new x14("com.aibrowser.core.navigation.HomeDestination", if2.INSTANCE, new Annotation[0]);
            case 17:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 18:
                zn1 zn1Var = lk2.a;
                return ha1.a;
            case 19:
                return null;
            case 20:
                return new vk1(48.0f);
            case 21:
            case 22:
                return nm6Var;
            case 23:
                return new i63(3);
            case 24:
                return new nb3(0, 0);
            case 25:
                return null;
            case 26:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 27:
                zn1 zn1Var2 = fh3.a;
                return es3.n;
            case 28:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            default:
                return Boolean.FALSE;
        }
    }
}
