package com.hackyboy.minidicegame;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class HelpPagerAdapter extends FragmentStateAdapter {

    public HelpPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new HowToPlayFragment();
            case 1:
                return new DevelopersFragment();
            default:
                return new HowToPlayFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
