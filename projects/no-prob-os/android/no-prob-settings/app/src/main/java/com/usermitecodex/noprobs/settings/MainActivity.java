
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

    private int dp(float value) {
        return (int) (value * getResources()
            .getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, float size,
                          int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);

        if (bold) {
            view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        }
        return view;
    }

    private void addSection(LinearLayout root,
                            String title, String subtitle) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(16), dp(18), dp(16));
        card.setBackgroundColor(Color.rgb(30, 30, 32));

        TextView heading = text(title, 17, Color.WHITE, true);
        TextView description =
            text(subtitle, 13, Color.rgb(180, 180, 186), false);

        LinearLayout.LayoutParams hp =
            new LinearLayout.LayoutParams(-1, -2);
        hp.bottomMargin = dp(6);

        card.addView(heading, hp);
        card.addView(description);

        LinearLayout.LayoutParams cp =
            new LinearLayout.LayoutParams(-1, -2);
        cp.bottomMargin = dp(12);

        root.addView(card, cp);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(12, 12, 14));
        getWindow().setNavigationBarColor(Color.rgb(12, 12, 14));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.rgb(12, 12, 14));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));

        root.addView(text("NO PROB", 30, Color.WHITE, true));
        root.addView(text("SETTINGS", 13,
            Color.rgb(160, 160, 168), true));

        TextView edition = text("EXTREME  •  0.1.0 ALPHA",
            11, Color.rgb(130, 130, 138), false);
        edition.setPadding(0, dp(8), 0, dp(24));
        root.addView(edition);

        addSection(root, "Internet & connections",
            "Wi-Fi, Bluetooth, DNS, VPN and other connections");
        addSection(root, "Display",
            "Brightness, notifications, status bar and screen");
        addSection(root, "Battery",
            "Power profiles, battery usage and charging");
        addSection(root, "Performance",
            "Device information, performance modes and diagnostics");
        addSection(root, "Personalisation",
            "Appearance, language, layout and accessibility");
        addSection(root, "System",
            "Updates, storage, security and device information");

        TextView footer = text("USER FIRST  •  USERMITE CODEX",
            10, Color.rgb(110, 110, 118), true);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(12), 0, dp(8));
        root.addView(footer);

        scroll.addView(root, new ScrollView.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT));

        setContentView(scroll);
    }
}
