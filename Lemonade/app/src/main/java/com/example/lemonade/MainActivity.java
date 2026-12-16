package com.example.lemonade;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Constants for the 4 lemonade stages
    private static final int STATE_SELECT = 1;
    private static final int STATE_SQUEEZE = 2;
    private static final int STATE_DRINK = 3;
    private static final int STATE_RESTART = 4;

    // Keys for saving state across screen rotation
    private static final String KEY_CURRENT_STEP = "CURRENT_STEP";
    private static final String KEY_SQUEEZE_COUNT = "SQUEEZE_COUNT";

    // Current state variables
    private int currentStep = STATE_SELECT;
    private int squeezeCount = 0;

    // UI components
    private MaterialCardView cardLemonContainer;
    private ImageView imageLemonState;
    private TextView textActionInstruction;

    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Adjust top yellow header for system status bar insets
        View mainView = findViewById(R.id.main);
        View headerBar = findViewById(R.id.header_bar);
        ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            headerBar.setPadding(0, systemBars.top, 0, 0);
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI views
        cardLemonContainer = findViewById(R.id.card_lemon_container);
        imageLemonState = findViewById(R.id.image_lemon_state);
        textActionInstruction = findViewById(R.id.text_action_instruction);

        // Restore saved instance state after rotation
        if (savedInstanceState != null) {
            currentStep = savedInstanceState.getInt(KEY_CURRENT_STEP, STATE_SELECT);
            squeezeCount = savedInstanceState.getInt(KEY_SQUEEZE_COUNT, 0);
        }

        // Set click listener on the image card
        cardLemonContainer.setOnClickListener(v -> onLemonImageClicked());

        // Initial UI update
        updateUI();
    }

    /**
     * Handles tap events on the lemon image card according to the current stage.
     */
    private void onLemonImageClicked() {
        // Play subtle tap animation for smooth user interaction
        playTapAnimation();

        switch (currentStep) {
            case STATE_SELECT:
                // Move to squeeze stage and select a random squeeze count (between 2 and 5)
                currentStep = STATE_SQUEEZE;
                squeezeCount = random.nextInt(4) + 2;
                break;

            case STATE_SQUEEZE:
                // Decrement squeeze count on each tap
                squeezeCount--;
                if (squeezeCount <= 0) {
                    currentStep = STATE_DRINK;
                }
                break;

            case STATE_DRINK:
                // Move to empty glass stage
                currentStep = STATE_RESTART;
                squeezeCount = 0;
                break;

            case STATE_RESTART:
                // Cycle back to tree selection stage
                currentStep = STATE_SELECT;
                break;
        }

        updateUI();
    }

    /**
     * Updates image, text, and accessibility description based on currentStep.
     */
    private void updateUI() {
        switch (currentStep) {
            case STATE_SELECT:
                textActionInstruction.setText(R.string.lemon_select);
                imageLemonState.setImageResource(R.drawable.lemon_tree);
                imageLemonState.setContentDescription(getString(R.string.lemon_tree_content_description));
                break;

            case STATE_SQUEEZE:
                textActionInstruction.setText(R.string.lemon_squeeze);
                imageLemonState.setImageResource(R.drawable.lemon_squeeze);
                imageLemonState.setContentDescription(getString(R.string.lemon_content_description));
                break;

            case STATE_DRINK:
                textActionInstruction.setText(R.string.lemon_drink);
                imageLemonState.setImageResource(R.drawable.lemon_drink);
                imageLemonState.setContentDescription(getString(R.string.lemonade_glass_content_description));
                break;

            case STATE_RESTART:
                textActionInstruction.setText(R.string.lemon_restart);
                imageLemonState.setImageResource(R.drawable.lemon_restart);
                imageLemonState.setContentDescription(getString(R.string.empty_glass_content_description));
                break;
        }
    }

    /**
     * Subtle scale spring animation on tap for smooth feedback.
     */
    private void playTapAnimation() {
        cardLemonContainer.animate()
                .scaleX(0.93f)
                .scaleY(0.93f)
                .setDuration(70)
                .withEndAction(() -> cardLemonContainer.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .setDuration(70)
                        .start())
                .start();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        // Save current step and squeeze count to maintain state on screen rotation
        outState.putInt(KEY_CURRENT_STEP, currentStep);
        outState.putInt(KEY_SQUEEZE_COUNT, squeezeCount);
    }
}
