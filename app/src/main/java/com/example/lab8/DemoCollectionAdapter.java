package com.example.lab8;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class DemoCollectionAdapter extends FragmentStateAdapter {

    public DemoCollectionAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return DemoObjectFragment.newInstance(position + 1);
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
