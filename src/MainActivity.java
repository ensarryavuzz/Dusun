package com.ensar.dusun;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.parseColor("#111111"));
        root.setPadding(50, 50, 50, 50);

        TextView t = new TextView(this);
        t.setTextColor(Color.WHITE);
        t.setTextSize(17);
        t.setText("Düşün\n\nİki izin vermen gerek:\n\n"
                + "1) Erişilebilirlik > Yüklü uygulamalar > Düşün > Aç\n"
                + "2) Diğer uygulamaların üzerinde göster > Düşün > İzin ver\n\n"
                + "İkisi de açıksa Instagram'a her tıkladığında önce bekletilirsin.\n");

        Button b1 = new Button(this);
        b1.setText("1) Erişilebilirlik ayarlarını aç");
        b1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
            }
        });

        Button b2 = new Button(this);
        b2.setText("2) Üstte gösterme iznini aç");
        b2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + getPackageName())));
            }
        });

        root.addView(t);
        root.addView(b1);
        root.addView(b2);
        setContentView(root);
    }
}
