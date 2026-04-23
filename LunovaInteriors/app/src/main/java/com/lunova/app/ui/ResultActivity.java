package com.lunova.app.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.lunova.app.databinding.ActivityResultBinding;
import com.lunova.app.models.DesignGenerateResponse;

public class ResultActivity extends AppCompatActivity {

    private ActivityResultBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityResultBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getIntent().hasExtra("design_result")) {
            DesignGenerateResponse result = (DesignGenerateResponse) getIntent().getSerializableExtra("design_result");
            
            if (result != null) {
                // Load main generated image
                Glide.with(this).load(result.getGeneratedImageUrl()).into(binding.ivGeneratedImage);
                
                // Show AI Concept
                if (result.getConcept() != null) {
                    binding.tvConcept.setText(result.getConcept());
                }
            }
        }
    }
}
