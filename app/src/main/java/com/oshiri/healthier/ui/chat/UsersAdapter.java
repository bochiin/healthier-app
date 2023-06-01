package com.oshiri.healthier.ui.chat;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.R;
import com.oshiri.healthier.domain.vo.UserVO;

import java.util.List;

public class UsersAdapter extends RecyclerView.Adapter<UsersAdapter.ViewHolder> {

    private final List<UserVO> users;
    private final UserOnClickListener userOnClickListener;


    public UsersAdapter(List<UserVO> users, UserOnClickListener userOnClickListener) {
        this.users = users;
        this.userOnClickListener = userOnClickListener;
    }

    /**
     * Provide a reference to the type of views that you are using
     * (custom ViewHolder).
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;

        public ViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.nameUser);
        }

        public TextView getTextView() {
            return textView;
        }

        public void bind(UserVO userVO, UserOnClickListener userOnClickListener) {
            itemView.setOnClickListener(v -> userOnClickListener.onClick(userVO));
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        // Create a new view, which defines the UI of the list item
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.frame_chat, viewGroup, false);

        return new ViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Get element from your dataset at this position and replace the
        // contents of the view with that element

        UserVO user = users.get(position);

        holder.bind(users.get(position), userOnClickListener);

        holder.getTextView().setText(user.getName() + " " + user.getSurname());
    }

    @Override
    public int getItemCount() {
        return users.size();
    }
}
