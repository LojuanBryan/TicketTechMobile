package com.example.tickettechandroid.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.tickettechandroid.fragment.ChamadosFragment;

public class ChamadosViewPagerAdapter extends FragmentStateAdapter {

    public ChamadosViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return ChamadosFragment.newInstance("Em Andamento");
            case 1:
                return ChamadosFragment.newInstance("Resolvido");
            default:
                return ChamadosFragment.newInstance("Em Andamento");
        }
    }

    @Override
    public int getItemCount() {
        return 2; // 2 tabs
    }
}