// SettingsDialogFragment.java
package com.example.projectflappybird;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

public class SettingsDialogFragment extends DialogFragment {

    private MainActivity mainActivity;
    private Button easy,medium,hard;






    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof MainActivity) {
            mainActivity = (MainActivity) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must be MainActivity");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate layout cho DialogFragment
        return inflater.inflate(R.layout.fragment_settings_dialog, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        Button closeButton = view.findViewById(R.id.button_close);
        Switch musicSwitch = view.findViewById(R.id.switch_background_music);
        Switch soundEffectsSwitch = view.findViewById(R.id.switch_sound_effects);
        easy = view.findViewById(R.id.btn_easy);
        medium = view.findViewById(R.id.btn_medium);
        hard = view.findViewById(R.id.btn_hard);
        easy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Pipe.setSpeed(5*Constants.SCREEN_WIDTH/1080);
            }
        });
        medium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Pipe.setSpeed(10*Constants.SCREEN_WIDTH/1080);

            }
        });

        hard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Pipe.setSpeed(25*Constants.SCREEN_WIDTH/1080);
            }
        });
        // Lấy SharedPreferences
        SharedPreferences sp = mainActivity.getSharedPreferences("gamesetting", Context.MODE_PRIVATE);

        // Lấy trạng thái ban đầu
        boolean isMusicOn = sp.getBoolean("music_enabled", true);
        boolean areSoundEffectsOn = sp.getBoolean("sound_effects_enabled", true);

        // Set trạng thái ban đầu cho các Switch
        musicSwitch.setChecked(isMusicOn);
        soundEffectsSwitch.setChecked(areSoundEffectsOn);

        // Xử lý sự kiện khi bật/tắt nhạc nền
        musicSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            mainActivity.toggleBackgroundMusic(isChecked); // Điều khiển nhạc nền
            SharedPreferences.Editor editor = sp.edit();
            editor.putBoolean("music_enabled", isChecked);
            editor.apply();
        });

        // Xử lý sự kiện khi bật/tắt âm thanh khi bấm
        soundEffectsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor editor = sp.edit();
            editor.putBoolean("sound_effects_enabled", isChecked);
            editor.apply();

            // Hiển thị thông báo
            String message = isChecked ? "Sound effects are ON" : "Sound effects are OFF";
            Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
        });

        // Đóng Dialog khi nhấn nút Close
        closeButton.setOnClickListener(v -> dismiss());

        // Đóng Dialog từ Toolbar
        toolbar.setNavigationIcon(android.R.drawable.ic_menu_close_clear_cancel);
        toolbar.setNavigationOnClickListener(v -> dismiss());

    }

    @Override
    public void onDismiss(@NonNull android.content.DialogInterface dialog) {
        super.onDismiss(dialog);
        if (mainActivity != null) {
            mainActivity.onSettingsDialogDismiss();
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        // Thiết lập kích thước cho DialogFragment
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }
    }

}
