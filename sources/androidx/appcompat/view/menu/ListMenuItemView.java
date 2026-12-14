package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.aibrowser.runtime.eo3;
import com.aibrowser.runtime.gn3;
import com.aibrowser.runtime.jy4;
import com.aibrowser.runtime.mn3;
import com.aibrowser.runtime.os5;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ListMenuItemView extends LinearLayout implements eo3, AbsListView.SelectionBoundsAdjuster {
    public boolean A;
    public mn3 k;
    public ImageView l;
    public RadioButton m;
    public TextView n;
    public CheckBox o;
    public TextView p;
    public ImageView q;
    public ImageView r;
    public LinearLayout s;
    public final Drawable t;
    public final int u;
    public final Context v;
    public boolean w;
    public final Drawable x;
    public final boolean y;
    public LayoutInflater z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        os5 os5VarJ = os5.j(getContext(), attributeSet, jy4.r, R.attr.listMenuViewStyle);
        this.t = os5VarJ.d(5);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        this.u = typedArray.getResourceId(1, -1);
        this.w = typedArray.getBoolean(7, false);
        this.v = context;
        this.x = os5VarJ.d(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.y = typedArrayObtainStyledAttributes.hasValue(0);
        os5VarJ.l();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.z;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.z = layoutInflaterFrom;
        return layoutInflaterFrom;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.q;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.r;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.r.getLayoutParams();
        rect.top = this.r.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    @Override // com.aibrowser.runtime.eo3
    public final void c(mn3 mn3Var) {
        boolean z;
        int i;
        String string;
        this.k = mn3Var;
        boolean zIsVisible = mn3Var.isVisible();
        gn3 gn3Var = mn3Var.n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(mn3Var.e);
        setCheckable(mn3Var.isCheckable());
        if (gn3Var.o()) {
            if ((gn3Var.n() ? mn3Var.j : mn3Var.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        gn3Var.n();
        if (z) {
            mn3 mn3Var2 = this.k;
            gn3 gn3Var2 = mn3Var2.n;
            if (gn3Var2.o()) {
                i = (gn3Var2.n() ? mn3Var2.j : mn3Var2.h) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.p;
            mn3 mn3Var3 = this.k;
            gn3 gn3Var3 = mn3Var3.n;
            Context context = gn3Var3.a;
            char c = gn3Var3.n() ? mn3Var3.j : mn3Var3.h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = gn3Var3.n() ? mn3Var3.k : mn3Var3.i;
                mn3.c(sb, i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                mn3.c(sb, i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                mn3.c(sb, i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                mn3.c(sb, i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                mn3.c(sb, i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                mn3.c(sb, i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.p.getVisibility() != i) {
            this.p.setVisibility(i);
        }
        setIcon(mn3Var.getIcon());
        setEnabled(mn3Var.isEnabled());
        setSubMenuArrowVisible(mn3Var.hasSubMenu());
        setContentDescription(mn3Var.q);
    }

    @Override // com.aibrowser.runtime.eo3
    public mn3 getItemData() {
        return this.k;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.t);
        TextView textView = (TextView) findViewById(R.id.title);
        this.n = textView;
        int i = this.u;
        if (i != -1) {
            textView.setTextAppearance(this.v, i);
        }
        this.p = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.q = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.x);
        }
        this.r = (ImageView) findViewById(R.id.group_divider);
        this.s = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.l != null && this.w) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.l.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        CompoundButton compoundButton3;
        if (!z && this.m == null && this.o == null) {
            return;
        }
        if ((this.k.x & 4) != 0) {
            if (this.m == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.m = radioButton;
                LinearLayout linearLayout = this.s;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.m;
            compoundButton2 = this.o;
            compoundButton3 = compoundButton2;
        } else {
            if (this.o == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.o = checkBox;
                LinearLayout linearLayout2 = this.s;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.o;
            compoundButton2 = this.m;
            compoundButton3 = compoundButton;
        }
        if (!z) {
            if (compoundButton3 != null) {
                compoundButton3.setVisibility(8);
            }
            RadioButton radioButton2 = this.m;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.k.isChecked());
        if (compoundButton.getVisibility() != 0) {
            compoundButton.setVisibility(0);
        }
        if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
            return;
        }
        compoundButton2.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.k.x & 4) != 0) {
            if (this.m == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.m = radioButton;
                LinearLayout linearLayout = this.s;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.m;
        } else {
            if (this.o == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.o = checkBox;
                LinearLayout linearLayout2 = this.s;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.o;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.A = z;
        this.w = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.r;
        if (imageView != null) {
            imageView.setVisibility((this.y || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        gn3 gn3Var = this.k.n;
        boolean z = this.A;
        if (z || this.w) {
            ImageView imageView = this.l;
            if (imageView == null && drawable == null && !this.w) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.l = imageView2;
                LinearLayout linearLayout = this.s;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.w) {
                this.l.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.l;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.l.getVisibility() != 0) {
                this.l.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.n;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.n.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.n.getVisibility() != 0) {
                this.n.setVisibility(0);
            }
        }
    }
}
