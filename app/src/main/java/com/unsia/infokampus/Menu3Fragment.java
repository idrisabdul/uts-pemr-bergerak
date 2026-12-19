package com.unsia.infokampus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Menu3Fragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_STATUS = "status";
    private static final String ARG_IS_ADMIN = "isAdmin";

    public static Menu3Fragment newInstance(String username, String status, boolean isAdmin) {
        Menu3Fragment fragment = new Menu3Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        args.putBoolean(ARG_IS_ADMIN, isAdmin);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu3, container, false);

        String username = getArguments() != null ? getArguments().getString(ARG_USERNAME, "Pengguna") : "Pengguna";
        String status = getArguments() != null ? getArguments().getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = getArguments() != null && getArguments().getBoolean(ARG_IS_ADMIN, false);

        TextView tvProfileName = view.findViewById(R.id.tvProfileName);
        TextView tvProfileStatus = view.findViewById(R.id.tvProfileStatus);
        TextView tvProfileAccess = view.findViewById(R.id.tvProfileAccess);

        tvProfileName.setText("Nama Pengguna: " + username);
        tvProfileStatus.setText("Status Akun: " + status);
        tvProfileAccess.setText(isAdmin
                ? "Hak Akses: Kelola Pengguna, Data Master, Laporan, Pengaturan, Notifikasi, Bantuan."
                : "Hak Akses: Beranda, Pengumuman, dan Profil (fitur admin dibatasi).");

        return view;
    }
}
