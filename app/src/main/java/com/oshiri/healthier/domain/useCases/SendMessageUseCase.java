package com.oshiri.healthier.domain.useCases;

import com.oshiri.healthier.data.chat.ChatDataSource;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.UserVO;

import java.time.LocalDateTime;

public class SendMessageUseCase {

    private ChatDataSource chatDataSource = new ChatDataSource();

    public void invoke(String contentMessage, UserVO userVO){
        MessageVO messages = new MessageVO(contentMessage, LocalDateTime.now(), userVO);
        // TODO salvar mensagens e adicionar mensagem na tela

    }
}
