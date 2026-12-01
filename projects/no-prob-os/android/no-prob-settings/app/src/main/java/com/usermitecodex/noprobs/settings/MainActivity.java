
package com.usermitecodex.noprobs.settings;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public final class MainActivity extends Activity {
    private static final int BG = 0xFF0C0C0E;
    private static final int CARD = 0xFF1E1E20;
    private static final int MUTED = 0xFFA0A0A8;

    private int lang = 1;
    private boolean inSection = false;

    private final String[][] words = {
        {"NO PROB","SETTINGS","Интернет и подключения","Экран","Батарея","Производительность","Персонализация","Система",
         "Wi-Fi","Bluetooth","DNS","VPN","Другие подключения","Яркость","Тайм-аут экрана","Информация о батарее",
         "Информация об устройстве","Режимы производительности","Диагностика","Язык приложения","Внешний вид",
         "Информация о системе","Обновление Android","COMING SOON","Назад","Отмена","Выберите язык",
         "Производитель","Модель","Устройство","Версия Android","Уровень API","Сборка прошивки","Ядро Linux",
         "Архитектура","Аппаратная платформа","Оперативная память","Хранилище","Всего","Свободно","Занято",
         "Уровень заряда","Температура","Состояние","Нет данных","Открыть настройки","Системные настройки",
         "Разрешите приложению изменять системные настройки для регулировки яркости.",
         "Разрешить","Яркость экрана","Сохранить","Данные устройства получены из Android.",
         "USER FIRST • USERMITE CODEX","EXTREME • 0.1.0 RELEASE","Информация об устройстве",
         "Настройки Wi-Fi","Настройки Bluetooth","Настройки VPN","Настройки DNS","Настройки подключения",
         "Оформление","Светлая тема","Тёмная тема","Параметр доступен через Android.",
         "15 секунд","30 секунд","1 минута","2 минуты","5 минут","10 минут","Хорошее","ОК",
         "Wi-Fi, Bluetooth, DNS и VPN","Яркость и тайм-аут экрана","Заряд, температура и состояние батареи",
         "Сведения об аппаратной платформе и памяти","Язык и оформление","Информация об устройстве и хранилище"},
        {"NO PROB","SETTINGS","Internet & connections","Display","Battery","Performance","Personalisation","System",
         "Wi-Fi","Bluetooth","DNS","VPN","Other connections","Brightness","Screen timeout","Battery information",
         "Device information","Performance modes","Diagnostics","App language","Appearance",
         "System information","Android version update","COMING SOON","Back","Cancel","Choose language",
         "Manufacturer","Model","Device","Android version","API level","Build number","Linux kernel",
         "Architecture","Hardware platform","RAM","Storage","Total","Free","Used",
         "Battery level","Temperature","Health","Unavailable","Open settings","System settings",
         "Allow this app to modify system settings to change brightness.",
         "Allow","Screen brightness","Save","Device data is read from Android.",
         "USER FIRST • USERMITE CODEX","EXTREME • 0.1.0 RELEASE","Device information",
         "Wi-Fi settings","Bluetooth settings","VPN settings","DNS settings","Connection settings",
         "Appearance","Light theme","Dark theme","This option is provided by Android.",
         "15 seconds","30 seconds","1 minute","2 minutes","5 minutes","10 minutes","Good","OK",
         "Wi-Fi, Bluetooth, DNS and VPN","Brightness and screen timeout","Battery level, temperature and health",
         "Hardware and memory information","Language and appearance","Device and storage information"},
        {"NO PROB","设置","网络与连接","显示","电池","性能","个性化","系统",
         "Wi-Fi","蓝牙","DNS","VPN","其他连接","亮度","屏幕超时","电池信息",
         "设备信息","性能模式","诊断","应用语言","外观",
         "系统信息","Android 版本更新","即将推出","返回","取消","选择语言",
         "制造商","型号","设备","Android 版本","API 级别","固件版本","Linux 内核",
         "架构","硬件平台","运行内存","存储空间","总计","可用","已用",
         "电池电量","温度","健康状态","不可用","打开设置","系统设置",
         "请允许应用修改系统设置以调整亮度。",
         "允许","屏幕亮度","保存","设备数据来自 Android 系统。",
         "USER FIRST • USERMITE CODEX","EXTREME • 0.1.0 RELEASE","设备信息",
         "Wi-Fi 设置","蓝牙设置","VPN 设置","DNS 设置","连接设置",
         "外观","浅色主题","深色主题","此选项由 Android 提供。",
         "15 秒","30 秒","1 分钟","2 分钟","5 分钟","10 分钟","良好","确定",
         "Wi-Fi、蓝牙、DNS 和 VPN","亮度和屏幕超时","电池电量、温度和状态",
         "硬件平台和内存信息","语言和外观","设备和存储信息"},
        {"NO PROB","EINSTELLUNGEN","Internet & Verbindungen","Anzeige","Akku","Leistung","Personalisierung","System",
         "Wi-Fi","Bluetooth","DNS","VPN","Weitere Verbindungen","Helligkeit","Bildschirm-Timeout","Akkuinformationen",
         "Geräteinformationen","Leistungsmodi","Diagnose","App-Sprache","Darstellung",
         "Systeminformationen","Android-Version aktualisieren","DEMNÄCHST","Zurück","Abbrechen","Sprache wählen",
         "Hersteller","Modell","Gerät","Android-Version","API-Level","Build-Nummer","Linux-Kernel",
         "Architektur","Hardwareplattform","RAM","Speicher","Gesamt","Frei","Belegt",
         "Akkustand","Temperatur","Zustand","Nicht verfügbar","Einstellungen öffnen","Systemeinstellungen",
         "Erlaube dieser App, Systemeinstellungen zu ändern, um die Helligkeit anzupassen.",
         "Erlauben","Bildschirmhelligkeit","Speichern","Gerätedaten werden von Android gelesen.",
         "USER FIRST • USERMITE CODEX","EXTREME • 0.1.0 RELEASE","Geräteinformationen",
         "WLAN-Einstellungen","Bluetooth-Einstellungen","VPN-Einstellungen","DNS-Einstellungen","Verbindungseinstellungen",
         "Darstellung","Helles Design","Dunkles Design","Diese Option wird von Android bereitgestellt.",
         "15 Sekunden","30 Sekunden","1 Minute","2 Minuten","5 Minuten","10 Minuten","Gut","OK",
         "WLAN, Bluetooth, DNS und VPN","Helligkeit und Bildschirm-Timeout","Akkustand, Temperatur und Zustand",
         "Hardwareplattform und Speicherinformationen","Sprache und Darstellung","Geräte- und Speicherinformationen"}
    };

    private String t(int i) {
        return words[lang][i];
    }

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView label(String s, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(s);
        v.setTextSize(size);
        v.setTextColor(color);

        if (bold) {
            v.setTypeface(
                    android.graphics.Typeface.DEFAULT,
                    android.graphics.Typeface.BOLD
            );
        }

        return v;
    }

    private LinearLayout root() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(20), dp(26), dp(20), dp(24));
        l.setBackgroundColor(BG);
        return l;
    }

    private void card(
            LinearLayout parent,
            String title,
            String subtitle,
            Runnable click
    ) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dp(17), dp(15), dp(17), dp(15));
        c.setBackgroundColor(CARD);

        c.addView(label(title, 16, 0xFFFFFFFF, true));

        if (subtitle != null && !subtitle.isEmpty()) {
            TextView sub = label(subtitle, 12, MUTED, false);
            sub.setPadding(0, dp(5), 0, 0);
            c.addView(sub);
        }

        if (click != null) {
            c.setClickable(true);
            c.setFocusable(true);
            c.setOnClickListener(v -> click.run());
        }

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(10);

        parent.addView(c, params);
    }

    private void showPage(LinearLayout content) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);
        scroll.addView(
                content,
                new ScrollView.LayoutParams(-1, -2)
        );
        setContentView(scroll);
    }

    private void openSettings(String action) {
        try {
            startActivity(new Intent(action));
        } catch (Exception e) {
            toast(t(45));
        }
    }

    private void toast(String message) {
        Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    private void showHome() {
        inSection = false;

        LinearLayout p = root();

        p.addView(label(t(0), 30, 0xFFFFFFFF, true));
        p.addView(label(t(1), 13, MUTED, true));

        TextView version = label(t(53), 11, MUTED, false);
        version.setPadding(0, dp(8), 0, dp(22));
        p.addView(version);

        String[] subtitles = {
                t(72),
                t(73),
                t(74),
                t(75),
                t(76),
                t(77)
        };

        for (int i = 0; i < 6; i++) {
            final int section = i;
            card(
                    p,
                    t(2 + i),
                    subtitles[i],
                    () -> showSection(section)
            );
        }

        TextView footer = label(t(52), 10, MUTED, true);
        footer.setGravity(Gravity.CENTER);
        p.addView(footer);

        showPage(p);
    }

    private void backHeader(LinearLayout p) {
        TextView back = label(
                "‹  " + t(24),
                14,
                0xFFFFFFFF,
                true
        );

        back.setPadding(0, 0, 0, dp(22));
        back.setOnClickListener(v -> showHome());
        p.addView(back);
    }

    private void showSection(int n) {
        inSection = true;

        LinearLayout p = root();
        backHeader(p);

        p.addView(label(t(1), 12, MUTED, true));

        TextView heading = label(
                t(2 + n),
                25,
                0xFFFFFFFF,
                true
        );

        heading.setPadding(0, dp(9), 0, dp(20));
        p.addView(heading);

        if (n == 0) {
            card(
                    p, t(8), t(55),
                    () -> openSettings(Settings.ACTION_WIFI_SETTINGS)
            );

            card(
                    p, t(9), t(56),
                    () -> openSettings(Settings.ACTION_BLUETOOTH_SETTINGS)
            );

            card(
                    p, t(10), t(58),
                    () -> openSettings(Settings.ACTION_WIRELESS_SETTINGS)
            );

            card(
                    p, t(11), t(57),
                    () -> openSettings(Settings.ACTION_VPN_SETTINGS)
            );

            card(
                    p, t(12), t(59),
                    () -> openSettings(Settings.ACTION_WIRELESS_SETTINGS)
            );

        } else if (n == 1) {
            card(
                    p, t(13), t(49),
                    this::brightnessDialog
            );

            card(
                    p, t(14), "",
                    this::timeoutDialog
            );

            card(
                    p, t(20), t(63),
                    this::appearanceDialog
            );

        } else if (n == 2) {
            card(
                    p, t(15), batteryInfo(),
                    () -> showInfoDialog(t(15), batteryInfo())
            );

        } else if (n == 3) {
            card(
                    p, t(16), t(51),
                    () -> showInfoDialog(t(16), deviceInfo())
            );

            card(
                    p, t(17), t(46),
                    () -> openSettings(Settings.ACTION_BATTERY_SAVER_SETTINGS)
            );

            card(
                    p, t(18), memoryInfo(),
                    () -> showInfoDialog(t(18), memoryInfo())
            );

        } else if (n == 4) {
            card(
                    p, t(19), languageName(),
                    this::languageDialog
            );

            card(
                    p, t(20), t(63),
                    this::appearanceDialog
            );

        } else {
            card(
                    p, t(21), deviceInfo(),
                    () -> showInfoDialog(t(21), deviceInfo())
            );

            card(p, t(22), t(23), null);

            card(
                    p, t(37), storageInfo(),
                    () -> showInfoDialog(t(37), storageInfo())
            );

            card(
                    p, t(16), deviceInfo(),
                    () -> showInfoDialog(t(16), deviceInfo())
            );
        }

        showPage(p);
    }

    private void showInfoDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(t(71), null)
                .show();
    }

    private void brightnessDialog() {
        if (!Settings.System.canWrite(this)) {
            new AlertDialog.Builder(this)
                    .setTitle(t(13))
                    .setMessage(t(47))
                    .setPositiveButton(t(48), (dialog, which) -> {
                        Intent intent = new Intent(
                                Settings.ACTION_MANAGE_WRITE_SETTINGS,
                                Uri.parse("package:" + getPackageName())
                        );
                        startActivity(intent);
                    })
                    .setNegativeButton(t(25), null)
                    .show();

            return;
        }

        int current = 128;

        try {
            current = Settings.System.getInt(
                    getContentResolver(),
                    Settings.System.SCREEN_BRIGHTNESS
            );
        } catch (Exception ignored) {
        }

        SeekBar seek = new SeekBar(this);
        seek.setMax(255);
        seek.setProgress(current);

        LinearLayout box = new LinearLayout(this);
        box.setPadding(dp(20), dp(12), dp(20), dp(4));
        box.addView(seek);

        new AlertDialog.Builder(this)
                .setTitle(t(49))
                .setView(box)
                .setPositiveButton(t(50), (dialog, which) -> {
                    try {
                        Settings.System.putInt(
                                getContentResolver(),
                                Settings.System.SCREEN_BRIGHTNESS,
                                seek.getProgress()
                        );
                    } catch (Exception e) {
                        toast(t(45));
                    }
                })
                .setNegativeButton(t(25), null)
                .show();
    }

    private void timeoutDialog() {
        String[] labels = {
                t(64),
                t(65),
                t(66),
                t(67),
                t(68),
                t(69)
        };

        int[] values = {
                15000,
                30000,
                60000,
                120000,
                300000,
                600000
        };

        new AlertDialog.Builder(this)
                .setTitle(t(14))
                .setItems(labels, (dialog, which) -> {
                    if (!Settings.System.canWrite(this)) {
                        Intent intent = new Intent(
                                Settings.ACTION_MANAGE_WRITE_SETTINGS,
                                Uri.parse("package:" + getPackageName())
                        );
                        startActivity(intent);
                        return;
                    }

                    try {
                        Settings.System.putInt(
                                getContentResolver(),
                                Settings.System.SCREEN_OFF_TIMEOUT,
                                values[which]
                        );
                    } catch (Exception e) {
                        toast(t(45));
                    }
                })
                .setNegativeButton(t(25), null)
                .show();
    }

    private void languageDialog() {
        String[] names = {
                "Русский",
                "English",
                "简体中文",
                "Deutsch"
        };

        new AlertDialog.Builder(this)
                .setTitle(t(26))
                .setSingleChoiceItems(names, lang, (dialog, which) -> {
                    lang = which;

                    getPreferences(MODE_PRIVATE)
                            .edit()
                            .putInt("language", lang)
                            .apply();

                    dialog.dismiss();
                    showHome();
                })
                .setNegativeButton(t(25), null)
                .show();
    }

    private String languageName() {
        return new String[]{
                "Русский",
                "English",
                "简体中文",
                "Deutsch"
        }[lang];
    }

    private void appearanceDialog() {
        openSettings(Settings.ACTION_DISPLAY_SETTINGS);
    }

    private String deviceInfo() {
        String abi = Build.SUPPORTED_ABIS.length > 0
                ? Build.SUPPORTED_ABIS[0]
                : t(44);

        return t(27) + ": " + Build.MANUFACTURER + "\n" +
                t(28) + ": " + Build.MODEL + "\n" +
                t(29) + ": " + Build.DEVICE + "\n" +
                t(30) + ": " + Build.VERSION.RELEASE + "\n" +
                t(31) + ": " + Build.VERSION.SDK_INT + "\n" +
                t(32) + ": " + Build.DISPLAY + "\n" +
                t(33) + ": " + System.getProperty("os.version") + "\n" +
                t(34) + ": " + abi + "\n" +
                t(35) + ": " + Build.HARDWARE + "\n" +
                t(36) + ":\n" + memoryInfo();
    }

    private String memoryInfo() {
        android.app.ActivityManager.MemoryInfo info =
                new android.app.ActivityManager.MemoryInfo();

        android.app.ActivityManager manager =
                (android.app.ActivityManager)
                        getSystemService(ACTIVITY_SERVICE);

        manager.getMemoryInfo(info);

        long total = info.totalMem;
        long free = info.availMem;

        return t(38) + ": " + formatBytes(total) + "\n" +
                t(39) + ": " + formatBytes(free) + "\n" +
                t(40) + ": " + formatBytes(total - free);
    }

    private String storageInfo() {
        android.os.StatFs stat =
                new android.os.StatFs(
                        getFilesDir().getAbsolutePath()
                );

        long total = stat.getTotalBytes();
        long free = stat.getAvailableBytes();

        return t(38) + ": " + formatBytes(total) + "\n" +
                t(39) + ": " + formatBytes(free) + "\n" +
                t(40) + ": " + formatBytes(total - free);
    }

    private String formatBytes(long bytes) {
        if (bytes < 0) {
            bytes = 0;
        }

        double value = bytes;
        String unit = "B";

        if (value >= 1024) {
            value /= 1024;
            unit = "KB";
        }

        if (value >= 1024) {
            value /= 1024;
            unit = "MB";
        }

        if (value >= 1024) {
            value /= 1024;
            unit = "GB";
        }

        return String.format(Locale.US, "%.2f %s", value, unit);
    }

    private String batteryInfo() {
        Intent battery = registerReceiver(
                null,
                new IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        );

        if (battery == null) {
            return t(44);
        }

        int level = battery.getIntExtra(
                BatteryManager.EXTRA_LEVEL, -1
        );

        int scale = battery.getIntExtra(
                BatteryManager.EXTRA_SCALE, 100
        );

        int temperature = battery.getIntExtra(
                    private String batteryInfo() {
        Intent battery = registerReceiver(
                null,
                new IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        );

        if (battery == null) {
            return t(44);
        }

        int level = battery.getIntExtra(
                BatteryManager.EXTRA_LEVEL, -1
        );

        int scale = battery.getIntExtra(
                BatteryManager.EXTRA_SCALE, 100
        );

        int temperature = battery.getIntExtra(
                BatteryManager.EXTRA_TEMPERATURE, -1
        );

        int health = battery.getIntExtra(
                BatteryManager.EXTRA_HEALTH, 0
        );

        String status =
                health == BatteryManager.BATTERY_HEALTH_GOOD
                        ? t(70)
                        : t(44);

        return t(41) + ": " +
                (level >= 0
                        ? (level * 100 / Math.max(scale, 1)) + "%"
                        : t(44)) +
                "\n" + t(42) + ": " +
                (temperature >= 0
                        ? String.format(
                                Locale.US,
                                "%.1f °C",
                                temperature / 10.0
                        )
                        : t(44)) +
                "\n" + t(43) + ": " + status;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        lang = getPreferences(MODE_PRIVATE)
                .getInt("language", 1);

        if (lang < 0 || lang >= words.length) {
            lang = 1;
        }

        showHome();
    }

    @Override
    public void onBackPressed() {
        if (inSection) {
            showHome();
        } else {
            super.onBackPressed();
        }
    }
}