package com.aibrowser.runtime;

import android.R;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import android.view.inputmethod.TextAttribute;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fz5 implements InputConnection {
    public final ij a;
    public final nu3 b = new nu3(0, new k82[16]);
    public final dm2 c;

    public fz5(ij ijVar, EditorInfo editorInfo) {
        this.a = ijVar;
        ez5 ez5Var = new ez5(this, false);
        qd5 qd5Var = new qd5(this);
        if (editorInfo != null) {
            this.c = new dm2(ez5Var, qd5Var);
        } else {
            zu3.f("editorInfo must be non-null");
            throw null;
        }
    }

    public final l76 a() {
        return this.a.c.d();
    }

    public final void b(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.a.a.a++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.b.g();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        return this.c.commitContent(inputContentInfo, i, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i, TextAttribute textAttribute) {
        Objects.toString(charSequence);
        Objects.toString(textAttribute);
        this.a.d(new qj2(charSequence.toString(), i, (Build.VERSION.SDK_INT < 37 || textAttribute == null) ? false : textAttribute.isTextSuggestionSelected()));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        ij ijVar = this.a;
        ijVar.d(new oj2(i, i2, ijVar, (byte) 1));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(final int i, final int i2) {
        this.a.d(new k82() { // from class: com.aibrowser.runtime.nj2
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                k76 k76Var = (k76) obj;
                int i3 = i;
                int i4 = i2;
                if (i3 < 0 || i4 < 0) {
                    ul2.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i4 + " respectively.");
                }
                int iG = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = iG + 1;
                    long j = k76Var.p;
                    ui4 ui4Var = k76Var.l;
                    int iG2 = zb6.g(j);
                    long j2 = k76Var.p;
                    if (iG2 <= i6) {
                        iG = zb6.g(j2);
                        break;
                    }
                    iG = (Character.isHighSurrogate(ui4Var.charAt((zb6.g(j2) - i6) + (-1))) && Character.isLowSurrogate(ui4Var.charAt(zb6.g(k76Var.p) - i6))) ? iG + 2 : i6;
                }
                int length = 0;
                for (int i7 = 0; i7 < i4; i7++) {
                    int i8 = length + 1;
                    long j3 = k76Var.p;
                    ui4 ui4Var2 = k76Var.l;
                    if (zb6.f(j3) + i8 >= ui4Var2.length()) {
                        length = ui4Var2.length() - zb6.f(k76Var.p);
                        break;
                    }
                    length = (Character.isHighSurrogate(ui4Var2.charAt((zb6.f(k76Var.p) + i8) + (-1))) && Character.isLowSurrogate(ui4Var2.charAt(zb6.f(k76Var.p) + i8))) ? length + 2 : i8;
                }
                hl8.a(k76Var, zb6.f(k76Var.p), zb6.f(k76Var.p) + length);
                hl8.a(k76Var, zb6.g(k76Var.p) - iG, zb6.g(k76Var.p));
                return nm6.a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return this.a.a.e();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        this.a.d(new vm0((byte) 26));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        return TextUtils.getCapsMode(a(), zb6.g(a().n), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        Objects.toString(extractedTextRequest);
        l76 l76VarA = a();
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = l76VarA;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = l76VarA.m.length();
        extractedText.partialStartOffset = -1;
        long j = l76VarA.n;
        extractedText.selectionStart = zb6.g(j);
        extractedText.selectionEnd = zb6.f(j);
        extractedText.flags = !j06.g0(l76VarA, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (zb6.d(a().n)) {
            return null;
        }
        l76 l76VarA = a();
        return l76VarA.m.subSequence(zb6.g(l76VarA.n), zb6.f(l76VarA.n)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        l76 l76VarA = a();
        long j = l76VarA.n;
        CharSequence charSequence = l76VarA.m;
        int iF = zb6.f(j);
        int iF2 = zb6.f(l76VarA.n);
        int length = iF2 + i;
        if (((iF2 ^ length) & (i ^ length)) < 0) {
            length = charSequence.length();
        }
        return charSequence.subSequence(iF, Math.min(length, charSequence.length())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        l76 l76VarA = a();
        int iG = zb6.g(l76VarA.n);
        int i3 = iG - i;
        if (((i ^ iG) & (iG ^ i3)) < 0) {
            i3 = 0;
        }
        return l76VarA.m.subSequence(Math.max(0, i3), zb6.g(l76VarA.n)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        switch (i) {
            case R.id.selectAll:
                int length = a().m.length();
                ij ijVar = this.a;
                ijVar.d(new oj2(ijVar, 0, length));
                break;
            case R.id.cut:
                b(277);
                break;
            case R.id.copy:
                b(278);
                break;
            case R.id.paste:
                b(279);
                break;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0006  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        if (i != 0) {
            switch (i) {
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    i2 = 6;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    i2 = 7;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    i2 = 5;
                    break;
                default:
                    i2 = 1;
                    break;
            }
        } else {
            i2 = 1;
        }
        k82 k82Var = this.a.e;
        if (k82Var != null) {
            k82Var.A(new lj2(i2));
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        int i;
        pb6 pb6VarC;
        int i2;
        Objects.toString(handwritingGesture);
        Objects.toString(executor);
        Objects.toString(intConsumer);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 34) {
            return;
        }
        int iA = 2;
        if (i3 >= 34) {
            ij ijVar = this.a;
            bg6 bg6Var = ijVar.c;
            rb6 rb6Var = ijVar.g;
            z72 z72Var = ijVar.h;
            as6 as6Var = ijVar.i;
            if (ig.q(handwritingGesture)) {
                SelectGesture selectGestureK = ig.k(handwritingGesture);
                long jF = nk8.f(rb6Var, wm7.d(selectGestureK.getSelectionArea()), selectGestureK.getGranularity() == 1 ? 1 : 0);
                if (zb6.d(jF)) {
                    iA = mk8.a(bg6Var, td2.m(selectGestureK));
                } else {
                    bg6Var.j(jF);
                    if (z72Var != null) {
                        z72Var.a();
                    }
                    iA = 1;
                }
            } else if (td2.A(handwritingGesture)) {
                DeleteGesture deleteGestureK = td2.k(handwritingGesture);
                i2 = deleteGestureK.getGranularity() == 1 ? 1 : 0;
                long jF2 = nk8.f(rb6Var, wm7.d(deleteGestureK.getDeletionArea()), i2);
                if (zb6.d(jF2)) {
                    iA = mk8.a(bg6Var, td2.m(deleteGestureK));
                } else {
                    if (i2 == 1) {
                        jF2 = nk8.a(jF2, bg6Var.d());
                    }
                    bg6.i(bg6Var, "", jF2, false, false, 28);
                    iA = 1;
                }
            } else if (td2.C(handwritingGesture)) {
                SelectRangeGesture selectRangeGestureP = td2.p(handwritingGesture);
                long jH = nk8.h(rb6Var, wm7.d(selectRangeGestureP.getSelectionStartArea()), wm7.d(selectRangeGestureP.getSelectionEndArea()), selectRangeGestureP.getGranularity() == 1 ? 1 : 0);
                if (zb6.d(jH)) {
                    iA = mk8.a(bg6Var, td2.m(selectRangeGestureP));
                } else {
                    bg6Var.j(jH);
                    if (z72Var != null) {
                        z72Var.a();
                    }
                    iA = 1;
                }
            } else if (td2.D(handwritingGesture)) {
                DeleteRangeGesture deleteRangeGestureL = td2.l(handwritingGesture);
                i2 = deleteRangeGestureL.getGranularity() == 1 ? 1 : 0;
                long jH2 = nk8.h(rb6Var, wm7.d(deleteRangeGestureL.getDeletionStartArea()), wm7.d(deleteRangeGestureL.getDeletionEndArea()), i2);
                if (zb6.d(jH2)) {
                    iA = mk8.a(bg6Var, td2.m(deleteRangeGestureL));
                } else {
                    if (i2 == 1) {
                        jH2 = nk8.a(jH2, bg6Var.d());
                    }
                    bg6.i(bg6Var, "", jH2, false, false, 28);
                    iA = 1;
                }
            } else if (td2.v(handwritingGesture)) {
                JoinOrSplitGesture joinOrSplitGestureN = td2.n(handwritingGesture);
                if (bg6Var.a.d() != bg6Var.a.d()) {
                    iA = 3;
                } else {
                    long jN = nk8.n(joinOrSplitGestureN.getJoinOrSplitPoint());
                    pb6 pb6VarC2 = rb6Var.c();
                    int iC = pb6VarC2 != null ? nk8.c(pb6VarC2.b, jN, rb6Var.e(), as6Var) : -1;
                    if (iC == -1 || ((pb6VarC = rb6Var.c()) != null && nk8.i(pb6VarC, iC))) {
                        iA = mk8.a(bg6Var, td2.m(joinOrSplitGestureN));
                    } else {
                        long jM = nk8.m(iC, bg6Var.d());
                        if (zb6.d(jM)) {
                            bg6.i(bg6Var, " ", jM, false, false, 28);
                        } else {
                            bg6.i(bg6Var, "", jM, false, false, 28);
                        }
                        iA = 1;
                    }
                }
            } else if (ig.v(handwritingGesture)) {
                InsertGesture insertGestureJ = ig.j(handwritingGesture);
                long jN2 = nk8.n(insertGestureJ.getInsertionPoint());
                pb6 pb6VarC3 = rb6Var.c();
                int iC2 = pb6VarC3 != null ? nk8.c(pb6VarC3.b, jN2, rb6Var.e(), as6Var) : -1;
                if (iC2 == -1) {
                    iA = mk8.a(bg6Var, td2.m(insertGestureJ));
                } else {
                    bg6.i(bg6Var, insertGestureJ.getTextToInsert(), fo2.d(iC2, iC2), false, false, 28);
                    iA = 1;
                }
            } else if (ig.x(handwritingGesture)) {
                RemoveSpaceGesture removeSpaceGestureO = td2.o(handwritingGesture);
                long jD = nk8.d(rb6Var.c(), nk8.n(removeSpaceGestureO.getStartPoint()), nk8.n(removeSpaceGestureO.getEndPoint()), rb6Var.e(), as6Var);
                if (zb6.d(jD)) {
                    iA = mk8.a(bg6Var, td2.m(removeSpaceGestureO));
                } else {
                    k15 k15Var = new k15();
                    k15Var.k = -1;
                    k15 k15Var2 = new k15();
                    k15Var2.k = -1;
                    String strF = new m35("\\s+").f(fo2.C(jD, bg6Var.d()), new ud2(k15Var, k15Var2, (byte) 0));
                    int i4 = k15Var.k;
                    if (i4 == -1 || (i = k15Var2.k) == -1) {
                        iA = mk8.a(bg6Var, td2.m(removeSpaceGestureO));
                    } else {
                        int i5 = (int) (jD >> 32);
                        bg6.i(bg6Var, strF.substring(k15Var.k, strF.length() - (zb6.e(jD) - k15Var2.k)), fo2.d(i4 + i5, i5 + i), false, false, 28);
                        iA = 1;
                    }
                }
            }
        }
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new mo(intConsumer, iA, (byte) 1));
        } else {
            intConsumer.accept(iA);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return this.c.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        Objects.toString(previewableHandwritingGesture);
        Objects.toString(cancellationSignal);
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && i >= 34) {
            ij ijVar = this.a;
            bg6 bg6Var = ijVar.c;
            rb6 rb6Var = ijVar.g;
            if (ig.q(previewableHandwritingGesture)) {
                SelectGesture selectGestureK = ig.k(previewableHandwritingGesture);
                mk8.c(bg6Var, nk8.f(rb6Var, wm7.d(selectGestureK.getSelectionArea()), selectGestureK.getGranularity() != 1 ? 0 : 1), 0);
            } else if (td2.A(previewableHandwritingGesture)) {
                DeleteGesture deleteGestureK = td2.k(previewableHandwritingGesture);
                mk8.c(bg6Var, nk8.f(rb6Var, wm7.d(deleteGestureK.getDeletionArea()), deleteGestureK.getGranularity() == 1 ? 1 : 0), 1);
            } else if (td2.C(previewableHandwritingGesture)) {
                SelectRangeGesture selectRangeGestureP = td2.p(previewableHandwritingGesture);
                mk8.c(bg6Var, nk8.h(rb6Var, wm7.d(selectRangeGestureP.getSelectionStartArea()), wm7.d(selectRangeGestureP.getSelectionEndArea()), selectRangeGestureP.getGranularity() != 1 ? 0 : 1), 0);
            } else if (td2.D(previewableHandwritingGesture)) {
                DeleteRangeGesture deleteRangeGestureL = td2.l(previewableHandwritingGesture);
                mk8.c(bg6Var, nk8.h(rb6Var, wm7.d(deleteRangeGestureL.getDeletionStartArea()), wm7.d(deleteRangeGestureL.getDeletionEndArea()), deleteRangeGestureL.getGranularity() == 1 ? 1 : 0), 1);
            }
            if (cancellationSignal != null) {
                cancellationSignal.setOnCancelListener(new tw0(bg6Var, (byte) 2));
            }
            return true;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0072  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        vx5 vx5Var;
        CursorAnchorInfo cursorAnchorInfoA;
        b41 b41Var = this.a.f;
        boolean z4 = false;
        boolean z5 = (i & 1) != 0;
        boolean z6 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z7 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z4 = true;
            }
            if (z2 || z3 || z7 || z4) {
                z = z4;
                z4 = z7;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z4 = true;
                } else {
                    z = z4;
                    z4 = true;
                }
                z2 = z4;
            }
            b41Var.f = z2;
            b41Var.g = z3;
            b41Var.h = z4;
            b41Var.i = z;
            if (z5 && (cursorAnchorInfoA = b41Var.a()) != null) {
                eh0 eh0Var = b41Var.c;
                eh0Var.i0().updateCursorAnchorInfo((View) eh0Var.l, cursorAnchorInfoA);
            }
            vx5Var = b41Var.e;
            if (!z6) {
                if (vx5Var != null) {
                    vx5Var.a(null);
                }
                b41Var.e = null;
                return true;
            }
            if (vx5Var == null && vx5Var.b()) {
                return true;
            }
            b41Var.e = qp2.U(b41Var.d, null, g31.n, new sc((byte) 3, null, b41Var), 1);
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        b41Var.f = z2;
        b41Var.g = z3;
        b41Var.h = z4;
        b41Var.i = z;
        if (z5) {
            eh0 eh0Var2 = b41Var.c;
            eh0Var2.i0().updateCursorAnchorInfo((View) eh0Var2.l, cursorAnchorInfoA);
        }
        vx5Var = b41Var.e;
        if (!z6) {
            if (vx5Var == null) {
            }
            b41Var.e = qp2.U(b41Var.d, null, g31.n, new sc((byte) 3, null, b41Var), 1);
            return true;
        }
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        b41Var.e = null;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        eh0 eh0Var = this.a.d;
        eh0Var.i0().dispatchKeyEventFromInputMethod((View) eh0Var.l, keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        ij ijVar = this.a;
        ijVar.d(new oj2(i, i2, ijVar, (byte) 2));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bb  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        ww5 ww5Var;
        h42 og3Var;
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        String string = charSequence.toString();
        ArrayList arrayList = null;
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned != null) {
            ArrayList arrayList2 = null;
            for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
                if (obj instanceof BackgroundColorSpan) {
                    ww5Var = new ww5(0L, 0L, (k52) null, (i52) null, (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, rl3.c(((BackgroundColorSpan) obj).getBackgroundColor()), (d76) null, (yp5) null, 63487);
                } else if (obj instanceof ForegroundColorSpan) {
                    ww5Var = new ww5(rl3.c(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (k52) null, (i52) null, (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65534);
                } else if (obj instanceof StrikethroughSpan) {
                    ww5Var = new ww5(0L, 0L, (k52) null, (i52) null, (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, d76.d, (yp5) null, 61439);
                } else if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if (style == 1) {
                        ww5Var = new ww5(0L, 0L, k52.p, (i52) null, (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65531);
                    } else if (style == 2) {
                        ww5Var = new ww5(0L, 0L, (k52) null, new i52(1), (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65527);
                    } else if (style != 3) {
                        ww5Var = null;
                    } else {
                        ww5Var = new ww5(0L, 0L, k52.p, new i52(1), (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65523);
                    }
                } else if (obj instanceof TypefaceSpan) {
                    TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                    String family = typefaceSpan.getFamily();
                    if (qp2.o(family, "cursive")) {
                        og3Var = h42.e;
                    } else if (qp2.o(family, "monospace")) {
                        og3Var = h42.d;
                    } else if (qp2.o(family, "sans-serif")) {
                        og3Var = h42.b;
                    } else if (qp2.o(family, "serif")) {
                        og3Var = h42.c;
                    } else {
                        String family2 = typefaceSpan.getFamily();
                        if (family2 == null || family2.length() == 0) {
                            og3Var = null;
                        } else {
                            Typeface typefaceCreate = Typeface.create(family2, 0);
                            Typeface typeface = Typeface.DEFAULT;
                            if (qp2.o(typefaceCreate, typeface) || qp2.o(typefaceCreate, Typeface.create(typeface, 0))) {
                                typefaceCreate = null;
                            }
                            if (typefaceCreate != null) {
                                og3Var = new og3(new sj3(typefaceCreate, (byte) 4));
                            } else {
                                og3Var = null;
                            }
                        }
                    }
                    ww5Var = new ww5(0L, 0L, (k52) null, (i52) null, (j52) null, og3Var, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65503);
                } else if (obj instanceof UnderlineSpan) {
                    ww5Var = new ww5(0L, 0L, (k52) null, (i52) null, (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, d76.c, (yp5) null, 61439);
                } else {
                    ww5Var = null;
                }
                if (ww5Var != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(new zm(spanned.getSpanStart(obj), spanned.getSpanEnd(obj), ww5Var));
                }
            }
            arrayList = arrayList2;
        }
        this.a.d(new pj2(string, arrayList, i, false));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        ij ijVar = this.a;
        ijVar.d(new oj2(ijVar, i, i2));
        ijVar.j.A(Boolean.FALSE);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        this.a.d(new qj2(charSequence.toString(), i, false));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i, TextAttribute textAttribute) {
        Objects.toString(charSequence);
        Objects.toString(textAttribute);
        this.a.d(new pj2(charSequence.toString(), null, i, (Build.VERSION.SDK_INT < 37 || textAttribute == null) ? false : textAttribute.isTextSuggestionSelected()));
        return true;
    }
}
