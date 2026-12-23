package com.example.task;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return SimpleFragment.newInstance("TAB 1");
            case 1:
                return SimpleFragment.newInstance("TAB 2");
            case 2:
                return SimpleFragment.newInstance("TAB 3");
            default:
                return SimpleFragment.newInstance("TAB 1");
        }
    }

    @Override
    public int getItemCount() {
        return 3; // عدد التابات
    }
}