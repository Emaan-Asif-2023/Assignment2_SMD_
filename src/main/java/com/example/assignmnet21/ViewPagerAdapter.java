package com.example.assignmnet21;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.assignmnet21.ComingSoonFragment;
import com.example.assignmnet21.NowShowingFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {
    public ViewPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new NowShowingFragment();
            case 1:
                return new ComingSoonFragment();
            default:
                return new NowShowingFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
