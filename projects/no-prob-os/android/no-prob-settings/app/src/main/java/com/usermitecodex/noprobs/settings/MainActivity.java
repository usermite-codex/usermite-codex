
package com.usermitecodex.noprobs.settings;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class MainActivity extends Activity {

    private static final int BG = Color.rgb(12, 12, 14);
    private static final int CARD = Color.rgb(30, 30, 32);
    private static final int MUTED = Color.rgb(160, 160, 168);

    private boolean showingSection = false;

    private final String[] titles = {
        "Internet & connections",
        "Display",
        "Battery",
        "Performance",
        "Personalisation",
        "System"
    };

    private final String[] descriptions = {
        "Wi-Fi, Bluetooth, DNS, VPN and other connections",
        "Brightness, notifications, status bar and screen",
        "Power profiles, battery usage and charging",
        "Device information, performance modes and diagnostics",
        "Appearance, language, layout and accessibility",
        "Updates, storage, security and device information"
    };

    private final String[][] items = {
        {"Wi-Fi", "Bluetooth", "DNS", "VPN", "Other connections"},
        {"Brightness", "Refresh rate", "Notifications", "Status bar", "Screen timeout"},
        {"Power profiles", "Battery usage", "Charging information", "Battery health"},
        {"Device information", "Performance modes", "Diagnostics", "ALEGIS Centre"},
        {"Appearance", "Language", "Layout", "Accessibility"},
        {"System updates", "Storage", "Security", "Device information"}
    };

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, float size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout root() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(20), dp(28), dp(20), dp(24));
        l.setBackgroundColor(BG);
        return l;
    }

    private void addCard(LinearLayout root, String title, String subtitle,
                         Runnable action) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(16), dp(18), dp(16));
        card.setBackgroundColor(CARD);

        card.addView(text(title, 17, Color.WHITE, true));

        TextView desc = text(subtitle, 13, MUTED, false);
        desc.setPadding(0, dp(6), 0, 0);
        card.addView(desc);

        if (action != null) {
            card.setClickable(true);
            card.setFocusable(true);
            card.setOnClickListener(v -> action.run());
        }

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.bottomMargin = dp(12);
        root.addView(card, p);
    }

    private void showHome() {
        showingSection = false;

        LinearLayout content = root();
        content.addView(text("NO PROB", 30, Color.WHITE, true));
        content.addView(text("SETTINGS", 13, MUTED, true));

        TextView edition = text("EXTREME  •  0.2.0 ALPHA",
            11, MUTED, false);
        edition.setPadding(0, dp(8), 0, dp(24));
        content.addView(edition);

        for (int i = 0; i < titles.length; i++) {
            final int index = i;
            addCard(content, titles[i], descriptions[i],
                () -> showSection(index));
        }

        TextView footer = text("USER FIRST  •  USERMITE CODEX",
            10, MUTED, true);
        footer.setGravity(Gravity.CENTER);
        content.addView(footer);

        showContent(content);
    }

    private void showSection(int index) {
        showingSection = true;

        LinearLayout content = root();

        TextView back = text("‹  BACK", 14, Color.WHITE, true);
        back.setPadding(0, 0, 0, dp(24));
        back.setClickable(true);
        back.setOnClickListener(v -> showHome());
        content.addView(back);

        content.addView(text("NO PROB SETTINGS", 12, MUTED, true));

        TextView heading = text(titles[index], 26, Color.WHITE, true);
        heading.setPadding(0, dp(10), 0, dp(8));
        content.addView(heading);

        TextView desc = text(descriptions[index], 14, MUTED, false);
        desc.setPadding(0, 0, 0, dp(24));
        content.addView(desc);

        for (String item : items[index]) {
            addCard(content, item,
                "Preview item • System integration not connected", null);
        }

        TextView note = text(
            "This is a navigation prototype. These entries are not active Android system controls yet.",
            12, MUTED, false);
        note.setPadding(0, dp(12), 0, dp(20));
        content.addView(note);

        showContent(content);
    }

    private void showContent(LinearLayout content) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);
        scroll.addView(content, new ScrollView.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT));
        setContentView(scroll);
    }

    @Override
    public void onBackPressed() {
        if (showingSection) {
            showHome();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        showHome();
    }
}
