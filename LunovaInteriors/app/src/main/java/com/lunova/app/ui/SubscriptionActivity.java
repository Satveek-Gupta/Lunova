package com.lunova.app.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.lunova.app.databinding.ActivitySubscriptionBinding;
import com.lunova.app.utils.SubscriptionManager;

public class SubscriptionActivity extends AppCompatActivity {

    private ActivitySubscriptionBinding binding;
    private SubscriptionManager subscriptionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySubscriptionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        subscriptionManager = new SubscriptionManager(this);

        updateUIStatus();

        binding.btnUpgrade.setOnClickListener(v -> {
            // Hook up actual Stripe checkout SDK integration with backend
            Toast.makeText(this, "Stripe Checkout Initiating... (Mock Response)", Toast.LENGTH_LONG).show();
            
            // Assume successful verification hook updates manager state
            subscriptionManager.setProUser(true);
            updateUIStatus();
        });
    }

    private void updateUIStatus() {
        if (subscriptionManager.isProUser()) {
            binding.btnUpgrade.setText("Active Pro Subscription");
            binding.btnUpgrade.setEnabled(false);
            binding.cardPro.setStrokeColor(0xFF4CAF50); // Green bounds to mark success
            binding.cardPro.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFE8F5E9));
        } else {
            int remaining = subscriptionManager.getRemainingFreeDesigns();
            binding.btnUpgrade.setText("Upgrade to Pro via Stripe");
            binding.btnUpgrade.setEnabled(true);
            Toast.makeText(this, "Free designs remaining: " + remaining, Toast.LENGTH_SHORT).show();
        }
    }
}
