package com.lunova.app.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.lunova.app.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        binding.btnStartDesign.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(this, DesignActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        binding.tvManageSubscription.setOnClickListener(v -> {
            android.content.Intent subIntent = new android.content.Intent(this, SubscriptionActivity.class);
            startActivity(subIntent);
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        });
    }
}
