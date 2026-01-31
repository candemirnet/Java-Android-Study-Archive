package com.bilalcandemir.circularprogressindcator.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.bilalcandemir.circularprogressindcator.fragment.HomeFragment;
import com.bilalcandemir.circularprogressindcator.fragment.SettingsFragment;
import com.bilalcandemir.circularprogressindcator.fragment.StoryFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {
    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        switch (position){
            case 0:
                return new HomeFragment();
            case 1:
                return new SettingsFragment();
            case 2:
                return new StoryFragment();
            default:
                return new HomeFragment();
        }

    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
