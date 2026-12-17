package com.ensar.dusun;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class DelayActivity extends Activity {

    // AYARLAR: bekleme süresi (saniye) ve girdikten sonra serbest kalma süresi (dakika)
    private static final int BEKLEME_SANIYE = 15;
    private static final int SERBEST_DAKIKA = 5;

    private CountDownTimer timer;
    private Button girBtn;
    private TextView sayac;
    private boolean girildi = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.parseColor("#111111"));
        root.setPadding(60, 60, 60, 60);

        TextView baslik = new TextView(this);
        baslik.setText("Dur ve düşün");
        baslik.setTextColor(Color.WHITE);
        baslik.setTextSize(30);
        baslik.setGravity(Gravity.CENTER);

        TextView soru = new TextView(this);
        soru.setText("\nInstagram'a şimdi gerçekten girmek istiyor musun?\nYoksa sadece alışkanlık mı?\n");
        soru.setTextColor(Color.LTGRAY);
        soru.setTextSize(18);
        soru.setGravity(Gravity.CENTER);

        sayac = new TextView(this);
        sayac.setTextColor(Color.WHITE);
        sayac.setTextSize(64);
        sayac.setGravity(Gravity.CENTER);
        sayac.setText(String.valueOf(BEKLEME_SANIYE));

        girBtn = new Button(this);
        girBtn.setText("Gerçekten girmek istiyorum");
        girBtn.setEnabled(false);
        girBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { instagramiAc(); }
        });

        Button vazgec = new Button(this);
        vazgec.setText("Vazgeç, girmeyeceğim");
        vazgec.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { anaEkran(); }
        });

        root.addView(baslik);
        root.addView(soru);
        root.addView(sayac);
        root.addView(girBtn);
        root.addView(vazgec);
        setContentView(root);

        timer = new CountDownTimer(BEKLEME_SANIYE * 1000L, 1000) {
            public void onTick(long ms) {
                sayac.setText(String.valueOf((ms + 999) / 1000));
            }
            public void onFinish() {
                sayac.setText("0");
                girBtn.setEnabled(true);
            }
        }.start();
    }

    private void instagramiAc() {
        girildi = true;
        GuardService.allowUntil = System.currentTimeMillis() + SERBEST_DAKIKA * 60 * 1000L;
        Intent i = getPackageManager().getLaunchIntentForPackage("com.instagram.android");
        if (i != null) startActivity(i);
        finish();
    }

    private void anaEkran() {
        Intent h = new Intent(Intent.ACTION_MAIN);
        h.addCategory(Intent.CATEGORY_HOME);
        h.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(h);
        finish();
    }

    @Override
    public void onBackPressed() {
        anaEkran();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (timer != null) timer.cancel();
        finish();
    }
}
