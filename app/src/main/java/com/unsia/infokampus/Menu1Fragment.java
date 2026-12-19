package com.unsia.infokampus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Menu1Fragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_IS_ADMIN = "isAdmin";

    public static Menu1Fragment newInstance(String username, boolean isAdmin) {
        Menu1Fragment fragment = new Menu1Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putBoolean(ARG_IS_ADMIN, isAdmin);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu1, container, false);

        boolean isAdmin = getArguments() != null && getArguments().getBoolean(ARG_IS_ADMIN, false);
        TextView tvInfoAkses = view.findViewById(R.id.tvInfoAkses);
        LinearLayout layoutAdminFeatures = view.findViewById(R.id.layoutAdminFeatures);
        LinearLayout layoutUserRestricted = view.findViewById(R.id.layoutUserRestricted);

        if (isAdmin) {
            tvInfoAkses.setText("Sebagai Admin, Anda dapat mengakses semua fitur yang tersedia pada aplikasi ini.");
            layoutAdminFeatures.setVisibility(View.VISIBLE);
            layoutUserRestricted.setVisibility(View.GONE);
        } else {
            tvInfoAkses.setText("Sebagai User, Anda hanya dapat mengakses beberapa fitur yang tersedia.");
            layoutAdminFeatures.setVisibility(View.GONE);
            layoutUserRestricted.setVisibility(View.VISIBLE);
        }

        return view;
    }
}
