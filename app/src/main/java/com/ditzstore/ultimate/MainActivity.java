package com.ditzstore.ultimate;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String GAME_PACKAGE = "com.MariBerkembang.DragBike201mSunmori";
    private static final int PICK_AUDIO = 41;

    private TextView gameStatus;
    private TextView soundStatus;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);

        gameStatus = findViewById(R.id.gameStatus);
        soundStatus = findViewById(R.id.soundStatus);

        Button launch = findViewById(R.id.launchButton);
        Button importSound = findViewById(R.id.importSoundButton);

        refreshGameStatus();
        launch.setOnClickListener(view -> launchGame());
        importSound.setOnClickListener(view -> pickSound());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gameStatus != null) refreshGameStatus();
    }

    private void refreshGameStatus() {
        try {
            PackageInfo info;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                info = getPackageManager().getPackageInfo(
                    GAME_PACKAGE,
                    PackageManager.PackageInfoFlags.of(0)
                );
            } else {
                info = getPackageManager().getPackageInfo(GAME_PACKAGE, 0);
            }

            String version = info.versionName == null ? "tidak diketahui" : info.versionName;
            gameStatus.setText(
                "Drag Bike 201m Sunmori terdeteksi. Versi terpasang: " + version
                + ". Status mod: companion mode, tanpa injeksi atau perubahan aset game."
            );
        } catch (PackageManager.NameNotFoundException exception) {
            gameStatus.setText(
                "Game belum terdeteksi. Instal Drag Bike 201m Sunmori dari Google Play."
            );
        }
    }

    private void launchGame() {
        Intent launchIntent = getPackageManager().getLaunchIntentForPackage(GAME_PACKAGE);
        if (launchIntent == null) {
            Toast.makeText(
                this,
                "Game belum terpasang atau tidak menyediakan launcher.",
                Toast.LENGTH_LONG
            ).show();
            refreshGameStatus();
            return;
        }

        try {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(launchIntent);
        } catch (RuntimeException exception) {
            Toast.makeText(this, "Game tidak bisa dibuka dari perangkat ini.", Toast.LENGTH_LONG).show();
        }
    }

    private void pickSound() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("audio/*");
        startActivityForResult(intent, PICK_AUDIO);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode != PICK_AUDIO || resultCode != RESULT_OK || data == null) return;

        Uri uri = data.getData();
        if (uri == null) return;

        try {
            getContentResolver().takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            );
        } catch (SecurityException ignored) {
            // Some document providers do not grant persistable permissions.
        }

        String displayName = uri.getLastPathSegment();
        soundStatus.setText(
            "File dipilih: " + (displayName == null ? "Audio tersimpan" : displayName)
            + "\nDisimpan sebagai referensi library aplikasi. Belum diterapkan ke game."
        );
        Toast.makeText(this, "Referensi audio ditambahkan.", Toast.LENGTH_SHORT).show();
    }
}
