package com.apkaja.kehamilan;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Calendar;
import java.util.Locale;

/**
 * Kalkulator Kehamilan & HPL - APK Aja (com.apkaja.kehamilan)
 * Offline: usia kehamilan (dari HPHT), perkiraan HPL (Naegele / +280 hari),
 * rentang lahir 37-42 minggu, dan trimester. Tanpa iklan, tanpa izin, tanpa internet.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF0B1B14;
    private static final int CARD = 0xFF14291F;
    private static final int ACCENT = 0xFF2ECC71;
    private static final int GOLD = 0xFFE9C46A;
    private static final int TEXT = 0xFFF2F7F4;
    private static final int MUTED = 0xFF8FA79C;
    private static final int DARK = 0xFF06231A;

    private static final String[] HARI = {"Minggu", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    private static final String[] BULAN = {"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli",
            "Agustus", "September", "Oktober", "November", "Desember"};

    private SharedPreferences prefs;
    private EditText inDay, inMonth, inYear, inCycle;
    private TextView tvBig, tvDetail;

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private EditText num(String hint, String value, float weight) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(InputType.TYPE_CLASS_NUMBER);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF6B8579);
        e.setTextSize(18);
        e.setGravity(Gravity.CENTER);
        e.setSingleLine(true);
        e.setBackground(round(0xFF0D211A, 0x332ECC71, 12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(50), weight);
        lp.leftMargin = dp(3);
        lp.rightMargin = dp(3);
        e.setLayoutParams(lp);
        return e;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("kehamilan", MODE_PRIVATE);

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Kalkulator Kehamilan", GOLD, 23, true));
        root.addView(label("HPL \u2022 usia kehamilan \u2022 trimester \u2014 offline, tanpa iklan, tanpa izin", MUTED, 12, false));

        // ---------- input card ----------
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(round(CARD, 0, 22));
        card.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clp.topMargin = dp(18);
        root.addView(card, clp);

        card.addView(label("HPHT \u2014 hari pertama haid terakhir", TEXT, 15, true));
        TextView hint = label("Masukkan tanggal hari pertama haid terakhir (contoh: 20 \u2013 3 \u2013 2026).", MUTED, 12, false);
        LinearLayout.LayoutParams hlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        hlp.topMargin = dp(2);
        hlp.bottomMargin = dp(8);
        card.addView(hint, hlp);

        LinearLayout rowDate = new LinearLayout(this);
        rowDate.setOrientation(LinearLayout.HORIZONTAL);
        card.addView(rowDate, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        String sd = prefs.getString("d", "");
        String sm = prefs.getString("m", "");
        String sy = prefs.getString("y", "");
        String sc = prefs.getString("c", "28");
        inDay = num("Tgl", sd, 1);
        inMonth = num("Bln", sm, 1);
        inYear = num("Thn", sy, 1.5f);
        rowDate.addView(inDay);
        rowDate.addView(inMonth);
        rowDate.addView(inYear);

        TextView cLabel = label("Panjang siklus haid (hari)", TEXT, 15, true);
        LinearLayout.LayoutParams clp2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clp2.topMargin = dp(16);
        card.addView(cLabel, clp2);
        card.addView(label("Isi 28 untuk siklus normal (21\u201335 hari). Siklus lebih panjang menggeser HPL.", MUTED, 12, false));

        inCycle = num("28", sc, 1);
        LinearLayout rowCycle = new LinearLayout(this);
        rowCycle.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams cylp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cylp.topMargin = dp(8);
        rowCycle.addView(inCycle, new LinearLayout.LayoutParams(0, dp(50), 1));
        View cySpacer = new View(this);
        rowCycle.addView(cySpacer, new LinearLayout.LayoutParams(0, 1, 2));
        card.addView(rowCycle, cylp);

        TextView btn = label("Hitung HPL & Usia Kehamilan", DARK, 17, true);
        btn.setGravity(Gravity.CENTER);
        btn.setBackground(round(ACCENT, 0, 16));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        blp.topMargin = dp(18);
        card.addView(btn, blp);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { hitung(); }
        });

        // ---------- result card ----------
        LinearLayout res = new LinearLayout(this);
        res.setOrientation(LinearLayout.VERTICAL);
        res.setBackground(round(0xFF0D211A, 0x552ECC71, 22));
        res.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(16);
        root.addView(res, rlp);

        res.addView(label("Hasil", GOLD, 12, true));
        tvBig = label("\u2014", TEXT, 20, true);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tlp.topMargin = dp(4);
        res.addView(tvBig, tlp);
        tvDetail = label("Isi tanggal HPHT lalu tekan tombol Hitung.", MUTED, 14, false);
        tvDetail.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.topMargin = dp(8);
        res.addView(tvDetail, dlp);

        // ---------- notes ----------
        LinearLayout note = new LinearLayout(this);
        note.setOrientation(LinearLayout.VERTICAL);
        note.setBackground(round(CARD, 0, 18));
        note.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(14);
        root.addView(note, nlp);

        note.addView(label("Cara menghitung", TEXT, 14, true));
        TextView n1 = label("\u2022 HPL memakai rumus Naegele: HPHT + 280 hari, lalu disesuaikan dengan panjang siklus (siklus \u2212 28 hari).\n"
                + "\u2022 Usia kehamilan dihitung dari HPHT sampai hari ini, ditulis dalam minggu + hari.\n"
                + "\u2022 Trimester 1: 0\u201313 minggu 6 hari; Trimester 2: 14\u201327 minggu 6 hari; Trimester 3: 28 minggu ke atas.\n"
                + "\u2022 Rentang lahir aterm (cukup bulan): 37\u201342 minggu dari HPHT.", MUTED, 13, false);
        n1.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams n1lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        n1lp.topMargin = dp(6);
        note.addView(n1, n1lp);

        TextView dis = label("Hasil ini perkiraan untuk edukasi, bukan diagnosis. USG dan pemeriksaan dokter/bidan tetap jadi patokan utama.", 0xFFB8C7BF, 12, false);
        LinearLayout.LayoutParams dislp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dislp.topMargin = dp(8);
        note.addView(dis, dislp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF56706A, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        setContentView(sv);

        if (sd.length() > 0) hitung();
    }

    private String fmtDate(Calendar c) {
        int dow = c.get(Calendar.DAY_OF_WEEK) - 1;
        if (dow < 0) dow = 0;
        return HARI[dow] + ", " + c.get(Calendar.DAY_OF_MONTH) + " " + BULAN[c.get(Calendar.MONTH)] + " " + c.get(Calendar.YEAR);
    }

    private Calendar midnight(Calendar c) {
        Calendar x = (Calendar) c.clone();
        x.set(Calendar.HOUR_OF_DAY, 0);
        x.set(Calendar.MINUTE, 0);
        x.set(Calendar.SECOND, 0);
        x.set(Calendar.MILLISECOND, 0);
        return x;
    }

    private long daysBetween(Calendar a, Calendar b) {
        long diff = midnight(b).getTimeInMillis() - midnight(a).getTimeInMillis();
        return Math.round(diff / 86400000.0);
    }

    private void hitung() {
        String sd = inDay.getText().toString().trim();
        String sm = inMonth.getText().toString().trim();
        String sy = inYear.getText().toString().trim();
        String sc = inCycle.getText().toString().trim();
        if (sd.isEmpty() || sm.isEmpty() || sy.isEmpty()) {
            showError("Lengkapi tanggal HPHT dulu (tanggal, bulan, tahun).");
            return;
        }
        int d, m, y, cycle;
        try {
            d = Integer.parseInt(sd);
            m = Integer.parseInt(sm);
            y = Integer.parseInt(sy);
            cycle = sc.isEmpty() ? 28 : Integer.parseInt(sc);
        } catch (NumberFormatException e) {
            showError("Masukkan angka saja, tanpa huruf atau tanda baca.");
            return;
        }
        if (y < 1900 || y > 2100 || m < 1 || m > 12 || d < 1 || d > 31) {
            showError("Tanggal tidak valid. Contoh: 20 \u2013 3 \u2013 2026.");
            return;
        }
        if (cycle < 21 || cycle > 35) {
            showError("Panjang siklus sebaiknya 21\u201335 hari. Untuk siklus tidak teratur, konsultasikan ke bidan/dokter.");
            return;
        }
        Calendar hpht = Calendar.getInstance();
        hpht.clear();
        hpht.setLenient(false);
        try {
            hpht.set(y, m - 1, d);
            hpht.getTime();
        } catch (Exception ex) {
            showError("Tanggal " + d + "/" + m + "/" + y + " tidak ada di kalender.");
            return;
        }

        Calendar today = midnight(Calendar.getInstance());
        long days = daysBetween(hpht, today);
        if (days < 0) {
            showError("Tanggal HPHT ada di masa depan. Isi tanggal hari pertama haid terakhir yang sudah lewat.");
            return;
        }

        Calendar hpl = (Calendar) hpht.clone();
        hpl.add(Calendar.DAY_OF_YEAR, 280 + (cycle - 28));
        Calendar startTerm = (Calendar) hpl.clone();
        startTerm.add(Calendar.DAY_OF_YEAR, -21);
        Calendar endTerm = (Calendar) hpl.clone();
        endTerm.add(Calendar.DAY_OF_YEAR, 14);

        long toHpl = daysBetween(today, hpl);
        int weeks = (int) (days / 7);
        int rem = (int) (days % 7);
        int tens = 0;
        if (days >= 28 * 7) tens = 3;
        else if (days >= 14 * 7) tens = 2;
        else tens = 1;

        prefs.edit().putString("d", sd).putString("m", sm).putString("y", sy).putString("c", String.valueOf(cycle)).apply();

        tvBig.setText("HPL: " + fmtDate(hpl));
        StringBuilder sb = new StringBuilder();
        sb.append("Usia kehamilan hari ini: ").append(weeks).append(" minggu ").append(rem).append(" hari (")
                .append(days).append(" hari sejak HPHT)\n");
        sb.append("Trimester: ").append(tens).append(" (");
        if (tens == 1) sb.append("0\u201313 minggu");
        else if (tens == 2) sb.append("14\u201327 minggu");
        else sb.append("28 minggu ke atas");
        sb.append(")\n");
        if (toHpl >= 0) {
            sb.append("Sisa menuju HPL: ").append(toHpl).append(" hari (").append(toHpl / 7).append(" minggu ").append(toHpl % 7).append(" hari)\n");
        } else {
            sb.append("HPL sudah terlewati ").append(-toHpl).append(" hari \u2014 segera periksa ke bidan/dokter.\n");
        }
        sb.append("Perkiraan lahir cukup bulan (37\u201342 minggu):\n").append(fmtDate(startTerm)).append(" s.d. ").append(fmtDate(endTerm)).append("\n");
        sb.append("HPHT: ").append(fmtDate(hpht)).append(" \u2022 siklus ").append(cycle).append(" hari");
        if (days > 45 * 7) {
            sb.append("\n\nCatatan: usia di atas 45 minggu. Cek lagi tanggal HPHT \u2014 kemungkinan tanggalnya salah.");
        }
        tvDetail.setText(sb.toString());
    }

    private void showError(String msg) {
        tvBig.setText("Periksa isian");
        tvDetail.setText(msg);
    }
}