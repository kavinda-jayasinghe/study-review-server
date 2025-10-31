package lk.StudyReview.study_review.service;

import lk.StudyReview.study_review.dto.request.MessageDetailsDto;
import lk.StudyReview.study_review.dto.response.MessageResponseDto;
import lk.StudyReview.study_review.dto.response.MessageUserDto;
import lk.StudyReview.study_review.dto.response.UserSuggestionDto;
import lk.StudyReview.study_review.model.Message;

import java.util.ArrayList;
import java.util.List;

public interface MessageService {

    void sendMessage(MessageDetailsDto messageDetailsDto);

    ArrayList<MessageUserDto> getAllMessageUsers(Long id);

    List<MessageResponseDto> getAllMessagess(Long currentUserId,Long partnerUserId);


    List<MessageResponseDto> getAllUsers();

    List<UserSuggestionDto> suggestUsers();

    Message send(Message msg);

    Message update(Long id, String content);

    void delete(Long id);

    List<Message> getAllMessages(Long currentUserId, Long partnerUserId);
}