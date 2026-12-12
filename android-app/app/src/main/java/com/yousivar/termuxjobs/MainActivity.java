package com.yousivar.termuxjobs;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;

public class MainActivity extends Activity {

    private final int background = Color.rgb(12, 15, 24);
    private final int panel = Color.rgb(27, 33, 47);
    private final int white = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(background);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 48, 24, 32);

        TextView logo = new TextView(this);
        logo.setText("YOUSIVAR – Ω");
        logo.setTextColor(white);
        logo.setTextSize(30);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo);

        TextView subtitle = new TextView(this);
        subtitle.setText("BEYOND INTELLIGENCE. BEYOND LIMITS.");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 12, 0, 32);
        root.addView(subtitle);

        addSection(root, "لوحة التحكم", "مرحباً بك في YOUSIVAR Termux Jobs");

        addApp(root, "GitHub", "https://github.com/S-YS-10/Termux-Job-s-Ys");
        addApp(root, "ChatGPT", "https://chatgpt.com/");
        addApp(root, "Google Gemini", "https://gemini.google.com/");
        addApp(root, "Claude AI", "https://claude.ai/");
        addApp(root, "Cloudflare", "https://dash.cloudflare.com/");
        addApp(root, "Railway", "https://railway.com/");
        addApp(root, "Neon Database", "https://console.neon.tech/");
        addApp(root, "VS Code", "https://vscode.dev/");

        TextView footer = new TextView(this);
        footer.setText("YOUSIVAR • Android Edition • 1.0.0");
        footer.setTextColor(Color.GRAY);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 32, 0, 8);
        root.addView(footer);

        scroll.addView(root);
        setContentView(scroll);
    }

    private void addSection(LinearLayout root, String title, String description) {
        TextView section = new TextView(this);
        section.setText(title + "\n" + description);
        section.setTextColor(white);
        section.setTextSize(17);
        section.setPadding(16, 20, 16, 20);
        section.setBackgroundColor(panel);
        root.addView(section);
    }

    private void addApp(LinearLayout root, String name, String url) {
        TextView button = new TextView(this);
        button.setText("  " + name + "     ↗");
        button.setTextColor(white);
        button.setTextSize(16);
        button.setGravity(Gravity.CENTER_VERTICAL);
        button.setPadding(20, 20, 20, 20);
        button.setBackgroundColor(panel);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        params.setMargins(0, 12, 0, 0);
        root.addView(button, params);

        button.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });
    }
}
