package com.example.careerguidanceapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageView imgAvatar;
    private TextView txtName, txtHeadline, txtEmail, txtPhone, txtLocation, txtWebsite, txtAbout, txtInterests;
    private TextView statSaved, statApplied, statTests;
    private Button btnEdit, btnLogout;

    private SharedPreferences prefs;

    // Keys
    private static final String PREFS = "profile_prefs";
    private static final String K_NAME = "name";
    private static final String K_EMAIL = "email";
    private static final String K_PHONE = "phone";
    private static final String K_HEADLINE = "headline";
    private static final String K_LOCATION = "location";
    private static final String K_WEBSITE = "website";
    private static final String K_ABOUT = "about";
    private static final String K_INTERESTS = "interests";
    private static final String K_PHOTO_URI = "photo_uri";

    // Optional stat keys (you can update these from other screens later)
    private static final String K_SAVED_COUNT = "stat_saved";
    private static final String K_APPLIED_COUNT = "stat_applied";
    private static final String K_TESTS_COUNT = "stat_tests";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);

        imgAvatar   = findViewById(R.id.imgAvatar);
        txtName     = findViewById(R.id.txtName);
        txtHeadline = findViewById(R.id.txtHeadline);
        txtEmail    = findViewById(R.id.txtEmail);
        txtPhone    = findViewById(R.id.txtPhone);
        txtLocation = findViewById(R.id.txtLocation);
        txtWebsite  = findViewById(R.id.txtWebsite);
        txtAbout    = findViewById(R.id.txtAbout);
        txtInterests= findViewById(R.id.txtInterests);

        statSaved   = findViewById(R.id.statSaved);
        statApplied = findViewById(R.id.statApplied);
        statTests   = findViewById(R.id.statTests);

        btnEdit     = findViewById(R.id.btnEditProfile);
        btnLogout   = findViewById(R.id.btnLogout);

        // Fill UI from prefs (or defaults for first run)
        loadProfile();

        // Tap email/phone/website rows to act
        txtEmail.setOnClickListener(v -> {
            String email = txtEmail.getText().toString().trim();
            if (!email.isEmpty() && !email.equals("-")) {
                Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
                startActivity(Intent.createChooser(i, "Send email"));
            }
        });

        txtPhone.setOnClickListener(v -> {
            String phone = txtPhone.getText().toString().trim();
            if (!phone.isEmpty() && !phone.equals("-")) {
                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
                startActivity(i);
            }
        });

        txtWebsite.setOnClickListener(v -> {
            String site = txtWebsite.getText().toString().trim();
            if (!site.isEmpty() && !site.equals("-")) {
                String url = site.startsWith("http") ? site : "https://" + site;
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            }
        });

        btnEdit.setOnClickListener(v ->
                startActivity(new Intent(ProfileActivity.this, EditProfileActivity.class))
        );

        btnLogout.setOnClickListener(v -> {
            // If you use FirebaseAuth, you can signOut() here.
            // FirebaseAuth.getInstance().signOut();

            // Clear local profile for demo
            prefs.edit().clear().apply();
            Toast.makeText(ProfileActivity.this, "Logged out", Toast.LENGTH_SHORT).show();

            try {
                startActivity(new Intent(ProfileActivity.this, LoginActivity.class));
            } catch (Exception e) {
                // If LoginActivity doesn't exist, just close the app stack
            }
            finishAffinity();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh in case user edited profile
        loadProfile();
    }

    private void loadProfile() {
        String name     = prefs.getString(K_NAME, "Your Name");
        String email    = prefs.getString(K_EMAIL, "you@example.com");
        String phone    = prefs.getString(K_PHONE, "+91 90000 00000");
        String headline = prefs.getString(K_HEADLINE, "Aspiring Software Engineer");
        String location = prefs.getString(K_LOCATION, "India");
        String website  = prefs.getString(K_WEBSITE, "example.com");
        String about    = prefs.getString(K_ABOUT, "Write a short bio about yourself...");
        String interests= prefs.getString(K_INTERESTS, "Java, Android, UI/UX");

        String photoUri = prefs.getString(K_PHOTO_URI, "");

        int saved   = prefs.getInt(K_SAVED_COUNT, 3);   // demo numbers
        int applied = prefs.getInt(K_APPLIED_COUNT, 1);
        int tests   = prefs.getInt(K_TESTS_COUNT, 2);

        txtName.setText(name);
        txtEmail.setText(emptyDash(email));
        txtPhone.setText(emptyDash(phone));
        txtHeadline.setText(emptyDash(headline));
        txtLocation.setText(emptyDash(location));
        txtWebsite.setText(emptyDash(website));
        txtAbout.setText(emptyDash(about));
        txtInterests.setText(emptyDash(interests));

        statSaved.setText(String.valueOf(saved));
        statApplied.setText(String.valueOf(applied));
        statTests.setText(String.valueOf(tests));

        if (photoUri != null && !photoUri.isEmpty()) {
            imgAvatar.setImageURI(Uri.parse(photoUri));
        } else {
            // Use your launcher round icon as default placeholder
            imgAvatar.setImageResource(getApplicationInfo().icon);
        }
    }

    private String emptyDash(String s) {
        return (s == null || s.trim().isEmpty()) ? "-" : s;
    }
}
