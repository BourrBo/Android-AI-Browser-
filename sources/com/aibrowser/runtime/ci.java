package com.aibrowser.runtime;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Debug;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ci extends x26 implements o82 {
    public df3 k;
    public String l;
    public int m;
    public int n;
    public boolean o;
    public final /* synthetic */ di p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci(di diVar, g11 g11Var) {
        super(2, g11Var);
        this.p = diVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new ci(this.p, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ci) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        List listJ1;
        int i;
        Object objF;
        int i2;
        String str;
        df3 df3Var;
        Object a65Var;
        boolean z = this.o;
        di diVar = this.p;
        if (!z) {
            et2.M(obj);
            List list = di.c;
            int i3 = Build.VERSION.SDK_INT;
            Context context = diVar.a;
            SigningInfo signingInfo = (i3 >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(134217728L)) : context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728)).signingInfo;
            if (signingInfo == null) {
                listJ1 = lq1.k;
            } else {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                if (apkContentsSigners == null) {
                    apkContentsSigners = new Signature[0];
                }
                List listD1 = ix.d1(apkContentsSigners);
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                if (signingCertificateHistory == null) {
                    signingCertificateHistory = new Signature[0];
                }
                ArrayList arrayListT0 = is0.T0(listD1, ix.d1(signingCertificateHistory));
                ArrayList arrayList = new ArrayList(js0.p0(arrayListT0, 10));
                Iterator it = arrayListT0.iterator();
                while (it.hasNext()) {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(((Signature) it.next()).toByteArray());
                    bArrDigest.getClass();
                    arrayList.add(ix.R0(bArrDigest, "", new t4((byte) 5), 30));
                }
                listJ1 = is0.j1(is0.m1(arrayList));
            }
            i = (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) ? 1 : 0;
            int i4 = (diVar.a.getApplicationInfo().flags & 2) != 0 ? 1 : 0;
            df3 df3VarF = qp2.F();
            String str2 = Build.TAGS;
            if (str2 != null && j06.f0(str2, "test-keys", false)) {
                df3VarF.add("System build uses test keys");
            }
            List list2 = di.c;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (new File((String) obj2).exists()) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                df3VarF.add("Privileged binary detected at " + ((String) it2.next()));
            }
            df3 df3VarT = qp2.t(df3VarF);
            String str3 = (String) is0.F0(listJ1);
            hs1 hs1Var = diVar.b;
            this.k = df3VarT;
            this.l = str3;
            this.m = i;
            this.n = i4;
            this.o = true;
            objF = hs1Var.f(listJ1, this);
            e31 e31Var = e31.k;
            if (objF == e31Var) {
                return e31Var;
            }
            i2 = i4;
            str = str3;
            df3Var = df3VarT;
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.n;
            i = this.m;
            String str4 = this.l;
            df3 df3Var2 = this.k;
            et2.M(obj);
            df3Var = df3Var2;
            str = str4;
            objF = obj;
        }
        boolean zBooleanValue = ((Boolean) objF).booleanValue();
        List list3 = di.c;
        Context context2 = diVar.a;
        try {
            a65Var = Build.VERSION.SDK_INT >= 30 ? context2.getPackageManager().getInstallSourceInfo(context2.getPackageName()).getInstallingPackageName() : context2.getPackageManager().getInstallerPackageName(context2.getPackageName());
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        return new sa5(i != 0, i2 != 0, df3Var, str, zBooleanValue, (String) (a65Var instanceof a65 ? null : a65Var));
    }
}
