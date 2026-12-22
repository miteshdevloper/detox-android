package com.detox.app;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import androidx.activity.ComponentActivity;

public class GateActivity extends ComponentActivity {
    private TextView timer; private Button continueButton; private EditText reason;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setGravity(Gravity.CENTER);
        root.setPadding(30, 30, 30, 30); root.setBackgroundColor(Color.rgb(247,248,250));
        TextView title = new TextView(this); title.setText("Pause."); title.setTextSize(34); title.setTextColor(Color.rgb(23,33,43)); title.setGravity(Gravity.CENTER);
        TextView prompt = new TextView(this); prompt.setText("Why are you opening this app right now?"); prompt.setTextSize(17); prompt.setTextColor(Color.rgb(107,114,128)); prompt.setGravity(Gravity.CENTER); prompt.setPadding(0,12,0,20);
        reason = new EditText(this); reason.setHint("Write one honest sentence"); reason.setSingleLine(false); reason.setMinLines(2);
        timer = new TextView(this); timer.setTextSize(19); timer.setTextColor(Color.rgb(47,107,255)); timer.setGravity(Gravity.CENTER); timer.setPadding(0,24,0,12);
        continueButton = new Button(this); continueButton.setText("Wait 20 seconds"); continueButton.setAllCaps(false); continueButton.setEnabled(false);
        continueButton.setOnClickListener(v -> { Prefs.saveReason(this, reason.getText().toString().trim()); finish(); });
        root.addView(title); root.addView(prompt); root.addView(reason, new LinearLayout.LayoutParams(-1,-2)); root.addView(timer);
        root.addView(continueButton, new LinearLayout.LayoutParams(-1,-2)); setContentView(root);
        new CountDownTimer(20000, 1000) {
            public void onTick(long left) { timer.setText("Take a breath · " + ((left+999)/1000) + "s"); }
            public void onFinish() { timer.setText("You waited. Choose intentionally."); continueButton.setText("Continue anyway"); continueButton.setEnabled(true); }
        }.start();
    }
}
