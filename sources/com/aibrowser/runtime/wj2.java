package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wj2 {
    public final String a = "ai_browser_private_" + UUID.randomUUID();
    public int b;
    public boolean c;

    public final void a() {
        if (this.c || !ru6.b("MULTI_PROFILE")) {
            return;
        }
        this.c = true;
        qu6 qu6Var = ru6.e;
        if (!qu6Var.a()) {
            throw ru6.a();
        }
        ln3 ln3Var = ln3.m;
        if (ln3Var == null) {
            ln3Var = new ln3(tu6.a.getProfileStore());
            ln3.m = ln3Var;
        }
        ProfileStoreBoundaryInterface profileStoreBoundaryInterface = (ProfileStoreBoundaryInterface) ln3Var.l;
        if (!qu6Var.a()) {
            throw ru6.a();
        }
        List<String> allProfileNames = profileStoreBoundaryInterface.getAllProfileNames();
        allProfileNames.getClass();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : allProfileNames) {
            String str = (String) obj;
            str.getClass();
            if (q06.c0(str, "ai_browser_private_", false) && !str.equals(this.a)) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            try {
                if (!ru6.e.a()) {
                    throw ru6.a();
                }
                profileStoreBoundaryInterface.deleteProfile(str2);
            } catch (Throwable unused) {
            }
        }
    }
}
