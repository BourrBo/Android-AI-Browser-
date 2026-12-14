package com.aibrowser.runtime;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sf implements f42 {
    public final /* synthetic */ byte k;

    @Override // com.aibrowser.runtime.f42
    public ArrayList a() {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        switch (this.k) {
            case 0:
                strArr = new String[]{"/system/fonts"};
                break;
            case 1:
                strArr = new String[]{System.getProperty("user.home") + "/Library/Fonts/", "/Library/Fonts/", "/System/Library/Fonts/", "/Network/Library/Fonts/"};
                break;
            case 2:
                strArr = new String[]{System.getProperty("user.home") + "/.fonts", "/QIBM/ProdData/OS400/Fonts"};
                break;
            default:
                strArr = new String[]{System.getProperty("user.home") + "/.fonts", "/usr/local/fonts", "/usr/local/share/fonts", "/usr/share/fonts", "/usr/X11R6/lib/X11/fonts"};
                break;
        }
        for (String str : strArr) {
            File file = new File(str);
            try {
                if (file.exists() && file.canRead()) {
                    arrayList.add(file);
                }
            } catch (SecurityException unused) {
            }
        }
        return arrayList;
    }
}
