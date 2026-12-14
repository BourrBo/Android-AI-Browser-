package com.aibrowser.app;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.aibrowser.app.MainActivity;
import com.aibrowser.runtime.ak3;
import com.aibrowser.runtime.ap;
import com.aibrowser.runtime.ex0;
import com.aibrowser.runtime.f35;
import com.aibrowser.runtime.f84;
import com.aibrowser.runtime.fk3;
import com.aibrowser.runtime.g11;
import com.aibrowser.runtime.g31;
import com.aibrowser.runtime.ga0;
import com.aibrowser.runtime.gk3;
import com.aibrowser.runtime.h80;
import com.aibrowser.runtime.ha2;
import com.aibrowser.runtime.hi4;
import com.aibrowser.runtime.ip2;
import com.aibrowser.runtime.ks6;
import com.aibrowser.runtime.kv;
import com.aibrowser.runtime.l84;
import com.aibrowser.runtime.lv;
import com.aibrowser.runtime.mv0;
import com.aibrowser.runtime.mx5;
import com.aibrowser.runtime.nc;
import com.aibrowser.runtime.no1;
import com.aibrowser.runtime.nv5;
import com.aibrowser.runtime.o36;
import com.aibrowser.runtime.o82;
import com.aibrowser.runtime.oo1;
import com.aibrowser.runtime.pj6;
import com.aibrowser.runtime.po1;
import com.aibrowser.runtime.q06;
import com.aibrowser.runtime.qe0;
import com.aibrowser.runtime.qo1;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.r36;
import com.aibrowser.runtime.rr;
import com.aibrowser.runtime.s4;
import com.aibrowser.runtime.sc;
import com.aibrowser.runtime.se2;
import com.aibrowser.runtime.so1;
import com.aibrowser.runtime.so5;
import com.aibrowser.runtime.sp8;
import com.aibrowser.runtime.to1;
import com.aibrowser.runtime.tv;
import com.aibrowser.runtime.uo1;
import com.aibrowser.runtime.yw0;
import com.aibrowser.runtime.zs8;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends ap implements ha2 {
    public static final /* synthetic */ int Z = 0;
    public volatile s4 L;
    public final Object M = new Object();
    public boolean N = false;
    public nc O;
    public kv P;
    public final o36 Q;
    public l84 R;
    public final rr S;
    public final hi4 T;
    public yw0 U;
    public yw0 V;
    public final ga0 W;
    public final h80 X;
    public final fk3 Y;

    public MainActivity() {
        byte b = 0;
        g(new se2(this));
        this.Q = new o36(new ak3(this, b));
        byte b2 = 1;
        this.S = new rr(f35.a.b(tv.class), new gk3(this, b2), new gk3(this, b), new gk3(this, (byte) 2));
        this.T = ip2.A(null);
        ga0 ga0Var = new ga0();
        this.W = ga0Var;
        this.X = new h80(ga0Var, new ak3(this, b2));
        this.Y = new fk3(this, b);
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        return p().c();
    }

    @Override // com.aibrowser.runtime.zu0, com.aibrowser.runtime.yd2
    public final ks6 d() {
        return pj6.c0(this, super.d());
    }

    public final void n(Intent intent) {
        Uri data;
        String string;
        if (intent != null) {
            String str = null;
            if (!qp2.o(intent.getAction(), "com.aibrowser.action.OPEN_WEB_APP")) {
                intent = null;
            }
            if (intent == null || (data = intent.getData()) == null || (string = data.toString()) == null) {
                return;
            }
            if (zs8.J0(string) && q06.c0(string, "https://", true)) {
                str = string;
            }
            this.T.setValue(str);
        }
    }

    public final void o(lv lvVar) {
        this.W.c(lvVar.a());
        if (!lvVar.a()) {
            getWindow().addFlags(8192);
        }
        yw0 yw0Var = this.U;
        if (yw0Var == null) {
            qp2.m0("browserHost");
            throw null;
        }
        yw0Var.setVisibility(lvVar.a() ? 0 : 4);
        yw0 yw0Var2 = this.V;
        if (yw0Var2 == null) {
            qp2.m0("privacyHost");
            throw null;
        }
        yw0Var2.setVisibility(lvVar.a() ? 8 : 0);
        if (lvVar.a()) {
            getWindow().clearFlags(8192);
        }
    }

    @Override // com.aibrowser.runtime.o62, com.aibrowser.runtime.zu0, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        l84 l84Var = this.R;
        if (l84Var == null) {
            qp2.m0("ownedActivityResults");
            throw null;
        }
        if (l84Var.b(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.aibrowser.runtime.o62, com.aibrowser.runtime.zu0, com.aibrowser.runtime.yu0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final byte b;
        int i = Build.VERSION.SDK_INT;
        (i >= 31 ? new mx5(this) : new nv5((Object) this, (byte) 3)).i();
        t(bundle);
        this.R = new l84(this, bundle);
        getWindow().addFlags(8192);
        q().a(this);
        n(getIntent());
        byte b2 = 5;
        final byte b3 = 0;
        r36 r36Var = new r36(0, 0, new so5(b2));
        r36 r36Var2 = new r36(po1.a, po1.b, new so5(b2));
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        so1 to1Var = po1.c;
        if (to1Var == null) {
            if (i >= 35) {
                to1Var = new uo1();
            } else {
                to1Var = i >= 30 ? new to1() : new so1();
            }
            po1.c = to1Var;
        }
        so1 so1Var = to1Var;
        no1 no1Var = new no1(so1Var, r36Var, r36Var2, this, decorView);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i2 = 0;
        while (true) {
            b = 1;
            if (i2 >= viewGroup.getChildCount()) {
                oo1 oo1Var = new oo1(no1Var, viewGroup.getContext());
                oo1Var.setTag(so1Var);
                oo1Var.setVisibility(8);
                oo1Var.setWillNotDraw(true);
                viewGroup.addView(oo1Var);
                break;
            }
            int i3 = i2 + 1;
            View childAt = viewGroup.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof qo1) {
                break;
            } else {
                i2 = i3;
            }
        }
        no1Var.run();
        Window window = getWindow();
        window.getClass();
        so1Var.a(window);
        FrameLayout frameLayout = new FrameLayout(this);
        yw0 yw0Var = new yw0(this);
        yw0Var.setId(R.id.browser_shell_host);
        yw0Var.setVisibility(4);
        qe0 qe0Var = qe0.v;
        yw0Var.setViewCompositionStrategy(qe0Var);
        this.U = yw0Var;
        yw0 yw0Var2 = new yw0(this);
        yw0Var2.setId(R.id.privacy_shell_host);
        yw0Var2.setBackgroundColor(Color.rgb(17, 19, 23));
        yw0Var2.setClickable(true);
        yw0Var2.setFocusable(true);
        yw0Var2.setViewCompositionStrategy(qe0Var);
        this.V = yw0Var2;
        yw0 yw0Var3 = this.U;
        g11 g11Var = null;
        if (yw0Var3 == null) {
            qp2.m0("browserHost");
            throw null;
        }
        frameLayout.addView(yw0Var3, new FrameLayout.LayoutParams(-1, -1));
        yw0 yw0Var4 = this.V;
        if (yw0Var4 == null) {
            qp2.m0("privacyHost");
            throw null;
        }
        frameLayout.addView(yw0Var4, new FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        a().a(this, this.Y);
        yw0 yw0Var5 = this.U;
        if (yw0Var5 == null) {
            qp2.m0("browserHost");
            throw null;
        }
        yw0Var5.setContent(new mv0(1213421043, true, new o82(this) { // from class: com.aibrowser.runtime.bk3
            public final /* synthetic */ MainActivity l;

            {
                this.l = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                byte b4 = b3;
                nm6 nm6Var = nm6.a;
                MainActivity mainActivity = this.l;
                Object[] objArr = 0;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                switch (b4) {
                    case 0:
                        int i4 = MainActivity.Z;
                        if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                            z92Var.Q();
                        } else {
                            y98.a(mainActivity.X, ds3.e0(-941488953, new ck3(mainActivity, objArr == true ? 1 : 0), z92Var), z92Var, 48);
                        }
                        break;
                    default:
                        int i5 = MainActivity.Z;
                        if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                            z92Var.Q();
                        } else {
                            ku3 ku3VarK = fo2.k(mainActivity.s().f, z92Var);
                            pj6.M((lv) ku3VarK.getValue(), ds3.e0(667444725, new g8(mainActivity, ku3VarK, fo2.k(mainActivity.q().c(), z92Var), (byte) 12), z92Var), z92Var, 56);
                        }
                        break;
                }
                return nm6Var;
            }
        }));
        yw0 yw0Var6 = this.V;
        if (yw0Var6 == null) {
            qp2.m0("privacyHost");
            throw null;
        }
        yw0Var6.setContent(new mv0(608530844, true, new o82(this) { // from class: com.aibrowser.runtime.bk3
            public final /* synthetic */ MainActivity l;

            {
                this.l = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                byte b4 = b;
                nm6 nm6Var = nm6.a;
                MainActivity mainActivity = this.l;
                Object[] objArr = 0;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                switch (b4) {
                    case 0:
                        int i4 = MainActivity.Z;
                        if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                            z92Var.Q();
                        } else {
                            y98.a(mainActivity.X, ds3.e0(-941488953, new ck3(mainActivity, objArr == true ? 1 : 0), z92Var), z92Var, 48);
                        }
                        break;
                    default:
                        int i5 = MainActivity.Z;
                        if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                            z92Var.Q();
                        } else {
                            ku3 ku3VarK = fo2.k(mainActivity.s().f, z92Var);
                            pj6.M((lv) ku3VarK.getValue(), ds3.e0(667444725, new g8(mainActivity, ku3VarK, fo2.k(mainActivity.q().c(), z92Var), (byte) 12), z92Var), z92Var, 56);
                        }
                        break;
                }
                return nm6Var;
            }
        }));
        qp2.U(sp8.a(this), null, g31.n, new sc((byte) 9, g11Var, this), 1);
    }

    @Override // com.aibrowser.runtime.ap, com.aibrowser.runtime.o62, android.app.Activity
    public final void onDestroy() {
        h80 h80Var = this.X;
        try {
            r().close();
            l84 l84Var = this.R;
            if (l84Var == null) {
                qp2.m0("ownedActivityResults");
                throw null;
            }
            l84Var.close();
            q().b(this);
            h80Var.getClass();
            u();
        } catch (Throwable th) {
            l84 l84Var2 = this.R;
            if (l84Var2 == null) {
                qp2.m0("ownedActivityResults");
                throw null;
            }
            l84Var2.close();
            q().b(this);
            h80Var.getClass();
            u();
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.zu0, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        n(intent);
    }

    @Override // com.aibrowser.runtime.o62, android.app.Activity
    public final void onPause() throws Throwable {
        r().b();
        tv tvVarS = s();
        boolean zIsInPictureInPictureMode = isInPictureInPictureMode();
        tvVarS.h = false;
        tvVarS.j = zIsInPictureInPictureMode;
        if (!zIsInPictureInPictureMode) {
            tvVarS.i();
        }
        o((lv) s().f.k.getValue());
        super.onPause();
    }

    @Override // com.aibrowser.runtime.zu0, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        super.onPictureInPictureModeChanged(z, configuration);
        tv tvVarS = s();
        tvVarS.j = z;
        if (z) {
            tvVarS.n = false;
            tvVarS.e();
        } else if (!tvVarS.h) {
            tvVarS.i();
            if (tvVarS.i) {
                tvVarS.f(false, false);
            }
        }
        o((lv) s().f.k.getValue());
    }

    @Override // com.aibrowser.runtime.o62, com.aibrowser.runtime.zu0, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        l84 l84Var = this.R;
        if (l84Var == null) {
            qp2.m0("ownedActivityResults");
            throw null;
        }
        if (l84Var.a(i, strArr, iArr)) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // com.aibrowser.runtime.o62, android.app.Activity
    public final void onResume() {
        super.onResume();
        q().e();
        tv tvVarS = s();
        if (tvVarS.i) {
            tvVarS.n = false;
        }
        tvVarS.i = false;
        tvVarS.h = true;
        tvVarS.e();
        q().d(this);
        l84 l84Var = this.R;
        if (l84Var == null) {
            qp2.m0("ownedActivityResults");
            throw null;
        }
        l84Var.d();
        try {
            r().d();
        } finally {
            o((lv) s().f.k.getValue());
        }
    }

    @Override // com.aibrowser.runtime.zu0, com.aibrowser.runtime.yu0, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        l84 l84Var = this.R;
        if (l84Var == null) {
            qp2.m0("ownedActivityResults");
            throw null;
        }
        l84Var.j(bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.aibrowser.runtime.ap, com.aibrowser.runtime.o62, android.app.Activity
    public final void onStart() {
        super.onStart();
        tv tvVarS = s();
        if (tvVarS.i) {
            tvVarS.n = false;
        }
        tvVarS.i = false;
        tvVarS.e();
        o((lv) s().f.k.getValue());
    }

    @Override // com.aibrowser.runtime.ap, com.aibrowser.runtime.o62, android.app.Activity
    public final void onStop() throws Throwable {
        r().b();
        s().f(isInPictureInPictureMode(), isChangingConfigurations());
        o((lv) s().f.k.getValue());
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) throws Throwable {
        super.onWindowFocusChanged(z);
        if (this.U != null) {
            o((lv) s().f.k.getValue());
            r().j(z);
        }
    }

    public final s4 p() {
        if (this.L == null) {
            synchronized (this.M) {
                try {
                    if (this.L == null) {
                        this.L = new s4(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.L;
    }

    public final nc q() {
        nc ncVar = this.O;
        if (ncVar != null) {
            return ncVar;
        }
        qp2.m0("lockAuthenticator");
        throw null;
    }

    public final f84 r() {
        return (f84) this.Q.getValue();
    }

    public final tv s() {
        return (tv) this.S.getValue();
    }

    public final void t(Bundle bundle) {
        super.onCreate(bundle);
        p().b();
    }

    public final void u() {
        super.onDestroy();
        ex0 ex0Var = p().o;
        if (ex0Var != null) {
            ex0Var.b = null;
        }
    }
}
