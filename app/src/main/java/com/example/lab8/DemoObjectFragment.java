package com.example.lab8;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DemoObjectFragment extends Fragment {

    private static final String ARG_NUMBER = "number";

    public static DemoObjectFragment newInstance(int number) {
        DemoObjectFragment fragment = new DemoObjectFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_NUMBER, number);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // ✅ ĐÚNG VỚI TÊN FILE fragment_object.xml
        return inflater.inflate(R.layout.fragment_object, container, false);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        // ✅ ĐÚNG ID textView
        TextView tv = view.findViewById(R.id.textView);

        if (getArguments() != null) {
            tv.setText(
                    String.valueOf(getArguments().getInt(ARG_NUMBER))
            );
        }
    }
}
