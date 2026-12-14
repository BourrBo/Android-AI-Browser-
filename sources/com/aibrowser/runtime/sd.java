package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseLongArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.google.ai.edge.litertlm.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sd extends ViewGroup implements q84, r95, va1, e74, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, g32 {
    public static Class S0;
    public static Method T0;
    public static Method U0;
    public static final tt3 V0 = new tt3();
    public static id W0;
    public static Method X0;
    public final pd1 A;
    public final tt3 A0;
    public final tm2 B;
    public float B0;
    public final i63 C;
    public float C0;
    public final et3 D;
    public float D0;
    public final e15 E;
    public float E0;
    public final qm5 F;
    public final pd F0;
    public final zd G;
    public final gd G0;
    public ne H;
    public boolean H0;
    public final wf I;
    public o82 I0;
    public final m00 J;
    public final bl2 J0;
    public final tt3 K;
    public final bd K0;
    public tt3 L;
    public final bd L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public boolean N0;
    public final mr3 O;
    public boolean O0;
    public final wo0 P;
    public final d45 P0;
    public final hi4 Q;
    public View Q0;
    public final pd1 R;
    public final od R0;
    public final pc S;
    public final qc T;
    public boolean U;
    public final s84 V;
    public boolean W;
    public jk a0;
    public tz0 b0;
    public boolean c0;
    public final xl3 d0;
    public long e0;
    public final int[] f0;
    public final float[] g0;
    public final Matrix h0;
    public final float[] i0;
    public final float[] j0;
    public final hi4 k;
    public long k0;
    public long l;
    public boolean l0;
    public final boolean m;
    public long m0;
    public qk2 n;
    public k82 n0;
    public td3 o;
    public jb6 o0;
    public ud3 p;
    public hb6 p0;
    public hj1 q;
    public final AtomicReference q0;
    public f65 r;
    public mc1 r0;
    public final uw s;
    public final ku3 s0;
    public final gd t;
    public final hi4 t0;
    public final hi4 u;
    public km2 u0;
    public final View v;
    public final nq3 v0;
    public final k32 w;
    public mj w0;
    public u21 x;
    public MotionEvent x0;
    public final hf y;
    public long y0;
    public final hi4 z;
    public final gm2 z0;

    public sd(Context context, bx0 bx0Var) {
        p53 p53Var;
        super(context);
        this.k = ip2.A(bx0Var);
        this.l = 9205357640488583168L;
        byte b = 1;
        this.m = true;
        this.r = es3.n;
        this.s = new uw();
        byte b2 = 0;
        this.t = new gd(this, (byte) 0);
        this.u = new hi4(ds3.h(context), es3.q);
        this.w = new k32(this, this);
        this.x = bx0Var.c().j();
        this.y = new hf();
        this.z = ip2.A(Boolean.FALSE);
        this.A = zv5.b(new bd(this, (byte) 2));
        this.B = new tm2();
        i63 i63Var = new i63(3);
        i63Var.d0(t95.c);
        i63Var.a0(getDensity());
        i63Var.f0(getViewConfiguration());
        i63Var.e0(new qd(this).y0(((k32) getFocusOwner()).e).y0(getDragAndDropManager().c));
        this.C = i63Var;
        et3 et3Var = un2.a;
        this.D = new et3();
        this.E = new e15(m13getLayoutNodes(), this);
        this.F = new qm5(getRoot(), new qq1(), m13getLayoutNodes());
        zd zdVar = new zd(this);
        this.G = zdVar;
        this.H = new ne(this, new nd(0, this, he.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, (byte) 0));
        this.I = new wf(this);
        this.J = new m00();
        this.K = new tt3();
        this.O = new mr3();
        i63 root = getRoot();
        wo0 wo0Var = new wo0();
        wo0Var.b = root;
        wo0Var.c = new df2(root.P.c);
        wo0Var.d = new d45((byte) 23);
        wo0Var.e = new gf2();
        this.P = wo0Var;
        this.Q = ip2.A(new Configuration(context.getResources().getConfiguration()));
        this.R = zv5.b(new bd(this, (byte) 3));
        this.S = new pc(this, getAutofillTree());
        this.T = new qc(new gm2(context), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.V = new s84(new hd(this, (byte) 0));
        this.d0 = new xl3(getRoot());
        this.e0 = 9223372034707292159L;
        this.f0 = new int[]{0, 0};
        this.g0 = tl3.a();
        this.h0 = new Matrix();
        this.i0 = tl3.a();
        this.j0 = tl3.a();
        this.k0 = -1L;
        this.m0 = 9187343241974906880L;
        this.q0 = new AtomicReference(null);
        this.s0 = bx0Var.p;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = e32.a;
        p53 p53Var2 = p53.k;
        if (layoutDirection != 0) {
            p53Var = layoutDirection != 1 ? null : p53.l;
        } else {
            p53Var = p53Var2;
        }
        this.t0 = ip2.A(p53Var != null ? p53Var : p53Var2);
        this.v0 = new nq3(this);
        this.z0 = new gm2((byte) 24);
        this.A0 = new tt3();
        this.B0 = Float.NaN;
        this.C0 = Float.NaN;
        this.D0 = Float.NaN;
        this.E0 = Float.NaN;
        this.F0 = new pd(this, (byte) 0);
        this.G0 = new gd(this, (byte) 1);
        this.I0 = new v8(this, b);
        this.J0 = new bl2(context, new hd(this, (byte) 1));
        this.K0 = new bd(this, (byte) 4);
        this.L0 = new bd(this, b2);
        addOnAttachStateChangeListener(this.H);
        setWillNotDraw(false);
        setFocusable(true);
        ge.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        xr6.e(this, zdVar);
        setOnDragListener(getDragAndDropManager());
        ae.a.a(this);
        if (l()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.v = view;
            addView(view, -1);
        }
        this.P0 = Build.VERSION.SDK_INT >= 31 ? new d45((byte) 27) : null;
        this.R0 = new od(this);
    }

    public static void d(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof sd) {
                ((sd) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                d((ViewGroup) childAt);
            }
        }
    }

    public static long e(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    public static final boolean f(sd sdVar, KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    private final sl0 getCanvasHolder() {
        return getComposeViewContext().u;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    private final jb6 getLegacyTextInputServiceAndroid() {
        jb6 jb6Var = this.o0;
        if (jb6Var != null) {
            return jb6Var;
        }
        jb6 jb6Var2 = new jb6(getView(), this, new dd(this));
        this.o0 = jb6Var2;
        return jb6Var2;
    }

    private final bx0 get_composeViewContext() {
        return (bx0) this.k.getValue();
    }

    public static final boolean i(MotionEvent motionEvent, sd sdVar) {
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    public static void j(i63 i63Var) {
        i63Var.E();
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            j((i63) objArr[i2]);
        }
    }

    public static boolean l() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean m(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || !nr3.a.a(motionEvent, i);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.z.setValue(Boolean.valueOf(z));
    }

    private void setDensity(wc1 wc1Var) {
        this.u.setValue(wc1Var);
    }

    private void setLayoutDirection(p53 p53Var) {
        this.t0.setValue(p53Var);
    }

    private final void set_composeViewContext(bx0 bx0Var) {
        this.k.setValue(bx0Var);
    }

    public final void A() {
        if (this.l0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.k0) {
            this.k0 = jCurrentAnimationTimeMillis;
            rj0 rj0Var = rj0.a;
            Matrix matrix = this.h0;
            float[] fArr = this.i0;
            int[] iArr = this.f0;
            rj0Var.a(this, fArr, matrix, iArr);
            hq2.A(fArr, this.j0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.m0 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    public final void B(MotionEvent motionEvent) {
        this.k0 = AnimationUtils.currentAnimationTimeMillis();
        Matrix matrix = this.h0;
        int[] iArr = this.f0;
        rj0 rj0Var = rj0.a;
        float[] fArr = this.i0;
        rj0Var.a(this, fArr, matrix, iArr);
        hq2.A(fArr, this.j0);
        float x = motionEvent.getX();
        long jB = tl3.b((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x) << 32), fArr);
        this.m0 = (((long) Float.floatToRawIntBits(motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32)))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L)))) & 4294967295L);
    }

    public final boolean C() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void D(z72 z72Var) {
        uw uwVar = this.s;
        boolean zIsEmpty = uwVar.isEmpty();
        uwVar.addLast(z72Var);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(this.t);
            } else {
                lw.n("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    public final void E(i63 i63Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (i63Var != null) {
            while (i63Var != null && i63Var.r() == g63.k) {
                if (!this.c0) {
                    i63 i63VarU = i63Var.u();
                    if (i63VarU == null) {
                        break;
                    }
                    long j = i63VarU.P.c.n;
                    if (tz0.f(j) && tz0.e(j)) {
                        break;
                    }
                }
                i63Var = i63Var.u();
            }
            if (i63Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j) {
        A();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.m0 >> 32));
        return tl3.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.m0 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.j0);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        if (this.M0) {
            this.M0 = false;
            hc3 hc3Var = getComposeViewContext().t;
            iv6.a.setValue(new ip4(motionEvent.getMetaState()));
        }
        mr3 mr3Var = this.O;
        gm2 gm2VarC = mr3Var.c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        wo0 wo0Var = this.P;
        if (gm2VarC == null) {
            if (!wo0Var.a) {
                ((aj3) ((d45) wo0Var.d).l).a();
                ((df2) wo0Var.c).c();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) gm2VarC.k;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i = size - 1;
            obj = arrayList.get(size);
            if (((cp4) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i < 0) {
                obj = null;
                break;
            }
            size = i;
        }
        cp4 cp4Var = (cp4) obj;
        if (cp4Var != null) {
            this.l = cp4Var.d;
        }
        int iC = wo0Var.c(gm2VarC, this, n(motionEvent));
        gm2VarC.l = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iC & 1) != 0) {
            return iC;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        mr3Var.c.delete(pointerId);
        mr3Var.b.delete(pointerId);
        return iC;
    }

    public final void H(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || actionIndex > i4) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jQ = q((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jQ >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jQ & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        gm2 gm2VarC = this.O.c(motionEventObtain, this);
        gm2VarC.getClass();
        this.P.c(gm2VarC, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void I(o82 o82Var, h11 h11Var) {
        rd rdVar;
        if (h11Var instanceof rd) {
            rdVar = (rd) h11Var;
            int i = rdVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                rdVar.m = i - Integer.MIN_VALUE;
            } else {
                rdVar = new rd(this, h11Var);
            }
        } else {
            rdVar = new rd(this, h11Var);
        }
        Object obj = rdVar.k;
        int i2 = rdVar.m;
        if (i2 == 0) {
            et2.M(obj);
            f0 f0Var = new f0(this, (byte) 5);
            rdVar.m = 1;
            if (qp2.E(new im1(f0Var, this.q0, o82Var, (g11) null, (byte) 6), rdVar) == e31.k) {
                return;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            et2.M(obj);
        }
        lw.m();
    }

    public final void J(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (qp2.o(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale == configuration.fontScale && configuration2.densityDpi == configuration.densityDpi) {
            return;
        }
        setDensity(ds3.h(getContext()));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    public final void K() {
        boolean z;
        int i;
        int[] iArr = this.f0;
        getLocationOnScreen(iArr);
        long j = this.e0;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 == i4 && i3 == iArr[1] && this.k0 >= 0) {
            z = false;
        } else {
            this.e0 = (4294967295L & ((long) iArr[1])) | (((long) i4) << 32);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                nu3 nu3VarA = getRoot().A();
                Object[] objArr = nu3VarA.k;
                int i5 = nu3VarA.m;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((i63) objArr[i6]).Q.p.z0();
                }
                z = true;
            }
        }
        A();
        View rootView = this.Q0;
        if (rootView == null) {
            rootView = getRootView();
            this.Q0 = rootView;
        }
        e15 rectManager = getRectManager();
        long j2 = this.e0;
        long jQ0 = pj6.q0(this.m0);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.i0;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = ((((((((((fArr[0] == 1.0f ? 1 : 0) & (fArr[1] == 0.0f ? 1 : 0)) & (fArr[2] == 0.0f ? 1 : 0)) & (fArr[4] == 0.0f ? 1 : 0)) & (fArr[5] == 1.0f ? 1 : 0)) & (fArr[6] == 0.0f ? 1 : 0)) & (fArr[8] == 0.0f ? 1 : 0)) & (fArr[9] == 0.0f ? 1 : 0)) & (fArr[10] == 1.0f ? 1 : 0)) << 1) | ((fArr[15] == 1.0f ? 1 : 0) & (fArr[12] == 0.0f ? 1 : 0) & (fArr[13] == 0.0f ? 1 : 0) & (fArr[14] == 0.0f ? 1 : 0));
        }
        id6 id6Var = rectManager.d;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.g = id6Var.b(j2, jQ0, fArr, width, height) || rectManager.g;
        this.d0.d(z);
        getRectManager().a();
    }

    public final void L(float f) {
        if (l()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.B0) || f > this.B0) {
                    this.B0 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.C0) || f < this.C0) {
                    this.C0 = f;
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.g32
    public final void a(w32 w32Var, w32 w32Var2) {
        jz3 jz3Var;
        boolean z;
        jz3 jz3Var2;
        boolean z2;
        if (w32Var != null) {
            w32 w32Var3 = w32Var;
            if (!w32Var3.k.x) {
                rl2.b("visitAncestors called on an unattached node");
            }
            kq3 kq3Var = w32Var3.k;
            i63 i63VarQ = t60.Q(w32Var);
            eu3 eu3Var = null;
            ArrayList arrayList = null;
            while (i63VarQ != null) {
                if ((i63VarQ.P.f.n & 2097152) != 0) {
                    while (kq3Var != null) {
                        if ((kq3Var.m & 2097152) != 0) {
                            kq3 kq3VarM = kq3Var;
                            nu3 nu3Var = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof zk2) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(kq3VarM);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (kq3VarM.m & 2097152) != 0 && (kq3VarM instanceof ic1)) {
                                    int i = 0;
                                    for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                        if ((kq3Var2.m & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                kq3VarM = kq3Var2;
                                            } else {
                                                if (nu3Var == null) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var.b(kq3Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var);
                            }
                        }
                        kq3Var = kq3Var.o;
                    }
                }
                i63VarQ = i63VarQ.u();
                kq3Var = (i63VarQ == null || (jz3Var2 = i63VarQ.P) == null) ? null : jz3Var2.e;
            }
            if (arrayList == null) {
                return;
            }
            if (w32Var2 != null) {
                if (!w32Var2.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3 kq3Var3 = w32Var2.k;
                i63 i63VarQ2 = t60.Q(w32Var2);
                eu3 eu3Var2 = null;
                while (i63VarQ2 != null) {
                    if ((i63VarQ2.P.f.n & 2097152) != 0) {
                        while (kq3Var3 != null) {
                            if ((kq3Var3.m & 2097152) != 0) {
                                kq3 kq3VarM2 = kq3Var3;
                                nu3 nu3Var2 = null;
                                while (kq3VarM2 != null) {
                                    if (kq3VarM2 instanceof zk2) {
                                        if (eu3Var2 == null) {
                                            eu3 eu3Var3 = hd5.a;
                                            eu3Var2 = new eu3();
                                        }
                                        eu3Var2.a(kq3VarM2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (kq3VarM2.m & 2097152) != 0 && (kq3VarM2 instanceof ic1)) {
                                        int i2 = 0;
                                        for (kq3 kq3Var4 = ((ic1) kq3VarM2).z; kq3Var4 != null; kq3Var4 = kq3Var4.p) {
                                            if ((kq3Var4.m & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    kq3VarM2 = kq3Var4;
                                                } else {
                                                    if (nu3Var2 == null) {
                                                        nu3Var2 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM2 != null) {
                                                        nu3Var2.b(kq3VarM2);
                                                        kq3VarM2 = null;
                                                    }
                                                    nu3Var2.b(kq3Var4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    kq3VarM2 = t60.M(nu3Var2);
                                }
                            }
                            kq3Var3 = kq3Var3.o;
                        }
                    }
                    i63VarQ2 = i63VarQ2.u();
                    kq3Var3 = (i63VarQ2 == null || (jz3Var = i63VarQ2.P) == null) ? null : jz3Var.e;
                }
                eu3Var = eu3Var2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                zk2 zk2Var = (zk2) arrayList.get(i3);
                if (!(eu3Var != null ? eu3Var.c(zk2Var) : false)) {
                    zk2Var.p0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        w32 w32Var = ((k32) getFocusOwner()).c;
        if (!w32Var.x) {
            return;
        }
        if (!w32Var.k.x) {
            rl2.b("visitSubtreeIf called on an unattached node");
        }
        nu3 nu3Var = new nu3(0, new kq3[16]);
        kq3 kq3Var = w32Var.k;
        kq3 kq3Var2 = kq3Var.p;
        if (kq3Var2 == null) {
            t60.i(nu3Var, kq3Var);
        } else {
            nu3Var.b(kq3Var2);
        }
        while (true) {
            int i3 = nu3Var.m;
            if (i3 == 0) {
                return;
            }
            kq3 kq3Var3 = (kq3) nu3Var.k(i3 - 1);
            if ((kq3Var3.n & 1024) != 0) {
                for (kq3 kq3Var4 = kq3Var3; kq3Var4 != null && kq3Var4.x; kq3Var4 = kq3Var4.p) {
                    if ((kq3Var4.m & 1024) != 0) {
                        kq3 kq3VarM = kq3Var4;
                        nu3 nu3Var2 = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof w32) {
                                w32 w32Var2 = (w32) kq3VarM;
                                if (w32Var2.x && w32Var2.g1().b()) {
                                    super.addFocusables(arrayList, i, i2);
                                    w32 w32Var3 = ((k32) getFocusOwner()).c;
                                    if (w32Var3.x) {
                                        if (!w32Var3.k.x) {
                                            rl2.b("visitSubtreeIf called on an unattached node");
                                        }
                                        nu3 nu3Var3 = new nu3(0, new kq3[16]);
                                        kq3 kq3Var5 = w32Var3.k;
                                        kq3 kq3Var6 = kq3Var5.p;
                                        if (kq3Var6 == null) {
                                            t60.i(nu3Var3, kq3Var5);
                                        } else {
                                            nu3Var3.b(kq3Var6);
                                        }
                                        while (true) {
                                            int i4 = nu3Var3.m;
                                            if (i4 == 0) {
                                                break;
                                            }
                                            kq3 kq3Var7 = (kq3) nu3Var3.k(i4 - 1);
                                            if ((kq3Var7.n & 1024) != 0) {
                                                for (kq3 kq3Var8 = kq3Var7; kq3Var8 != null && kq3Var8.x; kq3Var8 = kq3Var8.p) {
                                                    if ((kq3Var8.m & 1024) != 0) {
                                                        kq3 kq3VarM2 = kq3Var8;
                                                        nu3 nu3Var4 = null;
                                                        while (kq3VarM2 != null) {
                                                            if (kq3VarM2 instanceof w32) {
                                                                w32 w32Var4 = (w32) kq3VarM2;
                                                                if (w32Var4.x) {
                                                                    m32 m32VarG1 = w32Var4.g1();
                                                                    if (w32Var4.x && !w32Var4.y && m32VarG1.b()) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((kq3VarM2.m & 1024) != 0 && (kq3VarM2 instanceof ic1)) {
                                                                int i5 = 0;
                                                                for (kq3 kq3Var9 = ((ic1) kq3VarM2).z; kq3Var9 != null; kq3Var9 = kq3Var9.p) {
                                                                    if ((kq3Var9.m & 1024) != 0) {
                                                                        i5++;
                                                                        if (i5 == 1) {
                                                                            kq3VarM2 = kq3Var9;
                                                                        } else {
                                                                            if (nu3Var4 == null) {
                                                                                nu3Var4 = new nu3(0, new kq3[16]);
                                                                            }
                                                                            if (kq3VarM2 != null) {
                                                                                nu3Var4.b(kq3VarM2);
                                                                                kq3VarM2 = null;
                                                                            }
                                                                            nu3Var4.b(kq3Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i5 == 1) {
                                                                }
                                                            }
                                                            kq3VarM2 = t60.M(nu3Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            t60.i(nu3Var3, kq3Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                int i6 = 0;
                                for (kq3 kq3Var10 = ((ic1) kq3VarM).z; kq3Var10 != null; kq3Var10 = kq3Var10.p) {
                                    if ((kq3Var10.m & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            kq3VarM = kq3Var10;
                                        } else {
                                            if (nu3Var2 == null) {
                                                nu3Var2 = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM != null) {
                                                nu3Var2.b(kq3VarM);
                                                kq3VarM = null;
                                            }
                                            nu3Var2.b(kq3Var10);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            kq3VarM = t60.M(nu3Var2);
                        }
                    }
                }
            }
            t60.i(nu3Var, kq3Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        hm5 hm5VarW;
        k82 k82Var;
        k82 k82Var2;
        qc autofillManager = getAutofillManager();
        if (autofillManager != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                i63 i63Var = (i63) autofillManager.l.c.b(iKeyAt);
                if (i63Var != null && (hm5VarW = i63Var.w()) != null) {
                    du3 du3Var = hm5VarW.k;
                    Object objG = du3Var.g(gm5.g);
                    if (objG == null) {
                        objG = null;
                    }
                    q2 q2Var = (q2) objG;
                    if (q2Var != null && (k82Var2 = (k82) q2Var.b) != null) {
                    }
                    Object objG2 = du3Var.g(gm5.h);
                    q2 q2Var2 = (q2) (objG2 != null ? objG2 : null);
                    if (q2Var2 != null && (k82Var = (k82) q2Var2.b) != null) {
                    }
                }
            }
        }
        pc autofill = getAutofill();
        if (autofill != null) {
            c68.b(autofill, sparseArray);
        }
    }

    public final void c(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iD;
        zd zdVar = this.G;
        if (qp2.o(str, zdVar.N)) {
            int iD2 = zdVar.L.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (!qp2.o(str, zdVar.O) || (iD = zdVar.M.d(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iD);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.G.h(i, this.l, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.G.h(i, this.l, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tt3 tt3Var = this.K;
        if (!isAttachedToWindow()) {
            j(getRoot());
        }
        r(true);
        sv5.h().m();
        this.M = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            sl0 canvasHolder = getCanvasHolder();
            uc ucVar = canvasHolder.a;
            Canvas canvas2 = ucVar.a;
            ucVar.a = canvas;
            getRoot().i(ucVar, null);
            canvasHolder.a.a = canvas2;
            if (tt3Var.j()) {
                int i = tt3Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((vc2) ((n84) tt3Var.g(i2))).g();
                }
            }
            int i3 = fs6.k;
            tt3Var.d();
            this.M = false;
            Trace.endSection();
            tt3 tt3Var2 = this.L;
            if (tt3Var2 != null) {
                tt3Var.b(tt3Var2);
                tt3Var2.d();
            }
            if (l()) {
                if (Float.compare(this.B0, this.D0) != 0) {
                    float f = this.B0;
                    this.D0 = f;
                    oo.a(this, f);
                }
                View view = this.v;
                if (view != null) {
                    if (Float.compare(this.C0, this.E0) != 0) {
                        float f2 = this.C0;
                        this.E0 = f2;
                        oo.a(view, f2);
                    }
                    if (!Float.isNaN(this.C0)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.B0 = Float.NaN;
                this.C0 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:204:0x02af  */
    /* JADX WARN: Code duplicated, block: B:206:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:207:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:210:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:211:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:214:0x0306  */
    /* JADX WARN: Code duplicated, block: B:216:0x030f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x0311  */
    /* JADX WARN: Code duplicated, block: B:220:0x0331  */
    /* JADX WARN: Code duplicated, block: B:222:0x033c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0343  */
    /* JADX WARN: Code duplicated, block: B:225:0x034e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0352  */
    /* JADX WARN: Code duplicated, block: B:229:0x0361  */
    /* JADX WARN: Code duplicated, block: B:233:0x0387  */
    /* JADX WARN: Code duplicated, block: B:234:0x038c  */
    /* JADX WARN: Code duplicated, block: B:369:0x0558  */
    /* JADX WARN: Code duplicated, block: B:376:0x0567  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r7v18 */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int pointerCount;
        ArrayList arrayList;
        int i2;
        qk2 qk2Var;
        String str;
        int iE;
        yf yfVar;
        int pointerId;
        int iIndexOfKey;
        long jValueAt;
        long jFloatToRawIntBits;
        boolean z2;
        lr3 lr3Var;
        long j;
        long eventTime;
        long jD;
        boolean zC;
        zk2 zk2Var;
        jz3 jz3Var;
        boolean z3;
        ?? M;
        jz3 jz3Var2;
        zk2 zk2Var2;
        boolean z4;
        int size;
        int size2;
        jz3 jz3Var3;
        boolean z5;
        Object obj;
        jz3 jz3Var4;
        int action;
        boolean z6;
        ld ldVar;
        int size3;
        jz3 jz3Var5;
        boolean z7;
        kq3 kq3VarM;
        jz3 jz3Var6;
        if (this.H0) {
            gd gdVar = this.G0;
            removeCallbacks(gdVar);
            if (motionEvent.getActionMasked() == 8) {
                this.H0 = false;
            } else {
                gdVar.run();
            }
        }
        if (m(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        String str2 = "visitAncestors called on an unattached node";
        if (motionEvent.getActionMasked() == 8) {
            if (!motionEvent.isFromSource(4194304)) {
                return (h(motionEvent) & 4) != 0;
            }
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            motionEvent.getAxisValue(26);
            getContext();
            fb8.e(viewConfiguration);
            getContext();
            fb8.d(viewConfiguration);
            motionEvent.getEventTime();
            motionEvent.getDeviceId();
            h32 focusOwner = getFocusOwner();
            f8 f8Var = new f8(this, motionEvent, (byte) 2);
            k32 k32Var = (k32) focusOwner;
            if (k32Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
                return false;
            }
            w32 w32VarB = oj8.b(k32Var.c);
            if (w32VarB != null) {
                if (!w32VarB.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3 kq3Var = w32VarB.k;
                i63 i63VarQ = t60.Q(w32VarB);
                loop0: while (true) {
                    if (i63VarQ == null) {
                        kq3VarM = null;
                        break;
                    }
                    if ((i63VarQ.P.f.n & 16384) != 0) {
                        while (kq3Var != null) {
                            if ((kq3Var.m & 16384) != 0) {
                                kq3VarM = kq3Var;
                                nu3 nu3Var = null;
                                while (kq3VarM != null) {
                                    if (kq3VarM instanceof ld) {
                                        break loop0;
                                    }
                                    if ((kq3VarM.m & 16384) != 0 && (kq3VarM instanceof ic1)) {
                                        int i3 = 0;
                                        for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                            if ((kq3Var2.m & 16384) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    kq3VarM = kq3Var2;
                                                } else {
                                                    if (nu3Var == null) {
                                                        nu3Var = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM != null) {
                                                        nu3Var.b(kq3VarM);
                                                        kq3VarM = null;
                                                    }
                                                    nu3Var.b(kq3Var2);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    kq3VarM = t60.M(nu3Var);
                                }
                            }
                            kq3Var = kq3Var.o;
                        }
                    }
                    i63VarQ = i63VarQ.u();
                    kq3Var = (i63VarQ == null || (jz3Var6 = i63VarQ.P) == null) ? null : jz3Var6.e;
                }
                ldVar = (ld) kq3VarM;
            } else {
                ldVar = null;
            }
            if (ldVar != null) {
                if (!ldVar.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3 kq3Var3 = ldVar.k.o;
                i63 i63VarQ2 = t60.Q(ldVar);
                ArrayList arrayList2 = null;
                while (i63VarQ2 != null) {
                    if ((i63VarQ2.P.f.n & 16384) != 0) {
                        while (kq3Var3 != null) {
                            if ((kq3Var3.m & 16384) != 0) {
                                kq3 kq3VarM2 = kq3Var3;
                                nu3 nu3Var2 = null;
                                while (kq3VarM2 != null) {
                                    if (kq3VarM2 instanceof ld) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(kq3VarM2);
                                        z7 = false;
                                    } else {
                                        z7 = true;
                                    }
                                    if (z7 && (kq3VarM2.m & 16384) != 0 && (kq3VarM2 instanceof ic1)) {
                                        int i4 = 0;
                                        for (kq3 kq3Var4 = ((ic1) kq3VarM2).z; kq3Var4 != null; kq3Var4 = kq3Var4.p) {
                                            if ((kq3Var4.m & 16384) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    kq3VarM2 = kq3Var4;
                                                } else {
                                                    if (nu3Var2 == null) {
                                                        nu3Var2 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM2 != null) {
                                                        nu3Var2.b(kq3VarM2);
                                                        kq3VarM2 = null;
                                                    }
                                                    nu3Var2.b(kq3Var4);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    kq3VarM2 = t60.M(nu3Var2);
                                }
                            }
                            kq3Var3 = kq3Var3.o;
                        }
                    }
                    i63VarQ2 = i63VarQ2.u();
                    kq3Var3 = (i63VarQ2 == null || (jz3Var5 = i63VarQ2.P) == null) ? null : jz3Var5.e;
                }
                if (arrayList2 != null && (size3 = arrayList2.size() - 1) >= 0) {
                    while (true) {
                        int i5 = size3 - 1;
                        ((ld) arrayList2.get(size3)).getClass();
                        if (i5 < 0) {
                            break;
                        }
                        size3 = i5;
                    }
                }
                kq3 kq3VarM3 = ldVar.k;
                nu3 nu3Var3 = null;
                while (kq3VarM3 != null) {
                    if (!(kq3VarM3 instanceof ld) && (kq3VarM3.m & 16384) != 0 && (kq3VarM3 instanceof ic1)) {
                        int i6 = 0;
                        for (kq3 kq3Var5 = ((ic1) kq3VarM3).z; kq3Var5 != null; kq3Var5 = kq3Var5.p) {
                            if ((kq3Var5.m & 16384) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    kq3VarM3 = kq3Var5;
                                } else {
                                    if (nu3Var3 == null) {
                                        nu3Var3 = new nu3(0, new kq3[16]);
                                    }
                                    if (kq3VarM3 != null) {
                                        nu3Var3.b(kq3VarM3);
                                        kq3VarM3 = null;
                                    }
                                    nu3Var3.b(kq3Var5);
                                }
                            }
                        }
                        if (i6 == 1) {
                        }
                    }
                    kq3VarM3 = t60.M(nu3Var3);
                }
                if (!((Boolean) f8Var.a()).booleanValue()) {
                    kq3 kq3VarM4 = ldVar.k;
                    nu3 nu3Var4 = null;
                    while (kq3VarM4 != null) {
                        if (!(kq3VarM4 instanceof ld) && (kq3VarM4.m & 16384) != 0 && (kq3VarM4 instanceof ic1)) {
                            int i7 = 0;
                            for (kq3 kq3Var6 = ((ic1) kq3VarM4).z; kq3Var6 != null; kq3Var6 = kq3Var6.p) {
                                if ((kq3Var6.m & 16384) != 0) {
                                    i7++;
                                    if (i7 == 1) {
                                        kq3VarM4 = kq3Var6;
                                    } else {
                                        if (nu3Var4 == null) {
                                            nu3Var4 = new nu3(0, new kq3[16]);
                                        }
                                        if (kq3VarM4 != null) {
                                            nu3Var4.b(kq3VarM4);
                                            kq3VarM4 = null;
                                        }
                                        nu3Var4.b(kq3Var6);
                                    }
                                }
                            }
                            if (i7 == 1) {
                            }
                        }
                        kq3VarM4 = t60.M(nu3Var4);
                    }
                    if (arrayList2 != null) {
                        int size4 = arrayList2.size();
                        for (int i8 = 0; i8 < size4; i8++) {
                            ((ld) arrayList2.get(i8)).getClass();
                        }
                    }
                }
            }
        }
        if (!motionEvent.isFromSource(2097152)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        qk2 qk2Var2 = this.n;
        mr3 mr3Var = this.O;
        aj3 aj3Var = mr3Var.e;
        SparseLongArray sparseLongArray = mr3Var.b;
        int actionMasked = motionEvent.getActionMasked();
        mr3Var.b(motionEvent);
        if (actionMasked == 3) {
            sparseLongArray.clear();
            mr3Var.c.clear();
            i = 2097152;
            str = "visitAncestors called on an unattached node";
            yfVar = null;
        } else {
            mr3Var.a(motionEvent);
            int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
            if (actionMasked == 0 || actionMasked == 2) {
                i = 2097152;
            } else {
                i = 2097152;
                z = actionMasked == 5;
                pointerCount = motionEvent.getPointerCount();
                arrayList = new ArrayList(pointerCount);
                i2 = 0;
                while (i2 < pointerCount) {
                    pointerId = motionEvent.getPointerId(i2);
                    iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
                    if (iIndexOfKey >= 0) {
                        jValueAt = sparseLongArray.valueAt(iIndexOfKey);
                    } else {
                        jValueAt = mr3Var.a;
                        mr3Var.a = jValueAt + 1;
                        sparseLongArray.put(pointerId, jValueAt);
                    }
                    mr3 mr3Var2 = mr3Var;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getY(i2))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i2))) << 32);
                    if (i2 != actionIndex) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lr3Var = (lr3) aj3Var.c(jValueAt);
                    if (i2 == actionIndex) {
                        aj3Var.f(jValueAt);
                    } else {
                        if (z != 0) {
                            j = jValueAt;
                            aj3Var.e(j, lr3.a(lr3.b(motionEvent.getEventTime(), jFloatToRawIntBits)));
                        }
                        long eventTime2 = motionEvent.getEventTime();
                        float pressure = motionEvent.getPressure(i2);
                        if (lr3Var != null) {
                            eventTime = lr3.e(lr3Var.f());
                        } else {
                            eventTime = motionEvent.getEventTime();
                        }
                        long j2 = eventTime;
                        if (lr3Var != null) {
                            jD = lr3.d(lr3Var.f());
                        } else {
                            jD = jFloatToRawIntBits;
                        }
                        if (lr3Var != null) {
                            zC = lr3.c(lr3Var.f());
                        } else {
                            zC = false;
                        }
                        arrayList.add(new rk2(j, eventTime2, jFloatToRawIntBits, z2, pressure, j2, jD, zC));
                        i2++;
                        str2 = str2;
                        arrayList = arrayList;
                        mr3Var = mr3Var2;
                        qk2Var2 = qk2Var2;
                        z = z;
                    }
                    j = jValueAt;
                    long eventTime3 = motionEvent.getEventTime();
                    float pressure2 = motionEvent.getPressure(i2);
                    if (lr3Var != null) {
                        eventTime = lr3.e(lr3Var.f());
                    } else {
                        eventTime = motionEvent.getEventTime();
                    }
                    long j3 = eventTime;
                    if (lr3Var != null) {
                        jD = lr3.d(lr3Var.f());
                    } else {
                        jD = jFloatToRawIntBits;
                    }
                    if (lr3Var != null) {
                        zC = lr3.c(lr3Var.f());
                    } else {
                        zC = false;
                    }
                    arrayList.add(new rk2(j, eventTime3, jFloatToRawIntBits, z2, pressure2, j3, jD, zC));
                    i2++;
                    str2 = str2;
                    arrayList = arrayList;
                    mr3Var = mr3Var2;
                    qk2Var2 = qk2Var2;
                    z = z;
                }
                qk2Var = qk2Var2;
                str = str2;
                ArrayList arrayList3 = arrayList;
                mr3Var.e(motionEvent);
                if (qk2Var != null) {
                    iE = qk2Var.a;
                } else {
                    iE = z68.e(motionEvent);
                }
                yfVar = new yf(arrayList3, iE, motionEvent);
            }
            pointerCount = motionEvent.getPointerCount();
            arrayList = new ArrayList(pointerCount);
            i2 = 0;
            while (i2 < pointerCount) {
                pointerId = motionEvent.getPointerId(i2);
                iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
                if (iIndexOfKey >= 0) {
                    jValueAt = sparseLongArray.valueAt(iIndexOfKey);
                } else {
                    jValueAt = mr3Var.a;
                    mr3Var.a = jValueAt + 1;
                    sparseLongArray.put(pointerId, jValueAt);
                }
                mr3 mr3Var3 = mr3Var;
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getY(i2))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i2))) << 32);
                if (i2 != actionIndex) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lr3Var = (lr3) aj3Var.c(jValueAt);
                if (i2 == actionIndex) {
                    aj3Var.f(jValueAt);
                } else {
                    if (z != 0) {
                        j = jValueAt;
                        aj3Var.e(j, lr3.a(lr3.b(motionEvent.getEventTime(), jFloatToRawIntBits)));
                    }
                    long eventTime4 = motionEvent.getEventTime();
                    float pressure3 = motionEvent.getPressure(i2);
                    if (lr3Var != null) {
                        eventTime = lr3.e(lr3Var.f());
                    } else {
                        eventTime = motionEvent.getEventTime();
                    }
                    long j4 = eventTime;
                    if (lr3Var != null) {
                        jD = lr3.d(lr3Var.f());
                    } else {
                        jD = jFloatToRawIntBits;
                    }
                    if (lr3Var != null) {
                        zC = lr3.c(lr3Var.f());
                    } else {
                        zC = false;
                    }
                    arrayList.add(new rk2(j, eventTime4, jFloatToRawIntBits, z2, pressure3, j4, jD, zC));
                    i2++;
                    str2 = str2;
                    arrayList = arrayList;
                    mr3Var = mr3Var3;
                    qk2Var2 = qk2Var2;
                    z = z;
                }
                j = jValueAt;
                long eventTime5 = motionEvent.getEventTime();
                float pressure4 = motionEvent.getPressure(i2);
                if (lr3Var != null) {
                    eventTime = lr3.e(lr3Var.f());
                } else {
                    eventTime = motionEvent.getEventTime();
                }
                long j5 = eventTime;
                if (lr3Var != null) {
                    jD = lr3.d(lr3Var.f());
                } else {
                    jD = jFloatToRawIntBits;
                }
                if (lr3Var != null) {
                    zC = lr3.c(lr3Var.f());
                } else {
                    zC = false;
                }
                arrayList.add(new rk2(j, eventTime5, jFloatToRawIntBits, z2, pressure4, j5, jD, zC));
                i2++;
                str2 = str2;
                arrayList = arrayList;
                mr3Var = mr3Var3;
                qk2Var2 = qk2Var2;
                z = z;
            }
            qk2Var = qk2Var2;
            str = str2;
            ArrayList arrayList4 = arrayList;
            mr3Var.e(motionEvent);
            if (qk2Var != null) {
                iE = qk2Var.a;
            } else {
                iE = z68.e(motionEvent);
            }
            yfVar = new yf(arrayList4, iE, motionEvent);
        }
        bl2 bl2Var = this.J0;
        if (yfVar == null) {
            w32 w32VarF = ((k32) getFocusOwner()).f();
            if (w32VarF != null) {
                if (!w32VarF.k.x) {
                    rl2.b(str);
                }
                kq3 kq3Var7 = w32VarF.k;
                i63 i63VarQ3 = t60.Q(w32VarF);
                loop26: while (true) {
                    if (i63VarQ3 == null) {
                        M = 0;
                        break;
                    }
                    if ((i63VarQ3.P.f.n & i) != 0) {
                        while (kq3Var7 != null) {
                            if ((kq3Var7.m & i) != 0) {
                                M = kq3Var7;
                                ?? nu3Var5 = 0;
                                while (M != 0) {
                                    if (M instanceof zk2) {
                                        break loop26;
                                    }
                                    if ((M.m & i) != 0 && (M instanceof ic1)) {
                                        kq3 kq3Var8 = ((ic1) M).z;
                                        int i9 = 0;
                                        while (kq3Var8 != null) {
                                            if ((kq3Var8.m & i) != 0) {
                                                i9++;
                                                if (i9 == 1) {
                                                    M = M;
                                                    nu3Var5 = nu3Var5;
                                                    nu3Var5 = nu3Var5;
                                                    M = kq3Var8;
                                                } else {
                                                    if (nu3Var5 == 0) {
                                                        nu3Var5 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (M != 0) {
                                                        nu3Var5.b(M);
                                                        M = 0;
                                                    }
                                                    nu3Var5.b(kq3Var8);
                                                }
                                            } else {
                                                M = M;
                                                nu3Var5 = nu3Var5;
                                            }
                                            kq3Var8 = kq3Var8.p;
                                            M = M;
                                            nu3Var5 = nu3Var5;
                                        }
                                        M = M;
                                        nu3Var5 = nu3Var5;
                                        if (i9 == 1) {
                                        }
                                    }
                                    M = t60.M(nu3Var5);
                                }
                            }
                            kq3Var7 = kq3Var7.o;
                        }
                    }
                    i63VarQ3 = i63VarQ3.u();
                    kq3Var7 = (i63VarQ3 == null || (jz3Var2 = i63VarQ3.P) == null) ? null : jz3Var2.e;
                }
                zk2Var = (zk2) M;
            } else {
                zk2Var = null;
            }
            if (zk2Var != null) {
                kq3 kq3Var9 = (kq3) zk2Var;
                if (!kq3Var9.k.x) {
                    rl2.b(str);
                }
                kq3 kq3Var10 = kq3Var9.k.o;
                i63 i63VarQ4 = t60.Q(zk2Var);
                ArrayList arrayList5 = null;
                while (i63VarQ4 != null) {
                    if ((i63VarQ4.P.f.n & i) != 0) {
                        while (kq3Var10 != null) {
                            if ((kq3Var10.m & i) != 0) {
                                kq3 kq3VarM5 = kq3Var10;
                                nu3 nu3Var6 = null;
                                while (kq3VarM5 != null) {
                                    if (kq3VarM5 instanceof zk2) {
                                        if (arrayList5 == null) {
                                            arrayList5 = new ArrayList();
                                        }
                                        arrayList5.add(kq3VarM5);
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    if (z3 && (kq3VarM5.m & i) != 0 && (kq3VarM5 instanceof ic1)) {
                                        int i10 = 0;
                                        for (kq3 kq3Var11 = ((ic1) kq3VarM5).z; kq3Var11 != null; kq3Var11 = kq3Var11.p) {
                                            if ((kq3Var11.m & i) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    kq3VarM5 = kq3Var11;
                                                } else {
                                                    if (nu3Var6 == null) {
                                                        nu3Var6 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM5 != null) {
                                                        nu3Var6.b(kq3VarM5);
                                                        kq3VarM5 = null;
                                                    }
                                                    nu3Var6.b(kq3Var11);
                                                }
                                            }
                                        }
                                        if (i10 != 1) {
                                            kq3VarM5 = t60.M(nu3Var6);
                                        }
                                    } else {
                                        kq3VarM5 = t60.M(nu3Var6);
                                    }
                                }
                            }
                            kq3Var10 = kq3Var10.o;
                        }
                    }
                    i63VarQ4 = i63VarQ4.u();
                    kq3Var10 = (i63VarQ4 == null || (jz3Var = i63VarQ4.P) == null) ? null : jz3Var.e;
                }
                zk2Var.p0();
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    for (int i11 = 0; i11 < size5; i11++) {
                        ((zk2) arrayList5.get(i11)).p0();
                    }
                }
            }
            bl2Var.b = 0;
            bl2Var.c = true;
            return true;
        }
        k32 k32Var2 = (k32) getFocusOwner();
        if (!k32Var2.d.e) {
            w32 w32VarF2 = k32Var2.f();
            if (w32VarF2 != null) {
                if (!w32VarF2.k.x) {
                    rl2.b(str);
                }
                kq3 kq3Var12 = w32VarF2.k;
                i63 i63VarQ5 = t60.Q(w32VarF2);
                loop14: while (true) {
                    if (i63VarQ5 == null) {
                        obj = null;
                        break;
                    }
                    if ((i63VarQ5.P.f.n & i) != 0) {
                        while (kq3Var12 != null) {
                            if ((kq3Var12.m & i) != 0) {
                                kq3 kq3VarM6 = kq3Var12;
                                nu3 nu3Var7 = null;
                                while (kq3VarM6 != null) {
                                    if (kq3VarM6 instanceof zk2) {
                                        obj = kq3VarM6;
                                        break loop14;
                                    }
                                    if ((kq3VarM6.m & i) != 0 && (kq3VarM6 instanceof ic1)) {
                                        int i12 = 0;
                                        nu3 nu3Var8 = nu3Var7;
                                        kq3 kq3Var13 = kq3VarM6;
                                        for (kq3 kq3Var14 = ((ic1) kq3VarM6).z; kq3Var14 != null; kq3Var14 = kq3Var14.p) {
                                            if ((kq3Var14.m & i) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    kq3Var13 = kq3Var14;
                                                } else {
                                                    if (nu3Var8 == null) {
                                                        nu3Var8 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3Var13 != null) {
                                                        nu3Var8.b(kq3Var13);
                                                        kq3Var13 = null;
                                                    }
                                                    nu3Var8.b(kq3Var14);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                            kq3VarM6 = kq3Var13;
                                            nu3Var7 = nu3Var8;
                                        } else {
                                            nu3Var7 = nu3Var8;
                                        }
                                    }
                                    kq3VarM6 = t60.M(nu3Var7);
                                }
                            }
                            kq3Var12 = kq3Var12.o;
                        }
                    }
                    i63VarQ5 = i63VarQ5.u();
                    kq3Var12 = (i63VarQ5 == null || (jz3Var4 = i63VarQ5.P) == null) ? null : jz3Var4.e;
                }
                zk2Var2 = (zk2) obj;
            } else {
                zk2Var2 = null;
            }
            if (zk2Var2 != null) {
                kq3 kq3Var15 = (kq3) zk2Var2;
                if (!kq3Var15.k.x) {
                    rl2.b(str);
                }
                kq3 kq3Var16 = kq3Var15.k.o;
                i63 i63VarQ6 = t60.Q(zk2Var2);
                ArrayList arrayList6 = null;
                while (i63VarQ6 != null) {
                    if ((i63VarQ6.P.f.n & i) != 0) {
                        while (kq3Var16 != null) {
                            if ((kq3Var16.m & i) != 0) {
                                kq3 kq3VarM7 = kq3Var16;
                                nu3 nu3Var9 = null;
                                while (kq3VarM7 != null) {
                                    if (kq3VarM7 instanceof zk2) {
                                        if (arrayList6 == null) {
                                            arrayList6 = new ArrayList();
                                        }
                                        arrayList6.add(kq3VarM7);
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z5 && (kq3VarM7.m & i) != 0 && (kq3VarM7 instanceof ic1)) {
                                        int i13 = 0;
                                        for (kq3 kq3Var17 = ((ic1) kq3VarM7).z; kq3Var17 != null; kq3Var17 = kq3Var17.p) {
                                            if ((kq3Var17.m & i) != 0) {
                                                i13++;
                                                if (i13 == 1) {
                                                    kq3VarM7 = kq3Var17;
                                                } else {
                                                    if (nu3Var9 == null) {
                                                        nu3Var9 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM7 != null) {
                                                        nu3Var9.b(kq3VarM7);
                                                        kq3VarM7 = null;
                                                    }
                                                    nu3Var9.b(kq3Var17);
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                        }
                                    }
                                    kq3VarM7 = t60.M(nu3Var9);
                                }
                            }
                            kq3Var16 = kq3Var16.o;
                        }
                    }
                    i63VarQ6 = i63VarQ6.u();
                    kq3Var16 = (i63VarQ6 == null || (jz3Var3 = i63VarQ6.P) == null) ? null : jz3Var3.e;
                }
                uo4 uo4Var = uo4.k;
                if (arrayList6 != null && (size2 = arrayList6.size() - 1) >= 0) {
                    while (true) {
                        int i14 = size2 - 1;
                        ((zk2) arrayList6.get(size2)).t0(yfVar, uo4Var);
                        if (i14 < 0) {
                            break;
                        }
                        size2 = i14;
                    }
                }
                zk2Var2.t0(yfVar, uo4Var);
                uo4 uo4Var2 = uo4.l;
                zk2Var2.t0(yfVar, uo4Var2);
                if (arrayList6 != null) {
                    int size6 = arrayList6.size();
                    for (int i15 = 0; i15 < size6; i15++) {
                        ((zk2) arrayList6.get(i15)).t0(yfVar, uo4Var2);
                    }
                }
                uo4 uo4Var3 = uo4.m;
                if (arrayList6 != null && (size = arrayList6.size() - 1) >= 0) {
                    while (true) {
                        int i16 = size - 1;
                        ((zk2) arrayList6.get(size)).t0(yfVar, uo4Var3);
                        if (i16 < 0) {
                            break;
                        }
                        size = i16;
                    }
                }
                zk2Var2.t0(yfVar, uo4Var3);
            }
            ArrayList arrayList7 = (ArrayList) yfVar.c();
            int size7 = arrayList7.size();
            int i17 = 0;
            while (true) {
                if (i17 < size7) {
                    if (((rk2) arrayList7.get(i17)).e()) {
                        z4 = true;
                        break;
                    }
                    i17++;
                }
            }
            bl2Var.getClass();
            MotionEvent motionEventA = z68.a(yfVar);
            action = motionEventA.getAction();
            if (action != 0) {
                z6 = true;
                if ((action != 1 || action == 2) && z4) {
                    bl2Var.b = 0;
                    bl2Var.c = true;
                }
            } else {
                z6 = true;
                bl2Var.b = yfVar.f();
                bl2Var.c = false;
            }
            bl2Var.d.onTouchEvent(motionEventA);
            return z6;
        }
        System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
        z4 = false;
        bl2Var.getClass();
        MotionEvent motionEventA2 = z68.a(yfVar);
        action = motionEventA2.getAction();
        if (action != 0) {
            z6 = true;
            if (action != 1) {
                bl2Var.b = 0;
                bl2Var.c = true;
            } else {
                bl2Var.b = 0;
                bl2Var.c = true;
            }
        } else {
            z6 = true;
            bl2Var.b = yfVar.f();
            bl2Var.c = false;
        }
        bl2Var.d.onTouchEvent(motionEventA2);
        return z6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x015f, code lost:
    
        if (o(r25) == false) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.sd.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((k32) getFocusOwner()).d(keyEvent, new f8(this, keyEvent, (byte) 1));
        }
        hc3 hc3Var = getComposeViewContext().t;
        iv6.a.setValue(new ip4(keyEvent.getMetaState()));
        return ((k32) getFocusOwner()).d(keyEvent, new t6((byte) 27)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        jz3 jz3Var;
        if (isFocused()) {
            k32 k32Var = (k32) getFocusOwner();
            if (k32Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                w32 w32VarB = oj8.b(k32Var.c);
                if (w32VarB != null) {
                    if (!w32VarB.k.x) {
                        rl2.b("visitAncestors called on an unattached node");
                    }
                    kq3 kq3Var = w32VarB.k;
                    i63 i63VarQ = t60.Q(w32VarB);
                    while (i63VarQ != null) {
                        if ((i63VarQ.P.f.n & 131072) != 0) {
                            while (kq3Var != null) {
                                if ((kq3Var.m & 131072) != 0) {
                                    kq3 kq3VarM = kq3Var;
                                    nu3 nu3Var = null;
                                    while (kq3VarM != null) {
                                        if ((kq3VarM.m & 131072) != 0 && (kq3VarM instanceof ic1)) {
                                            int i = 0;
                                            for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                                if ((kq3Var2.m & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        kq3VarM = kq3Var2;
                                                    } else {
                                                        if (nu3Var == null) {
                                                            nu3Var = new nu3(0, new kq3[16]);
                                                        }
                                                        if (kq3VarM != null) {
                                                            nu3Var.b(kq3VarM);
                                                            kq3VarM = null;
                                                        }
                                                        nu3Var.b(kq3Var2);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        kq3VarM = t60.M(nu3Var);
                                    }
                                }
                                kq3Var = kq3Var.o;
                            }
                        }
                        i63VarQ = i63VarQ.u();
                        kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        this.O0 = true;
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            this.O0 = false;
            z(viewStructure);
        } catch (Throwable th) {
            this.O0 = false;
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) throws Throwable {
        Object objA;
        w32 w32VarF;
        if (this.H0) {
            gd gdVar = this.G0;
            removeCallbacks(gdVar);
            MotionEvent motionEvent2 = this.x0;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.H0 = false;
            } else {
                gdVar.run();
            }
        }
        if (!m(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || o(motionEvent))) {
            int iH = h(motionEvent);
            if ((iH & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (objA = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    objA = oz.a(1);
                }
                if (objA.equals(oz.a(1)) && (w32VarF = ((k32) getFocusOwner()).f()) != null) {
                    qz3 qz3VarP = t60.P(w32VarF);
                    if (!fo2.n(qz3VarP).g(qz3VarP, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        ((k32) getFocusOwner()).b(8, false, true);
                    }
                }
            }
            if ((iH & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        c15 c15VarA;
        if (view == null || this.d0.a) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || !he.t(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            w32 w32VarB = oj8.b(((k32) getFocusOwner()).c);
            c15VarA = w32VarB != null ? oj8.c(w32VarB) : null;
            if (c15VarA == null) {
                c15VarA = e32.a(view, this);
            }
        } else {
            c15VarA = e32.a(view, this);
        }
        x22 x22VarD = e32.d(i);
        int iD = x22VarD != null ? x22VarD.d() : 6;
        m15 m15Var = new m15();
        if (((k32) getFocusOwner()).e(iD, c15VarA, new cd(m15Var, (byte) 0)) == null) {
            return view;
        }
        if (m15Var.k == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || jj8.a(iD) || c98.j(oj8.c((w32) m15Var.k), e32.a(viewFindNextFocus, this), c15VarA, iD)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final void g(i63 i63Var, boolean z) {
        this.d0.i(i63Var, z);
    }

    public z2 getAccessibilityManager() {
        return getComposeViewContext().k;
    }

    public final jk getAndroidViewsHandler$ui() {
        if (this.a0 == null) {
            jk jkVar = new jk(getContext());
            this.a0 = jkVar;
            addView(jkVar, -1);
            requestLayout();
        }
        jk jkVar2 = this.a0;
        jkVar2.getClass();
        return jkVar2;
    }

    public m00 getAutofillTree() {
        return this.J;
    }

    public fr0 getClipboard() {
        return getComposeViewContext().n;
    }

    public gr0 getClipboardManager() {
        return getComposeViewContext().m;
    }

    public final bx0 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.N0;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.Q.getValue();
    }

    public final ne getContentCaptureManager$ui() {
        return this.H;
    }

    public u21 getCoroutineContext() {
        return this.x;
    }

    public wc1 getDensity() {
        return (wc1) this.u.getValue();
    }

    public c15 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            w32 w32VarB = oj8.b(((k32) getFocusOwner()).c);
            if (w32VarB != null) {
                return oj8.c(w32VarB);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return e32.a(viewFindFocus, this);
        }
        return null;
    }

    public h32 getFocusOwner() {
        return this.w;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        c15 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (qp2.o(((k32) getFocusOwner()).e(6, null, new w1((byte) 10)), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public g42 getFontFamilyResolver() {
        return (g42) this.s0.getValue();
    }

    public d42 getFontLoader() {
        return getComposeViewContext().o;
    }

    public final td3 getFrameEndScheduler$ui() {
        return this.o;
    }

    public rc2 getGraphicsContext() {
        return this.I;
    }

    public wd2 getHapticFeedBack() {
        return getComposeViewContext().q;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((kr) this.d0.d).D() || !this.s.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public km2 getInputModeManager() {
        km2 km2Var = this.u0;
        if (km2Var == null) {
            km2Var = new km2(isInTouchMode() ? 1 : 2);
            this.u0 = km2Var;
        }
        return km2Var;
    }

    public final tm2 getInsetsListener() {
        return this.B;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.k0;
    }

    @Override // android.view.View, android.view.ViewParent
    public p53 getLayoutDirection() {
        return (p53) this.t0.getValue();
    }

    public qh3 getLocaleList() {
        return (qh3) this.R.getValue();
    }

    public long getMeasureIteration() {
        if (this.d0.a) {
            return 1L;
        }
        rl2.a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public nq3 getModifierLocalManager() {
        return this.v0;
    }

    public sd getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public tm4 getPlacementScope() {
        tc3 tc3Var = vm4.a;
        return new hj3(this, (byte) 1);
    }

    public final o82 getPlayNavigationSoundEffect$ui() {
        return this.I0;
    }

    public zo4 getPointerIconService() {
        return this.R0;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui */
    public final qk2 m7getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.n;
    }

    public e15 getRectManager() {
        return this.E;
    }

    public f65 getRetainedValuesStore() {
        return this.r;
    }

    public i63 getRoot() {
        return this.C;
    }

    public final hj1 getSavedStateRegistry() {
        hj1 hj1Var = this.q;
        if (hj1Var != null) {
            return hj1Var;
        }
        bx0 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        jc5 jc5Var = composeViewContext.e;
        jc5Var.getClass();
        Object parent = getParent();
        parent.getClass();
        View view = (View) parent;
        Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
        LinkedHashMap linkedHashMap = null;
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view.getId());
        }
        String strK = ps4.k("SaveableStateRegistry:", strValueOf);
        gm2 gm2VarJ = jc5Var.j();
        Bundle bundleJ = gm2VarJ.j(strK);
        if (bundleJ != null) {
            linkedHashMap = new LinkedHashMap();
            for (String str : bundleJ.keySet()) {
                ArrayList parcelableArrayList = bundleJ.getParcelableArrayList(str);
                parcelableArrayList.getClass();
                linkedHashMap.put(str, parcelableArrayList);
            }
        }
        t4 t4Var = new t4((byte) 20);
        zn1 zn1Var = wb5.a;
        vb5 vb5Var = new vb5(linkedHashMap, t4Var);
        boolean z = false;
        if (gm2VarJ.E(strK) == null) {
            try {
                gm2VarJ.K(strK, new su0(vb5Var, (byte) 1));
                z = true;
            } catch (IllegalArgumentException unused) {
            }
        }
        hj1 hj1Var2 = new hj1(vb5Var, new ij1(z, gm2VarJ, strK));
        this.q = hj1Var2;
        return hj1Var2;
    }

    public final boolean getScrollCaptureInProgress() {
        d45 d45Var;
        if (Build.VERSION.SDK_INT >= 31 && (d45Var = this.P0) != null && ((Boolean) ((hi4) d45Var.l).getValue()).booleanValue()) {
            return true;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof sd) {
                return ((sd) parent).getScrollCaptureInProgress();
            }
        }
        return false;
    }

    public qm5 getSemanticsOwner() {
        return this.F;
    }

    public k63 getSharedDrawScope() {
        return getComposeViewContext().s;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? jo.a.a(this) : this.W;
    }

    public s84 getSnapshotObserver() {
        return this.V;
    }

    public iw5 getSoftwareKeyboardController() {
        mc1 mc1Var = this.r0;
        if (mc1Var != null) {
            return mc1Var;
        }
        mc1 mc1Var2 = new mc1(getTextInputService());
        this.r0 = mc1Var2;
        return mc1Var2;
    }

    public hb6 getTextInputService() {
        hb6 hb6Var = this.p0;
        if (hb6Var != null) {
            return hb6Var;
        }
        hb6 hb6Var2 = new hb6(getLegacyTextInputServiceAndroid());
        this.p0 = hb6Var2;
        return hb6Var2;
    }

    public lc6 getTextToolbar() {
        mj mjVar = this.w0;
        if (mjVar != null) {
            return mjVar;
        }
        mj mjVar2 = new mj();
        new hq3(new ai(mjVar2, (byte) 1));
        this.w0 = mjVar2;
        return mjVar2;
    }

    public final q95 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public as6 getViewConfiguration() {
        return getComposeViewContext().r;
    }

    public hv6 getWindowInfo() {
        return getComposeViewContext().t;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0149  */
    /* JADX WARN: Code duplicated, block: B:108:0x0153  */
    /* JADX WARN: Code duplicated, block: B:109:0x0155  */
    /* JADX WARN: Code duplicated, block: B:111:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x015c A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x016e A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0171 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0180 A[Catch: all -> 0x0076, TRY_ENTER, TryCatch #0 {all -> 0x0076, blocks: (B:14:0x0034, B:16:0x003e, B:22:0x004e, B:38:0x007d, B:40:0x0081, B:41:0x0093, B:50:0x00a6, B:52:0x00ac, B:120:0x0180, B:121:0x018c, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:144:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0197  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a4 A[Catch: all -> 0x01bf, TryCatch #3 {all -> 0x01bf, blocks: (B:122:0x0190, B:126:0x019c, B:128:0x01a4, B:130:0x01ae, B:129:0x01a7), top: B:149:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a7 A[Catch: all -> 0x01bf, TryCatch #3 {all -> 0x01bf, blocks: (B:122:0x0190, B:126:0x019c, B:128:0x01a4, B:130:0x01ae, B:129:0x01a7), top: B:149:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0113 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x011f A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0124  */
    /* JADX WARN: Code duplicated, block: B:95:0x0129 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0139  */
    public final int h(MotionEvent motionEvent) throws Throwable {
        int actionMasked;
        MotionEvent motionEvent2;
        boolean z;
        sd sdVar;
        boolean z2;
        boolean z3;
        MotionEvent motionEvent3;
        int iG;
        df2 df2Var;
        sd sdVar2;
        MotionEvent motionEvent4;
        int pointerId;
        int action;
        mr3 mr3Var;
        MotionEvent motionEvent5;
        float x;
        float x2;
        boolean z4;
        MotionEvent motionEvent6;
        long eventTime;
        boolean z5;
        df2 df2Var2;
        sd sdVar3 = this;
        sdVar3.removeCallbacks(sdVar3.F0);
        try {
            B(motionEvent);
            sdVar3.l0 = true;
            sdVar3.r(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent7 = sdVar3.x0;
                boolean z6 = motionEvent7 != null && motionEvent7.getToolType(0) == 3;
                wo0 wo0Var = sdVar3.P;
                if (motionEvent7 == null) {
                    motionEvent2 = motionEvent7;
                    if (motionEvent.getToolType(0) == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z6) {
                        sdVar = this;
                    } else {
                        sdVar = this;
                    }
                    if (motionEvent.getButtonState() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (actionMasked2 == 8) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    motionEvent3 = sdVar.x0;
                    if (motionEvent3 != null) {
                        motionEvent4 = sdVar.x0;
                        if (motionEvent4 != null) {
                            pointerId = motionEvent4.getPointerId(0);
                        } else {
                            pointerId = -1;
                        }
                        action = motionEvent.getAction();
                        mr3Var = sdVar.O;
                        if (action == 9) {
                            if (motionEvent.getAction() == 0) {
                                motionEvent5 = sdVar.x0;
                                if (motionEvent5 != null) {
                                    x = motionEvent5.getX();
                                } else {
                                    x = Float.NaN;
                                }
                                MotionEvent motionEvent8 = sdVar.x0;
                                if (motionEvent8 != null) {
                                }
                                x2 = motionEvent.getX();
                                float y = motionEvent.getY();
                                if (x == x2) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                motionEvent6 = sdVar.x0;
                                if (motionEvent6 != null) {
                                    eventTime = motionEvent6.getEventTime();
                                } else {
                                    eventTime = -1;
                                }
                                if (eventTime != motionEvent.getEventTime()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (pointerId >= 0) {
                                        mr3Var.c.delete(pointerId);
                                        mr3Var.b.delete(pointerId);
                                    }
                                    df2Var2 = (df2) wo0Var.c;
                                    if (df2Var2.d) {
                                        df2Var2.d = true;
                                    } else {
                                        df2Var2.g.a.g();
                                    }
                                } else {
                                    if (pointerId >= 0) {
                                        mr3Var.c.delete(pointerId);
                                        mr3Var.b.delete(pointerId);
                                    }
                                    df2Var2 = (df2) wo0Var.c;
                                    if (df2Var2.d) {
                                        df2Var2.d = true;
                                    } else {
                                        df2Var2.g.a.g();
                                    }
                                }
                            }
                        } else if (motionEvent.getAction() == 0) {
                            motionEvent5 = sdVar.x0;
                            if (motionEvent5 != null) {
                                x = motionEvent5.getX();
                            } else {
                                x = Float.NaN;
                            }
                            MotionEvent motionEvent9 = sdVar.x0;
                            if (motionEvent9 != null) {
                            }
                            x2 = motionEvent.getX();
                            float y2 = motionEvent.getY();
                            if (x == x2) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            motionEvent6 = sdVar.x0;
                            if (motionEvent6 != null) {
                                eventTime = motionEvent6.getEventTime();
                            } else {
                                eventTime = -1;
                            }
                            if (eventTime != motionEvent.getEventTime()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z4) {
                                if (pointerId >= 0) {
                                    mr3Var.c.delete(pointerId);
                                    mr3Var.b.delete(pointerId);
                                }
                                df2Var2 = (df2) wo0Var.c;
                                if (df2Var2.d) {
                                    df2Var2.d = true;
                                } else {
                                    df2Var2.g.a.g();
                                }
                            } else {
                                if (pointerId >= 0) {
                                    mr3Var.c.delete(pointerId);
                                    mr3Var.b.delete(pointerId);
                                }
                                df2Var2 = (df2) wo0Var.c;
                                if (df2Var2.d) {
                                    df2Var2.d = true;
                                } else {
                                    df2Var2.g.a.g();
                                }
                            }
                        }
                    }
                    sdVar.x0 = MotionEvent.obtainNoHistory(motionEvent);
                    if (z3) {
                        sdVar.H(motionEvent, 10, motionEvent.getEventTime(), true);
                    }
                    iG = G(motionEvent);
                    Trace.endSection();
                    if ((iG & 4) != 0) {
                        sdVar2 = this;
                    } else {
                        df2Var = (df2) wo0Var.c;
                        if (df2Var.d) {
                            df2Var.d = true;
                        } else {
                            df2Var.g.a.g();
                        }
                        sdVar2 = this;
                        sdVar2.H(motionEvent, 9, motionEvent.getEventTime(), true);
                    }
                    sdVar2.l0 = false;
                    return iG;
                }
                try {
                    if (!((motionEvent7.getSource() == motionEvent.getSource() && motionEvent7.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                        motionEvent2 = motionEvent7;
                    } else if (motionEvent7.getButtonState() != 0 || (actionMasked = motionEvent7.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        motionEvent2 = motionEvent7;
                        if (!wo0Var.a) {
                            ((aj3) ((d45) wo0Var.d).l).a();
                            ((df2) wo0Var.c).c();
                        }
                    } else if (motionEvent7.getActionMasked() == 10 || !z6) {
                        motionEvent2 = motionEvent7;
                    } else {
                        sdVar3.H(motionEvent7, 10, motionEvent7.getEventTime(), true);
                        motionEvent2 = motionEvent7;
                    }
                    if (motionEvent.getToolType(0) == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z6 || !z || actionMasked2 == 3 || actionMasked2 == 9 || !n(motionEvent)) {
                        sdVar = this;
                    } else {
                        sdVar = this;
                        sdVar.H(motionEvent, 9, motionEvent.getEventTime(), true);
                    }
                    if (motionEvent.getButtonState() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (actionMasked2 == 8 || z2 || motionEvent2 == null || motionEvent2.isFromSource(4098)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    motionEvent3 = sdVar.x0;
                    if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                        motionEvent4 = sdVar.x0;
                        if (motionEvent4 != null) {
                            pointerId = motionEvent4.getPointerId(0);
                        } else {
                            pointerId = -1;
                        }
                        action = motionEvent.getAction();
                        mr3Var = sdVar.O;
                        if (action == 9 || motionEvent.getHistorySize() != 0) {
                            if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                                motionEvent5 = sdVar.x0;
                                if (motionEvent5 != null) {
                                    x = motionEvent5.getX();
                                } else {
                                    x = Float.NaN;
                                }
                                MotionEvent motionEvent10 = sdVar.x0;
                                float y3 = motionEvent10 != null ? motionEvent10.getY() : Float.NaN;
                                x2 = motionEvent.getX();
                                float y4 = motionEvent.getY();
                                if (x == x2 || y3 != y4) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                motionEvent6 = sdVar.x0;
                                if (motionEvent6 != null) {
                                    eventTime = motionEvent6.getEventTime();
                                } else {
                                    eventTime = -1;
                                }
                                if (eventTime != motionEvent.getEventTime()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4 || z5) {
                                    if (pointerId >= 0) {
                                        mr3Var.c.delete(pointerId);
                                        mr3Var.b.delete(pointerId);
                                    }
                                    df2Var2 = (df2) wo0Var.c;
                                    if (df2Var2.d) {
                                        df2Var2.d = true;
                                    } else {
                                        df2Var2.g.a.g();
                                    }
                                }
                            }
                        } else if (pointerId >= 0) {
                            mr3Var.c.delete(pointerId);
                            mr3Var.b.delete(pointerId);
                        }
                    }
                    sdVar.x0 = MotionEvent.obtainNoHistory(motionEvent);
                    if (z3) {
                        sdVar.H(motionEvent, 10, motionEvent.getEventTime(), true);
                    }
                    iG = G(motionEvent);
                    try {
                        Trace.endSection();
                        if ((iG & 4) != 0 && z3) {
                            df2Var = (df2) wo0Var.c;
                            if (df2Var.d) {
                                df2Var.d = true;
                            } else {
                                df2Var.g.a.g();
                            }
                            sdVar2 = this;
                            sdVar2.H(motionEvent, 9, motionEvent.getEventTime(), true);
                        } else {
                            sdVar2 = this;
                        }
                        sdVar2.l0 = false;
                        return iG;
                    } catch (Throwable th) {
                        th = th;
                        sdVar3 = this;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        sdVar3.l0 = false;
        throw th;
    }

    public final void k(i63 i63Var) {
        this.d0.x(i63Var, false);
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            k((i63) objArr[i2]);
        }
    }

    public final boolean n(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean o(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.x0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        f65 f65Var;
        Object obj;
        super.onAttachedToWindow();
        if (!getRoot().I()) {
            getRoot().b(this);
        }
        byte b = 1;
        setAttached(true);
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(b91.A());
        }
        this.B.onViewAttachedToWindow(this);
        if (!this.N0) {
            getComposeViewContext().e();
        }
        int i = 0;
        this.N0 = false;
        k(getRoot());
        j(getRoot());
        getSnapshotObserver().a.e();
        sd outOfFrameExecutor = getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            lw.r("Expected the view to be attached to window.");
            return;
        }
        outOfFrameExecutor.D(new bd(this, b));
        getComposeViewContext().d();
        bx0 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        ns6 ns6Var = composeViewContext.f;
        td3 td3Var = this.o;
        if (ns6Var == null || td3Var == null) {
            f65Var = null;
        } else {
            ms6 ms6VarF = ns6Var.f();
            ls6 ls6Var = new ls6();
            m31 m31Var = m31.b;
            ms6VarF.getClass();
            m31Var.getClass();
            u51 u51Var = new u51(ms6VarF, ls6Var, m31Var);
            gy2 gy2VarB = f35.a.b(vd3.class);
            String strQ = gy2VarB.q();
            if (strQ == null) {
                lw.n("Local and anonymous classes can not be ViewModels");
                return;
            }
            vd3 vd3Var = (vd3) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            et3 et3Var = vd3Var.b;
            Object objB = et3Var.b(id);
            if (objB == null) {
                objB = new tt3(1);
                et3Var.h(id, objB);
            }
            tt3 tt3Var = (tt3) objB;
            Object[] objArr = tt3Var.a;
            int i2 = tt3Var.b;
            while (true) {
                if (i >= i2) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                if (!((ud3) obj).c) {
                    break;
                } else {
                    i++;
                }
            }
            ud3 ud3Var = (ud3) obj;
            if (ud3Var == null) {
                ud3Var = new ud3();
                tt3Var.a(ud3Var);
            }
            ud3Var.c = true;
            this.p = ud3Var;
            f65Var = ud3Var.b;
        }
        if (f65Var == null) {
            f65Var = es3.n;
        }
        this.r = f65Var;
        k82 k82Var = this.n0;
        if (k82Var != null) {
            k82Var.A(getComposeViewContext());
            this.n0 = null;
        }
        rd3 rd3VarM = getComposeViewContext().d().m();
        rd3VarM.a(this);
        rd3VarM.a(this.H);
        getInputModeManager().a.setValue(new im2(isInTouchMode() ? (byte) 1 : (byte) 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ee.a.b(this);
        }
        qc autofillManager = getAutofillManager();
        if (autofillManager != null) {
            ((k32) getFocusOwner()).g.a(autofillManager);
            getSemanticsOwner().d.a(autofillManager);
        }
        ((k32) getFocusOwner()).g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        co5 co5Var = (co5) this.q0.get();
        lh lhVar = (lh) (co5Var != null ? co5Var.b : null);
        if (lhVar == null) {
            return getLegacyTextInputServiceAndroid().d;
        }
        co5 co5Var2 = (co5) lhVar.n.get();
        hm2 hm2Var = (hm2) (co5Var2 != null ? co5Var2.b : null);
        return hm2Var != null && hm2Var.b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        J(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:109:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0151  */
    /* JADX WARN: Code duplicated, block: B:111:0x0156  */
    /* JADX WARN: Code duplicated, block: B:113:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x0161  */
    /* JADX WARN: Code duplicated, block: B:120:0x0190  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        co5 co5Var = (co5) this.q0.get();
        lh lhVar = (lh) (co5Var != null ? co5Var.b : null);
        if (lhVar != null) {
            co5 co5Var2 = (co5) lhVar.n.get();
            hm2 hm2Var = (hm2) (co5Var2 != null ? co5Var2.b : null);
            if (hm2Var != null) {
                return hm2Var.a(editorInfo);
            }
            return null;
        }
        jb6 legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
        if (!legacyTextInputServiceAndroid.d) {
            return null;
        }
        rj2 rj2Var = legacyTextInputServiceAndroid.h;
        bb6 bb6Var = legacyTextInputServiceAndroid.g;
        int i3 = rj2Var.e;
        boolean z = rj2Var.a;
        int i4 = 4;
        int i5 = 3;
        if (i3 == 1) {
            i = z ? 6 : 0;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                lw.r("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        int i6 = rj2Var.d;
        if (i6 != 1) {
            if (i6 == 2) {
                editorInfo.inputType = 1;
                i |= Integer.MIN_VALUE;
                editorInfo.imeOptions = i;
            } else if (i6 == 3) {
                editorInfo.inputType = 2;
                i4 = 2;
            } else {
                if (i6 == 4) {
                    editorInfo.inputType = 3;
                } else {
                    i5 = 17;
                    if (i6 == 5) {
                        editorInfo.inputType = 17;
                    } else if (i6 == 6) {
                        i4 = 33;
                        editorInfo.inputType = 33;
                    } else if (i6 == 7) {
                        i4 = 129;
                        editorInfo.inputType = 129;
                    } else if (i6 == 8) {
                        editorInfo.inputType = 18;
                        i4 = 18;
                    } else if (i6 == 9) {
                        i4 = 8194;
                        editorInfo.inputType = 8194;
                    } else if (i6 == 10) {
                        i4 = 145;
                        editorInfo.inputType = 145;
                    } else if (i6 == 11) {
                        i4 = 113;
                        editorInfo.inputType = 113;
                    } else if (i6 == 12) {
                        i4 = 97;
                        editorInfo.inputType = 97;
                    } else if (i6 == 13) {
                        i4 = 49;
                        editorInfo.inputType = 49;
                    } else if (i6 == 14) {
                        i4 = 65;
                        editorInfo.inputType = 65;
                    } else if (i6 == 15) {
                        i4 = 81;
                        editorInfo.inputType = 81;
                    } else if (i6 == 16) {
                        i4 = 177;
                        editorInfo.inputType = 177;
                    } else if (i6 == 17) {
                        i4 = 193;
                        editorInfo.inputType = 193;
                    } else if (i6 == 18) {
                        editorInfo.inputType = 4;
                    } else {
                        i4 = 20;
                        if (i6 == 19) {
                            editorInfo.inputType = 20;
                        } else if (i6 == 20) {
                            i4 = 36;
                            editorInfo.inputType = 36;
                        } else if (i6 == 21) {
                            i4 = 4098;
                            editorInfo.inputType = 4098;
                        } else if (i6 == 22) {
                            i4 = 12290;
                            editorInfo.inputType = 12290;
                        } else if (i6 == 23) {
                            i4 = 8210;
                            editorInfo.inputType = 8210;
                        } else if (i6 == 24) {
                            i4 = 4114;
                            editorInfo.inputType = 4114;
                        } else {
                            if (i6 != 25) {
                                lw.r("Invalid Keyboard Type");
                                return null;
                            }
                            i4 = 12306;
                            editorInfo.inputType = 12306;
                        }
                    }
                }
                i4 = i5;
            }
            if (!z && (i4 & 15) == 1) {
                i4 |= 131072;
                editorInfo.inputType = i4;
                if (i3 == 1) {
                    editorInfo.imeOptions = 1073741824 | i;
                }
            }
            if ((i4 & 15) == 1) {
                i2 = rj2Var.b;
                if (i2 == 1) {
                    i4 |= 4096;
                    editorInfo.inputType = i4;
                } else if (i2 == 2) {
                    i4 |= 8192;
                    editorInfo.inputType = i4;
                } else if (i2 == 3) {
                    i4 |= 16384;
                    editorInfo.inputType = i4;
                }
                if (rj2Var.c) {
                    editorInfo.inputType = 32768 | i4;
                }
            }
            long j = bb6Var.b;
            int i7 = zb6.c;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            ug8.a(editorInfo, bb6Var.a.l);
            editorInfo.imeOptions |= 33554432;
            if (fp1.d()) {
                fp1.a().i(editorInfo);
            }
            z05 z05Var = new z05(legacyTextInputServiceAndroid.g, new ln3(legacyTextInputServiceAndroid, (byte) 14), legacyTextInputServiceAndroid.h.c);
            legacyTextInputServiceAndroid.i.add(new WeakReference(z05Var));
            return z05Var;
        }
        editorInfo.inputType = 1;
        i4 = 1;
        if (!z) {
            i4 |= 131072;
            editorInfo.inputType = i4;
            if (i3 == 1) {
                editorInfo.imeOptions = 1073741824 | i;
            }
        }
        if ((i4 & 15) == 1) {
            i2 = rj2Var.b;
            if (i2 == 1) {
                i4 |= 4096;
                editorInfo.inputType = i4;
            } else if (i2 == 2) {
                i4 |= 8192;
                editorInfo.inputType = i4;
            } else if (i2 == 3) {
                i4 |= 16384;
                editorInfo.inputType = i4;
            }
            if (rj2Var.c) {
                editorInfo.inputType = 32768 | i4;
            }
        }
        long j2 = bb6Var.b;
        int i8 = zb6.c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        ug8.a(editorInfo, bb6Var.a.l);
        editorInfo.imeOptions |= 33554432;
        if (fp1.d()) {
            fp1.a().i(editorInfo);
        }
        z05 z05Var2 = new z05(legacyTextInputServiceAndroid.g, new ln3(legacyTextInputServiceAndroid, (byte) 14), legacyTextInputServiceAndroid.h.c);
        legacyTextInputServiceAndroid.i.add(new WeakReference(z05Var2));
        return z05Var2;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ne neVar = this.H;
        neVar.getClass();
        le.e(neVar, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.B.onViewDetachedFromWindow(this);
        View view = this.v;
        if (l() && view != null) {
            removeView(view);
        }
        tt3 tt3Var = V0;
        synchronized (tt3Var) {
            tt3Var.k(this);
        }
        getComposeViewContext().b();
        ew5 ew5Var = getSnapshotObserver().a;
        c44 c44Var = ew5Var.h;
        if (c44Var != null) {
            c44Var.a();
        }
        ew5Var.a();
        rd3 rd3VarM = getComposeViewContext().d().m();
        rd3VarM.f(this.H);
        rd3VarM.f(this);
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        ud3 ud3Var = this.p;
        if (ud3Var != null) {
            ud3Var.c = false;
        }
        this.p = null;
        if (Build.VERSION.SDK_INT >= 31) {
            ee.a.a(this);
        }
        qc autofillManager = getAutofillManager();
        if (autofillManager != null) {
            getSemanticsOwner().d.k(autofillManager);
            ((k32) getFocusOwner()).g.k(autofillManager);
        }
        e15 rectManager = getRectManager();
        rectManager.g = rectManager.d.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        e15 rectManager2 = getRectManager();
        j0 j0Var = rectManager2.i;
        if (j0Var != null) {
            rectManager2.b.removeCallbacks(j0Var);
            rectManager2.i = null;
        }
        ((k32) getFocusOwner()).g.k(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        k32 k32Var = (k32) getFocusOwner();
        mj8.e(k32Var.c, true);
        if (k32Var.f() != null) {
            w32 w32VarF = k32Var.f();
            k32Var.i(null);
            if (w32VarF != null) {
                w32VarF.f1(s32.k, s32.m);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.k0 = 0L;
        K();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        J(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.k0 = 0L;
            this.d0.n(this.K0);
            this.b0 = null;
            K();
            if (this.a0 != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        xl3 xl3Var = this.d0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!getRoot().I()) {
                getRoot().b(this);
            }
            if (!isAttachedToWindow()) {
                k(getRoot());
            }
            long jE = e(i);
            long jE2 = e(i2);
            long jF = rl3.F((int) (jE >>> 32), (int) (jE & 4294967295L), (int) (jE2 >>> 32), (int) (4294967295L & jE2));
            tz0 tz0Var = this.b0;
            if (tz0Var == null) {
                this.b0 = new tz0(jF);
                this.c0 = false;
            } else if (!tz0.b(tz0Var.a, jF)) {
                this.c0 = true;
            }
            xl3Var.y(jF);
            xl3Var.p();
            setMeasuredDimension(getRoot().Q.p.k, getRoot().Q.p.l);
            if (this.a0 != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().Q.p.k, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().Q.p.l, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure == null || this.O0) {
            return;
        }
        z(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        yo4 yo4Var;
        int toolType = motionEvent.getToolType(i);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (yo4Var = ((od) getPointerIconService()).a) == null) ? super.onResolvePointerIcon(motionEvent, i) : fe.b(getContext(), yo4Var);
    }

    @Override // com.aibrowser.runtime.va1
    public final void onResume(od3 od3Var) {
        kl0 kl0VarS;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(b91.A());
        }
        ud3 ud3Var = this.p;
        if (ud3Var != null) {
            td3 td3Var = this.o;
            td3Var.getClass();
            pk3 pk3Var = (pk3) ud3Var.a.l;
            if (!pk3Var.k || pk3Var.m) {
                return;
            }
            try {
                kl0VarS = ((iy6) td3Var).k.s(new ai(ud3Var, (byte) 14));
            } catch (CancellationException unused) {
                if (!pk3Var.l) {
                    if (pk3Var.m) {
                        vr4.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    pk3Var.a();
                    pk3Var.m = true;
                }
                kl0VarS = null;
            }
            kl0 kl0Var = ud3Var.d;
            if (kl0Var != null) {
                kl0Var.cancel();
            }
            ud3Var.d = kl0VarS;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        p53 p53Var;
        if (this.m) {
            int[] iArr = e32.a;
            p53 p53Var2 = p53.k;
            if (i != 0) {
                p53Var = i != 1 ? null : p53.l;
            } else {
                p53Var = p53Var2;
            }
            if (p53Var != null) {
                p53Var2 = p53Var;
            }
            setLayoutDirection(p53Var2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        d45 d45Var;
        if (Build.VERSION.SDK_INT < 31 || (d45Var = this.P0) == null) {
            return;
        }
        qm5 semanticsOwner = getSemanticsOwner();
        u21 coroutineContext = getCoroutineContext();
        nu3 nu3Var = new nu3(0, new yd5[16]);
        vs7.a(semanticsOwner.a(), 0, new xd5(nu3Var));
        Arrays.sort(nu3Var.k, 0, nu3Var.m, new cu0(new k82[]{new uc5((byte) 3), new uc5((byte) 4)}, (byte) 0));
        int i = nu3Var.m;
        yd5 yd5Var = (yd5) (i == 0 ? null : nu3Var.k[i - 1]);
        if (yd5Var == null) {
            return;
        }
        sw0 sw0Var = new sw0(yd5Var.b(), yd5Var.c(), qp2.j(coroutineContext), d45Var, this);
        o53 o53VarA = yd5Var.a();
        c15 c15VarG = fo2.n(o53VarA).g(o53VarA, true);
        zn2 zn2VarC = yd5Var.c();
        long j = (((long) zn2VarC.a) << 32) | (((long) zn2VarC.b) & 4294967295L);
        ScrollCaptureTarget scrollCaptureTargetG = wd5.g(this, wm7.b(ao2.A(c15VarG)), new Point((int) (j >> 32), (int) (j & 4294967295L)), sw0Var);
        scrollCaptureTargetG.setScrollBounds(wm7.b(yd5Var.c()));
        consumer.accept(scrollCaptureTargetG);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        K();
    }

    @Override // com.aibrowser.runtime.va1
    public final void onStop(od3 od3Var) {
        ud3 ud3Var = this.p;
        if (ud3Var != null) {
            pk3 pk3Var = (pk3) ud3Var.a.l;
            if (pk3Var.k && !pk3Var.m) {
                kl0 kl0Var = ud3Var.d;
                if (kl0Var != null) {
                    kl0Var.cancel();
                }
                ud3Var.d = null;
                return;
            }
            if (pk3Var.l) {
                return;
            }
            if (!pk3Var.m) {
                vr4.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!pk3Var.n.i()) {
                vr4.a("Attempted to start retaining exited values with pending exited values");
            }
            pk3Var.m = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        getInputModeManager().a.setValue(new im2(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ne neVar = this.H;
        neVar.getClass();
        le.g(neVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zA;
        this.M0 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zA = b91.A())) {
            return;
        }
        setShowLayoutBounds(zA);
        j(getRoot());
    }

    public final void p(float[] fArr) {
        A();
        tl3.e(fArr, this.i0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.m0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.m0 & 4294967295L));
        float[] fArr2 = this.g0;
        tl3.d(fArr2);
        tl3.f(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        float fY = he.y(fArr2, 0, fArr, 0);
        float fY2 = he.y(fArr2, 0, fArr, 1);
        float fY3 = he.y(fArr2, 0, fArr, 2);
        float fY4 = he.y(fArr2, 0, fArr, 3);
        float fY5 = he.y(fArr2, 1, fArr, 0);
        float fY6 = he.y(fArr2, 1, fArr, 1);
        float fY7 = he.y(fArr2, 1, fArr, 2);
        float fY8 = he.y(fArr2, 1, fArr, 3);
        float fY9 = he.y(fArr2, 2, fArr, 0);
        float fY10 = he.y(fArr2, 2, fArr, 1);
        float fY11 = he.y(fArr2, 2, fArr, 2);
        float fY12 = he.y(fArr2, 2, fArr, 3);
        float fY13 = he.y(fArr2, 3, fArr, 0);
        float fY14 = he.y(fArr2, 3, fArr, 1);
        float fY15 = he.y(fArr2, 3, fArr, 2);
        float fY16 = he.y(fArr2, 3, fArr, 3);
        fArr[0] = fY;
        fArr[1] = fY2;
        fArr[2] = fY3;
        fArr[3] = fY4;
        fArr[4] = fY5;
        fArr[5] = fY6;
        fArr[6] = fY7;
        fArr[7] = fY8;
        fArr[8] = fY9;
        fArr[9] = fY10;
        fArr[10] = fY11;
        fArr[11] = fY12;
        fArr[12] = fY13;
        fArr[13] = fY14;
        fArr[14] = fY15;
        fArr[15] = fY16;
    }

    public final long q(long j) {
        A();
        long jB = tl3.b(j, this.i0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.m0 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.m0 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void r(boolean z) {
        xl3 xl3Var = this.d0;
        if (((kr) xl3Var.d).D() || ((nu3) ((gm2) xl3Var.e).k).m != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if (xl3Var.n(z ? this.K0 : this.L0)) {
                    requestLayout();
                }
                xl3Var.d(false);
                getRectManager().a();
                if (this.N) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.N = false;
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (!isFocused()) {
            x22 x22VarD = e32.d(i);
            int iD = x22VarD != null ? x22VarD.d() : 7;
            Boolean boolE = ((k32) getFocusOwner()).e(iD, rect != null ? new c15(rect.left, rect.top, rect.right, rect.bottom) : null, new fd(iD, (byte) 0));
            Boolean bool = Boolean.TRUE;
            if (!qp2.o(boolE, bool)) {
                if (!qp2.o(((k32) getFocusOwner()).e(iD, null, new fd(iD, (byte) 1)), bool)) {
                    if (hasFocus() && jj8.a(iD)) {
                        return ((k32) getFocusOwner()).h(iD);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void s(i63 i63Var, long j) {
        xl3 xl3Var = this.d0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            xl3Var.o(i63Var, j);
            if (!((kr) xl3Var.d).D()) {
                xl3Var.d(false);
                getRectManager().a();
                this.L0.a();
                if (this.N) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.N = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.G.r = j;
    }

    public final void setComposeViewContext(bx0 bx0Var) {
        if (getCoroutineContext() != bx0Var.c().j() && !((mu3) getRoot().n()).isEmpty()) {
            rl2.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            bx0 bx0Var2 = get_composeViewContext();
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            if (bx0Var != bx0Var2) {
                if (isAttachedToWindow()) {
                    bx0Var2.b();
                    bx0Var.e();
                }
                set_composeViewContext(bx0Var);
                setCoroutineContext(bx0Var.c().j());
            }
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.N0 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.Q.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(ne neVar) {
        this.H = neVar;
    }

    public void setCoroutineContext(u21 u21Var) {
        this.x = u21Var;
    }

    public final void setFrameEndScheduler$ui(td3 td3Var) {
        this.o = td3Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.k0 = j;
    }

    public final void setOnReadyForComposition(k82 k82Var) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.N0) {
            k82Var.A(getComposeViewContext());
        } else {
            this.n0 = k82Var;
        }
    }

    public final void setPlayNavigationSoundEffect$ui(o82 o82Var) {
        this.I0 = o82Var;
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui */
    public final void m8setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(qk2 qk2Var) {
        this.n = qk2Var;
    }

    public void setShowLayoutBounds(boolean z) {
        this.W = z;
    }

    public void setUncaughtExceptionHandler(q95 q95Var) {
        this.d0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean t(int i) {
        if (!x22.b(i, 7) && !x22.b(i, 8)) {
            Integer numC = e32.c(i);
            if (numC != null) {
                int iIntValue = numC.intValue();
                w32 w32VarF = ((k32) getFocusOwner()).f();
                if (w32VarF == null) {
                    lw.r("findNextViewInEmbeddedView called when owner does not have anything focused.");
                    return false;
                }
                Integer numC2 = e32.c(i);
                if (numC2 == null) {
                    rl2.c("Invalid focus direction");
                    lw.m();
                    return false;
                }
                int iIntValue2 = numC2.intValue();
                bs6 bs6Var = t60.Q(w32VarF).y;
                View interopView = bs6Var != null ? bs6Var.getInteropView() : null;
                View viewFindFocus = findFocus();
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
                if (viewFindNextFocus == null || interopView == null || !he.t(interopView, viewFindNextFocus)) {
                    viewFindNextFocus = null;
                }
                if (viewFindNextFocus != null) {
                    return e32.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
                }
            } else {
                rl2.c("Invalid focus direction");
                lw.m();
            }
        }
        return false;
    }

    public final void u() {
        tt3 tt3Var;
        Object[] objArr;
        if (this.U) {
            ew5 ew5Var = getSnapshotObserver().a;
            tc3 tc3Var = new tc3((byte) 19);
            synchronized (ew5Var.g) {
                try {
                    nu3 nu3Var = ew5Var.f;
                    int i = nu3Var.m;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = nu3Var.k;
                        if (i2 >= i) {
                            break;
                        }
                        dw5 dw5Var = (dw5) objArr[i2];
                        dw5Var.d(tc3Var);
                        if (!dw5Var.f.j()) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = nu3Var.k;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    nu3Var.m = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.U = false;
        }
        jk jkVar = this.a0;
        if (jkVar != null) {
            d(jkVar);
        }
        qc autofillManager = getAutofillManager();
        if (autofillManager != null) {
            ft3 ft3Var = autofillManager.r;
            if (ft3Var.d == 0 && autofillManager.s) {
                autofillManager.k.D().commit();
                autofillManager.s = false;
            }
            if (ft3Var.d != 0) {
                autofillManager.s = true;
            }
        }
        while (this.A0.j() && this.A0.g(0) != null) {
            int i5 = this.A0.b;
            int i6 = 0;
            while (true) {
                tt3Var = this.A0;
                if (i6 < i5) {
                    z72 z72Var = (z72) tt3Var.g(i6);
                    this.A0.o(i6, null);
                    if (z72Var != null) {
                        z72Var.a();
                    }
                    i6++;
                }
            }
            tt3Var.m(0, i5);
        }
    }

    public final void v(i63 i63Var) {
        zd zdVar = this.G;
        zdVar.H = true;
        if (zdVar.q()) {
            zdVar.r(i63Var);
        }
        ne neVar = this.H;
        neVar.p = true;
        if (neVar.e()) {
            neVar.q.l(nm6.a);
        }
    }

    public final void w(i63 i63Var, boolean z, boolean z2, boolean z3) {
        i63 i63VarU;
        i63 i63VarU2;
        xl3 xl3Var = this.d0;
        if (!z) {
            if (xl3Var.x(i63Var, z2) && z3) {
                E(i63Var);
                return;
            }
            return;
        }
        kr krVar = (kr) xl3Var.d;
        i63 i63Var2 = i63Var.r;
        m63 m63Var = i63Var.Q;
        if (i63Var2 == null) {
            rl2.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = m63Var.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    lw.q();
                    return;
                }
                if (!m63Var.e || z2) {
                    m63Var.e = true;
                    m63Var.p.E = true;
                    if (i63Var.a0) {
                        return;
                    }
                    if ((qp2.o(i63Var.K(), Boolean.TRUE) || xl3.k(i63Var)) && ((i63VarU = i63Var.u()) == null || !i63VarU.Q.e)) {
                        krVar.a(i63Var, cq2.k);
                    } else if ((i63Var.J() || xl3.l(i63Var)) && ((i63VarU2 = i63Var.u()) == null || !i63VarU2.q())) {
                        krVar.a(i63Var, cq2.m);
                    }
                    if (xl3Var.b || !z3) {
                        return;
                    }
                    E(i63Var);
                    return;
                }
                return;
            }
        }
        ((nu3) xl3Var.g).b(new wl3(i63Var, true, z2));
    }

    public final void x(i63 i63Var, boolean z, boolean z2) {
        m63 m63Var = i63Var.Q;
        cq2 cq2Var = cq2.n;
        xl3 xl3Var = this.d0;
        if (!z) {
            xl3Var.getClass();
            int iOrdinal = m63Var.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                lw.q();
                return;
            }
            i63 i63VarU = i63Var.u();
            boolean z3 = i63VarU == null || i63VarU.J();
            if (!z2) {
                if (i63Var.q()) {
                    return;
                }
                if (i63Var.p() && i63Var.J() == z3 && i63Var.J() == m63Var.p.D) {
                    return;
                }
            }
            zl3 zl3Var = m63Var.p;
            zl3Var.F = true;
            zl3Var.G = true;
            if (!i63Var.a0 && zl3Var.D && z3) {
                if ((i63VarU == null || !i63VarU.p()) && (i63VarU == null || !i63VarU.q())) {
                    ((kr) xl3Var.d).a(i63Var, cq2Var);
                }
                if (xl3Var.b) {
                    return;
                }
                E(null);
                return;
            }
            return;
        }
        kr krVar = (kr) xl3Var.d;
        int iOrdinal2 = m63Var.d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    lw.q();
                    return;
                }
            }
        }
        if ((m63Var.e || m63Var.f) && !z2) {
            return;
        }
        m63Var.f = true;
        m63Var.g = true;
        zl3 zl3Var2 = m63Var.p;
        zl3Var2.F = true;
        zl3Var2.G = true;
        if (i63Var.a0) {
            return;
        }
        i63 i63VarU2 = i63Var.u();
        if (qp2.o(i63Var.K(), Boolean.TRUE) && ((i63VarU2 == null || !i63VarU2.Q.e) && (i63VarU2 == null || !i63VarU2.Q.f))) {
            krVar.a(i63Var, cq2.l);
        } else if (i63Var.J() && ((i63VarU2 == null || !i63VarU2.p()) && (i63VarU2 == null || !i63VarU2.q()))) {
            krVar.a(i63Var, cq2Var);
        }
        if (xl3Var.b) {
            return;
        }
        E(null);
    }

    public final void y() {
        zd zdVar = this.G;
        zdVar.H = true;
        Handler handler = zdVar.n.getHandler();
        if (zdVar.q() && !zdVar.S && handler != null) {
            zdVar.S = true;
            handler.post(zdVar.U);
        }
        ne neVar = this.H;
        neVar.p = true;
        Handler handler2 = neVar.k.getHandler();
        if (!neVar.e() || neVar.v || handler2 == null) {
            return;
        }
        neVar.v = true;
        handler2.post(neVar.w);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    public final void z(ViewStructure viewStructure) {
        qc autofillManager = getAutofillManager();
        if (autofillManager != null) {
            i63 i63Var = autofillManager.l.a;
            AutofillId autofillId = autofillManager.q;
            String str = autofillManager.o;
            e15 e15Var = autofillManager.n;
            wl7.a(viewStructure, i63Var, autofillId, str, e15Var);
            Object[] objArr = v14.a;
            tt3 tt3Var = new tt3(2);
            tt3Var.a(i63Var);
            tt3Var.a(viewStructure);
            while (tt3Var.j()) {
                Object objL = tt3Var.l(tt3Var.b - 1);
                objL.getClass();
                ViewStructure viewStructure2 = (ViewStructure) objL;
                Object objL2 = tt3Var.l(tt3Var.b - 1);
                objL2.getClass();
                mu3 mu3Var = (mu3) ((i63) objL2).n();
                int i = mu3Var.k.m;
                for (int i2 = 0; i2 < i; i2++) {
                    i63 i63Var2 = (i63) mu3Var.get(i2);
                    if (!i63Var2.a0 && i63Var2.I() && i63Var2.J()) {
                        hm5 hm5VarW = i63Var2.w();
                        if (hm5VarW != null) {
                            du3 du3Var = hm5VarW.k;
                            if (du3Var.b(gm5.g) || du3Var.b(gm5.h) || du3Var.b(rm5.r) || du3Var.b(rm5.s) || (Build.VERSION.SDK_INT >= 34 && du3Var.b(qp2.f))) {
                                ViewStructure viewStructureM = c98.m(viewStructure2, c98.a(viewStructure2));
                                wl7.a(viewStructureM, i63Var2, autofillId, str, e15Var);
                                tt3Var.a(i63Var2);
                                tt3Var.a(viewStructureM);
                            } else {
                                tt3Var.a(i63Var2);
                                tt3Var.a(viewStructure2);
                            }
                        } else {
                            tt3Var.a(i63Var2);
                            tt3Var.a(viewStructure2);
                        }
                    }
                }
            }
        }
        pc autofill = getAutofill();
        if (autofill != null) {
            c68.c(autofill, viewStructure);
        }
    }

    public pc getAutofill() {
        return this.S;
    }

    public qc getAutofillManager() {
        return this.T;
    }

    public hf getDragAndDropManager() {
        return this.y;
    }

    /* JADX INFO: renamed from: getLayoutNodes */
    public et3 m13getLayoutNodes() {
        return this.D;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @dd1
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    public static /* synthetic */ void getPlayNavigationSoundEffect$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations */
    public static /* synthetic */ void m6getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    @dd1
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public r95 getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(q95 q95Var) {
    }
}
