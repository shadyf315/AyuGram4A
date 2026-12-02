package com.quantumgram.antiskuka;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends Activity {
    private final Random random = new Random();
    private LinearLayout root;
    private TextView result;
    private final int bg = Color.rgb(14, 17, 28);
    private final int panel = Color.rgb(27, 32, 49);
    private final int accent = Color.rgb(139, 110, 255);
    private final String[] challenges = {
        "Изобрази робота 10 секунд 🤖", "Придумай новое слово и его значение",
        "Назови 5 вещей синего цвета", "Скажи скороговорку три раза",
        "Придумай название своей рок-группы", "Изобрази победу в замедленной съёмке",
        "Вспомни самый смешной мем", "Придумай суперспособность для кота",
        "Назови три вещи, которые поднимают настроение", "Сделай вид, что ведёшь прогноз погоды"
    };
    private final String[] choices = {"Пицца 🍕", "Бургер 🍔", "Суши 🍣", "Паста 🍝", "Тако 🌮", "Что-нибудь домашнее 🥘"};

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR ^ View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        build();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void build() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 24, 22, 18);
        root.setBackgroundColor(bg);
        setContentView(root);

        TextView brand = text("⚡ АНТИСКУКА", 27, Color.WHITE, true);
        root.addView(brand);
        TextView subtitle = text("Твой карманный генератор веселья", 14, 0xFF9CA5BD, false);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 5; sp.bottomMargin = 22; root.addView(subtitle, sp);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(18, 18, 18, 18);
        hero.setBackground(shape(panel, 24));
        TextView label = text("СЛУЧАЙНОЕ СОБЫТИЕ", 11, 0xFFB9ACFF, true);
        hero.addView(label);
        result = text("Ну что, развлекаемся? ✨", 22, Color.WHITE, true);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, -2);
        rp.topMargin = 14; rp.bottomMargin = 8; hero.addView(result, rp);
        TextView hint = text("Выбери режим ниже и нажми кнопку", 13, 0xFF9CA5BD, false);
        hero.addView(hint);
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, -2);
        hp.bottomMargin = 18; root.addView(hero, hp);

        addAction("🎲  Бросить кубик", "Выпало: " + (random.nextInt(6)+1) + " 🎲", 0);
        addAction("🪙  Подбросить монетку", random.nextBoolean() ? "Орёл! 🦅" : "Решка! 🌙", 1);
        addAction("🤔  Да или нет?", new String[]{"ДА! 🔥","НЕТ 🙅","Спроси позже ⏳","Однозначно! 😎","Есть сомнения 🤨"}[random.nextInt(5)], 2);
        addAction("🎯  Колесо выбора", choices[random.nextInt(choices.length)], 3);
        addAction("⚡  Случайное задание", challenges[random.nextInt(challenges.length)], 4);

        TextView footer = text("Работает офлайн • Без регистрации • Просто игра", 11, 0xFF727D98, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1, -2);
        fp.topMargin = 14; root.addView(footer, fp);
    }

    private void addAction(String title, final String unused, final int type) {
        Button b = new Button(this);
        b.setAllCaps(false);
        b.setText(title);
        b.setTextSize(15);
        b.setTextColor(Color.WHITE);
        b.setGravity(Gravity.CENTER_VERTICAL);
        b.setPadding(16, 4, 16, 4);
        b.setBackground(shape(panel, 18));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 56);
        p.bottomMargin = 9;
        root.addView(b, p);
        b.setOnClickListener(v -> {
            String value;
            switch(type) {
                case 0: value = "Выпало: " + (random.nextInt(6)+1) + " 🎲"; break;
                case 1: value = random.nextBoolean() ? "Орёл! 🦅" : "Решка! 🌙"; break;
                case 2: value = new String[]{"ДА! 🔥","НЕТ 🙅","Спроси позже ⏳","Однозначно! 😎","Есть сомнения 🤨"}[random.nextInt(5)]; break;
                case 3: value = choices[random.nextInt(choices.length)]; break;
                default: value = challenges[random.nextInt(challenges.length)];
            }
            result.setText(value);
            result.setScaleX(0.94f); result.setScaleY(0.94f);
            result.animate().scaleX(1f).scaleY(1f).setDuration(160).start();
        });
    }
}
