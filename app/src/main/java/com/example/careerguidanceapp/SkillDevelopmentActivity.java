package com.example.careerguidanceapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SkillDevelopmentActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    SkillAdapter skillAdapter;
    List<Skill> skillList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skill_development);

        recyclerView = findViewById(R.id.recyclerViewSkills);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        skillList = new ArrayList<>();
        skillList.add(new Skill("Communication Skills", "Ability to convey information effectively.",
                Arrays.asList("HAnw168huqA&t", "vULoIGxBYA4","hE6I9apUvrk")));
        skillList.add(new Skill("Problem Solving", "Ability to analyze issues and find solutions.",
                Arrays.asList("AKciJ4nwFwQ", "hiqoCvPs_Jc&t")));
        skillList.add(new Skill("Time Management", "Manage time efficiently to meet deadlines.",
                Arrays.asList("TEnks7wOBKs", "HeAcRFIrKFY")));
        skillList.add(new Skill("Teamwork", "Work collaboratively with others to achieve goals.",
                Arrays.asList("YqCGiluUuw")));
        skillList.add(new Skill("Critical Thinking", "Analyze facts to form a judgment.",
                Arrays.asList("Bry8J78Awq0", "dItUGF8GdTw")));
        skillList.add(new Skill("Technical Skills", "Proficiency in relevant technical tools and platforms.",
                Arrays.asList("NTxBP4bFrBA", "bJzb-RuUcMU")));
        skillList.add(new Skill("Leadership", "Ability to lead and inspire a team.",
                Arrays.asList("eXDNkwIeOqA", "d3Z0Z5VQK2E")));
        skillList.add(new Skill("Adaptability", "Adjust to changing conditions and environments.",
                Arrays.asList("xJM_CQN8-ns", "6dluwVks444")));
        skillList.add(new Skill("Creativity", "Think outside the box and generate innovative ideas.",
                Arrays.asList("bEusrD8g-dM", "OfuSgnzH_Is")));
        skillList.add(new Skill("Networking", "Build relationships that can help your career growth.",
                Arrays.asList("5BesUAyNvFY", "EC1ut0gmspk")));

        skillAdapter = new SkillAdapter(this, skillList, skill -> {
            Intent intent = new Intent(SkillDevelopmentActivity.this, SkillDetailActivity.class);
            intent.putExtra(SkillDetailActivity.EXTRA_SKILL_NAME, skill.getName());
            intent.putExtra(SkillDetailActivity.EXTRA_SKILL_DESCRIPTION, skill.getDescription());
            intent.putStringArrayListExtra(SkillDetailActivity.EXTRA_SKILL_YOUTUBE_VIDEO_IDS, new ArrayList<>(skill.getYoutubeVideoIds()));
            startActivity(intent);
        });
        recyclerView.setAdapter(skillAdapter);
    }
}
