package com.example.baitap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class NotificationsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notifications, container, false);

        ListView lvNotifications = view.findViewById(R.id.lv_notifications);

        List<String> notifications = new ArrayList<>();
        notifications.add("🔥 Flash Sale! Giảm giá đến 50% chỉ trong hôm nay!");
        notifications.add("📦 Đơn hàng của bạn đã được giao thành công.");
        notifications.add("✨ BST Mùa Hè đã có mặt tại cửa hàng!");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, notifications);
        lvNotifications.setAdapter(adapter);

        return view;
    }
}
