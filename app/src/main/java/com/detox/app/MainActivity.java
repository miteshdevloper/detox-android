package com.detox.app;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.Arrays;
import java.util.List;

import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {
    private LinearLayout root;
    private int ink = Color.rgb(23,33,43), muted = Color.rgb(107,114,128), accent = Color.rgb(47,107,255);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        showDashboard();
    }

    private TextView text(String value, float size, int color) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setFontFeatureSettings("kern"); t.setPadding(0, 4, 0, 4); return t;
    }
    private Button button(String label) {
        Button b = new Button(this); b.setText(label); b.setTextColor(Color.WHITE); b.setTextSize(14);
        b.setAllCaps(false); b.setBackgroundColor(accent); return b;
    }
    private void card(String title, String subtitle, View child) {
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(22, 18, 22, 18); box.setBackgroundColor(Color.WHITE);
        box.addView(text(title, 18, ink)); box.addView(text(subtitle, 13, muted));
        box.addView(child, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2); lp.setMargins(0, 0, 0, 14); root.addView(box, lp);
    }
    private void showDashboard() {
        ScrollView scroll = new ScrollView(this); root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL); root.setPadding(22, 28, 22, 22); root.setBackgroundColor(Color.rgb(247,248,250));
        scroll.addView(root); setContentView(scroll);
        root.addView(text("Detox", 32, ink));
        root.addView(text("Make space before you scroll.", 16, muted));
        root.addView(text("TODAY", 12, accent));
        TextView summary = text("0 minutes protected", 25, ink); summary.setPadding(0, 10, 0, 20); root.addView(summary);

        LinearLayout blocked = new LinearLayout(this); blocked.setOrientation(LinearLayout.VERTICAL);
        List<String> names = Arrays.asList("Instagram", "YouTube", "TikTok");
        List<String> pkgs = Arrays.asList("com.instagram.android", "com.google.android.youtube", "com.zhiliaoapp.musically");
        for (int i=0; i<names.size(); i++) {
            CheckBox cb = new CheckBox(this); cb.setText(names.get(i)); cb.setTextSize(16); cb.setTextColor(ink);
            cb.setChecked(Prefs.blocked(this).contains(pkgs.get(i)));
            final String pkg = pkgs.get(i); cb.setOnCheckedChangeListener((button, checked) -> Prefs.setBlocked(this, pkg, checked));
            blocked.addView(cb);
        }
        Button permission = button("Enable app protection");
        permission.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        blocked.addView(permission);
        card("Apps", "Choose which apps should pause you.", blocked);

        LinearLayout time = new LinearLayout(this); time.setOrientation(LinearLayout.HORIZONTAL); time.setGravity(Gravity.CENTER_VERTICAL);
        TextView limitText = text(Prefs.limit(this) + " min / day", 16, ink);
        SeekBar bar = new SeekBar(this); bar.setMax(120); bar.setProgress(Prefs.limit(this));
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int n, boolean u) { int value=Math.max(5,n); limitText.setText(value+" min / day"); Prefs.setLimit(MainActivity.this,value); }
            public void onStartTrackingTouch(SeekBar s) {} public void onStopTrackingTouch(SeekBar s) {}
        });
        time.addView(limitText, new LinearLayout.LayoutParams(110,-2)); time.addView(bar, new LinearLayout.LayoutParams(0,-2,1));
        card("Time limit", "Your daily scroll budget.", time);

        LinearLayout filter = new LinearLayout(this); filter.setOrientation(LinearLayout.VERTICAL);
        String[] topics = {"Learning", "Fitness", "News", "Entertainment"};
        for (String topic: topics) { CheckBox cb=new CheckBox(this); cb.setText(topic); cb.setTextSize(16); cb.setTextColor(ink); cb.setChecked(!topic.equals("Entertainment")); filter.addView(cb); }
        card("Content filter", "Keep selected topics. App-specific filtering is added when supported.", filter);

        card("Last reflection", "The reason you wrote before continuing:", text(Prefs.lastReason(this), 15, ink));
    }
}
