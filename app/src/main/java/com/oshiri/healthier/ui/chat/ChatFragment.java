package com.oshiri.healthier.ui.chat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.oshiri.healthier.databinding.FragmentChatBinding;
import com.oshiri.healthier.domain.useCases.GetUsersUseCase;
import com.oshiri.healthier.domain.vo.UserVO;

public class ChatFragment extends Fragment {

    private FragmentChatBinding binding;

    private final GetUsersUseCase getUsersUseCase = new GetUsersUseCase();

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentChatBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        Context context = getContext();

        UserVO userVO = (UserVO) getActivity().getIntent().getExtras().getSerializable(UserVO.ID_KEY);

        getUsersUseCase.invoke(context, root.getRootView(), userVO, users -> {
            RecyclerView recyclerView = binding.recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            recyclerView.setAdapter(new UsersAdapter(users, user -> {
                Bundle bundle = new Bundle();
                bundle.putSerializable("DOCTOR", user);
                bundle.putSerializable(UserVO.ID_KEY, userVO);

                Intent intent = new Intent(root.getContext(), ChatMessageActivity.class);
                intent.putExtras(bundle);

                startActivity(intent);
            }));
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    public static List<UserVO> createUserVO(int size) {
        List<UserVO> users = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            users.add(new PatientVO("Teste" + (i + 1), ""));
        }

        return users;
    }
}