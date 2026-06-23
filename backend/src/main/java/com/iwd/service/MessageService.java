package com.iwd.service;

import java.util.List;

import com.iwd.exception.ChatException;
import com.iwd.exception.ProjectException;
import com.iwd.exception.UserException;
import com.iwd.model.Message;

public interface MessageService {

    Message sendMessage(Long senderId, Long chatId, String content) throws UserException, ChatException, ProjectException;

    List<Message> getMessagesByProjectId(Long projectId) throws ProjectException, ChatException;
}

