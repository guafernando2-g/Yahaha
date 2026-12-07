package rxnyzv.modmenu;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Mod manager panel for the Octopath Traveler II launcher.
 * Injected by tools/patch_launcher.py: Launcher.onCreate calls ModMenu.install(this).
 *
 * Mods live in  /storage/emulated/0/OctopathMods/<ModName>/romfs/...  (+ optional mod.json)
 * State is written to  OctopathMods/.modstate.json  and the list of enabled romfs folders
 * (highest priority first) to  OctopathMods/active_mods.txt  for the native side to read.
 */
public final class ModMenu {

    private static final String ENTRY_TAG = "rxnyzv_mods_entry";
    private static final String ROOT_DIR = "OctopathMods";

    private static final int C_BG = 0xFF0B0B0C;
    private static final int C_PANEL = 0xFF161617;
    private static final int C_LINE = 0xFF4A4338;
    private static final int C_BTN_LINE = 0xFF6B6558;
    private static final int C_TEXT = 0xFFEAE4D4;
    private static final int C_MUTED = 0xFF9C9686;
    private static final int C_ACCENT = 0xFFD9822B;

    private ModMenu() {
    }

    // ------------------------------------------------------------------
    // Entry point (called from Launcher.onCreate)
    // ------------------------------------------------------------------

    public static void install(final Activity a) {
        try {
            final Handler h = new Handler(Looper.getMainLooper());
            h.postDelayed(new Runnable() {
                @Override
                public void run() {
                    attach(a, h, 0);
                }
            }, 500);
        } catch (Throwable ignored) {
            // never break the launcher
        }
    }

