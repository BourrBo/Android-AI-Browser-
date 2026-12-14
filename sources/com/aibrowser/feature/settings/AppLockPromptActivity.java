package com.aibrowser.feature.settings;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.aibrowser.runtime.ex0;
import com.aibrowser.runtime.ha2;
import com.aibrowser.runtime.ks6;
import com.aibrowser.runtime.ln4;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.m40;
import com.aibrowser.runtime.n8;
import com.aibrowser.runtime.nn4;
import com.aibrowser.runtime.o62;
import com.aibrowser.runtime.pj6;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.rt;
import com.aibrowser.runtime.s4;
import com.aibrowser.runtime.sj3;
import com.aibrowser.runtime.st;
import com.aibrowser.runtime.ut;
import com.aibrowser.runtime.vt;
import com.aibrowser.runtime.zo;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class AppLockPromptActivity extends o62 implements ha2 {
    public static final /* synthetic */ int R = 0;
    public volatile s4 K;
    public final Object L = new Object();
    public boolean M = false;
    public vt N;
    public String O;
    public sj3 P;
    public boolean Q;

    public AppLockPromptActivity() {
        g(new zo(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        return n().c();
    }

    @Override // com.aibrowser.runtime.zu0, com.aibrowser.runtime.yd2
    public final ks6 d() {
        return pj6.c0(this, super.d());
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        this.O = null;
        sj3 sj3Var = this.P;
        this.P = null;
        if (sj3Var != null) {
            try {
                sj3Var.j();
            } catch (Exception unused) {
            }
        }
        finish();
    }

    public final s4 n() {
        if (this.K == null) {
            synchronized (this.L) {
                try {
                    if (this.K == null) {
                        this.K = new s4(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.K;
    }

    public final vt o() {
        vt vtVar = this.N;
        if (vtVar != null) {
            return vtVar;
        }
        qp2.m0("exchanges");
        throw null;
    }

    @Override // com.aibrowser.runtime.o62, com.aibrowser.runtime.zu0, com.aibrowser.runtime.yu0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        getWindow().addFlags(8192);
        ut utVar = null;
        p(null);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-16777216);
        setContentView(frameLayout);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("com.aibrowser.feature.settings.APP_LOCK_EXCHANGE") : null;
        vt vtVarO = o();
        boolean z = bundle != null;
        n8 n8Var = new n8(0, this, AppLockPromptActivity.class, "closeExchange", "closeExchange()V", 0, (byte) 6);
        if (!z && stringExtra != null) {
            utVar = (ut) vtVarO.a.get(stringExtra);
        }
        if (utVar == null || utVar.b != null) {
            l();
            return;
        }
        utVar.b = this;
        utVar.c = n8Var;
        if (stringExtra == null) {
            lw.n("Required value was null.");
            return;
        }
        this.O = stringExtra;
        a().a(this, new rt(this, stringExtra));
        try {
            this.P = new sj3(this, getMainExecutor(), new st(this, stringExtra));
            m40 m40Var = new m40();
            m40Var.b = getString(R.string.app_lock_title);
            m40Var.c = getString(R.string.app_lock_subtitle);
            int i = Build.VERSION.SDK_INT;
            m40Var.a = (i >= 30 ? 32768 : 0) | 15;
            if (i < 30) {
                m40Var.d = getString(R.string.settings_cancel);
            }
            sj3 sj3Var = this.P;
            if (sj3Var != null) {
                sj3Var.i(m40Var.d());
            }
        } catch (Exception unused) {
            o().a(stringExtra, this, nn4.a);
        }
    }

    @Override // com.aibrowser.runtime.o62, android.app.Activity
    public final void onDestroy() {
        String str = this.O;
        if (str != null) {
            o().a(str, null, ln4.a);
        }
        l();
        q();
    }

    public final void p(Bundle bundle) {
        super.onCreate(bundle);
        n().b();
    }

    public final void q() {
        super.onDestroy();
        ex0 ex0Var = n().o;
        if (ex0Var != null) {
            ex0Var.b = null;
        }
    }
}
