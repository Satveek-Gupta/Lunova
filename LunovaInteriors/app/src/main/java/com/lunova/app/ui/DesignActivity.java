package com.lunova.app.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.android.material.chip.Chip;
import com.lunova.app.databinding.ActivityDesignBinding;
import com.lunova.app.models.DesignGenerateRequest;
import com.lunova.app.models.DesignGenerateResponse;
import com.lunova.app.network.ApiClient;
import com.lunova.app.network.ApiService;
import com.lunova.app.utils.ImageUploadHelper;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DesignActivity extends AppCompatActivity {

    private ActivityDesignBinding binding;
    private Uri selectedImageUri = null;

    private final ActivityResultLauncher<String> selectImageLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    binding.ivPreview.setVisibility(View.VISIBLE);
                    Glide.with(this).load(uri).into(binding.ivPreview);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDesignBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupRoomTypeDropdown();
        setupBudgetControls();
        setupClickListeners();
    }

    private void setupRoomTypeDropdown() {
        String[] roomTypes = new String[] {"Bedroom", "Living Room", "Kitchen", "Bathroom", "Office"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                roomTypes
        );
        binding.actvRoomType.setAdapter(adapter);
    }

    private void setupBudgetControls() {
        binding.sliderBudget.addOnChangeListener((slider, value, fromUser) -> {
            if (fromUser) {
                binding.etBudget.setText(String.valueOf((int) value));
            }
        });
    }

    private void setupClickListeners() {
        binding.btnUploadImage.setOnClickListener(v -> selectImageLauncher.launch("image/*"));
        binding.btnSubmitRequest.setOnClickListener(v -> submitForm());
    }

    private void submitForm() {
        com.lunova.app.utils.SubscriptionManager subManager = new com.lunova.app.utils.SubscriptionManager(this);
        if (!subManager.canGenerateDesign()) {
            Toast.makeText(this, "Monthly free limit reached! Upgrade to Pro.", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, SubscriptionActivity.class));
            return;
        }

        if (selectedImageUri == null) {
            Toast.makeText(this, "Please select an image first", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (!validateInputs()) return;

        showLoading("Uploading initial image...");

        ImageUploadHelper.uploadImage(this, selectedImageUri, new ImageUploadHelper.UploadCallback() {
            @Override
            public void onSuccess(String finalUrl) {
                // Successfully uploaded image to S3, now call AI Generation Backend
                binding.tvLoadingStatus.setText("Generating your dream room...");
                generateDesign(finalUrl);
            }

            @Override
            public void onError(String error) {
                hideLoading();
                Toast.makeText(DesignActivity.this, "Upload Error: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void generateDesign(String imageUrl) {
        String roomType = binding.actvRoomType.getText().toString();
        
        int selectedChipId = binding.cgStyles.getCheckedChipId();
        String style = "";
        if (selectedChipId != View.NO_ID) {
            Chip selectedChip = findViewById(selectedChipId);
            style = selectedChip.getText().toString();
        }

        String colorHex = binding.etColorHex.getText().toString().trim();
        double budget = Double.parseDouble(binding.etBudget.getText().toString().trim());
        String description = binding.etDescription.getText().toString().trim();

        DesignGenerateRequest request = new DesignGenerateRequest(
            imageUrl, roomType, style, colorHex, budget, description
        );

        ApiService api = ApiClient.getClient(this).create(ApiService.class);
        api.generateDesign(request).enqueue(new Callback<DesignGenerateResponse>() {
            @Override
            public void onResponse(Call<DesignGenerateResponse> call, Response<DesignGenerateResponse> response) {
                hideLoading();
                if (response.isSuccessful() && response.body() != null) {
                    com.lunova.app.utils.SubscriptionManager m = new com.lunova.app.utils.SubscriptionManager(DesignActivity.this);
                    m.incrementDesignCount();
                    
                    Intent intent = new Intent(DesignActivity.this, ResultActivity.class);
                    intent.putExtra("design_result", response.body());
                    startActivity(intent);
                } else {
                    Toast.makeText(DesignActivity.this, "AI Generation failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DesignGenerateResponse> call, Throwable t) {
                hideLoading();
                Toast.makeText(DesignActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void showLoading(String message) {
        binding.loadingOverlay.setVisibility(View.VISIBLE);
        binding.tvLoadingStatus.setText(message);
        binding.btnSubmitRequest.setEnabled(false);
    }

    private void hideLoading() {
        binding.loadingOverlay.setVisibility(View.GONE);
        binding.btnSubmitRequest.setEnabled(true);
    }

    private boolean validateInputs() {
        String roomType = binding.actvRoomType.getText().toString();
        
        int selectedChipId = binding.cgStyles.getCheckedChipId();
        String style = "";
        if (selectedChipId != View.NO_ID) {
            Chip selectedChip = findViewById(selectedChipId);
            style = selectedChip.getText().toString();
        }

        String colorHex = binding.etColorHex.getText() != null ? binding.etColorHex.getText().toString().trim() : "";
        String budgetStr = binding.etBudget.getText() != null ? binding.etBudget.getText().toString().trim() : "";
        String description = binding.etDescription.getText() != null ? binding.etDescription.getText().toString().trim() : "";

        if (roomType.isEmpty()) {
            binding.actvRoomType.setError("Room type is required");
            return false;
        } else {
            binding.actvRoomType.setError(null);
        }

        if (style.isEmpty()) {
            Toast.makeText(this, "Please select a design style", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!colorHex.isEmpty() && !colorHex.matches("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$")) {
            binding.etColorHex.setError("Invalid hex color code");
            return false;
        } else {
            binding.etColorHex.setError(null);
        }

        if (budgetStr.isEmpty()) {
            binding.etBudget.setError("Budget is required");
            return false;
        }

        try {
            double budget = Double.parseDouble(budgetStr);
            if (budget <= 0) {
                binding.etBudget.setError("Budget must be positive");
                return false;
            } else {
                binding.etBudget.setError(null);
            }
        } catch (NumberFormatException e) {
            binding.etBudget.setError("Invalid budget amount");
            return false;
        }

        if (description.isEmpty()) {
            binding.etDescription.setError("Description is required");
            return false;
        } else {
            binding.etDescription.setError(null);
        }

        return true;
    }
}
