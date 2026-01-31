package com.bilalcandemir.cinerate.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.bilalcandemir.cinerate.R;

public class RatingDialogFragment extends DialogFragment {

    private static final String ARG_MOVIE_TITLE = "movie_title";
    private static final String ARG_MOVIE_ID = "movie_id";
    private static final String ARG_USER_ID = "user_id";

    private RatingBar ratingBar;
    private Button btnSubmit;
    private Button btnCancel;
    private TextView tvMovieTitle;

    private OnRatingSubmitListener listener;

    public interface OnRatingSubmitListener {
        void onRatingSubmit(Long movieId, Long userId, int rating);
    }

    public static RatingDialogFragment newInstance(String movieTitle, Long movieId, Long userId) {
        RatingDialogFragment fragment = new RatingDialogFragment();
        Bundle args = new Bundle();
        args.putString(ARG_MOVIE_TITLE, movieTitle);
        args.putLong(ARG_MOVIE_ID, movieId);
        args.putLong(ARG_USER_ID, userId);
        fragment.setArguments(args);
        return fragment;
    }

    public void setOnRatingSubmitListener(OnRatingSubmitListener listener) {
        this.listener = listener;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NORMAL, R.style.DialogTheme);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_rating, container, false);
        
        initViews(view);
        setupListeners();
        loadData();
        
        return view;
    }

    private void initViews(View view) {
        ratingBar = view.findViewById(R.id.rating_bar);
        btnSubmit = view.findViewById(R.id.btn_submit);
        btnCancel = view.findViewById(R.id.btn_cancel);
        tvMovieTitle = view.findViewById(R.id.tv_movie_title);
    }

    private void setupListeners() {
        btnSubmit.setOnClickListener(v -> {
            if (listener != null) {
                Bundle args = getArguments();
                if (args != null) {
                    Long movieId = args.getLong(ARG_MOVIE_ID);
                    Long userId = args.getLong(ARG_USER_ID);
                    int rating = (int) ratingBar.getRating();
                    listener.onRatingSubmit(movieId, userId, rating);
                }
            }
            dismiss();
        });

        btnCancel.setOnClickListener(v -> dismiss());
    }

    private void loadData() {
        Bundle args = getArguments();
        if (args != null) {
            String movieTitle = args.getString(ARG_MOVIE_TITLE, "");
            tvMovieTitle.setText("Rate: " + movieTitle);
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }
} 