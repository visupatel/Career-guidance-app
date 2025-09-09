package com.example.careerguidanceapp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.InputStream;

public class EditProfileActivity extends AppCompatActivity {

    private ImageView imgEditAvatar;
    private Button btnChangePhoto, btnSave;

    private EditText etName, etEmail, etPhone, etHeadline, etLocation, etWebsite, etAbout, etInterests;

    private SharedPreferences prefs;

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

    private Uri selectedPhotoUri = null;

    private final ActivityResultLauncher<Intent> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        selectedPhotoUri = uri;
                        try {
                            InputStream is = getContentResolver().openInputStream(uri);
                            imgEditAvatar.setImageBitmap(BitmapFactory.decodeStream(is));
                            if (is != null) is.close();
                        } catch (Exception e) {
                            Toast.makeText(this, "Unable to load image", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);

        imgEditAvatar = findViewById(R.id.imgEditAvatar);
        btnChangePhoto = findViewById(R.id.btnChangePhoto);
        btnSave = findViewById(R.id.btnSaveProfile);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etHeadline = findViewById(R.id.etHeadline);
        etLocation = findViewById(R.id.etLocation);
        etWebsite = findViewById(R.id.etWebsite);
        etAbout = findViewById(R.id.etAbout);
        etInterests = findViewById(R.id.etInterests);

        // Pre-fill from prefs
        etName.setText(prefs.getString(K_NAME, ""));
        etEmail.setText(prefs.getString(K_EMAIL, ""));
        etPhone.setText(prefs.getString(K_PHONE, ""));
        etHeadline.setText(prefs.getString(K_HEADLINE, ""));
        etLocation.setText(prefs.getString(K_LOCATION, ""));
        etWebsite.setText(prefs.getString(K_WEBSITE, ""));
        etAbout.setText(prefs.getString(K_ABOUT, ""));
        etInterests.setText(prefs.getString(K_INTERESTS, ""));

        String photoUri = prefs.getString(K_PHOTO_URI, "");
        if (photoUri != null && !photoUri.isEmpty()) {
            imgEditAvatar.setImageURI(Uri.parse(photoUri));
            selectedPhotoUri = Uri.parse(photoUri);
        } else {
            imgEditAvatar.setImageResource(getApplicationInfo().icon);
        }

        btnChangePhoto.setOnClickListener(v -> openImagePicker());
        btnSave.setOnClickListener(v -> saveProfile());
    }

    private void openImagePicker() {
        Intent pick = new Intent(Intent.ACTION_GET_CONTENT);
        pick.setType("image/*");
        pickImageLauncher.launch(Intent.createChooser(pick, "Select Profile Photo"));
    }

    private void saveProfile() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Name, Email & Phone are required", Toast.LENGTH_SHORT).show();
            return;
        }

        prefs.edit()
                .putString(K_NAME, name)
                .putString(K_EMAIL, email)
                .putString(K_PHONE, phone)
                .putString(K_HEADLINE, etHeadline.getText().toString().trim())
                .putString(K_LOCATION, etLocation.getText().toString().trim())
                .putString(K_WEBSITE, etWebsite.getText().toString().trim())
                .putString(K_ABOUT, etAbout.getText().toString().trim())
                .putString(K_INTERESTS, etInterests.getText().toString().trim())
                .putString(K_PHOTO_URI, selectedPhotoUri != null ? selectedPhotoUri.toString() : "")
                .apply();

        Toast.makeText(this, "Profile updated", Toast.LENGTH_SHORT).show();
        finish();
    }
}
