package app.revanced.extension.tiktok.settings;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import app.revanced.extension.shared.settings.BooleanSetting;

/** Меню ReTok в стиле Material Design 3. */
@SuppressWarnings({"deprecation", "UseSwitchCompatOrMaterialCode"})
final class ReTokMenu {
    private static final int BG = 0xFF141218, CARD = 0xFF211F26, TEXT = 0xFFE6E0E9, SUB = 0xFFCAC4D0;

    private final Activity activity;
    private final LinearLayout root;
    private final int accent;

    private ReTokMenu(Activity activity) {
        this.activity = activity;
        // Material You: цвет берётся из обоев на Android 12+.
        accent = Build.VERSION.SDK_INT >= 31
                ? activity.getColor(android.R.color.system_accent1_200) : 0xFFD0BCFF;
        root = new LinearLayout(activity);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(24), dp(16), dp(32));
    }

    static View create(Activity activity) {
        ReTokMenu m = new ReTokMenu(activity);
        m.build();
        ScrollView scroll = new ScrollView(activity);
        scroll.setBackgroundColor(BG);
        scroll.setFillViewport(true);
        scroll.addView(m.root);
        return scroll;
    }

    private void build() {
        TextView title = text("ReTok", 36, accent);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(title);
        TextView hint = text("Изменения применятся после перезапуска", 13, SUB);
        hint.setGravity(Gravity.CENTER);
        root.addView(hint);

        if (SettingsStatus.feedFilterEnabled) {
            LinearLayout feed = card("Лента");
            toggle(feed, "Убрать рекламу", Settings.REMOVE_ADS);
            toggle(feed, "Скрыть стримы", Settings.HIDE_LIVE);
            toggle(feed, "Скрыть TikTok Shop", Settings.HIDE_SHOP);
            toggle(feed, "Скрыть истории", Settings.HIDE_STORY);
            toggle(feed, "Скрыть фото-посты", Settings.HIDE_IMAGE);
        }
        if (SettingsStatus.simSpoofEnabled) {
            LinearLayout region = card("Регион");
            toggle(region, "Подмена региона", Settings.SIM_SPOOF);
            region(region, "США", "us", "310260", "T-Mobile");
            region(region, "Япония", "jp", "44010", "NTT DOCOMO");
            region(region, "Германия", "de", "26201", "Telekom.de");
            region(region, "Финляндия", "fi", "24491", "Telia");
            region(region, "Казахстан", "kz", "40101", "Beeline KZ");
        }
        if (SettingsStatus.downloadEnabled) {
            LinearLayout down = card("Скачивание");
            toggle(down, "Без водяного знака", Settings.DOWNLOAD_WATERMARK);
        }
        LinearLayout about = card("О моде");
        row(about, "Канал в Telegram", v -> activity.startActivity(
                new Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/retoknews"))));
        row(about, "Основа: патчи kroune и ReVanced (GPL-3.0)", v -> activity.startActivity(
                new Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/Lolik612/ReTok"))));
    }

    private LinearLayout card(String name) {
        TextView header = text(name, 14, accent);
        header.setPadding(dp(12), dp(24), 0, dp(8));
        root.addView(header);
        LinearLayout card = new LinearLayout(activity);
        card.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(CARD);
        shape.setCornerRadius(dp(24));
        card.setBackground(shape);
        card.setPadding(dp(20), dp(8), dp(20), dp(8));
        root.addView(card);
        return card;
    }

    private void toggle(LinearLayout card, String name, BooleanSetting setting) {
        Switch view = new Switch(activity);
        view.setText(name);
        view.setTextColor(TEXT);
        view.setTextSize(16);
        view.setPadding(0, dp(14), 0, dp(14));
        view.setChecked(setting.get());
        view.setOnCheckedChangeListener((button, checked) -> setting.save(checked));
        card.addView(view);
    }

    private void region(LinearLayout card, String name, String iso, String mccMnc, String operator) {
        row(card, name, v -> {
            Settings.SIM_SPOOF_ISO.save(iso);
            Settings.SIMSPOOF_MCCMNC.save(mccMnc);
            Settings.SIMSPOOF_OP_NAME.save(operator);
            Toast.makeText(activity, "Регион: " + name + ". Перезапусти TikTok", Toast.LENGTH_SHORT).show();
        });
    }

    private void row(LinearLayout card, String name, View.OnClickListener click) {
        TextView view = text(name, 16, TEXT);
        view.setPadding(0, dp(14), 0, dp(14));
        view.setOnClickListener(click);
        card.addView(view);
    }

    private TextView text(String value, int size, int color) {
        TextView view = new TextView(activity);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }

    private int dp(int value) {
        return Math.round(value * activity.getResources().getDisplayMetrics().density);
    }
}
