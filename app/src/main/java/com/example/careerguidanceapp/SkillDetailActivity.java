package com.example.careerguidanceapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class SkillDetailActivity extends AppCompatActivity {

    public static final String EXTRA_SKILL_NAME = "skill_name";
    public static final String EXTRA_SKILL_DESCRIPTION = "skill_description";
    public static final String EXTRA_SKILL_YOUTUBE_VIDEO_IDS = "skill_youtube_video_ids";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skill_detail);

        TextView txtName = findViewById(R.id.txtSkillName);
        TextView txtDesc = findViewById(R.id.txtSkillDesc);
        LinearLayout videoContainer = findViewById(R.id.videoContainer);

        String name = getIntent().getStringExtra(EXTRA_SKILL_NAME);
        String desc = getIntent().getStringExtra(EXTRA_SKILL_DESCRIPTION);
        List<String> videoIds = getIntent().getStringArrayListExtra(EXTRA_SKILL_YOUTUBE_VIDEO_IDS);

        txtName.setText(name);
        txtDesc.setText(desc);

        if (videoIds != null && !videoIds.isEmpty()) {
            for (String videoId : videoIds) {
                Button btn = new Button(this);
                btn.setText("Watch Video");
                btn.setOnClickListener(v -> {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=" + videoId));
                    startActivity(intent);
                });
                videoContainer.addView(btn);
            }
        }
    }
}
