package com.example.bottonnav.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.example.bottonnav.Profile;
import com.example.bottonnav.R;
import com.example.bottonnav.databinding.FragmentHomeBinding;
import com.example.bottonnav.ui.profile.ProfileFragment;

public class HomeFragment extends Fragment {
    TextView aa;


    private FragmentHomeBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.post;
        final Button button=binding.cardprofile;


//        button.setOnClickListener(v -> {
//
//            com.google.android.material.bottomnavigation.BottomNavigationView navView =
//                    requireActivity().findViewById(R.id.nav_view);
//            navView.setSelectedItemId(R.id.navigation_form);
//        });

        button.setOnClickListener(v -> {

            Intent intent = new Intent(requireContext(), Profile.class);
            startActivity(intent);

        });






        homeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}