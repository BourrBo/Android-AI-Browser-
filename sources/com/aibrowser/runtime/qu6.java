package com.aibrowser.runtime;

import android.content.pm.PackageInfo;
import android.webkit.WebView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qu6 extends ro {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu6(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // com.aibrowser.runtime.ro
    public final boolean a() {
        switch (this.e) {
            case 0:
                if (!super.a()) {
                    return false;
                }
                WeakHashMap weakHashMap = pu6.a;
                PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                return currentWebViewPackage != null && currentWebViewPackage.getLongVersionCode() >= 636700000;
            case 1:
                if (!super.a() || !ru6.b("MULTI_PROCESS")) {
                    return false;
                }
                WeakHashMap weakHashMap2 = pu6.a;
                if (ru6.c.a()) {
                    return tu6.a.getStatics().isMultiProcessEnabled();
                }
                throw ru6.a();
            default:
                if (ru6.b("MULTI_PROFILE")) {
                    return super.a();
                }
                return false;
        }
    }
}
