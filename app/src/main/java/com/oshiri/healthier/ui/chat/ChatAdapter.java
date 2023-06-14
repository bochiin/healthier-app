package com.oshiri.healthier.ui.chat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.oshiri.healthier.R;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.UserVO;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ChatAdapter extends RecyclerView.Adapter {

    Context context;
    UserVO userVO;
    List<MessageVO> messages;

    DateTimeFormatter FORMATTER_TIME = DateTimeFormatter.ofPattern("HH:mm");

    public ChatAdapter(Context context, List<MessageVO> messages, UserVO userVO) {
        this.context = context;
        this.messages = messages;
        this.userVO = userVO;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if(MessageViewType.getByCod(viewType).equals(MessageViewType.SENT))
            view = LayoutInflater.from(context).inflate(R.layout.sender_chat_layout, parent, false);
        else
            view = LayoutInflater.from(context).inflate(R.layout.reciever_chat_layout, parent, false);

        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MessageVO messages = this.messages.get(position);
        MessageViewHolder viewHolder = (MessageViewHolder) holder;
        viewHolder.messageContent.setText(messages.getContent());
        viewHolder.timeMessage.setText(messages.getTimeSent().format(FORMATTER_TIME));
    }

    @Override
    public int getItemViewType(int position) {
        MessageVO message = this.messages.get(position);
        if(userVO.getId().equals(message.getUserSent().getId()))
            return MessageViewType.SENT.getCod();
        else
            return MessageViewType.RECEIVED.getCod();
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    static class MessageViewHolder extends RecyclerView.ViewHolder {

        TextView messageContent;
        TextView timeMessage;

        public MessageViewHolder(@NonNull View itemView) {
            super(itemView);
            messageContent = itemView.findViewById(R.id.message_received);
            timeMessage = itemView.findViewById(R.id.message_time);
        }
    }

    public enum MessageViewType {
        SENT(1),
        RECEIVED(2);

        private int cod;

        private static final Map<Integer, MessageViewType> mapMessageViewType = new HashMap<>();

        static {
            for(MessageViewType type : MessageViewType.values()){
                mapMessageViewType.put(type.getCod(), type);
            }
        }

        MessageViewType(int cod) {
            this.cod = cod;
        }

        public int getCod() {
            return cod;
        }

        public static MessageViewType getByCod(Integer cod){
            return mapMessageViewType.get(cod);
        }
    }

}
