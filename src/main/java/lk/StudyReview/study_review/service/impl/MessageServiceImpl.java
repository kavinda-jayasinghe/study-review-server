package lk.StudyReview.study_review.service.impl;

import lk.StudyReview.study_review.dto.request.MessageDetailsDto;
import lk.StudyReview.study_review.dto.response.MessageResponseDto;
import lk.StudyReview.study_review.dto.response.MessageUserDto;
import lk.StudyReview.study_review.dto.response.UserSuggestionDto;
import lk.StudyReview.study_review.exception.CommonException;
import lk.StudyReview.study_review.model.Message;
import lk.StudyReview.study_review.model.User;
import lk.StudyReview.study_review.repository.MessageRepository;
import lk.StudyReview.study_review.repository.UserRepository;
import lk.StudyReview.study_review.service.MessageService;
import lk.StudyReview.study_review.utils.enums.ResponseCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;

    @Override
    public void sendMessage(MessageDetailsDto messageDetailsDto) {
        Optional<User> receiverOptional = userRepository.findById(messageDetailsDto.getReceiverId());
        Optional<User> senderOptional = userRepository.findById(messageDetailsDto.getSenderId());
        if (receiverOptional.isEmpty() || senderOptional.isEmpty()) {
            log.info("Invalid user id");
            throw new CommonException(ResponseCode.INVALID_REQUEST);
        }
        Message message = new Message();
        message.setDate(new Date());
        message.setFromUser(senderOptional.get());
        message.setToUser(receiverOptional.get());
        message.setMessage(messageDetailsDto.getContent());
        messageRepository.save(message);
    }

    @Override
    public ArrayList<MessageUserDto> getAllMessageUsers(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            log.info("Invalid user id");
            throw new CommonException(ResponseCode.INVALID_REQUEST);
        }
        User user = userOptional.get();
        ArrayList<MessageUserDto> messageUserDtoArrayList = new ArrayList<>();

        List<Message> allMessagesForThirdPartyUser = messageRepository.findAllByFromUserOrToUserOrderByDateDesc(user, user);
        if (!allMessagesForThirdPartyUser.isEmpty()) {
            allMessagesForThirdPartyUser.forEach(message -> {
                MessageUserDto messageUserDto = new MessageUserDto();
                messageUserDto.setLastMessageDate(message.getDate());
                if (message.getFromUser().equals(user)) {
                    messageUserDto.setUserId(message.getToUser().getId());
                    messageUserDto.setFirstName(message.getToUser().getFirstName());
                    messageUserDto.setLastName(message.getToUser().getLastName());
                    messageUserDto.setProfilePic(message.getToUser().getPicture());
                } else {
                    messageUserDto.setUserId(message.getFromUser().getId());
                    messageUserDto.setFirstName(message.getFromUser().getFirstName());
                    messageUserDto.setLastName(message.getFromUser().getLastName());
                    messageUserDto.setProfilePic(message.getFromUser().getPicture());
                }
                messageUserDtoArrayList.add(messageUserDto);

            });
        }
        return messageUserDtoArrayList;
    }

    @Override
    public List<MessageResponseDto> getAllMessagess(Long currentUserId, Long partnerUserId) {
        List<Message> messages = messageRepository.findConversation(currentUserId, partnerUserId);

        List<MessageResponseDto> responseList = new ArrayList<>();
        for (Message msg : messages) {
            MessageResponseDto dto = new MessageResponseDto();
            dto.setFromUserId(msg.getFromUser().getId());
            dto.setToUserId(msg.getToUser().getId());
            dto.setContent(msg.getMessage());
            responseList.add(dto);
        }

        return responseList;
    }

    @Override
    public List<MessageResponseDto> getAllUsers() {
        return List.of();
    }

    @Override
    public List<UserSuggestionDto> suggestUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserSuggestionDto(
                        user.getId(),
                        user.getFirstName() + " " + user.getLastName(),
                        user.getRole().name()  // .name() → "TEACHER"
                ))
                .collect(Collectors.toList());
    }
//------------------------------
    @Override
    public Message send(Message msg) {
        return null;
    }

    @Override
    public Message update(Long id, String content) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public List<Message> getAllMessages(Long currentUserId, Long partnerUserId) {
        return List.of();
    }
}