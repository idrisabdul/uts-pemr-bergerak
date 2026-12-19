package com.unsia.infokampus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Menu2Fragment extends Fragment {

    private static final String ARG_IS_ADMIN = "isAdmin";

    public static Menu2Fragment newInstance(boolean isAdmin) {
        Menu2Fragment fragment = new Menu2Fragment();
        Bundle args = new Bundle();
        args.putBoolean(ARG_IS_ADMIN, isAdmin);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu2, container, false);

        boolean isAdmin = getArguments() != null && getArguments().getBoolean(ARG_IS_ADMIN, false);
        TextView tvAnnouncementRole = view.findViewById(R.id.tvAnnouncementRole);

        if (isAdmin) {
            tvAnnouncementRole.setText("Mode Admin: Anda dapat mengelola dan mempublikasikan pengumuman kampus.");
        } else {
            tvAnnouncementRole.setText("Mode User: Hanya dapat membaca pengumuman terbaru dari kampus.");
        }

        return view;
    }
}