    private static void attach(final Activity a, final Handler h, final int attempt) {
        try {
            if (a.isFinishing() || a.isDestroyed()) return;
            final View root = a.getWindow().getDecorView();
            if (root.findViewWithTag(ENTRY_TAG) != null) return;
            if (insertNavEntry(a, root)) {
                watch(a, h, root);
                return;
            }
            if (attempt < 6) {
                h.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        attach(a, h, attempt + 1);
                    }
                }, 500);
            } else {
                addFloatingButton(a);
            }
        } catch (Throwable ignored) {
            // never break the launcher
        }
    }

    /** Re-adds the MODS entry if the launcher rebuilds its sidebar (e.g. on tab switch). */
    private static void watch(final Activity a, final Handler h, final View root) {
        final boolean[] pending = new boolean[]{false};
        root.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                if (pending[0]) return;
                pending[0] = true;
                h.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        pending[0] = false;
                        try {
                            if (a.isFinishing() || a.isDestroyed()) return;
                            if (root.findViewWithTag(ENTRY_TAG) == null) {
                                insertNavEntry(a, root);
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                }, 250);
            }
        });
    }

    // ------------------------------------------------------------------
    // Sidebar entry
    // ------------------------------------------------------------------

    private static void collectTexts(View v, List<TextView> out) {
        if (v instanceof TextView) out.add((TextView) v);
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) collectTexts(g.getChildAt(i), out);
        }
    }

    private static boolean sameLabel(TextView t, String label) {
        CharSequence c = t.getText();
        if (c == null || t.getVisibility() != View.VISIBLE) return false;
        String s = c.toString().replaceAll("[^\\p{L}]", "");
        return s.equalsIgnoreCase(label);
    }

    private static TextView findByLabel(List<TextView> all, String label) {
        for (TextView t : all) {
            if (sameLabel(t, label)) return t;
        }
        return null;
    }

    private static boolean isDescendant(View v, ViewGroup ancestor) {
        ViewParent p = v.getParent();
        while (p != null) {
            if (p == ancestor) return true;
            p = p.getParent();
        }
        return false;
    }

    private static boolean insertNavEntry(final Activity a, View root) {
        List<TextView> all = new ArrayList<TextView>();
        collectTexts(root, all);
        TextView ref = findByLabel(all, "CONTROLS");
        if (ref == null) ref = findByLabel(all, "PERFORMANCE");
        if (ref == null) ref = findByLabel(all, "DISPLAY");
        TextView files = findByLabel(all, "FILES");
        if (ref == null || files == null) return false;

        // climb from the reference label to the sidebar list (lowest ancestor that also holds FILES)
        View refRow = ref;
        ViewParent p = ref.getParent();
        while (p instanceof ViewGroup && !isDescendant(files, (ViewGroup) p)) {
            refRow = (View) p;
            p = refRow.getParent();
        }
        if (!(p instanceof LinearLayout)) return false;
        LinearLayout list = (LinearLayout) p;
        if (list.getOrientation() != LinearLayout.VERTICAL) return false;

        View filesRow = files;
        ViewParent q = files.getParent();
        while (q != list && q instanceof View) {
            filesRow = (View) q;
            q = filesRow.getParent();
        }
        if (q != list) return false;

        // horizontal offset of the label inside its row, so MODS lines up with the other items
        int offset = 0;
        View v = ref;
        while (v != refRow) {
            offset += v.getLeft();
            v = (View) v.getParent();
        }

        TextView tv = new TextView(a);
        tv.setTag(ENTRY_TAG);
        tv.setText("MODS");
        tv.setTypeface(ref.getTypeface());
        tv.setTextSize(TypedValue.COMPLEX_UNIT_PX, ref.getTextSize());
        tv.setTextColor(ref.getTextColors());
        tv.setLetterSpacing(ref.getLetterSpacing());
        tv.setIncludeFontPadding(ref.getIncludeFontPadding());
        tv.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        tv.setPadding(offset + ref.getPaddingLeft(), ref.getPaddingTop(),
                ref.getPaddingRight(), ref.getPaddingBottom());

        ViewGroup.LayoutParams rl = refRow.getLayoutParams();
        int w = (rl != null) ? rl.width : ViewGroup.LayoutParams.MATCH_PARENT;
        int hgt = refRow.getHeight() > 0 ? refRow.getHeight()
                : (rl != null ? rl.height : ViewGroup.LayoutParams.WRAP_CONTENT);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(w, hgt);
        if (rl instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams m = (ViewGroup.MarginLayoutParams) rl;
            lp.setMargins(m.leftMargin, m.topMargin, m.rightMargin, m.bottomMargin);
        }
        tv.setClickable(true);
        tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPanel(a);
            }
        });
        list.addView(tv, list.indexOfChild(filesRow) + 1, lp);
        return true;
    }

    private static void addFloatingButton(final Activity a) {
        View c = a.findViewById(android.R.id.content);
        if (!(c instanceof FrameLayout)) return;
        TextView b = button(a, "MODS", true);
        b.setTag(ENTRY_TAG);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.BOTTOM | Gravity.END);
        lp.setMargins(0, 0, dp(a, 20), dp(a, 20));
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPanel(a);
            }
        });
        ((FrameLayout) c).addView(b, lp);
    }

    // ------------------------------------------------------------------
    // Panel
    // ------------------------------------------------------------------

    private static void showPanel(final Activity a) {
        final Dialog d = new Dialog(a, android.R.style.Theme_DeviceDefault_NoActionBar_Fullscreen);

        LinearLayout root = new LinearLayout(a);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(C_BG);
        root.setPadding(dp(a, 44), dp(a, 22), dp(a, 44), dp(a, 18));

        LinearLayout header = new LinearLayout(a);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(a);
        title.setText("MODS");
        title.setTextColor(C_TEXT);
        title.setTypeface(Typeface.create(Typeface.SERIF, Typeface.BOLD));
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26);
        title.setLetterSpacing(0.14f);
        header.addView(title, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        final LinearLayout notice = new LinearLayout(a);
        notice.setOrientation(LinearLayout.VERTICAL);
        final LinearLayout list = new LinearLayout(a);
        list.setOrientation(LinearLayout.VERTICAL);

        TextView refresh = button(a, "REFRESH", false);
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reload(a, list, notice);
            }
        });
        TextView close = button(a, "CLOSE", false);
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                d.dismiss();
            }
        });
        LinearLayout.LayoutParams bl = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        bl.leftMargin = dp(a, 10);
        header.addView(refresh, bl);
        header.addView(close, bl);
        root.addView(header, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView path = new TextView(a);
        path.setText(modsRoot().getAbsolutePath());
        path.setTextColor(C_MUTED);
        path.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        path.setPadding(0, dp(a, 6), 0, dp(a, 10));
        root.addView(path);

        View line = new View(a);
        line.setBackgroundColor(C_LINE);
        root.addView(line, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(a, 1)));

        root.addView(notice, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        ScrollView sv = new ScrollView(a);
        sv.setPadding(0, dp(a, 12), 0, dp(a, 8));
        sv.setClipToPadding(false);
        sv.addView(list, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(sv, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        TextView foot = new TextView(a);
        foot.setText("Urutan paling atas = prioritas tertinggi. Daftar mod aktif ditulis ke active_mods.txt.");
        foot.setTextColor(C_MUTED);
        foot.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        root.addView(foot);

        d.setContentView(root);
        Window w = d.getWindow();
        if (w != null) {
            w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            w.setBackgroundDrawable(new ColorDrawable(C_BG));
        }
        d.show();
        reload(a, list, notice);
    }

    private static void reload(final Activity a, final LinearLayout list, final LinearLayout notice) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                final File root = modsRoot();
                final boolean access = hasAccess();
                final List<Mod> mods = access ? scan(root) : new ArrayList<Mod>();
                a.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        render(a, list, notice, root, access, mods);
                    }
                });
            }
        }).start();
    }

    private static void render(final Activity a, final LinearLayout list, final LinearLayout notice,
                               final File root, boolean access, final List<Mod> mods) {
        list.removeAllViews();
        notice.removeAllViews();

        if (!access) {
            TextView msg = text(a, "Butuh izin akses semua file buat baca folder mod.", 14, C_ACCENT, true);
            msg.setPadding(0, dp(a, 12), 0, dp(a, 8));
            notice.addView(msg);
            TextView grant = button(a, "GRANT ACCESS", true);
            grant.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    try {
                        a.startActivity(new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                                Uri.parse("package:" + a.getPackageName())));
                    } catch (Throwable t) {
                        try {
                            a.startActivity(new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION));
                        } catch (Throwable ignored) {
                        }
                    }
                }
            });
            notice.addView(grant, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            notice.addView(text(a, "Setelah dikasih, balik ke sini dan tekan REFRESH.", 12, C_MUTED, false));
            return;
        }

        if (mods.isEmpty()) {
            TextView empty = text(a,
                    "Belum ada mod.\n\nTaruh folder mod di:\n" + root.getAbsolutePath()
                            + "\n\nStruktur:\n  NamaMod/romfs/...  (isi sama persis kayak struktur RomFS game)\n"
                            + "  NamaMod/mod.json   (opsional: name, author, version, description)",
                    14, C_MUTED, false);
            empty.setPadding(0, dp(a, 14), 0, 0);
            list.addView(empty);
            return;
        }

        int active = 0;
        for (Mod m : mods) if (m.enabled) active++;
        TextView summary = text(a, mods.size() + " mod, " + active + " aktif", 12, C_MUTED, false);
        summary.setPadding(0, 0, 0, dp(a, 8));
        list.addView(summary);

        for (int i = 0; i < mods.size(); i++) {
            list.addView(card(a, list, notice, root, mods, i));
        }
    }

    private static View card(final Activity a, final LinearLayout list, final LinearLayout notice,
                             final File root, final List<Mod> mods, final int index) {
        final Mod m = mods.get(index);

        LinearLayout card = new LinearLayout(a);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(a, 16), dp(a, 12), dp(a, 14), dp(a, 12));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(C_PANEL);
        bg.setStroke(dp(a, 1), m.enabled ? C_ACCENT : C_LINE);
        card.setBackground(bg);

        LinearLayout info = new LinearLayout(a);
        info.setOrientation(LinearLayout.VERTICAL);

        info.addView(text(a, m.name, 17, C_TEXT, true));

        StringBuilder meta = new StringBuilder();
        if (m.author.length() > 0) meta.append("by ").append(m.author).append("  ");
        if (m.version.length() > 0) meta.append("v").append(m.version).append("  ");
        meta.append(m.folder.getName());
        info.addView(text(a, meta.toString(), 12, C_MUTED, false));

        if (m.hasRomfs) {
            info.addView(text(a, m.files + " file di romfs/", 12, C_MUTED, false));
        } else {
            info.addView(text(a, "Folder romfs/ gak ada, mod ini gak bakal ngubah apa-apa", 12, C_ACCENT, false));
        }
        if (m.desc.length() > 0) {
            TextView desc = text(a, m.desc, 13, C_MUTED, false);
            desc.setMaxLines(3);
            desc.setEllipsize(TextUtils.TruncateAt.END);
            desc.setPadding(0, dp(a, 4), 0, 0);
            info.addView(desc);
        }
        card.addView(info, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout actions = new LinearLayout(a);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        actions.setGravity(Gravity.CENTER_VERTICAL);

        TextView up = button(a, "▲", false);
        up.setEnabled(index > 0);
        up.setAlpha(index > 0 ? 1f : 0.35f);
        up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (index > 0) {
                    Collections.swap(mods, index, index - 1);
                    saveState(root, mods);
                    render(a, list, notice, root, true, mods);
                }
            }
        });
        TextView down = button(a, "▼", false);
        down.setEnabled(index < mods.size() - 1);
        down.setAlpha(index < mods.size() - 1 ? 1f : 0.35f);
        down.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (index < mods.size() - 1) {
                    Collections.swap(mods, index, index + 1);
                    saveState(root, mods);
                    render(a, list, notice, root, true, mods);
                }
            }
        });
        TextView toggle = button(a, m.enabled ? "ON" : "OFF", m.enabled);
        toggle.setMinWidth(dp(a, 64));
        toggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                m.enabled = !m.enabled;
                saveState(root, mods);
                render(a, list, notice, root, true, mods);
            }
        });

        LinearLayout.LayoutParams al = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        al.leftMargin = dp(a, 8);
        actions.addView(up, al);
        actions.addView(down, al);
        actions.addView(toggle, al);
        card.addView(actions);

        LinearLayout.LayoutParams cl = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cl.bottomMargin = dp(a, 10);
        card.setLayoutParams(cl);
        return card;
    }

    // ------------------------------------------------------------------
    // Mod scanning + state
    // ------------------------------------------------------------------

    private static final class Mod {
        File folder;
        String name = "";
        String author = "";
        String version = "";
        String desc = "";
        int files;
        boolean hasRomfs;
        boolean enabled;
    }

    private static File modsRoot() {
        return new File(Environment.getExternalStorageDirectory(), ROOT_DIR);
    }

    private static boolean hasAccess() {
        try {
            return Environment.isExternalStorageManager();
        } catch (Throwable t) {
            return false;
        }
    }

    private static List<Mod> scan(File root) {
        List<Mod> out = new ArrayList<Mod>();
        try {
            if (!root.exists()) root.mkdirs();
            File[] dirs = root.listFiles();
            if (dirs == null) return out;

            final List<String> order = new ArrayList<String>();
            Set<String> enabled = new HashSet<String>();
            try {
                File sf = new File(root, ".modstate.json");
                if (sf.isFile()) {
                    JSONObject o = new JSONObject(readText(sf));
                    JSONArray ord = o.optJSONArray("order");
                    JSONArray en = o.optJSONArray("enabled");
                    if (ord != null) for (int i = 0; i < ord.length(); i++) order.add(ord.optString(i));
                    if (en != null) for (int i = 0; i < en.length(); i++) enabled.add(en.optString(i));
                }
            } catch (Throwable ignored) {
            }

            for (File f : dirs) {
                if (!f.isDirectory() || f.getName().startsWith(".")) continue;
                Mod m = new Mod();
                m.folder = f;
                m.name = f.getName();
                File mj = new File(f, "mod.json");
                if (mj.isFile()) {
                    try {
                        JSONObject o = new JSONObject(readText(mj));
                        m.name = o.optString("name", m.name);
                        m.author = o.optString("author", "");
                        m.version = o.optString("version", "");
                        m.desc = o.optString("description", "");
                    } catch (Throwable ignored) {
                    }
                }
                File romfs = new File(f, "romfs");
                m.hasRomfs = romfs.isDirectory();
                if (m.hasRomfs) m.files = countFiles(romfs);
                m.enabled = enabled.contains(f.getName());
                out.add(m);
            }

            Collections.sort(out, new Comparator<Mod>() {
                @Override
                public int compare(Mod x, Mod y) {
                    int ix = order.indexOf(x.folder.getName());
                    int iy = order.indexOf(y.folder.getName());
                    if (ix < 0) ix = Integer.MAX_VALUE;
                    if (iy < 0) iy = Integer.MAX_VALUE;
                    if (ix != iy) return ix < iy ? -1 : 1;
                    return x.folder.getName().compareToIgnoreCase(y.folder.getName());
                }
            });
        } catch (Throwable ignored) {
        }
        return out;
    }

    private static int countFiles(File dir) {
        int n = 0;
        List<File> stack = new ArrayList<File>();
        stack.add(dir);
        while (!stack.isEmpty() && n < 100000) {
            File d = stack.remove(stack.size() - 1);
            File[] fs = d.listFiles();
            if (fs == null) continue;
            for (File f : fs) {
                if (f.isDirectory()) stack.add(f);
                else n++;
            }
        }
        return n;
    }

    private static void saveState(File root, List<Mod> mods) {
        try {
            JSONArray order = new JSONArray();
            JSONArray en = new JSONArray();
            StringBuilder active = new StringBuilder();
            for (Mod m : mods) {
                order.put(m.folder.getName());
                if (m.enabled) {
                    en.put(m.folder.getName());
                    if (m.hasRomfs) {
                        active.append(new File(m.folder, "romfs").getAbsolutePath()).append('\n');
                    }
                }
            }
            JSONObject o = new JSONObject();
            o.put("order", order);
            o.put("enabled", en);
            writeText(new File(root, ".modstate.json"), o.toString(2));
            writeText(new File(root, "active_mods.txt"), active.toString());
        } catch (Throwable ignored) {
        }
    }

    private static String readText(File f) throws Exception {
        FileInputStream in = new FileInputStream(f);
        try {
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) > 0) bo.write(buf, 0, n);
            return new String(bo.toByteArray(), StandardCharsets.UTF_8);
        } finally {
            in.close();
        }
    }

    private static void writeText(File f, String s) throws Exception {
        FileOutputStream out = new FileOutputStream(f);
        try {
            out.write(s.getBytes(StandardCharsets.UTF_8));
        } finally {
            out.close();
        }
    }

    // ------------------------------------------------------------------
    // View helpers
    // ------------------------------------------------------------------

    private static int dp(Context c, float v) {
        return (int) (v * c.getResources().getDisplayMetrics().density + 0.5f);
    }

    private static TextView text(Context c, String s, float sp, int color, boolean bold) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private static TextView button(Context c, String label, boolean primary) {
        TextView t = new TextView(c);
        t.setText(label);
        t.setTextColor(primary ? 0xFF1A1712 : C_TEXT);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        t.setLetterSpacing(0.08f);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(c, 16), dp(c, 9), dp(c, 16), dp(c, 9));
        GradientDrawable d = new GradientDrawable();
        d.setColor(primary ? C_TEXT : 0xFF111112);
        d.setStroke(dp(c, 1), primary ? C_TEXT : C_BTN_LINE);
        t.setBackground(d);
        t.setClickable(true);
        return t;
    }
}
