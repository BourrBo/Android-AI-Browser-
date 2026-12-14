package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.aibrowser.core.database.AiBrowserDatabase;
import com.google.ai.edge.litertlm.R;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.ref.SoftReference;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lc implements cn, nn {
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;

    public lc(byte b) {
        switch (b) {
            case 2:
                this.k = new AtomicBoolean(false);
                this.l = new CountDownLatch(1);
                this.p = "PublicSuffixDatabase.list";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                this.k = new HashMap();
                this.l = new HashMap();
                this.m = new HashMap();
                this.n = new HashMap();
                this.o = new HashMap();
                new HashMap();
                this.p = new HashMap();
                break;
            default:
                this.k = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
                this.l = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.m = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
                this.n = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
                this.o = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.p = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public static void H(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterF;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = yp.b;
        }
        PorterDuff.Mode mode2 = yp.b;
        synchronized (yp.class) {
            porterDuffColorFilterF = m55.f(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterF);
    }

    public static boolean c(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList i(Context context, int i) {
        int iC = wc6.c(context, R.attr.colorControlHighlight);
        int iB = wc6.b(context, R.attr.colorButtonNormal);
        int[] iArr = wc6.b;
        int[] iArr2 = wc6.d;
        int iB2 = dt0.b(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, wc6.c, wc6.f}, new int[]{iB, iB2, dt0.b(iC, i), i});
    }

    public static /* synthetic */ List l(lc lcVar, ix4 ix4Var, wm3 wm3Var, Boolean bool, boolean z, int i) {
        boolean z2 = (i & 4) == 0;
        if ((i & 16) != 0) {
            bool = null;
        }
        return lcVar.j(ix4Var, wm3Var, z2, false, bool, (i & 32) != 0 ? false : z);
    }

    public static wm3 q(d1 d1Var, ev3 ev3Var, ri1 ri1Var, int i, boolean z) {
        ev3Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (d1Var instanceof mv4) {
            nw1 nw1Var = ux2.a;
            uw2 uw2VarA = ux2.a((mv4) d1Var, ev3Var, ri1Var);
            if (uw2VarA != null) {
                return rq8.a(uw2VarA);
            }
        } else if (d1Var instanceof zv4) {
            nw1 nw1Var2 = ux2.a;
            uw2 uw2VarC = ux2.c((zv4) d1Var, ev3Var, ri1Var);
            if (uw2VarC != null) {
                return rq8.a(uw2VarC);
            }
        } else if (d1Var instanceof gw4) {
            pa2 pa2Var = tx2.d;
            pa2Var.getClass();
            nx2 nx2Var = (nx2) fm7.a((na2) d1Var, pa2Var);
            if (nx2Var != null) {
                int iX = ps4.x(i);
                if (iX == 1) {
                    return n38.d((gw4) d1Var, ev3Var, ri1Var, true, true, z);
                }
                if (iX != 2) {
                    if (iX != 3 || (nx2Var.l & 8) != 8) {
                        return null;
                    }
                    lx2 lx2Var = nx2Var.p;
                    lx2Var.getClass();
                    return new wm3(ev3Var.getString(lx2Var.m).concat(ev3Var.getString(lx2Var.n)));
                }
                if (nx2Var.i()) {
                    lx2 lx2Var2 = nx2Var.o;
                    lx2Var2.getClass();
                    return new wm3(ev3Var.getString(lx2Var2.m).concat(ev3Var.getString(lx2Var2.n)));
                }
            }
        }
        return null;
    }

    public static LayerDrawable v(m55 m55Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = m55Var.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = m55Var.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public zz A(aq0 aq0Var, qw5 qw5Var, List list) {
        return new zz(this, yi8.c((yq3) this.m, aq0Var, (o) this.n), aq0Var, list, qw5Var);
    }

    public zz B(aq0 aq0Var, o15 o15Var, List list) {
        if (jx5.a.contains(aq0Var)) {
            return null;
        }
        return A(aq0Var, o15Var, list);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    public Object C(ix4 ix4Var, gw4 gw4Var, int i, s43 s43Var, o82 o82Var) {
        Object objInvoke;
        x25 x25VarA = kw7.a(ix4Var, true, true, d02.D.d(gw4Var.n), ux2.d(gw4Var), (fr2) this.k, (uo3) this.p);
        if (x25VarA == null) {
            if (ix4Var instanceof gx4) {
                qw5 qw5Var = ((gx4) ix4Var).c;
                n33 n33Var = qw5Var instanceof n33 ? (n33) qw5Var : null;
                if (n33Var != null) {
                    x25VarA = n33Var.k;
                } else {
                    x25VarA = null;
                }
            } else {
                x25VarA = null;
            }
        }
        if (x25VarA != null) {
            uo3 uo3Var = x25VarA.b.b;
            uo3 uo3Var2 = lg1.e;
            uo3Var2.getClass();
            wm3 wm3VarQ = q(gw4Var, ix4Var.a, ix4Var.b, i, uo3Var.a(uo3Var2.b, uo3Var2.c, uo3Var2.d));
            if (wm3VarQ != null && (objInvoke = o82Var.invoke(((xh3) this.l).A(x25VarA), wm3VarQ)) != null) {
                if (ln6.a(s43Var)) {
                    objInvoke = (rz0) objInvoke;
                    if (objInvoke instanceof yf0) {
                        return new jl6(((Number) ((yf0) objInvoke).a).byteValue());
                    }
                    if (objInvoke instanceof cr5) {
                        return new jl6(((Number) ((cr5) objInvoke).a).shortValue());
                    }
                    if (objInvoke instanceof io2) {
                        return new jl6(((Number) ((io2) objInvoke).a).intValue());
                    }
                    if (objInvoke instanceof bj3) {
                        return new jl6(((Number) ((bj3) objInvoke).a).longValue());
                    }
                }
                return objInvoke;
            }
        }
        return null;
    }

    public List D(ix4 ix4Var, d1 d1Var, int i, int i2) {
        wm3 wm3VarQ = q(d1Var, ix4Var.a, ix4Var.b, i, false);
        if (wm3VarQ == null) {
            return lq1.k;
        }
        return l(this, ix4Var, new wm3(wm3VarQ.a + '@' + i2), null, false, 60);
    }

    public List E(ix4 ix4Var, gw4 gw4Var, q qVar) {
        ri1 ri1Var = ix4Var.b;
        Boolean boolD = d02.D.d(gw4Var.n);
        boolean zD = ux2.d(gw4Var);
        ev3 ev3Var = ix4Var.a;
        if (qVar == q.k) {
            wm3 wm3VarD = n38.d(gw4Var, ev3Var, ri1Var, (40 & 8) == 0, (40 & 16) == 0, true);
            if (wm3VarD != null) {
                return l(this, ix4Var, wm3VarD, boolD, zD, 8);
            }
        } else {
            wm3 wm3VarD2 = n38.d(gw4Var, ev3Var, ri1Var, (40 & 8) == 0, (40 & 16) == 0, true);
            if (wm3VarD2 != null) {
                if (j06.f0(wm3VarD2.a, "$delegate", false) == (qVar == q.m)) {
                    return j(ix4Var, wm3VarD2, true, true, boolD, zD);
                }
            }
        }
        return lq1.k;
    }

    public void F() {
        try {
            dc dcVar = jn4.a;
            dc dcVar2 = jn4.a;
            mm2 mm2VarA = null;
            if (dcVar2 == null) {
                dcVar2 = null;
            }
            Context context = dcVar2 != null ? dcVar2.c : null;
            AssetManager assets = context != null ? context.getAssets() : null;
            if (assets != null) {
                InputStream inputStreamOpen = assets.open((String) this.p);
                inputStreamOpen.getClass();
                mm2VarA = ls8.a(inputStreamOpen);
            } else if (Build.FINGERPRINT == null) {
                lw.u("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            } else {
                lw.u("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
            }
            oz4 oz4Var = new oz4(mm2VarA);
            try {
                xf0 xf0VarJ = oz4Var.j(oz4Var.m());
                xf0 xf0VarJ2 = oz4Var.j(oz4Var.m());
                oz4Var.close();
                synchronized (this) {
                    xf0VarJ.getClass();
                    this.m = xf0VarJ;
                    xf0VarJ2.getClass();
                    this.n = xf0VarJ2;
                }
                ((CountDownLatch) this.l).countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    t60.r(oz4Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ((CountDownLatch) this.l).countDown();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object G(String str, h11 h11Var) {
        k95 k95Var;
        if (h11Var instanceof k95) {
            k95Var = (k95) h11Var;
            int i = k95Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                k95Var.n = i - Integer.MIN_VALUE;
            } else {
                k95Var = new k95(this, h11Var);
            }
        } else {
            k95Var = new k95(this, h11Var);
        }
        Object objC = k95Var.l;
        int i2 = k95Var.n;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objC);
            if (str != null) {
                e46 e46Var = (e46) this.l;
                k95Var.k = str;
                k95Var.n = 1;
                objC = le8.c(k95Var, new h30(str, (byte) 19), e46Var.a, true, false);
                if (objC != e31Var) {
                }
                return e31Var;
            }
            return nm6Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(objC);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = k95Var.k;
        et2.M(objC);
        if (((Number) objC).intValue() == 0) {
            g46 g46Var = (g46) this.m;
            k95Var.k = null;
            k95Var.n = 2;
            Object objC2 = le8.c(k95Var, new h30(str, (byte) 23), g46Var.a, false, true);
            if (objC2 != e31Var) {
                objC2 = nm6Var;
            }
            if (objC2 == e31Var) {
                return e31Var;
            }
        }
        return nm6Var;
    }

    public void I() {
        on4 kn4Var;
        rd3 rd3Var;
        nc ncVar = (nc) this.p;
        if (ncVar.f == this && ((kn4) this.o) == null) {
            o62 o62Var = (o62) ncVar.e.get();
            ln4 ln4Var = ln4.a;
            nn4 nn4Var = nn4.a;
            if (o62Var == null || ncVar.e.get() != o62Var || o62Var.isFinishing() || o62Var.isDestroyed() || o62Var.k.i.compareTo(cd3.m) < 0) {
                kn4Var = ln4Var;
            } else {
                pt ptVar = (pt) this.k;
                kn4Var = ptVar != null ? new kn4(ptVar, (ot) ptVar.b) : nn4Var;
            }
            if (kn4Var instanceof kn4) {
                if (((o62Var == null || (rd3Var = o62Var.k) == null) ? null : rd3Var.i) != cd3.o) {
                    this.o = (kn4) kn4Var;
                    this.k = null;
                    xk xkVar = (xk) this.n;
                    this.n = null;
                    if (xkVar != null) {
                        try {
                            vt vtVar = (vt) ((eh0) xkVar.n).m;
                            String str = (String) xkVar.m;
                            vtVar.getClass();
                            vtVar.a(str, null, ln4Var);
                            return;
                        } catch (Exception unused) {
                            o(nn4Var);
                            return;
                        }
                    }
                    return;
                }
            }
            o(kn4Var);
        }
    }

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.p;
        if (map != null) {
            map.put(str, str2);
        } else {
            lw.r("Property \"autoMetadata\" has not been set");
        }
    }

    @Override // com.aibrowser.runtime.nn
    public List b(ix4 ix4Var, d1 d1Var, int i) {
        int size;
        if (i == 0) {
            throw null;
        }
        if (d1Var instanceof zv4) {
            size = ((zv4) d1Var).y.size();
        } else {
            size = d1Var instanceof gw4 ? ((gw4) d1Var).y.size() : 0;
        }
        return D(ix4Var, d1Var, i, size);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object d(String str, String str2, h11 h11Var) {
        g95 g95Var;
        String str3;
        Object objC;
        f46 f46Var;
        String str4;
        String str5;
        String str6;
        f46 f46VarA;
        String str7;
        String str8;
        e46 e46Var = (e46) this.l;
        if (h11Var instanceof g95) {
            g95Var = (g95) h11Var;
            int i = g95Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                g95Var.p = i - Integer.MIN_VALUE;
            } else {
                g95Var = new g95(this, h11Var);
            }
        } else {
            g95Var = new g95(this, h11Var);
        }
        Object obj = g95Var.n;
        int i2 = g95Var.p;
        nm6 nm6Var = nm6.a;
        Object obj2 = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            str3 = str2;
            g95Var.k = str3;
            g95Var.p = 1;
            objC = e46Var.c(str, g95Var);
            if (objC != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            String str9 = g95Var.k;
            et2.M(obj);
            objC = obj;
            str3 = str9;
        } else {
            if (i2 == 2) {
                f46Var = g95Var.l;
                str5 = g95Var.k;
                et2.M(obj);
                if (obj != null) {
                    lw.n("Unknown tab group identifier.");
                    return null;
                }
                str4 = str5;
                f46 f46Var2 = f46Var;
                str6 = f46Var2.e;
                f46VarA = f46.a(f46Var2, null, null, str4, false, 0L, 495);
                g95Var.k = str4;
                g95Var.l = null;
                g95Var.m = str6;
                g95Var.p = 3;
                if (e46Var.d(f46VarA, g95Var) != obj2) {
                    str7 = str6;
                    str8 = str4;
                }
                return obj2;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str7 = g95Var.m;
            str8 = g95Var.k;
            et2.M(obj);
        }
        if (!qp2.o(str7, str8)) {
            g95Var.k = null;
            g95Var.l = null;
            g95Var.m = null;
            g95Var.p = 4;
            if (G(str7, g95Var) == obj2) {
                return obj2;
            }
        }
        return nm6Var;
        if (objC == null) {
            lw.n("Unknown tab identifier.");
            return null;
        }
        f46Var = (f46) objC;
        if (str3 != null) {
            g46 g46Var = (g46) this.m;
            g95Var.k = str3;
            g95Var.l = f46Var;
            g95Var.p = 2;
            Object objB = ke8.b(g95Var, new h30(str3, (byte) 21), g46Var.a, true, false);
            if (objB != obj2) {
                str5 = str3;
                obj = objB;
                if (obj != null) {
                    lw.n("Unknown tab group identifier.");
                    return null;
                }
                str4 = str5;
                f46 f46Var3 = f46Var;
                str6 = f46Var3.e;
                f46VarA = f46.a(f46Var3, null, null, str4, false, 0L, 495);
                g95Var.k = str4;
                g95Var.l = null;
                g95Var.m = str6;
                g95Var.p = 3;
                if (e46Var.d(f46VarA, g95Var) != obj2) {
                    str7 = str6;
                    str8 = str4;
                    if (!qp2.o(str7, str8)) {
                        g95Var.k = null;
                        g95Var.l = null;
                        g95Var.m = null;
                        g95Var.p = 4;
                        if (G(str7, g95Var) == obj2) {
                        }
                    }
                    return nm6Var;
                }
            }
        } else {
            str4 = str3;
            f46 f46Var4 = f46Var;
            str6 = f46Var4.e;
            f46VarA = f46.a(f46Var4, null, null, str4, false, 0L, 495);
            g95Var.k = str4;
            g95Var.l = null;
            g95Var.m = str6;
            g95Var.p = 3;
            if (e46Var.d(f46VarA, g95Var) != obj2) {
                str7 = str6;
                str8 = str4;
                if (!qp2.o(str7, str8)) {
                    g95Var.k = null;
                    g95Var.l = null;
                    g95Var.m = null;
                    g95Var.p = 4;
                    if (G(str7, g95Var) == obj2) {
                    }
                }
                return nm6Var;
            }
        }
        return obj2;
    }

    @Override // com.aibrowser.runtime.nn
    public List e(ix4 ix4Var, gw4 gw4Var) {
        return !d02.c.d(gw4Var.n).booleanValue() ? lq1.k : E(ix4Var, gw4Var, q.m);
    }

    @Override // com.aibrowser.runtime.nn
    public List f(ix4 ix4Var, uv4 uv4Var) {
        ix4Var.getClass();
        return l(this, ix4Var, new wm3(ix4Var.a.getString(uv4Var.n) + '#' + eq0.b(((gx4) ix4Var).f.b())), null, false, 60);
    }

    @Override // com.aibrowser.runtime.nn
    public List g(ix4 ix4Var, d1 d1Var, int i, int i2, zw4 zw4Var) {
        if (i != 0) {
            return !d02.c.d(zw4Var.n).booleanValue() ? lq1.k : (List) new p(this, ix4Var, d1Var, i, i2).a();
        }
        throw null;
    }

    public xz h() {
        String strConcat = ((String) this.k) == null ? " transportName" : "";
        if (((yq1) this.m) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.n) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.o) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.p) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new xz((String) this.k, (Integer) this.l, (yq1) this.m, ((Long) this.n).longValue(), ((Long) this.o).longValue(), (HashMap) this.p);
        }
        lw.r("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    public List j(ix4 ix4Var, wm3 wm3Var, boolean z, boolean z2, Boolean bool, boolean z3) {
        List list;
        x25 x25VarA = kw7.a(ix4Var, z, z2, bool, z3, (fr2) this.k, (uo3) this.p);
        if (x25VarA == null) {
            if (ix4Var instanceof gx4) {
                qw5 qw5Var = ((gx4) ix4Var).c;
                n33 n33Var = qw5Var instanceof n33 ? (n33) qw5Var : null;
                if (n33Var != null) {
                    x25VarA = n33Var.k;
                } else {
                    x25VarA = null;
                }
            } else {
                x25VarA = null;
            }
        }
        return (x25VarA == null || (list = (List) ((xn) ((xh3) this.l).A(x25VarA)).a.get(wm3Var)) == null) ? lq1.k : list;
    }

    @Override // com.aibrowser.runtime.nn
    public List k(ix4 ix4Var, d1 d1Var, int i, int i2, zw4 zw4Var) {
        if (i != 0) {
            return !d02.c.d(zw4Var != null ? zw4Var.n : 0).booleanValue() ? lq1.k : D(ix4Var, d1Var, i, i2);
        }
        throw null;
    }

    @Override // com.aibrowser.runtime.nn
    public ArrayList m(rw4 rw4Var, ev3 ev3Var) {
        rw4Var.getClass();
        ev3Var.getClass();
        List<gv4> list = rw4Var.B;
        list.getClass();
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        for (gv4 gv4Var : list) {
            gv4Var.getClass();
            arrayList.add(((eh0) this.o).z(gv4Var, ev3Var));
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.nn
    public List n(ix4 ix4Var, gw4 gw4Var) {
        return !d02.c.d(gw4Var.n).booleanValue() ? lq1.k : E(ix4Var, gw4Var, q.l);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a A[PHI: r0
  0x008a: PHI (r0v13 java.lang.AutoCloseable) = (r0v9 java.lang.AutoCloseable), (r0v16 java.lang.AutoCloseable) binds: [B:36:0x0088, B:59:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void o(on4 on4Var) {
        boolean zIsTerminated;
        AutoCloseable autoCloseable;
        boolean zIsTerminated2;
        ExecutorService executorService;
        boolean zIsTerminated3;
        on4Var.getClass();
        nc ncVar = (nc) this.p;
        if (ncVar.f != this) {
            return;
        }
        ncVar.f = null;
        xk xkVar = (xk) this.n;
        this.n = null;
        jl0 jl0Var = (jl0) this.l;
        this.l = null;
        this.k = null;
        this.o = null;
        TimeUnit timeUnit = TimeUnit.DAYS;
        boolean z = false;
        if (xkVar != null) {
            try {
                vt vtVar = (vt) ((eh0) xkVar.n).m;
                String str = (String) xkVar.m;
                vtVar.getClass();
                vtVar.a(str, null, ln4.a);
                autoCloseable = (iv) this.m;
                if (autoCloseable != null) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else {
                        if (autoCloseable instanceof ExecutorService) {
                            zu3.m();
                            return;
                        }
                        executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated3 = executorService.isTerminated())) {
                            executorService.shutdown();
                            while (!zIsTerminated3) {
                                try {
                                    zIsTerminated3 = executorService.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
            } catch (Exception unused2) {
                autoCloseable = (iv) this.m;
                if (autoCloseable != null) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else {
                        if (!(autoCloseable instanceof ExecutorService)) {
                            zu3.m();
                            return;
                        }
                        ExecutorService executorService2 = (ExecutorService) autoCloseable;
                        if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService2.isTerminated())) {
                            executorService2.shutdown();
                            while (!zIsTerminated2) {
                                try {
                                    zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused3) {
                                    if (!z) {
                                        executorService2.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                AutoCloseable autoCloseable2 = (iv) this.m;
                if (autoCloseable2 != null) {
                    if (autoCloseable2 instanceof AutoCloseable) {
                        autoCloseable2.close();
                    } else {
                        if (!(autoCloseable2 instanceof ExecutorService)) {
                            zu3.m();
                            return;
                        }
                        ExecutorService executorService3 = (ExecutorService) autoCloseable2;
                        if (executorService3 != ForkJoinPool.commonPool() && !(zIsTerminated = executorService3.isTerminated())) {
                            executorService3.shutdown();
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService3.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused4) {
                                    if (!z) {
                                        executorService3.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
                this.m = null;
                throw th;
            }
        } else {
            autoCloseable = (iv) this.m;
            if (autoCloseable != null) {
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else {
                    if (autoCloseable instanceof ExecutorService) {
                        zu3.m();
                        return;
                    }
                    executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool()) {
                        executorService.shutdown();
                        while (!zIsTerminated3) {
                            zIsTerminated3 = executorService.awaitTermination(1L, timeUnit);
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
        }
        this.m = null;
        if (jl0Var == null || !(jl0Var.s() instanceof j04)) {
            return;
        }
        jl0Var.resumeWith(on4Var);
    }

    @Override // com.aibrowser.runtime.nn
    public ArrayList p(ww4 ww4Var, ev3 ev3Var) {
        ww4Var.getClass();
        ev3Var.getClass();
        List<gv4> list = ww4Var.u;
        list.getClass();
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        for (gv4 gv4Var : list) {
            gv4Var.getClass();
            arrayList.add(((eh0) this.o).z(gv4Var, ev3Var));
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.cn
    public Object r(ix4 ix4Var, gw4 gw4Var, s43 s43Var) {
        return C(ix4Var, gw4Var, 2, s43Var, n.m);
    }

    @Override // com.aibrowser.runtime.nn
    public List s(ix4 ix4Var, d1 d1Var, int i) {
        int i2;
        if (i == 0) {
            throw null;
        }
        if (d1Var instanceof mv4) {
            i2 = ((mv4) d1Var).n;
        } else if (d1Var instanceof zv4) {
            i2 = ((zv4) d1Var).n;
        } else if (d1Var instanceof gw4) {
            gw4 gw4Var = (gw4) d1Var;
            int iX = ps4.x(i);
            if (iX != 2) {
                i2 = (iX == 3 && (gw4Var.m & 512) == 512) ? gw4Var.B : gw4Var.n;
            } else {
                i2 = (gw4Var.m & 256) == 256 ? gw4Var.A : gw4Var.n;
            }
        } else {
            i2 = 0;
        }
        if (d02.c.d(i2).booleanValue()) {
            if (i == 2) {
                return E(ix4Var, (gw4) d1Var, q.k);
            }
            wm3 wm3VarQ = q(d1Var, ix4Var.a, ix4Var.b, i, false);
            if (wm3VarQ != null) {
                return l(this, ix4Var, wm3VarQ, null, false, 60);
            }
        }
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.cn
    public Object t(ix4 ix4Var, gw4 gw4Var, s43 s43Var) {
        return C(ix4Var, gw4Var, 3, s43Var, n.l);
    }

    public x94 u(fi0 fi0Var) {
        SoftReference softReference = (SoftReference) ((HashMap) this.l).get(fi0Var);
        if (softReference != null) {
            return (x94) softReference.get();
        }
        return null;
    }

    @Override // com.aibrowser.runtime.nn
    public List w(gx4 gx4Var) {
        gx4Var.getClass();
        if (!d02.c.d(gx4Var.d.n).booleanValue()) {
            return lq1.k;
        }
        qw5 qw5Var = gx4Var.c;
        n33 n33Var = qw5Var instanceof n33 ? (n33) qw5Var : null;
        x25 x25Var = n33Var != null ? n33Var.k : null;
        if (x25Var == null) {
            zu3.s("Class for loading annotations is not found: ", gx4Var.f.a());
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        Annotation[] declaredAnnotations = x25Var.a.getDeclaredAnnotations();
        declaredAnnotations.getClass();
        for (Annotation annotation : declaredAnnotations) {
            annotation.getClass();
            Class clsM = hw2.m(hw2.j(annotation));
            zz zzVarB = B(p15.a(clsM), new o15(annotation), arrayList);
            if (zzVarB != null) {
                ym7.e(zzVarB, annotation, clsM);
            }
        }
        return arrayList;
    }

    public ColorStateList x(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return g58.d(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return g58.d(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return i(context, wc6.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return i(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return i(context, wc6.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return g58.d(context, R.color.abc_tint_spinner);
            }
            if (c((int[]) this.l, i)) {
                return wc6.d(context, R.attr.colorControlNormal);
            }
            if (c((int[]) this.o, i)) {
                return g58.d(context, R.color.abc_tint_default);
            }
            if (c((int[]) this.p, i)) {
                return g58.d(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return g58.d(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = wc6.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = wc6.b;
            iArr2[0] = wc6.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = wc6.e;
            iArr2[1] = wc6.c(context, R.attr.colorControlActivated);
            iArr[2] = wc6.f;
            iArr2[2] = wc6.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = wc6.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = wc6.e;
            iArr2[1] = wc6.c(context, R.attr.colorControlActivated);
            iArr[2] = wc6.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object y(String str, String str2, h11 h11Var) {
        j95 j95Var;
        String str3;
        String str4;
        long jMillis;
        String string;
        String str5;
        String str6;
        String str7;
        Integer num;
        int iIntValue;
        Object objC;
        e46 e46Var = (e46) this.l;
        if (h11Var instanceof j95) {
            j95Var = (j95) h11Var;
            int i = j95Var.u;
            if ((i & Integer.MIN_VALUE) != 0) {
                j95Var.u = i - Integer.MIN_VALUE;
            } else {
                j95Var = new j95(this, h11Var);
            }
        } else {
            j95Var = new j95(this, h11Var);
        }
        Object obj = j95Var.s;
        int i2 = j95Var.u;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            str3 = str;
            j95Var.k = str3;
            str4 = str2;
            j95Var.l = str4;
            j95Var.u = 1;
            if (e46Var.b(j95Var) != e31Var) {
            }
            return e31Var;
        }
        if (i2 == 1) {
            str4 = j95Var.l;
            String str8 = j95Var.k;
            et2.M(obj);
            str3 = str8;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str9 = j95Var.m;
                et2.M(obj);
                return str9;
            }
            jMillis = j95Var.r;
            String str10 = j95Var.q;
            String str11 = j95Var.p;
            String str12 = j95Var.o;
            e46 e46Var2 = j95Var.n;
            String str13 = j95Var.m;
            et2.M(obj);
            str7 = str10;
            str6 = str11;
            str5 = str12;
            e46Var = e46Var2;
            string = str13;
        }
        long j = jMillis;
        num = (Integer) obj;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        f46 f46Var = new f46(str5, str6, str7, iIntValue + 1, null, false, true, j, j);
        j95Var.k = null;
        j95Var.l = null;
        j95Var.m = string;
        j95Var.n = null;
        j95Var.o = null;
        j95Var.p = null;
        j95Var.q = null;
        j95Var.r = j;
        j95Var.u = 3;
        objC = le8.c(j95Var, new d46(e46Var, f46Var, (byte) 0), e46Var.a, false, true);
        if (objC != e31Var) {
            objC = nm6.a;
        }
        if (objC != e31Var) {
            return e31Var;
        }
        return string;
        jMillis = ((Clock) this.o).millis();
        string = UUID.randomUUID().toString();
        string.getClass();
        String string2 = j06.K0(str4).toString();
        if (j06.o0(string2)) {
            string2 = "New tab";
        }
        j95Var.k = null;
        j95Var.l = null;
        j95Var.m = string;
        j95Var.n = e46Var;
        j95Var.o = string;
        j95Var.p = str3;
        j95Var.q = string2;
        j95Var.r = jMillis;
        j95Var.u = 2;
        Object objC2 = le8.c(j95Var, new xn5((byte) 9), e46Var.a, true, false);
        if (objC2 != e31Var) {
            str5 = string;
            str6 = str3;
            str7 = string2;
            obj = objC2;
            long j2 = jMillis;
            num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            f46 f46Var2 = new f46(str5, str6, str7, iIntValue + 1, null, false, true, j2, j2);
            j95Var.k = null;
            j95Var.l = null;
            j95Var.m = string;
            j95Var.n = null;
            j95Var.o = null;
            j95Var.p = null;
            j95Var.q = null;
            j95Var.r = j2;
            j95Var.u = 3;
            objC = le8.c(j95Var, new d46(e46Var, f46Var2, (byte) 0), e46Var.a, false, true);
            if (objC != e31Var) {
                objC = nm6.a;
            }
            if (objC != e31Var) {
                return string;
            }
        }
        return e31Var;
    }

    public boolean z(aq0 aq0Var) {
        x25 x25VarA;
        if (aq0Var.e() != null && qp2.o(aq0Var.f().b(), "Container") && (x25VarA = qo8.a((fr2) this.k, aq0Var, (uo3) this.p)) != null) {
            LinkedHashSet linkedHashSet = jx5.a;
            Annotation[] declaredAnnotations = x25VarA.a.getDeclaredAnnotations();
            declaredAnnotations.getClass();
            boolean z = false;
            for (Annotation annotation : declaredAnnotations) {
                annotation.getClass();
                if (p15.a(hw2.m(hw2.j(annotation))).equals(rv2.b)) {
                    z = true;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public lc(AiBrowserDatabase aiBrowserDatabase, e46 e46Var, g46 g46Var, p05 p05Var, Clock clock) {
        aiBrowserDatabase.getClass();
        clock.getClass();
        this.k = aiBrowserDatabase;
        this.l = e46Var;
        this.m = g46Var;
        this.n = p05Var;
        this.o = clock;
        this.p = new ba1(new e12[]{fj8.a(e46Var.a, new String[]{"tabs"}, new xn5((byte) 7)), fj8.a(g46Var.a, new String[]{"tab_groups"}, new xn5((byte) 15)), fj8.a(p05Var.a, new String[]{"recently_closed_tabs"}, new ov3((byte) 22))}, new l95(4, null, (byte) 0), (byte) 15);
    }

    public lc(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.k = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.m = str;
        this.n = str2;
        this.o = kr5.b;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.l = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            zu3.c();
            throw null;
        }
    }
}
