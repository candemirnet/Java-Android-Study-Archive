package com.bilalcandemir.circularprogressindcator.fragment;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;

import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bilalcandemir.circularprogressindcator.R;
public class HomeFragment extends Fragment {

    private AppCompatButton kitapButton, muzikButton;
    private final int COLOR_SELECTED = 0xFF6200EE; // Mor
    private final int COLOR_NORMAL = 0xFFB0BEC5;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        kitapButton = view.findViewById(R.id.kitaplarButton);
        muzikButton = view.findViewById(R.id.muziklerButton);

        kitapButton.setSelected(true);
        muzikButton.setSelected(false);

        kitapButton.setOnClickListener(v ->{

            if(!kitapButton.isSelected()){
                kitapButton.setSelected(true);
                muzikButton.setSelected(false);
            }
        });

        muzikButton.setOnClickListener(v ->{

            if(!muzikButton.isSelected()){
                animateButtonColor(muzikButton, COLOR_NORMAL, COLOR_SELECTED);
                animateButtonColor(kitapButton, COLOR_SELECTED, COLOR_NORMAL);
                kitapButton.setSelected(false);
                muzikButton.setSelected(true);
            }

        });
        return view;
    }

    private void animateButtonColor(AppCompatButton button, int startColor, int endColor){
        GradientDrawable gradientDrawable = (GradientDrawable) button.getBackground().getCurrent();
        ValueAnimator colorAnimator = ValueAnimator.ofObject(new ArgbEvaluator(), startColor, endColor);
        colorAnimator.setDuration(300); // 300 milisaniye
        colorAnimator.addUpdateListener(animator ->{
            button.setBackgroundColor((int) animator.getAnimatedValue());
            button.setBackground(gradientDrawable);
        });
        colorAnimator.start();
    }
}